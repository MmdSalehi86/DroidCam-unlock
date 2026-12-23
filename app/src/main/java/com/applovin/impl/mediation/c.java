package com.applovin.impl.mediation;

import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.applovin.impl.e3;
import com.applovin.impl.i0;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.p;

/* JADX INFO: loaded from: classes.dex */
public class c {
    private final l a;
    private final p b;
    private final a c;
    private i0 d;

    public interface a {
        void a(e3 e3Var);
    }

    public c(l lVar, a aVar) {
        this.a = lVar;
        this.b = lVar.Q();
        this.c = aVar;
    }

    public void a(final e3 e3Var, long j) {
        if (p.a()) {
            this.b.a("AdHiddenCallbackTimeoutManager", "Scheduling in " + j + xcsxTCsNzokgj.aMp);
        }
        this.d = i0.a(j, this.a, new Runnable() { // from class: com.dev47apps.obsdroidcam.mu
            @Override // java.lang.Runnable
            public final void run() {
                this.f19565hKqkFVOX.a(e3Var);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(e3 e3Var) {
        if (p.a()) {
            this.b.a("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.c.a(e3Var);
    }

    public void a() {
        if (p.a()) {
            this.b.a("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        i0 i0Var = this.d;
        if (i0Var != null) {
            i0Var.a();
            this.d = null;
        }
    }
}
