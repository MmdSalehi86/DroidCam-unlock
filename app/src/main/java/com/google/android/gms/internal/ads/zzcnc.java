package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcnc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdzl f32189EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcmt f32190zyhKqkFVOX;

    public zzcnc(zzcmt zzcmtVar, zzdzl zzdzlVar) {
        this.f32190zyhKqkFVOX = zzcmtVar;
        this.f32189EcrQTnpuWeUzy = zzdzlVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m32843EcrQTnpuWeUzy(Context context, VersionInfoParcel versionInfoParcel) {
        long jMo28735EcrQTnpuWeUzy = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy();
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27323VOXoBRSAaYb(context, versionInfoParcel.f24340hKqkFVOX);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29889rQTnpuWeUzy)).booleanValue()) {
            long jMo28735EcrQTnpuWeUzy2 = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy() - jMo28735EcrQTnpuWeUzy;
            zzdzk zzdzkVarM34439zyhKqkFVOX = this.f32189EcrQTnpuWeUzy.m34439zyhKqkFVOX();
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "webview_startup_l");
            StringBuilder sb = new StringBuilder(String.valueOf(jMo28735EcrQTnpuWeUzy2).length());
            sb.append(jMo28735EcrQTnpuWeUzy2);
            zzdzkVarM34439zyhKqkFVOX.m34430ixm("webview_startup_l", sb.toString());
            zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29933sNJMlCixm)).booleanValue() || Build.VERSION.SDK_INT < 24) {
            return;
        }
        zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmy
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f32181hKqkFVOX.m32845ixm();
            }
        });
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzdzl m32844RSAaYb() {
        return this.f32189EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m32845ixm() {
        this.f32190zyhKqkFVOX.m32836EcrQTnpuWeUzy(new zzcmx(this, com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy()));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m32846zyhKqkFVOX(final Context context, final VersionInfoParcel versionInfoParcel) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30361QTnpuWeUzy)).booleanValue()) {
            Executor threadPoolExecutor = zzcfr.f31541zyhKqkFVOX;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30095RSAaYbLdHgwGPDjtf)).booleanValue()) {
                zzcnb zzcnbVar = new zzcnb(((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29836WeUzyhKqkFVOX)).intValue(), null);
                int iIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30055UzyhK)).intValue();
                threadPoolExecutor = new ThreadPoolExecutor(iIntValue, iIntValue, 10L, TimeUnit.SECONDS, new LinkedBlockingQueue(), zzcnbVar);
            }
            threadPoolExecutor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcmz
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f32184hKqkFVOX.m32843EcrQTnpuWeUzy(context, versionInfoParcel);
                }
            });
        }
    }
}
