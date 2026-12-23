package com.google.android.gms.internal.base;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class zau extends Handler {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Looper f45376zyhKqkFVOX;

    public zau() {
        this.f45376zyhKqkFVOX = Looper.getMainLooper();
    }

    public zau(Looper looper) {
        super(looper);
        this.f45376zyhKqkFVOX = Looper.getMainLooper();
    }

    public zau(Looper looper, Handler.Callback callback) {
        super(looper, callback);
        this.f45376zyhKqkFVOX = Looper.getMainLooper();
    }
}
