package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbzv implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzbzy f31139EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ Thread.UncaughtExceptionHandler f31140zyhKqkFVOX;

    public zzbzv(zzbzy zzbzyVar, Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        this.f31140zyhKqkFVOX = uncaughtExceptionHandler;
        Objects.requireNonNull(zzbzyVar);
        this.f31139EcrQTnpuWeUzy = zzbzyVar;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        try {
            try {
                this.f31139EcrQTnpuWeUzy.m32035lCixm(thread, th);
            } finally {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f31140zyhKqkFVOX;
                if (uncaughtExceptionHandler != null) {
                    uncaughtExceptionHandler.uncaughtException(thread, th);
                }
            }
        } catch (Throwable unused) {
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("AdMob exception reporter failed reporting the exception.");
        }
        if (this.f31140zyhKqkFVOX != null) {
        }
    }
}
