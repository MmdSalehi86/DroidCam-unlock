package com.google.android.gms.internal.ads;

import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
final class zziha {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Class f43583EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzigz f43584RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean f43585ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final boolean f43586puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Unsafe f43587zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final long f43588jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final long f43589qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean f43590oBRSAaY;

    static {
        boolean z;
        zzigz zzigzVar;
        Unsafe unsafeM39875AaYbLdHgwGPDjtfZ = m39875AaYbLdHgwGPDjtfZ();
        f43587zyhKqkFVOX = unsafeM39875AaYbLdHgwGPDjtfZ;
        int i = zzicn.f43314zyhKqkFVOX;
        f43583EcrQTnpuWeUzy = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zM39883hKqkFVOX = m39883hKqkFVOX(cls);
        f43585ixm = zM39883hKqkFVOX;
        Class<?> cls2 = Integer.TYPE;
        boolean zM39883hKqkFVOX2 = m39883hKqkFVOX(cls2);
        zzigz zzigxVar = null;
        if (unsafeM39875AaYbLdHgwGPDjtfZ != null) {
            if (zM39883hKqkFVOX) {
                zzigxVar = new zzigy(unsafeM39875AaYbLdHgwGPDjtfZ);
            } else if (zM39883hKqkFVOX2) {
                zzigxVar = new zzigx(unsafeM39875AaYbLdHgwGPDjtfZ);
            }
        }
        f43584RSAaYb = zzigxVar;
        if (zzigxVar != null) {
            try {
                Class<?> cls3 = zzigxVar.f43580zyhKqkFVOX.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("getLong", Object.class, cls);
                m39868ixm();
            } catch (Throwable th) {
                m39854lCixm(th);
            }
        }
        zzigz zzigzVar2 = f43584RSAaYb;
        if (zzigzVar2 == null) {
            z = false;
        } else {
            try {
                Class<?> cls4 = zzigzVar2.f43580zyhKqkFVOX.getClass();
                cls4.getMethod("objectFieldOffset", Field.class);
                cls4.getMethod("arrayBaseOffset", Class.class);
                cls4.getMethod("arrayIndexScale", Class.class);
                cls4.getMethod("getInt", Object.class, cls);
                cls4.getMethod("putInt", Object.class, cls, cls2);
                cls4.getMethod("getLong", Object.class, cls);
                cls4.getMethod("putLong", Object.class, cls, cls);
                cls4.getMethod("getObject", Object.class, cls);
                cls4.getMethod("putObject", Object.class, cls, Object.class);
                z = true;
            } catch (Throwable th2) {
                m39854lCixm(th2);
                z = false;
            }
        }
        f43590oBRSAaY = z;
        f43588jtfZsNJMlC = m39871zyhKqkFVOX(byte[].class);
        m39871zyhKqkFVOX(boolean[].class);
        m39852EcrQTnpuWeUzy(boolean[].class);
        m39871zyhKqkFVOX(int[].class);
        m39852EcrQTnpuWeUzy(int[].class);
        m39871zyhKqkFVOX(long[].class);
        m39852EcrQTnpuWeUzy(long[].class);
        m39871zyhKqkFVOX(float[].class);
        m39852EcrQTnpuWeUzy(float[].class);
        m39871zyhKqkFVOX(double[].class);
        m39852EcrQTnpuWeUzy(double[].class);
        m39871zyhKqkFVOX(Object[].class);
        m39852EcrQTnpuWeUzy(Object[].class);
        Field fieldM39868ixm = m39868ixm();
        long jObjectFieldOffset = -1;
        if (fieldM39868ixm != null && (zzigzVar = f43584RSAaYb) != null) {
            jObjectFieldOffset = zzigzVar.f43580zyhKqkFVOX.objectFieldOffset(fieldM39868ixm);
        }
        f43589qkFVOXoBRSAaY = jObjectFieldOffset;
        f43586puWeUzyhK = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zziha() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m39852EcrQTnpuWeUzy(Class cls) {
        if (f43590oBRSAaY) {
            return f43584RSAaYb.f43580zyhKqkFVOX.arrayIndexScale(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static void m39853DjtfZs(Object obj, long j, long j2) {
        f43584RSAaYb.f43580zyhKqkFVOX.putLong(obj, j, j2);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static /* synthetic */ void m39854lCixm(Throwable th) {
        Logger.getLogger(zziha.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Field m39855RSAaYb(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m39856fZsNJMl(Object obj, long j, int i) {
        f43584RSAaYb.f43580zyhKqkFVOX.putInt(obj, j, i);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m39857EcrQTnpuWeU(Object obj, long j, float f) {
        f43584RSAaYb.mo39850oBRSAaY(obj, j, f);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static int m39858lCixm(Object obj, long j) {
        return f43584RSAaYb.f43580zyhKqkFVOX.getInt(obj, j);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static /* synthetic */ boolean m39860RSAaY(Object obj, long j) {
        return ((byte) ((f43584RSAaYb.f43580zyhKqkFVOX.getInt(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static void m39862lCixm(byte[] bArr, long j, byte b) {
        f43584RSAaYb.mo39847zyhKqkFVOX(bArr, f43588jtfZsNJMlC + j, b);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static long m39863sNJMlCixm(ByteBuffer byteBuffer) {
        zzigz zzigzVar = f43584RSAaYb;
        return zzigzVar.f43580zyhKqkFVOX.getLong(byteBuffer, f43589qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static Object m39864DjtfZsNJMl(Object obj, long j) {
        return f43584RSAaYb.f43580zyhKqkFVOX.getObject(obj, j);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static float m39865RSAaYbLdHgwGP(Object obj, long j) {
        return f43584RSAaYb.mo39844RSAaYb(obj, j);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m39866qkFVOXoB(Object obj, long j) {
        return f43584RSAaYb.mo39843EcrQTnpuWeUzy(obj, j);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m39867ixm(Object obj, long j, Object obj2) {
        f43584RSAaYb.f43580zyhKqkFVOX.putObject(obj, j, obj2);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Field m39868ixm() {
        int i = zzicn.f43314zyhKqkFVOX;
        Field fieldM39855RSAaYb = m39855RSAaYb(Buffer.class, "effectiveDirectAddress");
        if (fieldM39855RSAaYb != null) {
            return fieldM39855RSAaYb;
        }
        Field fieldM39855RSAaYb2 = m39855RSAaYb(Buffer.class, "address");
        if (fieldM39855RSAaYb2 == null || fieldM39855RSAaYb2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM39855RSAaYb2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static Object m39870puWeUzyhK(Class cls) {
        try {
            return f43587zyhKqkFVOX.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m39871zyhKqkFVOX(Class cls) {
        if (f43590oBRSAaY) {
            return f43584RSAaYb.f43580zyhKqkFVOX.arrayBaseOffset(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static long m39872YbLdHgwGPDjtfZsN(Object obj, long j) {
        return f43584RSAaYb.f43580zyhKqkFVOX.getLong(obj, j);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static /* synthetic */ boolean m39873LdHgwGPDjtfZsNJM(Object obj, long j) {
        return ((byte) ((f43584RSAaYb.f43580zyhKqkFVOX.getInt(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m39874zyhKq(Object obj, long j, boolean z) {
        f43584RSAaYb.mo39845ixm(obj, j, z);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static Unsafe m39875AaYbLdHgwGPDjtfZ() {
        Unsafe unsafe;
        try {
            unsafe = (Unsafe) AccessController.doPrivileged(new zzigw());
        } catch (Throwable unused) {
            unsafe = null;
        }
        if (unsafe == null) {
            return null;
        }
        try {
            unsafe.arrayBaseOffset(byte[].class);
            return unsafe;
        } catch (Exception unused2) {
            Logger.getLogger(zziha.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "getUnsafe", "As part of the planned removal, sun.misc.Unsafe is available in the current environment but configured to throw on use. Protobuf will continue without using it, but with slightly reduced performance. --sun-misc-unsafe-memory-access=allow is likely available to opt back in if desired. A later Protobuf version release will stop using sun.misc.Unsafe entirely.");
            return null;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static void m39876jtfZsNJMlC(Object obj, long j, byte b) {
        Unsafe unsafe = f43584RSAaYb.f43580zyhKqkFVOX;
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i) | (unsafe.getInt(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static byte m39877xm(long j) {
        return f43584RSAaYb.mo39846puWeUzyhK(j);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m39878qkFVOXoBRSAaY() {
        return f43590oBRSAaY;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m39879OXoBRSAaYbL(Object obj, long j, double d) {
        f43584RSAaYb.mo39849qkFVOXoBRSAaY(obj, j, d);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static double m39880zyhKqkFVOX(Object obj, long j) {
        return f43584RSAaYb.mo39848jtfZsNJMlC(obj, j);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m39881oBRSAaY(Object obj, long j, byte b) {
        Unsafe unsafe = f43584RSAaYb.f43580zyhKqkFVOX;
        long j2 = (-4) & j;
        int i = unsafe.getInt(obj, j2);
        int i2 = ((~((int) j)) & 3) << 3;
        unsafe.putInt(obj, j2, ((255 & b) << i2) | (i & (~(255 << i2))));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static boolean m39883hKqkFVOX(Class cls) {
        int i = zzicn.f43314zyhKqkFVOX;
        try {
            Class cls2 = f43583EcrQTnpuWeUzy;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod(RUOsaeAVubb.DEjX, cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
