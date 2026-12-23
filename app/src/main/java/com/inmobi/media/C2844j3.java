package com.inmobi.media;

import android.os.Message;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.j3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2844j3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ Z2 c;
    public final /* synthetic */ HandlerC2974o3 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2844j3(Z2 z2, HandlerC2974o3 handlerC2974o3, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = z2;
        this.d = handlerC2974o3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C2844j3 c2844j3 = new C2844j3(this.c, this.d, viecrqtn);
        c2844j3.b = obj;
        return c2844j3;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C2844j3) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.b;
            C3077s3 c3077s3 = new C3077s3();
            Z2 z2 = this.c;
            this.b = interfaceC2206gwGPDjtfZsNJM;
            this.a = 1;
            obj = c3077s3.a(z2, this);
            if (obj == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (((EnumC2822i6) obj) != null) {
            HandlerC2974o3 handlerC2974o3 = this.d;
            Z2 z3 = this.c;
            int i2 = HandlerC2974o3.a;
            Message messageObtain = Message.obtain();
            messageObtain.what = 4;
            messageObtain.obj = z3;
            handlerC2974o3.sendMessage(messageObtain);
        } else {
            Z2 z4 = this.c;
            HandlerC2974o3 handlerC2974o4 = this.d;
            E3 e3 = E3.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
            String str = z4.b;
            E3.b(z4);
            int i3 = HandlerC2974o3.a;
            handlerC2974o4.b(z4);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
