package com.example.data

import com.example.model.GuideCategory
import com.example.model.GuideIconType
import com.example.model.GuideItem
import com.example.model.ShortcutGroup

object WindowsGuidesRepository {

    val allGuides: List<GuideItem> = listOf(
        // ================== أسرار ويندوز المخفية ==================
        GuideItem(
            id = "secret_timed_shutdown",
            title = "إيقاف التشغيل المؤقت التلقائي",
            shortSummary = "اضبط جهازك ليغلق تلقائياً بعد وقت محدد باستخدام أمر shutdown.",
            description = "هذه الحيلة مثالية عند تحميل ملفات كبيرة أو مشاهدة محتوى قبل النوم. بدلاً من تثبيت برامج خارجية، يحتوي ويندوز على أداة مدمجة لإيقاف تشغيل الحاسوب بدقة بعد عدد محدد من الثواني (مثلاً 3600 ثانية = ساعة واحدة).",
            category = GuideCategory.SECRETS,
            commandOrShortcut = "shutdown -s -t 3600",
            commandHint = "يتم تنفيذ الأمر داخل نافذة Run أو موجه الأوامر CMD",
            steps = listOf(
                "اضغط على Win + R لفتح نافذة التشغيل السريع (Run).",
                "انسخ الأمر أدناه والصقه داخل المربع الفارغ.",
                "عدّل الرقم 3600 إلى عدد الثواني الذي تريده (1800 = نصف ساعة، 7200 = ساعتان).",
                "اضغط Enter وستظهر رسالة تؤكد جدولة إيقاف التشغيل التلقائي."
            ),
            safetyNote = "احفظ جميع ملفاتك ومستنداتك المفتوحة قبل انتهاء المهلة، لأن النظام قد يغلق البرامج تلقائياً دون انتظار تأكيد الحفظ.",
            badge = "الأكثر استخداماً",
            difficultyLabel = "سهل",
            iconType = GuideIconType.POWER
        ),
        GuideItem(
            id = "secret_cancel_shutdown",
            title = "إلغاء مؤقت إيقاف التشغيل",
            shortSummary = "تراجع فوراً عن أمر الإيقاف المؤقت قبل انتهاء الوقت.",
            description = "إذا جدولت إيقاف تشغيل ويندوز ثم غيرت رأيك وأردت مواصلة العمل، يمكنك إلغاء المؤقت فوراً بهذا الأمر القصير الذي يوقف العد التنازلي ويبقي الجهاز قيد التشغيل بشكل طبيعي.",
            category = GuideCategory.SECRETS,
            commandOrShortcut = "shutdown -a",
            commandHint = "الأمر يعمل في Run أو CMD لإلغاء أي إغلاق مجدول",
            steps = listOf(
                "اضغط على مفتاحي Win + R لفتح نافذة Run.",
                "الصق الأمر shutdown -a في حقل الإدخال.",
                "اضغط Enter وستظهر رسالة تفيد بإلغاء تسجيل الخروج المجدول."
            ),
            safetyNote = "لا يؤثر هذا الأمر على بياناتك أو إعداداتك، لكن تأكد من ظهوره كإشعار إلغاء حتى لا يفاجئك إغلاق الجهاز.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.SHIELD
        ),
        GuideItem(
            id = "secret_startup_manager",
            title = "إدارة برامج بدء التشغيل",
            shortSummary = "عطّل البرامج الثقيلة عند إقلاع الجهاز لتسريع فتح ويندوز.",
            description = "كثير من التطبيقات تضيف نفسها تلقائياً للعمل في الخلفية فور تشغيل الحاسوب، مما يسبب بطء الإقلاع واستهلاك الرام. عبر مدير المهام يمكنك تعطيل غير الضروري منها دون حذف البرامج نفسها.",
            category = GuideCategory.SECRETS,
            commandOrShortcut = "Ctrl + Shift + Esc",
            commandHint = "يفتح مدير المهام (Task Manager) مباشرة",
            steps = listOf(
                "اضغط الاختصار Ctrl + Shift + Esc لفتح مدير المهام مباشرة.",
                "انتقل إلى تبويب Startup apps (تطبيقات بدء التشغيل).",
                "راقب عمود Startup impact وحدد البرامج ذات التأثير المرتفع (High) التي لا تحتاجها فوراً.",
                "انقر بزر الفأرة الأيمن على البرنامج واختر Disable (تعطيل)."
            ),
            safetyNote = "لا تعطّل برامج الحماية الأساسية مثل Windows Security أو تعريفات الصوت وكرت الشاشة لضمان استقرار الجهاز.",
            badge = "تسريع فوري",
            difficultyLabel = "سهل",
            iconType = GuideIconType.ROCKET
        ),
        GuideItem(
            id = "secret_temp_cleanup",
            title = "تنظيف الملفات المؤقتة",
            shortSummary = "حرّر مساحة سريعة واحذف المخلفات المتراكمة داخل مجلد %temp%.",
            description = "تنشئ البرامج والمتصفحات ملفات مؤقتة يومياً قد تتراكم لتصل إلى عدة غيغابايتات بمرور الوقت. فتح مجلد الملفات المؤقتة وحذف محتواه يعيد تنشيط القرص دون المساس بملفاتك الشخصية.",
            category = GuideCategory.SECRETS,
            commandOrShortcut = "%temp%",
            commandHint = "مسار مجلد الملفات المؤقتة الخاص بحسابك",
            steps = listOf(
                "اضغط Win + R لفتح نافذة Run.",
                "اكتب %temp% أو الصقه ثم اضغط Enter.",
                "اضغط Ctrl + A لتحديد جميع الملفات والمجلدات المؤقتة.",
                "اضغط Shift + Delete لحذفها نهائياً، واختر Skip لأي ملف قيد الاستخدام حالياً."
            ),
            safetyNote = "تجنب إغلاق البرامج المهمة أثناء الحذف؛ الملفات التي يستخدمها النظام حالياً سيمنع ويندوز حذفها تلقائياً للحفاظ على الأمان.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.BROOM
        ),
        GuideItem(
            id = "secret_ultimate_perf",
            title = "وضع الأداء الأقصى المخفي",
            shortSummary = "فعّل خطة طاقة مخفية في ويندوز لتحقيق أعلى استجابة للمعالج.",
            description = "يوفر ويندوز خطة طاقة متقدمة اسمها Ultimate Performance مخصصة أساساً لمحطات العمل، وتهدف إلى تقليل التأخير الناتج عن خفض طاقة المكونات عند تنفيذ المهام الثقيلة أو الألعاب.",
            category = GuideCategory.SECRETS,
            commandOrShortcut = "powercfg -duplicatescheme e9a42b02-d5df-448d-aa00-03f14749eb61",
            commandHint = "شغّله داخل CMD أو PowerShell بصلاحية المسؤول",
            steps = listOf(
                "افتح قائمة ابدأ وابحث عن CMD ثم اختر Run as administrator.",
                "انسخ الأمر أدناه والصقه داخل النافذة السوداء ثم اضغط Enter.",
                "افتح لوحة التحكم > Power Options (خيارات الطاقة).",
                "اختر Ultimate Performance من قائمة الخطط المتاحة."
            ),
            safetyNote = "استخدام هذا الوضع على اللابتوب يزيد استهلاك البطارية وحرارة الجهاز؛ يُفضّل استخدامه أثناء التوصيل بالشاحن فقط.",
            badge = "للمحترفين",
            difficultyLabel = "متوسط",
            iconType = GuideIconType.SPEED
        ),
        GuideItem(
            id = "secret_clipboard_history",
            title = "سجل الحافظة الذكي المتعدد",
            shortSummary = "استرجع آخر النصوص والصور التي نسختها بسهولة من نافذة واحدة.",
            description = "بدلاً من نسخ النص ولصقه مرة واحدة فقط، يحتفظ ويندوز بسجل كامل لآخر العناصر التي نسختها، ويمكنك حتى تثبيت الجمل والعناوين التي تستخدمها يومياً.",
            category = GuideCategory.SECRETS,
            commandOrShortcut = "Win + V",
            commandHint = "اختصار فتح سجل الحافظة (Clipboard History)",
            steps = listOf(
                "اضغط Win + V في أي مكان داخل النظام.",
                "إذا كانت هذه أول مرة تستخدم الميزة، اضغط زر Turn on (تشغيل).",
                "ستظهر قائمة بكل النصوص والصور المنسوخة مؤخراً؛ انقر على أي عنصر للصقه فوراً.",
                "اضغط أيقونة الدبوس بجانب العناصر المهمة لتثبيتها حتى بعد إعادة التشغيل."
            ),
            safetyNote = "لا تفعّل مزامنة الحافظة عبر السحابة إذا كنت تنسخ كلمات مرور أو بيانات مالية حساسة بشكل متكرر.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.CLIPBOARD
        ),
        GuideItem(
            id = "secret_god_mode",
            title = "مجلد الإعدادات الشامل (God Mode)",
            shortSummary = "اجمع أكثر من 200 إعداد مخفي لويندوز داخل مجلد واحد مرتب.",
            description = "يتيح لك ويندوز إنشاء مجلد خاص يعرض كافة أوامر وإعدادات لوحة التحكم في قائمة واحدة قابلة للبحث السريع، ما يختصر وقت التنقل بين القوائم الفرعية.",
            category = GuideCategory.SECRETS,
            commandOrShortcut = "GodMode.{ED7BA470-8E54-465E-825C-99712043E01C}",
            commandHint = "استخدم النص كاسم لمجلد جديد على سطح المكتب",
            steps = listOf(
                "انقر بزر الفأرة الأيمن في مكان فارغ على سطح المكتب.",
                "اختر New (جديد) ثم Folder (مجلد).",
                "الصق النص أعلاه كاسم للمجلد ثم اضغط Enter.",
                "سيتغير شكل أيقونة المجلد تلقائياً؛ افتحه لتصفح كل إعدادات النظام."
            ),
            safetyNote = "تحتوي القائمة على إعدادات متقدمة للمستخدمين ذوي الخبرة؛ لا تغيّر قيماً لا تعرف وظيفتها لتفادي تعطل إحدى خدمات النظام.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.SETTINGS_STAR
        ),

        // ================== إصلاح مشاكل ويندوز ==================
        GuideItem(
            id = "fix_slow_freeze_sfc",
            title = "البطء والتجمّد المفاجئ للنظام",
            shortSummary = "افحص وأصلح ملفات نظام ويندوز التالفة بأمر sfc /scannow.",
            description = "عندما تتلف ملفات النظام الأساسية بسبب انقطاع مفاجئ للكهرباء أو تحديث غير مكتمل، يبدأ ويندوز في التجمّد أو إغلاق التطبيقات فجأة. يفحص هذا الأمر الرسمي سلامة الملفات ويستبدل التالف تلقائياً.",
            category = GuideCategory.FIXES,
            commandOrShortcut = "sfc /scannow",
            commandHint = "يجب تشغيل موجه الأوامر CMD كمسؤول (Administrator)",
            steps = listOf(
                "اضغط زر ابدأ واكتب CMD.",
                "انقر بزر الفأرة الأيمن على Command Prompt واختر Run as administrator.",
                "الصق الأمر sfc /scannow واضغط Enter.",
                "انتظر حتى تصل النسبة إلى 100% ثم أعد تشغيل الحاسوب إذا تم إصلاح ملفات."
            ),
            safetyNote = "لا تغلق نافذة الأوامر أثناء الفحص ولا تفصل الطاقة عن الجهاز حتى يكتمل التحقق من جميع ملفات النظام.",
            badge = "حل أساسي",
            difficultyLabel = "متوسط",
            iconType = GuideIconType.HEAL
        ),
        GuideItem(
            id = "fix_ssd_full",
            title = "امتلاء القرص SSD وتحرير المساحة",
            shortSummary = "احذف ملفات التحديثات القديمة ومخلفات النظام بأمان عبر Disk Cleanup.",
            description = "امتلاء قرص SSD بنسبة تزيد عن 90% يقلل سرعة الكتابة والقراءة ويبطئ النظام بشكل واضح. أداة تنظيف القرص المتقدمة تتيح حذف ملفات التحديثات القديمة التي تشغل عدة غيغابايتات.",
            category = GuideCategory.FIXES,
            commandOrShortcut = "cleanmgr /sageset:1",
            commandHint = "يفتح قائمة التنظيف العميق لاختيار ملفات النظام القديمة",
            steps = listOf(
                "افتح نافذة Run بالضغط على Win + R.",
                "اكتب cleanmgr واضغط Enter واختر القرص C:.",
                "اضغط على زر Clean up system files (تنظيف ملفات النظام).",
                "حدّد Windows Update Cleanup وTemporary files ثم اضغط OK لبدء التحرير."
            ),
            safetyNote = "إذا حذفت مجلد Windows.old لن تتمكن من الرجوع لإصدار ويندوز السابق؛ احذفه فقط بعد التأكد من استقرار التحديث الحالي.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.STORAGE
        ),
        GuideItem(
            id = "fix_audio_mic",
            title = "مشاكل الصوت والميكروفون",
            shortSummary = "استعد خروج الصوت وتعرّف الميكروفون من إعدادات النظام المتقدمة.",
            description = "بعد التحديثات أو توصيل سماعات بلوتوث، قد يتحول جهاز الإخراج الافتراضي أو تتعطل صلاحية الميكروفون. هذا الأمر ينقلك مباشرة إلى صفحة إدارة الصوت الشاملة لضبط الإعدادات بسرعة.",
            category = GuideCategory.FIXES,
            commandOrShortcut = "ms-settings:sound",
            commandHint = "افتحها مباشرة عبر Win + R للوصول لإعدادات الصوت",
            steps = listOf(
                "اضغط Win + R ثم الصق الأمر ms-settings:sound واضغط Enter.",
                "تحت Output تأكد من اختيار السماعة الصحيحة ورفع مستوى الصوت.",
                "تحت Input تأكد من اختيار الميكروفون الصحيح وتجربة شريط الاختبار.",
                "إذا استمرت المشكلة، انقر Troubleshoot لتشغيل مُصلح الصوت التلقائي في ويندوز."
            ),
            safetyNote = "تأكد أيضاً من إعدادات الخصوصية (Microphone privacy) وعدم وجود زر كتم مادي مفعّل على سماعة الرأس أو لوحة المفاتيح.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.AUDIO
        ),
        GuideItem(
            id = "fix_screen_glitch",
            title = "تقطيع الشاشة وتجمّد الصورة",
            shortSummary = "أعد تشغيل تعريف كرت الشاشة فوراً دون إطفاء الحاسوب.",
            description = "إذا تجمدت الشاشة فجأة أو ظهرت خطوط وتشويش مؤقت أثناء التصفح أو الألعاب، فإن هذا الاختصار السري يعيد تنشيط تعريف البطاقة الرسومية في أقل من ثانيتين.",
            category = GuideCategory.FIXES,
            commandOrShortcut = "Win + Ctrl + Shift + B",
            commandHint = "اختصار إعادة تشغيل تعريف كرت الشاشة مباشرة",
            steps = listOf(
                "اضغط المفاتيح الأربعة معاً في نفس اللحظة: Win + Ctrl + Shift + B.",
                "ستومض الشاشة لثانية واحدة وقد تسمع نغمة تنبيه قصيرة (Beep).",
                "انتظر لحظة وستعود الصورة للعمل بشكل طبيعي دون إغلاق أي برنامج مفتوح."
            ),
            safetyNote = "هذا الاختصار آمن تماماً ولا يحذف بياناتك، لكن إن تكررت الخطوط الملونة بشكل مستمر فقد يشير ذلك إلى مشكلة عتادية أو حاجة لتحديث التعريف.",
            badge = "إنقاذ سريع",
            difficultyLabel = "سهل",
            iconType = GuideIconType.DISPLAY
        ),
        GuideItem(
            id = "fix_dism_repair",
            title = "إصلاح صورة ويندوز العميق",
            shortSummary = "عالج الأعطال التي يفشل فيها sfc عبر أداة DISM الرسمية.",
            description = "في بعض الحالات يعجز أمر sfc عن استبدال الملفات التالفة لأن المخزن الأصلي للنظام متضرر. تعمل أداة DISM على تنزيل نسخ سليمة من خوادم مايكروسوفت وإصلاح بنية النظام من الجذور.",
            category = GuideCategory.FIXES,
            commandOrShortcut = "DISM /Online /Cleanup-Image /RestoreHealth",
            commandHint = "يحتاج اتصال إنترنت وتشغيل CMD بصلاحية المسؤول",
            steps = listOf(
                "تأكد من اتصال الحاسوب بشبكة إنترنت مستقرة.",
                "افتح CMD بصلاحية المسؤول (Run as administrator).",
                "الصق الأمر أدناه واضغط Enter وانتظر عدة دقائق حتى يكتمل.",
                "بعد انتهاء العملية بنجاح، أعد تشغيل أمر sfc /scannow للتأكيد النهائي."
            ),
            safetyNote = "قد يبدو شريط التقدم متوقفاً لبضع دقائق عند نسبة معينة (مثل 62%)؛ هذا طبيعي تماماً، لا تقاطع العملية.",
            difficultyLabel = "متقدم",
            iconType = GuideIconType.SHIELD
        ),
        GuideItem(
            id = "fix_network_dns",
            title = "مشاكل الإنترنت وتباطؤ DNS",
            shortSummary = "امسح ذاكرة DNS المؤقتة لتسريع فتح المواقع وحل أخطاء الاتصال.",
            description = "يخزّن ويندوز عناوين المواقع التي زرتها مؤقتاً لتسريع الوصول إليها، لكن تغيّر خوادم المواقع أو تلف الذاكرة المؤقتة يسبب أخطاء في التحميل وتقطّع التصفح.",
            category = GuideCategory.FIXES,
            commandOrShortcut = "ipconfig /flushdns",
            commandHint = "يمسح ذاكرة DNS المؤقتة في موجه الأوامر",
            steps = listOf(
                "افتح قائمة ابدأ وابحث عن CMD وافتحه كمسؤول.",
                "الصق الأمر ipconfig /flushdns ثم اضغط Enter.",
                "ستظهر رسالة نجاح: Successfully flushed the DNS Resolver Cache.",
                "أعد فتح المتصفح واختبر تحميل المواقع مجدداً."
            ),
            safetyNote = "لا يقطع هذا الأمر اتصالك بالواي فاي ولا يحذف كلمات مرور الشبكة أو سجل المتصفح الشخصي.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.NETWORK
        ),

        // ================== اختصارات لوحة المفاتيح ==================
        // النظام
        GuideItem(
            id = "sc_sys_lock",
            title = "قفل الشاشة فوراً",
            shortSummary = "احمِ جهازك بضغطة واحدة عند مغادرة مكتبك.",
            description = "أسرع طريقة لقفل جلسة العمل وإخفاء شاشة ويندوز خلف كلمة المرور فوراً عند النهوض عن الحاسوب في العمل أو الجامعة.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.SYSTEM,
            commandOrShortcut = "Win + L",
            commandHint = "اختصار النظام لقفل الشاشة",
            steps = listOf(
                "اضغط مفتاح شعار ويندوز (Win) مع حرف L في نفس الوقت.",
                "ستتحول الشاشة فوراً إلى شاشة القفل مع إبقاء برامجك تعمل بأمان في الخلفية."
            ),
            safetyNote = "يُنصح بتفعيل كلمة مرور أو بصمة لويندوز ليكون القفل فعّالاً لحماية خصوصيتك.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.LOCK
        ),
        GuideItem(
            id = "sc_sys_power_menu",
            title = "قائمة الأدوات السريعة للمحترفين",
            shortSummary = "افتح إدارة الأجهزة والقرص وموجه الأوامر في ثانية.",
            description = "يظهر هذا الاختصار قائمة مخفية مفيدة جداً فوق زر ابدأ تضم أهم أدوات الصيانة: إدارة الأقراص، مدير المهام، إعدادات الشبكة، وموجه الأوامر.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.SYSTEM,
            commandOrShortcut = "Win + X",
            commandHint = "يعرض قائمة Power User السريعة",
            steps = listOf(
                "اضغط مفتاحي Win + X معاً.",
                "اختر الأداة المطلوبة مثل Device Manager أو Disk Management أو Terminal."
            ),
            safetyNote = "استخدم أدوات إدارة الأقراص بحذر شديد حتى لا تحذف قسماً يحتوي على ملفات مهمة عن طريق الخطأ.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.TERMINAL
        ),
        GuideItem(
            id = "sc_sys_settings",
            title = "فتح الإعدادات مباشرة",
            shortSummary = "انتقل إلى إعدادات ويندوز الشاملة دون المرور بقائمة ابدأ.",
            description = "اختصار فوري يفتح تطبيق الإعدادات الرسمي (Settings) مباشرة لتعديل الشبكة أو العرض أو التحديثات أو اللغة بسرعة.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.SYSTEM,
            commandOrShortcut = "Win + I",
            commandHint = "يفتح نافذة Settings فوراً",
            steps = listOf(
                "اضغط مفتاحي Win + I معاً.",
                "استخدم شريط البحث أعلى النافذة للوصول السريع لأي إعداد."
            ),
            safetyNote = "تأكد من قراءة وصف الخيارات المتقدمة قبل تغيير إعدادات الخصوصية أو الأمان.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.SETTINGS_STAR
        ),

        // النوافذ
        GuideItem(
            id = "sc_win_desktop",
            title = "إظهار سطح المكتب وإخفاؤه",
            shortSummary = "أخفِ جميع النوافذ المفتوحة فوراً ثم أعدها بضغطة ثانية.",
            description = "بدلاً من تصغير كل نافذة على حدة للوصول إلى ملف على سطح المكتب، يصغّر هذا الاختصار كل شيء في لحظة ويعيده بالضغط مرة أخرى.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.WINDOWS,
            commandOrShortcut = "Win + D",
            commandHint = "التبديل بين سطح المكتب والنوافذ المفتوحة",
            steps = listOf(
                "اضغط Win + D لتصغير جميع النوافذ وإظهار سطح المكتب فوراً.",
                "اضغط Win + D مرة ثانية لاسترجاع النوافذ كما كانت تماماً."
            ),
            safetyNote = "لا يغلق هذا الاختصار أي برنامج أو مستند مفتوح، وإنما يخفي النوافذ مؤقتاً فقط.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.WINDOW
        ),
        GuideItem(
            id = "sc_win_snap",
            title = "تقسيم الشاشة وتثبيت النوافذ",
            shortSummary = "رتّب نافذتين جنباً إلى جنب للعمل باحترافية وتعدد مهام.",
            description = "يساعدك تقسيم الشاشة السريع على مقارنة المستندات أو مشاهدة شرح أثناء التطبيق دون التبديل المستمر بين النوافذ.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.WINDOWS,
            commandOrShortcut = "Win + Left / Right",
            commandHint = "استخدم أسهم اليمين أو اليسار مع مفتاح Win",
            steps = listOf(
                "حدد النافذة الأولى التي تريد العمل عليها.",
                "اضغط Win + السهم الأيمن لتثبيتها في النصف الأيمن من الشاشة.",
                "اختر النافذة الثانية من القائمة التلقائية التي تظهر في النصف الأيسر."
            ),
            safetyNote = "تعمل ميزة Snap Layouts بسلاسة أكبر عند وجود مساحة عرض كافية على الشاشة.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.WINDOW
        ),
        GuideItem(
            id = "sc_win_switch",
            title = "التبديل السريع بين التطبيقات",
            shortSummary = "تنقّل بسلاسة بين جميع البرامج والنوافذ المفتوحة.",
            description = "أكثر اختصارات الإنتاجية استخداماً للتبديل الفوري بين آخر تطبيقين أو تصفح معاينة لكل النوافذ المفتوحة.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.WINDOWS,
            commandOrShortcut = "Alt + Tab",
            commandHint = "مع الاستمرار في الضغط على Alt للتبديل بالأسهم",
            steps = listOf(
                "اضغط Alt + Tab مرة واحدة للتبديل المباشر إلى آخر نافذة كنت تستخدمها.",
                "ابقِ إصبعك على Alt واضغط Tab مراراً للتنقل بين بقية النوافذ المفتوحة."
            ),
            safetyNote = "اختصار آمن للاستخدام اليومي المتكرر ولا يستهلك موارد الجهاز.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.WINDOW
        ),

        // المتصفح
        GuideItem(
            id = "sc_br_reopen",
            title = "استرجاع التبويب المغلق بالخطأ",
            shortSummary = "أعد فتح آخر صفحة أغلقتها فوراً مع نفس موقع التمرير.",
            description = "إذا أغلقت تبويباً مهماً دون قصد في متصفح Chrome أو Edge أو Firefox، يعيد هذا الاختصار فتحه فوراً حتى لو أغلقت عدة تبويبات متتالية.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.BROWSER,
            commandOrShortcut = "Ctrl + Shift + T",
            commandHint = "يعمل في معظم المتصفحات الحديثة",
            steps = listOf(
                "داخل المتصفح، اضغط Ctrl + Shift + T معاً.",
                "كرر الضغط لاسترجاع التبويبات المغلقة الأقدم بالتسلسل."
            ),
            safetyNote = "قد لا يسترجع المتصفح التبويبات التي أُغلقت داخل نافذة التصفح الخفي.",
            badge = "مفيد جداً",
            difficultyLabel = "سهل",
            iconType = GuideIconType.BROWSER
        ),
        GuideItem(
            id = "sc_br_incognito",
            title = "فتح نافذة تصفح خفي جديدة",
            shortSummary = "تصفح بدون حفظ السجل أو ملفات تعريف الارتباط مؤقتاً.",
            description = "يفيد عند تسجيل الدخول إلى حساب ثانٍ مؤقت أو البحث عن أسعار ومعلومات دون التأثر بسجل التصفح السابق.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.BROWSER,
            commandOrShortcut = "Ctrl + Shift + N",
            commandHint = "لـ Chrome وEdge (في Firefox: Ctrl + Shift + P)",
            steps = listOf(
                "افتح المتصفح ثم اضغط Ctrl + Shift + N.",
                "ستفتح نافذة داكنة مستقلة للتصفح الخفي دون حفظ السجل عند إغلاقها."
            ),
            safetyNote = "تذكّر أن التصفح الخفي يمنع حفظ السجل على جهازك فقط، ولا يخفي نشاطك عن مزود الخدمة أو الشبكة.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.LOCK
        ),
        GuideItem(
            id = "sc_br_address",
            title = "تحديد شريط العنوان فوراً",
            shortSummary = "ابدأ الكتابة أو انسخ رابط الصفحة دون لمس الفأرة.",
            description = "بدلاً من تحريك المؤشر إلى أعلى الشاشة لنسخ رابط أو كتابة عنوان جديد، يركز هذا الاختصار المؤشر تلقائياً داخل شريط الرابط.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.BROWSER,
            commandOrShortcut = "Ctrl + L",
            commandHint = "يتبعها عادةً Ctrl + C لنسخ الرابط فوراً",
            steps = listOf(
                "داخل أي متصفح ويب، اضغط Ctrl + L.",
                "اكتب البحث أو الرابط الجديد مباشرة، أو اضغط Ctrl + C لنسخ الرابط الحالي."
            ),
            safetyNote = "تحقق دائماً من صحة الرابط قبل لصقه أو مشاركته مع الآخرين.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.BROWSER
        ),

        // التصوير
        GuideItem(
            id = "sc_cap_snip",
            title = "لقطة شاشة ذكية ومحددة",
            shortSummary = "التقط جزءاً محدداً أو نافذة كاملة وعدّلها مباشرة.",
            description = "الأداة الأفضل في ويندوز لالتقاط الشاشة بدقة؛ تتيح تحديد مستطيل أو شكل حر أو نافذة واحدة وتنسخ الصورة للحافظة فوراً.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.CAPTURE,
            commandOrShortcut = "Win + Shift + S",
            commandHint = "يفتح شريط Snipping Tool أعلى الشاشة",
            steps = listOf(
                "اضغط Win + Shift + S معاً لتعتيم الشاشة وظهور أدوات الالتقاط.",
                "اختر نمط الالتقاط (مستطيل / حر / نافذة / شاشة كاملة).",
                "حدد المنطقة المطلوبة ليتم نسخ الصورة فوراً مع إشعار للحفظ والتعديل."
            ),
            safetyNote = "انتبه لإخفاء البيانات الشخصية أو كلمات المرور الظاهرة على الشاشة قبل إرسال أي لقطة شاشة.",
            badge = "الأشهر",
            difficultyLabel = "سهل",
            iconType = GuideIconType.SCREENSHOT
        ),
        GuideItem(
            id = "sc_cap_record",
            title = "تسجيل فيديو للشاشة مباشرة",
            shortSummary = "صوّر شرحاً أو لعبة فيديو عبر مسجل ويندوز المدمج.",
            description = "يتضمن ويندوز مسجّل شاشة مدمجاً ضمن Xbox Game Bar يلتقط الفيديو والصوت بدقة عالية دون الحاجة لتحميل برامج خارجية.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.CAPTURE,
            commandOrShortcut = "Win + Alt + R",
            commandHint = "بدء أو إيقاف تسجيل الفيديو مباشرة",
            steps = listOf(
                "افتح التطبيق أو اللعبة التي ترغب بتسجيلها.",
                "اضغط Win + Alt + R لبدء التسجيل؛ سيظهر عداد صغير على طرف الشاشة.",
                "اضغط نفس الاختصار مرة أخرى لإيقاف التسجيل وحفظه في مجلد Videos > Captures."
            ),
            safetyNote = "قد لا يعمل هذا الاختصار على سطح المكتب الفارغ؛ تأكد من فتح نافذة برنامج نشطة قبل بدء التسجيل.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.RECORD
        ),
        GuideItem(
            id = "sc_cap_full",
            title = "حفظ لقطة شاشة كاملة تلقائياً",
            shortSummary = "التقط كامل الشاشة واحفظها كملف PNG داخل مجلد الصور فوراً.",
            description = "إذا كنت تريد التقاط عدة لقطات متتالية بسرعة دون فتح محرر الصور كل مرة، يقوم هذا الاختصار بحفظ كل لقطة تلقائياً.",
            category = GuideCategory.SHORTCUTS,
            shortcutGroup = ShortcutGroup.CAPTURE,
            commandOrShortcut = "Win + PrtScn",
            commandHint = "تُحفظ الصور في Pictures > Screenshots",
            steps = listOf(
                "اضغط مفتاح Win مع زر Print Screen (PrtScn).",
                "ستومض الشاشة لثانية للتأكيد.",
                "تجد الصورة محفوظة تلقائياً داخل مجلد الصور > Screenshots."
            ),
            safetyNote = "في بعض أجهزة اللابتوب قد تحتاج إلى الضغط على مفتاح Fn معهما: Win + Fn + PrtScn.",
            difficultyLabel = "سهل",
            iconType = GuideIconType.SCREENSHOT
        )
    )

    fun getById(id: String): GuideItem? = allGuides.firstOrNull { it.id == id }

    fun getByCategory(category: GuideCategory): List<GuideItem> =
        allGuides.filter { it.category == category }
}
