package com.applovin.impl.sdk;

import android.content.Intent;
import android.text.TextUtils;
import com.applovin.impl.f0;
import com.applovin.impl.f6;
import com.applovin.impl.j1;
import com.applovin.impl.k5;
import com.applovin.impl.q7;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.t1;
import com.applovin.impl.u6;
import com.applovin.impl.w4;
import com.applovin.impl.z4;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventService;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class EventServiceImpl implements AppLovinEventService {
    public static final List<String> ALLOW_PRE_INIT_EVENT_TYPES = Arrays.asList("landing", "paused", "resumed", "cf_start", "tos_ok", "gdpr_ok");
    private final l a;
    private final AtomicBoolean b = new AtomicBoolean();
    private final Deque c = new ArrayDeque();
    private final Object d = new Object();
    private volatile boolean e;

    public EventServiceImpl(l lVar) {
        this.a = lVar;
    }

    private void a(final String str, final Map map) {
        final boolean zContains = ALLOW_PRE_INIT_EVENT_TYPES.contains(str);
        this.a.s0().a((k5) new u6(this.a, zContains, "submitTrackEventPostback", new Runnable() { // from class: com.dev47apps.obsdroidcam.㚠ã㪫æ㯚YὔÐ㷣bᛤÓ㮍LⅬdヰHᔘìጆg㴚w㱽á㷎G㗤PⰫD㶭j㥸Çᛳtᮜâ㱶Û㯄f㤜Á㿀àᵚZ㝥è㟙Ùᨯs㛫NᵭJᑰÀ㹷ð㝠M
            @Override // java.lang.Runnable
            public final void run() {
                this.f22808hKqkFVOX.a(str, map, zContains);
            }
        }), f6.b.OTHER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(String str, Map map, Map map2) {
        Map map3 = CollectionUtils.map("AppLovin-Event", str);
        map3.put("AppLovin-SDK-Name", "AppLovin-MAX");
        com.applovin.impl.sdk.network.d.b bVarD = com.applovin.impl.sdk.network.d.b().d(b()).a(a()).a(map3).c(a(str, map, map2)).a(((Boolean) this.a.a(z4.p5)).booleanValue()).a(w4.a.a(((Integer) this.a.a(z4.A5)).intValue())).d(false);
        if (this.a.u0().c()) {
            bVarD.b(CollectionUtils.map("axon_test_code", "1"));
        }
        this.a.h0().e(bVarD.a());
    }

    private void c(final String str, final Map map, final Map map2) {
        if (map.containsKey("items")) {
            Object obj = map.get("items");
            if (!(obj instanceof List)) {
                a(str, map, map2, "Invalid 'items' value: expected a list.");
                a("Invalid 'items' value: expected a list.");
                return;
            }
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                if (!(it.next() instanceof Map)) {
                    a(str, map, map2, "Invalid element in 'items': expected a map.");
                    a("Invalid element in 'items': expected a map.");
                    return;
                }
            }
        }
        a(str, map, map2, "");
        this.a.s0().a((k5) new u6(this.a, false, "track_event:" + str, new Runnable() { // from class: com.dev47apps.obsdroidcam.㑖c㷖rᑨî㲱Q㿗ø㹌TᝧnᇳÌ㜪pᦧu㧁W㤣õ㹥e㑦UᇟÈ㞵É㡒ÚἌz㝘ûⲿyᑦÅᴗÃ㡮ÄㅿïកÝលhᛴô㖻KⴤÏ㐴ÂᔎqᐾÍᲜk㔦FᔙV
            @Override // java.lang.Runnable
            public final void run() {
                this.f22465hKqkFVOX.b(str, map, map2);
            }
        }), f6.b.OTHER);
    }

    private String d() {
        return ((String) this.a.a(z4.p0)) + "4.0/pix";
    }

    public void clearTrackedAxonEvents() {
        synchronized (this.d) {
            this.c.clear();
        }
    }

    public List<f0> getTrackedAxonEvents() {
        ArrayList arrayList;
        synchronized (this.d) {
            arrayList = new ArrayList(this.c);
        }
        return arrayList;
    }

    public boolean isAxonEventTracked() {
        return this.e;
    }

    public void maybeTrackAppOpenEvent() {
        if (this.b.compareAndSet(false, true)) {
            this.a.G().trackEvent("landing");
        }
    }

    public String toString() {
        return "EventService{}";
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackCheckout(String str, Map<String, String> map) {
        Map<String, ?> map2 = CollectionUtils.map(map);
        map2.put(AppLovinEventParameters.CHECKOUT_TRANSACTION_IDENTIFIER, str);
        trackEvent(AppLovinEventTypes.USER_COMPLETED_CHECKOUT, map2);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str) {
        trackEvent(str, new HashMap());
    }

    public void trackEventSynchronously(String str) {
        this.a.Q();
        if (p.a()) {
            this.a.Q().a("AppLovinEventService", "Tracking event: \"" + str + "\" synchronously");
        }
        t1 t1Var = new t1(str, new HashMap());
        boolean zContains = this.a.c(z4.z0).contains(t1Var.c());
        Map mapA = a(t1Var, true, zContains);
        HashMap map = new HashMap(t1Var.d());
        if (((Boolean) this.a.a(z4.J5)).booleanValue() || ((Boolean) this.a.a(z4.E5)).booleanValue()) {
            map.putAll(mapA);
            mapA = null;
        }
        this.a.h0().e(com.applovin.impl.sdk.network.d.b().d(d()).a(c()).b(mapA).c(map).a(a(t1Var, zContains)).c(((Boolean) this.a.a(z4.U5)).booleanValue()).a(((Boolean) this.a.a(z4.p5)).booleanValue()).a());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackInAppPurchase(Intent intent, Map<String, String> map) {
        Map<String, ?> map2 = CollectionUtils.map(map);
        try {
            map2.put(AppLovinEventParameters.IN_APP_PURCHASE_DATA, intent.getStringExtra("INAPP_PURCHASE_DATA"));
            map2.put(AppLovinEventParameters.IN_APP_DATA_SIGNATURE, intent.getStringExtra("INAPP_DATA_SIGNATURE"));
        } catch (Throwable th) {
            p.c("AppLovinEventService", "Unable to track in app purchase - invalid purchase intent", th);
            this.a.E().a("AppLovinEventService", "trackIAP", th);
        }
        trackEvent(AppLovinEventTypes.USER_COMPLETED_IN_APP_PURCHASE, map2);
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str, Map<String, ?> map) {
        trackEvent(str, map, new HashMap());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(String str, Map map, boolean z) {
        t1 t1Var = new t1(str, map);
        boolean zContains = this.a.c(z4.z0).contains(t1Var.c());
        Map mapA = a(t1Var, false, zContains);
        HashMap map2 = new HashMap(t1Var.d());
        if (((Boolean) this.a.a(z4.J5)).booleanValue() || ((Boolean) this.a.a(z4.E5)).booleanValue()) {
            map2.putAll(mapA);
            mapA = null;
        }
        this.a.h0().e(com.applovin.impl.sdk.network.d.b().d(d()).a(c()).a(a(t1Var, zContains)).b(mapA).c(map2).c(((Boolean) this.a.a(z4.U5)).booleanValue()).a(((Boolean) this.a.a(z4.p5)).booleanValue()).d(z).a(w4.a.a(((Integer) this.a.a(z4.z5)).intValue())).a());
    }

    @Override // com.applovin.sdk.AppLovinEventService
    public void trackEvent(String str, Map<String, ?> map, Map<String, Object> map2) {
        if (TextUtils.isEmpty(str)) {
            a("Unable to track empty event");
        } else if (this.a.c(z4.A0).contains(str)) {
            c(str, map, map2);
        } else {
            a(str, map);
        }
    }

    private String c() {
        return ((String) this.a.a(z4.q0)) + "4.0/pix";
    }

    private String b() {
        return ((String) this.a.a(z4.r0)) + "v1/app";
    }

    private void a(String str) {
        p.h(wOsbJFEvz.JvDX, str);
        if (q7.c(this.a)) {
            throw new IllegalArgumentException(str);
        }
    }

    private Map a(t1 t1Var, boolean z, boolean z2) {
        Map mapA = this.a.B().a((Map) null, z, false);
        mapA.put("event_id", t1Var.b());
        mapA.put("ts", Long.toString(t1Var.a()));
        if (z2) {
            mapA.put("event", t1Var.c());
        } else {
            mapA.put("event", "postinstall");
            mapA.put("sub_event", t1Var.c());
        }
        return q7.a(mapA);
    }

    private Map a(t1 t1Var, boolean z) {
        HashMap map = new HashMap();
        if (z) {
            map.put("AppLovin-Event", t1Var.c());
            return map;
        }
        map.put("AppLovin-Event", "postinstall");
        map.put("AppLovin-Sub-Event", t1Var.c());
        return map;
    }

    private Map a(String str, Map map, Map map2) {
        HashMap map3 = new HashMap();
        t1 t1Var = new t1(str, map);
        map3.put("id", t1Var.b());
        map3.put("name", t1Var.c());
        map3.put("data", t1Var.d());
        map3.put("timestamp", j1.a(t1Var.a()));
        Map mapG = this.a.B().G();
        map3.put("app_info", mapG);
        map3.put("device_info", this.a.B().p());
        CollectionUtils.putObjectToStringIfValid("dedupe_id", map2.get("dedupe_id"), map3);
        HashMap map4 = new HashMap();
        map4.put("connectEventKey", this.a.r());
        CollectionUtils.putStringIfValid("eventId", this.a.F(), map4);
        map4.put("version", AppLovinSdk.VERSION);
        map4.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.a.k0());
        map4.put("platform", this.a.B().A());
        if (((Boolean) this.a.a(z4.P3)).booleanValue()) {
            CollectionUtils.putStringIfValid("art", this.a.s(), map4);
        }
        HashMap map5 = new HashMap();
        map5.put("firstVisitTs", mapG.get("ia_v2"));
        map5.put("lastVisitTs", mapG.get("last_launch_ms"));
        map5.put("visitCount", mapG.get("app_launch_count"));
        map5.put("currentVisitStartTs", mapG.get("alts_ms"));
        map4.put("visitInfo", map5);
        map3.put("axon", map4);
        return map3;
    }

    private void a(String str, Map map, Map map2, String str2) {
        f0 f0Var = new f0(str, map, map2, str2);
        synchronized (this.d) {
            try {
                if (this.c.size() == ((Integer) this.a.a(z4.B0)).intValue()) {
                    this.c.pollLast();
                }
                this.c.addFirst(f0Var);
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e = true;
    }

    private String a() {
        return ((String) this.a.a(z4.s0)) + "v1/app";
    }
}
