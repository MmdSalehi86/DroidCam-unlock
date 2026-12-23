package com.inmobi.media;

import android.graphics.Insets;
import android.view.DisplayCutout;
import android.view.RoundedCorner;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.dev47apps.obsdroidcam.wGPDjtfZsNJ;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Oi {
    public static final InterfaceC1049p2 a = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Ra
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return com.inmobi.media.Oi.a();
        }
    });

    public static final JSONObject a(String str, int i) throws JSONException {
        JSONObject jSONObjectA = AbstractC3067rj.a(str, "targetViewId", "id", str);
        jSONObjectA.put("errorCode", i);
        return jSONObjectA;
    }

    public static final Uo b(WindowInsets windowInsets) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "<this>");
        Uo uoE = e(windowInsets);
        Uo uoC = c(windowInsets);
        Uo uoD = d(windowInsets);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "<this>");
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.m5290oBRSAaY());
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(insets, "getInsets(...)");
        return a(uoE, uoC, uoD, new Uo(insets.left, insets.top, insets.right, insets.bottom));
    }

    public static final Uo c(WindowInsets windowInsets) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "<this>");
        F5.a.getClass();
        if (F5.t()) {
            Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.m5287zyhKqkFVOX());
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(insets, "getInsets(...)");
            return new Uo(insets.left, insets.top, insets.right, insets.bottom);
        }
        if (!F5.r()) {
            return (Uo) a.getValue();
        }
        DisplayCutout displayCutout = windowInsets.getDisplayCutout();
        int safeInsetLeft = displayCutout != null ? displayCutout.getSafeInsetLeft() : 0;
        DisplayCutout displayCutout2 = windowInsets.getDisplayCutout();
        int safeInsetTop = displayCutout2 != null ? displayCutout2.getSafeInsetTop() : 0;
        DisplayCutout displayCutout3 = windowInsets.getDisplayCutout();
        int safeInsetRight = displayCutout3 != null ? displayCutout3.getSafeInsetRight() : 0;
        DisplayCutout displayCutout4 = windowInsets.getDisplayCutout();
        return new Uo(safeInsetLeft, safeInsetTop, safeInsetRight, displayCutout4 != null ? displayCutout4.getSafeInsetBottom() : 0);
    }

    public static final Uo d(WindowInsets windowInsets) {
        int iSin;
        int iSin2;
        int iSin3;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "<this>");
        F5.a.getClass();
        if (!F5.u()) {
            return (Uo) a.getValue();
        }
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(3);
        int iSin4 = 0;
        RoundedCorner roundedCorner2 = windowInsets.getRoundedCorner(0);
        RoundedCorner roundedCorner3 = windowInsets.getRoundedCorner(1);
        RoundedCorner roundedCorner4 = windowInsets.getRoundedCorner(2);
        if (roundedCorner != null) {
            iSin = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) roundedCorner.getRadius()));
        } else {
            iSin = 0;
        }
        if (roundedCorner2 != null) {
            iSin2 = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) roundedCorner2.getRadius()));
        } else {
            iSin2 = 0;
        }
        if (roundedCorner3 != null) {
            iSin3 = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) roundedCorner3.getRadius()));
        } else {
            iSin3 = 0;
        }
        if (roundedCorner4 != null) {
            iSin4 = (int) (Math.sin(Math.toRadians(45.0d)) * ((double) roundedCorner4.getRadius()));
        }
        return new Uo(Math.max(iSin, iSin2), Math.max(iSin2, iSin3), Math.max(iSin4, iSin3), Math.max(iSin, iSin4));
    }

    public static final Uo e(WindowInsets windowInsets) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "<this>");
        F5.a.getClass();
        if (!F5.t()) {
            return F5.s() ? new Uo(windowInsets.getSystemGestureInsets().left, windowInsets.getSystemGestureInsets().top, windowInsets.getSystemGestureInsets().right, windowInsets.getSystemGestureInsets().bottom) : (Uo) a.getValue();
        }
        Insets insets = windowInsets.getInsets(WindowInsetsCompat.Type.m5289qkFVOXoBRSAaY());
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(insets, "getInsets(...)");
        return new Uo(insets.left, insets.top, insets.right, insets.bottom);
    }

    public static final Uo a() {
        return new Uo(0, 0, 0, 0);
    }

    public static final Uo a(WindowInsets windowInsets) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "<this>");
        return a(e(windowInsets), c(windowInsets), d(windowInsets), (Uo) a.getValue());
    }

    public static final Uo a(Uo uo, Uo uo2, Uo uo3, Uo uo4) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uo, "area");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uo2, "display");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uo3, "roundedCorner");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uo4, "navigationBar");
        return new Uo(wGPDjtfZsNJ.m25471ixm(uo.a, uo2.a, uo3.a, uo4.a), wGPDjtfZsNJ.m25471ixm(uo.b, uo2.b, uo3.b, uo4.b), wGPDjtfZsNJ.m25471ixm(uo.c, uo2.c, uo3.c, uo4.c), wGPDjtfZsNJ.m25471ixm(uo.d, uo2.d, uo3.d, uo4.d));
    }

    public static final void b(Window window) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "<this>");
        F5.a.getClass();
        if (F5.r()) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "<this>");
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.layoutInDisplayCutoutMode = 0;
            window.setAttributes(attributes);
            WindowCompat.m5179EcrQTnpuWeUzy(window, true);
        }
    }

    public static final void a(Window window) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "<this>");
        F5.a.getClass();
        if (F5.t()) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "<this>");
            WindowInsetsControllerCompat windowInsetsControllerCompatM5180zyhKqkFVOX = WindowCompat.m5180zyhKqkFVOX(window, window.getDecorView());
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(windowInsetsControllerCompatM5180zyhKqkFVOX, "getInsetsController(...)");
            windowInsetsControllerCompatM5180zyhKqkFVOX.m5294RSAaYb(2);
            windowInsetsControllerCompatM5180zyhKqkFVOX.m5296zyhKqkFVOX(WindowInsetsCompat.Type.m5288jtfZsNJMlC());
            windowInsetsControllerCompatM5180zyhKqkFVOX.m5296zyhKqkFVOX(WindowInsetsCompat.Type.m5287zyhKqkFVOX());
            return;
        }
        if (F5.w()) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "<this>");
            window.getDecorView().setSystemUiVisibility(5638);
        }
    }

    public static final void c(Window window) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "<this>");
        F5.a.getClass();
        if (F5.t()) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "<this>");
            WindowInsetsControllerCompat windowInsetsControllerCompatM5180zyhKqkFVOX = WindowCompat.m5180zyhKqkFVOX(window, window.getDecorView());
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(windowInsetsControllerCompatM5180zyhKqkFVOX, "getInsetsController(...)");
            windowInsetsControllerCompatM5180zyhKqkFVOX.m5297oBRSAaY(WindowInsetsCompat.Type.m5288jtfZsNJMlC());
            windowInsetsControllerCompatM5180zyhKqkFVOX.m5297oBRSAaY(WindowInsetsCompat.Type.m5287zyhKqkFVOX());
            return;
        }
        if (F5.w()) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "<this>");
            window.getDecorView().setSystemUiVisibility(0);
        }
    }

    public static final void a(Window window, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(window, "<this>");
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.layoutInDisplayCutoutMode = i;
        window.setAttributes(attributes);
        WindowCompat.m5179EcrQTnpuWeUzy(window, false);
    }
}
