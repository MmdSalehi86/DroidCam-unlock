package androidx.core.graphics;

import android.graphics.PointF;

/* JADX INFO: loaded from: classes.dex */
public final class PathSegment {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float f4916EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float f4917RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final PointF f4918ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final PointF f4919zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PathSegment)) {
            return false;
        }
        PathSegment pathSegment = (PathSegment) obj;
        return Float.compare(this.f4916EcrQTnpuWeUzy, pathSegment.f4916EcrQTnpuWeUzy) == 0 && Float.compare(this.f4917RSAaYb, pathSegment.f4917RSAaYb) == 0 && this.f4919zyhKqkFVOX.equals(pathSegment.f4919zyhKqkFVOX) && this.f4918ixm.equals(pathSegment.f4918ixm);
    }

    public int hashCode() {
        int iHashCode = this.f4919zyhKqkFVOX.hashCode() * 31;
        float f = this.f4916EcrQTnpuWeUzy;
        int iFloatToIntBits = (((iHashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31) + this.f4918ixm.hashCode()) * 31;
        float f2 = this.f4917RSAaYb;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }

    public String toString() {
        return "PathSegment{start=" + this.f4919zyhKqkFVOX + ", startFraction=" + this.f4916EcrQTnpuWeUzy + ", end=" + this.f4918ixm + ", endFraction=" + this.f4917RSAaYb + '}';
    }
}
