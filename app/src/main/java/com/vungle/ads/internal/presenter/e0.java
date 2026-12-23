package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.os.Handler;
import android.webkit.WebView;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.model.f0;
import com.vungle.ads.internal.model.h0;
import com.vungle.ads.internal.model.i3;
import java.util.LinkedHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes3.dex */
public abstract class e0 {
    public static final ReentrantLock a = new ReentrantLock();
    public static final LinkedHashMap b = new LinkedHashMap();

    public static void a(Context context, h0 h0Var, i3 i3Var, String str, f0 f0Var, com.vungle.ads.internal.load.e eVar, Long l) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(h0Var, "adv");
        N.m18278jtfZsNJMlC(i3Var, "placement");
        N.m18278jtfZsNJMlC(str, "templatePath");
        N.m18278jtfZsNJMlC(eVar, "delegate");
        ReentrantLock reentrantLock = a;
        reentrantLock.lock();
        try {
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sb = new StringBuilder();
            sb.append("Preload webview start. Cache size: ");
            LinkedHashMap linkedHashMap = b;
            sb.append(linkedHashMap.size());
            com.vungle.ads.internal.util.t.a("WebViewManager", sb.toString());
            String strH = h0Var.h();
            if (!linkedHashMap.containsKey(strH)) {
                Handler handler = com.vungle.ads.internal.util.y.a;
                com.vungle.ads.internal.util.y.a(new d0(context, h0Var, i3Var, eVar, l, str, strH, f0Var));
            }
            Ho ho = Ho.f16996zyhKqkFVOX;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static WebView a(Context context, String str) {
        WebView webView;
        N.m18278jtfZsNJMlC(context, "context");
        ReentrantLock reentrantLock = a;
        reentrantLock.lock();
        try {
            LinkedHashMap linkedHashMap = b;
            a0 a0Var = (a0) linkedHashMap.get(str);
            if (a0Var != null) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("WebViewManager", "Reusing cached webview. Cache size: " + linkedHashMap.size());
                webView = a0Var.a();
            } else {
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("WebViewManager", "Creating new webview. Cache size: " + linkedHashMap.size());
                webView = new WebView(context);
            }
            return webView;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static com.vungle.ads.internal.ui.z a(h0 h0Var, i3 i3Var, com.vungle.ads.internal.executor.j jVar, com.vungle.ads.internal.platform.f fVar) {
        N.m18278jtfZsNJMlC(h0Var, "advertisement");
        N.m18278jtfZsNJMlC(i3Var, "placement");
        N.m18278jtfZsNJMlC(jVar, "offloadExecutor");
        N.m18278jtfZsNJMlC(fVar, "platform");
        ReentrantLock reentrantLock = a;
        reentrantLock.lock();
        try {
            a0 a0Var = (a0) b.get(h0Var.h());
            com.vungle.ads.internal.ui.z zVarB = a0Var != null ? a0Var.b() : null;
            if (zVarB == null) {
                zVarB = new com.vungle.ads.internal.ui.z(h0Var, i3Var, jVar, fVar);
            }
            return zVarB;
        } finally {
            reentrantLock.unlock();
        }
    }

    public static void a(String str) {
        N.m18278jtfZsNJMlC(str, "key");
        ReentrantLock reentrantLock = a;
        reentrantLock.lock();
        try {
            b.remove(str);
            Ho ho = Ho.f16996zyhKqkFVOX;
        } finally {
            reentrantLock.unlock();
        }
    }
}
