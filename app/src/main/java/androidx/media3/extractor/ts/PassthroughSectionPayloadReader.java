package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;

/* JADX INFO: loaded from: classes.dex */
public final class PassthroughSectionPayloadReader implements SectionPayloadReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public TimestampAdjuster f13324EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TrackOutput f13325ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Format f13326zyhKqkFVOX;

    public PassthroughSectionPayloadReader(String str) {
        this.f13326zyhKqkFVOX = new Format.Builder().m7450AaYbLdH(str).m7454eUzyhK();
    }

    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo13260EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) {
        m13262zyhKqkFVOX();
        long jM8309oBRSAaY = this.f13324EcrQTnpuWeUzy.m8309oBRSAaY();
        long jM8307jtfZsNJMlC = this.f13324EcrQTnpuWeUzy.m8307jtfZsNJMlC();
        if (jM8309oBRSAaY == -9223372036854775807L || jM8307jtfZsNJMlC == -9223372036854775807L) {
            return;
        }
        Format format = this.f13326zyhKqkFVOX;
        if (jM8307jtfZsNJMlC != format.f7261DjtfZsNJMl) {
            Format formatM7454eUzyhK = format.m7402zyhKqkFVOX().m7443fZsNJMlCixm(jM8307jtfZsNJMlC).m7454eUzyhK();
            this.f13326zyhKqkFVOX = formatM7454eUzyhK;
            this.f13325ixm.mo11108oBRSAaY(formatM7454eUzyhK);
        }
        int iM8258zyhKqkFVOX = parsableByteArray.m8258zyhKqkFVOX();
        this.f13325ixm.mo11070RSAaYb(parsableByteArray, iM8258zyhKqkFVOX);
        this.f13325ixm.mo9274jtfZsNJMlC(jM8309oBRSAaY, 1, iM8258zyhKqkFVOX, 0, null);
    }

    @Override // androidx.media3.extractor.ts.SectionPayloadReader
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo13261ixm(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        this.f13324EcrQTnpuWeUzy = timestampAdjuster;
        trackIdGenerator.m13332zyhKqkFVOX();
        TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 5);
        this.f13325ixm = trackOutputMo9268RSAaYb;
        trackOutputMo9268RSAaYb.mo11108oBRSAaY(this.f13326zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m13262zyhKqkFVOX() {
        Assertions.m8060lCixm(this.f13324EcrQTnpuWeUzy);
        Util.m8338lCixm(this.f13325ixm);
    }
}
