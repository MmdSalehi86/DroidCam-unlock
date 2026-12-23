package com.google.android.gms.internal.ads;

import android.content.Context;
import android.webkit.CookieManager;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeev implements zzimu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzind f37175EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzind f37176zyhKqkFVOX;

    public zzeev(zzind zzindVar, zzind zzindVar2) {
        this.f37176zyhKqkFVOX = zzindVar;
        this.f37175EcrQTnpuWeUzy = zzindVar2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzeev m34692zyhKqkFVOX(zzind zzindVar, zzind zzindVar2) {
        return new zzeev(zzindVar, zzindVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzinj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* synthetic */ Object mo27186EcrQTnpuWeUzy() {
        zzfpk zzfpkVar = (zzfpk) this.f37176zyhKqkFVOX.mo27186EcrQTnpuWeUzy();
        final CookieManager cookieManagerMo27329zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27329zyhKqkFVOX((Context) this.f37175EcrQTnpuWeUzy.mo27186EcrQTnpuWeUzy());
        zzfpe zzfpeVar = zzfpe.WEBVIEW_COOKIE;
        Objects.requireNonNull(zzfpkVar);
        return zzfov.m35883EcrQTnpuWeUzy(new Callable() { // from class: com.google.android.gms.internal.ads.zzeeq
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                CookieManager cookieManager = cookieManagerMo27329zyhKqkFVOX;
                if (cookieManager == null) {
                    return "";
                }
                return cookieManager.getCookie((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30137vIEcr));
            }
        }, zzfpeVar, zzfpkVar).m35892puWeUzyhK(1L, TimeUnit.SECONDS).m35894jtfZsNJMlC(Exception.class, new zzfok() { // from class: com.google.android.gms.internal.ads.zzeen
            @Override // com.google.android.gms.internal.ads.zzfok
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ Object mo33448RSAaYb(Object obj) {
                return "";
            }
        }).m35890lCixm();
    }
}
