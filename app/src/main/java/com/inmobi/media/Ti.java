package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.AbstractC2273HgwGPDjt;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.inmobi.media.ads.network.common.model.Trackers;
import com.inmobi.media.ads.network.common.model.TrackersV2;
import com.inmobi.media.ads.network.common.model.TrackingInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Ti {
    public static final List a(com.inmobi.media.ads.network.common.model.Ad ad, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ad, "<this>");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "type");
        List<Trackers> trackers$media_release = ad.getTrackers$media_release();
        ArrayList arrayList = new ArrayList();
        for (Object obj : trackers$media_release) {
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
        List<TrackingInfo> trackingInfo$media_release = ad.getTrackingInfo$media_release();
        Collection arrayList3 = new ArrayList();
        for (TrackingInfo trackingInfo : trackingInfo$media_release) {
            List<TrackersV2> trackers = trackingInfo.getTrackers();
            ArrayList arrayList4 = new ArrayList();
            for (Object obj3 : trackers) {
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(((TrackersV2) obj3).getType(), str)) {
                    arrayList4.add(obj3);
                }
            }
            ArrayList arrayList5 = new ArrayList();
            int size2 = arrayList4.size();
            int i2 = 0;
            while (i2 < size2) {
                Object obj4 = arrayList4.get(i2);
                i2++;
                TrackersV2 trackersV2 = (TrackersV2) obj4;
                List<String> url = trackersV2.getUrl();
                List<String> imExts = trackersV2.getImExts();
                ArrayList arrayList6 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(imExts, 10));
                for (String str2 : imExts) {
                    arrayList6.add(trackingInfo.getImBaseUrl() + str2);
                }
                AbstractC2273HgwGPDjt.m25433AaYbLdHgwGPDjtfZ(arrayList5, AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm(url, arrayList6));
            }
            AbstractC2273HgwGPDjt.m25433AaYbLdHgwGPDjtfZ(arrayList3, arrayList5);
        }
        if (arrayList3.isEmpty()) {
            arrayList3 = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        return AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm(arrayList3, arrayList2);
    }
}
