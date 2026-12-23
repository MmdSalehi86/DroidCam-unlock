package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;

/* JADX INFO: loaded from: classes2.dex */
final class zzaea extends zzadx implements Choreographer$VsyncCallback {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Handler f26531LdHgwGPDjtfZsNJM;

    public /* synthetic */ zzaea(Choreographer choreographer, DisplayManager displayManager, byte[] bArr) {
        super(choreographer, displayManager, null);
        this.f26531LdHgwGPDjtfZsNJM = zzfl.m35705LdHgwGPDjtfZsNJM(null);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            this.f26529hKqkFVOX.postVsyncCallback(this);
        }
    }

    public final void onVsync(Choreographer.FrameData frameData) {
        this.f26526VOXoBRSAa = frameData.getFrameTimeNanos();
        Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
        if (frameTimelines.length >= 2) {
            long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
            this.f26527RSAaY = expectedPresentationTimeNanos != 0 ? expectedPresentationTimeNanos : -9223372036854775807L;
        } else {
            this.f26527RSAaY = -9223372036854775807L;
        }
        this.f26531LdHgwGPDjtfZsNJM.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzadz
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzaea zzaeaVar = this.f26530hKqkFVOX;
                zzaeaVar.f26529hKqkFVOX.postVsyncCallback(zzaeaVar);
            }
        }, 500L);
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo29242EcrQTnpuWeUzy() {
        this.f26528EcrQTnpuWeUz.unregisterDisplayListener(this);
        this.f26531LdHgwGPDjtfZsNJM.removeCallbacksAndMessages(null);
        this.f26529hKqkFVOX.removeVsyncCallback(this);
        this.f26526VOXoBRSAa = -9223372036854775807L;
        this.f26527RSAaY = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29243zyhKqkFVOX() {
        super.mo29243zyhKqkFVOX();
        this.f26529hKqkFVOX.postVsyncCallback(this);
    }
}
