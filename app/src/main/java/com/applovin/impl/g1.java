package com.applovin.impl;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabColorSchemeParams;
import androidx.browser.customtabs.CustomTabsCallback;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsServiceConnection;
import androidx.browser.customtabs.CustomTabsSession;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.nativeAd.AppLovinNativeAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.R;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class g1 {
    private final com.applovin.impl.sdk.l a;
    private CustomTabsClient b;

    public class a extends CustomTabsServiceConnection {
        public a() {
        }

        @Override // androidx.browser.customtabs.CustomTabsServiceConnection
        public void onCustomTabsServiceConnected(ComponentName componentName, CustomTabsClient customTabsClient) {
            g1.this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                g1.this.a.Q().a("CustomTabsManager", "Connection successful: " + componentName);
            }
            g1.this.b = customTabsClient;
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            g1.this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                g1.this.a.Q().a("CustomTabsManager", "Service disconnected: " + componentName);
            }
            g1.this.b = null;
        }
    }

    public class b extends CustomTabsCallback {
        private final WeakReference a;

        public b(com.applovin.impl.adview.a aVar) {
            this.a = new WeakReference(aVar);
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onNavigationEvent(int i, Bundle bundle) {
            com.applovin.impl.adview.a aVar = (com.applovin.impl.adview.a) this.a.get();
            if (aVar == null) {
                g1.this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    g1.this.a.Q().b("CustomTabsManager", "Unable to track navigation event (" + i + "). Controller is null.");
                }
                return;
            }
            com.applovin.impl.sdk.ad.b bVarG = aVar.g();
            if (bVarG == null) {
                g1.this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    g1.this.a.Q().b("CustomTabsManager", "Unable to track navigation event (" + i + "). No ad specified.");
                    return;
                }
                return;
            }
            switch (i) {
                case 1:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsNavigationStarted(bVarG);
                    }
                    break;
                case 2:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsNavigationFinished(bVarG);
                    }
                    break;
                case 3:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsNavigationFailed(bVarG);
                    }
                    break;
                case 4:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsNavigationAborted(bVarG);
                    }
                    break;
                case 5:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsTabShown(bVarG);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_shown"), null);
                    v2.c(aVar.e(), bVarG, aVar.i());
                    break;
                case 6:
                    if (bVarG.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackCustomTabsTabHidden(bVarG);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_hidden"), null);
                    v2.a(aVar.e(), bVarG, aVar.i());
                    break;
                default:
                    g1.this.a.Q();
                    if (com.applovin.impl.sdk.p.a()) {
                        g1.this.a.Q().a("CustomTabsManager", "Unknown navigation event: " + i);
                    }
                    break;
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
            g1.this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVarQ = g1.this.a.Q();
                StringBuilder sb = new StringBuilder();
                sb.append("Validation ");
                sb.append(z ? "succeeded" : "failed");
                sb.append(" for session-URL relation(");
                sb.append(i);
                sb.append("), requestedOrigin(");
                sb.append(uri);
                sb.append(")");
                pVarQ.a("CustomTabsManager", sb.toString());
            }
        }
    }

    public class c extends CustomTabsCallback {
        private final WeakReference a;

        public c(AppLovinNativeAdImpl appLovinNativeAdImpl) {
            this.a = new WeakReference(appLovinNativeAdImpl);
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onNavigationEvent(int i, Bundle bundle) {
            AppLovinNativeAdImpl appLovinNativeAdImpl = (AppLovinNativeAdImpl) this.a.get();
            if (appLovinNativeAdImpl == null) {
                g1.this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    g1.this.a.Q().b("CustomTabsManager", "Unable to track navigation event (" + i + "). Native ad is null.");
                }
                return;
            }
            switch (i) {
                case 1:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsNavigationStarted(appLovinNativeAdImpl);
                    }
                    break;
                case 2:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsNavigationFinished(appLovinNativeAdImpl);
                    }
                    break;
                case 3:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsNavigationFailed(appLovinNativeAdImpl);
                    }
                    break;
                case 4:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsNavigationAborted(appLovinNativeAdImpl);
                    }
                    break;
                case 5:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsTabShown(appLovinNativeAdImpl);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_shown"), null);
                    break;
                case 6:
                    if (appLovinNativeAdImpl.shouldCustomTabsTrackEvents()) {
                        g1.this.a.l().trackNativeAdCustomTabsTabHidden(appLovinNativeAdImpl);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_hidden"), null);
                    break;
                default:
                    g1.this.a.Q();
                    if (com.applovin.impl.sdk.p.a()) {
                        g1.this.a.Q().a("CustomTabsManager", "Unknown navigation event: " + i);
                    }
                    break;
            }
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
            g1.this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                com.applovin.impl.sdk.p pVarQ = g1.this.a.Q();
                StringBuilder sb = new StringBuilder();
                sb.append("Validation ");
                sb.append(z ? "succeeded" : "failed");
                sb.append(" for session-URL relation(");
                sb.append(i);
                sb.append("), requestedOrigin(");
                sb.append(uri);
                sb.append(")");
                pVarQ.a("CustomTabsManager", sb.toString());
            }
        }
    }

    public g1(com.applovin.impl.sdk.l lVar) {
        this.a = lVar;
    }

    public void b(final List list, final CustomTabsSession customTabsSession) {
        if (list.isEmpty()) {
            return;
        }
        if (customTabsSession != null) {
            a("warmup urls", new Runnable() { // from class: com.dev47apps.obsdroidcam.sw
                @Override // java.lang.Runnable
                public final void run() {
                    this.f20021hKqkFVOX.a(list, customTabsSession);
                }
            });
            return;
        }
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Custom Tabs session is null, cannot warmup urls");
        }
    }

    public void a() {
        if (((Boolean) this.a.a(z4.o7)).booleanValue() && this.b == null) {
            String strM1679RSAaYb = CustomTabsClient.m1679RSAaYb(com.applovin.impl.sdk.l.p(), this.a.c(z4.p7), true);
            String strM1680ixm = CustomTabsClient.m1680ixm(com.applovin.impl.sdk.l.p(), null);
            LinkedList linkedList = new LinkedList();
            if (((Boolean) this.a.a(z4.q7)).booleanValue()) {
                CollectionUtils.addUniqueObjectIfExists(strM1680ixm, linkedList);
                CollectionUtils.addUniqueObjectIfExists(strM1679RSAaYb, linkedList);
            } else {
                CollectionUtils.addUniqueObjectIfExists(strM1679RSAaYb, linkedList);
                CollectionUtils.addUniqueObjectIfExists(strM1680ixm, linkedList);
            }
            if (linkedList.isEmpty()) {
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().b("CustomTabsManager", "Unable to find a supported Custom Tabs package name");
                    return;
                }
                return;
            }
            a(linkedList);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(h1 h1Var, CustomTabsSession customTabsSession) {
        this.b.m1684qkFVOXoBRSAaY(0L);
        if (h1Var == null) {
            return;
        }
        Integer numE = h1Var.e();
        String strB = h1Var.b();
        if (numE == null || TextUtils.isEmpty(strB)) {
            return;
        }
        if (customTabsSession == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().b("CustomTabsManager", "Cannot validate session-URL relation because the session is null");
                return;
            }
            return;
        }
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Validating session-URL relation: " + numE + " with digital asset link: " + strB);
        }
        customTabsSession.m1764zyhKq(numE.intValue(), Uri.parse(strB), null);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0073 A[DONT_GENERATE] */
    private void a(LinkedList linkedList) {
        boolean zM1681zyhKqkFVOX = false;
        try {
            zM1681zyhKqkFVOX = CustomTabsClient.m1681zyhKqkFVOX(com.applovin.impl.sdk.l.p(), (String) linkedList.poll(), new a());
            if (!zM1681zyhKqkFVOX) {
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().b("CustomTabsManager", "Custom Tabs service not available");
                }
            }
            if (zM1681zyhKqkFVOX || linkedList.isEmpty()) {
                return;
            }
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
            }
        } catch (Throwable th) {
            try {
                this.a.Q();
                if (com.applovin.impl.sdk.p.a()) {
                    this.a.Q().a("CustomTabsManager", "Failed to bind to service", th);
                }
            } finally {
                if (!zM1681zyhKqkFVOX && !linkedList.isEmpty()) {
                    this.a.Q();
                    if (com.applovin.impl.sdk.p.a()) {
                        this.a.Q().a("CustomTabsManager", "Retrying with next package name...");
                    }
                    a(linkedList);
                }
            }
        }
    }

    public CustomTabsSession a(com.applovin.impl.adview.a aVar) {
        if (this.b == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
            }
            return null;
        }
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Starting Custom Tabs session");
        }
        try {
            CustomTabsSession customTabsSessionM1685oBRSAaY = this.b.m1685oBRSAaY(new b(aVar));
            a(customTabsSessionM1685oBRSAaY, aVar.g());
            return customTabsSessionM1685oBRSAaY;
        } catch (Exception e) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Failed to create Custom Tabs session", e);
            }
            return null;
        }
    }

    public CustomTabsSession a(AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (this.b == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
            }
            return null;
        }
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Starting Custom Tabs session");
        }
        try {
            CustomTabsSession customTabsSessionM1685oBRSAaY = this.b.m1685oBRSAaY(new c(appLovinNativeAdImpl));
            a(customTabsSessionM1685oBRSAaY, appLovinNativeAdImpl);
            return customTabsSessionM1685oBRSAaY;
        } catch (Exception e) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Failed to create Custom Tabs session", e);
            }
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, CustomTabsSession customTabsSession) {
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Warming up URLs: " + list);
        }
        String str = (String) list.remove(0);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.customtabs.otherurls.URL", Uri.parse(str2));
            arrayList.add(bundle);
        }
        boolean zM1758lCixm = customTabsSession.m1758lCixm(Uri.parse(str), null, arrayList);
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            com.applovin.impl.sdk.p pVarQ = this.a.Q();
            StringBuilder sb = new StringBuilder();
            sb.append("Warmup for URLs ");
            sb.append(zM1758lCixm ? "succeeded" : "failed");
            pVarQ.a("CustomTabsManager", sb.toString());
        }
    }

    public void a(final Uri uri, final com.applovin.impl.adview.a aVar, final Activity activity) {
        if (aVar.h() == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().b("CustomTabsManager", "Unable to launch URL in Custom Tabs. No Custom Tabs session found.");
            }
            a(uri, activity);
            return;
        }
        if (a("launch uri", new Runnable() { // from class: com.dev47apps.obsdroidcam.rw
            @Override // java.lang.Runnable
            public final void run() {
                this.f19969hKqkFVOX.a(aVar, activity, uri);
            }
        })) {
            this.a.o0().pauseForClick();
            return;
        }
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().b("CustomTabsManager", "Opening in Custom Tabs failed: " + uri);
        }
        a(uri, activity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.adview.a aVar, Activity activity, Uri uri) {
        a(aVar, activity).m1697zyhKqkFVOX(activity, uri);
    }

    public boolean a(final Uri uri, final AppLovinNativeAdImpl appLovinNativeAdImpl, final Activity activity) {
        if (appLovinNativeAdImpl.getCustomTabsSession() == null) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().b("CustomTabsManager", "Unable to launch URL in Custom Tabs. No Custom Tabs session found.");
            }
            a(uri, activity);
            return false;
        }
        boolean zA = a("launch uri", new Runnable() { // from class: com.dev47apps.obsdroidcam.pw
            @Override // java.lang.Runnable
            public final void run() {
                this.f19838hKqkFVOX.a(appLovinNativeAdImpl, activity, uri);
            }
        });
        if (zA) {
            this.a.o0().pauseForClick();
            return zA;
        }
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().b("CustomTabsManager", Rmgpdv.mboQDuiwNCHH + uri);
        }
        a(uri, activity);
        return zA;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(AppLovinNativeAdImpl appLovinNativeAdImpl, Activity activity, Uri uri) {
        a(appLovinNativeAdImpl, activity).m1697zyhKqkFVOX(activity, uri);
    }

    private void a(CustomTabsSession customTabsSession, com.applovin.impl.sdk.ad.b bVar) {
        if (bVar == null || !bVar.isCustomTabsClientWarmupEnabled()) {
            return;
        }
        a(bVar.getCustomTabsSettings(), customTabsSession);
    }

    private void a(CustomTabsSession customTabsSession, AppLovinNativeAdImpl appLovinNativeAdImpl) {
        if (appLovinNativeAdImpl == null || !appLovinNativeAdImpl.isCustomTabsClientWarmupEnabled()) {
            return;
        }
        a(appLovinNativeAdImpl.getCustomTabsSettings(), customTabsSession);
    }

    private void a(final h1 h1Var, final CustomTabsSession customTabsSession) {
        a("client warmup", new Runnable() { // from class: com.dev47apps.obsdroidcam.qw
            @Override // java.lang.Runnable
            public final void run() {
                this.f19928hKqkFVOX.b(h1Var, customTabsSession);
            }
        });
    }

    private CustomTabsIntent a(com.applovin.impl.adview.a aVar, Activity activity) {
        com.applovin.impl.sdk.ad.b bVarG = aVar.g();
        return a(bVarG != null ? bVarG.getCustomTabsSettings() : null, bVarG != null ? bVarG.getCustomTabsHeaders() : Bundle.EMPTY, aVar.h(), activity);
    }

    private CustomTabsIntent a(AppLovinNativeAdImpl appLovinNativeAdImpl, Activity activity) {
        return a(appLovinNativeAdImpl.getCustomTabsSettings(), appLovinNativeAdImpl.getCustomTabsHeaders(), appLovinNativeAdImpl.getCustomTabsSession(), activity);
    }

    private CustomTabsIntent a(h1 h1Var, Bundle bundle, CustomTabsSession customTabsSession, Activity activity) {
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("CustomTabsManager", "Creating Custom Tabs intent");
        }
        CustomTabsIntent.Builder builder = new CustomTabsIntent.Builder(customTabsSession);
        if (((Boolean) this.a.a(z4.r7)).booleanValue()) {
            int i = R.anim.applovin_slide_up_animation;
            int i2 = R.anim.applovin_slide_down_animation;
            builder.m1713ixm(activity, i, i2);
            builder.m1706fZsNJMl(activity, i, i2);
        }
        if (h1Var != null) {
            Integer numH = h1Var.h();
            if (numH != null) {
                builder.m1715puWeUzyhK(new CustomTabColorSchemeParams.Builder().m1677EcrQTnpuWeUzy(numH.intValue()).m1678zyhKqkFVOX());
            }
            Integer numA = h1Var.a();
            if (numA != null) {
                builder.m1719jtfZsNJMlC(2, new CustomTabColorSchemeParams.Builder().m1677EcrQTnpuWeUzy(numA.intValue()).m1678zyhKqkFVOX());
            }
            Boolean boolI = h1Var.i();
            if (boolI != null) {
                builder.m1709lCixm(boolI.booleanValue());
            }
            Boolean boolG = h1Var.g();
            if (boolG != null) {
                builder.m1710DjtfZsNJMl(boolG.booleanValue());
            }
            Boolean boolC = h1Var.c();
            if (boolC != null) {
                builder.m1718zyhKq(boolC.booleanValue());
            }
            Integer numF = h1Var.f();
            if (numF != null) {
                builder.m1721OXoBRSAaYbL(numF.intValue());
            }
        }
        CustomTabsIntent customTabsIntentM1716zyhKqkFVOX = builder.m1716zyhKqkFVOX();
        if (h1Var != null) {
            String strD = h1Var.d();
            if (strD != null) {
                customTabsIntentM1716zyhKqkFVOX.f1937zyhKqkFVOX.putExtra("android.intent.extra.REFERRER", Uri.parse(strD));
            }
            if (!bundle.isEmpty()) {
                customTabsIntentM1716zyhKqkFVOX.f1937zyhKqkFVOX.putExtra("com.android.browser.headers", bundle);
            }
        }
        return customTabsIntentM1716zyhKqkFVOX;
    }

    private void a(Uri uri, Activity activity) {
        if (((Boolean) this.a.a(z4.s7)).booleanValue()) {
            n7.a(uri, activity, this.a);
        }
        AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_failure"), CollectionUtils.map("url", uri));
    }

    private boolean a(String str, Runnable runnable) {
        try {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Running operation: " + str);
            }
            runnable.run();
            this.a.Q();
            if (!com.applovin.impl.sdk.p.a()) {
                return true;
            }
            this.a.Q().a("CustomTabsManager", "Finished operation: " + str);
            return true;
        } catch (Throwable th) {
            this.a.Q();
            if (com.applovin.impl.sdk.p.a()) {
                this.a.Q().a("CustomTabsManager", "Failed to run operation: " + str, th);
            }
            this.a.E().a("CustomTabsManager", str, th);
            return false;
        }
    }
}
