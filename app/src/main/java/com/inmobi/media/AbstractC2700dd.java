package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.dd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2700dd {
    public static final List a(C2725ed c2725ed) {
        ArrayList arrayList;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2725ed, "<this>");
        Kl kl = c2725ed.a;
        if (kl != null) {
            ArrayList arrayList2 = kl.b;
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((Je) obj).b, "click")) {
                    arrayList3.add(obj);
                }
            }
            arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList3, 10));
            int size2 = arrayList3.size();
            while (i < size2) {
                Object obj2 = arrayList3.get(i);
                i++;
                arrayList.add(((Je) obj2).a);
            }
        } else {
            arrayList = null;
        }
        return arrayList == null ? AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl() : arrayList;
    }
}
