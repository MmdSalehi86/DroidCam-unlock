package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbit {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Map f30368EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f30369RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f30370ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f30371zyhKqkFVOX = (String) zzbkk.f30505zyhKqkFVOX.m31482oBRSAaY();

    public zzbit(Context context, String str) {
        this.f30370ixm = context;
        this.f30369RSAaYb = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f30368EcrQTnpuWeUzy = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        linkedHashMap.put("v", "3");
        linkedHashMap.put("os", Build.VERSION.RELEASE);
        linkedHashMap.put("api_v", Build.VERSION.SDK);
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        linkedHashMap.put("device", com.google.android.gms.ads.internal.util.zzs.m27284SAaYbLdH());
        linkedHashMap.put("app", context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        linkedHashMap.put("is_lite_sdk", true != com.google.android.gms.ads.internal.util.zzs.m27298puWeUzyhK(context) ? "0" : "1");
        Future futureM32082zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27405ixm().m32082zyhKqkFVOX(context);
        try {
            linkedHashMap.put("network_coarse", Integer.toString(((zzcbh) futureM32082zyhKqkFVOX.get()).f31302fZsNJMl));
            linkedHashMap.put("network_fine", Integer.toString(((zzcbh) futureM32082zyhKqkFVOX.get()).f31308YbLdHgwGPDjtfZsN));
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "CsiConfiguration.CsiConfiguration");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30096xee454cfb)).booleanValue()) {
            Map map = this.f30368EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            map.put("is_bstar", true != com.google.android.gms.ads.internal.util.zzs.m27313oBRSAaY(context) ? "0" : "1");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29674KqkFVOX)).booleanValue()) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30183MlCixm)).booleanValue() || zzgua.m37410ixm(com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32283AaYbLdHgwGPDjtfZ())) {
                return;
            }
            this.f30368EcrQTnpuWeUzy.put("plugin", com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32283AaYbLdHgwGPDjtfZ());
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context m31388EcrQTnpuWeUzy() {
        return this.f30370ixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map m31389RSAaYb() {
        return this.f30368EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m31390ixm() {
        return this.f30369RSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m31391zyhKqkFVOX() {
        return this.f30371zyhKqkFVOX;
    }
}
