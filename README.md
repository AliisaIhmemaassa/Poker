# Poker
- Silly poker game
- JDK 17 + required

### Future plans
- Add quit drinking option that genereates like 5 $ every 2 games but drawing cards that would have granted you a win have 10% chance to be converted into a card that doesint grant you a win. (posibly for higher wins ex. 4 of kind demote that into 3 of kind)

- Quit smoking so you can double income but also doube artificial loss chance

## Tests
### For tests install:
```powershell
curl.exe -O https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2.jar
```
in lib folder

### Run with:
Fists run:
```powershell
javac -cp lib\junit-platform-console-standalone-1.10.2.jar -d out *.java tests\*.java
```

if above doesnt work
```powershell
javac -encoding UTF-8 -cp lib\junit-platform-console-standalone-1.10.2.jar -d out *.java tests\*.java
```
Then run:
```powershell
java -jar lib\junit-platform-console-standalone-1.10.2.jar execute --class-path out --scan-class-path
```