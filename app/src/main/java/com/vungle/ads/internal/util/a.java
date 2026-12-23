package com.vungle.ads.internal.util;

import android.content.Context;
import android.content.Intent;
import com.dev47apps.obsdroidcam.N;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static void a(b bVar) {
        N.m18278jtfZsNJMlC(bVar, "listener");
        d.a(d.f, bVar);
    }

    public static void b(b bVar) {
        N.m18278jtfZsNJMlC(bVar, "listener");
        d.f.a(bVar);
    }

    public static void a(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        d.a(d.f, context);
    }

    public static boolean a() {
        return d.a(d.f);
    }

    public static boolean a(Context context, Intent intent, Intent intent2, com.vungle.ads.internal.ui.m mVar) {
        N.m18278jtfZsNJMlC(context, "context");
        d dVar = d.f;
        if (!d.a(dVar)) {
            dVar.d = new c(new WeakReference(context), intent, intent2, mVar);
            return false;
        }
        return d.a(dVar, context, intent, intent2, mVar);
    }
}
