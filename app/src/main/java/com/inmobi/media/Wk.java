package com.inmobi.media;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Wk {
    public static int a(String str) {
        if (com.dev47apps.obsdroidcam.Mk.m18203OXoBRSAa(str, "track_", false, 2, null)) {
            str = str.substring(6);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "substring(...)");
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
