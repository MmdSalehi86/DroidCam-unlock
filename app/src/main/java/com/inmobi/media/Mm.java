package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Mm extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Nm a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mm(Nm nm, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = nm;
    }

    public static final void a(Nm nm, View view) {
        X4.a(nm.d, nm.b, C2967nm.a);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Mm(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Mm(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        final Nm nm = this.a;
        ViewGroup viewGroup = nm.j;
        if (viewGroup != null) {
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.dev47apps.obsdroidcam.y8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    com.inmobi.media.Mm.a(nm, view);
                }
            });
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
