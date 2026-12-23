package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class Ka {
    public final InterfaceC2206gwGPDjtfZsNJM a;
    public final String b;
    public final Map c;

    public Ka(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
        this.a = interfaceC2206gwGPDjtfZsNJM;
        this.b = Ka.class.getSimpleName();
        this.c = Collections.synchronizedMap(new LinkedHashMap());
    }

    public final void a(final String str, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "id");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1999vIEcrQ, "block");
        final InterfaceC0912m0 interfaceC0912m0M24308RSAaYb = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.a, null, null, new Ja(interfaceC1999vIEcrQ, null), 3, null);
        Map map = this.c;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(map, "jobMap");
        Object copyOnWriteArrayList = map.get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            map.put(str, copyOnWriteArrayList);
        }
        ((List) copyOnWriteArrayList).add(interfaceC0912m0M24308RSAaYb);
        interfaceC0912m0M24308RSAaYb.mo20341vIEcrQTnpuWeU(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.X1
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return com.inmobi.media.Ka.a(this.f18132hKqkFVOX, str, interfaceC0912m0M24308RSAaYb, (Throwable) obj);
            }
        });
    }

    public static final com.dev47apps.obsdroidcam.Ho a(Ka ka, String str, InterfaceC0912m0 interfaceC0912m0, Throwable th) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(ka.b, "tag");
        List list = (List) ka.c.get(str);
        if (list != null) {
            list.remove(interfaceC0912m0);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
