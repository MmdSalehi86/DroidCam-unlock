package com.inmobi.media;

import android.os.Message;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.l3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2896l3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ Z2 b;
    public final /* synthetic */ HandlerC2974o3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2896l3(Z2 z2, HandlerC2974o3 handlerC2974o3, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = z2;
        this.c = handlerC2974o3;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2896l3(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2896l3(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x006b, code lost:
    
        if (r8 == r0) goto L20;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        int i2 = 2;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C2690d3 c2690d3 = (C2690d3) E3.b.getValue();
            int i3 = this.b.a;
            this.a = 1;
            Object objA = c2690d3.a.a("click", "id=?", new String[]{String.valueOf(i3)}, this);
            if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objA != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i == 1) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(this.c.sendMessage(messageObtain));
        }
        E3 e3 = E3.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
        E3.g.set(false);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        E3.f.remove(this.b);
        if (!E3.f.isEmpty()) {
            HandlerC2974o3 handlerC2974o3 = this.c;
            Z2 z2 = (Z2) E3.f.get(0);
            int i4 = HandlerC2974o3.a;
            Message messageObtain2 = Message.obtain();
            if (z2 != null && z2.e) {
                i2 = 3;
            }
            messageObtain2.what = i2;
            messageObtain2.obj = z2;
            handlerC2974o3.sendMessage(messageObtain2);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        C2690d3 c2690d4 = (C2690d3) E3.b.getValue();
        this.a = 2;
        obj = c2690d4.a(this);
    }
}
