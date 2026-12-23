package com.google.android.gms.internal.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzevx implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public AppSetIdClient f38407EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhcg f38408RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ScheduledExecutorService f38409ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzcfd f38410zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Context f38411oBRSAaY;

    public zzevx(Context context, zzcfd zzcfdVar, ScheduledExecutorService scheduledExecutorService, zzhcg zzhcgVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29787ixm)).booleanValue()) {
            this.f38407EcrQTnpuWeUzy = AppSet.getClient(context);
        }
        this.f38411oBRSAaY = context;
        this.f38410zyhKqkFVOX = zzcfdVar;
        this.f38409ixm = scheduledExecutorService;
        this.f38408RSAaYb = zzhcgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 11;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29762NJMlCixm)).booleanValue()) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29914ZsNJMlC)).booleanValue()) {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29747YbLdHgwGPDj)).booleanValue()) {
                    return zzhbw.m37808YbLdHgwGPDjtfZsN(zzgcs.m36790zyhKqkFVOX(this.f38407EcrQTnpuWeUzy.getAppSetIdInfo(), null), new zzgta() { // from class: com.google.android.gms.internal.ads.zzevw
                        @Override // com.google.android.gms.internal.ads.zzgta
                        public final /* synthetic */ Object apply(Object obj) {
                            AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
                            return new zzevy(appSetIdInfo.getId(), appSetIdInfo.getScope());
                        }
                    }, zzcfr.f31540puWeUzyhK);
                }
                Task<AppSetIdInfo> taskM35799EcrQTnpuWeUzy = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29787ixm)).booleanValue() ? zzfmd.m35799EcrQTnpuWeUzy(this.f38411oBRSAaY) : this.f38407EcrQTnpuWeUzy.getAppSetIdInfo();
                if (taskM35799EcrQTnpuWeUzy == null) {
                    return zzhbw.m37807zyhKqkFVOX(new zzevy(null, -1));
                }
                InterfaceFutureC0647g3 interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37798fZsNJMl(zzgcs.m36790zyhKqkFVOX(taskM35799EcrQTnpuWeUzy, null), new zzhbe() { // from class: com.google.android.gms.internal.ads.zzevu
                    @Override // com.google.android.gms.internal.ads.zzhbe
                    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                    public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
                        return appSetIdInfo == null ? zzhbw.m37807zyhKqkFVOX(new zzevy(null, -1)) : zzhbw.m37807zyhKqkFVOX(new zzevy(appSetIdInfo.getId(), appSetIdInfo.getScope()));
                    }
                }, zzcfr.f31540puWeUzyhK);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30152HgwGPDjtfZsNJMl)).booleanValue()) {
                    interfaceFutureC0647g3M37798fZsNJMl = zzhbw.m37800lCixm(interfaceFutureC0647g3M37798fZsNJMl, ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30012zyh)).longValue(), TimeUnit.MILLISECONDS, this.f38409ixm);
                }
                return zzhbw.m37811qkFVOXoBRSAaY(interfaceFutureC0647g3M37798fZsNJMl, Exception.class, new zzgta() { // from class: com.google.android.gms.internal.ads.zzevv
                    @Override // com.google.android.gms.internal.ads.zzgta
                    public final /* synthetic */ Object apply(Object obj) {
                        this.f38405zyhKqkFVOX.f38410zyhKqkFVOX.m32265fZsNJMl((Exception) obj, "AppSetIdInfoSignal");
                        return new zzevy(null, -1);
                    }
                }, this.f38408RSAaYb);
            }
        }
        return zzhbw.m37807zyhKqkFVOX(new zzevy(null, -1));
    }
}
