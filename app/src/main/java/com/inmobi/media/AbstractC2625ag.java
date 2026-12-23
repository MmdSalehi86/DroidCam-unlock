package com.inmobi.media;

import android.content.Context;

/* JADX INFO: renamed from: com.inmobi.media.ag, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2625ag {
    public static final boolean a(Context context, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "permission");
        if (context == null) {
            return false;
        }
        try {
            return context.checkCallingOrSelfPermission(str) == 0;
        } catch (Exception unused) {
        }
    }
}
