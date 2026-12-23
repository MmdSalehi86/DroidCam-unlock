package com.google.android.gms.ads.internal.util;

import android.os.Looper;
import android.os.Message;
import com.google.android.gms.internal.ads.zzgam;

/* JADX INFO: loaded from: classes2.dex */
public final class zzf extends zzgam {
    public zzf(Looper looper) {
        super(looper);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            super.handleMessage(message);
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdMobHandler.handleMessage");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgam
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo27210zyhKqkFVOX(Message message) {
        try {
            super.mo27210zyhKqkFVOX(message);
        } catch (Throwable th) {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            zzs.m27273EcrQTnpuWeU(com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32272DjtfZsNJMl(), th);
            throw th;
        }
    }
}
