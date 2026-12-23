package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.Ac3Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
public final class Ac3Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ParsableByteArray f13034EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f13035DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f13036RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f13037fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f13038lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f13039qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f13040ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f13041puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableBitArray f13042zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public Format f13043YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TrackOutput f13044jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f13045qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f13046oBRSAaY;

    public Ac3Reader() {
        this(null, 0);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        Assertions.m8060lCixm(this.f13044jtfZsNJMlC);
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int i = this.f13045qkFVOXoBRSAaY;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), this.f13035DjtfZs - this.f13041puWeUzyhK);
                        this.f13044jtfZsNJMlC.mo11070RSAaYb(parsableByteArray, iMin);
                        int i2 = this.f13041puWeUzyhK + iMin;
                        this.f13041puWeUzyhK = i2;
                        if (i2 == this.f13035DjtfZs) {
                            Assertions.m8065qkFVOXoBRSAaY(this.f13039qkFVOXoB != -9223372036854775807L);
                            this.f13044jtfZsNJMlC.mo9274jtfZsNJMlC(this.f13039qkFVOXoB, 1, this.f13035DjtfZs, 0, null);
                            this.f13039qkFVOXoB += this.f13037fZsNJMl;
                            this.f13045qkFVOXoBRSAaY = 0;
                        }
                    }
                } else if (m13132jtfZsNJMlC(parsableByteArray, this.f13034EcrQTnpuWeUzy.m8269oBRSAaY(), 128)) {
                    m13133qkFVOXoBRSAaY();
                    this.f13034EcrQTnpuWeUzy.m8246x6428a58a(0);
                    this.f13044jtfZsNJMlC.mo11070RSAaYb(this.f13034EcrQTnpuWeUzy, 128);
                    this.f13045qkFVOXoBRSAaY = 2;
                }
            } else if (m13130puWeUzyhK(parsableByteArray)) {
                this.f13045qkFVOXoBRSAaY = 1;
                this.f13034EcrQTnpuWeUzy.m8269oBRSAaY()[0] = 11;
                this.f13034EcrQTnpuWeUzy.m8269oBRSAaY()[1] = 119;
                this.f13041puWeUzyhK = 2;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        this.f13046oBRSAaY = trackIdGenerator.m13329EcrQTnpuWeUzy();
        this.f13044jtfZsNJMlC = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 1);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo13129ixm(boolean z) {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m13130puWeUzyhK(ParsableByteArray parsableByteArray) {
        while (true) {
            if (parsableByteArray.m8258zyhKqkFVOX() <= 0) {
                return false;
            }
            if (this.f13038lCixm) {
                int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
                if (iM8236EcrQTnpuWeU == 119) {
                    this.f13038lCixm = false;
                    return true;
                }
                this.f13038lCixm = iM8236EcrQTnpuWeU == 11;
            } else {
                this.f13038lCixm = parsableByteArray.m8236EcrQTnpuWeU() == 11;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo13131zyhKqkFVOX() {
        this.f13045qkFVOXoBRSAaY = 0;
        this.f13041puWeUzyhK = 0;
        this.f13038lCixm = false;
        this.f13039qkFVOXoB = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m13132jtfZsNJMlC(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int iMin = Math.min(parsableByteArray.m8258zyhKqkFVOX(), i - this.f13041puWeUzyhK);
        parsableByteArray.m8227DjtfZs(bArr, this.f13041puWeUzyhK, iMin);
        int i2 = this.f13041puWeUzyhK + iMin;
        this.f13041puWeUzyhK = i2;
        return i2 == i;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13133qkFVOXoBRSAaY() {
        this.f13042zyhKqkFVOX.m8211EcrQTnpuWeU(0);
        Ac3Util.SyncFrameInfo syncFrameInfoM12023jtfZsNJMlC = Ac3Util.m12023jtfZsNJMlC(this.f13042zyhKqkFVOX);
        Format format = this.f13043YbLdHgwGPDjtfZsN;
        if (format == null || syncFrameInfoM12023jtfZsNJMlC.f11706RSAaYb != format.f7254RSAaY || syncFrameInfoM12023jtfZsNJMlC.f11707ixm != format.f7272LdHgwGPDjtfZsNJM || !Util.m8380ixm(syncFrameInfoM12023jtfZsNJMlC.f11708zyhKqkFVOX, format.f7273zyhKq)) {
            Format.Builder builderM7470JMlC = new Format.Builder().m7440vIEcrQTnpuWeU(this.f13046oBRSAaY).m7450AaYbLdH(syncFrameInfoM12023jtfZsNJMlC.f11708zyhKqkFVOX).m7449OXoBRS(syncFrameInfoM12023jtfZsNJMlC.f11706RSAaYb).m7476oBRSAaYb(syncFrameInfoM12023jtfZsNJMlC.f11707ixm).m7455SAaYbLdH(this.f13040ixm).m7477jtfZsNJMl(this.f13036RSAaYb).m7470JMlC(syncFrameInfoM12023jtfZsNJMlC.f11710qkFVOXoBRSAaY);
            if ("audio/ac3".equals(syncFrameInfoM12023jtfZsNJMlC.f11708zyhKqkFVOX)) {
                builderM7470JMlC.m7465YbLdHgw(syncFrameInfoM12023jtfZsNJMlC.f11710qkFVOXoBRSAaY);
            }
            Format formatM7454eUzyhK = builderM7470JMlC.m7454eUzyhK();
            this.f13043YbLdHgwGPDjtfZsN = formatM7454eUzyhK;
            this.f13044jtfZsNJMlC.mo11108oBRSAaY(formatM7454eUzyhK);
        }
        this.f13035DjtfZs = syncFrameInfoM12023jtfZsNJMlC.f11711oBRSAaY;
        this.f13037fZsNJMl = (((long) syncFrameInfoM12023jtfZsNJMlC.f11709jtfZsNJMlC) * 1000000) / ((long) this.f13043YbLdHgwGPDjtfZsN.f7272LdHgwGPDjtfZsNJM);
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo13134oBRSAaY(long j, int i) {
        this.f13039qkFVOXoB = j;
    }

    public Ac3Reader(String str, int i) {
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[128]);
        this.f13042zyhKqkFVOX = parsableBitArray;
        this.f13034EcrQTnpuWeUzy = new ParsableByteArray(parsableBitArray.f8199zyhKqkFVOX);
        this.f13045qkFVOXoBRSAaY = 0;
        this.f13039qkFVOXoB = -9223372036854775807L;
        this.f13040ixm = str;
        this.f13036RSAaYb = i;
    }
}
