package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgqb implements AppOpsManager$OnOpActiveChangedListener {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzgqd f41586zyhKqkFVOX;

    public zzgqb(zzgqd zzgqdVar) {
        Objects.requireNonNull(zzgqdVar);
        this.f41586zyhKqkFVOX = zzgqdVar;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        zzgqd zzgqdVar = this.f41586zyhKqkFVOX;
        synchronized (zzgqdVar) {
            try {
                if (z) {
                    zzgqdVar.m37246qkFVOXoBRSAaY(System.currentTimeMillis());
                    zzgqdVar.m37242fZsNJMl(true);
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (zzgqdVar.m37244puWeUzyhK() > 0 && jCurrentTimeMillis >= zzgqdVar.m37244puWeUzyhK()) {
                        zzgqdVar.m37243lCixm(jCurrentTimeMillis - zzgqdVar.m37244puWeUzyhK());
                    }
                    zzgqdVar.m37242fZsNJMl(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
