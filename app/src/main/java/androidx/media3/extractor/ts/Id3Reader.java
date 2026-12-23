package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
public final class Id3Reader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public TrackOutput f13250EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f13252ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f13254jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f13255oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f13253zyhKqkFVOX = new ParsableByteArray(10);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f13251RSAaYb = -9223372036854775807L;

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        Assertions.m8060lCixm(this.f13250EcrQTnpuWeUzy);
        if (this.f13252ixm) {
            int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX();
            int i = this.f13254jtfZsNJMlC;
            if (i < 10) {
                int iMin = Math.min(iM8258zyhKqkFVOX, 10 - i);
                System.arraycopy(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8264jtfZsNJMlC(), this.f13253zyhKqkFVOX.m8269oBRSAaY(), this.f13254jtfZsNJMlC, iMin);
                if (this.f13254jtfZsNJMlC + iMin == 10) {
                    this.f13253zyhKqkFVOX.m8246x6428a58a(0);
                    if (73 != this.f13253zyhKqkFVOX.m8236EcrQTnpuWeU() || 68 != this.f13253zyhKqkFVOX.m8236EcrQTnpuWeU() || 51 != this.f13253zyhKqkFVOX.m8236EcrQTnpuWeU()) {
                        Log.m8166puWeUzyhK("Id3Reader", "Discarding invalid ID3 tag");
                        this.f13252ixm = false;
                        return;
                    } else {
                        this.f13253zyhKqkFVOX.m8261ixm(3);
                        this.f13255oBRSAaY = this.f13253zyhKqkFVOX.m8243ZsNJMlCixm() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iM8258zyhKqkFVOX, this.f13255oBRSAaY - this.f13254jtfZsNJMlC);
            this.f13250EcrQTnpuWeUzy.mo11070RSAaYb(parsableByteArray, iMin2);
            this.f13254jtfZsNJMlC += iMin2;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m13332zyhKqkFVOX();
        TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 5);
        this.f13250EcrQTnpuWeUzy = trackOutputMo9268RSAaYb;
        trackOutputMo9268RSAaYb.mo11108oBRSAaY(new Format.Builder().m7440vIEcrQTnpuWeU(trackIdGenerator.m13329EcrQTnpuWeUzy()).m7450AaYbLdH("application/id3").m7454eUzyhK());
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
        int i;
        Assertions.m8060lCixm(this.f13250EcrQTnpuWeUzy);
        if (this.f13252ixm && (i = this.f13255oBRSAaY) != 0 && this.f13254jtfZsNJMlC == i) {
            Assertions.m8065qkFVOXoBRSAaY(this.f13251RSAaYb != -9223372036854775807L);
            this.f13250EcrQTnpuWeUzy.mo9274jtfZsNJMlC(this.f13251RSAaYb, 1, this.f13255oBRSAaY, 0, null);
            this.f13252ixm = false;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13252ixm = false;
        this.f13251RSAaYb = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f13252ixm = true;
        this.f13251RSAaYb = j;
        this.f13255oBRSAaY = 0;
        this.f13254jtfZsNJMlC = 0;
    }
}
