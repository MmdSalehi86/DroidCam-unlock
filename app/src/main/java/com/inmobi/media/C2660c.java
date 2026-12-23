package com.inmobi.media;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2290oBRSAaYb;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.C2660c;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2660c extends B5 {
    public final long b;
    public final gwGPDjtfZ c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;
    public final Handler f;
    public InterfaceC2206gwGPDjtfZsNJM g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2660c(long j, final C5 c5) {
        super(c5);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c5, "listener");
        this.b = j;
        this.c = new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ju
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return C2660c.a(this.f19315hKqkFVOX, c5);
            }
        };
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
        this.f = new Handler(Looper.getMainLooper());
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2660c c2660c, A5 a5) {
        if (c2660c.d.get()) {
            if (c2660c.f.hasMessages(2023)) {
                c2660c.f.removeMessages(2023);
                if (!Debug.isDebuggerConnected() && !Debug.waitingForDebugger() && c2660c.e.get()) {
                    StackTraceElement[] stackTrace = Looper.getMainLooper().getThread().getStackTrace();
                    com.dev47apps.obsdroidcam.N.m18273ixm(stackTrace);
                    ((C5) a5).a(new C3202wo(stackTrace));
                }
            }
            c2660c.e.getAndSet(true);
            c2660c.f.sendEmptyMessage(2023);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.B5
    public final void b() {
        if (this.d.getAndSet(false)) {
            this.d.set(false);
            this.e.set(false);
            N3.a(this.g);
        }
    }

    @Override // com.inmobi.media.B5
    public final void a() {
        if (this.d.getAndSet(true)) {
            return;
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("ANRWatchDog", "name");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new M9("ANRWatchDog", false));
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(AbstractC2290oBRSAaYb.m25459EcrQTnpuWeUzy(executorServiceNewSingleThreadExecutor));
        this.g = interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX;
        if (interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX != null) {
            N3.a(interfaceC2206gwGPDjtfZsNJMM25059zyhKqkFVOX, 0L, this.b, new C2634b(this.c));
        }
    }
}
