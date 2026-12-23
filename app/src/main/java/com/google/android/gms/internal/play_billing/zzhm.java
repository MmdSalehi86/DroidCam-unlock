package com.google.android.gms.internal.play_billing;

import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zzhm {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Class f47235EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhl f47236RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean f47237ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final boolean f47238puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Unsafe f47239zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final boolean f47240jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final long f47241qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean f47242oBRSAaY;

    /* JADX WARN: Code duplicated, block: B:11:0x003e  */
    static {
        boolean z;
        boolean z2;
        zzhl zzhlVar;
        Unsafe unsafeM44417DjtfZs = m44417DjtfZs();
        f47239zyhKqkFVOX = unsafeM44417DjtfZs;
        int i = zzdt.f47039zyhKqkFVOX;
        f47235EcrQTnpuWeUzy = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zM44422VOXoBRSAa = m44422VOXoBRSAa(cls);
        f47237ixm = zM44422VOXoBRSAa;
        Class<?> cls2 = Integer.TYPE;
        boolean zM44422VOXoBRSAa2 = m44422VOXoBRSAa(cls2);
        zzhl zzhjVar = null;
        if (unsafeM44417DjtfZs != null) {
            if (zM44422VOXoBRSAa) {
                zzhjVar = new zzhk(unsafeM44417DjtfZs);
            } else if (zM44422VOXoBRSAa2) {
                zzhjVar = new zzhj(unsafeM44417DjtfZs);
            }
        }
        f47236RSAaYb = zzhjVar;
        if (zzhjVar == null) {
            z = false;
        } else {
            try {
                Class<?> cls3 = zzhjVar.f47234zyhKqkFVOX.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                if (m44416EcrQTnpuWeUzy() == null) {
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                m44429qkFVOXoB(th);
            }
        }
        f47242oBRSAaY = z;
        zzhl zzhlVar2 = f47236RSAaYb;
        if (zzhlVar2 == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls4 = zzhlVar2.f47234zyhKqkFVOX.getClass();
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
                m44429qkFVOXoB(th2);
                z2 = false;
            }
        }
        f47240jtfZsNJMlC = z2;
        f47241qkFVOXoBRSAaY = m44424zyhKqkFVO(byte[].class);
        m44424zyhKqkFVO(boolean[].class);
        m44434zyhKqkFVOX(boolean[].class);
        m44424zyhKqkFVO(int[].class);
        m44434zyhKqkFVOX(int[].class);
        m44424zyhKqkFVO(long[].class);
        m44434zyhKqkFVOX(long[].class);
        m44424zyhKqkFVO(float[].class);
        m44434zyhKqkFVOX(float[].class);
        m44424zyhKqkFVO(double[].class);
        m44434zyhKqkFVOX(double[].class);
        m44424zyhKqkFVO(Object[].class);
        m44434zyhKqkFVOX(Object[].class);
        Field fieldM44416EcrQTnpuWeUzy = m44416EcrQTnpuWeUzy();
        if (fieldM44416EcrQTnpuWeUzy != null && (zzhlVar = f47236RSAaYb) != null) {
            zzhlVar.f47234zyhKqkFVOX.objectFieldOffset(fieldM44416EcrQTnpuWeUzy);
        }
        f47238puWeUzyhK = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzhm() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Field m44416EcrQTnpuWeUzy() {
        int i = zzdt.f47039zyhKqkFVOX;
        Field fieldM44431ixm = m44431ixm(Buffer.class, "effectiveDirectAddress");
        if (fieldM44431ixm != null) {
            return fieldM44431ixm;
        }
        Field fieldM44431ixm2 = m44431ixm(Buffer.class, "address");
        if (fieldM44431ixm2 == null || fieldM44431ixm2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM44431ixm2;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static Unsafe m44417DjtfZs() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzhi());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m44418RSAaYb(Object obj, long j, byte b) {
        Unsafe unsafe = f47236RSAaYb.f47234zyhKqkFVOX;
        long j2 = (-4) & j;
        int i = unsafe.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i2) | (i & (~(255 << i2))));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Object m44419fZsNJMl(Class cls) {
        try {
            return f47239zyhKqkFVOX.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static long m44421lCixm(Object obj, long j) {
        return f47236RSAaYb.f47234zyhKqkFVOX.getLong(obj, j);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static boolean m44423RSAaY(Object obj, long j) {
        return f47236RSAaYb.mo44414qkFVOXoBRSAaY(obj, j);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m44424zyhKqkFVO(Class cls) {
        if (f47240jtfZsNJMlC) {
            return f47236RSAaYb.f47234zyhKqkFVOX.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static void m44425lCixm(Object obj, long j, float f) {
        f47236RSAaYb.mo44413jtfZsNJMlC(obj, j, f);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static void m44426sNJMlCixm(Object obj, long j, long j2) {
        f47236RSAaYb.f47234zyhKqkFVOX.putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m44427DjtfZsNJMl(byte[] bArr, long j, byte b) {
        f47236RSAaYb.mo44410RSAaYb(bArr, f47241qkFVOXoBRSAaY + j, b);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m44429qkFVOXoB(Throwable th) {
        Logger.getLogger(zzhm.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m44430ixm(Object obj, long j, double d) {
        f47236RSAaYb.mo44415oBRSAaY(obj, j, d);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Field m44431ixm(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ boolean m44432EcrQTnpuWeUz(Object obj, long j) {
        return ((byte) ((f47236RSAaYb.f47234zyhKqkFVOX.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m44433puWeUzyhK(Object obj, long j) {
        return f47236RSAaYb.f47234zyhKqkFVOX.getInt(obj, j);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m44434zyhKqkFVOX(Class cls) {
        if (f47240jtfZsNJMlC) {
            return f47236RSAaYb.f47234zyhKqkFVOX.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Object m44435YbLdHgwGPDjtfZsN(Object obj, long j) {
        return f47236RSAaYb.f47234zyhKqkFVOX.getObject(obj, j);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static boolean m44436LdHgwGPDjtfZsNJM() {
        return f47240jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static void m44438AaYbLdHgwGPDjtfZ(Object obj, long j, Object obj2) {
        f47236RSAaYb.f47234zyhKqkFVOX.putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static double m44439jtfZsNJMlC(Object obj, long j) {
        return f47236RSAaYb.mo44412zyhKqkFVOX(obj, j);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static void m44440xm(Object obj, long j, int i) {
        f47236RSAaYb.f47234zyhKqkFVOX.putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static float m44441qkFVOXoBRSAaY(Object obj, long j) {
        return f47236RSAaYb.mo44409EcrQTnpuWeUzy(obj, j);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m44442OXoBRSAaYbL(Object obj, long j, boolean z) {
        f47236RSAaYb.mo44411ixm(obj, j, z);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m44444oBRSAaY(Object obj, long j, byte b) {
        Unsafe unsafe = f47236RSAaYb.f47234zyhKqkFVOX;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i) | (unsafe.getInt(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static boolean m44445jtfZsNJMlC() {
        return f47242oBRSAaY;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ boolean m44446hKqkFVOX(Object obj, long j) {
        return ((byte) ((f47236RSAaYb.f47234zyhKqkFVOX.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static boolean m44422VOXoBRSAa(Class cls) {
        int i = zzdt.f47039zyhKqkFVOX;
        try {
            Class cls2 = f47235EcrQTnpuWeUzy;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod(wOsbJFEvz.fXGKpLtwswztyX, cls, Long.TYPE, cls3);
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
}
