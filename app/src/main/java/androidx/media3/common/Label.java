package androidx.media3.common;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public class Label {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f7347EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f7348zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String f7346ixm = Util.m8424oBRSAaYbLdHgwGPD(0);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final String f7345RSAaYb = Util.m8424oBRSAaYbLdHgwGPD(1);

    public Label(String str, String str2) {
        this.f7348zyhKqkFVOX = Util.m8394qkFVOXoBRSAaY(str);
        this.f7347EcrQTnpuWeUzy = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            Label label = (Label) obj;
            if (Util.m8380ixm(this.f7348zyhKqkFVOX, label.f7348zyhKqkFVOX) && Util.m8380ixm(this.f7347EcrQTnpuWeUzy, label.f7347EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.f7347EcrQTnpuWeUzy.hashCode() * 31;
        String str = this.f7348zyhKqkFVOX;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }
}
