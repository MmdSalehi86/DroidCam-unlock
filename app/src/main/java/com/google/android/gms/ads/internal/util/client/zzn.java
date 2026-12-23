package com.google.android.gms.ads.internal.util.client;

/* JADX INFO: loaded from: classes2.dex */
final class zzn extends zzx {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f24373EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean f24374RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final double f24375ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f24376zyhKqkFVOX;

    public zzn(int i, int i2, double d, boolean z) {
        this.f24376zyhKqkFVOX = i;
        this.f24373EcrQTnpuWeUzy = i2;
        this.f24375ixm = d;
        this.f24374RSAaYb = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzx) {
            zzx zzxVar = (zzx) obj;
            if (this.f24376zyhKqkFVOX == zzxVar.mo27050zyhKqkFVOX() && this.f24373EcrQTnpuWeUzy == zzxVar.mo27047EcrQTnpuWeUzy() && Double.doubleToLongBits(this.f24375ixm) == Double.doubleToLongBits(zzxVar.mo27049ixm()) && this.f24374RSAaYb == zzxVar.mo27048RSAaYb()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        double d = this.f24375ixm;
        return ((((int) (Double.doubleToLongBits(d) ^ (Double.doubleToLongBits(d) >>> 32))) ^ ((((this.f24376zyhKqkFVOX ^ 1000003) * 1000003) ^ this.f24373EcrQTnpuWeUzy) * 1000003)) * 1000003) ^ (true != this.f24374RSAaYb ? 1237 : 1231);
    }

    public final String toString() {
        int i = this.f24376zyhKqkFVOX;
        int length = String.valueOf(i).length();
        int i2 = this.f24373EcrQTnpuWeUzy;
        int length2 = String.valueOf(i2).length();
        double d = this.f24375ixm;
        int length3 = String.valueOf(d).length();
        boolean z = this.f24374RSAaYb;
        StringBuilder sb = new StringBuilder(length + 44 + length2 + 20 + length3 + 25 + String.valueOf(z).length() + 1);
        sb.append("PingStrategy{maxAttempts=");
        sb.append(i);
        sb.append(", initialBackoffMs=");
        sb.append(i2);
        sb.append(", backoffMultiplier=");
        sb.append(d);
        sb.append(", bufferAfterMaxAttempts=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzx
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int mo27047EcrQTnpuWeUzy() {
        return this.f24373EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzx
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean mo27048RSAaYb() {
        return this.f24374RSAaYb;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzx
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final double mo27049ixm() {
        return this.f24375ixm;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzx
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int mo27050zyhKqkFVOX() {
        return this.f24376zyhKqkFVOX;
    }
}
