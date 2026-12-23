package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.applovin.shadow.okio.Segment;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Collections;

/* JADX INFO: loaded from: classes.dex */
public final class LatmReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f13256EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f13257DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ParsableBitArray f13258RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f13259fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f13260EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f13261lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f13262lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f13263DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f13264RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f13265qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f13266ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f13267ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f13268puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f13269zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f13270YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f13271zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String f13272jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public String f13273xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Format f13274qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public long f13275OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f13276zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public TrackOutput f13277oBRSAaY;

    public LatmReader(String str, int i) {
        this.f13269zyhKqkFVOX = str;
        this.f13256EcrQTnpuWeUzy = i;
        ParsableByteArray parsableByteArray = new ParsableByteArray(Segment.SHARE_MINIMUM);
        this.f13267ixm = parsableByteArray;
        this.f13258RSAaYb = new ParsableBitArray(parsableByteArray.m8269oBRSAaY());
        this.f13257DjtfZs = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static long m13221jtfZsNJMlC(ParsableBitArray parsableBitArray) {
        return parsableBitArray.m8217puWeUzyhK((parsableBitArray.m8217puWeUzyhK(2) + 1) * 8);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) throws ParserException {
        Assertions.m8060lCixm(this.f13277oBRSAaY);
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i = this.f13268puWeUzyhK;
            if (i != 0) {
                if (i == 1) {
                    int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                    if ((iM8236EcrQTnpuWeU & Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE) == 224) {
                        this.f13270YbLdHgwGPDjtfZsN = iM8236EcrQTnpuWeU;
                        this.f13268puWeUzyhK = 2;
                    } else if (iM8236EcrQTnpuWeU != 86) {
                        this.f13268puWeUzyhK = 0;
                    }
                } else if (i == 2) {
                    int iM8236EcrQTnpuWeU2 = ((this.f13270YbLdHgwGPDjtfZsN & (-225)) << 8) | parsableByteArray.m8236EcrQTnpuWeU();
                    this.f13259fZsNJMl = iM8236EcrQTnpuWeU2;
                    if (iM8236EcrQTnpuWeU2 > this.f13267ixm.m8269oBRSAaY().length) {
                        m13225qkFVOXoB(this.f13259fZsNJMl);
                    }
                    this.f13261lCixm = 0;
                    this.f13268puWeUzyhK = 3;
                } else {
                    if (i != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), this.f13259fZsNJMl - this.f13261lCixm);
                    parsableByteArray.m8227DjtfZs(this.f13258RSAaYb.f8199zyhKqkFVOX, this.f13261lCixm, iMin);
                    int i2 = this.f13261lCixm + iMin;
                    this.f13261lCixm = i2;
                    if (i2 == this.f13259fZsNJMl) {
                        this.f13258RSAaYb.m8211EcrQTnpuWeU(0);
                        m13228qkFVOXoBRSAaY(this.f13258RSAaYb);
                        this.f13268puWeUzyhK = 0;
                    }
                }
            } else if (parsableByteArray.m8236EcrQTnpuWeU() == 86) {
                this.f13268puWeUzyhK = 1;
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m13222DjtfZs(ParsableBitArray parsableBitArray) throws ParserException {
        boolean zM8222qkFVOXoBRSAaY;
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(1);
        int iM8217puWeUzyhK2 = iM8217puWeUzyhK == 1 ? parsableBitArray.m8217puWeUzyhK(1) : 0;
        this.f13271zyhKq = iM8217puWeUzyhK2;
        if (iM8217puWeUzyhK2 != 0) {
            throw ParserException.m7662zyhKqkFVOX(null, null);
        }
        if (iM8217puWeUzyhK == 1) {
            m13221jtfZsNJMlC(parsableBitArray);
        }
        if (!parsableBitArray.m8222qkFVOXoBRSAaY()) {
            throw ParserException.m7662zyhKqkFVOX(null, null);
        }
        this.f13264RSAaYbLdHgwGP = parsableBitArray.m8217puWeUzyhK(6);
        int iM8217puWeUzyhK3 = parsableBitArray.m8217puWeUzyhK(4);
        int iM8217puWeUzyhK4 = parsableBitArray.m8217puWeUzyhK(3);
        if (iM8217puWeUzyhK3 != 0 || iM8217puWeUzyhK4 != 0) {
            throw ParserException.m7662zyhKqkFVOX(null, null);
        }
        if (iM8217puWeUzyhK == 0) {
            int iM8225oBRSAaY = parsableBitArray.m8225oBRSAaY();
            int iM13226puWeUzyhK = m13226puWeUzyhK(parsableBitArray);
            parsableBitArray.m8211EcrQTnpuWeU(iM8225oBRSAaY);
            byte[] bArr = new byte[(iM13226puWeUzyhK + 7) / 8];
            parsableBitArray.m8212lCixm(bArr, 0, iM13226puWeUzyhK);
            Format formatM7454eUzyhK = new Format.Builder().m7440vIEcrQTnpuWeU(this.f13272jtfZsNJMlC).m7450AaYbLdH("audio/mp4a-latm").m7447xb13f1487(this.f13273xm).m7449OXoBRS(this.f13262lCixm).m7476oBRSAaYb(this.f13263DjtfZsNJMl).m7445(Collections.singletonList(bArr)).m7455SAaYbLdH(this.f13269zyhKqkFVOX).m7477jtfZsNJMl(this.f13256EcrQTnpuWeUzy).m7454eUzyhK();
            if (!formatM7454eUzyhK.equals(this.f13274qkFVOXoBRSAaY)) {
                this.f13274qkFVOXoBRSAaY = formatM7454eUzyhK;
                this.f13266ixm = 1024000000 / ((long) formatM7454eUzyhK.f7272LdHgwGPDjtfZsNJM);
                this.f13277oBRSAaY.mo11108oBRSAaY(formatM7454eUzyhK);
            }
        } else {
            parsableBitArray.m8223OXoBRSAaYbL(((int) m13221jtfZsNJMlC(parsableBitArray)) - m13226puWeUzyhK(parsableBitArray));
        }
        m13224lCixm(parsableBitArray);
        boolean zM8222qkFVOXoBRSAaY2 = parsableBitArray.m8222qkFVOXoBRSAaY();
        this.f13276zyhKqkFVOX = zM8222qkFVOXoBRSAaY2;
        this.f13275OXoBRSAaYbL = 0L;
        if (zM8222qkFVOXoBRSAaY2) {
            if (iM8217puWeUzyhK == 1) {
                this.f13275OXoBRSAaYbL = m13221jtfZsNJMlC(parsableBitArray);
            } else {
                do {
                    zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
                    this.f13275OXoBRSAaYbL = (this.f13275OXoBRSAaYbL << 8) + ((long) parsableBitArray.m8217puWeUzyhK(8));
                } while (zM8222qkFVOXoBRSAaY);
            }
        }
        if (parsableBitArray.m8222qkFVOXoBRSAaY()) {
            parsableBitArray.m8223OXoBRSAaYbL(8);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13277oBRSAaY = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 1);
        this.f13272jtfZsNJMlC = trackIdGenerator.m13329EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m13223fZsNJMl(ParsableBitArray parsableBitArray) throws ParserException {
        int iM8217puWeUzyhK;
        if (this.f13260EcrQTnpuWeU != 0) {
            throw ParserException.m7662zyhKqkFVOX(null, null);
        }
        int i = 0;
        do {
            iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(8);
            i += iM8217puWeUzyhK;
        } while (iM8217puWeUzyhK == 255);
        return i;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m13224lCixm(ParsableBitArray parsableBitArray) {
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(3);
        this.f13260EcrQTnpuWeU = iM8217puWeUzyhK;
        if (iM8217puWeUzyhK == 0) {
            parsableBitArray.m8223OXoBRSAaYbL(8);
            return;
        }
        if (iM8217puWeUzyhK == 1) {
            parsableBitArray.m8223OXoBRSAaYbL(9);
            return;
        }
        if (iM8217puWeUzyhK == 3 || iM8217puWeUzyhK == 4 || iM8217puWeUzyhK == 5) {
            parsableBitArray.m8223OXoBRSAaYbL(6);
        } else {
            if (iM8217puWeUzyhK != 6 && iM8217puWeUzyhK != 7) {
                throw new IllegalStateException();
            }
            parsableBitArray.m8223OXoBRSAaYbL(1);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m13225qkFVOXoB(int i) {
        this.f13267ixm.m8251sNJMlCixm(i);
        this.f13258RSAaYb.m8220zyhKq(this.f13267ixm.m8269oBRSAaY());
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m13226puWeUzyhK(ParsableBitArray parsableBitArray) throws ParserException {
        int iM8207EcrQTnpuWeUzy = parsableBitArray.m8207EcrQTnpuWeUzy();
        AacUtil.Config configM12011RSAaYb = AacUtil.m12011RSAaYb(parsableBitArray, true);
        this.f13273xm = configM12011RSAaYb.f11697ixm;
        this.f13263DjtfZsNJMl = configM12011RSAaYb.f11698zyhKqkFVOX;
        this.f13262lCixm = configM12011RSAaYb.f11696EcrQTnpuWeUzy;
        return iM8207EcrQTnpuWeUzy - parsableBitArray.m8207EcrQTnpuWeUzy();
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13268puWeUzyhK = 0;
        this.f13257DjtfZs = -9223372036854775807L;
        this.f13265qkFVOXoB = false;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m13227YbLdHgwGPDjtfZsN(ParsableBitArray parsableBitArray, int i) {
        int iM8225oBRSAaY = parsableBitArray.m8225oBRSAaY();
        if ((iM8225oBRSAaY & 7) == 0) {
            this.f13267ixm.m8246x6428a58a(iM8225oBRSAaY >> 3);
        } else {
            parsableBitArray.m8212lCixm(this.f13267ixm.m8269oBRSAaY(), 0, i * 8);
            this.f13267ixm.m8246x6428a58a(0);
        }
        this.f13277oBRSAaY.mo11070RSAaYb(this.f13267ixm, i);
        Assertions.m8065qkFVOXoBRSAaY(this.f13257DjtfZs != -9223372036854775807L);
        this.f13277oBRSAaY.mo9274jtfZsNJMlC(this.f13257DjtfZs, 1, i, 0, null);
        this.f13257DjtfZs += this.f13266ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13228qkFVOXoBRSAaY(ParsableBitArray parsableBitArray) throws ParserException {
        if (!parsableBitArray.m8222qkFVOXoBRSAaY()) {
            this.f13265qkFVOXoB = true;
            m13222DjtfZs(parsableBitArray);
        } else if (!this.f13265qkFVOXoB) {
            return;
        }
        if (this.f13271zyhKq != 0) {
            throw ParserException.m7662zyhKqkFVOX(null, null);
        }
        if (this.f13264RSAaYbLdHgwGP != 0) {
            throw ParserException.m7662zyhKqkFVOX(null, null);
        }
        m13227YbLdHgwGPDjtfZsN(parsableBitArray, m13223fZsNJMl(parsableBitArray));
        if (this.f13276zyhKqkFVOX) {
            parsableBitArray.m8223OXoBRSAaYbL((int) this.f13275OXoBRSAaYbL);
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13257DjtfZs = j;
    }
}
