package com.inmobi.media;

import android.app.Activity;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class F0 {
    public static B0 b;
    public static InterfaceC2206gwGPDjtfZsNJM e;
    public static InterfaceC2206gwGPDjtfZsNJM f;
    public static final InterfaceC1049p2 a = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ᕈçၮOᡋÕ㗈ØሼX㺭ÞუöḉÒၺäጡoፇBᤃíបüဟÎ㷩ÔᰇýᨿR㫬SᲛAᐃÑ
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return com.inmobi.media.F0.a();
        }
    });
    public static final InterfaceC1049p2 c = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.㬽ÇⰟtᗧâ㜗ÛẆfនÁḤàὲZḶèḝÙ㟖s㧴N㧕J
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return com.inmobi.media.F0.b();
        }
    });
    public static final C0 d = new C0();

    public static final I0 a() {
        return new I0(AbstractC3083s9.b());
    }

    public static final CopyOnWriteArrayList b() {
        return new CopyOnWriteArrayList();
    }

    public static void a(Activity activity, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str, boolean z, JSONObject jSONObject, C2808hi c2808hi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "extras");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2808hi, "listener");
        gestureDetectorOnGestureListenerC3222xi.getAdQualityManager().a(activity, str, z, jSONObject, c2808hi);
        B0 b0 = b;
        if (b0 == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("executor");
            b0 = null;
        }
        b0.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "beaconUrl");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2808hi, "listener");
        b0.c.put(str, new WeakReference(c2808hi));
        String creativeID = gestureDetectorOnGestureListenerC3222xi.getCreativeID();
        if (creativeID.length() > 0) {
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
            AdConfig adConfig = (AdConfig) AbstractC2768g4.a.a(AdConfig.class);
            InterfaceC1049p2 interfaceC1049p2 = c;
            if (((CopyOnWriteArrayList) interfaceC1049p2.getValue()).size() < adConfig.getAdReport().getCridls()) {
                ((CopyOnWriteArrayList) interfaceC1049p2.getValue()).add(creativeID);
            }
        }
    }

    public static void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2, String str, boolean z, JSONObject jSONObject, C2808hi c2808hi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "adView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi2, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "extras");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2808hi, "listener");
        gestureDetectorOnGestureListenerC3222xi2.getAdQualityManager().a(gestureDetectorOnGestureListenerC3222xi, str, z, jSONObject, c2808hi);
        B0 b0 = b;
        if (b0 == null) {
            com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("executor");
            b0 = null;
        }
        b0.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "beaconUrl");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2808hi, "listener");
        b0.c.put(str, new WeakReference(c2808hi));
        String creativeID = gestureDetectorOnGestureListenerC3222xi2.getCreativeID();
        if (creativeID.length() > 0) {
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
            AdConfig adConfig = (AdConfig) AbstractC2768g4.a.a(AdConfig.class);
            InterfaceC1049p2 interfaceC1049p2 = c;
            if (((CopyOnWriteArrayList) interfaceC1049p2.getValue()).size() < adConfig.getAdReport().getCridls()) {
                ((CopyOnWriteArrayList) interfaceC1049p2.getValue()).add(creativeID);
            }
        }
    }
}
