package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaji extends zzajo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f27018EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f27019RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f27020ixm;

    public zzaji(String str, String str2, String str3) {
        super("COMM");
        this.f27018EcrQTnpuWeUzy = str;
        this.f27020ixm = str2;
        this.f27019RSAaYb = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaji.class == obj.getClass()) {
            zzaji zzajiVar = (zzaji) obj;
            if (Objects.equals(this.f27020ixm, zzajiVar.f27020ixm) && Objects.equals(this.f27018EcrQTnpuWeUzy, zzajiVar.f27018EcrQTnpuWeUzy) && Objects.equals(this.f27019RSAaYb, zzajiVar.f27019RSAaYb)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.f27018EcrQTnpuWeUzy.hashCode() + 527) * 31) + this.f27020ixm.hashCode();
        String str = this.f27019RSAaYb;
        return (iHashCode * 31) + (str != null ? str.hashCode() : 0);
    }

    @Override // com.google.android.gms.internal.ads.zzajo
    public final String toString() {
        String str = this.f27030zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f27019RSAaYb;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f27018EcrQTnpuWeUzy;
        int length3 = length + 11 + str3.length();
        String str4 = this.f27020ixm;
        StringBuilder sb = new StringBuilder(length3 + 14 + str4.length() + 7 + length2);
        sb.append(str);
        sb.append(": language=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        sb.append(", text=");
        sb.append(str2);
        return sb.toString();
    }
}
