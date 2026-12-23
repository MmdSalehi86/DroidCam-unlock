package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.applovin.shadow.okhttp3.internal.ws.WebSocketProtocol;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class H1 implements Application.ActivityLifecycleCallbacks {
    public final G1 a;
    public WeakReference b;
    public final /* synthetic */ Context c;

    public H1(Context context) {
        this.c = context;
        Looper mainLooper = Looper.getMainLooper();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(mainLooper, "getMainLooper(...)");
        this.a = new G1(mainLooper);
    }

    public static final void a(Context context, H1 h1) {
        if (I1.a(context) || h1.b != null) {
            return;
        }
        h1.a.sendEmptyMessageDelayed(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, 3000L);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        WeakReference weakReference = this.b;
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            this.b = new WeakReference(activity);
        }
        this.a.removeMessages(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY);
        this.a.sendEmptyMessage(1002);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        WeakReference weakReference = this.b;
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            this.b = new WeakReference(activity);
        }
        this.a.removeMessages(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY);
        this.a.sendEmptyMessage(1002);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        WeakReference weakReference = this.b;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            this.a.sendEmptyMessageDelayed(WebSocketProtocol.CLOSE_CLIENT_GOING_AWAY, 3000L);
            return;
        }
        if (this.b == null) {
            final Context context = this.c;
            Runnable runnable = new Runnable() { // from class: com.dev47apps.obsdroidcam.ᳶoᡸB㩱í㒵ü㠺ÎイÔ㻉ý㛏RⴐSᚢAᅊÑⰽaᦽêᤗã㓎æ㮞Y㡊Ð㡽b
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.H1.a(context, this);
                }
            };
            Context context2 = AbstractC2757fj.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(runnable, "runnable");
            AbstractC2757fj.g.submit(runnable);
        }
    }
}
