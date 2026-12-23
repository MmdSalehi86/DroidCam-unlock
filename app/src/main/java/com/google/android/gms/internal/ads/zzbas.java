package com.google.android.gms.internal.ads;

import android.content.Context;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbas {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 f28971zyhKqkFVOX;

    public zzbas(final Context context, Executor executor) {
        this.f28971zyhKqkFVOX = zzhbw.m37797RSAaYb(new Callable(this) { // from class: com.google.android.gms.internal.ads.zzbar
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                Context context2 = context;
                try {
                    return zzfxn.m36518zyhKqkFVOX(context2, context2.getPackageName(), Integer.toString(context2.getPackageManager().getPackageInfo(context2.getPackageName(), 0).versionCode));
                } catch (Throwable unused) {
                    return null;
                }
            }
        }, executor);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m30689zyhKqkFVOX() {
        return this.f28971zyhKqkFVOX;
    }
}
