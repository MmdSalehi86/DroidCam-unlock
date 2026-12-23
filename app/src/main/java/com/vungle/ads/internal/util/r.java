package com.vungle.ads.internal.util;

import com.dev47apps.obsdroidcam.C0645g1;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.N0;
import com.dev47apps.obsdroidcam.P0;
import com.dev47apps.obsdroidcam.V4;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r {
    public static String a(String str, C0645g1 c0645g1) {
        N.m18278jtfZsNJMlC(c0645g1, "json");
        N.m18278jtfZsNJMlC(str, "key");
        try {
            return P0.m18392DjtfZs((N0) V4.m19184jtfZsNJMlC(c0645g1, str)).mo19606ixm();
        } catch (Exception unused) {
            return null;
        }
    }
}
