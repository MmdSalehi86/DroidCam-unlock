package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.util.TypedValueCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.core.widget.TextViewCompat;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
class AppCompatTextHelper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public TintInfo f1270EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Typeface f1271DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public TintInfo f1272RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final AppCompatTextViewAutoSizeHelper f1274lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f1275qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TintInfo f1276ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public TintInfo f1277puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TextView f1278zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TintInfo f1280jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public TintInfo f1281qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public TintInfo f1282oBRSAaY;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f1273fZsNJMl = 0;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f1279YbLdHgwGPDjtfZsN = -1;

    public static class Api21Impl {
        private Api21Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Locale m1163zyhKqkFVOX(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    public static class Api24Impl {
        private Api24Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m1164EcrQTnpuWeUzy(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static LocaleList m1165zyhKqkFVOX(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    public static class Api26Impl {
        private Api26Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static void m1166EcrQTnpuWeUzy(TextView textView, int i, int i2, int i3, int i4) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i, i2, i3, i4);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static boolean m1167RSAaYb(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static void m1168ixm(TextView textView, int[] iArr, int i) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m1169zyhKqkFVOX(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }
    }

    public static class Api28Impl {
        private Api28Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Typeface m1170zyhKqkFVOX(Typeface typeface, int i, boolean z) {
            return Typeface.create(typeface, i, z);
        }
    }

    public AppCompatTextHelper(TextView textView) {
        this.f1278zyhKqkFVOX = textView;
        this.f1274lCixm = new AppCompatTextViewAutoSizeHelper(textView);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static TintInfo m1132RSAaYb(Context context, AppCompatDrawableManager appCompatDrawableManager, int i) {
        ColorStateList colorStateListM1038jtfZsNJMlC = appCompatDrawableManager.m1038jtfZsNJMlC(context, i);
        if (colorStateListM1038jtfZsNJMlC == null) {
            return null;
        }
        TintInfo tintInfo = new TintInfo();
        tintInfo.f1686RSAaYb = true;
        tintInfo.f1688zyhKqkFVOX = colorStateListM1038jtfZsNJMlC;
        return tintInfo;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m1133EcrQTnpuWeUzy() {
        if (this.f1270EcrQTnpuWeUzy != null || this.f1276ixm != null || this.f1272RSAaYb != null || this.f1282oBRSAaY != null) {
            Drawable[] compoundDrawables = this.f1278zyhKqkFVOX.getCompoundDrawables();
            m1149zyhKqkFVOX(compoundDrawables[0], this.f1270EcrQTnpuWeUzy);
            m1149zyhKqkFVOX(compoundDrawables[1], this.f1276ixm);
            m1149zyhKqkFVOX(compoundDrawables[2], this.f1272RSAaYb);
            m1149zyhKqkFVOX(compoundDrawables[3], this.f1282oBRSAaY);
        }
        if (this.f1280jtfZsNJMlC == null && this.f1281qkFVOXoBRSAaY == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f1278zyhKqkFVOX.getCompoundDrawablesRelative();
        m1149zyhKqkFVOX(compoundDrawablesRelative[0], this.f1280jtfZsNJMlC);
        m1149zyhKqkFVOX(compoundDrawablesRelative[2], this.f1281qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m1134DjtfZs() {
        return this.f1274lCixm.m1217zyhKq();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ColorStateList m1135fZsNJMl() {
        TintInfo tintInfo = this.f1277puWeUzyhK;
        if (tintInfo != null) {
            return tintInfo.f1688zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m1136EcrQTnpuWeU() {
        m1133EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int m1137lCixm() {
        return this.f1274lCixm.m1205fZsNJMl();
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m1138VOXoBRSAa(int i, float f) {
        if (ViewUtils.f1819ixm || m1134DjtfZs()) {
            return;
        }
        m1139RSAaY(i, f);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m1139RSAaY(int i, float f) {
        this.f1274lCixm.m1212ixm(i, f);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m1140lCixm(int[] iArr, int i) {
        this.f1274lCixm.m1223zyhKqkFVOX(iArr, i);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m1141sNJMlCixm(ColorStateList colorStateList) {
        if (this.f1277puWeUzyhK == null) {
            this.f1277puWeUzyhK = new TintInfo();
        }
        TintInfo tintInfo = this.f1277puWeUzyhK;
        tintInfo.f1688zyhKqkFVOX = colorStateList;
        tintInfo.f1686RSAaYb = colorStateList != null;
        m1147EcrQTnpuWeUz();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m1142DjtfZsNJMl(boolean z) {
        this.f1278zyhKqkFVOX.setAllCaps(z);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m1143RSAaYbLdHgwGP(boolean z, int i, int i2, int i3, int i4) {
        if (ViewUtils.f1819ixm) {
            return;
        }
        m1146ixm();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:44:0x0100  */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m1144qkFVOXoB(AttributeSet attributeSet, int i) {
        boolean zM1534zyhKqkFVOX;
        boolean z;
        String strM1530RSAaYbLdHgwGP;
        String strM1530RSAaYbLdHgwGP2;
        boolean z2;
        int iM4765zyhKqkFVOX;
        float fM1538jtfZsNJMlC;
        Context context = this.f1278zyhKqkFVOX.getContext();
        AppCompatDrawableManager appCompatDrawableManagerM1031EcrQTnpuWeUzy = AppCompatDrawableManager.m1031EcrQTnpuWeUzy();
        int[] iArr = R.styleable.AppCompatTextHelper;
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context, attributeSet, iArr, i, 0);
        TextView textView = this.f1278zyhKqkFVOX;
        ViewCompat.m4944Cixm(textView, textView.getContext(), iArr, attributeSet, tintTypedArrayM1521xm.m1540OXoBRSAaYbL(), i, 0);
        int iM1536zyhKq = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.AppCompatTextHelper_android_textAppearance, -1);
        int i2 = R.styleable.AppCompatTextHelper_android_drawableLeft;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i2)) {
            this.f1270EcrQTnpuWeUzy = m1132RSAaYb(context, appCompatDrawableManagerM1031EcrQTnpuWeUzy, tintTypedArrayM1521xm.m1536zyhKq(i2, 0));
        }
        int i3 = R.styleable.AppCompatTextHelper_android_drawableTop;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i3)) {
            this.f1276ixm = m1132RSAaYb(context, appCompatDrawableManagerM1031EcrQTnpuWeUzy, tintTypedArrayM1521xm.m1536zyhKq(i3, 0));
        }
        int i4 = R.styleable.AppCompatTextHelper_android_drawableRight;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i4)) {
            this.f1272RSAaYb = m1132RSAaYb(context, appCompatDrawableManagerM1031EcrQTnpuWeUzy, tintTypedArrayM1521xm.m1536zyhKq(i4, 0));
        }
        int i5 = R.styleable.AppCompatTextHelper_android_drawableBottom;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i5)) {
            this.f1282oBRSAaY = m1132RSAaYb(context, appCompatDrawableManagerM1031EcrQTnpuWeUzy, tintTypedArrayM1521xm.m1536zyhKq(i5, 0));
        }
        int i6 = R.styleable.AppCompatTextHelper_android_drawableStart;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i6)) {
            this.f1280jtfZsNJMlC = m1132RSAaYb(context, appCompatDrawableManagerM1031EcrQTnpuWeUzy, tintTypedArrayM1521xm.m1536zyhKq(i6, 0));
        }
        int i7 = R.styleable.AppCompatTextHelper_android_drawableEnd;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i7)) {
            this.f1281qkFVOXoBRSAaY = m1132RSAaYb(context, appCompatDrawableManagerM1031EcrQTnpuWeUzy, tintTypedArrayM1521xm.m1536zyhKq(i7, 0));
        }
        tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
        boolean z3 = this.f1278zyhKqkFVOX.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iM1536zyhKq != -1) {
            TintTypedArray tintTypedArrayM1520ixm = TintTypedArray.m1520ixm(context, iM1536zyhKq, R.styleable.TextAppearance);
            if (z3) {
                zM1534zyhKqkFVOX = false;
                z = false;
            } else {
                int i8 = R.styleable.TextAppearance_textAllCaps;
                if (tintTypedArrayM1520ixm.m1529DjtfZsNJMl(i8)) {
                    zM1534zyhKqkFVOX = tintTypedArrayM1520ixm.m1534zyhKqkFVOX(i8, false);
                    z = true;
                } else {
                    zM1534zyhKqkFVOX = false;
                    z = false;
                }
            }
            m1151LdHgwGPDjtfZsNJM(context, tintTypedArrayM1520ixm);
            int i9 = Build.VERSION.SDK_INT;
            int i10 = R.styleable.TextAppearance_textLocale;
            strM1530RSAaYbLdHgwGP2 = tintTypedArrayM1520ixm.m1529DjtfZsNJMl(i10) ? tintTypedArrayM1520ixm.m1530RSAaYbLdHgwGP(i10) : null;
            if (i9 >= 26) {
                int i11 = R.styleable.TextAppearance_fontVariationSettings;
                if (tintTypedArrayM1520ixm.m1529DjtfZsNJMl(i11)) {
                    strM1530RSAaYbLdHgwGP = tintTypedArrayM1520ixm.m1530RSAaYbLdHgwGP(i11);
                } else {
                    strM1530RSAaYbLdHgwGP = null;
                }
            } else {
                strM1530RSAaYbLdHgwGP = null;
            }
            tintTypedArrayM1520ixm.m1537AaYbLdHgwGPDjtfZ();
        } else {
            zM1534zyhKqkFVOX = false;
            z = false;
            strM1530RSAaYbLdHgwGP = null;
            strM1530RSAaYbLdHgwGP2 = null;
        }
        TintTypedArray tintTypedArrayM1521xm2 = TintTypedArray.m1521xm(context, attributeSet, R.styleable.TextAppearance, i, 0);
        if (z3) {
            z2 = z;
        } else {
            int i12 = R.styleable.TextAppearance_textAllCaps;
            if (tintTypedArrayM1521xm2.m1529DjtfZsNJMl(i12)) {
                zM1534zyhKqkFVOX = tintTypedArrayM1521xm2.m1534zyhKqkFVOX(i12, false);
                z2 = true;
            } else {
                z2 = z;
            }
        }
        int i13 = Build.VERSION.SDK_INT;
        int i14 = R.styleable.TextAppearance_textLocale;
        if (tintTypedArrayM1521xm2.m1529DjtfZsNJMl(i14)) {
            strM1530RSAaYbLdHgwGP2 = tintTypedArrayM1521xm2.m1530RSAaYbLdHgwGP(i14);
        }
        if (i13 >= 26) {
            int i15 = R.styleable.TextAppearance_fontVariationSettings;
            if (tintTypedArrayM1521xm2.m1529DjtfZsNJMl(i15)) {
                strM1530RSAaYbLdHgwGP = tintTypedArrayM1521xm2.m1530RSAaYbLdHgwGP(i15);
            }
        }
        if (i13 >= 28) {
            int i16 = R.styleable.TextAppearance_android_textSize;
            if (tintTypedArrayM1521xm2.m1529DjtfZsNJMl(i16) && tintTypedArrayM1521xm2.m1538jtfZsNJMlC(i16, -1) == 0) {
                this.f1278zyhKqkFVOX.setTextSize(0, 0.0f);
            }
        }
        m1151LdHgwGPDjtfZsNJM(context, tintTypedArrayM1521xm2);
        tintTypedArrayM1521xm2.m1537AaYbLdHgwGPDjtfZ();
        if (!z3 && z2) {
            m1142DjtfZsNJMl(zM1534zyhKqkFVOX);
        }
        Typeface typeface = this.f1271DjtfZs;
        if (typeface != null) {
            if (this.f1279YbLdHgwGPDjtfZsN == -1) {
                this.f1278zyhKqkFVOX.setTypeface(typeface, this.f1273fZsNJMl);
            } else {
                this.f1278zyhKqkFVOX.setTypeface(typeface);
            }
        }
        if (strM1530RSAaYbLdHgwGP != null) {
            Api26Impl.m1167RSAaYb(this.f1278zyhKqkFVOX, strM1530RSAaYbLdHgwGP);
        }
        if (strM1530RSAaYbLdHgwGP2 != null) {
            if (i13 >= 24) {
                Api24Impl.m1164EcrQTnpuWeUzy(this.f1278zyhKqkFVOX, Api24Impl.m1165zyhKqkFVOX(strM1530RSAaYbLdHgwGP2));
            } else {
                this.f1278zyhKqkFVOX.setTextLocale(Api21Impl.m1163zyhKqkFVOX(strM1530RSAaYbLdHgwGP2.split(",")[0]));
            }
        }
        this.f1274lCixm.m1211RSAaYbLdHgwGP(attributeSet, i);
        if (ViewUtils.f1819ixm && this.f1274lCixm.m1205fZsNJMl() != 0) {
            int[] iArrM1207lCixm = this.f1274lCixm.m1207lCixm();
            if (iArrM1207lCixm.length > 0) {
                if (Api26Impl.m1169zyhKqkFVOX(this.f1278zyhKqkFVOX) != -1.0f) {
                    Api26Impl.m1166EcrQTnpuWeUzy(this.f1278zyhKqkFVOX, this.f1274lCixm.m1221qkFVOXoBRSAaY(), this.f1274lCixm.m1219jtfZsNJMlC(), this.f1274lCixm.m1215puWeUzyhK(), 0);
                } else {
                    Api26Impl.m1168ixm(this.f1278zyhKqkFVOX, iArrM1207lCixm, 0);
                }
            }
        }
        TintTypedArray tintTypedArrayM1519lCixm = TintTypedArray.m1519lCixm(context, attributeSet, R.styleable.AppCompatTextView);
        int iM1536zyhKq2 = tintTypedArrayM1519lCixm.m1536zyhKq(R.styleable.AppCompatTextView_drawableLeftCompat, -1);
        Drawable drawableM1037ixm = iM1536zyhKq2 != -1 ? appCompatDrawableManagerM1031EcrQTnpuWeUzy.m1037ixm(context, iM1536zyhKq2) : null;
        int iM1536zyhKq3 = tintTypedArrayM1519lCixm.m1536zyhKq(R.styleable.AppCompatTextView_drawableTopCompat, -1);
        Drawable drawableM1037ixm2 = iM1536zyhKq3 != -1 ? appCompatDrawableManagerM1031EcrQTnpuWeUzy.m1037ixm(context, iM1536zyhKq3) : null;
        int iM1536zyhKq4 = tintTypedArrayM1519lCixm.m1536zyhKq(R.styleable.AppCompatTextView_drawableRightCompat, -1);
        Drawable drawableM1037ixm3 = iM1536zyhKq4 != -1 ? appCompatDrawableManagerM1031EcrQTnpuWeUzy.m1037ixm(context, iM1536zyhKq4) : null;
        int iM1536zyhKq5 = tintTypedArrayM1519lCixm.m1536zyhKq(R.styleable.AppCompatTextView_drawableBottomCompat, -1);
        Drawable drawableM1037ixm4 = iM1536zyhKq5 != -1 ? appCompatDrawableManagerM1031EcrQTnpuWeUzy.m1037ixm(context, iM1536zyhKq5) : null;
        int iM1536zyhKq6 = tintTypedArrayM1519lCixm.m1536zyhKq(R.styleable.AppCompatTextView_drawableStartCompat, -1);
        Drawable drawableM1037ixm5 = iM1536zyhKq6 != -1 ? appCompatDrawableManagerM1031EcrQTnpuWeUzy.m1037ixm(context, iM1536zyhKq6) : null;
        int iM1536zyhKq7 = tintTypedArrayM1519lCixm.m1536zyhKq(R.styleable.AppCompatTextView_drawableEndCompat, -1);
        m1160hKqkFVOX(drawableM1037ixm, drawableM1037ixm2, drawableM1037ixm3, drawableM1037ixm4, drawableM1037ixm5, iM1536zyhKq7 != -1 ? appCompatDrawableManagerM1031EcrQTnpuWeUzy.m1037ixm(context, iM1536zyhKq7) : null);
        int i17 = R.styleable.AppCompatTextView_drawableTint;
        if (tintTypedArrayM1519lCixm.m1529DjtfZsNJMl(i17)) {
            TextViewCompat.m5666qkFVOXoBRSAaY(this.f1278zyhKqkFVOX, tintTypedArrayM1519lCixm.m1532ixm(i17));
        }
        int i18 = R.styleable.AppCompatTextView_drawableTintMode;
        if (tintTypedArrayM1519lCixm.m1529DjtfZsNJMl(i18)) {
            TextViewCompat.m5661puWeUzyhK(this.f1278zyhKqkFVOX, DrawableUtils.m1260oBRSAaY(tintTypedArrayM1519lCixm.m1535YbLdHgwGPDjtfZsN(i18, -1), null));
        }
        int iM1538jtfZsNJMlC = tintTypedArrayM1519lCixm.m1538jtfZsNJMlC(R.styleable.AppCompatTextView_firstBaselineToTopHeight, -1);
        int iM1538jtfZsNJMlC2 = tintTypedArrayM1519lCixm.m1538jtfZsNJMlC(R.styleable.AppCompatTextView_lastBaselineToBottomHeight, -1);
        int i19 = R.styleable.AppCompatTextView_lineHeight;
        if (tintTypedArrayM1519lCixm.m1529DjtfZsNJMl(i19)) {
            TypedValue typedValueM1528sNJMlCixm = tintTypedArrayM1519lCixm.m1528sNJMlCixm(i19);
            if (typedValueM1528sNJMlCixm == null || typedValueM1528sNJMlCixm.type != 5) {
                fM1538jtfZsNJMlC = tintTypedArrayM1519lCixm.m1538jtfZsNJMlC(i19, -1);
                iM4765zyhKqkFVOX = -1;
            } else {
                iM4765zyhKqkFVOX = TypedValueCompat.m4765zyhKqkFVOX(typedValueM1528sNJMlCixm.data);
                fM1538jtfZsNJMlC = TypedValue.complexToFloat(typedValueM1528sNJMlCixm.data);
            }
        } else {
            iM4765zyhKqkFVOX = -1;
            fM1538jtfZsNJMlC = -1.0f;
        }
        tintTypedArrayM1519lCixm.m1537AaYbLdHgwGPDjtfZ();
        if (iM1538jtfZsNJMlC != -1) {
            TextViewCompat.m5657lCixm(this.f1278zyhKqkFVOX, iM1538jtfZsNJMlC);
        }
        if (iM1538jtfZsNJMlC2 != -1) {
            TextViewCompat.m5655fZsNJMl(this.f1278zyhKqkFVOX, iM1538jtfZsNJMlC2);
        }
        if (fM1538jtfZsNJMlC != -1.0f) {
            if (iM4765zyhKqkFVOX == -1) {
                TextViewCompat.m5663YbLdHgwGPDjtfZsN(this.f1278zyhKqkFVOX, (int) fM1538jtfZsNJMlC);
            } else {
                TextViewCompat.m5653DjtfZs(this.f1278zyhKqkFVOX, iM4765zyhKqkFVOX, fM1538jtfZsNJMlC);
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m1145ixm(int i, int i2, int i3, int i4) {
        this.f1274lCixm.m1206EcrQTnpuWeU(i, i2, i3, i4);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m1146ixm() {
        this.f1274lCixm.m1216zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m1147EcrQTnpuWeUz() {
        TintInfo tintInfo = this.f1277puWeUzyhK;
        this.f1270EcrQTnpuWeUzy = tintInfo;
        this.f1276ixm = tintInfo;
        this.f1272RSAaYb = tintInfo;
        this.f1282oBRSAaY = tintInfo;
        this.f1280jtfZsNJMlC = tintInfo;
        this.f1281qkFVOXoBRSAaY = tintInfo;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int[] m1148puWeUzyhK() {
        return this.f1274lCixm.m1207lCixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m1149zyhKqkFVOX(Drawable drawable, TintInfo tintInfo) {
        if (drawable == null || tintInfo == null) {
            return;
        }
        AppCompatDrawableManager.m1032lCixm(drawable, tintInfo, this.f1278zyhKqkFVOX.getDrawableState());
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public PorterDuff.Mode m1150YbLdHgwGPDjtfZsN() {
        TintInfo tintInfo = this.f1277puWeUzyhK;
        if (tintInfo != null) {
            return tintInfo.f1685EcrQTnpuWeUzy;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m1151LdHgwGPDjtfZsNJM(Context context, TintTypedArray tintTypedArray) {
        String strM1530RSAaYbLdHgwGP;
        this.f1273fZsNJMl = tintTypedArray.m1535YbLdHgwGPDjtfZsN(R.styleable.TextAppearance_android_textStyle, this.f1273fZsNJMl);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            int iM1535YbLdHgwGPDjtfZsN = tintTypedArray.m1535YbLdHgwGPDjtfZsN(R.styleable.TextAppearance_android_textFontWeight, -1);
            this.f1279YbLdHgwGPDjtfZsN = iM1535YbLdHgwGPDjtfZsN;
            if (iM1535YbLdHgwGPDjtfZsN != -1) {
                this.f1273fZsNJMl &= 2;
            }
        }
        int i2 = R.styleable.TextAppearance_android_fontFamily;
        if (!tintTypedArray.m1529DjtfZsNJMl(i2) && !tintTypedArray.m1529DjtfZsNJMl(R.styleable.TextAppearance_fontFamily)) {
            int i3 = R.styleable.TextAppearance_android_typeface;
            if (tintTypedArray.m1529DjtfZsNJMl(i3)) {
                this.f1275qkFVOXoB = false;
                int iM1535YbLdHgwGPDjtfZsN2 = tintTypedArray.m1535YbLdHgwGPDjtfZsN(i3, 1);
                if (iM1535YbLdHgwGPDjtfZsN2 == 1) {
                    this.f1271DjtfZs = Typeface.SANS_SERIF;
                    return;
                } else if (iM1535YbLdHgwGPDjtfZsN2 == 2) {
                    this.f1271DjtfZs = Typeface.SERIF;
                    return;
                } else {
                    if (iM1535YbLdHgwGPDjtfZsN2 != 3) {
                        return;
                    }
                    this.f1271DjtfZs = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f1271DjtfZs = null;
        int i4 = R.styleable.TextAppearance_fontFamily;
        if (tintTypedArray.m1529DjtfZsNJMl(i4)) {
            i2 = i4;
        }
        final int i5 = this.f1279YbLdHgwGPDjtfZsN;
        final int i6 = this.f1273fZsNJMl;
        if (!context.isRestricted()) {
            final WeakReference weakReference = new WeakReference(this.f1278zyhKqkFVOX);
            try {
                Typeface typefaceM1525fZsNJMl = tintTypedArray.m1525fZsNJMl(i2, this.f1273fZsNJMl, new ResourcesCompat.FontCallback() { // from class: androidx.appcompat.widget.AppCompatTextHelper.1
                    @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
                    public void mo1161jtfZsNJMlC(int i7) {
                    }

                    @Override // androidx.core.content.res.ResourcesCompat.FontCallback
                    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
                    public void mo1162qkFVOXoBRSAaY(Typeface typeface) {
                        int i7;
                        if (Build.VERSION.SDK_INT >= 28 && (i7 = i5) != -1) {
                            typeface = Api28Impl.m1170zyhKqkFVOX(typeface, i7, (i6 & 2) != 0);
                        }
                        AppCompatTextHelper.this.m1152zyhKq(weakReference, typeface);
                    }
                });
                if (typefaceM1525fZsNJMl != null) {
                    if (i < 28 || this.f1279YbLdHgwGPDjtfZsN == -1) {
                        this.f1271DjtfZs = typefaceM1525fZsNJMl;
                    } else {
                        this.f1271DjtfZs = Api28Impl.m1170zyhKqkFVOX(Typeface.create(typefaceM1525fZsNJMl, 0), this.f1279YbLdHgwGPDjtfZsN, (this.f1273fZsNJMl & 2) != 0);
                    }
                }
                this.f1275qkFVOXoB = this.f1271DjtfZs == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f1271DjtfZs != null || (strM1530RSAaYbLdHgwGP = tintTypedArray.m1530RSAaYbLdHgwGP(i2)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f1279YbLdHgwGPDjtfZsN == -1) {
            this.f1271DjtfZs = Typeface.create(strM1530RSAaYbLdHgwGP, this.f1273fZsNJMl);
        } else {
            this.f1271DjtfZs = Api28Impl.m1170zyhKqkFVOX(Typeface.create(strM1530RSAaYbLdHgwGP, 0), this.f1279YbLdHgwGPDjtfZsN, (this.f1273fZsNJMl & 2) != 0);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m1152zyhKq(WeakReference weakReference, final Typeface typeface) {
        if (this.f1275qkFVOXoB) {
            this.f1271DjtfZs = typeface;
            final TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (!textView.isAttachedToWindow()) {
                    textView.setTypeface(typeface, this.f1273fZsNJMl);
                } else {
                    final int i = this.f1273fZsNJMl;
                    textView.post(new Runnable() { // from class: androidx.appcompat.widget.AppCompatTextHelper.2
                        @Override // java.lang.Runnable
                        public void run() {
                            textView.setTypeface(typeface, i);
                        }
                    });
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m1153AaYbLdHgwGPDjtfZ(PorterDuff.Mode mode) {
        if (this.f1277puWeUzyhK == null) {
            this.f1277puWeUzyhK = new TintInfo();
        }
        TintInfo tintInfo = this.f1277puWeUzyhK;
        tintInfo.f1685EcrQTnpuWeUzy = mode;
        tintInfo.f1687ixm = mode != null;
        m1147EcrQTnpuWeUz();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int m1154jtfZsNJMlC() {
        return this.f1274lCixm.m1221qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m1155xm(int i) {
        this.f1274lCixm.m1222OXoBRSAaYbL(i);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m1156qkFVOXoBRSAaY() {
        return this.f1274lCixm.m1215puWeUzyhK();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m1157OXoBRSAaYbL(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        EditorInfoCompat.m5508jtfZsNJMlC(editorInfo, textView.getText());
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m1158zyhKqkFVOX(Context context, int i) {
        String strM1530RSAaYbLdHgwGP;
        TintTypedArray tintTypedArrayM1520ixm = TintTypedArray.m1520ixm(context, i, R.styleable.TextAppearance);
        int i2 = R.styleable.TextAppearance_textAllCaps;
        if (tintTypedArrayM1520ixm.m1529DjtfZsNJMl(i2)) {
            m1142DjtfZsNJMl(tintTypedArrayM1520ixm.m1534zyhKqkFVOX(i2, false));
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = R.styleable.TextAppearance_android_textSize;
        if (tintTypedArrayM1520ixm.m1529DjtfZsNJMl(i4) && tintTypedArrayM1520ixm.m1538jtfZsNJMlC(i4, -1) == 0) {
            this.f1278zyhKqkFVOX.setTextSize(0, 0.0f);
        }
        m1151LdHgwGPDjtfZsNJM(context, tintTypedArrayM1520ixm);
        if (i3 >= 26) {
            int i5 = R.styleable.TextAppearance_fontVariationSettings;
            if (tintTypedArrayM1520ixm.m1529DjtfZsNJMl(i5) && (strM1530RSAaYbLdHgwGP = tintTypedArrayM1520ixm.m1530RSAaYbLdHgwGP(i5)) != null) {
                Api26Impl.m1167RSAaYb(this.f1278zyhKqkFVOX, strM1530RSAaYbLdHgwGP);
            }
        }
        tintTypedArrayM1520ixm.m1537AaYbLdHgwGPDjtfZ();
        Typeface typeface = this.f1271DjtfZs;
        if (typeface != null) {
            this.f1278zyhKqkFVOX.setTypeface(typeface, this.f1273fZsNJMl);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m1159oBRSAaY() {
        return this.f1274lCixm.m1219jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m1160hKqkFVOX(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f1278zyhKqkFVOX.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f1278zyhKqkFVOX;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f1278zyhKqkFVOX.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f1278zyhKqkFVOX.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f1278zyhKqkFVOX.getCompoundDrawables();
        TextView textView2 = this.f1278zyhKqkFVOX;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }
}
