package com.vungle.ads.internal.executor;

import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.aYbLdHgwGPD;
import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import com.iab.omid.library.vungle.internal.l;
import com.inmobi.ads.core.JI.hMPwF;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends ThreadPoolExecutor implements AutoCloseable {
    public static final /* synthetic */ int b = 0;
    public final c a;

    static {
        new g();
    }

    public j(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, c cVar) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) blockingQueue, cVar);
        this.a = cVar;
        allowCoreThreadTimeOut(true);
    }

    public static final void c(j jVar) {
        N.m18278jtfZsNJMlC(jVar, "this$0");
        StringBuilder sbA = l.a("submit error with result in ");
        sbA.append(jVar.a());
        new OutOfMemory(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    public final String a() {
        String str;
        c cVar = this.a;
        return (cVar == null || (str = cVar.a) == null) ? "VungleThreadPoolExecutor" : str;
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        aYbLdHgwGPD.m22797zyhKqkFVOX(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        N.m18278jtfZsNJMlC(runnable, "command");
        try {
            super.execute(g.a(runnable, new Runnable() { // from class: com.dev47apps.obsdroidcam.Ax
                @Override // java.lang.Runnable
                public final void run() {
                    com.vungle.ads.internal.executor.j.a(this.f16513hKqkFVOX);
                }
            }));
        } catch (Exception e) {
            boolean z = u.a;
            t.a("VungleThreadPool", "execute exception", e);
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("execute error in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        N.m18278jtfZsNJMlC(runnable, "task");
        try {
            Future<?> futureSubmit = super.submit(g.a(runnable, new Runnable() { // from class: com.dev47apps.obsdroidcam.Bx
                @Override // java.lang.Runnable
                public final void run() {
                    com.vungle.ads.internal.executor.j.b(this.f16588hKqkFVOX);
                }
            }));
            N.m18281oBRSAaY(futureSubmit, "{\n            super.subm…\n            })\n        }");
            return futureSubmit;
        } catch (Exception e) {
            boolean z = u.a;
            t.a("VungleThreadPool", "submit exception", e);
            return new b(null);
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("submit error in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
            return new b(null);
        }
    }

    public static final void b(j jVar) {
        N.m18278jtfZsNJMlC(jVar, GbCuehJmsKna.CsqUm);
        StringBuilder sbA = l.a("submit error in ");
        sbA.append(jVar.a());
        new OutOfMemory(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    public static final void a(j jVar) {
        N.m18278jtfZsNJMlC(jVar, "this$0");
        StringBuilder sbA = l.a("execute error in ");
        sbA.append(jVar.a());
        new OutOfMemory(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    public final void a(Runnable runnable, Runnable runnable2) {
        N.m18278jtfZsNJMlC(runnable, "command");
        N.m18278jtfZsNJMlC(runnable2, hMPwF.lGpFNdVbFuCHoTy);
        try {
            super.execute(g.a(runnable, runnable2));
        } catch (Exception e) {
            boolean z = u.a;
            t.a("VungleThreadPool", "execute exception with fail", e);
            runnable2.run();
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("execute error with fail in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
            runnable2.run();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        N.m18278jtfZsNJMlC(runnable, "task");
        try {
            Future futureSubmit = super.submit(g.a(runnable, new Runnable() { // from class: com.dev47apps.obsdroidcam.xx
                @Override // java.lang.Runnable
                public final void run() {
                    com.vungle.ads.internal.executor.j.c(this.f20318hKqkFVOX);
                }
            }), obj);
            N.m18281oBRSAaY(futureSubmit, "{\n            super.subm…     }, result)\n        }");
            return futureSubmit;
        } catch (Exception e) {
            boolean z = u.a;
            t.a("VungleThreadPool", "submit exception with result", e);
            return new b(null);
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("submit error with result in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
            return new b(null);
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        N.m18278jtfZsNJMlC(callable, "task");
        try {
            Future futureSubmit = super.submit(g.b(callable, new i(this)));
            N.m18281oBRSAaY(futureSubmit, "override fun <T> submit(…Future<T>\n        }\n    }");
            return futureSubmit;
        } catch (Exception e) {
            boolean z = u.a;
            t.b("VungleThreadPool", "submit exception callable: " + e);
            return new b(null);
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("submit error callable in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
            return new b(null);
        }
    }
}
