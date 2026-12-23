package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajq extends zzajo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f27032EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f27033RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f27034ixm;

    public zzajq(String str, String str2, String str3) {
        super("----");
        this.f27032EcrQTnpuWeUzy = str;
        this.f27034ixm = str2;
        this.f27033RSAaYb = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajq.class == obj.getClass()) {
            zzajq zzajqVar = (zzajq) obj;
            if (Objects.equals(this.f27034ixm, zzajqVar.f27034ixm) && Objects.equals(this.f27032EcrQTnpuWeUzy, zzajqVar.f27032EcrQTnpuWeUzy) && Objects.equals(this.f27033RSAaYb, zzajqVar.f27033RSAaYb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f27032EcrQTnpuWeUzy.hashCode() + 527) * 31) + this.f27034ixm.hashCode()) * 31) + this.f27033RSAaYb.hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzajo
    public final String toString() {
        String str = this.f27030zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f27032EcrQTnpuWeUzy;
        int length2 = length + 9 + str2.length();
        String str3 = this.f27034ixm;
        StringBuilder sb = new StringBuilder(length2 + 14 + str3.length());
        sb.append(str);
        sb.append(": domain=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }
}
