package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.P;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes2.dex */
final class zzgbo extends AbstractC0628fl implements InterfaceC1999vIEcrQ {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzgce f40356EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f40357hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgbo(zzgce zzgceVar, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.f40356EcrQTnpuWeUz = zzgceVar;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new zzgbo(this.f40356EcrQTnpuWeUz, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgbo) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = P.m18390jtfZsNJMlC();
        int i = this.f40357hKqkFVOX;
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        if (i == 0) {
            zzgce zzgceVar = this.f40356EcrQTnpuWeUz;
            this.f40357hKqkFVOX = 1;
            if (zzgceVar.m36747AaYbLdHgwGPDjtfZ(this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        }
        return Ho.f16996zyhKqkFVOX;
    }
}
