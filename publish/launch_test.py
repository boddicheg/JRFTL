#!uv run python

from os import environ
from pathlib import Path
import subprocess
from tap import Tap
from publishers import Target, get_publisher
from building import BuiltMod, Loader, build_mod
import logging
import coloredlogs

logger = logging.getLogger("ModPublisher")


class Args(Tap):
    prj: Loader
    """List of the subprojects to build and publish"""

    version: str

    prism_home: Path = Path("~/.local/share/PrismLauncher")

    hardmode: bool = False

if __name__ == "__main__":
    coloredlogs.install(level=logging.DEBUG)
    args = Args().parse_args()
    mod = build_mod(args.prj)

    instance = f"{args.version}-{args.prj.value}"

    args.prism_home = args.prism_home.expanduser()
    inst_path = args.prism_home / "instances" / instance

    if not inst_path.exists():
        logging.error(f"No prism launcher instance for {instance} found at {inst_path}")
        exit(1)

    mods_folder = inst_path / "minecraft" / "mods"
    if not mods_folder.exists():
        mods_folder.mkdir(parents=True)

    mod_file = mods_folder / "jrftl.jar"
    mod_file.write_bytes(mod.jarfile.read_bytes())

    conf_file = inst_path / "minecraft" / "config" / "jrftl-common.toml"

    if args.prj != Loader.Fabric:
        if conf_file.exists():
            conf = conf_file.read_text()
            if args.hardmode:
                conf = conf.replace("false", "true")
            else:
                conf = conf.replace("true", "false")
            conf_file.write_text(conf)
        else:
            logging.warning("Initial Config not yet written, hardmode parameter ignored")

    subprocess.check_call(["prismlauncher", "-l", instance, "-w", "JRFTL"])
