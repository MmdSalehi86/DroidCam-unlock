package com.inmobi.media;

import android.app.ActivityManager;
import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class E5 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public E5(vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new E5(viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new E5((vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        try {
            Context context = AbstractC2757fj.a;
            if (context == null) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            if (activityManager == null) {
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            F5 f5 = F5.a;
            F5.n = memoryInfo.lowMemory;
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } catch (Exception e) {
            F5 f6 = F5.a;
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }
}
