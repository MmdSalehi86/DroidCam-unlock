package com.vungle.ads.internal.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Application.ActivityLifecycleCallbacks {
    public static final d f = new d();
    public volatile int b;
    public volatile boolean c;
    public volatile c d;
    public final AtomicBoolean a = new AtomicBoolean(false);
    public final CopyOnWriteArraySet e = new CopyOnWriteArraySet();

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        N.m18278jtfZsNJMlC(activity, "activity");
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((b) it.next()).a(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        N.m18278jtfZsNJMlC(activity, "activity");
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b(activity);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        N.m18278jtfZsNJMlC(activity, "activity");
        N.m18278jtfZsNJMlC(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        N.m18278jtfZsNJMlC(activity, "activity");
        this.b++;
        if (this.c || this.b != 1) {
            return;
        }
        this.c = true;
        c cVar = this.d;
        if (cVar != null) {
            Context context = (Context) cVar.b().get();
            if (context != null) {
                N.m18281oBRSAaY(context, "it");
                a.a(context, cVar.c(), cVar.d(), cVar.a());
            }
            this.d = null;
        }
        Iterator it = this.e.iterator();
        while (it.hasNext()) {
            ((b) it.next()).b();
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        N.m18278jtfZsNJMlC(activity, "activity");
        this.b--;
        if (this.c && this.b == 0) {
            this.c = false;
            Iterator it = this.e.iterator();
            while (it.hasNext()) {
                ((b) it.next()).a();
            }
        }
    }

    public static final boolean a(d dVar, Context context, Intent intent, Intent intent2, com.vungle.ads.internal.ui.m mVar) {
        dVar.getClass();
        try {
            if (intent != null) {
                context.startActivity(intent);
                if (mVar != null) {
                    mVar.a(true);
                }
            } else {
                if (intent2 == null) {
                    return false;
                }
                context.startActivity(intent2);
            }
        } catch (Exception e) {
            boolean z = u.a;
            t.b("ActivityManager", "Failed to start activity: " + e);
            if (intent != null && mVar != null) {
                try {
                    mVar.a(false);
                } catch (Exception unused) {
                    return false;
                }
            }
            if (intent != null && intent2 != null) {
                context.startActivity(intent2);
            }
            return false;
        }
        return true;
    }

    public static final void a(d dVar, Context context) {
        Object objM17575EcrQTnpuWeUzy;
        if (dVar.a.getAndSet(true)) {
            return;
        }
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            Context applicationContext = context.getApplicationContext();
            N.m18267RSAaYb(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(dVar);
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
        if (thM17583oBRSAaY != null) {
            boolean z = u.a;
            t.a("ActivityManager", "Error initializing ActivityManager", thM17583oBRSAaY);
            dVar.a.set(false);
        }
    }

    public static final boolean a(d dVar) {
        return !dVar.a.get() || dVar.c;
    }

    public static final void a(d dVar, b bVar) {
        dVar.e.add(bVar);
    }

    public final void a(b bVar) {
        N.m18278jtfZsNJMlC(bVar, "callback");
        this.e.remove(bVar);
    }
}
