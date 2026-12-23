package com.inmobi.media;

import android.os.Message;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: renamed from: com.inmobi.media.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2819i3 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ C2690d3 b;
    public final /* synthetic */ HandlerC2974o3 c;
    public final /* synthetic */ AdConfig.ImaiConfig d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2819i3(C2690d3 c2690d3, HandlerC2974o3 handlerC2974o3, AdConfig.ImaiConfig imaiConfig, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = c2690d3;
        this.c = handlerC2974o3;
        this.d = imaiConfig;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2819i3(this.b, this.c, this.d, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C2819i3) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C2690d3 c2690d3 = this.b;
            this.a = 1;
            obj = c2690d3.a(this);
            if (obj == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            E3.g.set(false);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(this.c.sendMessageDelayed(messageObtain, this.d.getPingInterval() * 1000));
    }
}
