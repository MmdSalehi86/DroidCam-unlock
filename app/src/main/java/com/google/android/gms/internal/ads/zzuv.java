package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzuv extends Handler {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzux f44800zyhKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzuv(zzux zzuxVar, Looper looper) {
        super(looper);
        Objects.requireNonNull(zzuxVar);
        this.f44800zyhKqkFVOX = zzuxVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        this.f44800zyhKqkFVOX.m41056puWeUzyhK(message);
    }
}
