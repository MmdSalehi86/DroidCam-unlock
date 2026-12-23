package com.vungle.ads.internal.session;

import android.content.Context;
import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.U1;
import com.dev47apps.obsdroidcam.Z0;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.internal.executor.d;
import com.vungle.ads.internal.model.r3;
import com.vungle.ads.internal.util.PathProvider;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import com.vungle.ads.internal.util.m;
import com.vungle.ads.internal.util.n;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final A0 f = Z0.m19447EcrQTnpuWeUzy(null, a.a, 1, null);
    public final String a;
    public final com.vungle.ads.internal.executor.a b;
    public File c;
    public final CopyOnWriteArrayList d;
    public boolean e;

    public b(Context context, String str, com.vungle.ads.internal.executor.a aVar, PathProvider pathProvider) {
        Object objM17575EcrQTnpuWeUzy;
        boolean zM17579puWeUzyhK;
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(str, "sessionId");
        N.m18278jtfZsNJMlC(aVar, "executors");
        N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
        this.a = str;
        this.b = aVar;
        this.c = pathProvider.b();
        this.d = new CopyOnWriteArrayList();
        if (this.c.exists()) {
            zM17579puWeUzyhK = true;
        } else {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Boolean.valueOf(this.c.createNewFile()));
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
            }
            Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
            if (thM17583oBRSAaY != null) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Fail to create unclosed ad file: ");
                sbA.append(thM17583oBRSAaY.getMessage());
                t.b("UnclosedAdDetector", sbA.toString());
            }
            zM17579puWeUzyhK = C0227Gf.m17579puWeUzyhK(objM17575EcrQTnpuWeUzy);
        }
        this.e = zM17579puWeUzyhK;
    }

    public final void a(r3 r3Var) {
        N.m18278jtfZsNJMlC(r3Var, "ad");
        if (this.e) {
            r3Var.a(this.a);
            this.d.add(r3Var);
            a(this.d);
        }
    }

    public final void b(r3 r3Var) {
        N.m18278jtfZsNJMlC(r3Var, "ad");
        if (this.e && this.d.contains(r3Var)) {
            this.d.remove(r3Var);
            a(this.d);
        }
    }

    public final List a() {
        if (!this.e) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        return (List) new com.vungle.ads.internal.executor.b(((d) this.b).c().submit(new Callable() { // from class: com.dev47apps.obsdroidcam.Dt
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return com.vungle.ads.internal.session.b.a(this.f16740zyhKqkFVOX);
            }
        })).get(1000L, TimeUnit.MILLISECONDS);
    }

    public final ArrayList b() {
        ArrayList arrayList = new ArrayList();
        if (!this.e) {
            return arrayList;
        }
        List listA = a();
        if (listA != null) {
            arrayList.addAll(listA);
        }
        ((d) this.b).a.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.Pt
            @Override // java.lang.Runnable
            public final void run() {
                com.vungle.ads.internal.session.b.b(this.f17563hKqkFVOX);
            }
        });
        return arrayList;
    }

    public static final void b(b bVar) {
        N.m18278jtfZsNJMlC(bVar, "this$0");
        try {
            n.b(bVar.c);
        } catch (Exception e) {
            boolean z = u.a;
            StringBuilder sbA = l.a("Fail to delete file ");
            sbA.append(e.getMessage());
            t.b("UnclosedAdDetector", sbA.toString());
        }
    }

    public static final List a(b bVar) {
        N.m18278jtfZsNJMlC(bVar, "this$0");
        try {
            m mVar = n.a;
            String strD = n.d(bVar.c);
            if (strD != null && strD.length() != 0) {
                A0 a0 = f;
                S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19662YbLdHgwGPDjtfZsN(List.class, U1.f17840ixm.m18928zyhKqkFVOX(AbstractC0399af.m19657fZsNJMl(r3.class))));
                N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                return (List) a0.mo16914ixm(s1M18910EcrQTnpuWeUzy, strD);
            }
            return new ArrayList();
        } catch (Exception e) {
            boolean z = u.a;
            StringBuilder sbA = l.a("Fail to read unclosed ad file ");
            sbA.append(e.getMessage());
            t.b(Rmgpdv.fEIgroieA, sbA.toString());
            return new ArrayList();
        }
    }

    public final void a(CopyOnWriteArrayList copyOnWriteArrayList) {
        if (this.e) {
            try {
                A0 a0 = f;
                S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19662YbLdHgwGPDjtfZsN(List.class, U1.f17840ixm.m18928zyhKqkFVOX(AbstractC0399af.m19657fZsNJMl(r3.class))));
                N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                final String strMo16912EcrQTnpuWeUzy = a0.mo16912EcrQTnpuWeUzy(s1M18910EcrQTnpuWeUzy, copyOnWriteArrayList);
                ((d) this.b).c().execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.At
                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, InvocationTargetException {
                        com.vungle.ads.internal.session.b.a(this.f16511hKqkFVOX, strMo16912EcrQTnpuWeUzy);
                    }
                });
            } catch (Throwable th) {
                boolean z = u.a;
                StringBuilder sbA = l.a("Fail to write unclosed ad file ");
                sbA.append(th.getMessage());
                t.b("UnclosedAdDetector", sbA.toString());
            }
        }
    }

    public static final void a(b bVar, String str) throws IllegalAccessException, InvocationTargetException {
        N.m18278jtfZsNJMlC(bVar, "this$0");
        N.m18278jtfZsNJMlC(str, "$jsonContent");
        m mVar = n.a;
        n.a(bVar.c, str);
    }
}
