package com.inmobi.media;

import android.net.Uri;

/* JADX INFO: loaded from: classes3.dex */
public abstract class O3 {
    public static final boolean a(String str) {
        if (str == null || com.dev47apps.obsdroidcam.Pk.m18528zyhK(str)) {
            return false;
        }
        String scheme = Uri.parse(str).getScheme();
        return !(scheme == null || scheme.length() == 0);
    }
}
