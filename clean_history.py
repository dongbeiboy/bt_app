import subprocess
import os

os.chdir(r"f:\dev\github\bt_mcu2")

script = """
if [ -f aliyun-emas-services.json ]; then
    rm -f aliyun-emas-services.json
fi
"""

result = subprocess.run(
    ["git", "filter-branch", "-f", "--tree-filter", script, "--", "--all"],
    capture_output=True, text=True,
    env={**os.environ, "FILTER_BRANCH_SQUELCH_WARNING": "1"}
)
out = (result.stdout or "") + (result.stderr or "")
# Print last 1000 chars
print(out[-1000:] if len(out) > 1000 else out)
exit(result.returncode)
