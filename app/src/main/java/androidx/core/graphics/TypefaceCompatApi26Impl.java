package androidx.core.graphics;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.core.content.res.FontResourcesParserCompat;
import androidx.core.provider.FontsContractCompat;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TypefaceCompatApi26Impl extends TypefaceCompatApi21Impl {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Method f4935DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Method f4936fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Method f4937lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Method f4938qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Constructor f4939puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Method f4940YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Class f4941qkFVOXoBRSAaY;

    public TypefaceCompatApi26Impl() {
        Class clsM4304hKqkFVOX;
        Constructor constructorM4298EcrQTnpuWeUz;
        Method methodM4300xm;
        Method methodM4294sNJMlCixm;
        Method methodM4292VOXoBRSAa;
        Method methodM4293lCixm;
        Method methodMo4299AaYbLdHgwGPDjtfZ;
        try {
            clsM4304hKqkFVOX = m4304hKqkFVOX();
            constructorM4298EcrQTnpuWeUz = m4298EcrQTnpuWeUz(clsM4304hKqkFVOX);
            methodM4300xm = m4300xm(clsM4304hKqkFVOX);
            methodM4294sNJMlCixm = m4294sNJMlCixm(clsM4304hKqkFVOX);
            methodM4292VOXoBRSAa = m4292VOXoBRSAa(clsM4304hKqkFVOX);
            methodM4293lCixm = m4293lCixm(clsM4304hKqkFVOX);
            methodMo4299AaYbLdHgwGPDjtfZ = mo4299AaYbLdHgwGPDjtfZ(clsM4304hKqkFVOX);
        } catch (ClassNotFoundException | NoSuchMethodException e) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + e.getClass().getName(), e);
            clsM4304hKqkFVOX = null;
            constructorM4298EcrQTnpuWeUz = null;
            methodM4300xm = null;
            methodM4294sNJMlCixm = null;
            methodM4292VOXoBRSAa = null;
            methodM4293lCixm = null;
            methodMo4299AaYbLdHgwGPDjtfZ = null;
        }
        this.f4941qkFVOXoBRSAaY = clsM4304hKqkFVOX;
        this.f4939puWeUzyhK = constructorM4298EcrQTnpuWeUz;
        this.f4937lCixm = methodM4300xm;
        this.f4936fZsNJMl = methodM4294sNJMlCixm;
        this.f4940YbLdHgwGPDjtfZsN = methodM4292VOXoBRSAa;
        this.f4935DjtfZs = methodM4293lCixm;
        this.f4938qkFVOXoB = methodMo4299AaYbLdHgwGPDjtfZ;
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public Typeface mo4283EcrQTnpuWeUzy(Context context, FontResourcesParserCompat.FontFamilyFilesResourceEntry fontFamilyFilesResourceEntry, Resources resources, int i) {
        if (!m4297ixm()) {
            return super.mo4283EcrQTnpuWeUzy(context, fontFamilyFilesResourceEntry, resources, i);
        }
        Object objM4296RSAaYbLdHgwGP = m4296RSAaYbLdHgwGP();
        if (objM4296RSAaYbLdHgwGP == null) {
            return null;
        }
        FontResourcesParserCompat.FontFileResourceEntry[] fontFileResourceEntryArrM4148zyhKqkFVOX = fontFamilyFilesResourceEntry.m4148zyhKqkFVOX();
        int length = fontFileResourceEntryArrM4148zyhKqkFVOX.length;
        int i2 = 0;
        while (i2 < length) {
            FontResourcesParserCompat.FontFileResourceEntry fontFileResourceEntry = fontFileResourceEntryArrM4148zyhKqkFVOX[i2];
            Context context2 = context;
            if (!m4302zyhKqkFVOX(context2, objM4296RSAaYbLdHgwGP, fontFileResourceEntry.m4152zyhKqkFVOX(), fontFileResourceEntry.m4151ixm(), fontFileResourceEntry.m4154oBRSAaY(), fontFileResourceEntry.m4153jtfZsNJMlC() ? 1 : 0, FontVariationAxis.fromFontVariationSettings(fontFileResourceEntry.m4150RSAaYb()))) {
                m4291EcrQTnpuWeU(objM4296RSAaYbLdHgwGP);
                return null;
            }
            i2++;
            context = context2;
        }
        if (m4295DjtfZsNJMl(objM4296RSAaYbLdHgwGP)) {
            return mo4290DjtfZs(objM4296RSAaYbLdHgwGP);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Typeface mo4290DjtfZs(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.f4941qkFVOXoBRSAaY, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f4938qkFVOXoB.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m4291EcrQTnpuWeU(Object obj) {
        try {
            this.f4935DjtfZs.invoke(obj, null);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Method m4292VOXoBRSAa(Class cls) {
        return cls.getMethod("freeze", null);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public Method m4293lCixm(Class cls) {
        return cls.getMethod("abortCreation", null);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public Method m4294sNJMlCixm(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromBuffer", ByteBuffer.class, cls2, FontVariationAxis[].class, cls2, cls2);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m4295DjtfZsNJMl(Object obj) {
        try {
            return ((Boolean) this.f4940YbLdHgwGPDjtfZsN.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Object m4296RSAaYbLdHgwGP() {
        try {
            return this.f4939puWeUzyhK.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m4297ixm() {
        if (this.f4937lCixm == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        return this.f4937lCixm != null;
    }

    @Override // androidx.core.graphics.TypefaceCompatApi21Impl, androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public Typeface mo4285ixm(Context context, CancellationSignal cancellationSignal, FontsContractCompat.FontInfo[] fontInfoArr, int i) {
        Typeface typefaceMo4290DjtfZs;
        Object obj;
        if (fontInfoArr.length < 1) {
            return null;
        }
        if (!m4297ixm()) {
            FontsContractCompat.FontInfo fontInfoMo4307lCixm = mo4307lCixm(fontInfoArr, i);
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(fontInfoMo4307lCixm.m4643RSAaYb(), "r", cancellationSignal);
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                    }
                    return null;
                }
                try {
                    Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(fontInfoMo4307lCixm.m4646oBRSAaY()).setItalic(fontInfoMo4307lCixm.m4645jtfZsNJMlC()).build();
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return typefaceBuild;
                } catch (Throwable th) {
                    try {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (IOException unused) {
                return null;
            }
        }
        Map mapM4325puWeUzyhK = TypefaceCompatUtil.m4325puWeUzyhK(context, fontInfoArr, cancellationSignal);
        Object objM4296RSAaYbLdHgwGP = m4296RSAaYbLdHgwGP();
        if (objM4296RSAaYbLdHgwGP == null) {
            return null;
        }
        int length = fontInfoArr.length;
        int i2 = 0;
        boolean z = false;
        while (i2 < length) {
            FontsContractCompat.FontInfo fontInfo = fontInfoArr[i2];
            ByteBuffer byteBuffer = (ByteBuffer) mapM4325puWeUzyhK.get(fontInfo.m4643RSAaYb());
            if (byteBuffer == null) {
                obj = objM4296RSAaYbLdHgwGP;
            } else {
                boolean zM4301OXoBRSAaYbL = m4301OXoBRSAaYbL(objM4296RSAaYbLdHgwGP, byteBuffer, fontInfo.m4644ixm(), fontInfo.m4646oBRSAaY(), fontInfo.m4645jtfZsNJMlC() ? 1 : 0);
                obj = objM4296RSAaYbLdHgwGP;
                if (!zM4301OXoBRSAaYbL) {
                    m4291EcrQTnpuWeU(obj);
                    return null;
                }
                z = true;
            }
            i2++;
            objM4296RSAaYbLdHgwGP = obj;
            z = z;
        }
        Object obj2 = objM4296RSAaYbLdHgwGP;
        if (!z) {
            m4291EcrQTnpuWeU(obj2);
            return null;
        }
        if (m4295DjtfZsNJMl(obj2) && (typefaceMo4290DjtfZs = mo4290DjtfZs(obj2)) != null) {
            return Typeface.create(typefaceMo4290DjtfZs, i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Constructor m4298EcrQTnpuWeUz(Class cls) {
        return cls.getConstructor(null);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public Method mo4299AaYbLdHgwGPDjtfZ(Class cls) throws NoSuchMethodException {
        Class cls2 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", Array.newInstance((Class<?>) cls, 1).getClass(), cls2, cls2);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public Method m4300xm(Class cls) {
        Class<?> cls2 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls2, Boolean.TYPE, cls2, cls2, cls2, FontVariationAxis[].class);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m4301OXoBRSAaYbL(Object obj, ByteBuffer byteBuffer, int i, int i2, int i3) {
        try {
            return ((Boolean) this.f4936fZsNJMl.invoke(obj, byteBuffer, Integer.valueOf(i), null, Integer.valueOf(i2), Integer.valueOf(i3))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m4302zyhKqkFVOX(Context context, Object obj, String str, int i, int i2, int i3, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f4937lCixm.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    @Override // androidx.core.graphics.TypefaceCompatBaseImpl
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Typeface mo4303oBRSAaY(Context context, Resources resources, int i, String str, int i2) {
        if (!m4297ixm()) {
            return super.mo4303oBRSAaY(context, resources, i, str, i2);
        }
        Object objM4296RSAaYbLdHgwGP = m4296RSAaYbLdHgwGP();
        if (objM4296RSAaYbLdHgwGP == null) {
            return null;
        }
        if (!m4302zyhKqkFVOX(context, objM4296RSAaYbLdHgwGP, str, 0, -1, -1, null)) {
            m4291EcrQTnpuWeU(objM4296RSAaYbLdHgwGP);
            return null;
        }
        if (m4295DjtfZsNJMl(objM4296RSAaYbLdHgwGP)) {
            return mo4290DjtfZs(objM4296RSAaYbLdHgwGP);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Class m4304hKqkFVOX() {
        return Class.forName("android.graphics.FontFamily");
    }
}
