package androidx.work.impl.model;

/* JADX INFO: loaded from: classes.dex */
public class SystemIdInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f15966EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f15967zyhKqkFVOX;

    public SystemIdInfo(String str, int i) {
        this.f15967zyhKqkFVOX = str;
        this.f15966EcrQTnpuWeUzy = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SystemIdInfo)) {
            return false;
        }
        SystemIdInfo systemIdInfo = (SystemIdInfo) obj;
        if (this.f15966EcrQTnpuWeUzy != systemIdInfo.f15966EcrQTnpuWeUzy) {
            return false;
        }
        return this.f15967zyhKqkFVOX.equals(systemIdInfo.f15967zyhKqkFVOX);
    }

    public int hashCode() {
        return (this.f15967zyhKqkFVOX.hashCode() * 31) + this.f15966EcrQTnpuWeUzy;
    }
}
