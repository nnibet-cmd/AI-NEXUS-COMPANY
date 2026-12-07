# AI NEXUS COMPANY

مشروع مستقل لبناء شركة ذكاء اصطناعي متعددة الوكلاء، مع تطبيق Android وخادم API.

## المرحلة الحالية
هذه نسخة تأسيسية (Foundation / MVP scaffold):
- تطبيق Android أصلي باستخدام Kotlin وJetpack Compose.
- واجهة أولية عربية RTL تعرض الإدارات والوكلاء الـ18.
- خادم Node.js + TypeScript + Express.
- نقطة API أولية للمحادثة وتوجيه الطلب إلى Gemini أو OpenAI.
- إعداد GitHub Actions لبناء APK في السحابة.

> لم يتم بعد ربط التطبيق بالخادم أو اختبار مفاتيح API. لا تضع مفاتيح Gemini/OpenAI داخل تطبيق Android.

## الأدوات المختارة للهاتف فقط
1. GitHub من متصفح الهاتف أو التطبيق: حفظ الملفات وتشغيل البناء السحابي.
2. GitHub Actions: إنشاء APK دون الحاجة إلى تثبيت Android Studio على الهاتف.
3. لاحقاً: خدمة استضافة للخادم وقاعدة بيانات PostgreSQL. يجب التحقق من حدود الخطة المجانية قبل الاعتماد عليها.

## المتطلبات
- GitHub account.
- لا تحتاج Android Studio على Realme C61 في هذه المرحلة.
- مفاتيح API اختيارية، وتضاف إلى أسرار الخادم فقط عند تشغيل الخادم.

## بناء APK
1. ارفع محتويات هذا المشروع إلى مستودع GitHub جديد.
2. افتح تبويب Actions.
3. شغّل workflow المسمى `Android APK`.
4. بعد نجاحه، افتح نتيجة التشغيل (Run) وحمّل artifact باسم `ai-nexus-debug-apk`.

## تشغيل الخادم محلياً أو على استضافة Node.js
```bash
cd backend
npm install
cp .env.example .env
npm run dev
```
أضف مفتاحاً واحداً على الأقل في `.env`:
- `GEMINI_API_KEY`
- `OPENAI_API_KEY`

ثم اختبر:
```bash
curl -X POST http://localhost:3000/api/chat \
  -H "Content-Type: application/json" \
  -d '{"message":"اكتب خطة تسويق لمتجر إلكتروني","agentId":"marketing","provider":"gemini"}'
```

## ملاحظات أمان
- لا ترفع ملف `.env` إلى GitHub.
- لا تضع مفاتيح API في ملفات Kotlin أو إعدادات التطبيق.
- هذه النسخة لا تنفذ عمليات خارجية حساسة ولا تنشر إعلانات أو تنفق أموالاً.
- ردود الوكلاء حالياً تمر عبر نموذج واحد مختار لكل طلب؛ التعاون متعدد الخطوات، الذاكرة الدائمة، تسجيل الدخول، PostgreSQL، ولوحة الإدارة تأتي في مراحل لاحقة.
