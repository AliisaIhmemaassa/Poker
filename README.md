# Poker
- Silly poker game
- JDK 17 + required

## Tests
### For tests install:
```powershell
curl.exe -O https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar
```
### Run with:
```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out *.java  
```
```powershell
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute --class-path out --scan-class-path
```