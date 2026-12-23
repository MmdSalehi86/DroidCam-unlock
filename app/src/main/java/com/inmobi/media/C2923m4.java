package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.Config;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: renamed from: com.inmobi.media.m4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2923m4 implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ C3027q4 a;

    public C2923m4(C3027q4 c3027q4) {
        this.a = c3027q4;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    public final Object emit(Object obj, vIEcrQTn viecrqtn) {
        Config config = (Config) obj;
        this.a.a.b.put(config.getType(), config);
        C3027q4 c3027q4 = this.a;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) c3027q4.a.c.get(config.getType());
        if (concurrentLinkedQueue != null) {
            Iterator it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                A4 a4 = (A4) ((WeakReference) it.next()).get();
                if (a4 != null) {
                    a4.a(config);
                }
            }
        }
        c3027q4.a.c.remove(config.getType());
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
