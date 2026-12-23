package com.vungle.ads.internal;

import com.vungle.ads.internal.util.PathProvider;

/* JADX INFO: loaded from: classes3.dex */
public final class d2 extends w1 {
    public final /* synthetic */ ServiceLocator b;

    public d2(ServiceLocator serviceLocator) {
        this.b = serviceLocator;
    }

    @Override // com.vungle.ads.internal.w1
    public final Object a() {
        ServiceLocator serviceLocator = this.b;
        return new com.vungle.ads.internal.task.p(serviceLocator.a, (PathProvider) serviceLocator.a(PathProvider.class));
    }
}
