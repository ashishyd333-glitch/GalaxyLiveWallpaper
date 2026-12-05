Galaxy Live Wallpaper — Android Studio Project

इस प्रोजेक्ट में आपकी भेजी हुई गैलेक्सी इमेज शामिल है।
फीचर:
- लाइव धीमा/तेज़ rotation (0 से 10 डिग्री प्रति सेकंड)
- 0° से 360° तक angle control
- स्क्रीन/वॉलपेपर छिपने पर animation pause
- काला बैकग्राउंड

APK बनाने के लिए:
1. Android Studio में इस पूरे फोल्डर को Open करें।
2. Gradle Sync पूरा होने दें (Android SDK 35 और Gradle plugin डाउनलोड हो सकते हैं)।
3. Build > Build Bundle(s) / APK(s) > Build APK(s) चुनें।
4. APK आम तौर पर app/build/outputs/apk/debug/app-debug.apk में बनेगा।
5. फोन में APK इंस्टॉल करें। ऐप खोलें, Speed और Angle सेट करें, फिर Set Live Wallpaper दबाएँ।

नोट:
इस वातावरण में Android SDK/Gradle उपलब्ध नहीं है, इसलिए यहाँ सीधे installable APK compile नहीं किया जा सका।
यह Android Studio में build करने योग्य source project है।
