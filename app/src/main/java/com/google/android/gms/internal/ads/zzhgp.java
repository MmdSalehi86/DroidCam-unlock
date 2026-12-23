package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhgp {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhnf f42285zyhKqkFVOX = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhgo
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) throws GeneralSecurityException {
            zzhgu zzhguVar = (zzhgu) zzhdqVar;
            zzhnf zzhnfVar = zzhgp.f42285zyhKqkFVOX;
            zzhee zzheeVarM37919zyhKqkFVOX = zzhef.m37919zyhKqkFVOX(zzhguVar.m38017oBRSAaY().m38020ixm());
            zzhguVar.m38017oBRSAaY();
            return zzhju.m38130ixm(zzheeVarM37919zyhKqkFVOX.m37917EcrQTnpuWeUzy(), zzhguVar.mo37930ixm());
        }
    }, zzhgu.class, zzhdi.class);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhdr f42283EcrQTnpuWeUzy = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.KmsAeadKey", zzhdi.class, zzhsp.REMOTE, zzhtf.m38738kFVOXoBRSAaY());

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhln f42284ixm = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhgn
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) {
            zzhnf zzhnfVar = zzhgp.f42285zyhKqkFVOX;
            return zzhgu.m38016RSAaYb((zzhgw) zzhehVar, num);
        }
    };

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m38014zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(1)) {
            throw new GeneralSecurityException("Registering KMS AEAD is not supported in FIPS mode");
        }
        zziaz zziazVar = zzhhb.f42314zyhKqkFVOX;
        zzhhb.m38032zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42285zyhKqkFVOX);
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f42284ixm, zzhgw.class);
        zzhlo.m38220zyhKqkFVOX().m38221EcrQTnpuWeUzy(f42283EcrQTnpuWeUzy, true);
    }
}
