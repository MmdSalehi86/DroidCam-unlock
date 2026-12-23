package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import com.inmobi.media.ads.network.common.model.ContextData;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class L4 {
    public final ContextData a;
    public final long b;
    public final String c = L4.class.getSimpleName();
    public final T4 d = new T4();
    public long e = -1;
    public final AtomicBoolean f = new AtomicBoolean();
    public final AtomicBoolean g = new AtomicBoolean();

    public L4(ContextData contextData, long j) {
        this.a = contextData;
        this.b = j;
    }

    public final void a() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, UnvuQm.hdtNwt);
        ContextData contextData = this.a;
        if (contextData != null) {
            S4.a.a(contextData.getEnabled());
        }
        if (S4.e() && !this.f.getAndSet(true)) {
            this.e = System.currentTimeMillis();
            c();
            d();
            i();
            e();
            a(this.e / ((long) 1000));
        }
    }

    public final void b() {
        if (!S4.e()) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
            return;
        }
        if (!this.f.get()) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
            return;
        }
        a((int) (System.currentTimeMillis() - this.e));
        if (this.g.getAndSet(true)) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
            return;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
        Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.l2
            @Override // java.lang.Runnable
            public final void run() {
                com.inmobi.media.L4.a(this.f19387hKqkFVOX);
            }
        };
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
        AbstractC2757fj.g.submit(runnable);
    }

    public final void c() {
        ContextData contextData;
        String advertisedContent;
        if (this.g.get() || (contextData = this.a) == null || (advertisedContent = contextData.getAdvertisedContent()) == null) {
            return;
        }
        T4 t4 = this.d;
        t4.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(advertisedContent, "<set-?>");
        t4.a = advertisedContent;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
    }

    public final void d() {
        ContextData contextData;
        Long bidderId;
        if (this.g.get() || (contextData = this.a) == null || (bidderId = contextData.getBidderId()) == null) {
            return;
        }
        this.d.b = bidderId.longValue();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
    }

    public final void e() {
        ContextData contextData;
        if (this.g.get() || (contextData = this.a) == null) {
            return;
        }
        this.d.f = contextData.getCasAdTypeId();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
    }

    public final void f() {
        if (this.g.get()) {
            return;
        }
        this.d.g = 1;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
    }

    public final void g() {
        if (this.g.get()) {
            return;
        }
        this.d.i = 1;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
    }

    public final void h() {
        if (this.g.get()) {
            return;
        }
        this.d.h = 1;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
    }

    public final void i() {
        if (this.g.get()) {
            return;
        }
        this.d.e = this.b;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
    }

    public final void a(long j) {
        if (this.g.get()) {
            return;
        }
        this.d.c = j;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
    }

    public final void a(int i) {
        if (this.g.get()) {
            return;
        }
        this.d.d = i;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.c, "TAG");
    }

    public static final void a(L4 l4) {
        S4 s4 = S4.a;
        T4 t4 = l4.d;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t4, "contextualDataModel");
        synchronized (s4) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long expiryTime = jCurrentTimeMillis - ((long) (S4.c().getContextualData().getExpiryTime() * 1000));
            S4.a(expiryTime, S4.c().getContextualData().getMaxAdRecords() - 1);
            String string = U4.a(t4, S4.c().getContextualData().getSkipFields()).toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
            C2718e6 c2718e6 = new C2718e6(AbstractC2744f6.a(string, S4.e), jCurrentTimeMillis);
            S4.c.add(c2718e6);
            Object objClone = S4.c.clone();
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
            S4.d = (LinkedList) objClone;
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new Q4(c2718e6, expiryTime, null), 1, null);
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
    }
}
