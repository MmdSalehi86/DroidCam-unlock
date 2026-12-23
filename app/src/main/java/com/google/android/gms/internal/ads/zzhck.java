package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
final class zzhck extends zzhbr implements zzhcf {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ScheduledFuture f42092EcrQTnpuWeUz;

    public zzhck(InterfaceFutureC0647g3 interfaceFutureC0647g3, ScheduledFuture scheduledFuture) {
        super(interfaceFutureC0647g3);
        this.f42092EcrQTnpuWeUz = scheduledFuture;
    }

    @Override // com.google.android.gms.internal.ads.zzhbq, java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        boolean zCancel = mo37792zyhKqkFVOX().cancel(z);
        if (zCancel) {
            this.f42092EcrQTnpuWeUz.cancel(z);
        }
        return zCancel;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Delayed delayed) {
        return this.f42092EcrQTnpuWeUz.compareTo(delayed);
    }

    @Override // java.util.concurrent.Delayed
    public final long getDelay(TimeUnit timeUnit) {
        return this.f42092EcrQTnpuWeUz.getDelay(timeUnit);
    }
}
