package com.google.android.gms.internal.ads;

import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfsy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AtomicBoolean f39899EcrQTnpuWeUzy = new AtomicBoolean(false);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzfub f39900RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public volatile ScheduledFuture f39901ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzfsn f39902zyhKqkFVOX;

    public zzfsy(final zzfsn zzfsnVar, ScheduledExecutorService scheduledExecutorService, long j, final zzfub zzfubVar) {
        this.f39900RSAaYb = zzfubVar;
        this.f39902zyhKqkFVOX = zzfsnVar;
        if (j > 0) {
            this.f39901ixm = scheduledExecutorService.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfsx
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f39898hKqkFVOX.m36185EcrQTnpuWeUzy(zzfsnVar, zzfubVar);
                }
            }, j, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m36185EcrQTnpuWeUzy(zzfsn zzfsnVar, zzfub zzfubVar) {
        if (this.f39899EcrQTnpuWeUzy.compareAndSet(false, true)) {
            zzfsnVar.m36134RSAaYb(zzfubVar, true);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m36186zyhKqkFVOX() {
        if (this.f39899EcrQTnpuWeUzy.compareAndSet(false, true)) {
            if (this.f39901ixm != null) {
                this.f39901ixm.cancel(false);
            }
            this.f39902zyhKqkFVOX.m36134RSAaYb(this.f39900RSAaYb, false);
        }
    }
}
