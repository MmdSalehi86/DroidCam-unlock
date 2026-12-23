package com.vungle.ads.internal;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import androidx.core.view.ViewCompat;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.dev47apps.obsdroidcam.N;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class f1 {
    public final Map a;
    public final Handler b;
    public final Rect c;
    public final ViewTreeObserver.OnPreDrawListener d;
    public WeakReference e;
    public final e1 f;
    public boolean g;
    public boolean h;

    public f1(Context context, WeakHashMap weakHashMap, Handler handler) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(weakHashMap, "trackedViews");
        N.m18278jtfZsNJMlC(handler, "visibilityHandler");
        this.a = weakHashMap;
        this.b = handler;
        this.c = new Rect();
        this.f = new e1(this);
        this.d = new ViewTreeObserver.OnPreDrawListener() { // from class: com.dev47apps.obsdroidcam.Wv
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                return com.vungle.ads.internal.f1.a(this.f18125hKqkFVOX);
            }
        };
        this.e = new WeakReference(null);
        this.h = a(context, (View) null);
    }

    public static final boolean a(f1 f1Var, View view, int i) {
        f1Var.getClass();
        if (view != null && view.getVisibility() == 0 && view.getParent() != null) {
            ViewParent parent = view.getParent();
            while (parent instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if (viewGroup.getVisibility() != 0) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("ImpressionTracker", "Parent visibility is not visible: " + parent);
                    return false;
                }
                parent = viewGroup.getParent();
            }
            if (view.getGlobalVisibleRect(f1Var.c)) {
                long jHeight = ((long) f1Var.c.height()) * ((long) f1Var.c.width());
                long height = ((long) view.getHeight()) * ((long) view.getWidth());
                if (height > 0 && ((long) 100) * jHeight >= ((long) i) * height) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final void d(f1 f1Var) {
        if (f1Var.g) {
            return;
        }
        f1Var.g = true;
        f1Var.b.postDelayed(f1Var.f, 100L);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public f1(Context context) {
        this(context, new WeakHashMap(10), new Handler(Looper.getMainLooper()));
        N.m18278jtfZsNJMlC(context, "context");
    }

    public final boolean a(Context context, View view) {
        Window window;
        View decorView;
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.e.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            return true;
        }
        View viewFindViewById = null;
        if ((context instanceof Activity) && (window = ((Activity) context).getWindow()) != null && (decorView = window.getDecorView()) != null) {
            viewFindViewById = decorView.findViewById(R.id.content);
        }
        String str = DkmxfR.ycwnVSxYvT;
        if (viewFindViewById == null && view != null) {
            if (!ViewCompat.m4941xb13f1487(view)) {
                boolean z = com.vungle.ads.internal.util.u.a;
                N.m18281oBRSAaY("f1", str);
                com.vungle.ads.internal.util.t.c("f1", "Trying to call View#rootView() on an unattached View.");
            }
            View rootView = view.getRootView();
            if (rootView != null) {
                viewFindViewById = rootView.findViewById(R.id.content);
            }
            if (viewFindViewById == null) {
                viewFindViewById = rootView;
            }
        }
        if (viewFindViewById == null) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            N.m18281oBRSAaY("f1", str);
            com.vungle.ads.internal.util.t.a("f1", "Unable to set ViewTreeObserver due to no available root view.");
            return false;
        }
        ViewTreeObserver viewTreeObserver2 = viewFindViewById.getViewTreeObserver();
        if (!viewTreeObserver2.isAlive()) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            N.m18281oBRSAaY("f1", str);
            com.vungle.ads.internal.util.t.a("f1", "The root view tree observer was not alive");
            return false;
        }
        this.e = new WeakReference(viewTreeObserver2);
        viewTreeObserver2.addOnPreDrawListener(this.d);
        return true;
    }

    public final void a(View view, c1 c1Var) {
        N.m18278jtfZsNJMlC(view, "view");
        this.h = a(view.getContext(), view);
        d1 d1Var = (d1) this.a.get(view);
        if (d1Var == null) {
            d1Var = new d1();
            this.a.put(view, d1Var);
            if (!this.g) {
                this.g = true;
                this.b.postDelayed(this.f, 100L);
            }
        }
        d1Var.c();
        d1Var.a(c1Var);
    }

    public final void a(View view) {
        N.m18278jtfZsNJMlC(view, "view");
        this.a.remove(view);
    }

    public final void a() {
        this.a.clear();
        this.b.removeMessages(0);
        this.g = false;
        ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.e.get();
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this.d);
        }
        this.e.clear();
    }

    public static final boolean a(f1 f1Var) {
        N.m18278jtfZsNJMlC(f1Var, "this$0");
        if (!f1Var.g) {
            f1Var.g = true;
            f1Var.b.postDelayed(f1Var.f, 100L);
        }
        return true;
    }
}
