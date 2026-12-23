package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhgd {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhnf f42258zyhKqkFVOX = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhga
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            return zzhkn.m38153EcrQTnpuWeUzy((zzhfz) zzhdqVar);
        }
    }, zzhfz.class, zzhdi.class);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhln f42255EcrQTnpuWeUzy = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhgc
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) {
            zzhgg zzhggVar = (zzhgg) zzhehVar;
            zzhnf zzhnfVar = zzhgd.f42258zyhKqkFVOX;
            zzhfy zzhfyVar = new zzhfy(null);
            zzhfyVar.m37997zyhKqkFVOX(zzhggVar);
            zzhfyVar.m37996ixm(num);
            zzhfyVar.m37994EcrQTnpuWeUzy(zzibb.m39186EcrQTnpuWeUzy(zzhggVar.m38007ixm()));
            return zzhfyVar.m37995RSAaYb();
        }
    };

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhmj f42257ixm = new zzhmj() { // from class: com.google.android.gms.internal.ads.zzhgb
    };

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhdr f42256RSAaYb = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.AesGcmSivKey", zzhdi.class, zzhsp.SYMMETRIC, zzhrk.m38530kFVOXoBRSAaY());

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m38001zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(1)) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        zziaz zziazVar = zzhjg.f42438zyhKqkFVOX;
        zzhjg.m38103zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmn zzhmnVarM38254zyhKqkFVOX = zzhmn.m38254zyhKqkFVOX();
        HashMap map = new HashMap();
        zzhge zzhgeVar = new zzhge(null);
        zzhgeVar.m38004zyhKqkFVOX(16);
        zzhgf zzhgfVar = zzhgf.f42261EcrQTnpuWeUzy;
        zzhgeVar.m38002EcrQTnpuWeUzy(zzhgfVar);
        map.put("AES128_GCM_SIV", zzhgeVar.m38003ixm());
        zzhge zzhgeVar2 = new zzhge(null);
        zzhgeVar2.m38004zyhKqkFVOX(16);
        zzhgf zzhgfVar2 = zzhgf.f42262RSAaYb;
        zzhgeVar2.m38002EcrQTnpuWeUzy(zzhgfVar2);
        map.put("AES128_GCM_SIV_RAW", zzhgeVar2.m38003ixm());
        zzhge zzhgeVar3 = new zzhge(null);
        zzhgeVar3.m38004zyhKqkFVOX(32);
        zzhgeVar3.m38002EcrQTnpuWeUzy(zzhgfVar);
        map.put("AES256_GCM_SIV", zzhgeVar3.m38003ixm());
        zzhge zzhgeVar4 = new zzhge(null);
        zzhgeVar4.m38004zyhKqkFVOX(32);
        zzhgeVar4.m38002EcrQTnpuWeUzy(zzhgfVar2);
        map.put("AES256_GCM_SIV_RAW", zzhgeVar4.m38003ixm());
        zzhmnVarM38254zyhKqkFVOX.m38256RSAaYb(Collections.unmodifiableMap(map));
        zzhmk.m38250zyhKqkFVOX().m38251EcrQTnpuWeUzy(f42257ixm, zzhgg.class);
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f42255EcrQTnpuWeUzy, zzhgg.class);
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42258zyhKqkFVOX);
        zzhlo.m38220zyhKqkFVOX().m38221EcrQTnpuWeUzy(f42256RSAaYb, true);
    }
}
