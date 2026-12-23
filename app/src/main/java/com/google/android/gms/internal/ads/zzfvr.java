package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzfvr extends BroadcastReceiver {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzfvs f40115zyhKqkFVOX;

    public zzfvr(zzfvs zzfvsVar) {
        Objects.requireNonNull(zzfvsVar);
        this.f40115zyhKqkFVOX = zzfvsVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent.getAction().equals("android.intent.action.SCREEN_OFF")) {
            zzfvs zzfvsVar = this.f40115zyhKqkFVOX;
            zzfvsVar.m36397RSAaYb(true, zzfvsVar.m36399jtfZsNJMlC());
            zzfvsVar.m36400oBRSAaY(true);
        } else if (intent.getAction().equals("android.intent.action.SCREEN_ON")) {
            zzfvs zzfvsVar2 = this.f40115zyhKqkFVOX;
            zzfvsVar2.m36397RSAaYb(false, zzfvsVar2.m36399jtfZsNJMlC());
            zzfvsVar2.m36400oBRSAaY(false);
        }
    }
}
