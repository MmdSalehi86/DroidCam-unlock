package com.inmobi.media;

import com.inmobi.media.core.config.models.Config;

/* JADX INFO: renamed from: com.inmobi.media.w4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3182w4 {
    public final String a = C3182w4.class.getSimpleName();

    public final Il a(C2895l2 c2895l2, C3130u4 c3130u4) {
        Integer num;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2895l2, "configResponseObj");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3130u4, "configRequestContext");
        int iB = c2895l2.b();
        Config config = c3130u4.b;
        if (iB == 200) {
            try {
                Config configA = c2895l2.a();
                if (configA == null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.a, "tag");
                    num = 3;
                } else if (configA.isValid()) {
                    num = null;
                } else {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.a, "tag");
                    num = 4;
                }
                if (num != null) {
                    iB = num.intValue();
                } else {
                    if (configA == null) {
                        throw new IllegalArgumentException("Config object is null");
                    }
                    config = configA;
                }
            } catch (IllegalArgumentException unused) {
                iB = 2;
            }
        } else if (iB != 304) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.a, "tag");
            iB += 1000;
        } else {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.a, "tag");
            c3130u4.b.getType();
        }
        return new Il(iB, config);
    }
}
