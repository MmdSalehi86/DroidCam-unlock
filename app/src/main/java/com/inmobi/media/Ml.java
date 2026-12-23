package com.inmobi.media;

import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Ml {
    public final G a;

    public Ml(G g) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "adContext");
        this.a = g;
    }

    public static void a(HashMap map, List list, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "nativeTrackers");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((Je) obj).b, "error")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str = ((Je) obj2).a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "<this>");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
            String strM18194EcrQTnpuWeU = str;
            for (Map.Entry entry : map.entrySet()) {
                strM18194EcrQTnpuWeU = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
            }
            arrayList2.add(strM18194EcrQTnpuWeU);
        }
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj3 = arrayList2.get(i);
            i++;
            String str2 = (String) obj3;
            E3 e3 = E3.a;
            Rg rg = Rg.REGULAR;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "url");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rg, "priority");
            Ug.a(rg, new C3155v3(str2, c3239y9, null));
        }
    }
}
