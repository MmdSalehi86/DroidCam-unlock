package com.inmobi.media;

import com.applovin.sdk.AppLovinEventTypes;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2015x88314b18;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.network.inmobiJson.model.InMobiJsonResponse;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.w9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3187w9 implements Xg {
    public final String a;
    public InMobiJsonResponse b;

    public C3187w9(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, AppLovinEventTypes.USER_VIEWED_CONTENT);
        this.a = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    @Override // com.inmobi.media.Xg
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        C3161v9 c3161v9;
        int i;
        C3187w9 c3187w9;
        if (viecrqtn instanceof C3161v9) {
            c3161v9 = (C3161v9) viecrqtn;
            int i2 = c3161v9.d;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3161v9.d = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3161v9 = new C3161v9(this, (AbstractC1771ixm) viecrqtn);
            }
        } else {
            c3161v9 = new C3161v9(this, (AbstractC1771ixm) viecrqtn);
        }
        Object objCast = c3161v9.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = c3161v9.d;
        try {
            if (i3 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objCast);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(InMobiJsonResponse.class, "clazz");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(InMobiJsonResponse.class, "type");
                String str = this.a;
                c3161v9.a = this;
                c3161v9.d = 1;
                JSONObject jSONObject = new JSONObject(str);
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "jsonObject");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(InMobiJsonResponse.class, "type");
                objCast = InMobiJsonResponse.class.cast(AbstractC3240ya.a(jSONObject, InMobiJsonResponse.class, null, null));
                if (objCast == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
                c3187w9 = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c3187w9 = c3161v9.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objCast);
            }
            c3187w9.b = (InMobiJsonResponse) objCast;
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } catch (Throwable th) {
            AbstractC2015x88314b18.m24458EcrQTnpuWeUzy(th);
            if (th instanceof JSONException) {
                i = 2309;
            } else {
                i = th instanceof ClassCastException ? 2310 : 2311;
            }
            throw new Y(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) i)))));
        }
    }

    @Override // com.inmobi.media.Xg
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final InMobiJsonResponse b() {
        Objects.toString(this.b);
        return this.b;
    }

    @Override // com.inmobi.media.Xg
    public final void a() {
        if (this.b == null || this.a.length() == 0) {
            throw new Zg(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), new C2860jj(com.dev47apps.obsdroidcam.V4.m19178lCixm(AbstractC1393wn.m21734zyhKqkFVOX("errorCode", (short) 3))));
        }
    }
}
