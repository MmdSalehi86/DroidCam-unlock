package com.inmobi.media;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ProgressBar;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Un {
    public static final void a(ProgressBar progressBar, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(progressBar, "<this>");
        if (Build.VERSION.SDK_INT >= 24) {
            progressBar.setProgress(i, true);
        } else {
            progressBar.setProgress(i);
        }
    }

    public static final boolean b(View view, ViewGroup viewGroup) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewGroup, "parentView");
        if (view.isAttachedToWindow()) {
            return a(view, viewGroup);
        }
        return false;
    }

    public static final boolean a(View view, ViewGroup viewGroup) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewGroup, "parentView");
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(parent, viewGroup)) {
                return true;
            }
            parent = parent instanceof ViewGroup ? ((ViewGroup) parent).getParent() : null;
        }
        return false;
    }

    public static final void a(View view) {
        if (view == null) {
            return;
        }
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }
}
