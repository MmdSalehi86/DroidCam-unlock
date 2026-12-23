package com.inmobi.media;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.nc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2957nc implements InterfaceC2931mc {
    public final InterfaceC2931mc a;
    public final AtomicBoolean b;

    public C2957nc(InterfaceC2931mc interfaceC2931mc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2931mc, "mediaChangeReceiver");
        this.a = interfaceC2931mc;
        this.b = new AtomicBoolean(false);
    }

    @Override // com.inmobi.media.InterfaceC2931mc
    public final void a() {
        if (this.b.getAndSet(false)) {
            this.a.a();
        }
    }

    @Override // com.inmobi.media.InterfaceC2931mc
    public final void b() {
        if (this.b.getAndSet(true)) {
            return;
        }
        this.a.b();
    }
}
