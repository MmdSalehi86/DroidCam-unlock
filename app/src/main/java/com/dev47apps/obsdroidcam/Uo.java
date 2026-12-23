package com.dev47apps.obsdroidcam;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Uo {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final long f17973DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final long f17975fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final long f17976EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final long f17977lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final long f17978lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static final boolean f17979sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static final long f17980DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final long f17981RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final long f17982qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static final long f17983ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final long f17985puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final long f17987YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final long f17988zyhKq;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final int f17990xm;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static final long f17992OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final long f17993zyhKqkFVOX;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Unsafe f17986zyhKqkFVOX = m19100EcrQTnpuWeU();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final Class f17972EcrQTnpuWeUzy = oBRSAaYb.m22733EcrQTnpuWeUzy();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean f17984ixm = m19133zyhKqkFVOX(Long.TYPE);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final boolean f17974RSAaYb = m19133zyhKqkFVOX(Integer.TYPE);

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final oBRSAaY f17994oBRSAaY = m19092lCixm();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final boolean f17989jtfZsNJMlC = m19102LdHgwGPDjtfZ();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final boolean f17991qkFVOXoBRSAaY = m19138Cixm();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Uo$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends oBRSAaY {
        public EcrQTnpuWeUzy(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean mo19140RSAaYb(Object obj, long j) {
            return Uo.f17979sNJMlCixm ? Uo.m19106lCixm(obj, j) : Uo.m19130xm(obj, j);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public long mo19141fZsNJMl(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void mo19142EcrQTnpuWeU(Object obj, long j, double d) {
            m19157DjtfZsNJMl(obj, j, Double.doubleToLongBits(d));
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void mo19143RSAaYbLdHgwGP(Object obj, long j, byte b) {
            if (Uo.f17979sNJMlCixm) {
                Uo.m19135VOXoBRSAaYb(obj, j, b);
            } else {
                Uo.m19116sNJMlCixm(obj, j, b);
            }
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo19144ixm(long j, byte[] bArr, long j2, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public float mo19145puWeUzyhK(Object obj, long j) {
            return Float.intBitsToFloat(m19156lCixm(obj, j));
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void mo19146zyhKq(Object obj, long j, boolean z) {
            if (Uo.f17979sNJMlCixm) {
                Uo.m19121YbLdHgw(obj, j, z);
            } else {
                Uo.m19097OXoBRS(obj, j, z);
            }
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public byte mo19147jtfZsNJMlC(Object obj, long j) {
            return Uo.f17979sNJMlCixm ? Uo.m19139hKqkFVOX(obj, j) : Uo.m19120EcrQTnpuWeUz(obj, j);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public boolean mo19148xm() {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public double mo19149qkFVOXoBRSAaY(Object obj, long j) {
            return Double.longBitsToDouble(m19161YbLdHgwGPDjtfZsN(obj, j));
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void mo19150zyhKqkFVOX(Object obj, long j, float f) {
            m19162OXoBRSAaYbL(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public byte mo19151oBRSAaY(long j) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Uo$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public static final class RSAaYb extends oBRSAaY {
        public RSAaYb(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public boolean mo19140RSAaYb(Object obj, long j) {
            return this.f17995zyhKqkFVOX.getBoolean(obj, j);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public long mo19141fZsNJMl(long j) {
            return this.f17995zyhKqkFVOX.getLong(j);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public void mo19142EcrQTnpuWeU(Object obj, long j, double d) {
            this.f17995zyhKqkFVOX.putDouble(obj, j, d);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public boolean mo19152lCixm() {
            if (!super.mo19152lCixm()) {
                return false;
            }
            try {
                Class<?> cls = this.f17995zyhKqkFVOX.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", Object.class, cls2);
                cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
                cls.getMethod("getBoolean", Object.class, cls2);
                cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
                cls.getMethod("getFloat", Object.class, cls2);
                cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
                cls.getMethod("getDouble", Object.class, cls2);
                cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
                return true;
            } catch (Throwable th) {
                Uo.m19107eUzyhK(th);
                return false;
            }
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public void mo19143RSAaYbLdHgwGP(Object obj, long j, byte b) {
            this.f17995zyhKqkFVOX.putByte(obj, j, b);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo19144ixm(long j, byte[] bArr, long j2, long j3) {
            this.f17995zyhKqkFVOX.copyMemory((Object) null, j, bArr, Uo.f17985puWeUzyhK + j2, j3);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public float mo19145puWeUzyhK(Object obj, long j) {
            return this.f17995zyhKqkFVOX.getFloat(obj, j);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public void mo19146zyhKq(Object obj, long j, boolean z) {
            this.f17995zyhKqkFVOX.putBoolean(obj, j, z);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public byte mo19147jtfZsNJMlC(Object obj, long j) {
            return this.f17995zyhKqkFVOX.getByte(obj, j);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
        public boolean mo19148xm() {
            if (!super.mo19148xm()) {
                return false;
            }
            try {
                Class<?> cls = this.f17995zyhKqkFVOX.getClass();
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getByte", cls2);
                cls.getMethod("putByte", cls2, Byte.TYPE);
                cls.getMethod("getInt", cls2);
                cls.getMethod("putInt", cls2, Integer.TYPE);
                cls.getMethod("getLong", cls2);
                cls.getMethod("putLong", cls2, cls2);
                cls.getMethod("copyMemory", cls2, cls2, cls2);
                cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
                return true;
            } catch (Throwable th) {
                Uo.m19107eUzyhK(th);
                return false;
            }
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public double mo19149qkFVOXoBRSAaY(Object obj, long j) {
            return this.f17995zyhKqkFVOX.getDouble(obj, j);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public void mo19150zyhKqkFVOX(Object obj, long j, float f) {
            this.f17995zyhKqkFVOX.putFloat(obj, j, f);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public byte mo19151oBRSAaY(long j) {
            return this.f17995zyhKqkFVOX.getByte(j);
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Uo$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm extends oBRSAaY {
        public ixm(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public boolean mo19140RSAaYb(Object obj, long j) {
            return Uo.f17979sNJMlCixm ? Uo.m19106lCixm(obj, j) : Uo.m19130xm(obj, j);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public long mo19141fZsNJMl(long j) {
            throw new UnsupportedOperationException();
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public void mo19142EcrQTnpuWeU(Object obj, long j, double d) {
            m19157DjtfZsNJMl(obj, j, Double.doubleToLongBits(d));
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public void mo19143RSAaYbLdHgwGP(Object obj, long j, byte b) {
            if (Uo.f17979sNJMlCixm) {
                Uo.m19135VOXoBRSAaYb(obj, j, b);
            } else {
                Uo.m19116sNJMlCixm(obj, j, b);
            }
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo19144ixm(long j, byte[] bArr, long j2, long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public float mo19145puWeUzyhK(Object obj, long j) {
            return Float.intBitsToFloat(m19156lCixm(obj, j));
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public void mo19146zyhKq(Object obj, long j, boolean z) {
            if (Uo.f17979sNJMlCixm) {
                Uo.m19121YbLdHgw(obj, j, z);
            } else {
                Uo.m19097OXoBRS(obj, j, z);
            }
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public byte mo19147jtfZsNJMlC(Object obj, long j) {
            return Uo.f17979sNJMlCixm ? Uo.m19139hKqkFVOX(obj, j) : Uo.m19120EcrQTnpuWeUz(obj, j);
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
        public boolean mo19148xm() {
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public double mo19149qkFVOXoBRSAaY(Object obj, long j) {
            return Double.longBitsToDouble(m19161YbLdHgwGPDjtfZsN(obj, j));
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public void mo19150zyhKqkFVOX(Object obj, long j, float f) {
            m19162OXoBRSAaYbL(obj, j, Float.floatToIntBits(f));
        }

        @Override // com.dev47apps.obsdroidcam.Uo.oBRSAaY
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public byte mo19151oBRSAaY(long j) {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Uo$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements PrivilegedExceptionAction {
        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public Unsafe run() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Uo$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public static abstract class oBRSAaY {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Unsafe f17995zyhKqkFVOX;

        public oBRSAaY(Unsafe unsafe) {
            this.f17995zyhKqkFVOX = unsafe;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int m19154EcrQTnpuWeUzy(Class cls) {
            return this.f17995zyhKqkFVOX.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final Object m19155DjtfZs(Object obj, long j) {
            return this.f17995zyhKqkFVOX.getObject(obj, j);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public abstract boolean mo19140RSAaYb(Object obj, long j);

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public abstract long mo19141fZsNJMl(long j);

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public abstract void mo19142EcrQTnpuWeU(Object obj, long j, double d);

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int m19156lCixm(Object obj, long j) {
            return this.f17995zyhKqkFVOX.getInt(obj, j);
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        public boolean mo19152lCixm() {
            Unsafe unsafe = this.f17995zyhKqkFVOX;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                Uo.m19107eUzyhK(th);
                return false;
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final void m19157DjtfZsNJMl(Object obj, long j, long j2) {
            this.f17995zyhKqkFVOX.putLong(obj, j, j2);
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public abstract void mo19143RSAaYbLdHgwGP(Object obj, long j, byte b);

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final long m19158qkFVOXoB(Field field) {
            return this.f17995zyhKqkFVOX.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final void m19159ixm(Object obj, long j, Object obj2) {
            this.f17995zyhKqkFVOX.putObject(obj, j, obj2);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public abstract void mo19144ixm(long j, byte[] bArr, long j2, long j3);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public abstract float mo19145puWeUzyhK(Object obj, long j);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int m19160zyhKqkFVOX(Class cls) {
            return this.f17995zyhKqkFVOX.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final long m19161YbLdHgwGPDjtfZsN(Object obj, long j) {
            return this.f17995zyhKqkFVOX.getLong(obj, j);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public abstract void mo19146zyhKq(Object obj, long j, boolean z);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public abstract byte mo19147jtfZsNJMlC(Object obj, long j);

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
        public boolean mo19148xm() {
            Unsafe unsafe = this.f17995zyhKqkFVOX;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return Uo.m19114RSAaYbLdHgwGP() != null;
            } catch (Throwable th) {
                Uo.m19107eUzyhK(th);
                return false;
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public abstract double mo19149qkFVOXoBRSAaY(Object obj, long j);

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final void m19162OXoBRSAaYbL(Object obj, long j, int i) {
            this.f17995zyhKqkFVOX.putInt(obj, j, i);
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public abstract void mo19150zyhKqkFVOX(Object obj, long j, float f);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public abstract byte mo19151oBRSAaY(long j);
    }

    static {
        long jM19115qkFVOXoB = m19115qkFVOXoB(byte[].class);
        f17985puWeUzyhK = jM19115qkFVOXoB;
        f17977lCixm = m19115qkFVOXoB(boolean[].class);
        f17975fZsNJMl = m19127zyhKq(boolean[].class);
        f17987YbLdHgwGPDjtfZsN = m19115qkFVOXoB(int[].class);
        f17973DjtfZs = m19127zyhKq(int[].class);
        f17982qkFVOXoB = m19115qkFVOXoB(long[].class);
        f17988zyhKq = m19127zyhKq(long[].class);
        f17981RSAaYbLdHgwGP = m19115qkFVOXoB(float[].class);
        f17976EcrQTnpuWeU = m19127zyhKq(float[].class);
        f17993zyhKqkFVOX = m19115qkFVOXoB(double[].class);
        f17992OXoBRSAaYbL = m19127zyhKq(double[].class);
        f17980DjtfZsNJMl = m19115qkFVOXoB(Object[].class);
        f17983ixm = m19127zyhKq(Object[].class);
        f17978lCixm = m19110DjtfZsNJMl(m19114RSAaYbLdHgwGP());
        f17990xm = (int) (jM19115qkFVOXoB & 7);
        f17979sNJMlCixm = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static Object m19091DjtfZs(Class cls) {
        try {
            return f17986zyhKqkFVOX.allocateInstance(cls);
        } catch (InstantiationException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static oBRSAaY m19092lCixm() {
        Unsafe unsafe = f17986zyhKqkFVOX;
        if (unsafe == null) {
            return null;
        }
        if (!oBRSAaYb.m22734ixm()) {
            return new RSAaYb(unsafe);
        }
        if (f17984ixm) {
            return new ixm(unsafe);
        }
        if (f17974RSAaYb) {
            return new EcrQTnpuWeUzy(unsafe);
        }
        return null;
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static void m19095xb13f1487(byte[] bArr, long j, byte b) {
        f17994oBRSAaY.mo19143RSAaYbLdHgwGP(bArr, f17985puWeUzyhK + j, b);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m19096EcrQTnpuWeU(long j, byte[] bArr, long j2, long j3) {
        f17994oBRSAaY.mo19144ixm(j, bArr, j2, j3);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static void m19097OXoBRS(Object obj, long j, boolean z) {
        m19116sNJMlCixm(obj, j, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static void m19099zyhKq(Object obj, long j, double d) {
        f17994oBRSAaY.mo19142EcrQTnpuWeU(obj, j, d);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static Unsafe m19100EcrQTnpuWeU() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zyhKqkFVOX());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static double m19101VOXoBRSAa(Object obj, long j) {
        return f17994oBRSAaY.mo19149qkFVOXoBRSAaY(obj, j);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static boolean m19102LdHgwGPDjtfZ() {
        oBRSAaY obrsaay = f17994oBRSAaY;
        if (obrsaay == null) {
            return false;
        }
        return obrsaay.mo19148xm();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static float m19103RSAaY(Object obj, long j) {
        return f17994oBRSAaY.mo19145puWeUzyhK(obj, j);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static boolean m19104XoBRSAaYbLdHgw() {
        return f17989jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static long m19105zyhKqkFVO(Object obj, long j) {
        return f17994oBRSAaY.m19161YbLdHgwGPDjtfZsN(obj, j);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static boolean m19106lCixm(Object obj, long j) {
        return m19139hKqkFVOX(obj, j) != 0;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static void m19107eUzyhK(Throwable th) {
        Logger.getLogger(Uo.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static Object m19108ZsNJMlCixm(Object obj, long j) {
        return f17994oBRSAaY.m19155DjtfZs(obj, j);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static byte m19109sNJMlCixm(long j) {
        return f17994oBRSAaY.mo19151oBRSAaY(j);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static long m19110DjtfZsNJMl(Field field) {
        oBRSAaY obrsaay;
        if (field == null || (obrsaay = f17994oBRSAaY) == null) {
            return -1L;
        }
        return obrsaay.m19158qkFVOXoB(field);
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static void m19111x6428a58a(Object obj, long j, long j2) {
        f17994oBRSAaY.m19157DjtfZsNJMl(obj, j, j2);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static void m19112OXoBRSAa(Object obj, long j, boolean z) {
        f17994oBRSAaY.mo19146zyhKq(obj, j, z);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static void m19113YbLdHgwGPDjtfZsN(Object obj, long j, float f) {
        f17994oBRSAaY.mo19150zyhKqkFVOX(obj, j, f);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static Field m19114RSAaYbLdHgwGP() {
        Field fieldM19132OXoBRSAaYbL;
        if (oBRSAaYb.m22734ixm() && (fieldM19132OXoBRSAaYbL = m19132OXoBRSAaYbL(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM19132OXoBRSAaYbL;
        }
        Field fieldM19132OXoBRSAaYbL2 = m19132OXoBRSAaYbL(Buffer.class, "address");
        if (fieldM19132OXoBRSAaYbL2 == null || fieldM19132OXoBRSAaYbL2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM19132OXoBRSAaYbL2;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m19115qkFVOXoB(Class cls) {
        if (f17991qkFVOXoBRSAaY) {
            return f17994oBRSAaY.m19160zyhKqkFVOX(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static void m19116sNJMlCixm(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int i = (((int) j) & 3) << 3;
        m19136Cixm(obj, j2, ((255 & b) << i) | (m19125LdHgwGPDjtfZsNJM(obj, j2) & (~(255 << i))));
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static boolean m19117Cixm() {
        return f17991qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static boolean m19118ixm(Object obj, long j) {
        return f17994oBRSAaY.mo19140RSAaYb(obj, j);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static byte m19120EcrQTnpuWeUz(Object obj, long j) {
        return (byte) ((m19125LdHgwGPDjtfZsNJM(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static void m19121YbLdHgw(Object obj, long j, boolean z) {
        m19135VOXoBRSAaYb(obj, j, z ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static long m19124YbLdHgwGPDjtfZsN(ByteBuffer byteBuffer) {
        return f17994oBRSAaY.m19161YbLdHgwGPDjtfZsN(byteBuffer, f17978lCixm);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static int m19125LdHgwGPDjtfZsNJM(Object obj, long j) {
        return f17994oBRSAaY.m19156lCixm(obj, j);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static void m19126ixm(Object obj, long j, Object obj2) {
        f17994oBRSAaY.m19159ixm(obj, j, obj2);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m19127zyhKq(Class cls) {
        if (f17991qkFVOXoBRSAaY) {
            return f17994oBRSAaY.m19154EcrQTnpuWeUzy(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static byte m19128AaYbLdHgwGPDjtfZ(byte[] bArr, long j) {
        return f17994oBRSAaY.mo19147jtfZsNJMlC(bArr, f17985puWeUzyhK + j);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static boolean m19130xm(Object obj, long j) {
        return m19120EcrQTnpuWeUz(obj, j) != 0;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static Field m19132OXoBRSAaYbL(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static boolean m19133zyhKqkFVOX(Class cls) {
        if (!oBRSAaYb.m22734ixm()) {
            return false;
        }
        try {
            Class cls2 = f17972EcrQTnpuWeUzy;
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

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static void m19135VOXoBRSAaYb(Object obj, long j, byte b) {
        long j2 = (-4) & j;
        int iM19125LdHgwGPDjtfZsNJM = m19125LdHgwGPDjtfZsNJM(obj, j2);
        int i = ((~((int) j)) & 3) << 3;
        m19136Cixm(obj, j2, ((255 & b) << i) | (iM19125LdHgwGPDjtfZsNJM & (~(255 << i))));
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static void m19136Cixm(Object obj, long j, int i) {
        f17994oBRSAaY.m19162OXoBRSAaYbL(obj, j, i);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static long m19137jtfZsNJMlC(long j) {
        return f17994oBRSAaY.mo19141fZsNJMl(j);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static boolean m19138Cixm() {
        oBRSAaY obrsaay = f17994oBRSAaY;
        if (obrsaay == null) {
            return false;
        }
        return obrsaay.mo19152lCixm();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static byte m19139hKqkFVOX(Object obj, long j) {
        return (byte) ((m19125LdHgwGPDjtfZsNJM(obj, (-4) & j) >>> ((int) (((~j) & 3) << 3))) & 255);
    }
}
