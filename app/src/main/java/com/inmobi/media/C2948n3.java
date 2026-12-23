package com.inmobi.media;

import android.os.Message;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.vungle.ads.internal.util.fsu.Rmgpdv;

/* JADX INFO: renamed from: com.inmobi.media.n3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2948n3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ HandlerC2974o3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2948n3(HandlerC2974o3 handlerC2974o3, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = handlerC2974o3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2948n3(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2948n3(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C2690d3 c2690d3 = (C2690d3) E3.b.getValue();
            this.a = 1;
            obj = c2690d3.a(this);
            if (obj == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        }
        if (((Boolean) obj).booleanValue()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(this.b.sendMessage(messageObtain));
        }
        E3 e3 = E3.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(Rmgpdv.IeuXTmnkcdzj, "access$getTAG$p(...)");
        E3.g.set(false);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
