package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhgh extends zzhet {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzibb f42267EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Integer f42268RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zziaz f42269ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhgm f42270zyhKqkFVOX;

    public zzhgh(zzhgm zzhgmVar, zzibb zzibbVar, zziaz zziazVar, Integer num) {
        this.f42270zyhKqkFVOX = zzhgmVar;
        this.f42267EcrQTnpuWeUzy = zzibbVar;
        this.f42269ixm = zziazVar;
        this.f42268RSAaYb = num;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzhgh m38008RSAaYb(zzhgl zzhglVar, zzibb zzibbVar, Integer num) throws GeneralSecurityException {
        zziaz zziazVarM38274EcrQTnpuWeUzy;
        zzhgl zzhglVar2 = zzhgl.f42277RSAaYb;
        if (zzhglVar != zzhglVar2 && num == null) {
            String string = zzhglVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 62);
            sb.append("For given Variant ");
            sb.append(string);
            sb.append(" the value of idRequirement must be non-null");
            throw new GeneralSecurityException(sb.toString());
        }
        if (zzhglVar == zzhglVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzibbVar.m39188RSAaYb() != 32) {
            int iM39188RSAaYb = zzibbVar.m39188RSAaYb();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM39188RSAaYb).length() + 74);
            sb2.append("ChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ");
            sb2.append(iM39188RSAaYb);
            throw new GeneralSecurityException(sb2.toString());
        }
        zzhgm zzhgmVarM38012EcrQTnpuWeUzy = zzhgm.m38012EcrQTnpuWeUzy(zzhglVar);
        if (zzhgmVarM38012EcrQTnpuWeUzy.m38013ixm() == zzhglVar2) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.f42592zyhKqkFVOX;
        } else if (zzhgmVarM38012EcrQTnpuWeUzy.m38013ixm() == zzhgl.f42278ixm) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38275zyhKqkFVOX(num.intValue());
        } else {
            if (zzhgmVarM38012EcrQTnpuWeUzy.m38013ixm() != zzhgl.f42276EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzhgmVarM38012EcrQTnpuWeUzy.m38013ixm().toString()));
            }
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38274EcrQTnpuWeUzy(num.intValue());
        }
        return new zzhgh(zzhgmVarM38012EcrQTnpuWeUzy, zzibbVar, zziazVarM38274EcrQTnpuWeUzy, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Integer mo37868EcrQTnpuWeUzy() {
        return this.f42268RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzhet
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zziaz mo37930ixm() {
        return this.f42269ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzhet, com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* synthetic */ zzheh mo37869zyhKqkFVOX() {
        return this.f42270zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhgm m38009jtfZsNJMlC() {
        return this.f42270zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzibb m38010oBRSAaY() {
        return this.f42267EcrQTnpuWeUzy;
    }
}
