package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.IBinder;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbhu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f29372EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ExecutorService f29373ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzbem f29374zyhKqkFVOX;

    public zzbhu() {
        this.f29373ixm = com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ ExecutorService m31085zyhKqkFVOX() {
        return this.f29373ixm;
    }

    public zzbhu(final Context context) {
        ExecutorService executorService = com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy;
        this.f29373ixm = executorService;
        executorService.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbhq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29615yhK)).booleanValue();
                Context context2 = context;
                zzbhu zzbhuVar = this.f29366hKqkFVOX;
                if (zBooleanValue) {
                    try {
                        zzbhuVar.f29374zyhKqkFVOX = (zzbem) com.google.android.gms.ads.internal.util.client.zzs.m27064zyhKqkFVOX(context2, "com.google.android.gms.ads.clearcut.DynamiteClearcutLogger", new com.google.android.gms.ads.internal.util.client.zzq() { // from class: com.google.android.gms.internal.ads.zzbhr
                            @Override // com.google.android.gms.ads.internal.util.client.zzq
                            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                            public final /* synthetic */ Object mo26532RSAaYb(Object obj) {
                                return zzbel.m30922hKqkFVOXoBRS((IBinder) obj);
                            }
                        });
                        zzbhuVar.f29374zyhKqkFVOX.mo30919OXoBRSAaYbLd(ObjectWrapper.m28858xa7fb02d5(context2), "GMA_SDK");
                        zzbhuVar.f29372EcrQTnpuWeUzy = true;
                    } catch (RemoteException | com.google.android.gms.ads.internal.util.client.zzr | NullPointerException unused) {
                        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Cannot dynamite load clearcut");
                    }
                }
            }
        });
    }
}
