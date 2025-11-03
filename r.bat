del /Q "..\temp\*"
C:\jdk-14.0.2\bin\javac CanvasFramePlayer.java -d ../temp -cp "C:\Users\prdia\.m2\repository\org\bytedeco\javacv\1.5.10\javacv-1.5.10.jar";
pushd ..\temp
C:\jdk-14.0.2\bin\java -Xmx8g -cp "C:\Users\prdia\.m2\repository\org\bytedeco\ffmpeg\6.1.1-1.5.10\ffmpeg-6.1.1-1.5.10-windows-x86_64.jar;C:\Users\prdia\.m2\repository\org\bytedeco\javacpp-platform\1.5.10\javacpp-platform-1.5.10.jar;C:\Users\prdia\.m2\repository\org\bytedeco\javacpp\1.5.10\javacpp-1.5.10.jar;C:\Users\prdia\.m2\repository\org\bytedeco\ffmpeg-platform\6.1.1-1.5.10\ffmpeg-platform-6.1.1-1.5.10.jar;C:\Users\prdia\.m2\repository\org\bytedeco\ffmpeg\6.1.1-1.5.10\ffmpeg-6.1.1-1.5.10.jar;C:\Users\prdia\.m2\repository\org\bytedeco\javacv\1.5.10\javacv-1.5.10.jar;C:\Users\prdia\.m2\repository\org\bytedeco\javacv-platform\1.5.10\javacv-platform-1.5.10.jar"; CanvasFramePlayer ../VirtualFolder/download.MP4

