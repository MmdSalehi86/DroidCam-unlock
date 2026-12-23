package com.inmobi.media;

import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class r extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public C2655bk a;
    public int b;
    public final /* synthetic */ C3177w c;
    public final /* synthetic */ String d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(C3177w c3177w, String str, int i, int i2, int i3, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = c3177w;
        this.d = str;
        this.e = i;
        this.f = i2;
        this.g = i3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new r(this.c, this.d, this.e, this.f, this.g, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((r) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        C2655bk c2655bk;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.b;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C2655bk c2655bk2 = new C2655bk(this.c.a);
            c2655bk2.setLayoutParams(new ViewGroup.LayoutParams(this.f, this.g));
            C3177w c3177w = this.c;
            String str = this.d;
            int i2 = this.e;
            this.a = c2655bk2;
            this.b = 1;
            Object objA = C3177w.a(c3177w, c2655bk2, str, i2, this);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            c2655bk = c2655bk2;
            obj = objA;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2655bk = this.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            return c2655bk;
        }
        throw new C3035qc();
    }
}
