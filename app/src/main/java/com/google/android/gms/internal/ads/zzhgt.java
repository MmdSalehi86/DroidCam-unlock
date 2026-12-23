package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhgt {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhdr f42294zyhKqkFVOX = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", zzhdi.class, zzhsp.SYMMETRIC, zzhtj.m38753kFVOXoBRSAaY());

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhln f42292EcrQTnpuWeUzy = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhgs
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) {
            zzhdr zzhdrVar = zzhgt.f42294zyhKqkFVOX;
            return zzhhc.m38036RSAaYb((zzhhg) zzhehVar, num);
        }
    };

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhnf f42293ixm = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhgr
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) throws GeneralSecurityException {
            zzhhc zzhhcVar = (zzhhc) zzhdqVar;
            zzhdr zzhdrVar = zzhgt.f42294zyhKqkFVOX;
            String strM38043EcrQTnpuWeUzy = zzhhcVar.m38037oBRSAaY().m38043EcrQTnpuWeUzy();
            zzheu zzheuVarM38044RSAaYb = zzhhcVar.m38037oBRSAaY().m38044RSAaYb();
            zzhdi zzhdiVarM37917EcrQTnpuWeUzy = zzhef.m37919zyhKqkFVOX(strM38043EcrQTnpuWeUzy).m37917EcrQTnpuWeUzy();
            byte[] bArr = zzhgq.f42287ixm;
            try {
                return zzhju.m38130ixm(new zzhgq(zzhst.m38676RSAaYbLdHg(zzhen.m37926zyhKqkFVOX(zzheuVarM38044RSAaYb), zzido.m39543zyhKqkFVOX()), zzhdiVarM37917EcrQTnpuWeUzy), zzhhcVar.mo37930ixm());
            } catch (zziet e) {
                throw new GeneralSecurityException(e);
            }
        }
    }, zzhhc.class, zzhdi.class);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m38015zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(1)) {
            throw new GeneralSecurityException("Registering KMS Envelope AEAD is not supported in FIPS mode");
        }
        zziaz zziazVar = zzhhl.f42344zyhKqkFVOX;
        zzhhl.m38050zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f42292EcrQTnpuWeUzy, zzhhg.class);
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42293ixm);
        zzhlo.m38220zyhKqkFVOX().m38221EcrQTnpuWeUzy(f42294zyhKqkFVOX, true);
    }
}
