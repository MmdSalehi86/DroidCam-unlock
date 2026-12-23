package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.ads.network.common.model.InlineParams;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.sj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3093sj {
    public final Jo a;
    public final InterfaceC3213x9 b;

    public C3093sj(Jo jo, InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jo, "wvFactory");
        this.a = jo;
        this.b = interfaceC3213x9;
    }

    public final GestureDetectorOnGestureListenerC3222xi a() {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a("default");
        if (gestureDetectorOnGestureListenerC3222xiA != null) {
            return gestureDetectorOnGestureListenerC3222xiA;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x9).b("sj", "AdRenderView is null, cannot initialize webview.");
        }
        return null;
    }

    public final void b(String str, String str2) throws JSONException {
        Object next;
        Integer numA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "sourceId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "targetId");
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x9).a("sj", "showWebView " + this);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a(str);
        if (gestureDetectorOnGestureListenerC3222xiA == null) {
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA2 = a(str2);
        if (gestureDetectorOnGestureListenerC3222xiA2 == null) {
            InterfaceC1049p2 interfaceC1049p2 = Oi.a;
            JSONObject jSONObjectA = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", Sdk.SDKError.Reason.AD_EXPIRED_VALUE);
            gestureDetectorOnGestureListenerC3222xiA.a("showWebView", jSONObjectA);
            return;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "default")) {
            a(gestureDetectorOnGestureListenerC3222xiA, str2, "showWebView");
            return;
        }
        if (!(gestureDetectorOnGestureListenerC3222xiA2 instanceof Fi)) {
            InterfaceC1049p2 interfaceC1049p3 = Oi.a;
            JSONObject jSONObjectA2 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA2.put("errorCode", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE);
            gestureDetectorOnGestureListenerC3222xiA.a("showWebView", jSONObjectA2);
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA3 = a();
        if (gestureDetectorOnGestureListenerC3222xiA3 != null && !gestureDetectorOnGestureListenerC3222xiA3.isAttachedToWindow()) {
            InterfaceC1049p2 interfaceC1049p4 = Oi.a;
            JSONObject jSONObjectA3 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA3.put("errorCode", Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE);
            gestureDetectorOnGestureListenerC3222xiA.a("showWebView", jSONObjectA3);
            return;
        }
        Integer numA2 = gestureDetectorOnGestureListenerC3222xiA2.getWvStateMachine().a(5);
        if (numA2 != null) {
            int iIntValue = numA2.intValue();
            InterfaceC1049p2 interfaceC1049p5 = Oi.a;
            JSONObject jSONObjectA4 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA4.put("errorCode", iIntValue);
            gestureDetectorOnGestureListenerC3222xiA.a("showWebView", jSONObjectA4);
            return;
        }
        Iterator it = com.dev47apps.obsdroidcam.V4.m19177EcrQTnpuWeU(this.a.b).values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) next;
            if (gestureDetectorOnGestureListenerC3222xi.getWvStateMachine().b == 105 && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(gestureDetectorOnGestureListenerC3222xi, gestureDetectorOnGestureListenerC3222xiA2) && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(gestureDetectorOnGestureListenerC3222xi.getRoute().b, "default")) {
                break;
            }
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = (GestureDetectorOnGestureListenerC3222xi) next;
        if (gestureDetectorOnGestureListenerC3222xi2 != null && (numA = gestureDetectorOnGestureListenerC3222xi2.getWvStateMachine().a(7)) != null) {
            int iIntValue2 = numA.intValue();
            InterfaceC1049p2 interfaceC1049p6 = Oi.a;
            JSONObject jSONObjectA5 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA5.put("errorCode", iIntValue2);
            gestureDetectorOnGestureListenerC3222xiA.a("showWebView", jSONObjectA5);
        }
        Fi fi = (Fi) gestureDetectorOnGestureListenerC3222xiA2;
        if (fi.isAttachedToWindow()) {
            a(gestureDetectorOnGestureListenerC3222xiA2, gestureDetectorOnGestureListenerC3222xiA, str2);
            return;
        }
        a(gestureDetectorOnGestureListenerC3222xiA, fi);
        a(gestureDetectorOnGestureListenerC3222xiA2);
        AbstractC2762fo viewableAd = fi.getViewableAd();
        Map<View, FriendlyObstructionPurpose> friendlyViews = gestureDetectorOnGestureListenerC3222xiA2.getFriendlyViews();
        if (friendlyViews == null) {
            friendlyViews = new HashMap<>();
        }
        viewableAd.a(friendlyViews);
    }

    public final GestureDetectorOnGestureListenerC3222xi a(String str) {
        Jo jo = this.a;
        jo.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "id");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) jo.b.get(str);
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            return gestureDetectorOnGestureListenerC3222xi;
        }
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 == null) {
            return null;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
        ((C3239y9) interfaceC3213x9).b("sj", "View with ID: " + str + " not found.");
        return null;
    }

    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, Fi fi) {
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x9).a("sj", "setUpLayoutForAd " + this);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        Context containerContext = gestureDetectorOnGestureListenerC3222xiA != null ? gestureDetectorOnGestureListenerC3222xiA.getContainerContext() : null;
        if (containerContext == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.b;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
                ((C3239y9) interfaceC3213x10).b("sj", "Context is null, cannot initialize webview.");
            }
            containerContext = null;
        }
        if (containerContext == null) {
            return;
        }
        if (!(containerContext instanceof InMobiAdActivity)) {
            InterfaceC3213x9 interfaceC3213x11 = this.b;
            if (interfaceC3213x11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
                ((C3239y9) interfaceC3213x11).b("sj", "Context is not an instance of InMobiAdActivity.");
            }
            a(gestureDetectorOnGestureListenerC3222xi, fi.getRoute().b, "loadWebView");
            return;
        }
        fi.setFullScreenActivityContext((Activity) containerContext);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        InterfaceC3213x9 interfaceC3213x12 = this.b;
        if (interfaceC3213x12 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x12).a("sj", "target View's Viewable ad - " + fi.getViewableAd());
        }
        View viewC = fi.getViewableAd().c();
        ViewGroup viewGroup = (ViewGroup) ((InMobiAdActivity) containerContext).findViewById(65534);
        Context context = viewGroup.getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        RelativeLayout relativeLayout = new RelativeLayout(context);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
        if ((viewC != null ? viewC.getParent() : null) != null) {
            ViewParent parent = viewC.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewC);
            }
        }
        relativeLayout.addView(viewC, layoutParams2);
        viewGroup.addView(relativeLayout, layoutParams);
        fi.a(relativeLayout);
        InterfaceC3213x9 interfaceC3213x13 = this.b;
        if (interfaceC3213x13 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x13).a("sj", "Target View added - the inflatedView is - " + viewC);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.inmobi.media.fo] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View, com.inmobi.media.xi] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v2 */
    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        ?? viewableAd;
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x9).a("sj", "Add renderViewSibling as friendlyView for omsdkTracking  " + this);
        }
        ViewParent parent = gestureDetectorOnGestureListenerC3222xi.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            gestureDetectorOnGestureListenerC3222xi = viewGroup;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a();
        if (gestureDetectorOnGestureListenerC3222xiA == null || (viewableAd = gestureDetectorOnGestureListenerC3222xiA.getViewableAd()) == 0) {
            return;
        }
        viewableAd.a(gestureDetectorOnGestureListenerC3222xi, FriendlyObstructionPurpose.OTHER);
    }

    public final void a(String str, String str2, String str3) throws JSONException {
        Context context;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "sourceId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "targetId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "html");
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x9).a("sj", "loadWebView " + this);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA2 = a();
        Context containerContext = gestureDetectorOnGestureListenerC3222xiA2 != null ? gestureDetectorOnGestureListenerC3222xiA2.getContainerContext() : null;
        if (containerContext == null) {
            InterfaceC3213x9 interfaceC3213x10 = this.b;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
                ((C3239y9) interfaceC3213x10).b("sj", "Context is null, cannot initialize webview.");
            }
            context = null;
        } else {
            context = containerContext;
        }
        if (context == null || (gestureDetectorOnGestureListenerC3222xiA = a(str)) == null) {
            return;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "default")) {
            a(gestureDetectorOnGestureListenerC3222xiA, str2, "loadWebView");
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA3 = a();
        if (gestureDetectorOnGestureListenerC3222xiA3 == null) {
            gestureDetectorOnGestureListenerC3222xiA.a("loadWebView", Oi.a(str2, Sdk.SDKError.Reason.AD_EXPIRED_VALUE));
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA4 = a(str2);
        if (gestureDetectorOnGestureListenerC3222xiA4 != null) {
            int i = gestureDetectorOnGestureListenerC3222xiA4.getWvStateMachine().b;
            InterfaceC1049p2 interfaceC1049p2 = Oi.a;
            JSONObject jSONObjectA = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", i);
            gestureDetectorOnGestureListenerC3222xiA.a("loadWebView", jSONObjectA);
            return;
        }
        Fi fiA = a(gestureDetectorOnGestureListenerC3222xiA3, str2, this, gestureDetectorOnGestureListenerC3222xiA, context, SystemClock.elapsedRealtime());
        if (fiA != null) {
            fiA.i(str3);
        }
    }

    public final void b(String str, String str2, String str3) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "sourceId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "targetId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "message");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a(str);
        if (gestureDetectorOnGestureListenerC3222xiA == null) {
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA2 = a(str2);
        if (gestureDetectorOnGestureListenerC3222xiA2 == null) {
            InterfaceC1049p2 interfaceC1049p2 = Oi.a;
            JSONObject jSONObjectA = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", Sdk.SDKError.Reason.AD_EXPIRED_VALUE);
            gestureDetectorOnGestureListenerC3222xiA.a("sendMessage", jSONObjectA);
            return;
        }
        int i = gestureDetectorOnGestureListenerC3222xiA2.getWvStateMachine().b;
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(gestureDetectorOnGestureListenerC3222xiA2.getRoute().b, "default") && AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(101, 104, 107).contains(Integer.valueOf(i))) {
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
                ((C3239y9) interfaceC3213x9).b("sj", "WebView is not in state to receive messages: " + str2);
            }
            int i2 = gestureDetectorOnGestureListenerC3222xiA2.getWvStateMachine().b;
            InterfaceC1049p2 interfaceC1049p3 = Oi.a;
            JSONObject jSONObjectA2 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA2.put("errorCode", i2);
            gestureDetectorOnGestureListenerC3222xiA.a("sendMessage", jSONObjectA2);
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.b;
        if (interfaceC3213x10 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x10).a("sj", "Sending message to WebView ID: " + str2);
        }
        gestureDetectorOnGestureListenerC3222xiA2.h(str3);
    }

    public static final Fi a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str, C3093sj c3093sj, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2, Context context, long j) {
        String str2;
        C2971o0 c2971o0A;
        C2971o0 c2971o0;
        Bi bi;
        C2971o0 adMetaData = gestureDetectorOnGestureListenerC3222xi.getAdMetaData();
        if (adMetaData != null) {
            Bi bi2 = gestureDetectorOnGestureListenerC3222xi.getAdMetaData().s;
            if (bi2 != null) {
                C3178w0 c3178w0 = bi2.a;
                String str3 = bi2.b;
                String str4 = bi2.c;
                String str5 = bi2.d;
                int i = bi2.e;
                String str6 = bi2.f;
                String str7 = bi2.g;
                boolean z = bi2.h;
                int i2 = bi2.i;
                C3049r1 c3049r1 = bi2.j;
                Gi gi = bi2.k;
                InlineParams inlineParams = bi2.m;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3178w0, "placement");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "markupType");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "impressionId");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str5, "telemetryMetadataBlob");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str6, "creativeType");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str7, "creativeId");
                c2971o0 = adMetaData;
                str2 = str;
                bi = new Bi(c3178w0, str3, str4, str5, i, str6, str7, z, i2, c3049r1, gi, str2, inlineParams);
            } else {
                str2 = str;
                c2971o0 = adMetaData;
                bi = null;
            }
            c2971o0A = C2971o0.a(c2971o0, bi, 3665663);
        } else {
            str2 = str;
            c2971o0A = null;
        }
        if (c2971o0A == null) {
            InterfaceC3213x9 interfaceC3213x9 = c3093sj.b;
            if (interfaceC3213x9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
                ((C3239y9) interfaceC3213x9).b("sj", "AdMetaData is null, cannot initialize webview.");
            }
            return null;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = c3093sj.a.a(new Yi(gestureDetectorOnGestureListenerC3222xi2.getRoute().b, str2), context, (short) 1, c2971o0A, gestureDetectorOnGestureListenerC3222xi.getAdConfig());
        Fi fi = gestureDetectorOnGestureListenerC3222xiA instanceof Fi ? (Fi) gestureDetectorOnGestureListenerC3222xiA : null;
        if (fi == null) {
            InterfaceC3213x9 interfaceC3213x10 = c3093sj.b;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
                ((C3239y9) interfaceC3213x10).b("sj", "Failed to create Sibling WebView with ID: " + str2);
            }
            gestureDetectorOnGestureListenerC3222xi2.a("loadWebView", Oi.a(str2, Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE));
            return null;
        }
        Integer numA = fi.getWvStateMachine().a(1);
        if (numA != null) {
            gestureDetectorOnGestureListenerC3222xi2.a("loadWebView", Oi.a(str2, numA.intValue()));
        }
        fi.Z();
        Hi renderViewTelemetry = fi.getRenderViewTelemetry();
        if (renderViewTelemetry != null) {
            renderViewTelemetry.b = j;
        }
        return fi;
    }

    public final void a(String str, String str2) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "sourceId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "targetId");
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA = a(str);
        if (gestureDetectorOnGestureListenerC3222xiA == null) {
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xiA2 = a(str2);
        if (gestureDetectorOnGestureListenerC3222xiA2 == null) {
            InterfaceC1049p2 interfaceC1049p2 = Oi.a;
            JSONObject jSONObjectA = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA.put("errorCode", Sdk.SDKError.Reason.AD_EXPIRED_VALUE);
            gestureDetectorOnGestureListenerC3222xiA.a("destroyWebView", jSONObjectA);
            return;
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str2, "default")) {
            a(gestureDetectorOnGestureListenerC3222xiA, str2, "destroyWebView");
            return;
        }
        Integer numA = gestureDetectorOnGestureListenerC3222xiA2.getWvStateMachine().a(8);
        if (numA != null) {
            int iIntValue = numA.intValue();
            InterfaceC1049p2 interfaceC1049p3 = Oi.a;
            JSONObject jSONObjectA2 = AbstractC3067rj.a(str2, "targetViewId", "id", str2);
            jSONObjectA2.put("errorCode", iIntValue);
            gestureDetectorOnGestureListenerC3222xiA.a("destroyWebView", jSONObjectA2);
            return;
        }
        gestureDetectorOnGestureListenerC3222xiA2.b();
        gestureDetectorOnGestureListenerC3222xiA.a(gestureDetectorOnGestureListenerC3222xiA, str2);
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x9).a("sj", "WebView with ID: " + str2 + " removed from parent.");
        }
    }

    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, String str, String str2) {
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
            ((C3239y9) interfaceC3213x9).b("sj", "Cannot perform operations on default WebView with ID: " + str);
        }
        gestureDetectorOnGestureListenerC3222xi.a(str2, Oi.a(str, 303));
    }

    public final void a(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2, String str) throws JSONException {
        ViewParent parent = gestureDetectorOnGestureListenerC3222xi.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup == null) {
            viewGroup = gestureDetectorOnGestureListenerC3222xi;
        }
        ViewParent parent2 = viewGroup.getParent();
        ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
        if (viewGroup2 == null) {
            gestureDetectorOnGestureListenerC3222xi2.a("showWebView", Oi.a(str, 307));
            return;
        }
        if (viewGroup2.indexOfChild(viewGroup) != -1) {
            viewGroup2.bringChildToFront(viewGroup);
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
                ((C3239y9) interfaceC3213x9).a("sj", "Sibling view brought to front: " + gestureDetectorOnGestureListenerC3222xi);
            }
        } else {
            InterfaceC3213x9 interfaceC3213x10 = this.b;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("sj", "TAG");
                ((C3239y9) interfaceC3213x10).b("sj", "Sibling view not found in parent: " + gestureDetectorOnGestureListenerC3222xi);
            }
        }
        gestureDetectorOnGestureListenerC3222xi2.c(gestureDetectorOnGestureListenerC3222xi2, str);
    }
}
