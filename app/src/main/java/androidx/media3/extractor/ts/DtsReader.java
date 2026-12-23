package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.DtsUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import com.dev47apps.obsdroidcam.Q;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class DtsReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f13104DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f13105RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f13106fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f13108lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f13110qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f13111ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f13112puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f13113zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Format f13114YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TrackOutput f13116jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f13118oBRSAaY;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f13117qkFVOXoBRSAaY = 0;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public long f13107EcrQTnpuWeU = -9223372036854775807L;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AtomicInteger f13103EcrQTnpuWeUzy = new AtomicInteger();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f13115zyhKq = -1;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f13109RSAaYbLdHgwGP = -1;

    public DtsReader(String str, int i, int i2) {
        this.f13113zyhKqkFVOX = new ParsableByteArray(new byte[i2]);
        this.f13111ixm = str;
        this.f13105RSAaYb = i;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private boolean m13169jtfZsNJMlC(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), i - this.f13112puWeUzyhK);
        parsableByteArray.m8227DjtfZs(bArr, this.f13112puWeUzyhK, iMin);
        int i2 = this.f13112puWeUzyhK + iMin;
        this.f13112puWeUzyhK = i2;
        return i2 == i;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) throws ParserException {
        Assertions.m8060lCixm(this.f13116jtfZsNJMlC);
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            switch (this.f13117qkFVOXoBRSAaY) {
                case 0:
                    if (m13170fZsNJMl(parsableByteArray)) {
                        int i = this.f13110qkFVOXoB;
                        if (i == 3 || i == 4) {
                            this.f13117qkFVOXoBRSAaY = 4;
                        } else if (i != 1) {
                            this.f13117qkFVOXoBRSAaY = 2;
                        } else {
                            this.f13117qkFVOXoBRSAaY = 1;
                        }
                    }
                    break;
                case 1:
                    if (m13169jtfZsNJMlC(parsableByteArray, this.f13113zyhKqkFVOX.m8269oBRSAaY(), 18)) {
                        m13174qkFVOXoBRSAaY();
                        this.f13113zyhKqkFVOX.m8246x6428a58a(0);
                        this.f13116jtfZsNJMlC.mo11070RSAaYb(this.f13113zyhKqkFVOX, 18);
                        this.f13117qkFVOXoBRSAaY = 6;
                    }
                    break;
                case 2:
                    if (m13169jtfZsNJMlC(parsableByteArray, this.f13113zyhKqkFVOX.m8269oBRSAaY(), 7)) {
                        this.f13115zyhKq = DtsUtil.m12117fZsNJMl(this.f13113zyhKqkFVOX.m8269oBRSAaY());
                        this.f13117qkFVOXoBRSAaY = 3;
                    }
                    break;
                case 3:
                    if (m13169jtfZsNJMlC(parsableByteArray, this.f13113zyhKqkFVOX.m8269oBRSAaY(), this.f13115zyhKq)) {
                        m13172puWeUzyhK();
                        this.f13113zyhKqkFVOX.m8246x6428a58a(0);
                        this.f13116jtfZsNJMlC.mo11070RSAaYb(this.f13113zyhKqkFVOX, this.f13115zyhKq);
                        this.f13117qkFVOXoBRSAaY = 6;
                    }
                    break;
                case 4:
                    if (m13169jtfZsNJMlC(parsableByteArray, this.f13113zyhKqkFVOX.m8269oBRSAaY(), 6)) {
                        int iM12115DjtfZs = DtsUtil.m12115DjtfZs(this.f13113zyhKqkFVOX.m8269oBRSAaY());
                        this.f13109RSAaYbLdHgwGP = iM12115DjtfZs;
                        int i2 = this.f13112puWeUzyhK;
                        if (i2 > iM12115DjtfZs) {
                            int i3 = i2 - iM12115DjtfZs;
                            this.f13112puWeUzyhK = i2 - i3;
                            parsableByteArray.m8246x6428a58a(parsableByteArray.m8264jtfZsNJMlC() - i3);
                        }
                        this.f13117qkFVOXoBRSAaY = 5;
                    }
                    break;
                case 5:
                    if (m13169jtfZsNJMlC(parsableByteArray, this.f13113zyhKqkFVOX.m8269oBRSAaY(), this.f13109RSAaYbLdHgwGP)) {
                        m13171lCixm();
                        this.f13113zyhKqkFVOX.m8246x6428a58a(0);
                        this.f13116jtfZsNJMlC.mo11070RSAaYb(this.f13113zyhKqkFVOX, this.f13109RSAaYbLdHgwGP);
                        this.f13117qkFVOXoBRSAaY = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), this.f13104DjtfZs - this.f13112puWeUzyhK);
                    this.f13116jtfZsNJMlC.mo11070RSAaYb(parsableByteArray, iMin);
                    int i4 = this.f13112puWeUzyhK + iMin;
                    this.f13112puWeUzyhK = i4;
                    if (i4 == this.f13104DjtfZs) {
                        Assertions.m8065qkFVOXoBRSAaY(this.f13107EcrQTnpuWeU != -9223372036854775807L);
                        this.f13116jtfZsNJMlC.mo9274jtfZsNJMlC(this.f13107EcrQTnpuWeU, this.f13110qkFVOXoB == 4 ? 0 : 1, this.f13104DjtfZs, 0, null);
                        this.f13107EcrQTnpuWeU += this.f13106fZsNJMl;
                        this.f13117qkFVOXoBRSAaY = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13118oBRSAaY = trackIdGenerator.m13329EcrQTnpuWeUzy();
        this.f13116jtfZsNJMlC = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 1);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m13170fZsNJMl(ParsableByteArray parsableByteArray) {
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i = this.f13108lCixm << 8;
            this.f13108lCixm = i;
            int iM8236EcrQTnpuWeU = i | parsableByteArray.m8236EcrQTnpuWeU();
            this.f13108lCixm = iM8236EcrQTnpuWeU;
            int iM12120ixm = DtsUtil.m12120ixm(iM8236EcrQTnpuWeU);
            this.f13110qkFVOXoB = iM12120ixm;
            if (iM12120ixm != 0) {
                byte[] bArrM8269oBRSAaY = this.f13113zyhKqkFVOX.m8269oBRSAaY();
                int i2 = this.f13108lCixm;
                bArrM8269oBRSAaY[0] = (byte) ((i2 >> 24) & 255);
                bArrM8269oBRSAaY[1] = (byte) ((i2 >> 16) & 255);
                bArrM8269oBRSAaY[2] = (byte) ((i2 >> 8) & 255);
                bArrM8269oBRSAaY[3] = (byte) (i2 & 255);
                this.f13112puWeUzyhK = 4;
                this.f13108lCixm = 0;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m13171lCixm() throws ParserException {
        DtsUtil.DtsHeader dtsHeaderM12123YbLdHgwGPDjtfZsN = DtsUtil.m12123YbLdHgwGPDjtfZsN(this.f13113zyhKqkFVOX.m8269oBRSAaY(), this.f13103EcrQTnpuWeUzy);
        if (this.f13110qkFVOXoB == 3) {
            m13173YbLdHgwGPDjtfZsN(dtsHeaderM12123YbLdHgwGPDjtfZsN);
        }
        this.f13104DjtfZs = dtsHeaderM12123YbLdHgwGPDjtfZsN.f11809RSAaYb;
        long j = dtsHeaderM12123YbLdHgwGPDjtfZsN.f11813oBRSAaY;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        this.f13106fZsNJMl = j;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m13172puWeUzyhK() throws ParserException {
        DtsUtil.DtsHeader dtsHeaderM12118lCixm = DtsUtil.m12118lCixm(this.f13113zyhKqkFVOX.m8269oBRSAaY());
        m13173YbLdHgwGPDjtfZsN(dtsHeaderM12118lCixm);
        this.f13104DjtfZs = dtsHeaderM12118lCixm.f11809RSAaYb;
        long j = dtsHeaderM12118lCixm.f11813oBRSAaY;
        if (j == -9223372036854775807L) {
            j = 0;
        }
        this.f13106fZsNJMl = j;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13117qkFVOXoBRSAaY = 0;
        this.f13112puWeUzyhK = 0;
        this.f13108lCixm = 0;
        this.f13107EcrQTnpuWeU = -9223372036854775807L;
        this.f13103EcrQTnpuWeUzy.set(0);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m13173YbLdHgwGPDjtfZsN(DtsUtil.DtsHeader dtsHeader) {
        int i;
        int i2 = dtsHeader.f11808EcrQTnpuWeUzy;
        if (i2 == -2147483647 || (i = dtsHeader.f11810ixm) == -1) {
            return;
        }
        Format format = this.f13114YbLdHgwGPDjtfZsN;
        if (format != null && i == format.f7254RSAaY && i2 == format.f7272LdHgwGPDjtfZsNJM && Util.m8380ixm(dtsHeader.f11811zyhKqkFVOX, format.f7273zyhKq)) {
            return;
        }
        Format format2 = this.f13114YbLdHgwGPDjtfZsN;
        Format formatM7454eUzyhK = (format2 == null ? new Format.Builder() : format2.m7402zyhKqkFVOX()).m7440vIEcrQTnpuWeU(this.f13118oBRSAaY).m7450AaYbLdH(dtsHeader.f11811zyhKqkFVOX).m7449OXoBRS(dtsHeader.f11810ixm).m7476oBRSAaYb(dtsHeader.f11808EcrQTnpuWeUzy).m7455SAaYbLdH(this.f13111ixm).m7477jtfZsNJMl(this.f13105RSAaYb).m7454eUzyhK();
        this.f13114YbLdHgwGPDjtfZsN = formatM7454eUzyhK;
        this.f13116jtfZsNJMlC.mo11108oBRSAaY(formatM7454eUzyhK);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13174qkFVOXoBRSAaY() {
        byte[] bArrM8269oBRSAaY = this.f13113zyhKqkFVOX.m8269oBRSAaY();
        if (this.f13114YbLdHgwGPDjtfZsN == null) {
            Format formatM12121puWeUzyhK = DtsUtil.m12121puWeUzyhK(bArrM8269oBRSAaY, this.f13118oBRSAaY, this.f13111ixm, this.f13105RSAaYb, null);
            this.f13114YbLdHgwGPDjtfZsN = formatM12121puWeUzyhK;
            this.f13116jtfZsNJMlC.mo11108oBRSAaY(formatM12121puWeUzyhK);
        }
        this.f13104DjtfZs = DtsUtil.m12114EcrQTnpuWeUzy(bArrM8269oBRSAaY);
        this.f13106fZsNJMl = Q.m18592RSAaYb(Util.m8392npuWeUzy(DtsUtil.m12125qkFVOXoBRSAaY(bArrM8269oBRSAaY), this.f13114YbLdHgwGPDjtfZsN.f7272LdHgwGPDjtfZsNJM));
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13107EcrQTnpuWeU = j;
    }
}
