package com.google.android.gms.internal.consent_sdk;

import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzsw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Class f45932EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzsv f45933RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean f45934ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final boolean f45935puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Unsafe f45936zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final boolean f45937jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final long f45938qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean f45939oBRSAaY;

    private zzsw() {
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static Unsafe m42101DjtfZs() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzss());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m42102RSAaYb(Object obj, long j, byte b) {
        Unsafe unsafe = f45933RSAaYb.f45931zyhKqkFVOX;
        long j2 = (-4) & j;
        int i = unsafe.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i2) | (i & (~(255 << i2))));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Object m42103fZsNJMl(Class cls) {
        try {
            return f45936zyhKqkFVOX.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static long m42105lCixm(Object obj, long j) {
        return f45933RSAaYb.f45931zyhKqkFVOX.getLong(obj, j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static boolean m42106VOXoBRSAa(Class cls) {
        int i = zzpc.f45747zyhKqkFVOX;
        try {
            Class cls2 = f45932EcrQTnpuWeUzy;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static boolean m42107RSAaY(Object obj, long j) {
        return f45933RSAaYb.mo42098qkFVOXoBRSAaY(obj, j);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m42108zyhKqkFVO(Class cls) {
        if (f45937jtfZsNJMlC) {
            return f45933RSAaYb.f45931zyhKqkFVOX.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static void m42109lCixm(Object obj, long j, float f) {
        f45933RSAaYb.mo42097jtfZsNJMlC(obj, j, f);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static void m42110sNJMlCixm(Object obj, long j, long j2) {
        f45933RSAaYb.f45931zyhKqkFVOX.putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m42111DjtfZsNJMl(byte[] bArr, long j, byte b) {
        f45933RSAaYb.mo42094RSAaYb(bArr, f45938qkFVOXoBRSAaY + j, b);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m42113qkFVOXoB(Throwable th) {
        Logger.getLogger(zzsw.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m42114ixm(Object obj, long j, double d) {
        f45933RSAaYb.mo42099oBRSAaY(obj, j, d);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Field m42115ixm(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ boolean m42116EcrQTnpuWeUz(Object obj, long j) {
        return ((byte) ((f45933RSAaYb.f45931zyhKqkFVOX.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m42117puWeUzyhK(Object obj, long j) {
        return f45933RSAaYb.f45931zyhKqkFVOX.getInt(obj, j);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m42118zyhKqkFVOX(Class cls) {
        if (f45937jtfZsNJMlC) {
            return f45933RSAaYb.f45931zyhKqkFVOX.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Object m42119YbLdHgwGPDjtfZsN(Object obj, long j) {
        return f45933RSAaYb.f45931zyhKqkFVOX.getObject(obj, j);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static boolean m42120LdHgwGPDjtfZsNJM() {
        return f45937jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static void m42122AaYbLdHgwGPDjtfZ(Object obj, long j, Object obj2) {
        f45933RSAaYb.f45931zyhKqkFVOX.putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static double m42123jtfZsNJMlC(Object obj, long j) {
        return f45933RSAaYb.mo42096zyhKqkFVOX(obj, j);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static void m42124xm(Object obj, long j, int i) {
        f45933RSAaYb.f45931zyhKqkFVOX.putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static float m42125qkFVOXoBRSAaY(Object obj, long j) {
        return f45933RSAaYb.mo42093EcrQTnpuWeUzy(obj, j);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m42126OXoBRSAaYbL(Object obj, long j, boolean z) {
        f45933RSAaYb.mo42095ixm(obj, j, z);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m42128oBRSAaY(Object obj, long j, byte b) {
        Unsafe unsafe = f45933RSAaYb.f45931zyhKqkFVOX;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i) | (unsafe.getInt(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static boolean m42129jtfZsNJMlC() {
        return f45939oBRSAaY;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ boolean m42130hKqkFVOX(Object obj, long j) {
        return ((byte) ((f45933RSAaYb.f45931zyhKqkFVOX.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    static {
        boolean z;
        boolean z2;
        zzsv zzsvVar;
        Unsafe unsafeM42101DjtfZs = m42101DjtfZs();
        f45936zyhKqkFVOX = unsafeM42101DjtfZs;
        int i = zzpc.f45747zyhKqkFVOX;
        f45932EcrQTnpuWeUzy = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zM42106VOXoBRSAa = m42106VOXoBRSAa(cls);
        f45934ixm = zM42106VOXoBRSAa;
        Class<?> cls2 = Integer.TYPE;
        boolean zM42106VOXoBRSAa2 = m42106VOXoBRSAa(cls2);
        zzsv zzstVar = null;
        if (unsafeM42101DjtfZs != null) {
            if (zM42106VOXoBRSAa) {
                zzstVar = new zzsu(unsafeM42101DjtfZs);
            } else if (zM42106VOXoBRSAa2) {
                zzstVar = new zzst(unsafeM42101DjtfZs);
            }
        }
        f45933RSAaYb = zzstVar;
        String str = SpZuYIVeht.JTIuPb;
        if (zzstVar == null) {
            z = false;
        } else {
            try {
                Class<?> cls3 = zzstVar.f45931zyhKqkFVOX.getClass();
                cls3.getMethod(str, Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (m42100EcrQTnpuWeUzy() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                m42113qkFVOXoB(th);
            }
        }
        f45939oBRSAaY = z;
        zzsv zzsvVar2 = f45933RSAaYb;
        if (zzsvVar2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = zzsvVar2.f45931zyhKqkFVOX.getClass();
                cls4.getMethod(str, Field.class);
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
                m42113qkFVOXoB(th2);
                z2 = false;
            }
        }
        f45937jtfZsNJMlC = z2;
        f45938qkFVOXoBRSAaY = m42108zyhKqkFVO(byte[].class);
        m42108zyhKqkFVO(boolean[].class);
        m42118zyhKqkFVOX(boolean[].class);
        m42108zyhKqkFVO(int[].class);
        m42118zyhKqkFVOX(int[].class);
        m42108zyhKqkFVO(long[].class);
        m42118zyhKqkFVOX(long[].class);
        m42108zyhKqkFVO(float[].class);
        m42118zyhKqkFVOX(float[].class);
        m42108zyhKqkFVO(double[].class);
        m42118zyhKqkFVOX(double[].class);
        m42108zyhKqkFVO(Object[].class);
        m42118zyhKqkFVOX(Object[].class);
        Field fieldM42100EcrQTnpuWeUzy = m42100EcrQTnpuWeUzy();
        if (fieldM42100EcrQTnpuWeUzy != null && (zzsvVar = f45933RSAaYb) != null) {
            zzsvVar.f45931zyhKqkFVOX.objectFieldOffset(fieldM42100EcrQTnpuWeUzy);
        }
        f45935puWeUzyhK = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Field m42100EcrQTnpuWeUzy() {
        int i = zzpc.f45747zyhKqkFVOX;
        Field fieldM42115ixm = m42115ixm(Buffer.class, "effectiveDirectAddress");
        if (fieldM42115ixm != null) {
            return fieldM42115ixm;
        }
        Field fieldM42115ixm2 = m42115ixm(Buffer.class, GbCuehJmsKna.AHHUGBbAKiWTshF);
        if (fieldM42115ixm2 == null || fieldM42115ixm2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM42115ixm2;
    }
}
