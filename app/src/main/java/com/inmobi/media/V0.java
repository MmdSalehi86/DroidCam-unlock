package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.common.model.AdResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class V0 {
    public static final V0 a = new V0();

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object a(String str, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        U0 u0;
        int i;
        if (abstractC1771ixm instanceof U0) {
            u0 = (U0) abstractC1771ixm;
            int i2 = u0.c;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                u0.c = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                u0 = new U0(this, abstractC1771ixm);
            }
        } else {
            u0 = new U0(this, abstractC1771ixm);
        }
        Object objCast = u0.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = u0.c;
        try {
            if (i3 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objCast);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdResponse.class, "clazz");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdResponse.class, "type");
                u0.c = 1;
                JSONObject jSONObject = new JSONObject(str);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdResponse.class, "type");
                objCast = AdResponse.class.cast(AbstractC3240ya.a(jSONObject, AdResponse.class, null, null));
                if (objCast == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objCast);
            }
            AdResponse adResponse = (AdResponse) objCast;
            if (adResponse != null) {
                return adResponse;
            }
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2232)))));
        } catch (Exception e) {
            if (e instanceof JSONException) {
                i = 2113;
            } else {
                i = e instanceof ClassCastException ? 2207 : 2204;
            }
            e.toString();
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) i)))));
        }
    }
}
