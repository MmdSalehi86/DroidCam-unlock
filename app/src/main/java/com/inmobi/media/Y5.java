package com.inmobi.media;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.applovin.shadow.okio.Utf8;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Y5 extends RelativeLayout {
    public final Activity a;
    public int b;
    public C2693d6 c;
    public InterfaceC2641b6 d;
    public InterfaceC3277zl e;
    public InterfaceC3213x9 f;
    public Wo g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y5(Activity activity) {
        super(activity);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        this.a = activity;
        this.b = -1;
    }

    public final void a(String str, Z5 z5, boolean z, long j, String str2, String str3, String str4, C2904lb c2904lb) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "expandInput");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z5, "inputType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "placementType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "impressionId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str4, "creativeId");
        if (this.c == null) {
            Context context = getContext();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
            C2693d6 c2693d6 = new C2693d6(context, j, str2, str3, str4, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ns
                @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                public final Object invoke(Object obj) {
                    return com.inmobi.media.Y5.a(this.f19633hKqkFVOX, (JSONObject) obj);
                }
            }, this.f);
            this.c = c2693d6;
            c2693d6.setId(65517);
        }
        C2693d6 c2693d7 = this.c;
        if (c2693d7 != null) {
            c2693d7.setLandingPageTelemetryControlInfo(c2904lb);
        }
        if (this.b != str.hashCode()) {
            if (z5 == Z5.URL) {
                C2693d6 c2693d8 = this.c;
                if (c2693d8 != null) {
                    c2693d8.loadUrl(str);
                }
            } else {
                C2693d6 c2693d9 = this.c;
                if (c2693d9 != null) {
                    c2693d9.loadData(str, "text/html", "UTF-8");
                }
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(10);
            layoutParams.addRule(2, Utf8.REPLACEMENT_CODE_POINT);
            C2693d6 c2693d10 = this.c;
            if (c2693d10 != null) {
                c2693d10.setLayoutParams(layoutParams);
            }
            if (findViewById(65517) == null) {
                addView(this.c, layoutParams);
            }
        }
        this.b = str.hashCode();
        if (!z) {
            View viewFindViewById = findViewById(Utf8.REPLACEMENT_CODE_POINT);
            if (viewFindViewById != null) {
                removeView(viewFindViewById);
                return;
            }
            return;
        }
        if (findViewById(Utf8.REPLACEMENT_CODE_POINT) != null) {
            return;
        }
        float f = R5.d().c;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setId(Utf8.REPLACEMENT_CODE_POINT);
        linearLayout.setWeightSum(100.0f);
        linearLayout.setBackgroundResource(R.drawable.bottom_bar);
        linearLayout.setBackgroundColor(-7829368);
        setBackgroundColor(-7829368);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, (int) (48 * f));
        layoutParams2.addRule(12);
        addView(linearLayout, layoutParams2);
        if (N3.a(this.a)) {
            Wo wo = this.g;
            if (wo != null) {
                wo.a();
            }
            this.g = new Wo(this.a, new X5(layoutParams2), this.f);
        }
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
        layoutParams3.weight = 25.0f;
        b(linearLayout, layoutParams3);
        d(linearLayout, layoutParams3);
        a(linearLayout, layoutParams3);
        c(linearLayout, layoutParams3);
    }

    public final void b(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        C3053r5 c3053r5 = new C3053r5(context, (byte) 2, this.f);
        c3053r5.setId(65516);
        c3053r5.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.ms
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.inmobi.media.Y5.b(this.f19563hKqkFVOX, view, motionEvent);
            }
        });
        linearLayout.addView(c3053r5, layoutParams);
    }

    public final void c(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        C3053r5 c3053r5 = new C3053r5(context, (byte) 6, this.f);
        c3053r5.setId(1048283);
        c3053r5.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.ps
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.inmobi.media.Y5.c(this.f19832hKqkFVOX, view, motionEvent);
            }
        });
        linearLayout.addView(c3053r5, layoutParams);
    }

    public final void d(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        C3053r5 c3053r5 = new C3053r5(context, (byte) 3, this.f);
        c3053r5.setId(65502);
        c3053r5.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.ls
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.inmobi.media.Y5.d(this.f19502hKqkFVOX, view, motionEvent);
            }
        });
        linearLayout.addView(c3053r5, layoutParams);
    }

    public final InterfaceC3277zl getUserLeftApplicationListener() {
        return this.e;
    }

    public final void setEmbeddedBrowserUpdateListener(InterfaceC2641b6 interfaceC2641b6) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2641b6, "browserUpdateListener");
        this.d = interfaceC2641b6;
    }

    public final void setLogger(InterfaceC3213x9 interfaceC3213x9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC3213x9, "logger");
        this.f = interfaceC3213x9;
    }

    public final void setUserLeftApplicationListener(InterfaceC3277zl interfaceC3277zl) {
        this.e = interfaceC3277zl;
    }

    public static final boolean b(Y5 y5, View view, MotionEvent motionEvent) {
        C2667c6 c2667c6;
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            C2693d6 c2693d6 = y5.c;
            if (c2693d6 != null && (c2667c6 = c2693d6.h) != null) {
                C2667c6.a(c2667c6, 5, true, null, 12);
            }
            InterfaceC2641b6 interfaceC2641b6 = y5.d;
            if (interfaceC2641b6 != null) {
                V8.a(((U8) interfaceC2641b6).a);
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean c(Y5 y5, View view, MotionEvent motionEvent) {
        C2693d6 c2693d6 = y5.c;
        if (c2693d6 == null) {
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (c2693d6.canGoForward()) {
                c2693d6.goForward();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final boolean d(Y5 y5, View view, MotionEvent motionEvent) {
        C2667c6 c2667c6;
        C2667c6 c2667c7;
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            C2693d6 c2693d6 = y5.c;
            if (c2693d6 != null && (c2667c7 = c2693d6.h) != null) {
                C2667c6.a(c2667c7, 6, true, null, 12);
            }
            C2693d6 c2693d7 = y5.c;
            if (c2693d7 != null && (c2667c6 = c2693d7.h) != null) {
                C2667c6.a(c2667c6, 6, true, null, 12);
            }
            C2693d6 c2693d8 = y5.c;
            if (c2693d8 != null) {
                c2693d8.reload();
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Y5 y5, JSONObject jSONObject) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
        InterfaceC2641b6 interfaceC2641b6 = y5.d;
        if (interfaceC2641b6 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
            C c = ((U8) interfaceC2641b6).a.b;
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = c instanceof GestureDetectorOnGestureListenerC3222xi ? (GestureDetectorOnGestureListenerC3222xi) c : null;
            if (gestureDetectorOnGestureListenerC3222xi != null) {
                gestureDetectorOnGestureListenerC3222xi.c(jSONObject);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void a(LinearLayout linearLayout, LinearLayout.LayoutParams layoutParams) {
        Context context = getContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(context, "getContext(...)");
        C3053r5 c3053r5 = new C3053r5(context, (byte) 4, this.f);
        c3053r5.setId(65503);
        c3053r5.setOnTouchListener(new View.OnTouchListener() { // from class: com.dev47apps.obsdroidcam.os
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return com.inmobi.media.Y5.a(this.f19763hKqkFVOX, view, motionEvent);
            }
        });
        linearLayout.addView(c3053r5, layoutParams);
    }

    public static final boolean a(Y5 y5, View view, MotionEvent motionEvent) {
        C2693d6 c2693d6 = y5.c;
        if (c2693d6 == null) {
            InterfaceC2641b6 interfaceC2641b6 = y5.d;
            if (interfaceC2641b6 != null) {
                V8.a(((U8) interfaceC2641b6).a);
            }
            return true;
        }
        if (motionEvent.getAction() == 1) {
            view.setBackgroundColor(-7829368);
            if (c2693d6.canGoBack()) {
                c2693d6.goBack();
            } else {
                InterfaceC2641b6 interfaceC2641b7 = y5.d;
                if (interfaceC2641b7 != null) {
                    V8.a(((U8) interfaceC2641b7).a);
                }
            }
            return true;
        }
        if (motionEvent.getAction() == 0) {
            view.setBackgroundColor(-16711681);
        }
        return true;
    }
}
