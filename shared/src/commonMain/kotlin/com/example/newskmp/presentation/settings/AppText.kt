package com.example.newskmp.presentation.settings

import androidx.compose.runtime.staticCompositionLocalOf
import com.example.newskmp.domain.AppLanguage

val LocalAppLanguage = staticCompositionLocalOf { AppLanguage.English }

enum class AppText(private val english: String, private val arabic: String, private val chinese: String) {
    Settings("Settings", "الإعدادات", "设置"),
    Back("Back", "رجوع", "返回"),
    DarkTheme("Dark theme", "المظهر الداكن", "深色主题"),
    Language("Language", "اللغة", "语言"),
    Edition("US edition", "النسخة الأمريكية", "美国版"),
    Refresh("Refresh", "تحديث", "刷新"),
    Loading("Loading headlines…", "جارٍ تحميل العناوين…", "正在加载头条…"),
    Retry("Try again", "إعادة المحاولة", "重试"),
    Empty("No headlines in the US edition yet.", "لا توجد عناوين في النسخة الأمريكية حتى الآن.", "美国版暂无头条。"),
    MoreHeadlines("More headlines", "المزيد من العناوين", "更多头条"),
    LoadMore("Load more", "تحميل المزيد", "加载更多"),
    OpenArticle("Open original article", "فتح المقال الأصلي", "打开原文"),
    Lead("Lead story", "الخبر الرئيسي", "头条"),
    Untitled("Untitled article", "مقال بلا عنوان", "无标题文章"),
    OpenError("Unable to open this article.", "تعذّر فتح هذا المقال.", "无法打开这篇文章。"),
    FeedError("Couldn’t load headlines. Please try again.", "تعذّر تحميل العناوين. حاول مرة أخرى.", "无法加载头条，请重试。"),
    RegisterTitle("Create an account", "إنشاء حساب", "注册账号"),
    Welcome("Welcome back", "مرحبًا بعودتك", "欢迎回来"),
    RegisterHint("Use your email and a password of at least 6 characters.", "استخدم بريدك الإلكتروني وكلمة مرور مكونة من 6 أحرف على الأقل.", "使用电子邮箱和至少 6 个字符的密码。"),
    LoginHint("Sign in to read your edition.", "سجّل الدخول لقراءة نسختك.", "登录后阅读新闻。"),
    Email("Email address", "البريد الإلكتروني", "电子邮箱"),
    Password("Password", "كلمة المرور", "密码"),
    HidePassword("Hide password", "إخفاء كلمة المرور", "隐藏密码"),
    ShowPassword("Show password", "إظهار كلمة المرور", "显示密码"),
    Creating("Creating account…", "جارٍ إنشاء الحساب…", "正在创建账号…"),
    Create("Create account", "إنشاء حساب", "创建账号"),
    SigningIn("Signing in…", "جارٍ تسجيل الدخول…", "正在登录…"),
    SignIn("Sign in", "تسجيل الدخول", "登录"),
    SwitchLogin("Already have an account? Sign in", "لديك حساب بالفعل؟ سجّل الدخول", "已有账号？登录"),
    SwitchRegister("New to NewsTrend? Create an account", "جديد في NewsTrend؟ أنشئ حسابًا", "初次使用 NewsTrend？注册账号"),
    ShortPassword("Use at least 6 characters for your password.", "استخدم 6 أحرف على الأقل لكلمة المرور.", "密码至少需要 6 个字符。"),
    RegisterError("Couldn’t create your account. Check your details or sign in if you already have an account.", "تعذّر إنشاء حسابك. تحقّق من بياناتك أو سجّل الدخول إذا كان لديك حساب.", "无法创建账号。请检查信息，已有账号请登录。"),
    LoginError("Couldn’t sign in. Check your email, password and connection.", "تعذّر تسجيل الدخول. تحقّق من بريدك الإلكتروني وكلمة المرور والاتصال.", "无法登录。请检查邮箱、密码和网络连接。");

    fun inLanguage(language: AppLanguage): String = when (language) {
        AppLanguage.English -> english
        AppLanguage.Arabic -> arabic
        AppLanguage.Chinese -> chinese
    }

    companion object {
        fun translateMessage(message: String, language: AppLanguage): String =
            entries.firstOrNull { it.english == message }?.inLanguage(language) ?: message
    }
}
