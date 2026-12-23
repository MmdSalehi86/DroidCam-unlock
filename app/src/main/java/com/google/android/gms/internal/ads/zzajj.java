package com.google.android.gms.internal.ads;

import com.applovin.mediation.ZD.FVRkcAUBdBL;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajj extends zzajo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f27021EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f27022RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f27023ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final byte[] f27024oBRSAaY;

    public zzajj(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f27021EcrQTnpuWeUzy = str;
        this.f27023ixm = str2;
        this.f27022RSAaYb = str3;
        this.f27024oBRSAaY = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajj.class == obj.getClass()) {
            zzajj zzajjVar = (zzajj) obj;
            if (Objects.equals(this.f27021EcrQTnpuWeUzy, zzajjVar.f27021EcrQTnpuWeUzy) && Objects.equals(this.f27023ixm, zzajjVar.f27023ixm) && Objects.equals(this.f27022RSAaYb, zzajjVar.f27022RSAaYb) && Arrays.equals(this.f27024oBRSAaY, zzajjVar.f27024oBRSAaY)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f27021EcrQTnpuWeUzy;
        return (((((((str != null ? str.hashCode() : 0) + 527) * 31) + this.f27023ixm.hashCode()) * 31) + this.f27022RSAaYb.hashCode()) * 31) + Arrays.hashCode(this.f27024oBRSAaY);
    }

    @Override // com.google.android.gms.internal.ads.zzajo
    public final String toString() {
        String str = this.f27030zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f27021EcrQTnpuWeUzy;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f27023ixm;
        int length3 = length + 11 + length2 + 11 + str3.length();
        String str4 = this.f27022RSAaYb;
        StringBuilder sb = new StringBuilder(length3 + 14 + str4.length());
        sb.append(str);
        sb.append(FVRkcAUBdBL.yLLYHuL);
        sb.append(str2);
        sb.append(", filename=");
        sb.append(str3);
        sb.append(", description=");
        sb.append(str4);
        return sb.toString();
    }
}
