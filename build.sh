set -eu
out=$(mktemp -d)
javac -source 8 -target 8 -classpath "$ANDROID_JAR" -d "$out" Main.java
d8 --lib "$ANDROID_JAR" --min-api 26 --output "$out" "$out"/br/tempero/caderno/*.class
aapt package -f -M AndroidManifest.xml -S res -A assets -I "$ANDROID_JAR" -F "$out/base.apk"
zip -j "$out/base.apk" "$out/classes.dex"
zipalign -f 4 "$out/base.apk" "$out/aligned.apk"
apksigner sign --ks "$KEYSTORE" --out Tempero.apk "$out/aligned.apk"
apksigner verify Tempero.apk
