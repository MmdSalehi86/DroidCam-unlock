package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhic extends zzhet {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzibb f42379EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Integer f42380RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zziaz f42381ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhii f42382zyhKqkFVOX;

    public zzhic(zzhii zzhiiVar, zzibb zzibbVar, zziaz zziazVar, Integer num) {
        this.f42382zyhKqkFVOX = zzhiiVar;
        this.f42379EcrQTnpuWeUzy = zzibbVar;
        this.f42381ixm = zziazVar;
        this.f42380RSAaYb = num;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzhic m38063RSAaYb(zzhih zzhihVar, zzibb zzibbVar, Integer num) throws GeneralSecurityException {
        zziaz zziazVarM38274EcrQTnpuWeUzy;
        zzhih zzhihVar2 = zzhih.f42391RSAaYb;
        if (zzhihVar != zzhihVar2 && num == null) {
            String string = zzhihVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 62);
            sb.append("For given Variant ");
            sb.append(string);
            sb.append(" the value of idRequirement must be non-null");
            throw new GeneralSecurityException(sb.toString());
        }
        if (zzhihVar == zzhihVar2 && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zzibbVar.m39188RSAaYb() != 32) {
            int iM39188RSAaYb = zzibbVar.m39188RSAaYb();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM39188RSAaYb).length() + 75);
            sb2.append("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not ");
            sb2.append(iM39188RSAaYb);
            throw new GeneralSecurityException(sb2.toString());
        }
        zzhii zzhiiVarM38067EcrQTnpuWeUzy = zzhii.m38067EcrQTnpuWeUzy(zzhihVar);
        if (zzhiiVarM38067EcrQTnpuWeUzy.m38068ixm() == zzhihVar2) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.f42592zyhKqkFVOX;
        } else if (zzhiiVarM38067EcrQTnpuWeUzy.m38068ixm() == zzhih.f42392ixm) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38275zyhKqkFVOX(num.intValue());
        } else {
            if (zzhiiVarM38067EcrQTnpuWeUzy.m38068ixm() != zzhih.f42390EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzhiiVarM38067EcrQTnpuWeUzy.m38068ixm().toString()));
            }
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38274EcrQTnpuWeUzy(num.intValue());
        }
        return new zzhic(zzhiiVarM38067EcrQTnpuWeUzy, zzibbVar, zziazVarM38274EcrQTnpuWeUzy, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Integer mo37868EcrQTnpuWeUzy() {
        return this.f42380RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzhet
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zziaz mo37930ixm() {
        return this.f42381ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzhet, com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* synthetic */ zzheh mo37869zyhKqkFVOX() {
        return this.f42382zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhii m38064jtfZsNJMlC() {
        return this.f42382zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzibb m38065oBRSAaY() {
        return this.f42379EcrQTnpuWeUzy;
    }
}
