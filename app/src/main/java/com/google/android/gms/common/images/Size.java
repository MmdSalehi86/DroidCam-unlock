package com.google.android.gms.common.images;

/* JADX INFO: loaded from: classes2.dex */
public final class Size {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f25647EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f25648zyhKqkFVOX;

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof Size) {
            Size size = (Size) obj;
            if (this.f25648zyhKqkFVOX == size.f25648zyhKqkFVOX && this.f25647EcrQTnpuWeUzy == size.f25647EcrQTnpuWeUzy) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.f25648zyhKqkFVOX;
        return ((i >>> 16) | (i << 16)) ^ this.f25647EcrQTnpuWeUzy;
    }

    public String toString() {
        return this.f25648zyhKqkFVOX + "x" + this.f25647EcrQTnpuWeUzy;
    }
}
