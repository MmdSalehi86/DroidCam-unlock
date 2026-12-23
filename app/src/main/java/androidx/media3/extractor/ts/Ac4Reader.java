package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
public final class Ac4Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableByteArray f13051EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Format f13052DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f13053RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f13054fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f13055lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f13056qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f13057ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f13058puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableBitArray f13059zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f13060YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f13061zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TrackOutput f13062jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f13063qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f13064oBRSAaY;

    public Ac4Reader() {
        this(null, 0);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    private boolean m13136puWeUzyhK(ParsableByteArray parsableByteArray) {
        while (true) {
            if (parsableByteArray.m8258zyhKqkFVOX() <= 0) {
                return false;
            }
            if (this.f13055lCixm) {
                int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                this.f13055lCixm = iM8236EcrQTnpuWeU == 172;
                if (iM8236EcrQTnpuWeU == 64 || iM8236EcrQTnpuWeU == 65) {
                    this.f13054fZsNJMl = iM8236EcrQTnpuWeU == 65;
                    return true;
                }
            } else {
                this.f13055lCixm = parsableByteArray.m8236EcrQTnpuWeU() == 172;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private boolean m13137jtfZsNJMlC(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), i - this.f13058puWeUzyhK);
        parsableByteArray.m8227DjtfZs(bArr, this.f13058puWeUzyhK, iMin);
        int i2 = this.f13058puWeUzyhK + iMin;
        this.f13058puWeUzyhK = i2;
        return i2 == i;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    private void m13138qkFVOXoBRSAaY() {
        this.f13059zyhKqkFVOX.m8211EcrQTnpuWeU(0);
        Ac4Util.SyncFrameInfo syncFrameInfoM12027RSAaYb = Ac4Util.m12027RSAaYb(this.f13059zyhKqkFVOX);
        Format format = this.f13052DjtfZs;
        if (format == null || syncFrameInfoM12027RSAaYb.f11715ixm != format.f7254RSAaY || syncFrameInfoM12027RSAaYb.f11713EcrQTnpuWeUzy != format.f7272LdHgwGPDjtfZsNJM || !"audio/ac4".equals(format.f7273zyhKq)) {
            Format formatM7454eUzyhK = new Format.Builder().m7440vIEcrQTnpuWeU(this.f13064oBRSAaY).m7450AaYbLdH("audio/ac4").m7449OXoBRS(syncFrameInfoM12027RSAaYb.f11715ixm).m7476oBRSAaYb(syncFrameInfoM12027RSAaYb.f11713EcrQTnpuWeUzy).m7455SAaYbLdH(this.f13057ixm).m7477jtfZsNJMl(this.f13053RSAaYb).m7454eUzyhK();
            this.f13052DjtfZs = formatM7454eUzyhK;
            this.f13062jtfZsNJMlC.mo11108oBRSAaY(formatM7454eUzyhK);
        }
        this.f13056qkFVOXoB = syncFrameInfoM12027RSAaYb.f11714RSAaYb;
        this.f13060YbLdHgwGPDjtfZsN = (((long) syncFrameInfoM12027RSAaYb.f11717oBRSAaY) * 1000000) / ((long) this.f13052DjtfZs.f7272LdHgwGPDjtfZsNJM);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        Assertions.m8060lCixm(this.f13062jtfZsNJMlC);
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i = this.f13063qkFVOXoBRSAaY;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), this.f13056qkFVOXoB - this.f13058puWeUzyhK);
                        this.f13062jtfZsNJMlC.mo11070RSAaYb(parsableByteArray, iMin);
                        int i2 = this.f13058puWeUzyhK + iMin;
                        this.f13058puWeUzyhK = i2;
                        if (i2 == this.f13056qkFVOXoB) {
                            Assertions.m8065qkFVOXoBRSAaY(this.f13061zyhKq != -9223372036854775807L);
                            this.f13062jtfZsNJMlC.mo9274jtfZsNJMlC(this.f13061zyhKq, 1, this.f13056qkFVOXoB, 0, null);
                            this.f13061zyhKq += this.f13060YbLdHgwGPDjtfZsN;
                            this.f13063qkFVOXoBRSAaY = 0;
                        }
                    }
                } else if (m13137jtfZsNJMlC(parsableByteArray, this.f13051EcrQTnpuWeUzy.m8269oBRSAaY(), 16)) {
                    m13138qkFVOXoBRSAaY();
                    this.f13051EcrQTnpuWeUzy.m8246x6428a58a(0);
                    this.f13062jtfZsNJMlC.mo11070RSAaYb(this.f13051EcrQTnpuWeUzy, 16);
                    this.f13063qkFVOXoBRSAaY = 2;
                }
            } else if (m13136puWeUzyhK(parsableByteArray)) {
                this.f13063qkFVOXoBRSAaY = 1;
                this.f13051EcrQTnpuWeUzy.m8269oBRSAaY()[0] = -84;
                this.f13051EcrQTnpuWeUzy.m8269oBRSAaY()[1] = (byte) (this.f13054fZsNJMl ? 65 : 64);
                this.f13058puWeUzyhK = 2;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13064oBRSAaY = trackIdGenerator.m13329EcrQTnpuWeUzy();
        this.f13062jtfZsNJMlC = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 1);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13063qkFVOXoBRSAaY = 0;
        this.f13058puWeUzyhK = 0;
        this.f13055lCixm = false;
        this.f13054fZsNJMl = false;
        this.f13061zyhKq = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13061zyhKq = j;
    }

    public Ac4Reader(String str, int i) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[16]);
        this.f13059zyhKqkFVOX = parsableBitArray;
        this.f13051EcrQTnpuWeUzy = new ParsableByteArray(parsableBitArray.f8199zyhKqkFVOX);
        this.f13063qkFVOXoBRSAaY = 0;
        this.f13058puWeUzyhK = 0;
        this.f13055lCixm = false;
        this.f13054fZsNJMl = false;
        this.f13061zyhKq = -9223372036854775807L;
        this.f13057ixm = str;
        this.f13053RSAaYb = i;
    }
}
