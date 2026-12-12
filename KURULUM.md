# Proje Kıyamet – Kurulum (Minecraft 1.20.1 + Forge)

Bu klasörde modun kaynak kodu var. Mod olarak çalıştırmak için derlemen gerekiyor.

## Gerekenler
1. **JDK 17** (Temurin 17 indirmen yeterli)
2. **IntelliJ IDEA Community** (ücretsiz)
3. **Forge 1.20.1 MDK**: https://files.minecraftforge.net sitesinden 1.20.1 için "Mdk" indir ve zipten çıkar

## Adımlar
1. MDK klasöründeki `src` klasörünü **sil**.
2. Bu projedeki `src` klasörünü MDK klasörüne kopyala.
3. Bu projedeki `gradle.properties` dosyasını MDK'dakinin **üzerine yaz**.
4. IntelliJ ile MDK klasörünü aç (build.gradle'ı seç), Gradle yüklenmesini bekle (ilk seferde uzun sürer).
5. Test için: sağdaki Gradle menüsünden `forgegradle runs > runClient` çalıştır. Oyun açılır, mod içindedir.
6. Gerçek oyunda oynamak için: `gradlew build` çalıştır, `build/libs` içindeki .jar dosyasını Forge 1.20.1 yüklü oyununun `mods` klasörüne at.

## Oyunda dene
- Yaratıcı modda "Proje Kıyamet" sekmesinden eşyaları al.
- Alt Şeytan Yumurtası ile şeytan çıkar, haçla dene.
- Survival'da 3. günün gecesinden itibaren şeytanlar kendiliğinden çıkar.
- Laboratuvar Günlüğü'ne sağ tıkla: hikaye sayfa sayfa açılır.
