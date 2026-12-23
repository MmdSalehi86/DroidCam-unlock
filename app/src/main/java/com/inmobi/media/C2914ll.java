package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.unifiedId.InMobiUnifiedIdInterface;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ll, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2914ll {
    public static final com.dev47apps.obsdroidcam.U8 c = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
    public final InterfaceC2650bf a;
    public final LinkedHashSet b;

    public C2914ll(InterfaceC2650bf interfaceC2650bf, LinkedHashSet linkedHashSet) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2650bf, "networkResponse");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashSet, "inMobiUnifiedIdInterfaceSet");
        this.a = interfaceC2650bf;
        this.b = linkedHashSet;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00a6 A[Catch: all -> 0x0031, TryCatch #0 {all -> 0x0031, blocks: (B:13:0x002d, B:35:0x0087, B:36:0x00a0, B:38:0x00a6, B:40:0x00ae, B:41:0x00b9, B:42:0x00bd, B:24:0x0058, B:28:0x0067, B:31:0x0081, B:45:0x00c8), top: B:50:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Object a(JSONObject jSONObject, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2888kl c2888kl;
        JSONObject jSONObject2;
        com.dev47apps.obsdroidcam.U8 u8;
        JSONObject jSONObject3;
        JSONObject jSONObjectA;
        if (abstractC1771ixm instanceof C2888kl) {
            c2888kl = (C2888kl) abstractC1771ixm;
            int i = c2888kl.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2888kl.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2888kl = new C2888kl(this, abstractC1771ixm);
            }
        } else {
            c2888kl = new C2888kl(this, abstractC1771ixm);
        }
        Object obj = c2888kl.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2888kl.e;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                com.dev47apps.obsdroidcam.U8 u9 = c;
                c2888kl.a = jSONObject;
                c2888kl.b = u9;
                c2888kl.e = 1;
                if (u9.mo18936EcrQTnpuWeUzy(null, c2888kl) != objM18390jtfZsNJMlC) {
                    jSONObject2 = jSONObject;
                    u8 = u9;
                }
                return objM18390jtfZsNJMlC;
            }
            if (i2 == 1) {
                u8 = c2888kl.b;
                JSONObject jSONObject4 = c2888kl.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                jSONObject2 = jSONObject4;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u8 = c2888kl.b;
                JSONObject jSONObject5 = c2888kl.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                jSONObject3 = jSONObject5;
            }
            Q9.b(AbstractC2966nl.a(jSONObject3, Q9.b()));
            jSONObjectA = AbstractC2966nl.a(Q9.b());
            for (InMobiUnifiedIdInterface inMobiUnifiedIdInterface : this.b) {
                if (jSONObjectA == null) {
                    AbstractC2966nl.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT));
                } else {
                    AbstractC2966nl.a(inMobiUnifiedIdInterface, jSONObjectA, null);
                }
            }
            this.b.clear();
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            u8.mo18937zyhKqkFVOX(null);
            return ho;
            int iC = this.a.c();
            C2770g6 c2770g6 = EnumC2822i6.b;
            if (iC != 192 && iC != 0) {
                C2836il c2836il = C2836il.a;
                c2888kl.a = jSONObject2;
                c2888kl.b = u8;
                c2888kl.e = 2;
                Object objA = N3.a(C2836il.b, new C2708dl(null), c2888kl);
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA != objM18390jtfZsNJMlC) {
                    jSONObject3 = jSONObject2;
                    Q9.b(AbstractC2966nl.a(jSONObject3, Q9.b()));
                    jSONObjectA = AbstractC2966nl.a(Q9.b());
                    while (r0.hasNext()) {
                        if (jSONObjectA == null) {
                            AbstractC2966nl.a(inMobiUnifiedIdInterface, null, new Error(InMobiUnifiedIdInterface.NO_LOCAL_DATA_PRESENT));
                        } else {
                            AbstractC2966nl.a(inMobiUnifiedIdInterface, jSONObjectA, null);
                        }
                    }
                    this.b.clear();
                    com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    u8.mo18937zyhKqkFVOX(null);
                    return ho2;
                }
                return objM18390jtfZsNJMlC;
            }
            com.dev47apps.obsdroidcam.Ho ho3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            u8.mo18937zyhKqkFVOX(null);
            return ho3;
        } catch (Throwable th) {
            jSONObject.mo18937zyhKqkFVOX(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(int i, String str, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2862jl c2862jl;
        String str2;
        com.dev47apps.obsdroidcam.U8 u8;
        Throwable th;
        com.dev47apps.obsdroidcam.U8 u9;
        String str3;
        if (abstractC1771ixm instanceof C2862jl) {
            c2862jl = (C2862jl) abstractC1771ixm;
            int i2 = c2862jl.f;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2862jl.f = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2862jl = new C2862jl(this, abstractC1771ixm);
            }
        } else {
            c2862jl = new C2862jl(this, abstractC1771ixm);
        }
        Object obj = c2862jl.d;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = c2862jl.f;
        try {
            if (i3 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                com.dev47apps.obsdroidcam.U8 u10 = c;
                c2862jl.b = str;
                c2862jl.c = u10;
                c2862jl.a = i;
                c2862jl.f = 1;
                if (u10.mo18936EcrQTnpuWeUzy(null, c2862jl) != objM18390jtfZsNJMlC) {
                    str2 = str;
                    u8 = u10;
                }
                return objM18390jtfZsNJMlC;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u9 = c2862jl.c;
                str3 = c2862jl.b;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                    a(str3);
                    com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    u9.mo18937zyhKqkFVOX(null);
                    return ho;
                } catch (Throwable th2) {
                    th = th2;
                    u9.mo18937zyhKqkFVOX(null);
                    throw th;
                }
            }
            i = c2862jl.a;
            u8 = c2862jl.c;
            str2 = c2862jl.b;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("errorCode", Integer.valueOf(i));
            C3172vk c3172vk = C3172vk.a;
            C3172vk.b("UnifiedIdNetworkResponseFailure", linkedHashMap, EnumC3276zk.SDK);
            int iC = this.a.c();
            C2770g6 c2770g6 = EnumC2822i6.b;
            if (iC != 192 && iC != 0) {
                C2836il c2836il = C2836il.a;
                c2862jl.b = str2;
                c2862jl.c = u8;
                c2862jl.f = 2;
                Object objA = N3.a(C2836il.b, new C2708dl(null), c2862jl);
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA != objM18390jtfZsNJMlC) {
                    u9 = u8;
                    str3 = str2;
                    a(str3);
                    com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    u9.mo18937zyhKqkFVOX(null);
                    return ho2;
                }
                return objM18390jtfZsNJMlC;
            }
            com.dev47apps.obsdroidcam.Ho ho3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            u8.mo18937zyhKqkFVOX(null);
            return ho3;
        } catch (Throwable th3) {
            com.dev47apps.obsdroidcam.U8 u11 = u8;
            th = th3;
            u9 = u11;
            u9.mo18937zyhKqkFVOX(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0037 A[Catch: all -> 0x0033, JSONException -> 0x0035, Merged into TryCatch #0 {all -> 0x0033, JSONException -> 0x0035, blocks: (B:4:0x000d, B:6:0x0013, B:8:0x001d, B:9:0x0023, B:11:0x0029, B:16:0x0037, B:17:0x003d, B:19:0x0043, B:23:0x005a), top: B:28:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0043 A[Catch: all -> 0x0033, JSONException -> 0x0035, LOOP:0: B:17:0x003d->B:19:0x0043, LOOP_END, Merged into TryCatch #0 {all -> 0x0033, JSONException -> 0x0035, blocks: (B:4:0x000d, B:6:0x0013, B:8:0x001d, B:9:0x0023, B:11:0x0029, B:16:0x0037, B:17:0x003d, B:19:0x0043, B:23:0x005a), top: B:28:0x000b }, TRY_LEAVE] */
    public final void a(String str) {
        Iterator it;
        JSONObject jSONObjectA = AbstractC2966nl.a(Q9.b());
        try {
            if (jSONObjectA != null) {
                if (jSONObjectA.has("ufids") && jSONObjectA.getJSONArray("ufids").length() > 0) {
                    Iterator it2 = this.b.iterator();
                    while (it2.hasNext()) {
                        AbstractC2966nl.a((InMobiUnifiedIdInterface) it2.next(), jSONObjectA, null);
                    }
                } else {
                    it = this.b.iterator();
                    while (it.hasNext()) {
                        AbstractC2966nl.a((InMobiUnifiedIdInterface) it.next(), null, new Error(InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT));
                    }
                }
            } else {
                it = this.b.iterator();
                while (it.hasNext()) {
                    AbstractC2966nl.a((InMobiUnifiedIdInterface) it.next(), null, new Error(InMobiUnifiedIdInterface.NETWORK_FAILURE_AND_NO_LOCAL_DATA_PRESENT));
                }
            }
        } catch (JSONException e) {
            e.printStackTrace();
        } finally {
            this.b.clear();
        }
    }
}
