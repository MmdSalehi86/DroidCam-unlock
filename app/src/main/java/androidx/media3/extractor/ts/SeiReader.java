package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.CeaUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class SeiReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TrackOutput[] f13375EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f13376zyhKqkFVOX;

    public SeiReader(List list) {
        this.f13376zyhKqkFVOX = list;
        this.f13375EcrQTnpuWeUzy = new TrackOutput[list.size()];
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m13294EcrQTnpuWeUzy(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i = 0; i < this.f13375EcrQTnpuWeUzy.length; i++) {
            trackIdGenerator.m13332zyhKqkFVOX();
            TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 3);
            Format format = (Format) this.f13376zyhKqkFVOX.get(i);
            String str = format.f7273zyhKq;
            Assertions.m8057EcrQTnpuWeUzy("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            String strM13329EcrQTnpuWeUzy = format.f7270zyhKqkFVOX;
            if (strM13329EcrQTnpuWeUzy == null) {
                strM13329EcrQTnpuWeUzy = trackIdGenerator.m13329EcrQTnpuWeUzy();
            }
            trackOutputMo9268RSAaYb.mo11108oBRSAaY(new Format.Builder().m7440vIEcrQTnpuWeU(strM13329EcrQTnpuWeUzy).m7450AaYbLdH(str).m7462xm(format.f7280oBRSAaY).m7455SAaYbLdH(format.f7248RSAaYb).m7457OXoBRSAa(format.f7259ZsNJMlCixm).m7445(format.f7279zyhKqkFVOX).m7454eUzyhK());
            this.f13375EcrQTnpuWeUzy[i] = trackOutputMo9268RSAaYb;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m13295zyhKqkFVOX(long j, ParsableByteArray parsableByteArray) {
        CeaUtil.m12076zyhKqkFVOX(j, parsableByteArray, this.f13375EcrQTnpuWeUzy);
    }
}
