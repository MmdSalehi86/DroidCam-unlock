package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajd implements zzao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f26996EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f26997RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f26998ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f26999zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f27000jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f27001oBRSAaY;

    public zzajd(int i, String str, String str2, String str3, boolean z, int i2) {
        boolean z2 = true;
        if (i2 != -1 && i2 <= 0) {
            z2 = false;
        }
        zzgtj.m37387zyhKqkFVOX(z2);
        this.f26999zyhKqkFVOX = i;
        this.f26996EcrQTnpuWeUzy = str;
        this.f26998ixm = str2;
        this.f26997RSAaYb = str3;
        this.f27001oBRSAaY = z;
        this.f27000jtfZsNJMlC = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajd.class == obj.getClass()) {
            zzajd zzajdVar = (zzajd) obj;
            if (this.f26999zyhKqkFVOX == zzajdVar.f26999zyhKqkFVOX && Objects.equals(this.f26996EcrQTnpuWeUzy, zzajdVar.f26996EcrQTnpuWeUzy) && Objects.equals(this.f26998ixm, zzajdVar.f26998ixm) && Objects.equals(this.f26997RSAaYb, zzajdVar.f26997RSAaYb) && this.f27001oBRSAaY == zzajdVar.f27001oBRSAaY && this.f27000jtfZsNJMlC == zzajdVar.f27000jtfZsNJMlC) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f26996EcrQTnpuWeUzy;
        int iHashCode = str != null ? str.hashCode() : 0;
        int i = this.f26999zyhKqkFVOX;
        String str2 = this.f26998ixm;
        int iHashCode2 = str2 != null ? str2.hashCode() : 0;
        int i2 = ((i + 527) * 31) + iHashCode;
        String str3 = this.f26997RSAaYb;
        return (((((((i2 * 31) + iHashCode2) * 31) + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f27001oBRSAaY ? 1 : 0)) * 31) + this.f27000jtfZsNJMlC;
    }

    public final String toString() {
        String str = this.f26998ixm;
        int length = String.valueOf(str).length();
        String str2 = this.f26996EcrQTnpuWeUzy;
        int length2 = String.valueOf(str2).length();
        int i = this.f26999zyhKqkFVOX;
        int length3 = String.valueOf(i).length();
        int i2 = this.f27000jtfZsNJMlC;
        StringBuilder sb = new StringBuilder(length + 28 + length2 + 11 + length3 + 19 + String.valueOf(i2).length());
        sb.append("IcyHeaders: name=\"");
        sb.append(str);
        sb.append("\", genre=\"");
        sb.append(str2);
        sb.append("\", bitrate=");
        sb.append(i);
        sb.append(", metadataInterval=");
        sb.append(i2);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29511zyhKqkFVOX(zzam zzamVar) {
        String str = this.f26998ixm;
        if (str != null) {
            zzamVar.m29676zyhKq(str);
        }
        String str2 = this.f26996EcrQTnpuWeUzy;
        if (str2 != null) {
            zzamVar.m29692sNJMlCixm(str2);
        }
    }
}
