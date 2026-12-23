package com.inmobi.media;

import android.view.View;
import android.view.WindowInsets;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class So {
    public final ArrayList a;
    public final WeakReference b;

    public So(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
        this.a = new ArrayList();
        this.b = new WeakReference(view);
        F5.a.getClass();
        if (F5.w()) {
            view.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.dev47apps.obsdroidcam.Ij
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view2, WindowInsets windowInsets) {
                    return com.inmobi.media.So.a(this.f17026zyhKqkFVOX, view2, windowInsets);
                }
            });
        }
    }

    public static final WindowInsets a(So so, View view, WindowInsets windowInsets) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "<unused var>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "windowInsets");
        if (!so.a.isEmpty()) {
            ArrayList arrayList = so.a;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Wo wo = (Wo) ((Ro) obj);
                wo.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(windowInsets, "windowInsets");
                wo.a.a(windowInsets);
                wo.a(windowInsets);
            }
        }
        return windowInsets;
    }

    public final void a() {
        View view;
        this.a.clear();
        F5.a.getClass();
        if (!F5.w() || (view = (View) this.b.get()) == null) {
            return;
        }
        view.setOnApplyWindowInsetsListener(null);
    }
}
