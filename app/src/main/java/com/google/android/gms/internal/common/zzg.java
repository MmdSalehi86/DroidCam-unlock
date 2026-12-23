package com.google.android.gms.internal.common;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class zzg extends Handler {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Looper f45397zyhKqkFVOX;

    public zzg() {
        this.f45397zyhKqkFVOX = Looper.getMainLooper();
    }

    public zzg(Looper looper) {
        super(looper);
        this.f45397zyhKqkFVOX = Looper.getMainLooper();
    }

    public zzg(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f45397zyhKqkFVOX = Looper.getMainLooper();
    }
}
