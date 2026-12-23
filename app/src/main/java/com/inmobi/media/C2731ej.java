package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.ej, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2731ej extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ AbstractC0628fl b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C2731ej(InterfaceC1907DjtfZs interfaceC1907DjtfZs, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = (AbstractC0628fl) interfaceC1907DjtfZs;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.dev47apps.obsdroidcam.fl, com.dev47apps.obsdroidcam.ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs] */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2731ej(this.b, viecrqtn);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.dev47apps.obsdroidcam.fl, com.dev47apps.obsdroidcam.ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs] */
    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2731ej(this.b, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [com.dev47apps.obsdroidcam.fl, com.dev47apps.obsdroidcam.ᾒD㢓jᕂÇㅐtᘕâ㼋Ûᣎf㓶Áᛉà㚈Z㜍è㶷Ùሞs] */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        try {
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                ?? r4 = this.b;
                this.a = 1;
                if (r4.invoke(this) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
        } catch (Exception e) {
            Context context = AbstractC2757fj.a;
            e.getMessage();
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
