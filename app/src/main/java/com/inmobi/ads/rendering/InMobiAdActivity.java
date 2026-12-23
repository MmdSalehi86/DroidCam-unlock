package com.inmobi.ads.rendering;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC1272u0;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.N;
import com.inmobi.ads.R;
import com.inmobi.ads.core.JI.hMPwF;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.AbstractC2619aa;
import com.inmobi.media.AbstractC2672cb;
import com.inmobi.media.AbstractC2757fj;
import com.inmobi.media.AbstractC2768g4;
import com.inmobi.media.AbstractC3274zi;
import com.inmobi.media.B;
import com.inmobi.media.Bi;
import com.inmobi.media.C;
import com.inmobi.media.C2618a9;
import com.inmobi.media.C2667c6;
import com.inmobi.media.C2693d6;
import com.inmobi.media.C2705di;
import com.inmobi.media.C2904lb;
import com.inmobi.media.C2971o0;
import com.inmobi.media.C3016pj;
import com.inmobi.media.C3027q4;
import com.inmobi.media.C3041qi;
import com.inmobi.media.C3053r5;
import com.inmobi.media.C3239y9;
import com.inmobi.media.C3263z7;
import com.inmobi.media.EnumC2964nj;
import com.inmobi.media.F5;
import com.inmobi.media.GestureDetectorOnGestureListenerC3222xi;
import com.inmobi.media.InterfaceC3213x9;
import com.inmobi.media.Jo;
import com.inmobi.media.N3;
import com.inmobi.media.Oi;
import com.inmobi.media.Q2;
import com.inmobi.media.R5;
import com.inmobi.media.V8;
import com.inmobi.media.Vf;
import com.inmobi.media.Wo;
import com.inmobi.media.X8;
import com.inmobi.media.Xb;
import com.inmobi.media.Y5;
import com.inmobi.media.Y8;
import com.inmobi.media.Yi;
import com.inmobi.media.Z8;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.Config;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/inmobi/ads/rendering/InMobiAdActivity;", "Landroid/app/Activity;", "<init>", "()V", "com/inmobi/media/Y8", "media_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class InMobiAdActivity extends Activity {
    public static final SparseArray t = new SparseArray();
    public static GestureDetectorOnGestureListenerC3222xi u;
    public X8 a;
    public V8 b;
    public GestureDetectorOnGestureListenerC3222xi c;
    public int d;
    public boolean e;
    public boolean f;
    public boolean g;
    public InterfaceC3213x9 h;
    public Wo i;
    public OnBackInvokedCallback j;
    public boolean k;
    public final InterfaceC2206gwGPDjtfZsNJM l = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(AbstractC0450bl.m19722EcrQTnpuWeUzy(null, 1, null).plus(C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB()));
    public InterfaceC0912m0 m;
    public boolean n;
    public boolean o;
    public RelativeLayout p;
    public FrameLayout q;
    public C2904lb r;
    public long s;

    public static final void a(InMobiAdActivity inMobiAdActivity) {
        inMobiAdActivity.c();
    }

    public static final boolean b(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        C2667c6 c2667c6;
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
        view.setBackgroundColor(-7829368);
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = inMobiAdActivity.c;
        if (gestureDetectorOnGestureListenerC3222xi != null && (c2667c6 = gestureDetectorOnGestureListenerC3222xi.E0) != null) {
            C2667c6.a(c2667c6, 6, true, null, 12);
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = inMobiAdActivity.c;
        if (gestureDetectorOnGestureListenerC3222xi2 != null) {
            gestureDetectorOnGestureListenerC3222xi2.reload();
        }
        return true;
    }

    public static final boolean c(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        C2667c6 c2667c6;
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
        view.setBackgroundColor(-7829368);
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = inMobiAdActivity.c;
        if (gestureDetectorOnGestureListenerC3222xi == null || !gestureDetectorOnGestureListenerC3222xi.canGoBack()) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = inMobiAdActivity.c;
            if (gestureDetectorOnGestureListenerC3222xi2 != null && (c2667c6 = gestureDetectorOnGestureListenerC3222xi2.E0) != null) {
                C2667c6.a(c2667c6, 5, true, null, 12);
            }
            inMobiAdActivity.e = true;
            inMobiAdActivity.b();
        } else {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi3 = inMobiAdActivity.c;
            if (gestureDetectorOnGestureListenerC3222xi3 != null) {
                gestureDetectorOnGestureListenerC3222xi3.goBack();
            }
        }
        return true;
    }

    public static final boolean d(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        if (motionEvent.getAction() != 1) {
            if (motionEvent.getAction() == 0) {
                view.setBackgroundColor(-16711681);
            }
            return true;
        }
        view.setBackgroundColor(-7829368);
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = inMobiAdActivity.c;
        if (gestureDetectorOnGestureListenerC3222xi2 != null && gestureDetectorOnGestureListenerC3222xi2.canGoForward() && (gestureDetectorOnGestureListenerC3222xi = inMobiAdActivity.c) != null) {
            gestureDetectorOnGestureListenerC3222xi.goForward();
        }
        return true;
    }

    @Override // android.app.Activity
    public final void onBackPressed() {
        c();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        N.m18278jtfZsNJMlC(configuration, "newConfig");
        InterfaceC3213x9 interfaceC3213x9 = this.h;
        if (interfaceC3213x9 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x9).c("InMobiAdActivity", "onConfigChanged");
        }
        super.onConfigurationChanged(configuration);
        X8 x8 = this.a;
        if (x8 != null) {
            x8.b();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x0155, code lost:
    
        r0 = null;
     */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(Bundle bundle) {
        C2904lb c2904lb;
        Config configA;
        String str;
        AbstractC3274zi abstractC3274zi;
        String str2;
        AdConfig adConfig;
        Object obj;
        super.onCreate(bundle);
        InterfaceC3213x9 interfaceC3213x9 = this.h;
        if (interfaceC3213x9 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x9).a("InMobiAdActivity", "onCreate called");
        }
        if (!AbstractC2757fj.d()) {
            b();
            InterfaceC3213x9 interfaceC3213x10 = this.h;
            if (interfaceC3213x10 != null) {
                N.m18281oBRSAaY("InMobiAdActivity", "TAG");
                ((C3239y9) interfaceC3213x10).b("InMobiAdActivity", "session not found. close");
            }
            Xb.a((byte) 2, "InMobi", "Session not found, AdActivity will be closed");
            return;
        }
        this.f = false;
        if (Build.VERSION.SDK_INT >= 29) {
            R5.c(this);
        }
        this.d = getIntent().getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_TYPE", 102);
        this.a = new X8(this);
        String stringExtra = getIntent().getStringExtra("loggerCacheKey");
        if (stringExtra != null) {
            HashMap map = Y8.a;
            N.m18278jtfZsNJMlC(stringExtra, "key");
            try {
                WeakReference weakReference = (WeakReference) Y8.a.get(stringExtra);
                obj = weakReference != null ? weakReference.get() : null;
                if (obj == null) {
                    obj = null;
                }
            } catch (ClassCastException unused) {
            }
            this.h = (InterfaceC3213x9) obj;
        }
        int i = this.d;
        if (i != 100) {
            if (i != 102) {
                return;
            }
            V8 v8 = new V8(this);
            InterfaceC3213x9 interfaceC3213x11 = this.h;
            if (interfaceC3213x11 != null) {
                N.m18278jtfZsNJMlC(interfaceC3213x11, "logger");
                v8.h = interfaceC3213x11;
            }
            X8 x8 = this.a;
            if (x8 == null) {
                N.m18280zyhKqkFVOX("orientationHandler");
                x8 = null;
            }
            x8.getClass();
            N.m18278jtfZsNJMlC(v8, "orientationListener");
            x8.b.add(v8);
            x8.a();
            this.b = v8;
            Intent intent = getIntent();
            N.m18281oBRSAaY(intent, "getIntent(...)");
            v8.a(intent, t);
            return;
        }
        String stringExtra2 = getIntent().getStringExtra("com.inmobi.ads.rendering.InMobiAdActivity.IN_APP_BROWSER_URL");
        long longExtra = getIntent().getLongExtra("placementId", Long.MIN_VALUE);
        long longExtra2 = getIntent().getLongExtra("viewTouchTimestamp", -1L);
        boolean booleanExtra = getIntent().getBooleanExtra("allowAutoRedirection", false);
        String stringExtra3 = getIntent().getStringExtra("impressionId");
        String stringExtra4 = getIntent().getStringExtra("creativeId");
        boolean booleanExtra2 = getIntent().getBooleanExtra("supportLockScreen", false);
        this.n = getIntent().getBooleanExtra("isImmersive", false);
        this.o = getIntent().getBooleanExtra("supportBrowserLoader", false);
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                c2904lb = (C2904lb) getIntent().getParcelableExtra("lpTelemetryControlInfo", C2904lb.class);
            } else {
                Parcelable parcelableExtra = getIntent().getParcelableExtra("lpTelemetryControlInfo");
                c2904lb = parcelableExtra instanceof C2904lb ? (C2904lb) parcelableExtra : null;
            }
        } catch (Exception unused2) {
        }
        this.r = c2904lb;
        if (booleanExtra2) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            getWindow().requestFeature(1);
            F5.a.getClass();
            if (Build.VERSION.SDK_INT >= 27) {
                setShowWhenLocked(true);
            } else {
                getWindow().addFlags(524288);
            }
        }
        AbstractC3274zi listener = GestureDetectorOnGestureListenerC3222xi.h1;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = u;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            listener = gestureDetectorOnGestureListenerC3222xi.getListener();
            configA = gestureDetectorOnGestureListenerC3222xi.getAdConfig();
        } else {
            C3027q4 c3027q4 = AbstractC2768g4.a;
            N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
            configA = AbstractC2768g4.a.a(AdConfig.class);
        }
        Config config = configA;
        AbstractC3274zi abstractC3274zi2 = listener;
        long j = longExtra2 + 4;
        try {
            InterfaceC3213x9 interfaceC3213x12 = this.h;
            Jo jo = new Jo(interfaceC3213x12);
            Yi yi = new Yi("default", "browser");
            if (config == null) {
                N.m18280zyhKqkFVOX("adConfig");
                adConfig = null;
            } else {
                adConfig = (AdConfig) config;
            }
            str = "InMobiAdActivity";
            str2 = "TAG";
            try {
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = new GestureDetectorOnGestureListenerC3222xi((Context) this, (byte) 1, (LinkedHashSet) null, stringExtra3, (String) null, j, (Bi) null, interfaceC3213x12, yi, jo, (C2971o0) null, adConfig, 164);
                this.c = gestureDetectorOnGestureListenerC3222xi2;
                gestureDetectorOnGestureListenerC3222xi2.setPlacementId(longExtra);
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi3 = this.c;
                if (gestureDetectorOnGestureListenerC3222xi3 != null) {
                    gestureDetectorOnGestureListenerC3222xi3.setCreativeId(stringExtra4);
                }
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi4 = this.c;
                if (gestureDetectorOnGestureListenerC3222xi4 != null) {
                    gestureDetectorOnGestureListenerC3222xi4.setAllowAutoRedirection(booleanExtra);
                }
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi5 = this.c;
                if (gestureDetectorOnGestureListenerC3222xi5 != null) {
                    abstractC3274zi = abstractC3274zi2;
                    try {
                        gestureDetectorOnGestureListenerC3222xi5.a(abstractC3274zi);
                    } catch (Exception e) {
                        e = e;
                        InterfaceC3213x9 interfaceC3213x13 = this.h;
                        if (interfaceC3213x13 != null) {
                            String str3 = str;
                            N.m18281oBRSAaY(str3, str2);
                            ((C3239y9) interfaceC3213x13).a(str3, "Exception while initializing In-App browser", e);
                        }
                        InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                        AbstractC2619aa.a(new Q2(e));
                        abstractC3274zi.c();
                        b();
                        return;
                    }
                } else {
                    abstractC3274zi = abstractC3274zi2;
                }
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi6 = this.c;
                if (gestureDetectorOnGestureListenerC3222xi6 != null) {
                    gestureDetectorOnGestureListenerC3222xi6.setLandingPageTelemetryControlInfoOnWebViewClient(this.r);
                }
                a(((AdConfig) config).getCustomBrowser().getInt());
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi7 = this.c;
                if (gestureDetectorOnGestureListenerC3222xi7 != null) {
                    gestureDetectorOnGestureListenerC3222xi7.setFullScreenActivityContext(this);
                }
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi8 = this.c;
                if (gestureDetectorOnGestureListenerC3222xi8 != null) {
                    N.m18273ixm(stringExtra2);
                    gestureDetectorOnGestureListenerC3222xi8.loadUrl(stringExtra2);
                }
                X8 x9 = this.a;
                if (x9 == null) {
                    N.m18280zyhKqkFVOX("orientationHandler");
                    x9 = null;
                }
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi9 = this.c;
                N.m18273ixm(gestureDetectorOnGestureListenerC3222xi9);
                x9.getClass();
                N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi9, "orientationListener");
                x9.b.add(gestureDetectorOnGestureListenerC3222xi9);
                x9.a();
            } catch (Exception e2) {
                e = e2;
                abstractC3274zi = abstractC3274zi2;
            }
        } catch (Exception e3) {
            e = e3;
            str = "InMobiAdActivity";
            abstractC3274zi = abstractC3274zi2;
            str2 = "TAG";
        }
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z) {
        V8 v8;
        X8 x8;
        InterfaceC3213x9 interfaceC3213x9 = this.h;
        if (interfaceC3213x9 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x9).c("InMobiAdActivity", "multiWindow mode - " + z);
        }
        super.onMultiWindowModeChanged(z);
        if (z || (v8 = this.b) == null) {
            return;
        }
        C c = v8.b;
        Vf orientationProperties = (c == null || !(c instanceof GestureDetectorOnGestureListenerC3222xi)) ? null : ((GestureDetectorOnGestureListenerC3222xi) c).getOrientationProperties();
        if (orientationProperties == null || (x8 = this.a) == null) {
            return;
        }
        x8.a(orientationProperties);
    }

    @Override // android.app.Activity
    public final void onNewIntent(Intent intent) {
        N.m18278jtfZsNJMlC(intent, "intent");
        InterfaceC3213x9 interfaceC3213x9 = this.h;
        if (interfaceC3213x9 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x9).c("InMobiAdActivity", "onNewIntent");
        }
        super.onNewIntent(intent);
        this.f = false;
        this.c = null;
        setIntent(intent);
        V8 v8 = this.b;
        if (v8 != null) {
            SparseArray sparseArray = t;
            N.m18278jtfZsNJMlC(intent, "intent");
            N.m18278jtfZsNJMlC(sparseArray, "adContainers");
            v8.a(intent, sparseArray);
            C3263z7 c3263z7 = v8.c;
            if (c3263z7 != null) {
                c3263z7.e();
            }
        }
    }

    @Override // android.app.Activity
    public final void onPause() {
        V8 v8;
        super.onPause();
        int i = this.d;
        if (100 == i) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = u;
            if (gestureDetectorOnGestureListenerC3222xi != null) {
                GestureDetectorOnGestureListenerC3222xi.g1.getClass();
                gestureDetectorOnGestureListenerC3222xi.c(C2705di.a("IN_CUSTOM_BROWSER", "onHidden"));
                return;
            }
            return;
        }
        if (102 != i || (v8 = this.b) == null || v8.e == null) {
            return;
        }
        GestureDetectorOnGestureListenerC3222xi.g1.getClass();
        v8.a(C2705di.a("IN_CUSTOM_EXPAND", "onHidden"));
    }

    @Override // android.app.Activity
    public final void onResume() {
        C3263z7 c3263z7;
        B fullScreenEventsListener;
        InterfaceC3213x9 interfaceC3213x9 = this.h;
        if (interfaceC3213x9 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x9).c("InMobiAdActivity", "onResume");
        }
        super.onResume();
        if (this.e) {
            return;
        }
        int i = this.d;
        if (100 == i) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.c;
            if (gestureDetectorOnGestureListenerC3222xi != null && (fullScreenEventsListener = gestureDetectorOnGestureListenerC3222xi.getFullScreenEventsListener()) != null) {
                try {
                    if (!this.f) {
                        this.f = true;
                        ((C3041qi) fullScreenEventsListener).b();
                    }
                } catch (Exception unused) {
                }
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = u;
            if (gestureDetectorOnGestureListenerC3222xi2 != null) {
                GestureDetectorOnGestureListenerC3222xi.g1.getClass();
                gestureDetectorOnGestureListenerC3222xi2.c(C2705di.a("IN_CUSTOM_BROWSER", "onVisible"));
                return;
            }
            return;
        }
        if (102 == i) {
            V8 v8 = this.b;
            if (v8 != null && (c3263z7 = v8.c) != null && !c3263z7.h) {
                try {
                    c3263z7.h = true;
                    B fullScreenEventsListener2 = c3263z7.f.getFullScreenEventsListener();
                    if (fullScreenEventsListener2 != null) {
                        ((C3041qi) fullScreenEventsListener2).b();
                    }
                } catch (Exception unused2) {
                }
            }
            V8 v9 = this.b;
            if (v9 == null || v9.e == null) {
                return;
            }
            GestureDetectorOnGestureListenerC3222xi.g1.getClass();
            v9.a(C2705di.a("IN_CUSTOM_EXPAND", "onVisible"));
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        V8 v8;
        Window window;
        InterfaceC3213x9 interfaceC3213x9 = this.h;
        if (interfaceC3213x9 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x9).c("InMobiAdActivity", "onStart");
        }
        super.onStart();
        F5.a.getClass();
        if (Build.VERSION.SDK_INT >= 33) {
            if (this.j == null) {
                this.j = new OnBackInvokedCallback() { // from class: com.dev47apps.obsdroidcam.㴉ú㾗lᅠþᕄùᣤò㥶ÿᣒC㷓µᛗñᕖå㰦i㬤xᴓm㓤Ëᬬëჽៗᑶᘵ㝹ᬌ
                    public final void onBackInvoked() {
                        InMobiAdActivity.a(this.f23360zyhKqkFVOX);
                    }
                };
            }
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            OnBackInvokedCallback onBackInvokedCallback = this.j;
            if (onBackInvokedCallback == null) {
                N.m18280zyhKqkFVOX("backInvokedCallback");
                onBackInvokedCallback = null;
            }
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, onBackInvokedCallback);
        }
        if (this.e || 102 != this.d || (v8 = this.b) == null) {
            return;
        }
        C3263z7 c3263z7 = v8.c;
        if (c3263z7 != null) {
            c3263z7.e();
        }
        C c = v8.b;
        if (c != null) {
            if ((c instanceof GestureDetectorOnGestureListenerC3222xi ? ((GestureDetectorOnGestureListenerC3222xi) c).X0 : false) && !F5.t() && F5.w()) {
                Object obj = v8.a.get();
                InMobiAdActivity inMobiAdActivity = obj instanceof InMobiAdActivity ? (InMobiAdActivity) obj : null;
                if (inMobiAdActivity == null || (window = inMobiAdActivity.getWindow()) == null) {
                    return;
                }
                window.getDecorView().setSystemUiVisibility(5638);
            }
        }
    }

    @Override // android.app.Activity
    public final void onStop() {
        InterfaceC3213x9 interfaceC3213x9 = this.h;
        if (interfaceC3213x9 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x9).c("InMobiAdActivity", "onStop");
        }
        super.onStop();
        F5.a.getClass();
        if (Build.VERSION.SDK_INT >= 33 && this.j != null) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            OnBackInvokedCallback onBackInvokedCallback = this.j;
            if (onBackInvokedCallback == null) {
                N.m18280zyhKqkFVOX("backInvokedCallback");
                onBackInvokedCallback = null;
            }
            onBackInvokedDispatcher.unregisterOnBackInvokedCallback(onBackInvokedCallback);
        }
        if (this.d == 100) {
            a("ACTIVITY_STOP");
        }
    }

    public final void a(AdConfig.FormatCustomBrowserConfig formatCustomBrowserConfig) {
        View viewInflate = getLayoutInflater().inflate(R.layout.inmobi_in_app_browser_activity, (ViewGroup) null);
        if (viewInflate == null) {
            return;
        }
        this.p = (RelativeLayout) viewInflate.findViewById(R.id.inmobi_in_app_browser_webview_container);
        this.q = (FrameLayout) viewInflate.findViewById(R.id.inmobi_in_app_browser_loader_overlay);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(10);
        layoutParams.addRule(2, R.id.inmobi_in_app_browser_bottom_bar);
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.addView(this.c, layoutParams);
            a(viewGroup);
            long loaderTimeout = formatCustomBrowserConfig.getLoaderTimeout();
            if (!this.o || loaderTimeout <= 0) {
                FrameLayout frameLayout = this.q;
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
            } else {
                viewGroup.setVisibility(8);
                FrameLayout frameLayout2 = this.q;
                if (frameLayout2 != null) {
                    frameLayout2.setVisibility(0);
                }
                this.k = true;
                if (this.n) {
                    Window window = getWindow();
                    N.m18281oBRSAaY(window, "getWindow(...)");
                    InterfaceC1049p2 interfaceC1049p2 = Oi.a;
                    N.m18278jtfZsNJMlC(window, "<this>");
                    F5.a.getClass();
                    if (F5.t()) {
                        Oi.a(window, 3);
                    } else if (F5.r()) {
                        Oi.a(window, 1);
                    }
                    Window window2 = getWindow();
                    N.m18281oBRSAaY(window2, "getWindow(...)");
                    Oi.a(window2);
                }
                this.s = SystemClock.elapsedRealtime();
                AbstractC2672cb.a("InAppBrowserLoaderShown", this.r, (String) null, (Long) null);
                long loaderTimeout2 = formatCustomBrowserConfig.getLoaderTimeout();
                if (this.k) {
                    a();
                    this.m = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.l, null, null, new C2618a9(loaderTimeout2, this, null), 3, null);
                }
            }
        }
        setContentView(viewInflate);
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        V8 v8;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi;
        C2667c6 c2667c6;
        B fullScreenEventsListener;
        InterfaceC3213x9 interfaceC3213x9 = this.h;
        if (interfaceC3213x9 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x9).c("InMobiAdActivity", "onDestroy");
        }
        int i = this.d;
        if (100 == i) {
            a();
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi2 = u;
            if (gestureDetectorOnGestureListenerC3222xi2 != null) {
                GestureDetectorOnGestureListenerC3222xi.g1.getClass();
                gestureDetectorOnGestureListenerC3222xi2.c(C2705di.a(hMPwF.Xshm, "onClose"));
            }
            u = null;
        } else if (102 == i && (v8 = this.b) != null && v8.e != null) {
            GestureDetectorOnGestureListenerC3222xi.g1.getClass();
            v8.a(C2705di.a("IN_CUSTOM_EXPAND", "onClose"));
        }
        if (this.e) {
            int i2 = this.d;
            if (100 == i2) {
                GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi3 = this.c;
                if (gestureDetectorOnGestureListenerC3222xi3 != null && (fullScreenEventsListener = gestureDetectorOnGestureListenerC3222xi3.getFullScreenEventsListener()) != null) {
                    try {
                        C3041qi c3041qi = (C3041qi) fullScreenEventsListener;
                        InterfaceC3213x9 interfaceC3213x10 = c3041qi.a.i;
                        if (interfaceC3213x10 != null) {
                            String str = GestureDetectorOnGestureListenerC3222xi.i1;
                            N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
                            ((C3239y9) interfaceC3213x10).a(str, "onAdScreenDismissed");
                        }
                        if (N.m18265EcrQTnpuWeUzy("Default", c3041qi.a.getViewState())) {
                            c3041qi.a.setAndUpdateViewState("Hidden");
                        }
                        c3041qi.a.W();
                        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi4 = this.c;
                        N.m18273ixm(gestureDetectorOnGestureListenerC3222xi4);
                        gestureDetectorOnGestureListenerC3222xi4.b();
                        X8 x8 = this.a;
                        if (x8 == null) {
                            N.m18280zyhKqkFVOX("orientationHandler");
                            x8 = null;
                        }
                        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi5 = this.c;
                        N.m18273ixm(gestureDetectorOnGestureListenerC3222xi5);
                        x8.getClass();
                        N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi5, "orientationListener");
                        x8.b.remove(gestureDetectorOnGestureListenerC3222xi5);
                        x8.a();
                        this.c = null;
                    } catch (Exception unused) {
                    }
                }
            } else if (102 == i2) {
                V8 v9 = this.b;
                if (v9 != null) {
                    X8 x9 = this.a;
                    if (x9 == null) {
                        N.m18280zyhKqkFVOX("orientationHandler");
                        x9 = null;
                    }
                    x9.getClass();
                    N.m18278jtfZsNJMlC(v9, "orientationListener");
                    x9.b.remove(v9);
                    x9.a();
                    C3263z7 c3263z7 = v9.c;
                    if (c3263z7 != null) {
                        c3263z7.b();
                    }
                    RelativeLayout relativeLayout = v9.d;
                    if (relativeLayout != null) {
                        relativeLayout.removeAllViews();
                    }
                    Y5 y5 = v9.e;
                    if (y5 != null) {
                        C2693d6 c2693d6 = y5.c;
                        if (c2693d6 != null) {
                            c2693d6.destroy();
                        }
                        y5.c = null;
                        y5.d = null;
                        y5.e = null;
                        Wo wo = y5.g;
                        if (wo != null) {
                            wo.a();
                        }
                        y5.removeAllViews();
                    }
                    v9.a.clear();
                    v9.b = null;
                    v9.c = null;
                    v9.d = null;
                    v9.e = null;
                }
                this.b = null;
            }
        } else {
            int i3 = this.d;
            if (100 != i3 && 102 == i3) {
                V8 v10 = this.b;
                if (v10 != null) {
                    X8 x10 = this.a;
                    if (x10 == null) {
                        N.m18280zyhKqkFVOX("orientationHandler");
                        x10 = null;
                    }
                    x10.getClass();
                    N.m18278jtfZsNJMlC(v10, "orientationListener");
                    x10.b.remove(v10);
                    x10.a();
                    C3263z7 c3263z8 = v10.c;
                    if (c3263z8 != null) {
                        c3263z8.b();
                    }
                    RelativeLayout relativeLayout2 = v10.d;
                    if (relativeLayout2 != null) {
                        relativeLayout2.removeAllViews();
                    }
                    Y5 y6 = v10.e;
                    if (y6 != null) {
                        C2693d6 c2693d7 = y6.c;
                        if (c2693d7 != null) {
                            c2693d7.destroy();
                        }
                        y6.c = null;
                        y6.d = null;
                        y6.e = null;
                        Wo wo2 = y6.g;
                        if (wo2 != null) {
                            wo2.a();
                        }
                        y6.removeAllViews();
                    }
                    v10.a.clear();
                    v10.b = null;
                    v10.c = null;
                    v10.d = null;
                    v10.e = null;
                }
                this.b = null;
            }
            if (100 == this.d && (gestureDetectorOnGestureListenerC3222xi = this.c) != null && (c2667c6 = gestureDetectorOnGestureListenerC3222xi.E0) != null) {
                C2667c6.a(c2667c6, 9, true, null, 12);
                C3016pj c3016pj = c2667c6.m;
                if (!c3016pj.f && c3016pj.a > 0) {
                    c3016pj.f = true;
                    c3016pj.g = EnumC2964nj.DONE;
                    c3016pj.a();
                }
                AbstractC2145VOXoBRSAa.m25058ixm(c3016pj.d, null, 1, null);
            }
        }
        Wo wo3 = this.i;
        if (wo3 != null) {
            wo3.a();
        }
        this.i = null;
        AbstractC2145VOXoBRSAa.m25058ixm(this.l, null, 1, null);
        super.onDestroy();
    }

    public final void b() {
        if (isTaskRoot()) {
            F5.a.getClass();
            if (F5.x()) {
                finishAndRemoveTask();
                return;
            }
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onMultiWindowModeChanged(boolean z, Configuration configuration) {
        N.m18278jtfZsNJMlC(configuration, "newConfig");
        super.onMultiWindowModeChanged(z, configuration);
        onMultiWindowModeChanged(z);
    }

    public final void c() {
        C2667c6 c2667c6;
        C3263z7 c3263z7;
        InterfaceC3213x9 interfaceC3213x9 = this.h;
        if (interfaceC3213x9 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x9).c("InMobiAdActivity", "onBackPressed");
        }
        int i = this.d;
        if (i == 102) {
            InterfaceC3213x9 interfaceC3213x10 = this.h;
            if (interfaceC3213x10 != null) {
                N.m18281oBRSAaY("InMobiAdActivity", "TAG");
                ((C3239y9) interfaceC3213x10).c("InMobiAdActivity", "back pressed on ad");
            }
            V8 v8 = this.b;
            if (v8 == null || (c3263z7 = v8.c) == null) {
                return;
            }
            c3263z7.a();
            return;
        }
        if (i != 100 || this.k) {
            return;
        }
        InterfaceC3213x9 interfaceC3213x11 = this.h;
        if (interfaceC3213x11 != null) {
            N.m18281oBRSAaY("InMobiAdActivity", "TAG");
            ((C3239y9) interfaceC3213x11).c("InMobiAdActivity", "back pressed in browser");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.c;
        if (gestureDetectorOnGestureListenerC3222xi != null && (c2667c6 = gestureDetectorOnGestureListenerC3222xi.E0) != null) {
            C2667c6.a(c2667c6, 7, true, null, 12);
        }
        this.e = true;
        b();
    }

    public final void a(String str) {
        C2667c6 c2667c6;
        C3016pj c3016pj;
        boolean z;
        N.m18278jtfZsNJMlC(str, "reason");
        if (this.k) {
            InterfaceC3213x9 interfaceC3213x9 = this.h;
            if (interfaceC3213x9 != null) {
                N.m18281oBRSAaY("InMobiAdActivity", IlwauBJaofeFM.akxvcOEcN);
                ((C3239y9) interfaceC3213x9).a("InMobiAdActivity", "hideLoaderAndShowWebView reason=" + str);
            }
            FrameLayout frameLayout = this.q;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            RelativeLayout relativeLayout = this.p;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            if (this.n) {
                Window window = getWindow();
                N.m18281oBRSAaY(window, "getWindow(...)");
                Oi.b(window);
                Window window2 = getWindow();
                N.m18281oBRSAaY(window2, "getWindow(...)");
                Oi.c(window2);
            }
            this.k = false;
            a();
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.c;
            if (gestureDetectorOnGestureListenerC3222xi != null && (c2667c6 = gestureDetectorOnGestureListenerC3222xi.E0) != null && !(z = (c3016pj = c2667c6.m).f) && !z && c3016pj.a > 0) {
                c3016pj.f = true;
                c3016pj.g = EnumC2964nj.DONE;
                c3016pj.a();
            }
            AbstractC2672cb.a("InAppBrowserLoaderHidden", this.r, str, Long.valueOf(SystemClock.elapsedRealtime() - this.s));
        }
    }

    public final void a() {
        try {
            InterfaceC0912m0 interfaceC0912m0 = this.m;
            if (interfaceC0912m0 != null) {
                AbstractC1272u0.m21557qkFVOXoBRSAaY(interfaceC0912m0);
            }
            InterfaceC0912m0 interfaceC0912m1 = this.m;
            if (interfaceC0912m1 != null) {
                InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m1, null, 1, null);
            }
        } catch (Exception unused) {
        }
        this.m = null;
    }

    public final void a(ViewGroup viewGroup) {
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) viewGroup.findViewById(R.id.inmobi_in_app_browser_bottom_bar)).getLayoutParams();
        N.m18267RSAaYb(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        if (N3.a(this)) {
            Wo wo = this.i;
            if (wo != null) {
                wo.a();
            }
            this.i = new Wo(this, new Z8(layoutParams2), this.h);
        }
        C3053r5 c3053r5 = new C3053r5(this, (byte) 2, this.h);
        c3053r5.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.ᰉbỖÓ㓠L㫤dỹHẋìᠬgጚwᐁáᗤG㠯PᝏD㐐jዷÇ㘱tᛟâ㥽Ûㅏf㷳ÁᄻàⴥZኤè㓗Ù㰓sᔔNᘟJ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return InMobiAdActivity.a(this.f21552hKqkFVOX, view, motionEvent);
            }
        });
        C3053r5 c3053r6 = new C3053r5(this, (byte) 3, this.h);
        c3053r6.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.Ḽß㠚v㼖Iᔽó㜽ÊᦠÜፖÆᲤª㯓ºᴋEᦺcᒿr㺺î㜳Q㙭øᙒTᑷnῊÌ㦡p㼭uᅼW㐀õᕷeᙇUᪧÈ㸺ÉḡÚᆁz㸾ûⱮy㥦ÅᴡÃ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return InMobiAdActivity.b(this.f21692hKqkFVOX, view, motionEvent);
            }
        });
        C3053r5 c3053r7 = new C3053r5(this, (byte) 4, this.h);
        c3053r7.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.ᱡÄ㪙ïⰏÝညhᴾôⱒK㜌ÏあÂ㥓q㼜ÍⅢkⲽF㐉VὒçᆀO㚵ÕὗØቱX㰀Þⶓö㸿Ò㖗äㄮoㅩBᓯíᒃü㻧ÎᛁÔ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return InMobiAdActivity.c(this.f21557hKqkFVOX, view, motionEvent);
            }
        });
        C3053r5 c3053r8 = new C3053r5(this, (byte) 6, this.h);
        c3053r8.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.ᶚù㻖ò㡖ÿᳫCᇢµ㪊ñㆤå㕒i㧖x㫨mቤËẁëⱬᶍ㕙㹡㴕Ẏᆲ㷽ᴌ㛅㙴ᢋⶑᇠ㮈ᔓ
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return InMobiAdActivity.d(this.f21671hKqkFVOX, view, motionEvent);
            }
        });
        try {
            ((FrameLayout) viewGroup.findViewById(R.id.inmobi_in_app_browser_close_slot)).addView(c3053r5);
            ((FrameLayout) viewGroup.findViewById(R.id.inmobi_in_app_browser_refresh_slot)).addView(c3053r6);
            ((FrameLayout) viewGroup.findViewById(R.id.inmobi_in_app_browser_back_slot)).addView(c3053r7);
            ((FrameLayout) viewGroup.findViewById(R.id.inmobi_in_app_browser_forward_slot)).addView(c3053r8);
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x9 = this.h;
            if (interfaceC3213x9 != null) {
                N.m18281oBRSAaY("InMobiAdActivity", "TAG");
                ((C3239y9) interfaceC3213x9).a("InMobiAdActivity", "Error setting up bottom bar buttons", e);
            }
        }
    }

    public static final boolean a(InMobiAdActivity inMobiAdActivity, View view, MotionEvent motionEvent) {
        C2667c6 c2667c6;
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = inMobiAdActivity.c;
            if (gestureDetectorOnGestureListenerC3222xi != null && (c2667c6 = gestureDetectorOnGestureListenerC3222xi.E0) != null) {
                C2667c6.a(c2667c6, 5, true, null, 12);
            }
            inMobiAdActivity.e = true;
            inMobiAdActivity.b();
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }
}
