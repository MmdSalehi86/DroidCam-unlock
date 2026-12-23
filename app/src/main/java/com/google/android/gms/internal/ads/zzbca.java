package com.google.android.gms.internal.ads;

import android.app.AppOpsManager$OnOpActiveChangedListener;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzbca implements AppOpsManager$OnOpActiveChangedListener {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzbcb f29072zyhKqkFVOX;

    public zzbca(zzbcb zzbcbVar) {
        Objects.requireNonNull(zzbcbVar);
        this.f29072zyhKqkFVOX = zzbcbVar;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        if (z) {
            zzbcb zzbcbVar = this.f29072zyhKqkFVOX;
            zzbcbVar.m30801oBRSAaY(System.currentTimeMillis());
            zzbcbVar.m30798puWeUzyhK(true);
            return;
        }
        zzbcb zzbcbVar2 = this.f29072zyhKqkFVOX;
        long jM30799jtfZsNJMlC = zzbcbVar2.m30799jtfZsNJMlC();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jM30799jtfZsNJMlC > 0 && jCurrentTimeMillis >= zzbcbVar2.m30799jtfZsNJMlC()) {
            zzbcbVar2.m30800qkFVOXoBRSAaY(jCurrentTimeMillis - zzbcbVar2.m30799jtfZsNJMlC());
        }
        zzbcbVar2.m30798puWeUzyhK(false);
    }
}
