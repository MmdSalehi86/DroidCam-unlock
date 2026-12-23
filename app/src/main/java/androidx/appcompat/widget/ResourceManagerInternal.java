package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.graphics.drawable.AnimatedStateListDrawableCompat;
import androidx.appcompat.resources.Compatibility;
import androidx.appcompat.resources.R;
import androidx.collection.LongSparseArray;
import androidx.collection.LruCache;
import androidx.collection.SimpleArrayMap;
import androidx.collection.SparseArrayCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.vectordrawable.graphics.drawable.AnimatedVectorDrawableCompat;
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class ResourceManagerInternal {

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static ResourceManagerInternal f1468lCixm;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public SimpleArrayMap f1470EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final WeakHashMap f1471RSAaYb = new WeakHashMap(0);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public SparseArrayCompat f1472ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public WeakHashMap f1473zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f1474jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ResourceManagerHooks f1475qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public TypedValue f1476oBRSAaY;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final PorterDuff.Mode f1469puWeUzyhK = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final ColorFilterLruCache f1467fZsNJMl = new ColorFilterLruCache(6);

    public static class AsldcInflateDelegate implements InflateDelegate {
        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Drawable mo1389zyhKqkFVOX(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return AnimatedStateListDrawableCompat.m561qkFVOXoB(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }

    public static class AvdcInflateDelegate implements InflateDelegate {
        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Drawable mo1389zyhKqkFVOX(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return AnimatedVectorDrawableCompat.m15232EcrQTnpuWeUzy(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    public static class ColorFilterLruCache extends LruCache<Integer, PorterDuffColorFilter> {
        public ColorFilterLruCache(int i) {
            super(i);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static int m1390fZsNJMl(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public PorterDuffColorFilter m1391DjtfZs(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) m2025RSAaYb(Integer.valueOf(m1390fZsNJMl(i, mode)), porterDuffColorFilter);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public PorterDuffColorFilter m1392YbLdHgwGPDjtfZsN(int i, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) m2027ixm(Integer.valueOf(m1390fZsNJMl(i, mode)));
        }
    }

    public static class DrawableDelegate implements InflateDelegate {
        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Drawable mo1389zyhKqkFVOX(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) DrawableDelegate.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    Compatibility.Api21Impl.m632ixm(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e);
                }
            }
            return null;
        }
    }

    public interface InflateDelegate {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        Drawable mo1389zyhKqkFVOX(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    public interface ResourceManagerHooks {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        PorterDuff.Mode mo1040EcrQTnpuWeUzy(int i);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        ColorStateList mo1042RSAaYb(Context context, int i);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        Drawable mo1046ixm(ResourceManagerInternal resourceManagerInternal, Context context, int i);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        boolean mo1048zyhKqkFVOX(Context context, int i, Drawable drawable);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        boolean mo1052oBRSAaY(Context context, int i, Drawable drawable);
    }

    public static class VdcInflateDelegate implements InflateDelegate {
        @Override // androidx.appcompat.widget.ResourceManagerInternal.InflateDelegate
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Drawable mo1389zyhKqkFVOX(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return VectorDrawableCompat.m15264ixm(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static synchronized PorterDuffColorFilter m1365DjtfZs(int i, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM1392YbLdHgwGPDjtfZsN;
        ColorFilterLruCache colorFilterLruCache = f1467fZsNJMl;
        porterDuffColorFilterM1392YbLdHgwGPDjtfZsN = colorFilterLruCache.m1392YbLdHgwGPDjtfZsN(i, mode);
        if (porterDuffColorFilterM1392YbLdHgwGPDjtfZsN == null) {
            porterDuffColorFilterM1392YbLdHgwGPDjtfZsN = new PorterDuffColorFilter(i, mode);
            colorFilterLruCache.m1391DjtfZs(i, mode, porterDuffColorFilterM1392YbLdHgwGPDjtfZsN);
        }
        return porterDuffColorFilterM1392YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m1366EcrQTnpuWeU(ResourceManagerInternal resourceManagerInternal) {
        if (Build.VERSION.SDK_INT < 24) {
            resourceManagerInternal.m1382zyhKqkFVOX("vector", new VdcInflateDelegate());
            resourceManagerInternal.m1382zyhKqkFVOX("animated-vector", new AvdcInflateDelegate());
            resourceManagerInternal.m1382zyhKqkFVOX("animated-selector", new AsldcInflateDelegate());
            resourceManagerInternal.m1382zyhKqkFVOX("drawable", new DrawableDelegate());
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static void m1367sNJMlCixm(Drawable drawable, TintInfo tintInfo, int[] iArr) {
        int[] state = drawable.getState();
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z = tintInfo.f1686RSAaYb;
        if (z || tintInfo.f1687ixm) {
            drawable.setColorFilter(m1369qkFVOXoBRSAaY(z ? tintInfo.f1688zyhKqkFVOX : null, tintInfo.f1687ixm ? tintInfo.f1685EcrQTnpuWeUzy : f1469puWeUzyhK, iArr));
        } else {
            drawable.clearColorFilter();
        }
        if (Build.VERSION.SDK_INT <= 23) {
            drawable.invalidateSelf();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static synchronized ResourceManagerInternal m1368puWeUzyhK() {
        try {
            if (f1468lCixm == null) {
                ResourceManagerInternal resourceManagerInternal = new ResourceManagerInternal();
                f1468lCixm = resourceManagerInternal;
                m1366EcrQTnpuWeU(resourceManagerInternal);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f1468lCixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static PorterDuffColorFilter m1369qkFVOXoBRSAaY(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m1365DjtfZs(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static boolean m1370zyhKqkFVOX(Drawable drawable) {
        return (drawable instanceof VectorDrawableCompat) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static long m1371oBRSAaY(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized boolean m1372EcrQTnpuWeUzy(Context context, long j, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            LongSparseArray longSparseArray = (LongSparseArray) this.f1471RSAaYb.get(context);
            if (longSparseArray == null) {
                longSparseArray = new LongSparseArray();
                this.f1471RSAaYb.put(context, longSparseArray);
            }
            longSparseArray.m2015qkFVOXoB(j, new WeakReference(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m1373RSAaYb(Context context) {
        if (this.f1474jtfZsNJMlC) {
            return;
        }
        this.f1474jtfZsNJMlC = true;
        Drawable drawableM1374fZsNJMl = m1374fZsNJMl(context, R.drawable.abc_vector_test);
        if (drawableM1374fZsNJMl == null || !m1370zyhKqkFVOX(drawableM1374fZsNJMl)) {
            this.f1474jtfZsNJMlC = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public synchronized Drawable m1374fZsNJMl(Context context, int i) {
        return m1383YbLdHgwGPDjtfZsN(context, i, false);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final synchronized Drawable m1375lCixm(Context context, long j) {
        LongSparseArray longSparseArray = (LongSparseArray) this.f1471RSAaYb.get(context);
        if (longSparseArray == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) longSparseArray.m2020jtfZsNJMlC(j);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            longSparseArray.m2019zyhKq(j);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public synchronized void m1376lCixm(ResourceManagerHooks resourceManagerHooks) {
        this.f1475qkFVOXoBRSAaY = resourceManagerHooks;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public synchronized void m1377DjtfZsNJMl(Context context) {
        LongSparseArray longSparseArray = (LongSparseArray) this.f1471RSAaYb.get(context);
        if (longSparseArray != null) {
            longSparseArray.m2009EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public PorterDuff.Mode m1378RSAaYbLdHgwGP(int i) {
        ResourceManagerHooks resourceManagerHooks = this.f1475qkFVOXoBRSAaY;
        if (resourceManagerHooks == null) {
            return null;
        }
        return resourceManagerHooks.mo1040EcrQTnpuWeUzy(i);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public synchronized ColorStateList m1379qkFVOXoB(Context context, int i) {
        ColorStateList colorStateListM1384zyhKq;
        colorStateListM1384zyhKq = m1384zyhKq(context, i);
        if (colorStateListM1384zyhKq == null) {
            ResourceManagerHooks resourceManagerHooks = this.f1475qkFVOXoBRSAaY;
            colorStateListM1384zyhKq = resourceManagerHooks == null ? null : resourceManagerHooks.mo1042RSAaYb(context, i);
            if (colorStateListM1384zyhKq != null) {
                m1381ixm(context, i, colorStateListM1384zyhKq);
            }
        }
        return colorStateListM1384zyhKq;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public synchronized Drawable m1380ixm(Context context, VectorEnabledTintResources vectorEnabledTintResources, int i) {
        try {
            Drawable drawableM1388OXoBRSAaYbL = m1388OXoBRSAaYbL(context, i);
            if (drawableM1388OXoBRSAaYbL == null) {
                drawableM1388OXoBRSAaYbL = vectorEnabledTintResources.m1393zyhKqkFVOX(i);
            }
            if (drawableM1388OXoBRSAaYbL == null) {
                return null;
            }
            return m1387xm(context, i, false, drawableM1388OXoBRSAaYbL);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m1381ixm(Context context, int i, ColorStateList colorStateList) {
        if (this.f1473zyhKqkFVOX == null) {
            this.f1473zyhKqkFVOX = new WeakHashMap();
        }
        SparseArrayCompat sparseArrayCompat = (SparseArrayCompat) this.f1473zyhKqkFVOX.get(context);
        if (sparseArrayCompat == null) {
            sparseArrayCompat = new SparseArrayCompat();
            this.f1473zyhKqkFVOX.put(context, sparseArrayCompat);
        }
        sparseArrayCompat.m2219zyhKqkFVOX(i, colorStateList);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m1382zyhKqkFVOX(String str, InflateDelegate inflateDelegate) {
        if (this.f1470EcrQTnpuWeUzy == null) {
            this.f1470EcrQTnpuWeUzy = new SimpleArrayMap();
        }
        this.f1470EcrQTnpuWeUzy.put(str, inflateDelegate);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public synchronized Drawable m1383YbLdHgwGPDjtfZsN(Context context, int i, boolean z) {
        Drawable drawableM1388OXoBRSAaYbL;
        try {
            m1373RSAaYb(context);
            drawableM1388OXoBRSAaYbL = m1388OXoBRSAaYbL(context, i);
            if (drawableM1388OXoBRSAaYbL == null) {
                drawableM1388OXoBRSAaYbL = m1386jtfZsNJMlC(context, i);
            }
            if (drawableM1388OXoBRSAaYbL == null) {
                drawableM1388OXoBRSAaYbL = ContextCompat.m4036oBRSAaY(context, i);
            }
            if (drawableM1388OXoBRSAaYbL != null) {
                drawableM1388OXoBRSAaYbL = m1387xm(context, i, z, drawableM1388OXoBRSAaYbL);
            }
            if (drawableM1388OXoBRSAaYbL != null) {
                DrawableUtils.m1256EcrQTnpuWeUzy(drawableM1388OXoBRSAaYbL);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableM1388OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final ColorStateList m1384zyhKq(Context context, int i) {
        SparseArrayCompat sparseArrayCompat;
        WeakHashMap weakHashMap = this.f1473zyhKqkFVOX;
        if (weakHashMap == null || (sparseArrayCompat = (SparseArrayCompat) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) sparseArrayCompat.m2214RSAaYb(i);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean m1385AaYbLdHgwGPDjtfZ(Context context, int i, Drawable drawable) {
        ResourceManagerHooks resourceManagerHooks = this.f1475qkFVOXoBRSAaY;
        return resourceManagerHooks != null && resourceManagerHooks.mo1048zyhKqkFVOX(context, i, drawable);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Drawable m1386jtfZsNJMlC(Context context, int i) {
        if (this.f1476oBRSAaY == null) {
            this.f1476oBRSAaY = new TypedValue();
        }
        TypedValue typedValue = this.f1476oBRSAaY;
        context.getResources().getValue(i, typedValue, true);
        long jM1371oBRSAaY = m1371oBRSAaY(typedValue);
        Drawable drawableM1375lCixm = m1375lCixm(context, jM1371oBRSAaY);
        if (drawableM1375lCixm != null) {
            return drawableM1375lCixm;
        }
        ResourceManagerHooks resourceManagerHooks = this.f1475qkFVOXoBRSAaY;
        Drawable drawableMo1046ixm = resourceManagerHooks == null ? null : resourceManagerHooks.mo1046ixm(this, context, i);
        if (drawableMo1046ixm != null) {
            drawableMo1046ixm.setChangingConfigurations(typedValue.changingConfigurations);
            m1372EcrQTnpuWeUzy(context, jM1371oBRSAaY, drawableMo1046ixm);
        }
        return drawableMo1046ixm;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final Drawable m1387xm(Context context, int i, boolean z, Drawable drawable) {
        ColorStateList colorStateListM1379qkFVOXoB = m1379qkFVOXoB(context, i);
        if (colorStateListM1379qkFVOXoB != null) {
            Drawable drawableM4345OXoBRSAaYbL = DrawableCompat.m4345OXoBRSAaYbL(drawable.mutate());
            DrawableCompat.m4336RSAaYbLdHgwGP(drawableM4345OXoBRSAaYbL, colorStateListM1379qkFVOXoB);
            PorterDuff.Mode modeM1378RSAaYbLdHgwGP = m1378RSAaYbLdHgwGP(i);
            if (modeM1378RSAaYbLdHgwGP != null) {
                DrawableCompat.m4334EcrQTnpuWeU(drawableM4345OXoBRSAaYbL, modeM1378RSAaYbLdHgwGP);
            }
            return drawableM4345OXoBRSAaYbL;
        }
        ResourceManagerHooks resourceManagerHooks = this.f1475qkFVOXoBRSAaY;
        if ((resourceManagerHooks == null || !resourceManagerHooks.mo1052oBRSAaY(context, i, drawable)) && !m1385AaYbLdHgwGPDjtfZ(context, i, drawable) && z) {
            return null;
        }
        return drawable;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Drawable m1388OXoBRSAaYbL(Context context, int i) {
        int next;
        SimpleArrayMap simpleArrayMap = this.f1470EcrQTnpuWeUzy;
        if (simpleArrayMap == null || simpleArrayMap.isEmpty()) {
            return null;
        }
        SparseArrayCompat sparseArrayCompat = this.f1472ixm;
        if (sparseArrayCompat != null) {
            String str = (String) sparseArrayCompat.m2214RSAaYb(i);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f1470EcrQTnpuWeUzy.get(str) == null)) {
                return null;
            }
        } else {
            this.f1472ixm = new SparseArrayCompat();
        }
        if (this.f1476oBRSAaY == null) {
            this.f1476oBRSAaY = new TypedValue();
        }
        TypedValue typedValue = this.f1476oBRSAaY;
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        long jM1371oBRSAaY = m1371oBRSAaY(typedValue);
        Drawable drawableM1375lCixm = m1375lCixm(context, jM1371oBRSAaY);
        if (drawableM1375lCixm != null) {
            return drawableM1375lCixm;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f1472ixm.m2219zyhKqkFVOX(i, name);
                InflateDelegate inflateDelegate = (InflateDelegate) this.f1470EcrQTnpuWeUzy.get(name);
                if (inflateDelegate != null) {
                    drawableM1375lCixm = inflateDelegate.mo1389zyhKqkFVOX(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM1375lCixm != null) {
                    drawableM1375lCixm.setChangingConfigurations(typedValue.changingConfigurations);
                    m1372EcrQTnpuWeUzy(context, jM1371oBRSAaY, drawableM1375lCixm);
                }
            } catch (Exception e) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e);
            }
        }
        if (drawableM1375lCixm == null) {
            this.f1472ixm.m2219zyhKqkFVOX(i, "appcompat_skip_skip");
        }
        return drawableM1375lCixm;
    }
}
