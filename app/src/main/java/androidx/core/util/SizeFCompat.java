package androidx.core.util;

import android.util.SizeF;

/* JADX INFO: loaded from: classes.dex */
public final class SizeFCompat {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float f5301EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f5302zyhKqkFVOX;

    public static final class Api21Impl {
        private Api21Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static SizeFCompat m4755EcrQTnpuWeUzy(SizeF sizeF) {
            Preconditions.m4747puWeUzyhK(sizeF);
            return new SizeFCompat(sizeF.getWidth(), sizeF.getHeight());
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static SizeF m4756zyhKqkFVOX(SizeFCompat sizeFCompat) {
            Preconditions.m4747puWeUzyhK(sizeFCompat);
            return new SizeF(sizeFCompat.m4753EcrQTnpuWeUzy(), sizeFCompat.m4754zyhKqkFVOX());
        }
    }

    public SizeFCompat(float f, float f2) {
        this.f5302zyhKqkFVOX = Preconditions.m4746ixm(f, "width");
        this.f5301EcrQTnpuWeUzy = Preconditions.m4746ixm(f2, "height");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SizeFCompat)) {
            return false;
        }
        SizeFCompat sizeFCompat = (SizeFCompat) obj;
        return sizeFCompat.f5302zyhKqkFVOX == this.f5302zyhKqkFVOX && sizeFCompat.f5301EcrQTnpuWeUzy == this.f5301EcrQTnpuWeUzy;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f5302zyhKqkFVOX) ^ Float.floatToIntBits(this.f5301EcrQTnpuWeUzy);
    }

    public String toString() {
        return this.f5302zyhKqkFVOX + "x" + this.f5301EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float m4753EcrQTnpuWeUzy() {
        return this.f5302zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float m4754zyhKqkFVOX() {
        return this.f5301EcrQTnpuWeUzy;
    }
}
