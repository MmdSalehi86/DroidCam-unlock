package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhoi extends zzhoy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f42666EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhoh f42667ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f42668zyhKqkFVOX;

    public /* synthetic */ zzhoi(int i, int i2, zzhoh zzhohVar, byte[] bArr) {
        this.f42668zyhKqkFVOX = i;
        this.f42666EcrQTnpuWeUzy = i2;
        this.f42667ixm = zzhohVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhog m38356EcrQTnpuWeUzy() {
        return new zzhog(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhoi)) {
            return false;
        }
        zzhoi zzhoiVar = (zzhoi) obj;
        return zzhoiVar.f42668zyhKqkFVOX == this.f42668zyhKqkFVOX && zzhoiVar.m38360oBRSAaY() == m38360oBRSAaY() && zzhoiVar.f42667ixm == this.f42667ixm;
    }

    public final int hashCode() {
        return Objects.hash(zzhoi.class, Integer.valueOf(this.f42668zyhKqkFVOX), Integer.valueOf(this.f42666EcrQTnpuWeUzy), this.f42667ixm);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f42667ixm);
        int length = strValueOf.length();
        int i = this.f42666EcrQTnpuWeUzy;
        int length2 = String.valueOf(i).length();
        int i2 = this.f42668zyhKqkFVOX;
        StringBuilder sb = new StringBuilder(length + 32 + length2 + 16 + String.valueOf(i2).length() + 10);
        sb.append("AES-CMAC Parameters (variant: ");
        sb.append(strValueOf);
        sb.append(", ");
        sb.append(i);
        sb.append("-byte tags, and ");
        sb.append(i2);
        sb.append("-byte key)");
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int m38357RSAaYb() {
        return this.f42666EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m38358ixm() {
        return this.f42668zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzheh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo37920zyhKqkFVOX() {
        return this.f42667ixm != zzhoh.f42664oBRSAaY;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhoh m38359jtfZsNJMlC() {
        return this.f42667ixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m38360oBRSAaY() {
        zzhoh zzhohVar = this.f42667ixm;
        if (zzhohVar == zzhoh.f42664oBRSAaY) {
            return this.f42666EcrQTnpuWeUzy;
        }
        if (zzhohVar == zzhoh.f42661EcrQTnpuWeUzy || zzhohVar == zzhoh.f42663ixm || zzhohVar == zzhoh.f42662RSAaYb) {
            return this.f42666EcrQTnpuWeUzy + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }
}
