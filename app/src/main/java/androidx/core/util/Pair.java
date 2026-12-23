package androidx.core.util;

/* JADX INFO: loaded from: classes.dex */
public class Pair<F, S> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object f5286EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f5287zyhKqkFVOX;

    public Pair(Object obj, Object obj2) {
        this.f5287zyhKqkFVOX = obj;
        this.f5286EcrQTnpuWeUzy = obj2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Pair m4738zyhKqkFVOX(Object obj, Object obj2) {
        return new Pair(obj, obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Pair)) {
            return false;
        }
        Pair pair = (Pair) obj;
        return ObjectsCompat.m4736zyhKqkFVOX(pair.f5287zyhKqkFVOX, this.f5287zyhKqkFVOX) && ObjectsCompat.m4736zyhKqkFVOX(pair.f5286EcrQTnpuWeUzy, this.f5286EcrQTnpuWeUzy);
    }

    public int hashCode() {
        Object obj = this.f5287zyhKqkFVOX;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.f5286EcrQTnpuWeUzy;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    public String toString() {
        return "Pair{" + this.f5287zyhKqkFVOX + " " + this.f5286EcrQTnpuWeUzy + "}";
    }
}
