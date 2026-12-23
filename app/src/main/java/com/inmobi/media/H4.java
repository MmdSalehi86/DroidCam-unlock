package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.AbstractC2273HgwGPDjt;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.inmobi.media.ads.network.common.model.Trackers;
import com.inmobi.media.ads.network.common.model.TrackersV2;
import com.inmobi.media.ads.network.common.model.TrackingInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class H4 {
    public static final ArrayList a(G g, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
        List list = g.f;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((Trackers) obj).getType(), str)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            AbstractC2273HgwGPDjt.m25433AaYbLdHgwGPDjtfZ(arrayList2, ((Trackers) obj2).getUrl());
        }
        return arrayList2.isEmpty() ? a(str, g.g) : arrayList2;
    }

    public static final ArrayList a(String str, List list) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            TrackingInfo trackingInfo = (TrackingInfo) it.next();
            List<TrackersV2> trackers = trackingInfo.getTrackers();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : trackers) {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((TrackersV2) obj).getType(), str)) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                TrackersV2 trackersV2 = (TrackersV2) obj2;
                List<String> url = trackersV2.getUrl();
                List<String> imExts = trackersV2.getImExts();
                ArrayList arrayList4 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(imExts, 10));
                for (String str2 : imExts) {
                    arrayList4.add(trackingInfo.getImBaseUrl() + str2);
                }
                AbstractC2273HgwGPDjt.m25433AaYbLdHgwGPDjtfZ(arrayList3, AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm(url, arrayList4));
            }
            AbstractC2273HgwGPDjt.m25433AaYbLdHgwGPDjtfZ(arrayList, arrayList3);
        }
        return arrayList;
    }
}
