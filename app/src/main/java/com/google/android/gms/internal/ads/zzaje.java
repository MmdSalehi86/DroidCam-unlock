package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaje extends zzajo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f27002EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f27003RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f27004ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final byte[] f27005oBRSAaY;

    public zzaje(String str, String str2, int i, byte[] bArr) {
        super("APIC");
        this.f27002EcrQTnpuWeUzy = str;
        this.f27004ixm = str2;
        this.f27003RSAaYb = i;
        this.f27005oBRSAaY = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzaje.class == obj.getClass()) {
            zzaje zzajeVar = (zzaje) obj;
            if (this.f27003RSAaYb == zzajeVar.f27003RSAaYb && Objects.equals(this.f27002EcrQTnpuWeUzy, zzajeVar.f27002EcrQTnpuWeUzy) && Objects.equals(this.f27004ixm, zzajeVar.f27004ixm) && Arrays.equals(this.f27005oBRSAaY, zzajeVar.f27005oBRSAaY)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f27002EcrQTnpuWeUzy;
        int iHashCode = str != null ? str.hashCode() : 0;
        int i = this.f27003RSAaYb;
        String str2 = this.f27004ixm;
        return ((((((i + 527) * 31) + iHashCode) * 31) + (str2 != null ? str2.hashCode() : 0)) * 31) + Arrays.hashCode(this.f27005oBRSAaY);
    }

    @Override // com.google.android.gms.internal.ads.zzajo
    public final String toString() {
        String str = this.f27030zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f27002EcrQTnpuWeUzy;
        int length2 = String.valueOf(str2).length();
        String str3 = this.f27004ixm;
        StringBuilder sb = new StringBuilder(length + 11 + length2 + 14 + String.valueOf(str3).length());
        sb.append(str);
        sb.append(": mimeType=");
        sb.append(str2);
        sb.append(", description=");
        sb.append(str3);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzajo, com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29511zyhKqkFVOX(zzam zzamVar) {
        zzamVar.m29701LdHgwGPDjtfZsNJM(this.f27005oBRSAaY, this.f27003RSAaYb);
    }
}
