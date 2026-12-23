package androidx.media3.extractor.ts;

import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.CeaUtil;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.TrackOutput;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class UserDataReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final TrackOutput[] f13432EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f13433zyhKqkFVOX;

    public UserDataReader(List list) {
        this.f13433zyhKqkFVOX = list;
        this.f13432EcrQTnpuWeUzy = new TrackOutput[list.size()];
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m13337EcrQTnpuWeUzy(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        for (int i = 0; i < this.f13432EcrQTnpuWeUzy.length; i++) {
            trackIdGenerator.m13332zyhKqkFVOX();
            TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(trackIdGenerator.m13331ixm(), 3);
            Format format = (Format) this.f13433zyhKqkFVOX.get(i);
            String str = format.f7273zyhKq;
            Assertions.m8057EcrQTnpuWeUzy("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: " + str);
            trackOutputMo9268RSAaYb.mo11108oBRSAaY(new Format.Builder().m7440vIEcrQTnpuWeU(trackIdGenerator.m13329EcrQTnpuWeUzy()).m7450AaYbLdH(str).m7462xm(format.f7280oBRSAaY).m7455SAaYbLdH(format.f7248RSAaYb).m7457OXoBRSAa(format.f7259ZsNJMlCixm).m7445(format.f7279zyhKqkFVOX).m7454eUzyhK());
            this.f13432EcrQTnpuWeUzy[i] = trackOutputMo9268RSAaYb;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m13338zyhKqkFVOX(long j, ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m8258zyhKqkFVOX() < 9) {
            return;
        }
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        int iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        if (iM8268zyhKqkFVOX == 434 && iM8268zyhKqkFVOX2 == 1195456820 && iM8236EcrQTnpuWeU == 3) {
            CeaUtil.m12074EcrQTnpuWeUzy(j, parsableByteArray, this.f13432EcrQTnpuWeUzy);
        }
    }
}
