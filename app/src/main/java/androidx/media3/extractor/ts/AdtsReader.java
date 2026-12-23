package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.applovin.shadow.okio.Segment;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class AdtsReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static final byte[] f13078sNJMlCixm = {73, 68, 51};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableBitArray f13079EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f13080DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f13081RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f13082fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f13083EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f13084lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public TrackOutput f13085lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f13086DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f13087RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f13088qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f13089ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f13090ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public TrackOutput f13091puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f13092zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f13093YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f13094zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String f13095jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public long f13096xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public TrackOutput f13097qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public long f13098OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f13099zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f13100oBRSAaY;

    public AdtsReader(boolean z) {
        this(z, null, 0);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    private boolean m13145lCixm(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), i - this.f13082fZsNJMl);
        parsableByteArray.m8227DjtfZs(bArr, this.f13082fZsNJMl, iMin);
        int i2 = this.f13082fZsNJMl + iMin;
        this.f13082fZsNJMl = i2;
        return i2 == i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static boolean m13146qkFVOXoB(int i) {
        return (i & 65526) == 65520;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        m13158jtfZsNJMlC();
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i = this.f13084lCixm;
            if (i == 0) {
                m13148fZsNJMl(parsableByteArray);
            } else if (i == 1) {
                m13160qkFVOXoBRSAaY(parsableByteArray);
            } else if (i != 2) {
                if (i == 3) {
                    if (m13145lCixm(parsableByteArray, this.f13079EcrQTnpuWeUzy.f8199zyhKqkFVOX, this.f13080DjtfZs ? 7 : 5)) {
                        m13157zyhKq();
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException();
                    }
                    m13149EcrQTnpuWeU(parsableByteArray);
                }
            } else if (m13145lCixm(parsableByteArray, this.f13090ixm.m8269oBRSAaY(), 10)) {
                m13153RSAaYbLdHgwGP();
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m13147DjtfZs(byte b, byte b2) {
        return m13146qkFVOXoB(((b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13095jtfZsNJMlC = trackIdGenerator.m13329EcrQTnpuWeUzy();
        TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 1);
        this.f13097qkFVOXoBRSAaY = trackOutputMo9268RSAaYb;
        this.f13085lCixm = trackOutputMo9268RSAaYb;
        if (!this.f13092zyhKqkFVOX) {
            this.f13091puWeUzyhK = new DiscardingTrackOutput();
            return;
        }
        trackIdGenerator.m13332zyhKqkFVOX();
        TrackOutput trackOutputMo9268RSAaYb2 = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 5);
        this.f13091puWeUzyhK = trackOutputMo9268RSAaYb2;
        trackOutputMo9268RSAaYb2.mo11108oBRSAaY(new Format.Builder().m7440vIEcrQTnpuWeU(trackIdGenerator.m13329EcrQTnpuWeUzy()).m7450AaYbLdH("application/id3").m7454eUzyhK());
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m13148fZsNJMl(ParsableByteArray parsableByteArray) {
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        while (iM8264jtfZsNJMlC < iM8266qkFVOXoBRSAaY) {
            int i = iM8264jtfZsNJMlC + 1;
            byte b = bArrM8269oBRSAaY[iM8264jtfZsNJMlC];
            int i2 = b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (this.f13093YbLdHgwGPDjtfZsN == 512 && m13147DjtfZs((byte) -1, (byte) i2) && (this.f13088qkFVOXoB || m13155puWeUzyhK(parsableByteArray, iM8264jtfZsNJMlC - 1))) {
                this.f13083EcrQTnpuWeU = (b & 8) >> 3;
                this.f13080DjtfZs = (b & 1) == 0;
                if (this.f13088qkFVOXoB) {
                    m13154ixm();
                } else {
                    m13161OXoBRSAaYbL();
                }
                parsableByteArray.m8246x6428a58a(i);
                return;
            }
            int i3 = this.f13093YbLdHgwGPDjtfZsN;
            int i4 = i2 | i3;
            if (i4 == 329) {
                this.f13093YbLdHgwGPDjtfZsN = 768;
            } else if (i4 == 511) {
                this.f13093YbLdHgwGPDjtfZsN = 512;
            } else if (i4 == 836) {
                this.f13093YbLdHgwGPDjtfZsN = Segment.SHARE_MINIMUM;
            } else if (i4 == 1075) {
                m13150lCixm();
                parsableByteArray.m8246x6428a58a(i);
                return;
            } else if (i3 != 256) {
                this.f13093YbLdHgwGPDjtfZsN = 256;
            }
            iM8264jtfZsNJMlC = i;
        }
        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m13149EcrQTnpuWeU(ParsableByteArray parsableByteArray) {
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), this.f13086DjtfZsNJMl - this.f13082fZsNJMl);
        this.f13085lCixm.mo11070RSAaYb(parsableByteArray, iMin);
        int i = this.f13082fZsNJMl + iMin;
        this.f13082fZsNJMl = i;
        if (i == this.f13086DjtfZsNJMl) {
            Assertions.m8065qkFVOXoBRSAaY(this.f13089ixm != -9223372036854775807L);
            this.f13085lCixm.mo9274jtfZsNJMlC(this.f13089ixm, 1, this.f13086DjtfZsNJMl, 0, null);
            this.f13089ixm += this.f13096xm;
            m13152DjtfZsNJMl();
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m13150lCixm() {
        this.f13084lCixm = 2;
        this.f13082fZsNJMl = f13078sNJMlCixm.length;
        this.f13086DjtfZsNJMl = 0;
        this.f13090ixm.m8246x6428a58a(0);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean m13151sNJMlCixm(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        if (parsableByteArray.m8258zyhKqkFVOX() < i) {
            return false;
        }
        parsableByteArray.m8227DjtfZs(bArr, 0, i);
        return true;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m13152DjtfZsNJMl() {
        this.f13084lCixm = 0;
        this.f13082fZsNJMl = 0;
        this.f13093YbLdHgwGPDjtfZsN = 256;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m13153RSAaYbLdHgwGP() {
        this.f13091puWeUzyhK.mo11070RSAaYb(this.f13090ixm, 10);
        this.f13090ixm.m8246x6428a58a(6);
        m13159xm(this.f13091puWeUzyhK, 0L, 10, this.f13090ixm.m8243ZsNJMlCixm() + 10);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m13154ixm() {
        this.f13084lCixm = 3;
        this.f13082fZsNJMl = 0;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m13155puWeUzyhK(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m8246x6428a58a(i + 1);
        if (!m13151sNJMlCixm(parsableByteArray, this.f13079EcrQTnpuWeUzy.f8199zyhKqkFVOX, 1)) {
            return false;
        }
        this.f13079EcrQTnpuWeUzy.m8211EcrQTnpuWeU(4);
        int iM8217puWeUzyhK = this.f13079EcrQTnpuWeUzy.m8217puWeUzyhK(1);
        int i2 = this.f13094zyhKq;
        if (i2 != -1 && iM8217puWeUzyhK != i2) {
            return false;
        }
        if (this.f13087RSAaYbLdHgwGP != -1) {
            if (!m13151sNJMlCixm(parsableByteArray, this.f13079EcrQTnpuWeUzy.f8199zyhKqkFVOX, 1)) {
                return true;
            }
            this.f13079EcrQTnpuWeUzy.m8211EcrQTnpuWeU(2);
            if (this.f13079EcrQTnpuWeUzy.m8217puWeUzyhK(4) != this.f13087RSAaYbLdHgwGP) {
                return false;
            }
            parsableByteArray.m8246x6428a58a(i + 2);
        }
        if (!m13151sNJMlCixm(parsableByteArray, this.f13079EcrQTnpuWeUzy.f8199zyhKqkFVOX, 4)) {
            return true;
        }
        this.f13079EcrQTnpuWeUzy.m8211EcrQTnpuWeU(14);
        int iM8217puWeUzyhK2 = this.f13079EcrQTnpuWeUzy.m8217puWeUzyhK(13);
        if (iM8217puWeUzyhK2 < 7) {
            return false;
        }
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
        int i3 = i + iM8217puWeUzyhK2;
        if (i3 >= iM8266qkFVOXoBRSAaY) {
            return true;
        }
        byte b = bArrM8269oBRSAaY[i3];
        if (b == -1) {
            int i4 = i3 + 1;
            if (i4 == iM8266qkFVOXoBRSAaY) {
                return true;
            }
            return m13147DjtfZs((byte) -1, bArrM8269oBRSAaY[i4]) && ((bArrM8269oBRSAaY[i4] & 8) >> 3) == iM8217puWeUzyhK;
        }
        if (b != 73) {
            return false;
        }
        int i5 = i3 + 1;
        if (i5 == iM8266qkFVOXoBRSAaY) {
            return true;
        }
        if (bArrM8269oBRSAaY[i5] != 68) {
            return false;
        }
        int i6 = i3 + 2;
        return i6 == iM8266qkFVOXoBRSAaY || bArrM8269oBRSAaY[i6] == 51;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13089ixm = -9223372036854775807L;
        m13162zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long m13156YbLdHgwGPDjtfZsN() {
        return this.f13098OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m13157zyhKq() {
        this.f13079EcrQTnpuWeUzy.m8211EcrQTnpuWeU(0);
        if (this.f13099zyhKqkFVOX) {
            this.f13079EcrQTnpuWeUzy.m8223OXoBRSAaYbL(10);
        } else {
            int i = 2;
            int iM8217puWeUzyhK = this.f13079EcrQTnpuWeUzy.m8217puWeUzyhK(2) + 1;
            if (iM8217puWeUzyhK != 2) {
                Log.m8166puWeUzyhK("AdtsReader", "Detected audio object type: " + iM8217puWeUzyhK + ", but assuming AAC LC.");
            } else {
                i = iM8217puWeUzyhK;
            }
            this.f13079EcrQTnpuWeUzy.m8223OXoBRSAaYbL(5);
            byte[] bArrM12013zyhKqkFVOX = AacUtil.m12013zyhKqkFVOX(i, this.f13087RSAaYbLdHgwGP, this.f13079EcrQTnpuWeUzy.m8217puWeUzyhK(3));
            AacUtil.Config configM12015oBRSAaY = AacUtil.m12015oBRSAaY(bArrM12013zyhKqkFVOX);
            Format formatM7454eUzyhK = new Format.Builder().m7440vIEcrQTnpuWeU(this.f13095jtfZsNJMlC).m7450AaYbLdH("audio/mp4a-latm").m7447xb13f1487(configM12015oBRSAaY.f11697ixm).m7449OXoBRS(configM12015oBRSAaY.f11696EcrQTnpuWeUzy).m7476oBRSAaYb(configM12015oBRSAaY.f11698zyhKqkFVOX).m7445(Collections.singletonList(bArrM12013zyhKqkFVOX)).m7455SAaYbLdH(this.f13081RSAaYb).m7477jtfZsNJMl(this.f13100oBRSAaY).m7454eUzyhK();
            this.f13098OXoBRSAaYbL = 1024000000 / ((long) formatM7454eUzyhK.f7272LdHgwGPDjtfZsNJM);
            this.f13097qkFVOXoBRSAaY.mo11108oBRSAaY(formatM7454eUzyhK);
            this.f13099zyhKqkFVOX = true;
        }
        this.f13079EcrQTnpuWeUzy.m8223OXoBRSAaYbL(4);
        int iM8217puWeUzyhK2 = this.f13079EcrQTnpuWeUzy.m8217puWeUzyhK(13);
        int i2 = iM8217puWeUzyhK2 - 7;
        if (this.f13080DjtfZs) {
            i2 = iM8217puWeUzyhK2 - 9;
        }
        m13159xm(this.f13097qkFVOXoBRSAaY, this.f13098OXoBRSAaYbL, 0, i2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m13158jtfZsNJMlC() {
        Assertions.m8066oBRSAaY(this.f13097qkFVOXoBRSAaY);
        Util.m8338lCixm(this.f13085lCixm);
        Util.m8338lCixm(this.f13091puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m13159xm(TrackOutput trackOutput, long j, int i, int i2) {
        this.f13084lCixm = 4;
        this.f13082fZsNJMl = i;
        this.f13085lCixm = trackOutput;
        this.f13096xm = j;
        this.f13086DjtfZsNJMl = i2;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13160qkFVOXoBRSAaY(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m8258zyhKqkFVOX() == 0) {
            return;
        }
        this.f13079EcrQTnpuWeUzy.f8199zyhKqkFVOX[0] = parsableByteArray.m8269oBRSAaY()[parsableByteArray.m8264jtfZsNJMlC()];
        this.f13079EcrQTnpuWeUzy.m8211EcrQTnpuWeU(2);
        int iM8217puWeUzyhK = this.f13079EcrQTnpuWeUzy.m8217puWeUzyhK(4);
        int i = this.f13087RSAaYbLdHgwGP;
        if (i != -1 && iM8217puWeUzyhK != i) {
            m13162zyhKqkFVOX();
            return;
        }
        if (!this.f13088qkFVOXoB) {
            this.f13088qkFVOXoB = true;
            this.f13094zyhKq = this.f13083EcrQTnpuWeU;
            this.f13087RSAaYbLdHgwGP = iM8217puWeUzyhK;
        }
        m13154ixm();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m13161OXoBRSAaYbL() {
        this.f13084lCixm = 1;
        this.f13082fZsNJMl = 0;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m13162zyhKqkFVOX() {
        this.f13088qkFVOXoB = false;
        m13152DjtfZsNJMl();
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13089ixm = j;
    }

    public AdtsReader(boolean z, String str, int i) {
        this.f13079EcrQTnpuWeUzy = new ParsableBitArray(new byte[7]);
        this.f13090ixm = new ParsableByteArray(Arrays.copyOf(f13078sNJMlCixm, 10));
        m13152DjtfZsNJMl();
        this.f13094zyhKq = -1;
        this.f13087RSAaYbLdHgwGP = -1;
        this.f13098OXoBRSAaYbL = -9223372036854775807L;
        this.f13089ixm = -9223372036854775807L;
        this.f13092zyhKqkFVOX = z;
        this.f13081RSAaYb = str;
        this.f13100oBRSAaY = i;
    }
}
