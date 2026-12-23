package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzakq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f27232EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final float f27233ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f27234zyhKqkFVOX;

    public zzakq(int i, int i2, float f) {
        this.f27234zyhKqkFVOX = i;
        this.f27232EcrQTnpuWeUzy = i2;
        this.f27233ixm = f;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static /* synthetic */ zzakq m29591zyhKqkFVOX(int i) {
        int i2 = i >> 13;
        if (i2 == 0) {
            return null;
        }
        return new zzakq(i2, (i >> 10) & 7, ((i & 511) * ((i & 512) != 0 ? -1 : 1)) / 10.0f);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzakq)) {
            return false;
        }
        zzakq zzakqVar = (zzakq) obj;
        return this.f27234zyhKqkFVOX == zzakqVar.f27234zyhKqkFVOX && this.f27232EcrQTnpuWeUzy == zzakqVar.f27232EcrQTnpuWeUzy && Float.compare(this.f27233ixm, zzakqVar.f27233ixm) == 0;
    }

    public final int hashCode() {
        return (((this.f27234zyhKqkFVOX * 31) + this.f27232EcrQTnpuWeUzy) * 31) + Float.floatToIntBits(this.f27233ixm);
    }

    public final String toString() {
        int i = this.f27234zyhKqkFVOX;
        int length = String.valueOf(i).length();
        int i2 = this.f27232EcrQTnpuWeUzy;
        int length2 = String.valueOf(i2).length();
        float f = this.f27233ixm;
        StringBuilder sb = new StringBuilder(length + 28 + length2 + 7 + String.valueOf(f).length() + 1);
        sb.append("GainField{name=");
        sb.append(i);
        sb.append(", originator=");
        sb.append(i2);
        sb.append(", gain=");
        sb.append(f);
        sb.append("}");
        return sb.toString();
    }
}
