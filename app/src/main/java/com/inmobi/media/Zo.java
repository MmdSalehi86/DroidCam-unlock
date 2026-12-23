package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1113qd;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1203sd;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Zo extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Zo(ViewGroup viewGroup, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = viewGroup;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(View view, Yo yo) {
        view.removeOnAttachStateChangeListener(yo);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Zo zo = new Zo(this.c, viecrqtn);
        zo.b = obj;
        return zo;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        Zo zo = new Zo(this.c, (vIEcrQTn) obj2);
        zo.b = (InterfaceC1203sd) obj;
        return zo.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC1203sd interfaceC1203sd = (InterfaceC1203sd) this.b;
            interfaceC1203sd.mo21371zyhKqkFVOX(AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(this.c.isAttachedToWindow()));
            final Yo yo = new Yo(interfaceC1203sd);
            this.c.addOnAttachStateChangeListener(yo);
            final ViewGroup viewGroup = this.c;
            gwGPDjtfZ gwgpdjtfz = new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.As
                @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                public final Object invoke() {
                    return com.inmobi.media.Zo.a(viewGroup, yo);
                }
            };
            this.a = 1;
            if (AbstractC1113qd.m21209zyhKqkFVOX(interfaceC1203sd, gwgpdjtfz, this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
