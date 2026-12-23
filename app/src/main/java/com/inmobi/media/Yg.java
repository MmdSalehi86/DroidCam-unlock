package com.inmobi.media;

import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Yg {
    public static Xg a(String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, AppLovinEventTypes.USER_VIEWED_CONTENT);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "markupType");
        int iHashCode = str2.hashCode();
        if (iHashCode != -1084172778) {
            if (iHashCode != 3213227) {
                if (iHashCode == 1236050372 && str2.equals("htmlUrl")) {
                    return new C2695d8(str);
                }
            } else if (str2.equals("html")) {
                return new C2669c8(str);
            }
        } else if (str2.equals("inmobiJson")) {
            return new C3187w9(str);
        }
        throw new IllegalArgumentException("Unsupported markup type: " + str2);
    }
}
