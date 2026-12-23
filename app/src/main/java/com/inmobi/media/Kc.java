package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1803YbLdHgwGPDjtf;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes3.dex */
public final class Kc {
    public final ConcurrentHashMap a = new ConcurrentHashMap();
    public final ExecutorService b;

    public Kc() {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("MultiEventBus", "name");
        this.b = Executors.newSingleThreadExecutor(new M9("MultiEventBus", false));
    }

    public static final void a(N2 n2, Kc kc) {
        int i = n2.a;
        kc.a(n2);
    }

    public final void b(final N2 n2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n2, "event");
        try {
            this.b.execute(new Runnable() { // from class: com.dev47apps.obsdroidcam.Y1
                @Override // java.lang.Runnable
                public final void run() {
                    com.inmobi.media.Kc.a(n2, this);
                }
            });
        } catch (InternalError unused) {
            int i = n2.a;
            a(n2);
        }
    }

    public static final boolean a(int[] iArr, N2 n2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(n2, "event");
        return AbstractC1803YbLdHgwGPDjtf.m23631AaYbLdHgwGPDjtfZ(iArr, n2.a);
    }

    public final void a(final int[] iArr, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(iArr, "eventIds");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "subscriber");
        this.a.put(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Z1
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return Boolean.valueOf(com.inmobi.media.Kc.a(iArr, (com.inmobi.media.N2) obj));
            }
        }, new WeakReference(interfaceC1907DjtfZs));
    }

    public final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "subscriber");
        Iterator it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((WeakReference) ((Map.Entry) it.next()).getValue()).get(), interfaceC1907DjtfZs)) {
                it.remove();
            }
        }
    }

    public final void a(N2 n2) {
        InterfaceC1907DjtfZs interfaceC1907DjtfZs;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(setEntrySet, "<get-entries>(...)");
        for (Map.Entry entry : setEntrySet) {
            if (((WeakReference) entry.getValue()).get() == null) {
                this.a.remove(entry.getKey());
            }
        }
        Set<Map.Entry> setEntrySet2 = this.a.entrySet();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(setEntrySet2, "<get-entries>(...)");
        for (Map.Entry entry2 : setEntrySet2) {
            com.dev47apps.obsdroidcam.N.m18273ixm(entry2);
            Object key = entry2.getKey();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(key, "component1(...)");
            InterfaceC1907DjtfZs interfaceC1907DjtfZs2 = (InterfaceC1907DjtfZs) key;
            Object value = entry2.getValue();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(value, "component2(...)");
            WeakReference weakReference = (WeakReference) value;
            try {
                if (((Boolean) interfaceC1907DjtfZs2.invoke(n2)).booleanValue() && (interfaceC1907DjtfZs = (InterfaceC1907DjtfZs) weakReference.get()) != null) {
                    interfaceC1907DjtfZs.invoke(n2);
                }
            } catch (Exception e) {
                InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                AbstractC3109t9.a(e);
            }
        }
    }
}
