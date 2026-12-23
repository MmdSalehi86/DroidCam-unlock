package com.google.android.gms.internal.ads;

import android.os.HandlerThread;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public final class zzmt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Looper f44195EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f44196RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public HandlerThread f44197ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object f44198zyhKqkFVOX;

    public zzmt() {
        throw null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m40454EcrQTnpuWeUzy() {
        HandlerThread handlerThread;
        synchronized (this.f44198zyhKqkFVOX) {
            try {
                zzgtj.m37382lCixm(this.f44196RSAaYb > 0);
                int i = this.f44196RSAaYb - 1;
                this.f44196RSAaYb = i;
                if (i == 0 && (handlerThread = this.f44197ixm) != null) {
                    handlerThread.quit();
                    this.f44197ixm = null;
                    this.f44195EcrQTnpuWeUzy = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Looper m40455zyhKqkFVOX() {
        Looper looper;
        synchronized (this.f44198zyhKqkFVOX) {
            try {
                if (this.f44195EcrQTnpuWeUzy == null) {
                    boolean z = false;
                    if (this.f44196RSAaYb == 0 && this.f44197ixm == null) {
                        z = true;
                    }
                    zzgtj.m37382lCixm(z);
                    HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
                    this.f44197ixm = handlerThread;
                    handlerThread.start();
                    this.f44195EcrQTnpuWeUzy = this.f44197ixm.getLooper();
                }
                this.f44196RSAaYb++;
                looper = this.f44195EcrQTnpuWeUzy;
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }

    public zzmt(Looper looper) {
        this.f44198zyhKqkFVOX = new Object();
        this.f44195EcrQTnpuWeUzy = null;
        this.f44197ixm = null;
        this.f44196RSAaYb = 0;
    }
}
