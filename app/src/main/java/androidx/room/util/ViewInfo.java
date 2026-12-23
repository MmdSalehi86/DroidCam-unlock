package androidx.room.util;

/* JADX INFO: loaded from: classes.dex */
public class ViewInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f14715EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f14716zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            ViewInfo viewInfo = (ViewInfo) obj;
            String str = this.f14716zyhKqkFVOX;
            if (str == null ? viewInfo.f14716zyhKqkFVOX == null : str.equals(viewInfo.f14716zyhKqkFVOX)) {
                String str2 = this.f14715EcrQTnpuWeUzy;
                if (str2 == null ? viewInfo.f14715EcrQTnpuWeUzy == null : str2.equals(viewInfo.f14715EcrQTnpuWeUzy)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f14716zyhKqkFVOX;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f14715EcrQTnpuWeUzy;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ViewInfo{name='" + this.f14716zyhKqkFVOX + "', sql='" + this.f14715EcrQTnpuWeUzy + "'}";
    }
}
