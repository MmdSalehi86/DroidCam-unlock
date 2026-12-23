package com.inmobi.media;

import android.os.Handler;
import android.view.View;
import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.AbstractC3098so;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.so, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3098so {
    public final WeakHashMap a;
    public final Handler b;
    public final byte c;
    public final InterfaceC3213x9 d;
    public long f;
    public InterfaceC3021po h;
    public boolean k;
    public final ArrayList e = new ArrayList(50);
    public final AtomicBoolean g = new AtomicBoolean(true);
    public final InterfaceC1049p2 i = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.IB
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3098so.a(this.f17012hKqkFVOX);
        }
    });
    public final InterfaceC1049p2 j = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.JB
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3098so.b(this.f17104hKqkFVOX);
        }
    });

    public AbstractC3098so(WeakHashMap weakHashMap, Handler handler, byte b, InterfaceC3213x9 interfaceC3213x9) {
        this.a = weakHashMap;
        this.b = handler;
        this.c = b;
        this.d = interfaceC3213x9;
    }

    public static final RunnableC2995oo a(AbstractC3098so abstractC3098so) {
        return new RunnableC2995oo(abstractC3098so, abstractC3098so.g);
    }

    public static final Runnable b(final AbstractC3098so abstractC3098so) {
        return new Runnable() { // from class: com.dev47apps.obsdroidcam.KB
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC3098so.c(this.f17156hKqkFVOX);
            }
        };
    }

    public static final void c(AbstractC3098so abstractC3098so) {
        abstractC3098so.b.post((RunnableC2995oo) abstractC3098so.i.getValue());
    }

    public abstract int c();

    public abstract void d();

    public final void e() {
        InterfaceC3213x9 interfaceC3213x9 = this.d;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("VisibilityTracker", "pause " + this);
        }
        ((RunnableC2995oo) this.i.getValue()).run();
        this.b.removeCallbacksAndMessages(null);
        this.k = false;
        this.g.set(true);
    }

    public final void f() {
        InterfaceC3213x9 interfaceC3213x9 = this.d;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("VisibilityTracker", "resume " + this);
        }
        this.g.set(false);
        if (this.k || this.g.get()) {
            return;
        }
        this.k = true;
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.d, null, null, new C3072ro(this, null), 3, null);
    }

    public final void a(View view, View view2, View view3, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "rootView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view2, "view");
        InterfaceC3213x9 interfaceC3213x9 = this.d;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("VisibilityTracker", "add view to tracker - minPercent - " + i + "  " + this);
        }
        C3047qo c3047qo = (C3047qo) this.a.get(view2);
        if (c3047qo == null) {
            c3047qo = new C3047qo();
            this.a.put(view2, c3047qo);
            this.f++;
        }
        c3047qo.a = i;
        long j = this.f;
        c3047qo.b = j;
        c3047qo.c = view;
        long j2 = 50;
        if (j % j2 == 0) {
            long j3 = j - j2;
            for (Map.Entry entry : this.a.entrySet()) {
                View view4 = (View) entry.getKey();
                if (((C3047qo) entry.getValue()).b < j3) {
                    this.e.add(view4);
                }
            }
            Iterator it = this.e.iterator();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(it, SpZuYIVeht.oopuPPOYtbn);
            while (it.hasNext()) {
                a((View) it.next());
            }
            this.e.clear();
        }
        if (this.a.size() == 1) {
            f();
        }
    }

    public final void b() {
        InterfaceC3213x9 interfaceC3213x9 = this.d;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("VisibilityTracker", "destroy " + this);
        }
        a();
        this.h = null;
        this.g.set(true);
    }

    public final void a(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        InterfaceC3213x9 interfaceC3213x9 = this.d;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("VisibilityTracker", "removed view from tracker " + this);
        }
        if (((C3047qo) this.a.remove(view)) != null) {
            this.f--;
            if (this.a.isEmpty()) {
                e();
            }
        }
    }

    public final void a() {
        InterfaceC3213x9 interfaceC3213x9 = this.d;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("VisibilityTracker", "clear " + this);
        }
        this.a.clear();
        this.b.removeMessages(0);
        this.k = false;
    }
}
