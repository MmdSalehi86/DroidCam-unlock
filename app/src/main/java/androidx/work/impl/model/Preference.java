package androidx.work.impl.model;

/* JADX INFO: loaded from: classes.dex */
public class Preference {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Long f15956EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public String f15957zyhKqkFVOX;

    public Preference(String str, boolean z) {
        this(str, z ? 1L : 0L);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Preference)) {
            return false;
        }
        Preference preference = (Preference) obj;
        if (!this.f15957zyhKqkFVOX.equals(preference.f15957zyhKqkFVOX)) {
            return false;
        }
        Long l = this.f15956EcrQTnpuWeUzy;
        Long l2 = preference.f15956EcrQTnpuWeUzy;
        if (l != null) {
            return l.equals(l2);
        }
        return l2 == null;
    }

    public int hashCode() {
        int iHashCode = this.f15957zyhKqkFVOX.hashCode() * 31;
        Long l = this.f15956EcrQTnpuWeUzy;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public Preference(String str, long j) {
        this.f15957zyhKqkFVOX = str;
        this.f15956EcrQTnpuWeUzy = Long.valueOf(j);
    }
}
