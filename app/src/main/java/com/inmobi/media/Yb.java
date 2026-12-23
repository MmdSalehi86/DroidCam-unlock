package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Yb {
    public static ArrayList a() {
        CopyOnWriteArrayList copyOnWriteArrayList = Zb.a;
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it = Zb.a.iterator();
            while (it.hasNext()) {
                Xh xh = (Xh) ((WeakReference) it.next()).get();
                if (xh != null) {
                    arrayList.add(xh);
                }
            }
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = Zb.a;
        arrayList.toString();
        return arrayList;
    }

    public static void b(Xh xh) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(xh, "logger");
        CopyOnWriteArrayList copyOnWriteArrayList = Zb.a;
        Objects.toString(xh);
        Zb.a.add(new WeakReference(xh));
    }

    public static boolean a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "fileName");
        CopyOnWriteArrayList copyOnWriteArrayList = Zb.a;
        try {
            Iterator it = Zb.a.iterator();
            while (it.hasNext()) {
                Xh xh = (Xh) ((WeakReference) it.next()).get();
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(xh != null ? xh.j : null, str)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
            return false;
        }
    }

    public static void a(Xh xh) {
        CopyOnWriteArrayList copyOnWriteArrayList = Zb.a;
        Objects.toString(xh);
        if (xh == null) {
            return;
        }
        try {
            Iterator it = Zb.a.iterator();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(it, "iterator(...)");
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                if (weakReference.get() == null || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(weakReference.get(), xh)) {
                    Zb.a.remove(weakReference);
                }
            }
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }
}
