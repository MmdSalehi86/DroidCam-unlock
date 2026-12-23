package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.inmobi.media.cg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2677cg extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public com.dev47apps.obsdroidcam.U8 a;
    public Context b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ Context e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2677cg(Context context, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.e = context;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C2677cg c2677cg = new C2677cg(this.e, viecrqtn);
        c2677cg.d = obj;
        return c2677cg;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        C2677cg c2677cg = new C2677cg(this.e, (vIEcrQTn) obj2);
        c2677cg.d = (InterfaceC2206gwGPDjtfZsNJM) obj;
        return c2677cg.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.U8 u8;
        Context context;
        WeakReference weakReference;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.c;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.d;
            u8 = C2780gg.b;
            Context context2 = this.e;
            this.d = interfaceC2206gwGPDjtfZsNJM;
            this.a = u8;
            this.b = context2;
            this.c = 1;
            if (u8.mo18936EcrQTnpuWeUzy(null, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            context = context2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            context = this.b;
            u8 = this.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        try {
            int size = C2780gg.c.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    weakReference = null;
                    break;
                }
                ArrayList arrayList = C2780gg.c;
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((Context) ((WeakReference) arrayList.get(i2)).get(), context)) {
                    weakReference = (WeakReference) arrayList.get(i2);
                    break;
                }
                i2++;
            }
            if (weakReference == null) {
                C2780gg.c.add(new WeakReference(context));
            }
            Picasso picassoA = C2780gg.a;
            if (picassoA == null) {
                AbstractC2757fj.a(context, C2780gg.d);
                picassoA = C2780gg.a(context);
                C2780gg.a = picassoA;
            }
            return picassoA;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }
}
