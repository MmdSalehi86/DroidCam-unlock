package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes2.dex */
final class zzgbr extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzgat f40368EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public /* synthetic */ Object f40369hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgbr(zzgat zzgatVar, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.f40368EcrQTnpuWeUz = zzgatVar;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        zzgbr zzgbrVar = new zzgbr(this.f40368EcrQTnpuWeUz, viecrqtn);
        zzgbrVar.f40369hKqkFVOX = obj;
        return zzgbrVar;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgbr) create((zzgax) obj, (vIEcrQTn) obj2)).invokeSuspend(Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        zzgaz zzgazVarM36718zyhKqkFVOX = zzgay.m36718zyhKqkFVOX((zzgav) ((zzgax) this.f40369hKqkFVOX).m39622zyhKq());
        zzihj zzihjVarM36719EcrQTnpuWeUzy = zzgazVarM36718zyhKqkFVOX.m36719EcrQTnpuWeUzy();
        zzgat zzgatVar = this.f40368EcrQTnpuWeUz;
        String strM36686kFVOXoBRSAaY = zzgatVar.m36686kFVOXoBRSAaY();
        N.m18281oBRSAaY(strM36686kFVOXoBRSAaY, "getGwsQueryId(...)");
        zzgazVarM36718zyhKqkFVOX.m36721ixm(zzihjVarM36719EcrQTnpuWeUzy, strM36686kFVOXoBRSAaY, zzgatVar);
        return zzgazVarM36718zyhKqkFVOX.m36722zyhKqkFVOX();
    }
}
