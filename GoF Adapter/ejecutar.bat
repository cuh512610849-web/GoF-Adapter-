@echo off
chcp 65001 >nul
cd /d "%~dp0"
if exist salida rmdir /s /q salida
mkdir salida
javac -encoding UTF-8 -d salida ^
  src\principal\java\bossrush\objetivo\EfectoSonido.java ^
  src\principal\java\bossrush\objetivo\ServicioSonido.java ^
  src\principal\java\bossrush\objetivo\ExcepcionSonido.java ^
  src\principal\java\bossrush\proveedor\ReproductorAudioHeredado.java ^
  src\principal\java\bossrush\adaptador\AdaptadorAudio.java ^
  src\principal\java\bossrush\cliente\CombateJefe.java ^
  src\principal\java\bossrush\Principal.java ^
  src\prueba\java\bossrush\PruebaAdaptador.java || exit /b 1
java -Dstdout.encoding=UTF-8 -cp salida bossrush.Principal || exit /b 1
java -Dstdout.encoding=UTF-8 -cp salida bossrush.PruebaAdaptador
