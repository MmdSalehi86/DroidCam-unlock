package androidx.core.content.res;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import androidx.core.graphics.TypefaceCompat;
import androidx.core.util.ObjectsCompat;
import androidx.core.util.Preconditions;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class ResourcesCompat {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final ThreadLocal f4851zyhKqkFVOX = new ThreadLocal();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final WeakHashMap f4849EcrQTnpuWeUzy = new WeakHashMap(0);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f4850ixm = new Object();

    public static class Api21Impl {
        private Api21Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static Drawable m4180EcrQTnpuWeUzy(Resources resources, int i, int i2, Resources.Theme theme) {
            return resources.getDrawableForDensity(i, i2, theme);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Drawable m4181zyhKqkFVOX(Resources resources, int i, Resources.Theme theme) {
            return resources.getDrawable(i, theme);
        }
    }

    public static class Api23Impl {
        private Api23Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static ColorStateList m4182EcrQTnpuWeUzy(Resources resources, int i, Resources.Theme theme) {
            return resources.getColorStateList(i, theme);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m4183zyhKqkFVOX(Resources resources, int i, Resources.Theme theme) {
            return resources.getColor(i, theme);
        }
    }

    public static class Api29Impl {
        private Api29Impl() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static float m4184zyhKqkFVOX(Resources resources, int i) {
            return resources.getFloat(i);
        }
    }

    public static class ColorStateListCacheEntry {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Configuration f4852EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f4853ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ColorStateList f4854zyhKqkFVOX;

        public ColorStateListCacheEntry(ColorStateList colorStateList, Configuration configuration, Resources.Theme theme) {
            this.f4854zyhKqkFVOX = colorStateList;
            this.f4852EcrQTnpuWeUzy = configuration;
            this.f4853ixm = theme == null ? 0 : theme.hashCode();
        }
    }

    public static final class ColorStateListCacheKey {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Resources.Theme f4855EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Resources f4856zyhKqkFVOX;

        public ColorStateListCacheKey(Resources resources, Resources.Theme theme) {
            this.f4856zyhKqkFVOX = resources;
            this.f4855EcrQTnpuWeUzy = theme;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && ColorStateListCacheKey.class == obj.getClass()) {
                ColorStateListCacheKey colorStateListCacheKey = (ColorStateListCacheKey) obj;
                if (this.f4856zyhKqkFVOX.equals(colorStateListCacheKey.f4856zyhKqkFVOX) && ObjectsCompat.m4736zyhKqkFVOX(this.f4855EcrQTnpuWeUzy, colorStateListCacheKey.f4855EcrQTnpuWeUzy)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ObjectsCompat.m4733EcrQTnpuWeUzy(this.f4856zyhKqkFVOX, this.f4855EcrQTnpuWeUzy);
        }
    }

    public static abstract class FontCallback {
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Handler m4187oBRSAaY(Handler handler) {
            return handler == null ? new Handler(Looper.getMainLooper()) : handler;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final void m4188RSAaYb(final Typeface typeface, Handler handler) {
            m4187oBRSAaY(handler).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.zf
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20415hKqkFVOX.mo1162qkFVOXoBRSAaY(typeface);
                }
            });
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m4189ixm(final int i, Handler handler) {
            m4187oBRSAaY(handler).post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Af
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16496hKqkFVOX.mo1161jtfZsNJMlC(i);
                }
            });
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public abstract void mo1161jtfZsNJMlC(int i);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public abstract void mo1162qkFVOXoBRSAaY(Typeface typeface);
    }

    public static final class ThemeCompat {

        public static class Api23Impl {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public static Method f4857EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public static boolean f4858ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static final Object f4859zyhKqkFVOX = new Object();

            private Api23Impl() {
            }

            /* JADX WARN: Code duplicated, block: B:31:0x0027 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static void m4191zyhKqkFVOX(Resources.Theme theme) {
                Method method;
                synchronized (f4859zyhKqkFVOX) {
                    if (f4858ixm) {
                        method = f4857EcrQTnpuWeUzy;
                        if (method != null) {
                            method.invoke(theme, null);
                        }
                    } else {
                        try {
                            Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            f4857EcrQTnpuWeUzy = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e) {
                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e);
                        }
                        f4858ixm = true;
                        method = f4857EcrQTnpuWeUzy;
                        if (method != null) {
                            try {
                                method.invoke(theme, null);
                            } catch (IllegalAccessException | InvocationTargetException e2) {
                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e2);
                                f4857EcrQTnpuWeUzy = null;
                            }
                        }
                    }
                    throw th;
                }
            }
        }

        public static class Api29Impl {
            private Api29Impl() {
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public static void m4192zyhKqkFVOX(Resources.Theme theme) {
                theme.rebase();
            }
        }

        private ThemeCompat() {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m4190zyhKqkFVOX(Resources.Theme theme) {
            if (Build.VERSION.SDK_INT >= 29) {
                Api29Impl.m4192zyhKqkFVOX(theme);
            } else {
                Api23Impl.m4191zyhKqkFVOX(theme);
            }
        }
    }

    private ResourcesCompat() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x003c, code lost:
    
        if (r2.f4853ixm == r5.hashCode()) goto L22;
     */
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList m4166EcrQTnpuWeUzy(ColorStateListCacheKey colorStateListCacheKey, int i) {
        ColorStateListCacheEntry colorStateListCacheEntry;
        synchronized (f4850ixm) {
            try {
                SparseArray sparseArray = (SparseArray) f4849EcrQTnpuWeUzy.get(colorStateListCacheKey);
                if (sparseArray != null && sparseArray.size() > 0 && (colorStateListCacheEntry = (ColorStateListCacheEntry) sparseArray.get(i)) != null) {
                    if (colorStateListCacheEntry.f4852EcrQTnpuWeUzy.equals(colorStateListCacheKey.f4856zyhKqkFVOX.getConfiguration())) {
                        Resources.Theme theme = colorStateListCacheKey.f4855EcrQTnpuWeUzy;
                        if (theme != null || colorStateListCacheEntry.f4853ixm != 0) {
                            if (theme != null) {
                            }
                        }
                        return colorStateListCacheEntry.f4854zyhKqkFVOX;
                    }
                    sparseArray.remove(i);
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static boolean m4167DjtfZs(Resources resources, int i) {
        TypedValue typedValueM4169fZsNJMl = m4169fZsNJMl();
        resources.getValue(i, typedValueM4169fZsNJMl, true);
        int i2 = typedValueM4169fZsNJMl.type;
        return i2 >= 28 && i2 <= 31;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static ColorStateList m4168RSAaYb(Resources resources, int i, Resources.Theme theme) {
        ColorStateListCacheKey colorStateListCacheKey = new ColorStateListCacheKey(resources, theme);
        ColorStateList colorStateListM4166EcrQTnpuWeUzy = m4166EcrQTnpuWeUzy(colorStateListCacheKey, i);
        if (colorStateListM4166EcrQTnpuWeUzy != null) {
            return colorStateListM4166EcrQTnpuWeUzy;
        }
        ColorStateList colorStateListM4175YbLdHgwGPDjtfZsN = m4175YbLdHgwGPDjtfZsN(resources, i, theme);
        if (colorStateListM4175YbLdHgwGPDjtfZsN == null) {
            return Api23Impl.m4182EcrQTnpuWeUzy(resources, i, theme);
        }
        m4174zyhKqkFVOX(colorStateListCacheKey, i, colorStateListM4175YbLdHgwGPDjtfZsN, theme);
        return colorStateListM4175YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static TypedValue m4169fZsNJMl() {
        ThreadLocal threadLocal = f4851zyhKqkFVOX;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m4170lCixm(Context context, int i, FontCallback fontCallback, Handler handler) {
        Preconditions.m4747puWeUzyhK(fontCallback);
        if (context.isRestricted()) {
            fontCallback.m4189ixm(-4, handler);
        } else {
            m4171qkFVOXoB(context, i, new TypedValue(), 0, fontCallback, handler, false, false);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static Typeface m4171qkFVOXoB(Context context, int i, TypedValue typedValue, int i2, FontCallback fontCallback, Handler handler, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceM4176zyhKq = m4176zyhKq(context, resources, typedValue, i, i2, fontCallback, handler, z, z2);
        if (typefaceM4176zyhKq != null || fontCallback != null || z2) {
            return typefaceM4176zyhKq;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Typeface m4172ixm(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return m4171qkFVOXoB(context, i, new TypedValue(), 0, null, null, false, true);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Typeface m4173puWeUzyhK(Context context, int i, TypedValue typedValue, int i2, FontCallback fontCallback) {
        if (context.isRestricted()) {
            return null;
        }
        return m4171qkFVOXoB(context, i, typedValue, i2, fontCallback, null, true, false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m4174zyhKqkFVOX(ColorStateListCacheKey colorStateListCacheKey, int i, ColorStateList colorStateList, Resources.Theme theme) {
        synchronized (f4850ixm) {
            try {
                WeakHashMap weakHashMap = f4849EcrQTnpuWeUzy;
                SparseArray sparseArray = (SparseArray) weakHashMap.get(colorStateListCacheKey);
                if (sparseArray == null) {
                    sparseArray = new SparseArray();
                    weakHashMap.put(colorStateListCacheKey, sparseArray);
                }
                sparseArray.append(i, new ColorStateListCacheEntry(colorStateList, colorStateListCacheKey.f4856zyhKqkFVOX.getConfiguration(), theme));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00b3  */
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static Typeface m4176zyhKq(Context context, Resources resources, TypedValue typedValue, int i, int i2, FontCallback fontCallback, Handler handler, boolean z, boolean z2) {
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        if (!string.startsWith("res/")) {
            if (fontCallback != null) {
                fontCallback.m4189ixm(-3, handler);
            }
            return null;
        }
        Typeface typefaceM4274jtfZsNJMlC = TypefaceCompat.m4274jtfZsNJMlC(resources, i, string, typedValue.assetCookie, i2);
        if (typefaceM4274jtfZsNJMlC != null) {
            if (fontCallback != null) {
                fontCallback.m4188RSAaYb(typefaceM4274jtfZsNJMlC, handler);
            }
            return typefaceM4274jtfZsNJMlC;
        }
        if (z2) {
            return null;
        }
        try {
            if (!string.toLowerCase().endsWith(".xml")) {
                Typeface typefaceM4271RSAaYb = TypefaceCompat.m4271RSAaYb(context, resources, i, string, typedValue.assetCookie, i2);
                if (fontCallback != null) {
                    if (typefaceM4271RSAaYb != null) {
                        fontCallback.m4188RSAaYb(typefaceM4271RSAaYb, handler);
                        return typefaceM4271RSAaYb;
                    }
                    fontCallback.m4189ixm(-3, handler);
                }
                return typefaceM4271RSAaYb;
            }
            FontResourcesParserCompat.FamilyResourceEntry familyResourceEntryM4139EcrQTnpuWeUzy = FontResourcesParserCompat.m4139EcrQTnpuWeUzy(resources.getXml(i), resources);
            if (familyResourceEntryM4139EcrQTnpuWeUzy == null) {
                Log.e("ResourcesCompat", "Failed to find font-family tag");
                if (fontCallback != null) {
                    fontCallback.m4189ixm(-3, handler);
                }
                return null;
            }
            try {
                return TypefaceCompat.m4272ixm(context, familyResourceEntryM4139EcrQTnpuWeUzy, resources, i, string, typedValue.assetCookie, i2, fontCallback, handler, z);
            } catch (IOException e) {
                e = e;
                string = string;
                Log.e("ResourcesCompat", "Failed to read xml resource " + string, e);
                if (fontCallback != null) {
                    fontCallback.m4189ixm(-3, handler);
                }
                return null;
            } catch (XmlPullParserException e2) {
                e = e2;
                string = string;
                Log.e("ResourcesCompat", "Failed to parse xml resource " + string, e);
                if (fontCallback != null) {
                    fontCallback.m4189ixm(-3, handler);
                }
                return null;
            }
        } catch (IOException e3) {
            e = e3;
        } catch (XmlPullParserException e4) {
            e = e4;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Drawable m4177jtfZsNJMlC(Resources resources, int i, int i2, Resources.Theme theme) {
        return Api21Impl.m4180EcrQTnpuWeUzy(resources, i, i2, theme);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static Typeface m4178qkFVOXoBRSAaY(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return m4171qkFVOXoB(context, i, new TypedValue(), 0, null, null, false, false);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Drawable m4179oBRSAaY(Resources resources, int i, Resources.Theme theme) {
        return Api21Impl.m4181zyhKqkFVOX(resources, i, theme);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static ColorStateList m4175YbLdHgwGPDjtfZsN(Resources resources, int i, Resources.Theme theme) {
        if (m4167DjtfZs(resources, i)) {
            return null;
        }
        try {
            return ColorStateListInflaterCompat.m4123zyhKqkFVOX(resources, resources.getXml(i), theme);
        } catch (Exception e) {
            Log.w(dlDaqGe.dBkdTaryLk, "Failed to inflate ColorStateList, leaving it to the framework", e);
            return null;
        }
    }
}
