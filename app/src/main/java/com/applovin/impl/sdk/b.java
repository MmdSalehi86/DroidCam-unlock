package com.applovin.impl.sdk;

import com.applovin.impl.j7;
import com.applovin.impl.u1;
import com.applovin.impl.z4;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private final l a;
    private final WeakReference b;
    private final WeakReference c;
    private j7 d;

    private b(u1 u1Var, a.InterfaceC0029a interfaceC0029a, l lVar) {
        this.b = new WeakReference(u1Var);
        this.c = new WeakReference(interfaceC0029a);
        this.a = lVar;
    }

    public static b a(u1 u1Var, a.InterfaceC0029a interfaceC0029a, l lVar) {
        b bVar = new b(u1Var, interfaceC0029a, lVar);
        bVar.a(u1Var.getTimeToLiveMillis());
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c() {
        d();
        this.a.f().a(this);
    }

    public u1 b() {
        return (u1) this.b.get();
    }

    public void d() {
        a();
        u1 u1VarB = b();
        if (u1VarB == null) {
            return;
        }
        u1VarB.setExpired();
        a.InterfaceC0029a interfaceC0029a = (a.InterfaceC0029a) this.c.get();
        if (interfaceC0029a == null) {
            return;
        }
        interfaceC0029a.onAdExpired(u1VarB);
    }

    public void a(long j) {
        a();
        if (((Boolean) this.a.a(z4.f1)).booleanValue() || !this.a.o0().isApplicationPaused()) {
            this.d = j7.a(j, this.a, new Runnable() { // from class: com.dev47apps.obsdroidcam.wt
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20250hKqkFVOX.c();
                }
            });
        }
    }

    public void a() {
        j7 j7Var = this.d;
        if (j7Var != null) {
            j7Var.a();
            this.d = null;
        }
    }
}
