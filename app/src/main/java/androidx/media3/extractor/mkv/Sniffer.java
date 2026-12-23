package androidx.media3.extractor.mkv;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.ExtractorInput;
import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes.dex */
final class Sniffer {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f12322EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f12323zyhKqkFVOX = new ParsableByteArray(8);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m12507EcrQTnpuWeUzy(ExtractorInput extractorInput) {
        long length = extractorInput.getLength();
        long j = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        if (length != -1 && length <= RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE) {
            j = length;
        }
        int i = (int) j;
        extractorInput.mo12092zyhKq(this.f12323zyhKqkFVOX.m8269oBRSAaY(), 0, 4);
        long jM8239XoBRSAaYbLdHgw = this.f12323zyhKqkFVOX.m8239XoBRSAaYbLdHgw();
        this.f12322EcrQTnpuWeUzy = 4;
        while (jM8239XoBRSAaYbLdHgw != 440786851) {
            int i2 = this.f12322EcrQTnpuWeUzy + 1;
            this.f12322EcrQTnpuWeUzy = i2;
            if (i2 == i) {
                return false;
            }
            extractorInput.mo12092zyhKq(this.f12323zyhKqkFVOX.m8269oBRSAaY(), 0, 1);
            jM8239XoBRSAaYbLdHgw = ((jM8239XoBRSAaYbLdHgw << 8) & (-256)) | ((long) (this.f12323zyhKqkFVOX.m8269oBRSAaY()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        long jM12508zyhKqkFVOX = m12508zyhKqkFVOX(extractorInput);
        long j2 = this.f12322EcrQTnpuWeUzy;
        if (jM12508zyhKqkFVOX != Long.MIN_VALUE && (length == -1 || j2 + jM12508zyhKqkFVOX < length)) {
            while (true) {
                int i3 = this.f12322EcrQTnpuWeUzy;
                long j3 = j2 + jM12508zyhKqkFVOX;
                if (i3 < j3) {
                    if (m12508zyhKqkFVOX(extractorInput) == Long.MIN_VALUE) {
                        return false;
                    }
                    long jM12508zyhKqkFVOX2 = m12508zyhKqkFVOX(extractorInput);
                    if (jM12508zyhKqkFVOX2 < 0 || jM12508zyhKqkFVOX2 > 2147483647L) {
                        return false;
                    }
                    if (jM12508zyhKqkFVOX2 != 0) {
                        int i4 = (int) jM12508zyhKqkFVOX2;
                        extractorInput.mo12094qkFVOXoBRSAaY(i4);
                        this.f12322EcrQTnpuWeUzy += i4;
                    }
                } else if (i3 == j3) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long m12508zyhKqkFVOX(ExtractorInput extractorInput) {
        int i = 0;
        extractorInput.mo12092zyhKq(this.f12323zyhKqkFVOX.m8269oBRSAaY(), 0, 1);
        int i2 = this.f12323zyhKqkFVOX.m8269oBRSAaY()[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i2 == 0) {
            return Long.MIN_VALUE;
        }
        int i3 = 128;
        int i4 = 0;
        while ((i2 & i3) == 0) {
            i3 >>= 1;
            i4++;
        }
        int i5 = i2 & (~i3);
        extractorInput.mo12092zyhKq(this.f12323zyhKqkFVOX.m8269oBRSAaY(), 1, i4);
        while (i < i4) {
            i++;
            i5 = (this.f12323zyhKqkFVOX.m8269oBRSAaY()[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (i5 << 8);
        }
        this.f12322EcrQTnpuWeUzy += i4 + 1;
        return i5;
    }
}
