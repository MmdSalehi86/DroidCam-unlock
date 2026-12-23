package com.vungle.ads.internal.util;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.webkit.WebView;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.presenter.e0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a0 {
    public static int a(Context context, int i) {
        N.m18278jtfZsNJMlC(context, "context");
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static WebView a(Context context, String str) throws InstantiationException {
        N.m18278jtfZsNJMlC(context, "context");
        try {
            return e0.a(context, str);
        } catch (Resources.NotFoundException e) {
            throw new InstantiationException("Cannot instantiate WebView due to Resources.NotFoundException: " + e + ".message");
        } catch (Exception e2) {
            throw new InstantiationException(e2.getMessage());
        }
    }

    public static C0239Ib a(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        Resources resources = context.getApplicationContext().getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        int i = resources.getConfiguration().orientation;
        return new C0239Ib(Integer.valueOf(Math.round(displayMetrics.widthPixels / displayMetrics.density)), Integer.valueOf(Math.round(displayMetrics.heightPixels / displayMetrics.density)));
    }
}
