import abc
from enum import Enum
import logging
from os import environ
from typing import Any, cast
import requests
import json

from building import BuiltMod, Loader
from config import BASE_PATH, MODRINTH_ID

logger = logging.getLogger("ModPublisher")


class Target(Enum):
    CurseForge = "curseforge"
    Modrinth = "modrinth"


class Publisher(abc.ABC):
    @abc.abstractmethod
    def publish(self, mod: BuiltMod, dry_run: bool):
        """Publish a built mod"""

    def get_changelog(self, mod: BuiltMod) -> str:
        path = BASE_PATH / "changelogs" / mod.properties.modversion
        if not path.exists():
            logger.error(f"Could not find file {path}")
            raise RuntimeError(
                f"No changelog for version {mod.properties.modversion} could be found"
            )
        return path.read_text()


class CurseforgePublisher(Publisher):
    def __init__(self) -> None:
        super().__init__()
        self.token = environ["CURSEFORGE_TOKEN"]
        self.cf_api_version_types = cast(
            list[Any],
            requests.get(
                "https://minecraft.curseforge.com/api/game/version-types",
                params={"token": self.token},
            ).json(),
        )
        self.cf_api_versions = cast(
            list[Any],
            requests.get(
                "https://minecraft.curseforge.com/api/game/versions",
                params={"token": self.token},
            ).json(),
        )

    def find_version_type(self, name: str) -> int:
        version_type = next(
            filter(
                lambda vt: vt["name"] == name,
                self.cf_api_version_types,
            )
        )
        return version_type["id"]

    def find_version(self, name: str, typ: int) -> int:
        version = next(
            filter(
                lambda vt: vt["name"] == name and vt["gameVersionTypeID"] == typ,
                self.cf_api_versions,
            )
        )
        return version["id"]

    def find_version_by_slug(self, slug: str, typ: int) -> int:
        version = next(
            filter(
                lambda vt: vt["slug"] == slug and vt["gameVersionTypeID"] == typ,
                self.cf_api_versions,
            )
        )
        return version["id"]

    # Versions in the Curseforge API are (IMO) majorly broken
    # There are multiple versions under api/game/version with the same name and
    # the only way to differentiate them is by their gameVersionTypeID
    # This wouldn't be so bad if that ID was unique for say Forge, Mincraft, Fabric, etc.
    # But EACH major Minecraft version (1.20, 1.19, etc.) has its own TypeID.
    # So we have to find that first and then select the correct type
    def get_mc_version_type_id(self, mc_version: str) -> int:
        major_mc_version = mc_version.rsplit(".", 1)[0]
        version_type_id = self.find_version_type(f"Minecraft {major_mc_version}")
        return self.find_version(mc_version, version_type_id)

    def get_loader_type_id(self, loader: Loader) -> int:
        modloader_type = self.find_version_type("Modloader")
        return self.find_version_by_slug(loader.value, modloader_type)

    def publish(self, mod: BuiltMod, dry_run: bool):
        breakpoint()
        versions = json.loads(mod.properties.compatible_versions)
        versions = list(map(self.get_mc_version_type_id, versions))
        loader = self.get_loader_type_id(mod.loader)
        versions.append(loader)

        data = {
            "changelog": self.get_changelog(mod),
            "changelogType": "text",
            "gameVersions": versions,
            "releaseType": "release",
        }
        if not dry_run:
            requests.post(
                f"https://minecraft.curseforge.com/api/projects/{mod.properties.modid}/upload-file",
                data={"metadata": data},
                files={"file": mod.jarfile.read_bytes()},
                headers={"X-API-Token": self.token},
            )
        else:
            logger.info("Publishing to Curseforge in DryRun mode")
            logger.info("curseforge json data")
            logger.info(data)


class ModrinthPublisher(Publisher):
    def __init__(self) -> None:
        super().__init__()
        self.token = environ["MODRINTH_TOKEN"]

    def publish(self, mod: BuiltMod, dry_run: bool):
        compatible_versions = mod.properties.compatible_versions
        modrinth_body = {
            "name": mod.properties.modversion,
            "version_number": mod.properties.modversion,
            "changelog": self.get_changelog(mod),
            "dependencies": [],
            "game_versions": compatible_versions,
            "version_type": "release",
            "loaders": [mod.loader.value],
            "featured": True,
            "project_id": MODRINTH_ID,
            "file_parts": ["file"],
        }
        modrinth_data = json.dumps(modrinth_body)
        headers = {
            "User-Agent": f"456Xander/{mod.properties.modid}/{mod.properties.modversion} (alexander.daum@mailbox.org)",
            "Authorization": self.token,
        }
        if not dry_run:
            requests.post(
                "https://api.modrinth.com/v2/version",
                data={"data": modrinth_data},
                files={"file": mod.jarfile.read_bytes()},
                headers=headers,
            )
        else:
            logger.info("Publishing to Modrinth in DryRun mode")
            logger.info("Modrinth json data")
            logger.info(modrinth_data)
            logger.info("Modrinth Headers")
            logger.info(headers)


__publishers: dict[Target, Publisher] = {}


def get_publisher(target: Target):
    if not target in __publishers:
        match target:
            case Target.CurseForge:
                pub = CurseforgePublisher()
            case Target.Modrinth:
                pub = ModrinthPublisher()
        __publishers[target] = pub
    return __publishers[target]
