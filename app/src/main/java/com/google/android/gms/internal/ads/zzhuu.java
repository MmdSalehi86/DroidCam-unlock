package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhuu extends zzhxi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhuq f42809EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhut f42810RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhur f42811ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhus f42812zyhKqkFVOX;

    public /* synthetic */ zzhuu(zzhus zzhusVar, zzhuq zzhuqVar, zzhur zzhurVar, zzhut zzhutVar, byte[] bArr) {
        this.f42812zyhKqkFVOX = zzhusVar;
        this.f42809EcrQTnpuWeUzy = zzhuqVar;
        this.f42811ixm = zzhurVar;
        this.f42810RSAaYb = zzhutVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhup m38940EcrQTnpuWeUzy() {
        return new zzhup(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhuu)) {
            return false;
        }
        zzhuu zzhuuVar = (zzhuu) obj;
        return zzhuuVar.f42812zyhKqkFVOX == this.f42812zyhKqkFVOX && zzhuuVar.f42809EcrQTnpuWeUzy == this.f42809EcrQTnpuWeUzy && zzhuuVar.f42811ixm == this.f42811ixm && zzhuuVar.f42810RSAaYb == this.f42810RSAaYb;
    }

    public final int hashCode() {
        return Objects.hash(zzhuu.class, this.f42812zyhKqkFVOX, this.f42809EcrQTnpuWeUzy, this.f42811ixm, this.f42810RSAaYb);
    }

    public final String toString() {
        String string = this.f42810RSAaYb.toString();
        int length = string.length();
        String string2 = this.f42811ixm.toString();
        int length2 = string2.length();
        String string3 = this.f42812zyhKqkFVOX.toString();
        int length3 = string3.length();
        String string4 = this.f42809EcrQTnpuWeUzy.toString();
        StringBuilder sb = new StringBuilder(length + 39 + length2 + 12 + length3 + 9 + string4.length() + 1);
        sb.append("ECDSA Parameters (variant: ");
        sb.append(string);
        sb.append(", hashType: ");
        sb.append(string2);
        sb.append(", encoding: ");
        sb.append(string3);
        sb.append(", curve: ");
        sb.append(string4);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhuq m38941RSAaYb() {
        return this.f42809EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhus m38942ixm() {
        return this.f42812zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzheh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo37920zyhKqkFVOX() {
        return this.f42810RSAaYb != zzhut.f42807oBRSAaY;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhut m38943jtfZsNJMlC() {
        return this.f42810RSAaYb;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhur m38944oBRSAaY() {
        return this.f42811ixm;
    }
}
