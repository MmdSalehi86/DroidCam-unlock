package androidx.core.graphics;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.CancellationSignal;
import android.util.Log;
import androidx.collection.SimpleArrayMap;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class TypefaceCompatApi24Impl extends TypefaceCompatBaseImpl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Class f4931EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Method f4932RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Constructor f4933ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Method f4934oBRSAaY;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class<?> cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi24Impl", e.getClass().getName(), e);
            cls = null;
            method = null;
            method2 = null;
        }
        f4933ixm = constructor;
        f4931EcrQTnpuWeUzy = cls;
        f4932RSAaYb = method2;
        f4934oBRSAaY = method;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    private static Typeface m4286DjtfZs(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f4931EcrQTnpuWeUzy, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f4934oBRSAaY.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m4287qkFVOXoB() {
        Method method = f4932RSAaYb;
        if (method == null) {
            Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
        }
        return method != null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m4288YbLdHgwGPDjtfZsN(Object obj, ByteBuffer byteBuffer, int i, int i2, boolean z) {
        try {
            return ((Boolean) f4932RSAaYb.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private static Object m4289zyhKq() {
        try {
            return f4933ixm.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Typeface mo4283EcrQTnpuWeUzy(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        Object objM4289zyhKq = m4289zyhKq();
        if (objM4289zyhKq == null) {
            return null;
        }
        for (FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry : fontFamilyFilesResourceEntry.m4148zyhKqkFVOX()) {
            ByteBuffer byteBufferM4322EcrQTnpuWeUzy = TypefaceCompatUtil.m4322EcrQTnpuWeUzy(context, resources, fontFileResourceEntry.m4149EcrQTnpuWeUzy());
            if (byteBufferM4322EcrQTnpuWeUzy == null || !m4288YbLdHgwGPDjtfZsN(objM4289zyhKq, byteBufferM4322EcrQTnpuWeUzy, fontFileResourceEntry.m4151ixm(), fontFileResourceEntry.m4154oBRSAaY(), fontFileResourceEntry.m4153jtfZsNJMlC())) {
                return null;
            }
        }
        return m4286DjtfZs(objM4289zyhKq);
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Typeface mo4285ixm(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        Object objM4289zyhKq = m4289zyhKq();
        if (objM4289zyhKq == null) {
            return null;
        }
        SimpleArrayMap simpleArrayMap = new SimpleArrayMap();
        for (FontsContractCompat.FontInfo fontInfo : fontInfoArr) {
            Uri uriM4643RSAaYb = fontInfo.m4643RSAaYb();
            ByteBuffer byteBufferM4327jtfZsNJMlC = (ByteBuffer) simpleArrayMap.get(uriM4643RSAaYb);
            if (byteBufferM4327jtfZsNJMlC == null) {
                byteBufferM4327jtfZsNJMlC = TypefaceCompatUtil.m4327jtfZsNJMlC(context, cancellationSignal, uriM4643RSAaYb);
                simpleArrayMap.put(uriM4643RSAaYb, byteBufferM4327jtfZsNJMlC);
            }
            if (byteBufferM4327jtfZsNJMlC == null || !m4288YbLdHgwGPDjtfZsN(objM4289zyhKq, byteBufferM4327jtfZsNJMlC, fontInfo.m4644ixm(), fontInfo.m4646oBRSAaY(), fontInfo.m4645jtfZsNJMlC())) {
                return null;
            }
        }
        Typeface typefaceM4286DjtfZs = m4286DjtfZs(objM4289zyhKq);
        if (typefaceM4286DjtfZs == null) {
            return null;
        }
        return Typeface.create(typefaceM4286DjtfZs, i);
    }
}
