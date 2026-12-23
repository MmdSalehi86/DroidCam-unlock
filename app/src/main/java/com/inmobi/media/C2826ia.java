package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.C0365Ye;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.inmobi.media.ia, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2826ia extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public final /* synthetic */ C2851ja a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2826ia(C2851ja c2851ja, long j, String str, int i, String str2, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.a = c2851ja;
        this.b = j;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C2826ia(this.a, this.b, this.c, this.d, this.e, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return ((C2826ia) create((vIEcrQTn) obj)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = B9.a;
        ArrayList arrayList2 = new ArrayList();
        C2774ga c2774ga = new C2774ga();
        ArrayList arrayList3 = new ArrayList();
        AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C2748fa(c2774ga, arrayList3, null), 1, null);
        int size = arrayList3.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList3.get(i);
            i++;
            arrayList2.add(new C2955na((C2800ha) obj2));
        }
        arrayList.addAll(arrayList2);
        Iterator it = arrayList.iterator();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(next, "next(...)");
            C2851ja c2851ja = this.a;
            long j = this.b;
            C2955na c2955na = (C2955na) ((InterfaceC2877ka) next);
            long j2 = c2955na.a.c.b;
            if (j >= j2 && j - j2 <= c2851ja.a) {
                String str = this.c;
                int i2 = this.d;
                c2955na.a("Message - " + str + ", Reason - " + i2 + ", Timestamp - " + j + ", Data - " + this.e);
                c2955na.b(String.valueOf(i2));
                Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(c2955na.b());
                if (thM17583oBRSAaY != null) {
                    try {
                        C0365Ye c0365Ye = new C0365Ye();
                        Q2 q2 = new Q2(thM17583oBRSAaY);
                        c0365Ye.f18220hKqkFVOX = q2;
                        AbstractC2619aa.a(q2);
                        Object objA = c2955na.a();
                        Throwable thM17583oBRSAaY2 = C0227Gf.m17583oBRSAaY(objA);
                        if (thM17583oBRSAaY2 != null) {
                            try {
                                Q2 q3 = new Q2(thM17583oBRSAaY2);
                                c0365Ye.f18220hKqkFVOX = q3;
                                AbstractC2619aa.a(q3);
                                objA = C0227Gf.m17575EcrQTnpuWeUzy(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
                            } catch (Throwable th) {
                                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                                objA = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
                            }
                        }
                        C0227Gf.m17575EcrQTnpuWeUzy(C0227Gf.m17580zyhKqkFVOX(objA));
                    } catch (Throwable th2) {
                        C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                        C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th2));
                    }
                }
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
