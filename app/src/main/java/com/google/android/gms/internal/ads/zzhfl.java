package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhfl {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhnf f42200zyhKqkFVOX = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhfj
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            return zzhzg.m39122EcrQTnpuWeUzy((zzhfi) zzhdqVar);
        }
    }, zzhfi.class, zzhdi.class);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhdr f42198EcrQTnpuWeUzy = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.AesEaxKey", zzhdi.class, zzhsp.SYMMETRIC, zzhra.m38489JMlC());

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhln f42199ixm = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhfk
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) throws GeneralSecurityException {
            zzhfo zzhfoVar = (zzhfo) zzhehVar;
            zzhnf zzhnfVar = zzhfl.f42200zyhKqkFVOX;
            if (zzhfoVar.m37976ixm() == 24) {
                throw new GeneralSecurityException("192 bit AES EAX Parameters are not valid");
            }
            zzhfh zzhfhVar = new zzhfh(null);
            zzhfhVar.m37964zyhKqkFVOX(zzhfoVar);
            zzhfhVar.m37963ixm(num);
            zzhfhVar.m37961EcrQTnpuWeUzy(zzibb.m39186EcrQTnpuWeUzy(zzhfoVar.m37976ixm()));
            return zzhfhVar.m37962RSAaYb();
        }
    };

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m37968zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(1)) {
            throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
        }
        zziaz zziazVar = zzhis.f42411zyhKqkFVOX;
        zzhis.m38082zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42200zyhKqkFVOX);
        zzhmn zzhmnVarM38254zyhKqkFVOX = zzhmn.m38254zyhKqkFVOX();
        HashMap map = new HashMap();
        map.put("AES128_EAX", zzhhv.f42359ixm);
        zzhfm zzhfmVar = new zzhfm(null);
        zzhfmVar.m37969EcrQTnpuWeUzy(16);
        zzhfmVar.m37972zyhKqkFVOX(16);
        zzhfmVar.m37971ixm(16);
        zzhfn zzhfnVar = zzhfn.f42206RSAaYb;
        zzhfmVar.m37970RSAaYb(zzhfnVar);
        map.put("AES128_EAX_RAW", zzhfmVar.m37973oBRSAaY());
        map.put("AES256_EAX", zzhhv.f42356RSAaYb);
        zzhfm zzhfmVar2 = new zzhfm(null);
        zzhfmVar2.m37969EcrQTnpuWeUzy(16);
        zzhfmVar2.m37972zyhKqkFVOX(32);
        zzhfmVar2.m37971ixm(16);
        zzhfmVar2.m37970RSAaYb(zzhfnVar);
        map.put("AES256_EAX_RAW", zzhfmVar2.m37973oBRSAaY());
        zzhmnVarM38254zyhKqkFVOX.m38256RSAaYb(Collections.unmodifiableMap(map));
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f42199ixm, zzhfo.class);
        zzhlo.m38220zyhKqkFVOX().m38221EcrQTnpuWeUzy(f42198EcrQTnpuWeUzy, true);
    }
}
