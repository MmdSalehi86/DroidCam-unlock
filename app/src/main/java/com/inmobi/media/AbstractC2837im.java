package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.inmobi.media.im, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2837im {
    public static final int a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "<this>");
        try {
            List listM18514hKqkFVO = com.dev47apps.obsdroidcam.Pk.m18514hKqkFVO(str, new String[]{":", "."}, false, 4, 2, null);
            int i = Integer.parseInt((String) listM18514hKqkFVO.get(0));
            int i2 = Integer.parseInt((String) listM18514hKqkFVO.get(1));
            return (((i2 * 60) + (i * 3600) + Integer.parseInt((String) listM18514hKqkFVO.get(2))) * 1000) + (listM18514hKqkFVO.size() == 4 ? Integer.parseInt((String) listM18514hKqkFVO.get(3)) : 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    public static final List a(String str, ArrayList arrayList) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "trackerType");
        if (arrayList == null) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((Je) obj).b, str)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            arrayList3.add(((Je) obj2).a);
        }
        return arrayList3;
    }
}
