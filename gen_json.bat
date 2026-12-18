@echo off
setlocal

set "SOURCE=frontier_locometal_black_pilot"

for %%C in (white orange magenta light_blue yellow lime pink gray light_gray cyan purple blue brown green red black) do (
    for %%E in (json) do (
        powershell -NoProfile -Command ^
            "$content = Get-Content '%SOURCE%.%%E' -Raw; $content = $content.Replace('black', '%%C'); Set-Content -Path 'frontier_locometal_%%C_pilot.%%E' -Value $content -NoNewline"
    )
)

echo Finished generating color variants.
pause