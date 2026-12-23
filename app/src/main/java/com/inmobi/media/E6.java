package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import com.inmobi.media.ads.network.common.model.OmSdkInfo;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class E6 {
    public final Rc a;
    public final AbstractC2739f1 b;

    public E6(Rc rc, AbstractC2739f1 abstractC2739f1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2739f1, "adSessionManager");
        this.a = rc;
        this.b = abstractC2739f1;
    }

    public final InterfaceC3213x9 a() {
        return this.a.a.a.c;
    }

    public abstract Object a(vIEcrQTn viecrqtn);

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(List list, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        D6 d6;
        OmSdkInfo omSdkInfo;
        List list2;
        Map mapM19188oBRSAaY;
        String customReferenceData;
        if (abstractC1771ixm instanceof D6) {
            d6 = (D6) abstractC1771ixm;
            int i = d6.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                d6.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                d6 = new D6(this, abstractC1771ixm);
            }
        } else {
            d6 = new D6(this, abstractC1771ixm);
        }
        Object obj = d6.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = d6.e;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            if (list.isEmpty()) {
                InterfaceC3213x9 interfaceC3213x9A = a();
                if (interfaceC3213x9A != null) {
                    ((C3239y9) interfaceC3213x9A).a("ExperienceLoader", "OMID trackers are empty");
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            MetaInfo metaInfo = this.a.a.b.d;
            OmSdkInfo omsdkInfo = metaInfo != null ? metaInfo.getOmsdkInfo() : null;
            boolean z = omsdkInfo != null && omsdkInfo.getOmidEnabled();
            boolean omidEnabled = this.a.a.b.a.b.getViewability().getOmidConfig().getOmidEnabled();
            if (z && omidEnabled) {
                Df df = Df.a;
                d6.a = list;
                d6.b = omsdkInfo;
                d6.e = 1;
                Context context = AbstractC2757fj.a;
                Object objM23873qkFVOXoBRSAaY = context == null ? "" : AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy(), new Bf(context, null), d6);
                if (objM23873qkFVOXoBRSAaY == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
                omSdkInfo = omsdkInfo;
                obj = objM23873qkFVOXoBRSAaY;
                list2 = list;
            } else {
                InterfaceC3213x9 interfaceC3213x9A2 = a();
                if (interfaceC3213x9A2 != null) {
                    ((C3239y9) interfaceC3213x9A2).a("ExperienceLoader", "OMID is not enabled");
                }
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            omSdkInfo = d6.b;
            List list3 = d6.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            list2 = list3;
        }
        String str = (String) obj;
        String str2 = this.a.a.b.a.a.f;
        InterfaceC3213x9 interfaceC3213x9A3 = a();
        if (interfaceC3213x9A3 != null) {
            ((C3239y9) interfaceC3213x9A3).a("ExperienceLoader", "OM-SDK Session Initialize Called");
        }
        AbstractC2739f1 abstractC2739f1 = this.b;
        if (omSdkInfo == null || (mapM19188oBRSAaY = omSdkInfo.getMacros()) == null) {
            mapM19188oBRSAaY = com.dev47apps.obsdroidcam.V4.m19188oBRSAaY();
        }
        abstractC2739f1.a(str, list2, mapM19188oBRSAaY, str2, (omSdkInfo == null || (customReferenceData = omSdkInfo.getCustomReferenceData()) == null) ? "" : customReferenceData, omSdkInfo != null && omSdkInfo.getIsolateVerificationScripts());
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
