package com.inmobi.media;

import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1322v5;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.tk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3120tk extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public Object a;
    public com.dev47apps.obsdroidcam.U8 b;
    public int c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ EnumC3276zk f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3120tk(String str, Map map, EnumC3276zk enumC3276zk, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.d = str;
        this.e = map;
        this.f = enumC3276zk;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C3120tk(this.d, this.e, this.f, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C3120tk) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x014c, code lost:
    
        if (r13.a(r1, r12) == r2) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.dev47apps.obsdroidcam.U8] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.dev47apps.obsdroidcam.U8] */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        int iA;
        String str;
        Dk dk;
        com.dev47apps.obsdroidcam.U8 u8;
        ?? r0 = "toString(...)";
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.c;
        try {
            try {
                if (i != 0) {
                    if (i == 1) {
                        com.dev47apps.obsdroidcam.U8 u9 = this.b;
                        dk = (Dk) this.a;
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                        u8 = u9;
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        com.dev47apps.obsdroidcam.U8 u10 = (com.dev47apps.obsdroidcam.U8) this.a;
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                        r0 = u10;
                    }
                    C3172vk.a.a();
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    r0.mo18937zyhKqkFVOX(null);
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                C3172vk c3172vk = C3172vk.a;
                Map map = this.e;
                EnumC3276zk enumC3276zk = this.f;
                Objects.toString(map);
                Objects.toString(enumC3276zk);
                if (C3172vk.h == null) {
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (C3172vk.a(this.d, this.e, this.f)) {
                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                Ik ik = C3172vk.h;
                if (ik == null) {
                    com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("mTelemetryValidator");
                    ik = null;
                }
                EnumC3276zk enumC3276zk2 = this.f;
                String str2 = this.d;
                ik.getClass();
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC3276zk2, "telemetryEventType");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "eventType");
                int iOrdinal = enumC3276zk2.ordinal();
                if (iOrdinal == 0) {
                    iA = ik.b.a(str2);
                } else {
                    if (iOrdinal != 1) {
                        throw new C0572ea();
                    }
                    iA = ik.c.a(str2);
                }
                if (iA != 0) {
                    if (iA != 1) {
                        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    }
                    if (this.e.get("samplingRate") == null) {
                        this.e.put("samplingRate", AbstractC2253ZsNJMlC.m25398RSAaYb(100));
                    }
                } else if (this.e.get("samplingRate") == null) {
                    this.e.put("samplingRate", AbstractC2253ZsNJMlC.m25398RSAaYb(AbstractC1322v5.m21639zyhKqkFVOX((((double) 1) - C3172vk.b().getSamplingFactor()) * ((double) 100))));
                }
                String str3 = this.d;
                int iOrdinal2 = this.f.ordinal();
                if (iOrdinal2 == 0) {
                    str = "sdk";
                } else {
                    if (iOrdinal2 != 1) {
                        throw new C0572ea();
                    }
                    str = "template";
                }
                Dk dk2 = new Dk(str3, null, str);
                this.e.put("eventType", dk2.a);
                Map map2 = this.e;
                String string = UUID.randomUUID().toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                map2.put("eventId", string);
                this.e.put("isTemplateEvent", AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(this.f == EnumC3276zk.TEMPLATE));
                Map map3 = this.e;
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(map3, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                String string2 = new JSONObject(map3).toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string2, "toString(...)");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string2, WjRk.Obxjgxg);
                dk2.b = string2;
                com.dev47apps.obsdroidcam.U8 u11 = C3172vk.b;
                this.a = dk2;
                this.b = u11;
                this.c = 1;
                if (u11.mo18936EcrQTnpuWeUzy(null, this) != objM18390jtfZsNJMlC) {
                    dk = dk2;
                    u8 = u11;
                }
                return objM18390jtfZsNJMlC;
                C3172vk c3172vk2 = C3172vk.a;
                this.a = u8;
                this.b = null;
                this.c = 2;
                r0 = u8;
            } catch (Throwable th) {
                r0.mo18937zyhKqkFVOX(null);
                throw th;
            }
        } catch (Exception e) {
            C3172vk c3172vk3 = C3172vk.a;
            e.getMessage();
        }
    }
}
