package com.google.android.gms.internal.measurement;

import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzoo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Class f46712EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzon f46713RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean f46714ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final boolean f46715puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Unsafe f46716zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final boolean f46717jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final long f46718qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean f46719oBRSAaY;

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    static {
        boolean z;
        boolean z2;
        zzon zzonVar;
        Unsafe unsafeM43621xm = m43621xm();
        f46716zyhKqkFVOX = unsafeM43621xm;
        int i = zzku.f46518zyhKqkFVOX;
        f46712EcrQTnpuWeUzy = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zM43607sNJMlCixm = m43607sNJMlCixm(cls);
        f46714ixm = zM43607sNJMlCixm;
        Class<?> cls2 = Integer.TYPE;
        boolean zM43607sNJMlCixm2 = m43607sNJMlCixm(cls2);
        zzon zzolVar = null;
        if (unsafeM43621xm != null) {
            if (zM43607sNJMlCixm) {
                zzolVar = new zzom(unsafeM43621xm);
            } else if (zM43607sNJMlCixm2) {
                zzolVar = new zzol(unsafeM43621xm);
            }
        }
        f46713RSAaYb = zzolVar;
        if (zzolVar == null) {
            z = false;
        } else {
            try {
                Class<?> cls3 = zzolVar.f46711zyhKqkFVOX.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (m43597EcrQTnpuWeUzy() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                m43626jtfZsNJMlC(th);
            }
        }
        f46719oBRSAaY = z;
        zzon zzonVar2 = f46713RSAaYb;
        if (zzonVar2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = zzonVar2.f46711zyhKqkFVOX.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z2 = true;
            } catch (Throwable th2) {
                m43626jtfZsNJMlC(th2);
                z2 = false;
            }
        }
        f46717jtfZsNJMlC = z2;
        f46718qkFVOXoBRSAaY = m43605zyhKqkFVO(byte[].class);
        m43605zyhKqkFVO(boolean[].class);
        m43615zyhKqkFVOX(boolean[].class);
        m43605zyhKqkFVO(int[].class);
        m43615zyhKqkFVOX(int[].class);
        m43605zyhKqkFVO(long[].class);
        m43615zyhKqkFVOX(long[].class);
        m43605zyhKqkFVO(float[].class);
        m43615zyhKqkFVOX(float[].class);
        m43605zyhKqkFVO(double[].class);
        m43615zyhKqkFVOX(double[].class);
        m43605zyhKqkFVO(Object[].class);
        m43615zyhKqkFVOX(Object[].class);
        Field fieldM43597EcrQTnpuWeUzy = m43597EcrQTnpuWeUzy();
        if (fieldM43597EcrQTnpuWeUzy != null && (zzonVar = f46713RSAaYb) != null) {
            zzonVar.f46711zyhKqkFVOX.objectFieldOffset(fieldM43597EcrQTnpuWeUzy);
        }
        f46715puWeUzyhK = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzoo() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Field m43597EcrQTnpuWeUzy() {
        int i = zzku.f46518zyhKqkFVOX;
        Field fieldM43612ixm = m43612ixm(Buffer.class, "effectiveDirectAddress");
        if (fieldM43612ixm != null) {
            return fieldM43612ixm;
        }
        Field fieldM43612ixm2 = m43612ixm(Buffer.class, "address");
        if (fieldM43612ixm2 == null || fieldM43612ixm2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM43612ixm2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m43598DjtfZs(Object obj, long j, long j2) {
        f46713RSAaYb.f46711zyhKqkFVOX.putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m43599RSAaYb(Object obj, long j, byte b) {
        Unsafe unsafe = f46713RSAaYb.f46711zyhKqkFVOX;
        long j2 = (-4) & j;
        int i = unsafe.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i2) | (i & (~(255 << i2))));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m43600fZsNJMl(Object obj, long j, int i) {
        f46713RSAaYb.f46711zyhKqkFVOX.putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m43601EcrQTnpuWeU(Object obj, long j, float f) {
        f46713RSAaYb.mo43596oBRSAaY(obj, j, f);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m43602lCixm(Object obj, long j) {
        return f46713RSAaYb.f46711zyhKqkFVOX.getInt(obj, j);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static /* synthetic */ boolean m43603VOXoBRSAa(Object obj, long j) {
        return ((byte) ((f46713RSAaYb.f46711zyhKqkFVOX.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m43605zyhKqkFVO(Class cls) {
        if (f46717jtfZsNJMlC) {
            return f46713RSAaYb.f46711zyhKqkFVOX.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static void m43606lCixm(byte[] bArr, long j, byte b) {
        f46713RSAaYb.mo43593zyhKqkFVOX(bArr, f46718qkFVOXoBRSAaY + j, b);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static Object m43608DjtfZsNJMl(Object obj, long j) {
        return f46713RSAaYb.f46711zyhKqkFVOX.getObject(obj, j);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static float m43609RSAaYbLdHgwGP(Object obj, long j) {
        return f46713RSAaYb.mo43591RSAaYb(obj, j);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m43610qkFVOXoB(Object obj, long j) {
        return f46713RSAaYb.mo43590EcrQTnpuWeUzy(obj, j);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m43611ixm(Object obj, long j, Object obj2) {
        f46713RSAaYb.f46711zyhKqkFVOX.putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Field m43612ixm(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static /* synthetic */ boolean m43613EcrQTnpuWeUz(Object obj, long j) {
        return ((byte) ((f46713RSAaYb.f46711zyhKqkFVOX.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Object m43614puWeUzyhK(Class cls) {
        try {
            return f46716zyhKqkFVOX.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m43615zyhKqkFVOX(Class cls) {
        if (f46717jtfZsNJMlC) {
            return f46713RSAaYb.f46711zyhKqkFVOX.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static long m43616YbLdHgwGPDjtfZsN(Object obj, long j) {
        return f46713RSAaYb.f46711zyhKqkFVOX.getLong(obj, j);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m43618zyhKq(Object obj, long j, boolean z) {
        f46713RSAaYb.mo43592ixm(obj, j, z);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static boolean m43620jtfZsNJMlC() {
        return f46717jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static Unsafe m43621xm() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzok());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m43622qkFVOXoBRSAaY() {
        return f46719oBRSAaY;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m43623OXoBRSAaYbL(Object obj, long j, double d) {
        f46713RSAaYb.mo43595qkFVOXoBRSAaY(obj, j, d);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static double m43624zyhKqkFVOX(Object obj, long j) {
        return f46713RSAaYb.mo43594jtfZsNJMlC(obj, j);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m43625oBRSAaY(Object obj, long j, byte b) {
        Unsafe unsafe = f46713RSAaYb.f46711zyhKqkFVOX;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i) | (unsafe.getInt(obj, j2) & (~(255 << i))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static boolean m43607sNJMlCixm(Class cls) {
        int i = zzku.f46518zyhKqkFVOX;
        try {
            Class cls2 = f46712EcrQTnpuWeUzy;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod(xcsxTCsNzokgj.QtnfzSYmLRUKRpc, cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static /* synthetic */ void m43626jtfZsNJMlC(Throwable th) {
        Logger.getLogger(zzoo.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", heJnkK.TTXhODdO.concat(th.toString()));
    }
}
