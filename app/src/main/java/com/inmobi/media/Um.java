package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2002YbLdHgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Um extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ double d;
    public final /* synthetic */ AdConfig.VastVideoConfig e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Um(ArrayList arrayList, double d, AdConfig.VastVideoConfig vastVideoConfig, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.c = arrayList;
        this.d = d;
        this.e = vastVideoConfig;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        Um um = new Um(this.c, this.d, this.e, viecrqtn);
        um.b = obj;
        return um;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Um) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM24438zyhKqkFVOX;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = (InterfaceC2206gwGPDjtfZsNJM) this.b;
            if (this.c.isEmpty()) {
                return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
            }
            int iA = G5.a();
            EnumC2702df enumC2702dfA = G4.a();
            ArrayList arrayList = this.c;
            double d = this.d;
            AdConfig.VastVideoConfig vastVideoConfig = this.e;
            ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList, 10));
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                arrayList2.add(AbstractC1972bLdHgwGPDjt.m24307EcrQTnpuWeUzy(interfaceC2206gwGPDjtfZsNJM, null, null, new Sm((Ol) arrayList.get(i2), d, enumC2702dfA, iA, vastVideoConfig, null), 3, null));
                enumC2702dfA = enumC2702dfA;
                vastVideoConfig = vastVideoConfig;
                i2 = i3;
                d = d;
            }
            this.a = 1;
            objM24438zyhKqkFVOX = AbstractC2002YbLdHgwGPDjtfZsNJM.m24438zyhKqkFVOX(arrayList2, this);
            if (objM24438zyhKqkFVOX == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            objM24438zyhKqkFVOX = obj;
        }
        List listM25170MlCixm = AbstractC2183aYbLdHgw.m25170MlCixm((Iterable) objM24438zyhKqkFVOX, new Tm());
        ArrayList arrayList3 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(listM25170MlCixm, 10));
        Iterator it = listM25170MlCixm.iterator();
        while (it.hasNext()) {
            arrayList3.add((Ol) ((C0239Ib) it.next()).m17686ixm());
        }
        return arrayList3;
    }
}
