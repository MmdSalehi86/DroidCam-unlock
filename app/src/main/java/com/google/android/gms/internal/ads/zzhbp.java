package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzhbp extends zzhbo {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 f42073lCixm;

    public zzhbp(InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        interfaceFutureC0647g3.getClass();
        this.f42073lCixm = interfaceFutureC0647g3;
    }

    @Override // com.google.android.gms.internal.ads.zzhap, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        return this.f42073lCixm.cancel(z);
    }

    @Override // com.google.android.gms.internal.ads.zzhap, java.util.concurrent.Future
    public final Object get() {
        return this.f42073lCixm.get();
    }

    @Override // com.google.android.gms.internal.ads.zzhap, java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.f42073lCixm.isCancelled();
    }

    @Override // com.google.android.gms.internal.ads.zzhap, java.util.concurrent.Future
    public final boolean isDone() {
        return this.f42073lCixm.isDone();
    }

    @Override // com.google.android.gms.internal.ads.zzhap
    public final String toString() {
        return this.f42073lCixm.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzhap, com.dev47apps.obsdroidcam.InterfaceFutureC0647g3
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo2251qkFVOXoB(Runnable runnable, Executor executor) {
        this.f42073lCixm.mo2251qkFVOXoB(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzhap, java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        return this.f42073lCixm.get(j, timeUnit);
    }
}
