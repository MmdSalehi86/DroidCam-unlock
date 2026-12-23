package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhfc {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhnf f42165zyhKqkFVOX = zzhnf.m38288RSAaYb(new zzhne() { // from class: com.google.android.gms.internal.ads.zzhfb
        @Override // com.google.android.gms.internal.ads.zzhne
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ Object mo37931zyhKqkFVOX(zzhdq zzhdqVar) {
            return zzhzu.m39141EcrQTnpuWeUzy((zzhey) zzhdqVar);
        }
    }, zzhey.class, zzhdi.class);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zzhdr f42162EcrQTnpuWeUzy = zzhlw.m38236RSAaYb("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", zzhdi.class, zzhsp.SYMMETRIC, zzhqq.m38443JMlC());

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhmj f42164ixm = new zzhmj() { // from class: com.google.android.gms.internal.ads.zzhfa
    };

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zzhln f42163RSAaYb = new zzhln() { // from class: com.google.android.gms.internal.ads.zzhez
        @Override // com.google.android.gms.internal.ads.zzhln
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ zzhdq mo37945zyhKqkFVOX(zzheh zzhehVar, Integer num) throws GeneralSecurityException {
            zzhfg zzhfgVar = (zzhfg) zzhehVar;
            zzhnf zzhnfVar = zzhfc.f42165zyhKqkFVOX;
            if (zzhfgVar.m37956ixm() != 16 && zzhfgVar.m37956ixm() != 32) {
                throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
            }
            zzhex zzhexVar = new zzhex(null);
            zzhexVar.m37939zyhKqkFVOX(zzhfgVar);
            zzhexVar.m37937RSAaYb(num);
            zzhexVar.m37936EcrQTnpuWeUzy(zzibb.m39186EcrQTnpuWeUzy(zzhfgVar.m37956ixm()));
            zzhexVar.m37938ixm(zzibb.m39186EcrQTnpuWeUzy(zzhfgVar.m37955RSAaYb()));
            return zzhexVar.m37940oBRSAaY();
        }
    };

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int f42166oBRSAaY = 2;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m37946zyhKqkFVOX(boolean z) throws GeneralSecurityException {
        int i = f42166oBRSAaY;
        if (!zzhkr.m38156zyhKqkFVOX(i)) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        zziaz zziazVar = zzhin.f42402zyhKqkFVOX;
        zzhin.m38074zyhKqkFVOX(zzhmr.m38263zyhKqkFVOX());
        zzhmo.m38258zyhKqkFVOX().m38259EcrQTnpuWeUzy(f42165zyhKqkFVOX);
        zzhmn zzhmnVarM38254zyhKqkFVOX = zzhmn.m38254zyhKqkFVOX();
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", zzhhv.f42364oBRSAaY);
        zzhfd zzhfdVar = new zzhfd(null);
        zzhfdVar.m37950zyhKqkFVOX(16);
        zzhfdVar.m37947EcrQTnpuWeUzy(32);
        zzhfdVar.m37948RSAaYb(16);
        zzhfdVar.m37949ixm(16);
        zzhfe zzhfeVar = zzhfe.f42174RSAaYb;
        zzhfdVar.m37951jtfZsNJMlC(zzhfeVar);
        zzhff zzhffVar = zzhff.f42180RSAaYb;
        zzhfdVar.m37953oBRSAaY(zzhffVar);
        map.put("AES128_CTR_HMAC_SHA256_RAW", zzhfdVar.m37952qkFVOXoBRSAaY());
        map.put("AES256_CTR_HMAC_SHA256", zzhhv.f42362jtfZsNJMlC);
        zzhfd zzhfdVar2 = new zzhfd(null);
        zzhfdVar2.m37950zyhKqkFVOX(32);
        zzhfdVar2.m37947EcrQTnpuWeUzy(32);
        zzhfdVar2.m37948RSAaYb(32);
        zzhfdVar2.m37949ixm(16);
        zzhfdVar2.m37951jtfZsNJMlC(zzhfeVar);
        zzhfdVar2.m37953oBRSAaY(zzhffVar);
        map.put("AES256_CTR_HMAC_SHA256_RAW", zzhfdVar2.m37952qkFVOXoBRSAaY());
        zzhmnVarM38254zyhKqkFVOX.m38256RSAaYb(Collections.unmodifiableMap(map));
        zzhmk.m38250zyhKqkFVOX().m38251EcrQTnpuWeUzy(f42164ixm, zzhfg.class);
        zzhmi.m38246zyhKqkFVOX().m38247EcrQTnpuWeUzy(f42163RSAaYb, zzhfg.class);
        zzhlo.m38220zyhKqkFVOX().m38225jtfZsNJMlC(f42162EcrQTnpuWeUzy, i, true);
    }
}
