package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzql extends BroadcastReceiver {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzqn f44400zyhKqkFVOX;

    public /* synthetic */ zzql(zzqn zzqnVar, byte[] bArr) {
        Objects.requireNonNull(zzqnVar);
        this.f44400zyhKqkFVOX = zzqnVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (isInitialStickyBroadcast()) {
            return;
        }
        zzqn zzqnVar = this.f44400zyhKqkFVOX;
        zzqnVar.m40653puWeUzyhK(zzqh.m40634EcrQTnpuWeUzy(context, intent, zzqnVar.m40646DjtfZs(), zzqnVar.m40648fZsNJMl(), zzqnVar.m40658qkFVOXoBRSAaY()));
    }
}
