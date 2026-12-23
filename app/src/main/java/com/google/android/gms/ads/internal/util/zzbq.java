package com.google.android.gms.ads.internal.util;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzgam;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbq {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public HandlerThread f24479zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Handler f24476EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f24478ixm = 0;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Object f24477RSAaYb = new Object();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Handler m27160EcrQTnpuWeUzy() {
        return this.f24476EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Looper m27161zyhKqkFVOX() {
        Looper looper;
        Object obj = this.f24477RSAaYb;
        synchronized (obj) {
            try {
                if (this.f24478ixm != 0) {
                    Preconditions.m28489zyhKq(this.f24479zyhKqkFVOX, "Invalid state: handlerThread should already been initialized.");
                } else if (this.f24479zyhKqkFVOX == null) {
                    zze.m27209YbLdHgwGPDjtfZsN("Starting the looper thread.");
                    HandlerThread handlerThread = new HandlerThread("LooperProvider");
                    this.f24479zyhKqkFVOX = handlerThread;
                    handlerThread.start();
                    this.f24476EcrQTnpuWeUzy = new zzgam(this.f24479zyhKqkFVOX.getLooper());
                    zze.m27209YbLdHgwGPDjtfZsN("Looper thread started.");
                } else {
                    zze.m27209YbLdHgwGPDjtfZsN("Resuming the looper thread");
                    obj.notifyAll();
                }
                this.f24478ixm++;
                looper = this.f24479zyhKqkFVOX.getLooper();
            } catch (Throwable th) {
                throw th;
            }
        }
        return looper;
    }
}
