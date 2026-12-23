package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhig {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhnf f42389zyhKqkFVOX = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhif
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            zzhic zzhicVar = (zzhic) zzhdqVar;
            zzhnf zzhnfVar = zzhig.f42389zyhKqkFVOX;
            return zzhjh.m38108RSAaYb() ? zzhkf.m38144EcrQTnpuWeUzy(zzhicVar) : zziay.m39178EcrQTnpuWeUzy(zzhicVar);
        }
    }, zzhic.class, zzhdi.class);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhdr f42386EcrQTnpuWeUzy = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key", zzhdi.class, zzhsp.SYMMETRIC, zzhum.m38926kFVOXoBRSAaY());

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhmj f42388ixm = new zzhmj() { // from class: com.google.android.gms.internal.ads.zzhid
    };

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhln f42387RSAaYb = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhie
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) {
            zzhnf zzhnfVar = zzhig.f42389zyhKqkFVOX;
            return zzhic.m38063RSAaYb(((zzhii) zzhehVar).m38068ixm(), zzibb.m39186EcrQTnpuWeUzy(32), num);
        }
    };

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m38066zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(1)) {
            throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        zziaz zziazVar = zzhkk.f42493zyhKqkFVOX;
        zzhkk.m38148zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42389zyhKqkFVOX);
        zzhmn zzhmnVarM38254zyhKqkFVOX = zzhmn.m38254zyhKqkFVOX();
        HashMap map = new HashMap();
        map.put("XCHACHA20_POLY1305", zzhii.m38067EcrQTnpuWeUzy(zzhih.f42390EcrQTnpuWeUzy));
        map.put("XCHACHA20_POLY1305_RAW", zzhii.m38067EcrQTnpuWeUzy(zzhih.f42391RSAaYb));
        zzhmnVarM38254zyhKqkFVOX.m38256RSAaYb(Collections.unmodifiableMap(map));
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f42387RSAaYb, zzhii.class);
        zzhmk.m38250zyhKqkFVOX().m38251EcrQTnpuWeUzy(f42388ixm, zzhii.class);
        zzhlo.m38220zyhKqkFVOX().m38221EcrQTnpuWeUzy(f42386EcrQTnpuWeUzy, true);
    }
}
