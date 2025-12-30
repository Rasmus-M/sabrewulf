@ECHO OFF

xas99.py -q -R -i -L sabrewulf.lst Disk/Source/sabrewulf.a99 -o bin/SABREW

IF %ERRORLEVEL% NEQ 0 GOTO END

xdm99.py sabrewulf.dsk -X dssd -n SABREWULF
xdm99.py sabrewulf.dsk -a bin/SABREW
xdm99.py sabrewulf.dsk -a bin/SABREX
xdm99.py sabrewulf.dsk -a bin/SABREY
xdm99.py sabrewulf.dsk -a bin/SABREZ
xdm99.py sabrewulf.dsk -a bin/SABRE[
xdm99.py sabrewulf.dsk -t -a Disk/Files/LOAD
xdm99.py sabrewulf.dsk -r FILE:LOAD
xdm99.py sabrewulf.dsk -t -a Disk/Files/SWCHARSC
xdm99.py sabrewulf.dsk -r FILE:SWCHARSC
xdm99.py sabrewulf.dsk -t -a Disk/Files/SWCHARSP
xdm99.py sabrewulf.dsk -r FILE:SWCHARSP
xdm99.py sabrewulf.dsk -t -a Disk/Files/SWLSCREENC
xdm99.py sabrewulf.dsk -r FILE:SWLSCREENC
xdm99.py sabrewulf.dsk -t -a Disk/Files/SWLSCREENP
xdm99.py sabrewulf.dsk -r FILE:SWLSCREENP
xdm99.py sabrewulf.dsk -t -a Disk/Files/SWSPRITES
xdm99.py sabrewulf.dsk -r FILE:SWSPRITES

rem java -jar tools/ea5tocart.jar bin/SBWULF1 "SABRE WULF" > make.log
rem copy bin\bouncy18.bin bouncy8.bin
rem jar -cvf bouncy.rpk bouncy8.bin layout.xml > make.log

:END
