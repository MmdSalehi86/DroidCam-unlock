package com.inmobi.media;

import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.media.core.config.models.TelemetryConfig;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Hi {
    public final Bi a;
    public long b;
    public long c;
    public int d;
    public int e;
    public final AtomicInteger f;
    public final AtomicBoolean g;
    public long h;

    public Hi(Bi bi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bi, "renderViewMetaData");
        this.a = bi;
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(TelemetryConfig.class, "clazz");
        TelemetryConfig telemetryConfig = (TelemetryConfig) AbstractC2768g4.a.a(TelemetryConfig.class);
        Gi gi = bi.k;
        this.f = new AtomicInteger(gi != null ? gi.a : telemetryConfig.getMaxTemplateEvents());
        this.g = new AtomicBoolean(false);
    }

    public final void a(int i) {
        short s;
        Context context = AbstractC2757fj.a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Qa.b;
            Qa qaA = Pa.a(context, "im_telemetry_prefs");
            String str = E1.c;
            if (str == null) {
                str = AppLovinMediationProvider.UNKNOWN;
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("last_app_version", "key");
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(qaA.a.getString("last_app_version", null), str)) {
                return;
            }
            Map mapA = a();
            switch (i) {
                case 8800:
                    s = 2365;
                    break;
                case 8801:
                default:
                    s = (short) i;
                    break;
                case 8802:
                    s = 2366;
                    break;
                case 8803:
                    s = 2367;
                    break;
                case 8804:
                    s = 2368;
                    break;
            }
            mapA.put("errorCode", Short.valueOf(s));
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("VideoPlayerNotSupported", mapA, EnumC3276zk.SDK);
            qaA.a("last_app_version", str, false);
        }
    }

    public final void b() {
        String strA = a("WebViewLoadCalled");
        this.c = SystemClock.elapsedRealtime();
        Map mapA = a();
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strA, "CompanionWebViewLoadCalled")) {
            long j = this.b;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        } else {
            C3049r1 c3049r1 = this.a.j;
            if (c3049r1 != null) {
                long j2 = c3049r1.a.c;
                InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM2 = Hl.a;
                mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
            }
        }
        mapA.put("creativeId", this.a.g);
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b(strA, mapA, EnumC3276zk.SDK);
    }

    public final void a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventType");
        if (this.g.get()) {
            return;
        }
        if (this.f.decrementAndGet() <= 0) {
            this.g.set(true);
            Map mapA = a();
            long j = this.c;
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
            mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("TemplateEventDropped", mapA, EnumC3276zk.SDK);
            return;
        }
        if (str2 != null) {
            try {
                if (new JSONObject(str2).length() == 0) {
                    str2 = null;
                }
            } catch (JSONException e) {
                Log.e(C3172vk.c, "Error parsing JSON: " + e);
            }
        }
        String str3 = this.a.l;
        if (str3 == null) {
            str3 = "";
        }
        Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("trigger", str3), AbstractC1393wn.m21734zyhKqkFVOX("plType", String.valueOf(this.a.a.f)), AbstractC1393wn.m21734zyhKqkFVOX("impressionId", this.a.c), AbstractC1393wn.m21734zyhKqkFVOX("markupType", this.a.b), AbstractC1393wn.m21734zyhKqkFVOX("networkType", F5.g()));
        if (str2 != null) {
            mapM19178lCixm.put("payload", str2);
        }
        if (this.a.d.length() > 0) {
            mapM19178lCixm.put("metadataBlob", this.a.d);
        }
        C3172vk.b(str, mapM19178lCixm, EnumC3276zk.TEMPLATE);
    }

    public final void a(boolean z, short s) {
        String strA = a("WebViewRenderProcessGoneEvent");
        String str = this.a.l;
        if (str == null) {
            str = "";
        }
        C0239Ib c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX("trigger", str);
        long j = this.c;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(c0239IbM21734zyhKqkFVOX, AbstractC1393wn.m21734zyhKqkFVOX("latency", Long.valueOf(SystemClock.elapsedRealtime() - j)), AbstractC1393wn.m21734zyhKqkFVOX("source", "render_view_" + this.a.a.e), AbstractC1393wn.m21734zyhKqkFVOX("isCrashed", Boolean.valueOf(z)), AbstractC1393wn.m21734zyhKqkFVOX("creativeId", this.a.g), AbstractC1393wn.m21734zyhKqkFVOX("errorCode", Short.valueOf(s)));
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b(strA, mapM19178lCixm, EnumC3276zk.SDK);
    }

    public final void a(long j, Short sh) {
        Map mapA = a();
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = Hl.a;
        mapA.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j));
        if (sh != null) {
            mapA.put("errorCode", Short.valueOf(sh.shortValue()));
        }
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("HtmlUrlPrefetchCompleted", mapA, EnumC3276zk.SDK);
    }

    public final Map a() {
        String str = this.a.l;
        if (str == null) {
            str = "";
        }
        Map mapM19178lCixm = com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("trigger", str), AbstractC1393wn.m21734zyhKqkFVOX("plType", String.valueOf(this.a.a.f)), AbstractC1393wn.m21734zyhKqkFVOX("plId", String.valueOf(this.a.a.a)), AbstractC1393wn.m21734zyhKqkFVOX("adType", String.valueOf(this.a.a.e)), AbstractC1393wn.m21734zyhKqkFVOX("markupType", this.a.b), AbstractC1393wn.m21734zyhKqkFVOX("networkType", F5.g()), AbstractC1393wn.m21734zyhKqkFVOX("retryCount", String.valueOf(this.a.e)), AbstractC1393wn.m21734zyhKqkFVOX("creativeType", this.a.f), AbstractC1393wn.m21734zyhKqkFVOX("adPosition", String.valueOf(this.a.i)), AbstractC1393wn.m21734zyhKqkFVOX("isRewarded", String.valueOf(this.a.h)), AbstractC1393wn.m21734zyhKqkFVOX("impressionId", this.a.c));
        if (this.a.d.length() > 0) {
            mapM19178lCixm.put("metadataBlob", this.a.d);
        }
        return mapM19178lCixm;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String a(String str) {
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a.l, "default")) {
            switch (str.hashCode()) {
                case -1395724590:
                    if (str.equals("PageStarted")) {
                        return "CompanionWebViewPageStarted";
                    }
                    break;
                case -81019210:
                    if (str.equals("FireAdFailed")) {
                        return "CompanionFireAdFailed";
                    }
                    break;
                case 147127306:
                    if (str.equals("FireAdReady")) {
                        return "CompanionFireAdReady";
                    }
                    break;
                case 260281564:
                    if (str.equals("WebViewLoadCalled")) {
                        return "CompanionWebViewLoadCalled";
                    }
                    break;
                case 520950289:
                    if (str.equals("WebViewLoadFinished")) {
                        return "CompanionWebViewLoadFinished";
                    }
                    break;
                case 570988141:
                    if (str.equals("RenderProcessResponsive")) {
                        return "RenderProcessResponsive";
                    }
                    break;
                case 1001819046:
                    if (str.equals("RenderProcessUnResponsive")) {
                        return "CompanionRenderProcessUnResponsive";
                    }
                    break;
            }
        }
        return str;
    }
}
