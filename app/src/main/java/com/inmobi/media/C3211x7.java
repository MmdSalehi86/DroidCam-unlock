package com.inmobi.media;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.inmobi.media.x7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3211x7 implements InterfaceC3021po {
    public final /* synthetic */ C3237y7 a;

    public C3211x7(C3237y7 c3237y7) {
        this.a = c3237y7;
    }

    @Override // com.inmobi.media.InterfaceC3021po
    public final void a(ArrayList arrayList, ArrayList arrayList2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "visibleViews");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList2, "invisibleViews");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            InterfaceC2917lo interfaceC2917lo = (InterfaceC2917lo) this.a.i.get(view);
            if (interfaceC2917lo != null) {
                C2756fi c2756fi = (C2756fi) interfaceC2917lo;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "view");
                if (view instanceof GestureDetectorOnGestureListenerC3222xi) {
                    if (c2756fi.a.hasWindowFocus()) {
                        c2756fi.a.d(true);
                    } else {
                        c2756fi.a.d(false);
                    }
                }
            }
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            View view2 = (View) obj2;
            InterfaceC2917lo interfaceC2917lo2 = (InterfaceC2917lo) this.a.i.get(view2);
            if (interfaceC2917lo2 != null) {
                C2756fi c2756fi2 = (C2756fi) interfaceC2917lo2;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view2, "view");
                if (view2 instanceof GestureDetectorOnGestureListenerC3222xi) {
                    if (c2756fi2.a.hasWindowFocus()) {
                        c2756fi2.a.d(false);
                    } else {
                        c2756fi2.a.d(false);
                    }
                }
            }
        }
    }
}
