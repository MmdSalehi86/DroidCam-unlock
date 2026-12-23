package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfaw implements zzfck {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f38708EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ScheduledExecutorService f38709ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfck f38710zyhKqkFVOX;

    public zzfaw(zzfck zzfckVar, long j, ScheduledExecutorService scheduledExecutorService) {
        this.f38710zyhKqkFVOX = zzfckVar;
        this.f38708EcrQTnpuWeUzy = j;
        this.f38709ixm = scheduledExecutorService;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return this.f38710zyhKqkFVOX.mo35223EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m35364ixm(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29755Cixm)).booleanValue()) {
            zzfck zzfckVar = this.f38710zyhKqkFVOX;
            zzcfd zzcfdVarM27393DjtfZs = com.google.android.gms.ads.internal.zzt.m27393DjtfZs();
            int iMo35223EcrQTnpuWeUzy = zzfckVar.mo35223EcrQTnpuWeUzy();
            StringBuilder sb = new StringBuilder(String.valueOf(iMo35223EcrQTnpuWeUzy).length() + 22);
            sb.append("OptionalSignalTimeout:");
            sb.append(iMo35223EcrQTnpuWeUzy);
            zzcfdVarM27393DjtfZs.m32265fZsNJMl(th, sb.toString());
        }
        return zzhbw.m37807zyhKqkFVOX(null);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3Mo35224zyhKqkFVOX = this.f38710zyhKqkFVOX.mo35224zyhKqkFVOX();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29647ZsNJMl)).booleanValue()) {
            timeUnit = TimeUnit.MICROSECONDS;
        }
        long j = this.f38708EcrQTnpuWeUzy;
        if (j > 0) {
            interfaceFutureC0647g3Mo35224zyhKqkFVOX = zzhbw.m37800lCixm(interfaceFutureC0647g3Mo35224zyhKqkFVOX, j, timeUnit, this.f38709ixm);
        }
        return zzhbw.m37806puWeUzyhK(interfaceFutureC0647g3Mo35224zyhKqkFVOX, Throwable.class, new zzhbe() { // from class: com.google.android.gms.internal.ads.zzfav
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return this.f38707zyhKqkFVOX.m35364ixm((Throwable) obj);
            }
        }, zzcfr.f31540puWeUzyhK);
    }
}
