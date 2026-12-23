package androidx.media3.container;

import androidx.media3.common.ColorInfo;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class NalUnitUtil {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f8259zyhKqkFVOX = {0, 0, 0, 1};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final float[] f8256EcrQTnpuWeUzy = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Object f8258ixm = new Object();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int[] f8257RSAaYb = new int[10];

    public static final class H265SpsData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f8260EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final int f8261DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f8262RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int f8263fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final int f8264EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int f8265lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final int f8266RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final float f8267qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f8268ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int[] f8269puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f8270zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final int f8271YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final int f8272zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f8273jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f8274qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final int f8275zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f8276oBRSAaY;

        public H265SpsData(int i, boolean z, int i2, int i3, int i4, int i5, int i6, int[] iArr, int i7, int i8, int i9, int i10, float f, int i11, int i12, int i13, int i14) {
            this.f8270zyhKqkFVOX = i;
            this.f8260EcrQTnpuWeUzy = z;
            this.f8268ixm = i2;
            this.f8262RSAaYb = i3;
            this.f8276oBRSAaY = i4;
            this.f8273jtfZsNJMlC = i5;
            this.f8274qkFVOXoBRSAaY = i6;
            this.f8269puWeUzyhK = iArr;
            this.f8265lCixm = i7;
            this.f8263fZsNJMl = i8;
            this.f8271YbLdHgwGPDjtfZsN = i9;
            this.f8261DjtfZs = i10;
            this.f8267qkFVOXoB = f;
            this.f8272zyhKq = i11;
            this.f8266RSAaYbLdHgwGP = i12;
            this.f8264EcrQTnpuWeU = i13;
            this.f8275zyhKqkFVOX = i14;
        }
    }

    public static final class PpsData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f8277EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean f8278ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f8279zyhKqkFVOX;

        public PpsData(int i, int i2, boolean z) {
            this.f8279zyhKqkFVOX = i;
            this.f8277EcrQTnpuWeUzy = i2;
            this.f8278ixm = z;
        }
    }

    public static final class SpsData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f8280EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final boolean f8281DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f8282RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final int f8283fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final boolean f8284EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final int f8285lCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final int f8286DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final int f8287RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final int f8288qkFVOXoB;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final int f8289ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f8290ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final float f8291puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f8292zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final boolean f8293YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final int f8294zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f8295jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f8296qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final int f8297OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final int f8298zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f8299oBRSAaY;

        public SpsData(int i, int i2, int i3, int i4, int i5, int i6, int i7, float f, int i8, int i9, boolean z, boolean z2, int i10, int i11, int i12, boolean z3, int i13, int i14, int i15, int i16) {
            this.f8292zyhKqkFVOX = i;
            this.f8280EcrQTnpuWeUzy = i2;
            this.f8290ixm = i3;
            this.f8282RSAaYb = i4;
            this.f8299oBRSAaY = i5;
            this.f8295jtfZsNJMlC = i6;
            this.f8296qkFVOXoBRSAaY = i7;
            this.f8291puWeUzyhK = f;
            this.f8285lCixm = i8;
            this.f8283fZsNJMl = i9;
            this.f8293YbLdHgwGPDjtfZsN = z;
            this.f8281DjtfZs = z2;
            this.f8288qkFVOXoB = i10;
            this.f8294zyhKq = i11;
            this.f8287RSAaYbLdHgwGP = i12;
            this.f8284EcrQTnpuWeU = z3;
            this.f8298zyhKqkFVOX = i13;
            this.f8297OXoBRSAaYbL = i14;
            this.f8286DjtfZsNJMl = i15;
            this.f8289ixm = i16;
        }
    }

    private NalUnitUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m8444EcrQTnpuWeUzy(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i + 1;
            if (i3 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i4 = byteBuffer.get(i) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i2 == 3) {
                if (i4 == 1 && (byteBuffer.get(i3) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i4 == 0) {
                i2++;
            }
            if (i4 != 0) {
                i2 = 0;
            }
            i = i3;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static SpsData m8445DjtfZs(byte[] bArr, int i, int i2) {
        return m8451qkFVOXoB(bArr, i + 1, i2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m8446RSAaYb(byte[] bArr, int i, int i2) {
        while (i < i2 - 2) {
            if (bArr[i] == 0 && bArr[i + 1] == 0 && bArr[i + 2] == 3) {
                return i;
            }
            i++;
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static PpsData m8447fZsNJMl(byte[] bArr, int i, int i2) {
        return m8455YbLdHgwGPDjtfZsN(bArr, i + 1, i2);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static void m8448EcrQTnpuWeU(ParsableNalUnitBitArray parsableNalUnitBitArray, int i) {
        int iM8472qkFVOXoBRSAaY = 8;
        int i2 = 8;
        for (int i3 = 0; i3 < i; i3++) {
            if (iM8472qkFVOXoBRSAaY != 0) {
                iM8472qkFVOXoBRSAaY = ((parsableNalUnitBitArray.m8472qkFVOXoBRSAaY() + i2) + 256) % 256;
            }
            if (iM8472qkFVOXoBRSAaY != 0) {
                i2 = iM8472qkFVOXoBRSAaY;
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static H265SpsData m8449lCixm(byte[] bArr, int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iM7352YbLdHgwGPDjtfZsN;
        int i7;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i, i2);
        parsableNalUnitBitArray.m8463DjtfZs(4);
        int iM8473oBRSAaY = parsableNalUnitBitArray.m8473oBRSAaY(3);
        parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
        int iM8473oBRSAaY2 = parsableNalUnitBitArray.m8473oBRSAaY(2);
        boolean zM8464RSAaYb = parsableNalUnitBitArray.m8464RSAaYb();
        int iM8473oBRSAaY3 = parsableNalUnitBitArray.m8473oBRSAaY(5);
        int i8 = 0;
        for (int i9 = 0; i9 < 32; i9++) {
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                i8 |= 1 << i9;
            }
        }
        int[] iArr = new int[6];
        for (int i10 = 0; i10 < 6; i10++) {
            iArr[i10] = parsableNalUnitBitArray.m8473oBRSAaY(8);
        }
        int iM8473oBRSAaY4 = parsableNalUnitBitArray.m8473oBRSAaY(8);
        int i11 = 0;
        for (int i12 = 0; i12 < iM8473oBRSAaY; i12++) {
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                i11 += 89;
            }
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                i11 += 8;
            }
        }
        parsableNalUnitBitArray.m8463DjtfZs(i11);
        if (iM8473oBRSAaY > 0) {
            parsableNalUnitBitArray.m8463DjtfZs((8 - iM8473oBRSAaY) * 2);
        }
        int iM8468puWeUzyhK = parsableNalUnitBitArray.m8468puWeUzyhK();
        int iM8468puWeUzyhK2 = parsableNalUnitBitArray.m8468puWeUzyhK();
        if (iM8468puWeUzyhK2 == 3) {
            parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
        }
        int iM8468puWeUzyhK3 = parsableNalUnitBitArray.m8468puWeUzyhK();
        int iM8468puWeUzyhK4 = parsableNalUnitBitArray.m8468puWeUzyhK();
        if (parsableNalUnitBitArray.m8464RSAaYb()) {
            int iM8468puWeUzyhK5 = parsableNalUnitBitArray.m8468puWeUzyhK();
            int iM8468puWeUzyhK6 = parsableNalUnitBitArray.m8468puWeUzyhK();
            int iM8468puWeUzyhK7 = parsableNalUnitBitArray.m8468puWeUzyhK();
            int iM8468puWeUzyhK8 = parsableNalUnitBitArray.m8468puWeUzyhK();
            iM8468puWeUzyhK3 -= ((iM8468puWeUzyhK2 == 1 || iM8468puWeUzyhK2 == 2) ? 2 : 1) * (iM8468puWeUzyhK5 + iM8468puWeUzyhK6);
            iM8468puWeUzyhK4 -= (iM8468puWeUzyhK2 == 1 ? 2 : 1) * (iM8468puWeUzyhK7 + iM8468puWeUzyhK8);
        }
        int iM8468puWeUzyhK9 = parsableNalUnitBitArray.m8468puWeUzyhK();
        int iM8468puWeUzyhK10 = parsableNalUnitBitArray.m8468puWeUzyhK();
        int iM8468puWeUzyhK11 = parsableNalUnitBitArray.m8468puWeUzyhK();
        int iM7349fZsNJMl = -1;
        int iMax = -1;
        for (int i13 = parsableNalUnitBitArray.m8464RSAaYb() ? 0 : iM8473oBRSAaY; i13 <= iM8473oBRSAaY; i13++) {
            parsableNalUnitBitArray.m8468puWeUzyhK();
            iMax = Math.max(parsableNalUnitBitArray.m8468puWeUzyhK(), iMax);
            parsableNalUnitBitArray.m8468puWeUzyhK();
        }
        parsableNalUnitBitArray.m8468puWeUzyhK();
        parsableNalUnitBitArray.m8468puWeUzyhK();
        parsableNalUnitBitArray.m8468puWeUzyhK();
        parsableNalUnitBitArray.m8468puWeUzyhK();
        parsableNalUnitBitArray.m8468puWeUzyhK();
        parsableNalUnitBitArray.m8468puWeUzyhK();
        if (parsableNalUnitBitArray.m8464RSAaYb() && parsableNalUnitBitArray.m8464RSAaYb()) {
            m8456zyhKq(parsableNalUnitBitArray);
        }
        parsableNalUnitBitArray.m8463DjtfZs(2);
        if (parsableNalUnitBitArray.m8464RSAaYb()) {
            parsableNalUnitBitArray.m8463DjtfZs(8);
            parsableNalUnitBitArray.m8468puWeUzyhK();
            parsableNalUnitBitArray.m8468puWeUzyhK();
            parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
        }
        m8460zyhKqkFVOX(parsableNalUnitBitArray);
        if (parsableNalUnitBitArray.m8464RSAaYb()) {
            int iM8468puWeUzyhK12 = parsableNalUnitBitArray.m8468puWeUzyhK();
            for (int i14 = 0; i14 < iM8468puWeUzyhK12; i14++) {
                parsableNalUnitBitArray.m8463DjtfZs(iM8468puWeUzyhK11 + 5);
            }
        }
        parsableNalUnitBitArray.m8463DjtfZs(2);
        float f = 1.0f;
        if (parsableNalUnitBitArray.m8464RSAaYb()) {
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                int iM8473oBRSAaY5 = parsableNalUnitBitArray.m8473oBRSAaY(8);
                if (iM8473oBRSAaY5 == 255) {
                    int iM8473oBRSAaY6 = parsableNalUnitBitArray.m8473oBRSAaY(16);
                    int iM8473oBRSAaY7 = parsableNalUnitBitArray.m8473oBRSAaY(16);
                    if (iM8473oBRSAaY6 != 0 && iM8473oBRSAaY7 != 0) {
                        f = iM8473oBRSAaY6 / iM8473oBRSAaY7;
                    }
                } else {
                    float[] fArr = f8256EcrQTnpuWeUzy;
                    if (iM8473oBRSAaY5 < fArr.length) {
                        f = fArr[iM8473oBRSAaY5];
                    } else {
                        Log.m8166puWeUzyhK("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM8473oBRSAaY5);
                    }
                }
            }
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
            }
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                parsableNalUnitBitArray.m8463DjtfZs(3);
                i7 = parsableNalUnitBitArray.m8464RSAaYb() ? 1 : 2;
                if (parsableNalUnitBitArray.m8464RSAaYb()) {
                    int iM8473oBRSAaY8 = parsableNalUnitBitArray.m8473oBRSAaY(8);
                    int iM8473oBRSAaY9 = parsableNalUnitBitArray.m8473oBRSAaY(8);
                    parsableNalUnitBitArray.m8463DjtfZs(8);
                    iM7349fZsNJMl = ColorInfo.m7349fZsNJMl(iM8473oBRSAaY8);
                    iM7352YbLdHgwGPDjtfZsN = ColorInfo.m7352YbLdHgwGPDjtfZsN(iM8473oBRSAaY9);
                } else {
                    iM7352YbLdHgwGPDjtfZsN = -1;
                }
            } else {
                iM7352YbLdHgwGPDjtfZsN = -1;
                i7 = -1;
            }
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                parsableNalUnitBitArray.m8468puWeUzyhK();
                parsableNalUnitBitArray.m8468puWeUzyhK();
            }
            parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                iM8468puWeUzyhK4 *= 2;
            }
            i6 = iM7352YbLdHgwGPDjtfZsN;
            i5 = i7;
            i3 = iM8468puWeUzyhK4;
            i4 = iM7349fZsNJMl;
        } else {
            i3 = iM8468puWeUzyhK4;
            i4 = -1;
            i5 = -1;
            i6 = -1;
        }
        return new H265SpsData(iM8473oBRSAaY2, zM8464RSAaYb, iM8473oBRSAaY3, i8, iM8468puWeUzyhK2, iM8468puWeUzyhK9, iM8468puWeUzyhK10, iArr, iM8473oBRSAaY4, iM8468puWeUzyhK, iM8468puWeUzyhK3, i3, f, iMax, i4, i5, i6);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static void m8450RSAaYbLdHgwGP(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int iM8468puWeUzyhK = parsableNalUnitBitArray.m8468puWeUzyhK() + 1;
        parsableNalUnitBitArray.m8463DjtfZs(8);
        for (int i = 0; i < iM8468puWeUzyhK; i++) {
            parsableNalUnitBitArray.m8468puWeUzyhK();
            parsableNalUnitBitArray.m8468puWeUzyhK();
            parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
        }
        parsableNalUnitBitArray.m8463DjtfZs(20);
    }

    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:119:0x0203  */
    /* JADX WARN: Code duplicated, block: B:122:0x020c  */
    /* JADX WARN: Code duplicated, block: B:125:0x0213  */
    /* JADX WARN: Code duplicated, block: B:128:0x021f  */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static SpsData m8451qkFVOXoB(byte[] bArr, int i, int i2) {
        int iM8468puWeUzyhK;
        boolean zM8464RSAaYb;
        int iM8468puWeUzyhK2;
        int i3;
        int i4;
        boolean z;
        int iM8468puWeUzyhK3;
        int i5;
        float f;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        boolean zM8464RSAaYb2;
        boolean zM8464RSAaYb3;
        int i12;
        int i13;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i, i2);
        int iM8473oBRSAaY = parsableNalUnitBitArray.m8473oBRSAaY(8);
        int iM8473oBRSAaY2 = parsableNalUnitBitArray.m8473oBRSAaY(8);
        int iM8473oBRSAaY3 = parsableNalUnitBitArray.m8473oBRSAaY(8);
        int iM8468puWeUzyhK4 = parsableNalUnitBitArray.m8468puWeUzyhK();
        if (iM8473oBRSAaY == 100 || iM8473oBRSAaY == 110 || iM8473oBRSAaY == 122 || iM8473oBRSAaY == 244 || iM8473oBRSAaY == 44 || iM8473oBRSAaY == 83 || iM8473oBRSAaY == 86 || iM8473oBRSAaY == 118 || iM8473oBRSAaY == 128 || iM8473oBRSAaY == 138) {
            iM8468puWeUzyhK = parsableNalUnitBitArray.m8468puWeUzyhK();
            zM8464RSAaYb = iM8468puWeUzyhK == 3 ? parsableNalUnitBitArray.m8464RSAaYb() : false;
            iM8468puWeUzyhK2 = parsableNalUnitBitArray.m8468puWeUzyhK();
            int iM8468puWeUzyhK5 = parsableNalUnitBitArray.m8468puWeUzyhK();
            parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                int i14 = iM8468puWeUzyhK != 3 ? 8 : 12;
                i3 = 16;
                int i15 = 0;
                while (i15 < i14) {
                    if (parsableNalUnitBitArray.m8464RSAaYb()) {
                        m8448EcrQTnpuWeU(parsableNalUnitBitArray, i15 < 6 ? 16 : 64);
                    }
                    i15++;
                }
            } else {
                i3 = 16;
            }
            i4 = iM8468puWeUzyhK5;
        } else {
            iM8468puWeUzyhK = 1;
            i3 = 16;
            i4 = 0;
            zM8464RSAaYb = false;
            iM8468puWeUzyhK2 = 0;
        }
        int iM8468puWeUzyhK6 = parsableNalUnitBitArray.m8468puWeUzyhK() + 4;
        int iM8468puWeUzyhK7 = parsableNalUnitBitArray.m8468puWeUzyhK();
        if (iM8468puWeUzyhK7 == 0) {
            iM8468puWeUzyhK3 = parsableNalUnitBitArray.m8468puWeUzyhK() + 4;
            iM8473oBRSAaY = iM8473oBRSAaY;
            iM8468puWeUzyhK7 = iM8468puWeUzyhK7;
            z = false;
        } else {
            if (iM8468puWeUzyhK7 == 1) {
                boolean zM8464RSAaYb4 = parsableNalUnitBitArray.m8464RSAaYb();
                parsableNalUnitBitArray.m8472qkFVOXoBRSAaY();
                parsableNalUnitBitArray.m8472qkFVOXoBRSAaY();
                long jM8468puWeUzyhK = parsableNalUnitBitArray.m8468puWeUzyhK();
                for (int i16 = 0; i16 < jM8468puWeUzyhK; i16++) {
                    parsableNalUnitBitArray.m8468puWeUzyhK();
                }
                z = zM8464RSAaYb4;
            } else {
                z = false;
            }
            iM8468puWeUzyhK3 = 0;
        }
        int iM8468puWeUzyhK8 = parsableNalUnitBitArray.m8468puWeUzyhK();
        parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
        int iM8468puWeUzyhK9 = parsableNalUnitBitArray.m8468puWeUzyhK() + 1;
        int iM8468puWeUzyhK10 = parsableNalUnitBitArray.m8468puWeUzyhK() + 1;
        boolean zM8464RSAaYb5 = parsableNalUnitBitArray.m8464RSAaYb();
        int i17 = (2 - (zM8464RSAaYb5 ? 1 : 0)) * iM8468puWeUzyhK10;
        if (!zM8464RSAaYb5) {
            parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
        }
        parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
        int i18 = iM8468puWeUzyhK9 * 16;
        int i19 = i17 * 16;
        if (parsableNalUnitBitArray.m8464RSAaYb()) {
            int iM8468puWeUzyhK11 = parsableNalUnitBitArray.m8468puWeUzyhK();
            int iM8468puWeUzyhK12 = parsableNalUnitBitArray.m8468puWeUzyhK();
            int iM8468puWeUzyhK13 = parsableNalUnitBitArray.m8468puWeUzyhK();
            int iM8468puWeUzyhK14 = parsableNalUnitBitArray.m8468puWeUzyhK();
            if (iM8468puWeUzyhK == 0) {
                i13 = 2 - (zM8464RSAaYb5 ? 1 : 0);
                i12 = 1;
            } else {
                i12 = iM8468puWeUzyhK == 3 ? 1 : 2;
                i13 = (iM8468puWeUzyhK == 1 ? 2 : 1) * (2 - (zM8464RSAaYb5 ? 1 : 0));
            }
            i18 -= (iM8468puWeUzyhK11 + iM8468puWeUzyhK12) * i12;
            i19 -= (iM8468puWeUzyhK13 + iM8468puWeUzyhK14) * i13;
        }
        int i20 = i18;
        int i21 = iM8473oBRSAaY;
        int iM8468puWeUzyhK15 = ((i21 == 44 || i21 == 86 || i21 == 100 || i21 == 110 || i21 == 122 || i21 == 244) && (iM8473oBRSAaY2 & 16) != 0) ? 0 : i3;
        float f2 = 1.0f;
        if (parsableNalUnitBitArray.m8464RSAaYb()) {
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                int iM8473oBRSAaY4 = parsableNalUnitBitArray.m8473oBRSAaY(8);
                if (iM8473oBRSAaY4 == 255) {
                    int i22 = i3;
                    int iM8473oBRSAaY5 = parsableNalUnitBitArray.m8473oBRSAaY(i22);
                    int iM8473oBRSAaY6 = parsableNalUnitBitArray.m8473oBRSAaY(i22);
                    if (iM8473oBRSAaY5 != 0 && iM8473oBRSAaY6 != 0) {
                        f2 = iM8473oBRSAaY5 / iM8473oBRSAaY6;
                    }
                } else {
                    float[] fArr = f8256EcrQTnpuWeUzy;
                    if (iM8473oBRSAaY4 < fArr.length) {
                        f2 = fArr[iM8473oBRSAaY4];
                    } else {
                        Log.m8166puWeUzyhK("NalUnitUtil", "Unexpected aspect_ratio_idc value: " + iM8473oBRSAaY4);
                    }
                }
            }
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
            }
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                parsableNalUnitBitArray.m8463DjtfZs(3);
                i10 = parsableNalUnitBitArray.m8464RSAaYb() ? 1 : 2;
                if (parsableNalUnitBitArray.m8464RSAaYb()) {
                    int iM8473oBRSAaY7 = parsableNalUnitBitArray.m8473oBRSAaY(8);
                    int iM8473oBRSAaY8 = parsableNalUnitBitArray.m8473oBRSAaY(8);
                    parsableNalUnitBitArray.m8463DjtfZs(8);
                    int iM7349fZsNJMl = ColorInfo.m7349fZsNJMl(iM8473oBRSAaY7);
                    int iM7352YbLdHgwGPDjtfZsN = ColorInfo.m7352YbLdHgwGPDjtfZsN(iM8473oBRSAaY8);
                    i11 = iM7349fZsNJMl;
                    i9 = iM7352YbLdHgwGPDjtfZsN;
                } else {
                    i9 = -1;
                }
                if (parsableNalUnitBitArray.m8464RSAaYb()) {
                    parsableNalUnitBitArray.m8468puWeUzyhK();
                    parsableNalUnitBitArray.m8468puWeUzyhK();
                }
                if (parsableNalUnitBitArray.m8464RSAaYb()) {
                    parsableNalUnitBitArray.m8463DjtfZs(65);
                }
                zM8464RSAaYb2 = parsableNalUnitBitArray.m8464RSAaYb();
                if (zM8464RSAaYb2) {
                    m8450RSAaYbLdHgwGP(parsableNalUnitBitArray);
                }
                zM8464RSAaYb3 = parsableNalUnitBitArray.m8464RSAaYb();
                if (zM8464RSAaYb3) {
                    m8450RSAaYbLdHgwGP(parsableNalUnitBitArray);
                }
                if (zM8464RSAaYb2 || zM8464RSAaYb3) {
                    parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
                }
                parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
                if (parsableNalUnitBitArray.m8464RSAaYb()) {
                    parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
                    parsableNalUnitBitArray.m8468puWeUzyhK();
                    parsableNalUnitBitArray.m8468puWeUzyhK();
                    parsableNalUnitBitArray.m8468puWeUzyhK();
                    parsableNalUnitBitArray.m8468puWeUzyhK();
                    iM8468puWeUzyhK15 = parsableNalUnitBitArray.m8468puWeUzyhK();
                    parsableNalUnitBitArray.m8468puWeUzyhK();
                }
                i8 = i9;
                i7 = i10;
                i5 = iM8468puWeUzyhK15;
                f = f2;
                i6 = i11;
            } else {
                i9 = -1;
                i10 = -1;
            }
            i11 = -1;
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                parsableNalUnitBitArray.m8468puWeUzyhK();
                parsableNalUnitBitArray.m8468puWeUzyhK();
            }
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                parsableNalUnitBitArray.m8463DjtfZs(65);
            }
            zM8464RSAaYb2 = parsableNalUnitBitArray.m8464RSAaYb();
            if (zM8464RSAaYb2) {
                m8450RSAaYbLdHgwGP(parsableNalUnitBitArray);
            }
            zM8464RSAaYb3 = parsableNalUnitBitArray.m8464RSAaYb();
            if (zM8464RSAaYb3) {
                m8450RSAaYbLdHgwGP(parsableNalUnitBitArray);
            }
            if (zM8464RSAaYb2) {
                parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
            } else {
                parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
            }
            parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
            if (parsableNalUnitBitArray.m8464RSAaYb()) {
                parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
                parsableNalUnitBitArray.m8468puWeUzyhK();
                parsableNalUnitBitArray.m8468puWeUzyhK();
                parsableNalUnitBitArray.m8468puWeUzyhK();
                parsableNalUnitBitArray.m8468puWeUzyhK();
                iM8468puWeUzyhK15 = parsableNalUnitBitArray.m8468puWeUzyhK();
                parsableNalUnitBitArray.m8468puWeUzyhK();
            }
            i8 = i9;
            i7 = i10;
            i5 = iM8468puWeUzyhK15;
            f = f2;
            i6 = i11;
        } else {
            i5 = iM8468puWeUzyhK15;
            f = 1.0f;
            i6 = -1;
            i7 = -1;
            i8 = -1;
        }
        return new SpsData(i21, iM8473oBRSAaY2, iM8473oBRSAaY3, iM8468puWeUzyhK4, iM8468puWeUzyhK8, i20, i19, f, iM8468puWeUzyhK2, i4, zM8464RSAaYb, zM8464RSAaYb5, iM8468puWeUzyhK6, iM8468puWeUzyhK7, iM8468puWeUzyhK3, z, i6, i7, i8, i5);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m8452ixm(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        Assertions.m8065qkFVOXoBRSAaY(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            m8454zyhKqkFVOX(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            m8454zyhKqkFVOX(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            m8454zyhKqkFVOX(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b = bArr[i5];
            if ((b & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b == 1) {
                    m8454zyhKqkFVOX(zArr);
                    return i6;
                }
                i5 -= 2;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static H265SpsData m8453puWeUzyhK(byte[] bArr, int i, int i2) {
        return m8449lCixm(bArr, i + 2, i2);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m8454zyhKqkFVOX(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static PpsData m8455YbLdHgwGPDjtfZsN(byte[] bArr, int i, int i2) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i, i2);
        int iM8468puWeUzyhK = parsableNalUnitBitArray.m8468puWeUzyhK();
        int iM8468puWeUzyhK2 = parsableNalUnitBitArray.m8468puWeUzyhK();
        parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
        return new PpsData(iM8468puWeUzyhK, iM8468puWeUzyhK2, parsableNalUnitBitArray.m8464RSAaYb());
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static void m8456zyhKq(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        for (int i = 0; i < 4; i++) {
            int i2 = 0;
            while (i2 < 6) {
                int i3 = 1;
                if (parsableNalUnitBitArray.m8464RSAaYb()) {
                    int iMin = Math.min(64, 1 << ((i << 1) + 4));
                    if (i > 1) {
                        parsableNalUnitBitArray.m8472qkFVOXoBRSAaY();
                    }
                    for (int i4 = 0; i4 < iMin; i4++) {
                        parsableNalUnitBitArray.m8472qkFVOXoBRSAaY();
                    }
                } else {
                    parsableNalUnitBitArray.m8468puWeUzyhK();
                }
                if (i == 3) {
                    i3 = 3;
                }
                i2 += i3;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m8457jtfZsNJMlC(byte[] bArr, int i) {
        return bArr[i + 3] & 31;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m8458qkFVOXoBRSAaY(String str, byte b) {
        return ("video/avc".equals(str) && (b & 31) == 6) || ("video/hevc".equals(str) && ((b & 126) >> 1) == 39);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static int m8459OXoBRSAaYbL(byte[] bArr, int i) {
        int i2;
        synchronized (f8258ixm) {
            int iM8446RSAaYb = 0;
            int i3 = 0;
            while (iM8446RSAaYb < i) {
                try {
                    iM8446RSAaYb = m8446RSAaYb(bArr, iM8446RSAaYb, i);
                    if (iM8446RSAaYb < i) {
                        int[] iArr = f8257RSAaYb;
                        if (iArr.length <= i3) {
                            f8257RSAaYb = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        f8257RSAaYb[i3] = iM8446RSAaYb;
                        iM8446RSAaYb += 3;
                        i3++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i2 = i - i3;
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < i3; i6++) {
                int i7 = f8257RSAaYb[i6] - i5;
                System.arraycopy(bArr, i5, bArr, i4, i7);
                int i8 = i4 + i7;
                int i9 = i8 + 1;
                bArr[i8] = 0;
                i4 = i8 + 2;
                bArr[i9] = 0;
                i5 += i7 + 3;
            }
            System.arraycopy(bArr, i5, bArr, i4, i2 - i4);
        }
        return i2;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m8460zyhKqkFVOX(ParsableNalUnitBitArray parsableNalUnitBitArray) {
        int iM8468puWeUzyhK = parsableNalUnitBitArray.m8468puWeUzyhK();
        int[] iArr = new int[0];
        int[] iArrCopyOf = new int[0];
        int i = -1;
        int i2 = -1;
        for (int i3 = 0; i3 < iM8468puWeUzyhK; i3++) {
            if (i3 == 0 || !parsableNalUnitBitArray.m8464RSAaYb()) {
                int iM8468puWeUzyhK2 = parsableNalUnitBitArray.m8468puWeUzyhK();
                int iM8468puWeUzyhK3 = parsableNalUnitBitArray.m8468puWeUzyhK();
                int[] iArr2 = new int[iM8468puWeUzyhK2];
                int i4 = 0;
                while (i4 < iM8468puWeUzyhK2) {
                    iArr2[i4] = (i4 > 0 ? iArr2[i4 - 1] : 0) - (parsableNalUnitBitArray.m8468puWeUzyhK() + 1);
                    parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
                    i4++;
                }
                int[] iArr3 = new int[iM8468puWeUzyhK3];
                int i5 = 0;
                while (i5 < iM8468puWeUzyhK3) {
                    iArr3[i5] = (i5 > 0 ? iArr3[i5 - 1] : 0) + parsableNalUnitBitArray.m8468puWeUzyhK() + 1;
                    parsableNalUnitBitArray.m8470YbLdHgwGPDjtfZsN();
                    i5++;
                }
                i = iM8468puWeUzyhK2;
                iArr = iArr2;
                i2 = iM8468puWeUzyhK3;
                iArrCopyOf = iArr3;
            } else {
                int i6 = i + i2;
                int iM8468puWeUzyhK4 = (1 - ((parsableNalUnitBitArray.m8464RSAaYb() ? 1 : 0) * 2)) * (parsableNalUnitBitArray.m8468puWeUzyhK() + 1);
                int i7 = i6 + 1;
                boolean[] zArr = new boolean[i7];
                for (int i8 = 0; i8 <= i6; i8++) {
                    if (parsableNalUnitBitArray.m8464RSAaYb()) {
                        zArr[i8] = true;
                    } else {
                        zArr[i8] = parsableNalUnitBitArray.m8464RSAaYb();
                    }
                }
                int[] iArr4 = new int[i7];
                int[] iArr5 = new int[i7];
                int i9 = 0;
                for (int i10 = i2 - 1; i10 >= 0; i10--) {
                    int i11 = iArrCopyOf[i10] + iM8468puWeUzyhK4;
                    if (i11 < 0 && zArr[i + i10]) {
                        iArr4[i9] = i11;
                        i9++;
                    }
                }
                if (iM8468puWeUzyhK4 < 0 && zArr[i6]) {
                    iArr4[i9] = iM8468puWeUzyhK4;
                    i9++;
                }
                for (int i12 = 0; i12 < i; i12++) {
                    int i13 = iArr[i12] + iM8468puWeUzyhK4;
                    if (i13 < 0 && zArr[i12]) {
                        iArr4[i9] = i13;
                        i9++;
                    }
                }
                int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i9);
                int i14 = 0;
                for (int i15 = i - 1; i15 >= 0; i15--) {
                    int i16 = iArr[i15] + iM8468puWeUzyhK4;
                    if (i16 > 0 && zArr[i15]) {
                        iArr5[i14] = i16;
                        i14++;
                    }
                }
                if (iM8468puWeUzyhK4 > 0 && zArr[i6]) {
                    iArr5[i14] = iM8468puWeUzyhK4;
                    i14++;
                }
                for (int i17 = 0; i17 < i2; i17++) {
                    int i18 = iArrCopyOf[i17] + iM8468puWeUzyhK4;
                    if (i18 > 0 && zArr[i + i17]) {
                        iArr5[i14] = i18;
                        i14++;
                    }
                }
                iArrCopyOf = Arrays.copyOf(iArr5, i14);
                iArr = iArrCopyOf2;
                i = i9;
                i2 = i14;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m8461oBRSAaY(byte[] bArr, int i) {
        return (bArr[i + 3] & 126) >> 1;
    }
}
