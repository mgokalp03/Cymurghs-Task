1. Everybot'un parçaları

Everybot, Team 118, 148, 987 ve 1678 gibi takımların hazırladığı, düşük maliyetli ve kolay yapılan bir robot tasarımıdır. Her sezon mekanizmalar değişir, ama genel yapı aynıdır:

Mekanik:

Şasi (alüminyum profil) ve tekerlekler (genelde 6 tekerlekli tank sürüş)
Şanzıman (gearbox) ve zincir/kayış
Oyuna göre mekanizmalar: intake, kol (arm) ve atıcı (shooter) veya asansör

Elektronik:

roboRIO (ana kontrolcü)
Radio (VH-109) ve radio güç kablosu (POE/VRM)
PDH veya PDP (güç dağıtımı) ve 120A ana şalter
Motor kontrolcüler (SPARK MAX veya Victor SPX) ve motorlar (NEO, CIM)
12V batarya
Sigortalar, kablolar, Anderson konnektörler

Yazılım ve sürücü tarafı:

Driver Station (laptop) ve joystick/gamepad
Robot kodu (WPILib)

2. Command-Based mi, TimedRobot mu?

Command-Based seçmeyi tercih ettim. Nedenleri:

Subsystem klasörü istediğim için zaten bu yapıya gidiyorum.
Drivetrain, intake, kol gibi mekanizmaları ayrı ayrı yazıp haftalar içinde ekleyebilirim.
Otonom ve buton atamaları daha düzenli olur.
WPILib'in resmi önerisi budur.

## Çalışma mantığı
1. Launcher motoru atış tekerleğini döndürür.
2. Tekerlek hızlanana kadar kısa süre beklenir (SPIN_UP_SECONDS).
3. Feeder motoru parçayı tekerleğe iter ve parça fırlatılır.
4. Buton bırakılınca motorlar durur.
5. Motorlar ters çevrilirse mekanizma parçayı içeri alır (intake).

Everybot'ta hız geri beslemesi (encoder/PID) yoktur. Motorlara sabit güç
verilir, bu yüzden sistem basit ve dayanıklıdır. Atış mesafesi tekerleğin
gücüne ve robotun parçaya olan mesafesine bağlıdır.

## Kodumuzda
ShooterSubsystem: iki motor (launcher + feeder), iki komut (launch, intake),
boştayken motorlar durur. Güç değerleri Constants.java'dadır.
