package com.inmobi.media;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RegionIterator;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.vvWU.tyUi;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class U {
    public final GestureDetectorOnGestureListenerC3222xi a;
    public final Set b;
    public final long c;
    public final N d;
    public final InterfaceC3213x9 e;
    public final Context f;
    public L g;
    public M6 h;
    public final InterfaceC2206gwGPDjtfZsNJM i;
    public final AtomicBoolean j;
    public InterfaceC0912m0 k;
    public Wo l;
    public final O m;
    public volatile boolean n;
    public final T o;

    public U(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Set set, long j, N n, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "adView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(set, "friendlyViews");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n, "listener");
        this.a = gestureDetectorOnGestureListenerC3222xi;
        this.b = set;
        this.c = j;
        this.d = n;
        this.e = interfaceC3213x9;
        this.f = gestureDetectorOnGestureListenerC3222xi.getContext();
        this.i = L9.d;
        this.j = new AtomicBoolean(false);
        this.m = new O(this);
        this.o = new T(this);
    }

    public static final M a(U u) {
        C0239Ib c0239Ib;
        RectF rectF;
        RectF rectF2;
        RectF rectF3;
        RectF rectF4;
        int i = 0;
        u.getClass();
        Rect rect = new Rect();
        if (u.a.getRootView() == null || u.a.getVisibility() != 0 || !u.a.hasWindowFocus() || !u.n || !u.a.getGlobalVisibleRect(rect)) {
            return null;
        }
        Context context = u.f;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "<this>");
        try {
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            c0239Ib = new C0239Ib(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        } catch (Exception unused) {
            c0239Ib = new C0239Ib(0, 0);
        }
        int iIntValue = ((Number) c0239Ib.m17687zyhKqkFVOX()).intValue();
        int iIntValue2 = ((Number) c0239Ib.m17684EcrQTnpuWeUzy()).intValue();
        Rect rect2 = new Rect();
        if (!u.a.getLocalVisibleRect(rect2) || rect2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        View rootView = u.a.getRootView();
        Set set = u.b;
        if (rootView instanceof ViewGroup) {
            ArrayList arrayList2 = new ArrayList();
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.push(rootView);
            boolean z = false;
            while (!arrayDeque.isEmpty()) {
                View view = (View) arrayDeque.pop();
                if (view.getVisibility() == 0) {
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(view, u.a)) {
                        z = true;
                    } else if (!set.contains(view)) {
                        Rect rect3 = new Rect();
                        if (view.getLocalVisibleRect(rect3) && !rect3.isEmpty()) {
                            Rect rect4 = new Rect();
                            boolean globalVisibleRect = view.getGlobalVisibleRect(rect4);
                            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(view, u.a) || (globalVisibleRect && rect4.intersect(rect))) {
                                F5.a.getClass();
                                boolean z2 = !F5.y() || view.getZ() >= u.a.getZ();
                                if (z && z2) {
                                    arrayList2.add(rect4);
                                }
                                if (view instanceof ViewGroup) {
                                    ViewGroup viewGroup = (ViewGroup) view;
                                    for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
                                        arrayDeque.push(viewGroup.getChildAt(childCount));
                                    }
                                }
                            }
                        }
                    }
                }
            }
            L l = u.g;
            if (l != null && (rectF4 = l.b) != null) {
                a(rect, arrayList2, rectF4);
            }
            L l2 = u.g;
            if (l2 != null && (rectF3 = l2.b) != null) {
                a(rect, arrayList2, rectF3);
            }
            L l3 = u.g;
            if (l3 != null && (rectF2 = l3.c) != null) {
                a(rect, arrayList2, rectF2);
            }
            L l4 = u.g;
            if (l4 != null && (rectF = l4.d) != null) {
                a(rect, arrayList2, rectF);
            }
            if (arrayList2.size() == 1) {
                arrayList.add(new RectF((Rect) arrayList2.get(0)));
            } else {
                Region region = new Region();
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    region.op((Rect) obj, Region.Op.UNION);
                }
                RegionIterator regionIterator = new RegionIterator(region);
                Rect rect5 = new Rect();
                while (regionIterator.next(rect5)) {
                    arrayList.add(new RectF(rect5));
                }
            }
        }
        return new M(new RectF(rect2), arrayList, iIntValue, iIntValue2);
    }

    public static final com.dev47apps.obsdroidcam.Ho b(U u) {
        u.getClass();
        F5.a.getClass();
        if (F5.u()) {
            u.l = new Wo(u.a, u.o, u.e);
        } else {
            InterfaceC3213x9 interfaceC3213x9 = u.e;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).c("AdExposureTracker", "Cannot calculate curved areas for this Android OS");
            }
        }
        u.k = N3.a(u.i, 0L, u.c, new S(u, null));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final com.dev47apps.obsdroidcam.Ho c(U u) {
        InterfaceC0912m0 interfaceC0912m0 = u.k;
        if (interfaceC0912m0 != null) {
            InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m0, null, 1, null);
        }
        Wo wo = u.l;
        if (wo != null) {
            wo.a();
        }
        u.l = null;
        u.k = null;
        M6 m6 = new M6(0.0f, null, null);
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(m6, u.h)) {
            ((C2885ki) u.d).a(m6);
            u.h = m6;
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void b(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        InterfaceC3213x9 interfaceC3213x9 = this.e;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("AdExposureTracker", "Removing friendly view: " + view);
        }
        this.b.remove(view);
    }

    public final void b() {
        InterfaceC3213x9 interfaceC3213x9;
        if (this.j.compareAndSet(true, false)) {
            Object objA = P3.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.En
                @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                public final Object invoke() {
                    return com.inmobi.media.U.c(this.f16800hKqkFVOX);
                }
            });
            Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objA);
            if (thM17583oBRSAaY != null && (interfaceC3213x9 = this.e) != null) {
                ((C3239y9) interfaceC3213x9).b("AdExposureTracker", "Error stopping exposure tracking - " + thM17583oBRSAaY.getMessage());
            }
            C0227Gf.m17580zyhKqkFVOX(objA);
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.e;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).c("AdExposureTracker", "Exposure tracking is already stopped");
        }
    }

    public final void a() {
        if (this.j.compareAndSet(false, true)) {
            Object objA = P3.a(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Fn
                @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                public final Object invoke() {
                    return com.inmobi.media.U.b(this.f16874hKqkFVOX);
                }
            });
            Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objA);
            if (thM17583oBRSAaY != null) {
                InterfaceC3213x9 interfaceC3213x9 = this.e;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).b("AdExposureTracker", "Error starting exposure tracking - " + thM17583oBRSAaY.getMessage());
                }
                this.j.set(false);
                InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                AbstractC2619aa.a(new Q2(thM17583oBRSAaY));
            }
            C0227Gf.m17580zyhKqkFVOX(objA);
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.e;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).c("AdExposureTracker", "Exposure tracking is already started");
        }
    }

    public final void a(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        InterfaceC3213x9 interfaceC3213x9 = this.e;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c(tyUi.pVCw, "Adding friendly view: " + view);
        }
        this.b.add(view);
    }

    public final void a(Throwable th) {
        InterfaceC3213x9 interfaceC3213x9 = this.e;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).b("AdExposureTracker", "Error calculating exposure metrics - " + th.getMessage());
        }
    }

    public static final void a(Rect rect, ArrayList arrayList, RectF rectF) {
        if (rectF.intersect(new RectF(rect))) {
            arrayList.add(new Rect(N3.b(rectF.left), N3.b(rectF.top), N3.b(rectF.right), N3.b(rectF.bottom)));
        }
    }
}
