package androidx.room.util;

import androidx.media3.database.KFkI.NSeizlmZ;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class FtsTableInfo {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String[] f14687RSAaYb = {"tokenize=", "compress=", "content=", "languageid=", "matchinfo=", "notindexed=", "order=", NSeizlmZ.fTnzGZjgVpniRMB, "uncompress="};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Set f14688EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Set f14689ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f14690zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            FtsTableInfo ftsTableInfo = (FtsTableInfo) obj;
            String str = this.f14690zyhKqkFVOX;
            if (str == null ? ftsTableInfo.f14690zyhKqkFVOX != null : !str.equals(ftsTableInfo.f14690zyhKqkFVOX)) {
                return false;
            }
            Set set = this.f14688EcrQTnpuWeUzy;
            if (set == null ? ftsTableInfo.f14688EcrQTnpuWeUzy != null : !set.equals(ftsTableInfo.f14688EcrQTnpuWeUzy)) {
                return false;
            }
            Set set2 = this.f14689ixm;
            Set set3 = ftsTableInfo.f14689ixm;
            if (set2 != null) {
                return set2.equals(set3);
            }
            if (set3 == null) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        String str = this.f14690zyhKqkFVOX;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Set set = this.f14688EcrQTnpuWeUzy;
        int iHashCode2 = (iHashCode + (set != null ? set.hashCode() : 0)) * 31;
        Set set2 = this.f14689ixm;
        return iHashCode2 + (set2 != null ? set2.hashCode() : 0);
    }

    public String toString() {
        return "FtsTableInfo{name='" + this.f14690zyhKqkFVOX + "', columns=" + this.f14688EcrQTnpuWeUzy + IYMZFCeqcg.NAPlGZGrBSrqfr + this.f14689ixm + '}';
    }
}
