package androidx.media3.common;

import android.view.Surface;
import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes.dex */
public final class SurfaceInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f7777EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f7778RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f7779ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Surface f7780zyhKqkFVOX;

    public SurfaceInfo(Surface surface, int i, int i2) {
        this(surface, i, i2, 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SurfaceInfo)) {
            return false;
        }
        SurfaceInfo surfaceInfo = (SurfaceInfo) obj;
        return this.f7777EcrQTnpuWeUzy == surfaceInfo.f7777EcrQTnpuWeUzy && this.f7779ixm == surfaceInfo.f7779ixm && this.f7778RSAaYb == surfaceInfo.f7778RSAaYb && this.f7780zyhKqkFVOX.equals(surfaceInfo.f7780zyhKqkFVOX);
    }

    public int hashCode() {
        return (((((this.f7780zyhKqkFVOX.hashCode() * 31) + this.f7777EcrQTnpuWeUzy) * 31) + this.f7779ixm) * 31) + this.f7778RSAaYb;
    }

    public SurfaceInfo(Surface surface, int i, int i2, int i3) {
        Assertions.m8057EcrQTnpuWeUzy(i3 == 0 || i3 == 90 || i3 == 180 || i3 == 270, "orientationDegrees must be 0, 90, 180, or 270");
        this.f7780zyhKqkFVOX = surface;
        this.f7777EcrQTnpuWeUzy = i;
        this.f7779ixm = i2;
        this.f7778RSAaYb = i3;
    }
}
