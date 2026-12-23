package com.vungle.ads.internal.platform;

import com.dev47apps.obsdroidcam.AbstractC1004o2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends AbstractC1004o2 implements InterfaceC1907DjtfZs {
    public static final d a = new d();

    public d() {
        super(1);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        N.m18278jtfZsNJMlC(th, "it");
        return th.getCause();
    }
}
