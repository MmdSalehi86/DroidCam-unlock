package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class DvbSubtitleReader implements ElementaryStreamReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TrackOutput[] f13119EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f13120RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f13121ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f13122zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f13123jtfZsNJMlC = -9223372036854775807L;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f13124oBRSAaY;

    public DvbSubtitleReader(List list) {
        this.f13122zyhKqkFVOX = list;
        this.f13119EcrQTnpuWeUzy = new TrackOutput[list.size()];
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13127EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        if (this.f13121ixm) {
            if (this.f13120RSAaYb != 2 || m13175jtfZsNJMlC(parsableByteArray, 32)) {
                if (this.f13120RSAaYb != 1 || m13175jtfZsNJMlC(parsableByteArray, 0)) {
                    int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
                    int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX();
                    for (TrackOutput trackOutput : this.f13119EcrQTnpuWeUzy) {
                        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
                        trackOutput.mo11070RSAaYb(parsableByteArray, iM8258zyhKqkFVOX);
                    }
                    this.f13124oBRSAaY += iM8258zyhKqkFVOX;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo13128RSAaYb(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i = 0; i < this.f13119EcrQTnpuWeUzy.length; i++) {
            TsPayloadReader.DvbSubtitleInfo dvbSubtitleInfo = (TsPayloadReader.DvbSubtitleInfo) this.f13122zyhKqkFVOX.get(i);
            trackIdGenerator.m13332zyhKqkFVOX();
            TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 3);
            trackOutputMo9268RSAaYb.mo11108oBRSAaY(new Format.Builder().m7440vIEcrQTnpuWeU(trackIdGenerator.m13329EcrQTnpuWeUzy()).m7450AaYbLdH("application/dvbsubs").m7445(Collections.singletonList(dvbSubtitleInfo.f13420ixm)).m7455SAaYbLdH(dvbSubtitleInfo.f13421zyhKqkFVOX).m7454eUzyhK());
            this.f13119EcrQTnpuWeUzy[i] = trackOutputMo9268RSAaYb;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo13129ixm(boolean z) {
        if (this.f13121ixm) {
            Assertions.m8065qkFVOXoBRSAaY(this.f13123jtfZsNJMlC != -9223372036854775807L);
            for (TrackOutput trackOutput : this.f13119EcrQTnpuWeUzy) {
                trackOutput.mo9274jtfZsNJMlC(this.f13123jtfZsNJMlC, 1, this.f13124oBRSAaY, 0, null);
            }
            this.f13121ixm = false;
        }
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo13131zyhKqkFVOX() {
        this.f13121ixm = false;
        this.f13123jtfZsNJMlC = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m13175jtfZsNJMlC(ParsableByteArray parsableByteArray, int i) {
        if (parsableByteArray.m8258zyhKqkFVOX() == 0) {
            return false;
        }
        if (parsableByteArray.m8236EcrQTnpuWeU() != i) {
            this.f13121ixm = false;
        }
        this.f13120RSAaYb--;
        return this.f13121ixm;
    }

    @Override // androidx.media3.extractor.ts.ElementaryStreamReader
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo13134oBRSAaY(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.f13121ixm = true;
        this.f13123jtfZsNJMlC = j;
        this.f13124oBRSAaY = 0;
        this.f13120RSAaYb = 2;
    }
}
