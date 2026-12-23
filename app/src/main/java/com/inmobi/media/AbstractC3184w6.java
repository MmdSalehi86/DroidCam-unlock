package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.AbstractC3184w6;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: renamed from: com.inmobi.media.w6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3184w6 {
    public static final InterfaceC1049p2 a = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.gD
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3184w6.a();
        }
    });
    public static final InterfaceC1049p2 b = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.hD
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3184w6.c();
        }
    });
    public static final InterfaceC1049p2 c = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.iD
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3184w6.e();
        }
    });
    public static final InterfaceC1049p2 d = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.jD
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3184w6.b();
        }
    });
    public static final InterfaceC1049p2 e = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.kD
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3184w6.d();
        }
    });
    public static final InterfaceC1049p2 f = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.lD
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3184w6.f();
        }
    });

    public static final ExecutorService a() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ExecutorProvider.IO", "name");
        return Executors.newCachedThreadPool(new M9("ExecutorProvider.IO", false));
    }

    public static final ExecutorService b() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ExecutorProvider.high", "name");
        return Executors.newCachedThreadPool(new M9("ExecutorProvider.high", false));
    }

    public static final ExecutorService c() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ExecutorProvider.highIO", "name");
        return Executors.newCachedThreadPool(new M9("ExecutorProvider.highIO", false));
    }

    public static final ExecutorC2853jc d() {
        return new ExecutorC2853jc();
    }

    public static final ExecutorService e() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ExecutorProvider.normal", "name");
        return Executors.newCachedThreadPool(new M9("ExecutorProvider.normal", false));
    }

    public static final ExecutorService f() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ExecutorProvider.single", "name");
        return Executors.newSingleThreadExecutor(new M9("ExecutorProvider.single", false));
    }
}
