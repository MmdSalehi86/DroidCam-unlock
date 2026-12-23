package com.dev47apps.obsdroidcam;

import android.os.Binder;
import com.google.android.gms.internal.measurement.zzjt;

/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class MG {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Object m18127zyhKqkFVOX(zzjt zzjtVar) {
        try {
            return zzjtVar.mo43189zyhKqkFVOX();
        } catch (SecurityException unused) {
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                return zzjtVar.mo43189zyhKqkFVOX();
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }
}
