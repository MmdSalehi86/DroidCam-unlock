package com.inmobi.media;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.inmobi.media.qj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3042qj {
    public static SharedPreferences a() {
        Context context = AbstractC2757fj.a;
        String str = (context != null ? context.getPackageName() : null) + "_preferences";
        if (context != null) {
            return context.getSharedPreferences(str, 0);
        }
        return null;
    }
}
