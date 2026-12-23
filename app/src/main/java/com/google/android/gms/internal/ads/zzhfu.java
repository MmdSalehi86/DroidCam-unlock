package com.google.android.gms.internal.ads;

import androidx.media3.database.KFkI.NSeizlmZ;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhfu {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhnf f42226zyhKqkFVOX = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhfr
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            return zzhzh.m39124EcrQTnpuWeUzy((zzhfq) zzhdqVar);
        }
    }, zzhfq.class, zzhdi.class);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhdr f42223EcrQTnpuWeUzy = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.AesGcmKey", zzhdi.class, zzhsp.SYMMETRIC, zzhrg.m38515kFVOXoBRSAaY());

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhmj f42225ixm = new zzhmj() { // from class: com.google.android.gms.internal.ads.zzhft
    };

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhln f42224RSAaYb = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhfs
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) throws GeneralSecurityException {
            zzhfx zzhfxVar = (zzhfx) zzhehVar;
            zzhnf zzhnfVar = zzhfu.f42226zyhKqkFVOX;
            if (zzhfxVar.m37993ixm() == 24) {
                throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
            }
            zzhfp zzhfpVar = new zzhfp(null);
            zzhfpVar.m37981zyhKqkFVOX(zzhfxVar);
            zzhfpVar.m37980ixm(num);
            zzhfpVar.m37978EcrQTnpuWeUzy(zzibb.m39186EcrQTnpuWeUzy(zzhfxVar.m37993ixm()));
            return zzhfpVar.m37979RSAaYb();
        }
    };

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int f42227oBRSAaY = 2;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m37985zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        int i = f42227oBRSAaY;
        if (!zzhkr.m38156zyhKqkFVOX(i)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        zziaz zziazVar = zzhiz.f42421zyhKqkFVOX;
        zzhiz.m38093zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42226zyhKqkFVOX);
        zzhmn zzhmnVarM38254zyhKqkFVOX = zzhmn.m38254zyhKqkFVOX();
        HashMap map = new HashMap();
        map.put("AES128_GCM", zzhhv.f42361zyhKqkFVOX);
        zzhfv zzhfvVar = new zzhfv(null);
        zzhfvVar.m37986EcrQTnpuWeUzy(12);
        zzhfvVar.m37989zyhKqkFVOX(16);
        zzhfvVar.m37988ixm(16);
        zzhfw zzhfwVar = zzhfw.f42233RSAaYb;
        zzhfvVar.m37987RSAaYb(zzhfwVar);
        map.put(NSeizlmZ.ZGCHcIGOICyOCR, zzhfvVar.m37990oBRSAaY());
        map.put("AES256_GCM", zzhhv.f42355EcrQTnpuWeUzy);
        zzhfv zzhfvVar2 = new zzhfv(null);
        zzhfvVar2.m37986EcrQTnpuWeUzy(12);
        zzhfvVar2.m37989zyhKqkFVOX(32);
        zzhfvVar2.m37988ixm(16);
        zzhfvVar2.m37987RSAaYb(zzhfwVar);
        map.put("AES256_GCM_RAW", zzhfvVar2.m37990oBRSAaY());
        zzhmnVarM38254zyhKqkFVOX.m38256RSAaYb(Collections.unmodifiableMap(map));
        zzhmk.m38250zyhKqkFVOX().m38251EcrQTnpuWeUzy(f42225ixm, zzhfx.class);
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f42224RSAaYb, zzhfx.class);
        zzhlo.m38220zyhKqkFVOX().m38225jtfZsNJMlC(f42223EcrQTnpuWeUzy, i, true);
    }
}
