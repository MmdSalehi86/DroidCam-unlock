package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.webkit.WebSettings;
import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2290oBRSAaYb;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.AbstractC2757fj;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.fj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2757fj {
    public static Context a = null;
    public static String b = "";
    public static String c;
    public static final AtomicBoolean d;
    public static final InterfaceC1049p2 e;
    public static boolean f;
    public static final ExecutorService g;
    public static final InterfaceC2206gwGPDjtfZsNJM h;
    public static int i;

    public static final Kc a() {
        return new Kc();
    }

    public static String b(Context context) {
        Context applicationContext;
        String str = "";
        if (context != null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (Exception e2) {
                try {
                    throw new C3251yl(e2.getMessage());
                } catch (C3251yl e3) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("fj", "TAG");
                    e3.getMessage();
                    InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                    AbstractC2619aa.a(new Q2(e3));
                    try {
                        String property = System.getProperty("http.agent");
                        if (property != null) {
                            str = property;
                        }
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("fj", "TAG");
                    } catch (Exception e4) {
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("fj", "TAG");
                        e4.getMessage();
                        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("fj", "TAG");
                        InterfaceC1049p2 interfaceC1049p3 = AbstractC2619aa.a;
                        AbstractC3109t9.a(e4);
                    }
                    return str;
                } catch (Exception e5) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("fj", "TAG");
                    e5.getMessage();
                    return str;
                }
            }
        } else {
            applicationContext = null;
        }
        String defaultUserAgent = WebSettings.getDefaultUserAgent(applicationContext);
        com.dev47apps.obsdroidcam.N.m18273ixm(defaultUserAgent);
        return defaultUserAgent;
    }

    public static boolean c(Context context) {
        return true;
    }

    public static final boolean d() {
        return i == 2;
    }

    static {
        String simpleName = AbstractC2757fj.class.getSimpleName();
        d = new AtomicBoolean();
        e = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.iw
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return AbstractC2757fj.a();
            }
        });
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(simpleName, QoFXof.evIwouYRdXaufE);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(simpleName, "name");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new M9(simpleName, false));
        g = executorServiceNewSingleThreadExecutor;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(executorServiceNewSingleThreadExecutor, "COMPONENT_SERVICE");
        h = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(AbstractC2290oBRSAaYb.m25459EcrQTnpuWeUzy(executorServiceNewSingleThreadExecutor));
    }

    public static void a(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        try {
            AbstractC2642b7.a(new File(context != null ? context.getFilesDir() : null, "im_cached_content"));
        } catch (Exception e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("fj", "TAG");
            e2.getMessage();
        }
    }

    public static final String c() {
        if (b.length() == 0) {
            b = b(a);
        }
        return b;
    }

    public static final void a(Context context, Application.ActivityLifecycleCallbacks activityLifecycleCallbacks) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activityLifecycleCallbacks, "lifecycleCallbacks");
        if (context instanceof Activity) {
            Activity activity = (Activity) context;
            activity.getApplication().unregisterActivityLifecycleCallbacks(activityLifecycleCallbacks);
            activity.getApplication().registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        }
    }

    public static String b() {
        Context context = a;
        if (context == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Qa qaA = Pa.a(context, "coppa_store");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("im_accid", "key");
        return qaA.a.getString("im_accid", null);
    }
}
