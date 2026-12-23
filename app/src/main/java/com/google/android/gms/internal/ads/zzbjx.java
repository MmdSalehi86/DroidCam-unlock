package com.google.android.gms.internal.ads;

import android.content.Context;
import android.view.MotionEvent;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbjx {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ScheduledExecutorService f30438ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public MotionEvent f30439zyhKqkFVOX = MotionEvent.obtain(0, 0, 1, 0.0f, 0.0f, 0);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public MotionEvent f30437EcrQTnpuWeUzy = MotionEvent.obtain(0, 0, 0, 0.0f, 0.0f, 0);

    public zzbjx(Context context, ScheduledExecutorService scheduledExecutorService, zzbjz zzbjzVar, zzfqg zzfqgVar) {
        this.f30438ixm = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m31451EcrQTnpuWeUzy() {
        return (zzhbo) zzhbw.m37800lCixm(zzhbo.m37791LdHgwGPDjtfZsNJM(zzhbw.m37807zyhKqkFVOX(null)), ((Long) zzbkp.f30546ixm.m31482oBRSAaY()).longValue(), TimeUnit.MILLISECONDS, this.f30438ixm);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m31452zyhKqkFVOX(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1 && motionEvent.getEventTime() > this.f30439zyhKqkFVOX.getEventTime()) {
            this.f30439zyhKqkFVOX = MotionEvent.obtain(motionEvent);
        } else {
            if (motionEvent.getAction() != 0 || motionEvent.getEventTime() <= this.f30437EcrQTnpuWeUzy.getEventTime()) {
                return;
            }
            this.f30437EcrQTnpuWeUzy = MotionEvent.obtain(motionEvent);
        }
    }
}
