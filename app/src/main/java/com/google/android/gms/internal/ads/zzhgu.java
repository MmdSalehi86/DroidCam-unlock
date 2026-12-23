package com.google.android.gms.internal.ads;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhgu extends zzhet {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zziaz f42295EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Integer f42296ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhgw f42297zyhKqkFVOX;

    public zzhgu(zzhgw zzhgwVar, zziaz zziazVar, Integer num) {
        this.f42297zyhKqkFVOX = zzhgwVar;
        this.f42295EcrQTnpuWeUzy = zziazVar;
        this.f42296ixm = num;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzhgu m38016RSAaYb(zzhgw zzhgwVar, Integer num) throws GeneralSecurityException {
        zziaz zziazVarM39181zyhKqkFVOX;
        if (zzhgwVar.m38019RSAaYb() == zzhgv.f42298EcrQTnpuWeUzy) {
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            zziazVarM39181zyhKqkFVOX = zziaz.m39181zyhKqkFVOX(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (zzhgwVar.m38019RSAaYb() != zzhgv.f42299ixm) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(zzhgwVar.m38019RSAaYb().toString()));
            }
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            zziazVarM39181zyhKqkFVOX = zziaz.m39181zyhKqkFVOX(new byte[0]);
        }
        return new zzhgu(zzhgwVar, zziazVarM39181zyhKqkFVOX, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Integer mo37868EcrQTnpuWeUzy() {
        return this.f42296ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzhet
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zziaz mo37930ixm() {
        return this.f42295EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzhet, com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* synthetic */ zzheh mo37869zyhKqkFVOX() {
        return this.f42297zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhgw m38017oBRSAaY() {
        return this.f42297zyhKqkFVOX;
    }
}
