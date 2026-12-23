package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Intent;
import android.util.SparseArray;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1322v5;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.inmobi.ads.rendering.InMobiAdActivity;
import java.lang.ref.WeakReference;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class V8 implements Wf {
    public final WeakReference a;
    public C b;
    public C3263z7 c;
    public RelativeLayout d;
    public Y5 e;
    public Tf f;
    public float g;
    public InterfaceC3213x9 h;
    public final U8 i;
    public final T8 j;

    public V8(InMobiAdActivity inMobiAdActivity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdActivity, "activity");
        this.a = new WeakReference(inMobiAdActivity);
        this.f = Uf.a(R5.g());
        this.g = 1.0f;
        this.i = new U8(this);
        this.j = new T8(this);
    }

    public final void a(Intent intent, SparseArray sparseArray) {
        Y5 y5;
        Window window;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(intent, "intent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(sparseArray, "adContainers");
        if (!intent.hasExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX")) {
            Activity activity = (Activity) this.a.get();
            if (activity instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity).b();
                return;
            }
            return;
        }
        C c = (C) sparseArray.get(intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_INDEX", -1));
        if (c == null) {
            Activity activity2 = (Activity) this.a.get();
            if (activity2 instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity2).b();
                return;
            }
            return;
        }
        int intExtra = intent.getIntExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_CONTAINER_TYPE", 0);
        if (intExtra == 0) {
            B fullScreenEventsListener = ((GestureDetectorOnGestureListenerC3222xi) c).getFullScreenEventsListener();
            if (fullScreenEventsListener != null) {
                ((C3041qi) fullScreenEventsListener).a();
            }
            Activity activity3 = (Activity) this.a.get();
            if (activity3 instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity3).b();
                return;
            }
            return;
        }
        if (intent.getBooleanExtra("com.inmobi.ads.rendering.InMobiAdActivity.EXTRA_AD_ACTIVITY_IS_FULL_SCREEN", false) && (this.a.get() instanceof InMobiAdActivity)) {
            Object obj = this.a.get();
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
            if (!((InMobiAdActivity) obj).g) {
                Object obj2 = this.a.get();
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(obj2, "null cannot be cast to non-null type com.inmobi.ads.rendering.InMobiAdActivity");
                ((InMobiAdActivity) obj2).g = true;
                if (!(c instanceof GestureDetectorOnGestureListenerC3222xi) ? false : ((GestureDetectorOnGestureListenerC3222xi) c).X0) {
                    InterfaceC3213x9 interfaceC3213x9 = this.h;
                    if (interfaceC3213x9 != null) {
                        ((C3239y9) interfaceC3213x9).a("InMobiActivityViewHandler", "showInImmersiveMode");
                    }
                    Object obj3 = this.a.get();
                    InMobiAdActivity inMobiAdActivity = obj3 instanceof InMobiAdActivity ? (InMobiAdActivity) obj3 : null;
                    if (inMobiAdActivity != null && (window = inMobiAdActivity.getWindow()) != null) {
                        F5.a.getClass();
                        if (F5.t()) {
                            WindowManager.LayoutParams attributes = window.getAttributes();
                            attributes.layoutInDisplayCutoutMode = 3;
                            window.setAttributes(attributes);
                            WindowCompat.m5179EcrQTnpuWeUzy(window, false);
                        } else if (F5.r()) {
                            WindowManager.LayoutParams attributes2 = window.getAttributes();
                            attributes2.layoutInDisplayCutoutMode = 1;
                            window.setAttributes(attributes2);
                            WindowCompat.m5179EcrQTnpuWeUzy(window, false);
                        }
                        if (F5.t()) {
                            WindowInsetsControllerCompat windowInsetsControllerCompatM5180zyhKqkFVOX = WindowCompat.m5180zyhKqkFVOX(window, window.getDecorView());
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(windowInsetsControllerCompatM5180zyhKqkFVOX, "getInsetsController(...)");
                            windowInsetsControllerCompatM5180zyhKqkFVOX.m5294RSAaYb(2);
                            windowInsetsControllerCompatM5180zyhKqkFVOX.m5296zyhKqkFVOX(WindowInsetsCompat.Type.m5288jtfZsNJMlC());
                            windowInsetsControllerCompatM5180zyhKqkFVOX.m5296zyhKqkFVOX(WindowInsetsCompat.Type.m5287zyhKqkFVOX());
                        } else if (F5.w()) {
                            window.getDecorView().setSystemUiVisibility(5638);
                        }
                    }
                } else {
                    Activity activity4 = (Activity) this.a.get();
                    if (activity4 != null) {
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity4, "<this>");
                        try {
                            activity4.requestWindowFeature(1);
                            activity4.getWindow().setFlags(Segment.SHARE_MINIMUM, Segment.SHARE_MINIMUM);
                        } catch (Exception unused) {
                        }
                    }
                }
            }
        }
        if ((200 == intExtra && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("html", ((GestureDetectorOnGestureListenerC3222xi) c).getMarkupType())) || ((202 == intExtra && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("htmlUrl", ((GestureDetectorOnGestureListenerC3222xi) c).getMarkupType())) || (201 == intExtra && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("inmobiJson", ((GestureDetectorOnGestureListenerC3222xi) c).getMarkupType())))) {
            B fullScreenEventsListener2 = ((GestureDetectorOnGestureListenerC3222xi) c).getFullScreenEventsListener();
            if (fullScreenEventsListener2 != null) {
                ((C3041qi) fullScreenEventsListener2).a();
            }
            Activity activity5 = (Activity) this.a.get();
            if (activity5 instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity5).b();
                return;
            }
            return;
        }
        try {
            this.b = c;
            ((GestureDetectorOnGestureListenerC3222xi) c).setFullScreenActivityContext((Activity) this.a.get());
            a();
            Activity activity6 = (Activity) this.a.get();
            if (activity6 != null) {
                RelativeLayout relativeLayout = new RelativeLayout(activity6);
                relativeLayout.setId(65534);
                this.d = relativeLayout;
            }
            a(c);
            C3263z7 c3263z7 = this.c;
            if (c3263z7 != null) {
                c3263z7.d();
            }
            Activity activity7 = (Activity) this.a.get();
            if (activity7 != null) {
                FrameLayout frameLayout = (FrameLayout) activity7.findViewById(R.id.content);
                RelativeLayout relativeLayout2 = frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null;
                RelativeLayout relativeLayout3 = this.d;
                if (relativeLayout3 != null && relativeLayout2 != null) {
                    RelativeLayout relativeLayout4 = (RelativeLayout) relativeLayout2.findViewById(65534);
                    if (relativeLayout4 != null) {
                        relativeLayout2.removeView(relativeLayout4);
                    }
                    relativeLayout2.addView(relativeLayout3);
                    C3263z7 c3263z8 = this.c;
                    if (c3263z8 != null) {
                        c3263z8.c();
                    }
                }
            }
            if (c instanceof GestureDetectorOnGestureListenerC3222xi) {
                ((GestureDetectorOnGestureListenerC3222xi) c).setEmbeddedBrowserJsCallbacks(this.j);
            }
            if (!(c instanceof GestureDetectorOnGestureListenerC3222xi) || (y5 = this.e) == null) {
                return;
            }
            y5.setUserLeftApplicationListener(((GestureDetectorOnGestureListenerC3222xi) c).getListener());
        } catch (Exception e) {
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) c;
            gestureDetectorOnGestureListenerC3222xi.setFullScreenActivityContext(null);
            B fullScreenEventsListener3 = gestureDetectorOnGestureListenerC3222xi.getFullScreenEventsListener();
            if (fullScreenEventsListener3 != null) {
                ((C3041qi) fullScreenEventsListener3).a();
            }
            Activity activity8 = (Activity) this.a.get();
            if (activity8 instanceof InMobiAdActivity) {
                ((InMobiAdActivity) activity8).b();
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }

    public final void b(Tf tf) {
        Objects.toString(tf);
        this.f = tf;
    }

    public final void c() {
        try {
            final Y5 y5 = this.e;
            if (y5 != null) {
                ViewParent parent = y5.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(y5);
                }
                ViewParent parent2 = y5.getParent();
                ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                if (viewGroup2 != null) {
                    viewGroup2.post(new Runnable() { // from class: com.dev47apps.obsdroidcam.Mp
                        @Override // java.lang.Runnable
                        public final void run() {
                            com.inmobi.media.V8.a(y5);
                        }
                    });
                }
            }
            Y5 y6 = this.e;
            if (y6 != null) {
                C2693d6 c2693d6 = y6.c;
                if (c2693d6 != null) {
                    c2693d6.destroy();
                }
                y6.c = null;
                y6.d = null;
                y6.e = null;
                Wo wo = y6.g;
                if (wo != null) {
                    wo.a();
                }
                y6.removeAllViews();
            }
            this.e = null;
            GestureDetectorOnGestureListenerC3222xi.g1.getClass();
            a(C2705di.a("IN_CUSTOM_EXPAND", "onClose"));
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b  */
    public final void b() {
        T5 t5D;
        Activity activity;
        if (this.e == null) {
            return;
        }
        C c = this.b;
        if (c != null) {
            if ((!(c instanceof GestureDetectorOnGestureListenerC3222xi) ? false : ((GestureDetectorOnGestureListenerC3222xi) c).X0) || ((activity = (Activity) this.a.get()) != null && N3.a(activity))) {
                t5D = R5.h();
            } else {
                t5D = R5.d();
            }
        } else {
            t5D = R5.d();
        }
        float f = t5D.a;
        float f2 = t5D.c;
        float f3 = f * f2;
        float f4 = t5D.b * f2;
        if (Uf.b(this.f)) {
            a(AbstractC1322v5.m21637EcrQTnpuWeUzy((1 - this.g) * f3), -1);
        } else {
            a(-1, AbstractC1322v5.m21637EcrQTnpuWeUzy((1 - this.g) * f4));
        }
    }

    public final void a() {
        Activity activity = (Activity) this.a.get();
        if (activity == null) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.content);
        if ((frameLayout != null ? (RelativeLayout) frameLayout.findViewById(65519) : null) != null) {
            return;
        }
        RelativeLayout relativeLayout = new RelativeLayout(activity);
        relativeLayout.setId(65519);
        relativeLayout.setBackgroundColor(0);
        frameLayout.removeAllViews();
        frameLayout.addView(relativeLayout, new RelativeLayout.LayoutParams(-1, -1));
    }

    public final void a(C c) {
        RelativeLayout relativeLayout;
        if (((Activity) this.a.get()) == null || (relativeLayout = this.d) == null) {
            return;
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = (GestureDetectorOnGestureListenerC3222xi) c;
        String markupType = gestureDetectorOnGestureListenerC3222xi.getMarkupType();
        if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(markupType, "html") && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(markupType, "htmlUrl")) {
            throw new IllegalArgumentException("InMobiActivityViewHandler: Unknown Markup type");
        }
        C3263z7 c3263z7 = new C3263z7(this.a, gestureDetectorOnGestureListenerC3222xi, relativeLayout);
        this.c = c3263z7;
        c3263z7.a(this.f);
        c3263z7.c = this.g;
        c3263z7.d = gestureDetectorOnGestureListenerC3222xi.X0;
    }

    public final void a(JSONObject jSONObject) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
        C c = this.b;
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = c instanceof GestureDetectorOnGestureListenerC3222xi ? (GestureDetectorOnGestureListenerC3222xi) c : null;
        if (gestureDetectorOnGestureListenerC3222xi != null) {
            gestureDetectorOnGestureListenerC3222xi.c(jSONObject);
        }
    }

    @Override // com.inmobi.media.Wf
    public final void a(Tf tf) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(tf, "orientation");
        if (((Activity) this.a.get()) == null) {
            return;
        }
        C3263z7 c3263z7 = this.c;
        if (c3263z7 != null) {
            c3263z7.a(tf);
        }
        Tf tf2 = this.f;
        if (tf2 != tf && Uf.b(tf2) != Uf.b(tf)) {
            b(tf);
            C3263z7 c3263z8 = this.c;
            if (c3263z8 != null) {
                c3263z8.c();
            }
            b();
            return;
        }
        b(tf);
    }

    public static final void a(V8 v8) {
        v8.g = 1.0f;
        C3263z7 c3263z7 = v8.c;
        if (c3263z7 != null) {
            c3263z7.c = 1.0f;
            c3263z7.c();
        }
        Y5 y5 = v8.e;
        if (y5 != null) {
            y5.setLayoutParams(new RelativeLayout.LayoutParams(0, 0));
        }
        v8.c();
    }

    public static final void a(Y5 y5) {
        y5.getParent().requestLayout();
    }

    public final void a(int i, int i2) {
        RelativeLayout.LayoutParams layoutParams;
        Activity activity = (Activity) this.a.get();
        if (activity == null) {
            return;
        }
        Uf.b(this.f);
        if (Uf.b(this.f)) {
            layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(11);
        } else {
            layoutParams = new RelativeLayout.LayoutParams(i, i2);
            layoutParams.addRule(12);
        }
        RelativeLayout relativeLayout = (RelativeLayout) ((FrameLayout) activity.findViewById(R.id.content)).findViewById(65519);
        com.dev47apps.obsdroidcam.N.m18273ixm(relativeLayout);
        if (((RelativeLayout) relativeLayout.findViewById(65518)) != null) {
            Y5 y5 = this.e;
            if (y5 != null) {
                y5.setLayoutParams(layoutParams);
                return;
            }
            return;
        }
        Y5 y6 = this.e;
        if (y6 != null) {
            relativeLayout.addView(y6, layoutParams);
        }
    }
}
