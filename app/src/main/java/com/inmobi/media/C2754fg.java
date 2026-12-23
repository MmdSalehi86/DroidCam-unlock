package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.AbstractC2273HgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.inmobi.media.C2754fg;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.fg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2754fg implements Application.ActivityLifecycleCallbacks {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Activity activity, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2703dg c2703dg;
        com.dev47apps.obsdroidcam.U8 u8;
        WeakReference weakReference;
        if (abstractC1771ixm instanceof C2703dg) {
            c2703dg = (C2703dg) abstractC1771ixm;
            int i = c2703dg.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2703dg.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2703dg = new C2703dg(this, abstractC1771ixm);
            }
        } else {
            c2703dg = new C2703dg(this, abstractC1771ixm);
        }
        Object obj = c2703dg.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2703dg.e;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = C2780gg.b;
            c2703dg.a = activity;
            c2703dg.b = u8;
            c2703dg.e = 1;
            if (u8.mo18936EcrQTnpuWeUzy(null, c2703dg) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.dev47apps.obsdroidcam.U8 u9 = c2703dg.b;
            Activity activity2 = c2703dg.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = u9;
            activity = activity2;
        }
        try {
            if (C2780gg.a != null) {
                int size = C2780gg.c.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        weakReference = null;
                        break;
                    }
                    ArrayList arrayList = C2780gg.c;
                    if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((Context) ((WeakReference) arrayList.get(i3)).get(), activity)) {
                        weakReference = (WeakReference) arrayList.get(i3);
                        break;
                    }
                    i3++;
                }
                if (weakReference != null) {
                    AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(C2780gg.c.remove(weakReference));
                }
                ArrayList arrayList2 = C2780gg.c;
                AbstractC2273HgwGPDjt.m25430RSAaY(arrayList2, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.fw
                    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(C2754fg.a((WeakReference) obj2));
                    }
                });
                if (arrayList2.isEmpty()) {
                    a(activity);
                }
                com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C2728eg(this, activity, null), 3, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, JmghxPSwNM.CBXmRNoazkZPEd);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    public static final boolean a(WeakReference weakReference) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(weakReference, "it");
        return weakReference.get() == null;
    }

    public final void a(Activity activity) {
        Picasso picasso = C2780gg.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("gg", "access$getTAG$p(...)");
        Objects.toString(C2780gg.a);
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        Picasso picasso2 = C2780gg.a;
        if (picasso2 != null) {
            picasso2.shutdown();
        }
        C2780gg.a = null;
    }
}
