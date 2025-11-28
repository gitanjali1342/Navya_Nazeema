set projectLocation=C:\Users\shaik\eclipse-workspace\Nazeema_Navya_Frameworks
 cd %projectLocation%
 set classpath=%projectLocation%\bin;%projectLocation%\lib\*
 java org.testng.TestNG %projectLocation%\navya.xml
pause