package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.browser.customtabs.CustomTabsSession;
import androidx.core.content.ContextCompat;
import com.inmobi.ads.R;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class Y2 implements Application.ActivityLifecycleCallbacks {
    public final String a;
    public final U2 b;
    public final C2904lb c;
    public final String d;
    public final C2924m5 e;
    public final Context f;
    public final C2950n5 g;
    public boolean h;
    public final WeakReference i;
    public final WeakReference j;

    public Y2(String str, U2 u2, Context context, C2833ii c2833ii, Eh eh, C2904lb c2904lb, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "urlToLoad");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(eh, "redirectionValidator");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "api");
        this.a = str;
        this.b = u2;
        this.c = c2904lb;
        this.d = str2;
        C2924m5 c2924m5 = new C2924m5();
        this.e = c2924m5;
        this.g = new C2950n5(c2833ii, c2904lb);
        this.i = new WeakReference(c2833ii);
        this.j = new WeakReference(eh);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "connectionCallback");
        c2924m5.c = this;
        Context applicationContext = context.getApplicationContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(applicationContext, "getApplicationContext(...)");
        this.f = applicationContext;
        AbstractC2757fj.a(context, this);
    }

    public final C2654bj a() {
        return new C2654bj(new V2(this), new W2(), new X2(this));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        C2924m5 c2924m5 = this.e;
        Context context = this.f;
        c2924m5.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        C2872k5 c2872k5 = c2924m5.b;
        if (c2872k5 != null) {
            context.unbindService(c2872k5);
            c2924m5.a = null;
        }
        c2924m5.b = null;
        c2924m5.c = null;
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(activity, "activity");
    }

    public final void a(Uri uri) {
        CustomTabsIntent.Builder builder;
        CustomTabsSession customTabsSessionM1685oBRSAaY;
        U2 u2 = this.b;
        if (u2 != null) {
            try {
                builder = a(u2);
            } catch (Error e) {
                e.getMessage();
                C2924m5 c2924m5 = this.e;
                CustomTabsSession customTabsSession = c2924m5.d;
                if (customTabsSession == null) {
                    CustomTabsClient customTabsClient = c2924m5.a;
                    customTabsSessionM1685oBRSAaY = customTabsClient != null ? customTabsClient.m1685oBRSAaY(new C2898l5(c2924m5)) : null;
                    c2924m5.d = customTabsSessionM1685oBRSAaY;
                    customTabsSession = customTabsSessionM1685oBRSAaY;
                }
                builder = new CustomTabsIntent.Builder(customTabsSession);
                builder.m1709lCixm(true);
            }
        } else {
            C2924m5 c2924m6 = this.e;
            CustomTabsSession customTabsSession2 = c2924m6.d;
            if (customTabsSession2 == null) {
                CustomTabsClient customTabsClient2 = c2924m6.a;
                customTabsSessionM1685oBRSAaY = customTabsClient2 != null ? customTabsClient2.m1685oBRSAaY(new C2898l5(c2924m6)) : null;
                c2924m6.d = customTabsSessionM1685oBRSAaY;
                customTabsSession2 = customTabsSessionM1685oBRSAaY;
            }
            builder = new CustomTabsIntent.Builder(customTabsSession2);
            builder.m1709lCixm(true);
        }
        Context context = this.f;
        CustomTabsIntent customTabsIntentM1716zyhKqkFVOX = builder.m1716zyhKqkFVOX();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(customTabsIntentM1716zyhKqkFVOX, "build(...)");
        C2833ii c2833ii = (C2833ii) this.i.get();
        C2904lb c2904lb = this.c;
        Object obj = this.j.get();
        com.dev47apps.obsdroidcam.N.m18273ixm(obj);
        AbstractC2846j5.a(context, customTabsIntentM1716zyhKqkFVOX, uri, c2833ii, c2904lb, (Eh) obj, this.d);
    }

    public final CustomTabsIntent.Builder a(U2 u2) {
        Bitmap bitmap;
        C2924m5 c2924m5 = this.e;
        CustomTabsSession customTabsSessionM1685oBRSAaY = c2924m5.d;
        if (customTabsSessionM1685oBRSAaY == null) {
            CustomTabsClient customTabsClient = c2924m5.a;
            customTabsSessionM1685oBRSAaY = customTabsClient != null ? customTabsClient.m1685oBRSAaY(new C2898l5(c2924m5)) : null;
            c2924m5.d = customTabsSessionM1685oBRSAaY;
        }
        CustomTabsIntent.Builder builderM1723oBRSAaY = new CustomTabsIntent.Builder(customTabsSessionM1685oBRSAaY).m1723oBRSAaY(2);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(builderM1723oBRSAaY, "setCloseButtonPosition(...)");
        try {
            builderM1723oBRSAaY.m1721OXoBRSAaYbL(2);
            builderM1723oBRSAaY.m1710DjtfZsNJMl(false);
            builderM1723oBRSAaY.m1708lCixm(false);
            com.dev47apps.obsdroidcam.N.m18273ixm(builderM1723oBRSAaY.m1714ixm(false));
        } catch (Error e) {
            e.getMessage();
        }
        if (u2.b) {
            Context context = this.f;
            int i = R.drawable.im_close_transparent;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "<this>");
            Drawable drawableM4036oBRSAaY = ContextCompat.m4036oBRSAaY(context, i);
            if (drawableM4036oBRSAaY instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawableM4036oBRSAaY).getBitmap();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bitmap, "getBitmap(...)");
            } else {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableM4036oBRSAaY != null ? drawableM4036oBRSAaY.getIntrinsicWidth() : 24, drawableM4036oBRSAaY != null ? drawableM4036oBRSAaY.getIntrinsicHeight() : 24, Bitmap.Config.ARGB_8888);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(bitmapCreateBitmap, "Bitmap.createBitmap(width, height, config)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                if (drawableM4036oBRSAaY != null) {
                    drawableM4036oBRSAaY.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                }
                if (drawableM4036oBRSAaY != null) {
                    drawableM4036oBRSAaY.draw(canvas);
                }
                bitmap = bitmapCreateBitmap;
            }
            builderM1723oBRSAaY.m1705RSAaYb(bitmap);
        }
        T5 t5H = R5.h();
        Tf tfA = Uf.a(R5.g());
        if (tfA != Tf.LANDSCAPE && tfA != Tf.REVERSE_LANDSCAPE) {
            builderM1723oBRSAaY.m1704DjtfZs((int) (((int) (t5H.b * u2.a)) * t5H.c), 2);
        } else {
            int i2 = (int) (t5H.a * u2.a);
            builderM1723oBRSAaY.m1712qkFVOXoB((int) (i2 * t5H.c));
            builderM1723oBRSAaY.m1703EcrQTnpuWeUzy(i2);
        }
        builderM1723oBRSAaY.m1709lCixm(true);
        return builderM1723oBRSAaY;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a(int i, int i2, int i3, int i4, int i5) {
        C2833ii c2833ii = (C2833ii) this.i.get();
        if (c2833ii != null) {
            InterfaceC3213x9 interfaceC3213x9 = c2833ii.a.i;
            if (interfaceC3213x9 != null) {
                String str = GestureDetectorOnGestureListenerC3222xi.i1;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "access$getTAG$cp(...)");
                ((C3239y9) interfaceC3213x9).a(str, "onCCTLayout");
            }
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = c2833ii.a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", "customTabLayout");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("left", N3.a(i));
            jSONObject2.put("top", N3.a(i2));
            jSONObject2.put("right", N3.a(i3));
            jSONObject2.put("bottom", N3.a(i4));
            jSONObject2.put("state", i5);
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            jSONObject.put("layout", jSONObject2);
            gestureDetectorOnGestureListenerC3222xi.b(jSONObject);
        }
    }
}
