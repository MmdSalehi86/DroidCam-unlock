package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeuq implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Executor f38338EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ScheduledExecutorService f38339ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 f38340zyhKqkFVOX;

    public zzeuq(InterfaceFutureC0647g3 interfaceFutureC0647g3, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.f38340zyhKqkFVOX = interfaceFutureC0647g3;
        this.f38338EcrQTnpuWeUzy = executor;
        this.f38339ixm = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 6;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3 = this.f38340zyhKqkFVOX;
        zzeup zzeupVar = new zzhbe() { // from class: com.google.android.gms.internal.ads.zzeup
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return zzhbw.m37807zyhKqkFVOX(new zzeur((String) obj));
            }
        };
        Executor executor = this.f38338EcrQTnpuWeUzy;
        InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37798fZsNJMl(interfaceFutureC0647g3, zzeupVar, executor);
        zzbih zzbihVar = zzbiq.f30295puWeUzy;
        if (((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).intValue() > 0) {
            interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37800lCixm(interfaceFutureC0647g3M37798fZsNJMl, ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).intValue(), TimeUnit.MILLISECONDS, this.f38339ixm);
        }
        return zzhbw.m37806puWeUzyhK(interfaceFutureC0647g3M37798fZsNJMl, Throwable.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzeuo
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return ((Throwable) obj) instanceof TimeoutException ? zzhbw.m37807zyhKqkFVOX(new zzeur(Integer.toString(17))) : zzhbw.m37807zyhKqkFVOX(new zzeur(null));
            }
        }, executor);
    }
}
