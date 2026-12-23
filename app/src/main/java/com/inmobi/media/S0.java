package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.network.common.model.AdResponse;
import com.inmobi.media.ads.network.common.model.AdSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class S0 {
    public final C3239y9 a;

    public S0(C3239y9 c3239y9) {
        this.a = c3239y9;
    }

    public abstract com.dev47apps.obsdroidcam.Ho a(AdResponse adResponse, InterfaceC1907DjtfZs interfaceC1907DjtfZs);

    public abstract Object a(vIEcrQTn viecrqtn);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(InterfaceC1907DjtfZs interfaceC1907DjtfZs, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Q0 q0;
        if (abstractC1771ixm instanceof Q0) {
            q0 = (Q0) abstractC1771ixm;
            int i = q0.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                q0.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                q0 = new Q0(this, abstractC1771ixm);
            }
        } else {
            q0 = new Q0(this, abstractC1771ixm);
        }
        Object objA = q0.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = q0.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            interfaceC1907DjtfZs.invoke(C3111tb.a);
            q0.a = interfaceC1907DjtfZs;
            q0.d = 1;
            objA = a(q0);
            if (objA != objM18390jtfZsNJMlC) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            return objA;
        }
        interfaceC1907DjtfZs = q0.a;
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        q0.a = null;
        q0.d = 2;
        Object objA2 = a((String) objA, interfaceC1907DjtfZs, q0);
        return objA2 == objM18390jtfZsNJMlC ? objM18390jtfZsNJMlC : objA2;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:60:0x012b  */
    /* JADX WARN: Code duplicated, block: B:75:0x015b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007a, code lost:
    
        if (r2 == r4) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0103, code lost:
    
        if (a(r0, r14) == r4) goto L51;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x00c7 -> B:32:0x009a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:43:0x00c9 -> B:32:0x009a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00de -> B:32:0x009a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00e0 -> B:32:0x009a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, InterfaceC1907DjtfZs interfaceC1907DjtfZs, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        R0 r0;
        InterfaceC1907DjtfZs interfaceC1907DjtfZs2;
        AdResponse adResponse;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        int i;
        AdResponse adResponse2;
        Iterator it;
        int i2;
        Xg pubContent;
        long jLongValue;
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads2;
        long jLongValue2;
        InterfaceC1907DjtfZs interfaceC1907DjtfZs3 = interfaceC1907DjtfZs;
        if (abstractC1771ixm instanceof R0) {
            r0 = (R0) abstractC1771ixm;
            int i3 = r0.h;
            if ((i3 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                r0.h = i3 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                r0 = new R0(this, abstractC1771ixm);
            }
        } else {
            r0 = new R0(this, abstractC1771ixm);
        }
        Object objA = r0.f;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i4 = r0.h;
        if (i4 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            interfaceC1907DjtfZs3.invoke(Yf.a);
            V0 v0 = V0.a;
            r0.a = interfaceC1907DjtfZs3;
            r0.h = 1;
            objA = v0.a(str, r0);
        } else {
            if (i4 == 1) {
                interfaceC1907DjtfZs3 = (InterfaceC1907DjtfZs) r0.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            } else {
                if (i4 == 2) {
                    i2 = r0.e;
                    i = r0.d;
                    it = r0.c;
                    adResponse2 = r0.b;
                    interfaceC1907DjtfZs2 = (InterfaceC1907DjtfZs) r0.a;
                    try {
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                    } catch (ClassCastException e) {
                        C3239y9 c3239y9 = this.a;
                        if (c3239y9 != null) {
                            c3239y9.a("AdResponseManager", "Error parsing pub content: " + i2, e);
                        }
                    } catch (IllegalArgumentException e2) {
                        C3239y9 c3239y10 = this.a;
                        if (c3239y10 != null) {
                            c3239y10.a("AdResponseManager", "Error parsing pub content: " + i2, e2);
                        }
                    }
                    do {
                        i2 = i;
                        if (it.hasNext()) {
                            Object next = it.next();
                            i = i2 + 1;
                            if (i2 < 0) {
                                AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
                            }
                            pubContent = ((com.inmobi.media.ads.network.common.model.Ad) next).getPubContent();
                            r0.a = interfaceC1907DjtfZs2;
                            r0.b = adResponse2;
                            r0.c = it;
                            r0.d = i;
                            r0.e = i2;
                            r0.h = 2;
                        } else {
                            adResponse = adResponse2;
                            r0.a = adResponse;
                            r0.b = null;
                            r0.c = null;
                            r0.h = 3;
                        }
                    } while (pubContent.a(r0) != objM18390jtfZsNJMlC);
                    return objM18390jtfZsNJMlC;
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                adResponse = (AdResponse) r0.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            }
            AdSet adSet = (AdSet) AbstractC2183aYbLdHgw.m25150OXoBRS(adResponse.getAdSets());
            if (adSet != null) {
                long expiry = adSet.getExpiry();
                Long lValueOf = Long.valueOf(expiry);
                if (expiry <= 0) {
                    lValueOf = null;
                }
                if (lValueOf != null) {
                    jLongValue = lValueOf.longValue();
                } else {
                    jLongValue = -1;
                }
            } else {
                jLongValue = -1;
            }
            if (adSet != null && (ads2 = adSet.getAds()) != null) {
                for (com.inmobi.media.ads.network.common.model.Ad ad : ads2) {
                    Long expiry2 = ad.getExpiry();
                    if (expiry2 == null) {
                        jLongValue2 = jLongValue;
                    } else {
                        if (expiry2.longValue() <= 0) {
                            expiry2 = null;
                        }
                        if (expiry2 != null) {
                            jLongValue2 = expiry2.longValue();
                        } else {
                            jLongValue2 = jLongValue;
                        }
                    }
                    ad.setExpiryTimestampInMillis(jLongValue2 == -1 ? -1L : TimeUnit.SECONDS.toMillis(jLongValue2) + ad.getInsertionTimestampInMillis());
                }
            }
            return adResponse;
        }
        AdResponse adResponse3 = (AdResponse) objA;
        AdSet adSet2 = (AdSet) AbstractC2183aYbLdHgw.m25150OXoBRS(adResponse3.getAdSets());
        if (adSet2 != null && (ads = adSet2.getAds()) != null) {
            i = 0;
            interfaceC1907DjtfZs2 = interfaceC1907DjtfZs3;
            adResponse2 = adResponse3;
            it = ads.iterator();
            do {
                i2 = i;
                if (it.hasNext()) {
                    Object next2 = it.next();
                    i = i2 + 1;
                    if (i2 < 0) {
                        AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
                    }
                    pubContent = ((com.inmobi.media.ads.network.common.model.Ad) next2).getPubContent();
                    r0.a = interfaceC1907DjtfZs2;
                    r0.b = adResponse2;
                    r0.c = it;
                    r0.d = i;
                    r0.e = i2;
                    r0.h = 2;
                } else {
                    adResponse = adResponse2;
                }
            } while (pubContent.a(r0) != objM18390jtfZsNJMlC);
            return objM18390jtfZsNJMlC;
        }
        interfaceC1907DjtfZs2 = interfaceC1907DjtfZs3;
        adResponse = adResponse3;
        r0.a = adResponse;
        r0.b = null;
        r0.c = null;
        r0.h = 3;
    }
}
