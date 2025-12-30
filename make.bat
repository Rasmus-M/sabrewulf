@ECHO OFF

xas99.py -q -R -L sabrewulf.lst source/sabrewulf.a99

IF %ERRORLEVEL% NEQ 0 GOTO END

xas99.py -q -R -i source/sabrewulf.a99 -o bin/SABREW

xdm99.py sabrewulf.dsk -X dssd -n SABREWULF
xdm99.py sabrewulf.dsk -a bin/SSABREW
xdm99.py sabrewulf.dsk -a bin/SBWULF2
xdm99.py sabrewulf.dsk -a bin/SBWULF3
xdm99.py sabrewulf.dsk -a bin/SBWULF4
xdm99.py sabrewulf.dsk -a bin/SBWULF5
rem xdm99.py sabrewulf.dsk -t -a disk/LOAD

rem java -jar tools/ea5tocart.jar bin/SBWULF1 "SABRE WULF" > make.log
rem copy bin\bouncy18.bin bouncy8.bin
rem jar -cvf bouncy.rpk bouncy8.bin layout.xml > make.log

:END
