package androidx.media3.extractor;

import androidx.media3.common.util.ParsableByteArray;

/* JADX INFO: loaded from: classes.dex */
public final class DolbyVisionConfig {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11796EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f11797ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f11798zyhKqkFVOX;

    public DolbyVisionConfig(int i, int i2, String str) {
        this.f11798zyhKqkFVOX = i;
        this.f11796EcrQTnpuWeUzy = i2;
        this.f11797ixm = str;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static DolbyVisionConfig m12113zyhKqkFVOX(ParsableByteArray parsableByteArray) {
        String str;
        parsableByteArray.m8261ixm(2);
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int i = iM8236EcrQTnpuWeU >> 1;
        int iM8236EcrQTnpuWeU2 = ((parsableByteArray.m8236EcrQTnpuWeU() >> 3) & 31) | ((iM8236EcrQTnpuWeU & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(iM8236EcrQTnpuWeU2 >= 10 ? "." : ".0");
        sb.append(iM8236EcrQTnpuWeU2);
        return new DolbyVisionConfig(i, iM8236EcrQTnpuWeU2, sb.toString());
    }
}
