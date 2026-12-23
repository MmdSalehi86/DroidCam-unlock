package com.inmobi.media;

import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.core.view.ViewCompat;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1113qd;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1203sd;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class dp extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ViewGroup c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dp(ViewGroup viewGroup, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = viewGroup;
    }

    public static final void a(InterfaceC1203sd interfaceC1203sd, int i) {
        interfaceC1203sd.mo21371zyhKqkFVOX(Boolean.valueOf(i == 0));
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        dp dpVar = new dp(this.c, viecrqtn);
        dpVar.b = obj;
        return dpVar;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        dp dpVar = new dp(this.c, (vIEcrQTn) obj2);
        dpVar.b = (InterfaceC1203sd) obj;
        return dpVar.invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            final InterfaceC1203sd interfaceC1203sd = (InterfaceC1203sd) this.b;
            interfaceC1203sd.mo21371zyhKqkFVOX(AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(this.c.getWindowVisibility() == 0));
            ViewTreeObserver.OnWindowVisibilityChangeListener onWindowVisibilityChangeListener = new ViewTreeObserver.OnWindowVisibilityChangeListener() { // from class: com.dev47apps.obsdroidcam.hv
                @Override // android.view.ViewTreeObserver.OnWindowVisibilityChangeListener
                public final void onWindowVisibilityChanged(int i2) {
                    com.inmobi.media.dp.a(interfaceC1203sd, i2);
                }
            };
            this.c.getViewTreeObserver().addOnWindowVisibilityChangeListener(onWindowVisibilityChangeListener);
            ViewGroup viewGroup = this.c;
            if (ViewCompat.m4941xb13f1487(viewGroup)) {
                viewGroup.addOnAttachStateChangeListener(new cp(viewGroup, viewGroup, onWindowVisibilityChangeListener));
            } else {
                viewGroup.getViewTreeObserver().removeOnWindowVisibilityChangeListener(onWindowVisibilityChangeListener);
            }
            gwGPDjtfZ gwgpdjtfz = new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.iv
                @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
                public final Object invoke() {
                    return com.inmobi.media.dp.a();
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

    public static final com.dev47apps.obsdroidcam.Ho a() {
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
