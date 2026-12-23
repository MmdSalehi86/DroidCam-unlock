package com.applovin.impl;

import com.applovin.impl.sdk.utils.CollectionUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class v1 implements com.applovin.impl.sdk.a.InterfaceC0029a {
    private final com.applovin.impl.sdk.l a;
    private final Map b = new HashMap();
    private final Object c = new Object();

    public v1(com.applovin.impl.sdk.l lVar) {
        this.a = lVar;
    }

    public void a(e3 e3Var) {
        if (y3.b(e3Var)) {
            if (!this.a.f().a(e3Var, this)) {
                this.a.Z().destroyAd(e3Var);
                return;
            }
            synchronized (this.c) {
                try {
                    String adUnitId = e3Var.getAdUnitId();
                    List arrayList = (List) this.b.get(adUnitId);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        this.b.put(adUnitId, arrayList);
                    }
                    double dH = e3Var.H();
                    int i = 0;
                    while (i < arrayList.size() && dH <= ((e3) arrayList.get(i)).H()) {
                        i++;
                    }
                    arrayList.add(i, e3Var);
                    if (arrayList.size() > ((Integer) this.a.a(t3.R8)).intValue()) {
                        e3 e3Var2 = (e3) arrayList.remove(arrayList.size() - 1);
                        this.a.f().a(e3Var2);
                        this.a.Z().destroyAd(e3Var2);
                        this.a.R().a(f2.J0, e3Var2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void b(e3 e3Var) {
        synchronized (this.c) {
            try {
                List list = (List) this.b.get(e3Var.getAdUnitId());
                if (CollectionUtils.isEmpty(list)) {
                    return;
                }
                list.remove(e3Var);
                this.a.f().a(e3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.applovin.impl.sdk.a.InterfaceC0029a
    public void onAdExpired(u1 u1Var) {
        e3 e3Var = (e3) u1Var;
        this.a.Q();
        if (com.applovin.impl.sdk.p.a()) {
            this.a.Q().a("FailoverAdCacheManager", "Failover ad expired for ad unit: " + e3Var.getAdUnitId() + ". Removing from cache");
        }
        b(e3Var);
        this.a.Z().destroyAd(e3Var);
        this.a.R().a(f2.I0, e3Var);
    }

    public e3 a(String str) {
        synchronized (this.c) {
            try {
                List list = (List) this.b.get(str);
                if (CollectionUtils.isEmpty(list)) {
                    return null;
                }
                return (e3) list.get(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
