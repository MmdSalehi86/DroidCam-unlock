package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhvl extends zzhxk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zziaz f42862EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Integer f42863RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zziaz f42864ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhve f42865zyhKqkFVOX;

    public zzhvl(zzhve zzhveVar, zziaz zziazVar, zziaz zziazVar2, Integer num) {
        this.f42865zyhKqkFVOX = zzhveVar;
        this.f42862EcrQTnpuWeUzy = zziazVar;
        this.f42864ixm = zziazVar2;
        this.f42863RSAaYb = num;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzhvl m38972RSAaYb(zzhvd zzhvdVar, zziaz zziazVar, Integer num) throws GeneralSecurityException {
        zziaz zziazVarM38275zyhKqkFVOX;
        zzhve zzhveVarM38965EcrQTnpuWeUzy = zzhve.m38965EcrQTnpuWeUzy(zzhvdVar);
        zzhvd zzhvdVar2 = zzhvd.f42847oBRSAaY;
        if (!zzhvdVar.equals(zzhvdVar2) && num == null) {
            String string = zzhvdVar.toString();
            StringBuilder sb = new StringBuilder(string.length() + 62);
            sb.append("For given Variant ");
            sb.append(string);
            sb.append(" the value of idRequirement must be non-null");
            throw new GeneralSecurityException(sb.toString());
        }
        if (zzhvdVar.equals(zzhvdVar2) && num != null) {
            throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
        }
        if (zziazVar.m39182RSAaYb() != 32) {
            int iM39182RSAaYb = zziazVar.m39182RSAaYb();
            StringBuilder sb2 = new StringBuilder(String.valueOf(iM39182RSAaYb).length() + 65);
            sb2.append("Ed25519 key must be constructed with key of length 32 bytes, not ");
            sb2.append(iM39182RSAaYb);
            throw new GeneralSecurityException(sb2.toString());
        }
        if (zzhveVarM38965EcrQTnpuWeUzy.m38966ixm() == zzhvdVar2) {
            zziazVarM38275zyhKqkFVOX = zzhms.f42592zyhKqkFVOX;
        } else if (zzhveVarM38965EcrQTnpuWeUzy.m38966ixm() == zzhvd.f42846ixm || zzhveVarM38965EcrQTnpuWeUzy.m38966ixm() == zzhvd.f42845RSAaYb) {
            zziazVarM38275zyhKqkFVOX = zzhms.m38275zyhKqkFVOX(num.intValue());
        } else {
            if (zzhveVarM38965EcrQTnpuWeUzy.m38966ixm() != zzhvd.f42844EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown Variant: ".concat(zzhveVarM38965EcrQTnpuWeUzy.m38966ixm().toString()));
            }
            zziazVarM38275zyhKqkFVOX = zzhms.m38274EcrQTnpuWeUzy(num.intValue());
        }
        return new zzhvl(zzhveVarM38965EcrQTnpuWeUzy, zziazVar, zziazVarM38275zyhKqkFVOX, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Integer mo37868EcrQTnpuWeUzy() {
        return this.f42863RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzhxk
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zziaz mo38958ixm() {
        return this.f42864ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzhxk, com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* synthetic */ zzheh mo37869zyhKqkFVOX() {
        return this.f42865zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzhve m38973jtfZsNJMlC() {
        return this.f42865zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zziaz m38974oBRSAaY() {
        return this.f42862EcrQTnpuWeUzy;
    }
}
