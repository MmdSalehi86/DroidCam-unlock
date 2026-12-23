package com.google.android.gms.internal.ads;

import android.hardware.display.DisplayManager;
import android.view.Choreographer;
import android.view.Display;

/* JADX INFO: loaded from: classes2.dex */
final class zzady extends zzadx implements Choreographer.FrameCallback {
    public /* synthetic */ zzady(Choreographer choreographer, DisplayManager displayManager, byte[] bArr) {
        super(choreographer, displayManager, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m29244ixm(DisplayManager displayManager) {
        Display display = displayManager.getDisplay(0);
        if (display != null) {
            return (long) (1.0E9d / ((double) display.getRefreshRate()));
        }
        zzeg.m34738ixm("VideoFrameReleaseHelper", "Unable to query display refresh rate");
        return -9223372036854775807L;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.f26526VOXoBRSAa = j;
        this.f26529hKqkFVOX.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i == 0) {
            this.f26529hKqkFVOX.postFrameCallback(this);
            this.f26527RSAaY = m29244ixm(this.f26528EcrQTnpuWeUz);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo29242EcrQTnpuWeUzy() {
        this.f26528EcrQTnpuWeUz.unregisterDisplayListener(this);
        this.f26529hKqkFVOX.removeFrameCallback(this);
        this.f26526VOXoBRSAa = -9223372036854775807L;
        this.f26527RSAaY = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzadx
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29243zyhKqkFVOX() {
        super.mo29243zyhKqkFVOX();
        this.f26529hKqkFVOX.postFrameCallback(this);
        this.f26527RSAaY = m29244ixm(this.f26528EcrQTnpuWeUz);
    }
}
