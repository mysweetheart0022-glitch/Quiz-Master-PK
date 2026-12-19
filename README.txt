QUIZ MASTER PK - Version 1 (Java, Android Studio)

App name   : Quiz Master PK
Package    : com.quizmaster.pk

Kaise chalayen:
1. Zip extract karo.
2. Android Studio mein File > Open > "QuizMasterPK" folder chuno.
3. Gradle sync hone do (internet chahiye). JDK 17 use karo.
4. Run dabao (phone ya emulator par).

Game:
- 4 categories: Aam Maloomat, Pakistan, Cricket, Islamiyat
- Har round mein 10 sawal, har sawal ke 15 second
- Sahi jawab = 10 number, best score save hota hai

Ads (AdMob):
- Menu ke neeche banner ad, har round ke baad interstitial ad
- Abhi Google ki TEST ids lagi hain (app/src/main/res/values/strings.xml)
- Test ads par khud click karna theek hai, lekin REAL ads par kabhi khud click mat karna (account ban ho sakta hai)
- Play Store par daalne se pehle strings.xml mein apni asli AdMob IDs lagao

Naye sawal: QuestionBank.java mein q(...) ki line copy karke badlo.
(Pehla option hamesha sahi jawab hota hai, game khud options shuffle karta hai.)
