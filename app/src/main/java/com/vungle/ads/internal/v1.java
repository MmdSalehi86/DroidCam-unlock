package com.vungle.ads.internal;

import android.content.Context;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class v1 {
    public final ServiceLocator a(Context context) {
        ServiceLocator serviceLocator;
        N.m18278jtfZsNJMlC(context, "context");
        ServiceLocator serviceLocator2 = ServiceLocator.INSTANCE;
        if (serviceLocator2 != null) {
            return serviceLocator2;
        }
        synchronized (this) {
            serviceLocator = ServiceLocator.INSTANCE;
            if (serviceLocator == null) {
                serviceLocator = new ServiceLocator(context, 0);
                ServiceLocator.INSTANCE = serviceLocator;
            }
        }
        return serviceLocator;
    }
}
