package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfdt implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ScheduledExecutorService f38934EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhcg f38935ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcfd f38936zyhKqkFVOX;

    public zzfdt(String str, zzbgs zzbgsVar, zzcfd zzcfdVar, ScheduledExecutorService scheduledExecutorService, zzhcg zzhcgVar) {
        this.f38936zyhKqkFVOX = zzcfdVar;
        this.f38934EcrQTnpuWeUzy = scheduledExecutorService;
        this.f38935ixm = zzhcgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 43;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ zzfdu m35418ixm(Exception exc) {
        this.f38936zyhKqkFVOX.m32265fZsNJMl(exc, "AppSetIdInfoGmscoreSignal");
        return new zzfdu(null, -1);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29762NJMlCixm)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29914ZsNJMlC)).booleanValue()) {
                InterfaceFutureC0647g3 interfaceFutureC0647g3M36790zyhKqkFVOX = zzgcs.m36790zyhKqkFVOX(Tasks.forResult(null), null);
                zzhcg zzhcgVar = this.f38935ixm;
                InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37798fZsNJMl(interfaceFutureC0647g3M36790zyhKqkFVOX, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfds
                    @Override // com.google.android.gms.internal.ads.zzhbe
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
                        return appSetIdInfo == null ? zzhbw.m37807zyhKqkFVOX(new zzfdu(null, -1)) : zzhbw.m37807zyhKqkFVOX(new zzfdu(appSetIdInfo.getId(), appSetIdInfo.getScope()));
                    }
                }, zzhcgVar);
                if (((Boolean) zzbkd.f30473zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
                    interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37800lCixm(interfaceFutureC0647g3M37798fZsNJMl, ((Long) zzbkd.f30472EcrQTnpuWeUzy.m31482oBRSAaY()).longValue(), TimeUnit.MILLISECONDS, this.f38934EcrQTnpuWeUzy);
                }
                return zzhbw.m37811qkFVOXoBRSAaY(interfaceFutureC0647g3M37798fZsNJMl, Exception.class, new zzgta() { // from class: com.google.android.gms.internal.ads.zzfdr
                    @Override // com.google.android.gms.internal.ads.zzgta
                    public final /* synthetic */ Object apply(Object obj) {
                        return this.f38932zyhKqkFVOX.m35418ixm((Exception) obj);
                    }
                }, zzhcgVar);
            }
        }
        return zzhbw.m37807zyhKqkFVOX(new zzfdu(null, -1));
    }
}
