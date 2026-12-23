package com.inmobi.media;

import android.content.Context;
import android.webkit.MimeTypeMap;
import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C1451y;
import com.dev47apps.obsdroidcam.C1527zm;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Io {
    public static final Io a = new Io();
    public static final Cb b = new Cb();
    public static final Bo c;

    static {
        Context context = AbstractC2757fj.a;
        c = context != null ? new Bo(context, a()) : null;
    }

    public static AdConfig.WebAssetCacheConfig a() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        return ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getWebAssetCache();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:101:0x01ce A[Catch: Exception -> 0x01ec, zm -> 0x01f1, PHI: r0 r2 r6 r10 r13 r14 r18 r19
  0x01ce: PHI (r0v31 java.lang.Object) = (r0v25 java.lang.Object), (r0v1 java.lang.Object) binds: [B:99:0x01cb, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x01ce: PHI (r2v7 com.inmobi.media.x9) = (r2v1 com.inmobi.media.x9), (r2v16 com.inmobi.media.x9) binds: [B:99:0x01cb, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x01ce: PHI (r6v8 java.lang.String) = (r6v7 java.lang.String), (r6v11 java.lang.String) binds: [B:99:0x01cb, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x01ce: PHI (r10v8 java.util.Map) = (r10v2 java.util.Map), (r10v19 java.util.Map) binds: [B:99:0x01cb, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x01ce: PHI (r13v12 java.lang.String) = (r13v9 java.lang.String), (r13v21 java.lang.String) binds: [B:99:0x01cb, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x01ce: PHI (r14v7 long) = (r14v1 long), (r14v15 long) binds: [B:99:0x01cb, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x01ce: PHI (r18v6 java.lang.String) = (r18v2 java.lang.String), (r18v7 java.lang.String) binds: [B:99:0x01cb, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE]
  0x01ce: PHI (r19v15 java.lang.Object) = (r19v9 java.lang.Object), (r19v18 java.lang.Object) binds: [B:99:0x01cb, B:25:0x007a] A[DONT_GENERATE, DONT_INLINE], TryCatch #20 {zm -> 0x01f1, Exception -> 0x01ec, blocks: (B:101:0x01ce, B:103:0x01d2, B:98:0x01a2), top: B:162:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x01d2 A[Catch: Exception -> 0x01ec, zm -> 0x01f1, TRY_LEAVE, TryCatch #20 {zm -> 0x01f1, Exception -> 0x01ec, blocks: (B:101:0x01ce, B:103:0x01d2, B:98:0x01a2), top: B:162:0x01a2 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:114:0x020f  */
    /* JADX WARN: Code duplicated, block: B:116:0x0212 A[Catch: zm -> 0x0242, Exception -> 0x0247, TryCatch #12 {zm -> 0x0242, blocks: (B:116:0x0212, B:118:0x0218, B:121:0x022a, B:126:0x0249, B:129:0x0292, B:131:0x02b5, B:105:0x01e8, B:111:0x01f7, B:96:0x0195), top: B:157:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0292 A[Catch: zm -> 0x0242, Exception -> 0x0247, TryCatch #12 {zm -> 0x0242, blocks: (B:116:0x0212, B:118:0x0218, B:121:0x022a, B:126:0x0249, B:129:0x0292, B:131:0x02b5, B:105:0x01e8, B:111:0x01f7, B:96:0x0195), top: B:157:0x0195 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:145:0x02f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Instruction removed from duplicated block: B:103:0x01d2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:129:0x0292, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x02d2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:145:0x02f8, please report this as an issue */
    public final Object a(String str, InterfaceC3213x9 interfaceC3213x9, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Fo fo;
        Map linkedHashMap;
        long jCurrentTimeMillis;
        Object obj;
        String str2;
        String str3;
        Object obj2;
        String str4;
        String str5;
        InterfaceC2650bf interfaceC2650bf;
        Cb cb;
        InterfaceC2650bf interfaceC2650bf2;
        long j;
        InterfaceC3213x9 interfaceC3213x10;
        InterfaceC3213x9 interfaceC3213x11;
        InterfaceC3213x9 interfaceC3213x12 = interfaceC3213x9;
        if (abstractC1771ixm instanceof Fo) {
            fo = (Fo) abstractC1771ixm;
            int i = fo.i;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                fo.i = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                fo = new Fo(this, abstractC1771ixm);
            }
        } else {
            fo = new Fo(this, abstractC1771ixm);
        }
        Object objA = fo.g;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = fo.i;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            Bo bo = c;
            if (bo == null || bo.a == null) {
                if (interfaceC3213x12 == null) {
                    return null;
                }
                ((C3239y9) interfaceC3213x12).b("WebResourceHandler", "WebAsset Cache Helper was not Initialized. " + bo + " for URL: " + str);
                return null;
            }
            linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("url", str);
            jCurrentTimeMillis = System.currentTimeMillis();
            try {
                String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(str);
                String mimeTypeFromExtension = N3.a(fileExtensionFromUrl) ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileExtensionFromUrl) : null;
                String str6 = (mimeTypeFromExtension == null || mimeTypeFromExtension.length() == 0) ? "text/html" : mimeTypeFromExtension;
                if (interfaceC3213x12 != null) {
                    try {
                        StringBuilder sb = new StringBuilder();
                        str4 = "WebResourceHandler";
                        try {
                            try {
                                sb.append("mimeType is ");
                                sb.append(str6);
                                sb.append(" for ");
                                sb.append(str);
                                try {
                                    obj2 = "errorCode";
                                    str2 = str4;
                                    try {
                                        try {
                                            ((C3239y9) interfaceC3213x12).a(str2, sb.toString());
                                        } catch (C1527zm e) {
                                            e = e;
                                            obj = obj2;
                                            str3 = str;
                                            linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2193));
                                            if (interfaceC3213x12 != null) {
                                                ((C3239y9) interfaceC3213x12).a(str2, "Timeout occurred for url: " + str3, e);
                                            }
                                            linkedHashMap.put("networkType", F5.o());
                                            linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
                                            C3172vk c3172vk = C3172vk.a;
                                            C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
                                            return null;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        obj = obj2;
                                        linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2195));
                                        if (interfaceC3213x12 != null) {
                                            ((C3239y9) interfaceC3213x12).a(str2, "Unhandled exception occurred: " + e.getMessage(), e);
                                        }
                                        linkedHashMap.put("networkType", F5.o());
                                        linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
                                        C3172vk c3172vk2 = C3172vk.a;
                                        C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
                                        return null;
                                    }
                                } catch (C1527zm e3) {
                                    e = e3;
                                    obj2 = "errorCode";
                                    str2 = str4;
                                }
                            } catch (C1527zm e4) {
                                e = e4;
                                obj2 = "errorCode";
                                str2 = str4;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            obj2 = "errorCode";
                            str2 = str4;
                            obj = obj2;
                            linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2195));
                            if (interfaceC3213x12 != null) {
                                ((C3239y9) interfaceC3213x12).a(str2, "Unhandled exception occurred: " + e.getMessage(), e);
                            }
                            linkedHashMap.put("networkType", F5.o());
                            linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
                            C3172vk c3172vk3 = C3172vk.a;
                            C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
                            return null;
                        }
                    } catch (C1527zm e6) {
                        e = e6;
                        obj2 = "errorCode";
                        str2 = "WebResourceHandler";
                    } catch (Exception e7) {
                        e = e7;
                        obj2 = "errorCode";
                        str2 = "WebResourceHandler";
                    }
                } else {
                    obj2 = "errorCode";
                    str2 = "WebResourceHandler";
                }
                try {
                    InputStream inputStreamA = bo.a(str, interfaceC3213x12);
                    if (inputStreamA != null) {
                        if (interfaceC3213x12 != null) {
                            ((C3239y9) interfaceC3213x12).a(str2, "Found in cache: " + str);
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("url", str);
                        C3172vk c3172vk4 = C3172vk.a;
                        C3172vk.b("ResourceCacheHit", linkedHashMap2, EnumC3276zk.SDK);
                        return N3.a(inputStreamA, str6);
                    }
                    Cb cb2 = b;
                    Go go = new Go(str, interfaceC3213x12, null);
                    fo.a = str;
                    fo.b = interfaceC3213x12;
                    fo.c = linkedHashMap;
                    fo.d = str6;
                    fo.f = jCurrentTimeMillis;
                    fo.i = 1;
                    objA = cb2.a(str, go, fo);
                    if (objA != objM18390jtfZsNJMlC) {
                        str3 = str;
                        str5 = str6;
                        InterfaceC2437x288c8471 interfaceC2437x288c8471 = (InterfaceC2437x288c8471) objA;
                        str4 = str2;
                        long jMax = ((long) Math.max(1, a().getMaxRetries())) * ((long) a().getTimeout());
                        Ho ho = new Ho(interfaceC3213x12, str3, interfaceC2437x288c8471, null);
                        fo.a = str3;
                        fo.b = interfaceC3213x12;
                        fo.c = linkedHashMap;
                        fo.d = str5;
                        fo.f = jCurrentTimeMillis;
                        fo.i = 2;
                        objA = com.dev47apps.obsdroidcam.Dm.m17260ixm(jMax, ho, fo);
                        if (objA == objM18390jtfZsNJMlC) {
                            interfaceC2650bf = (InterfaceC2650bf) objA;
                            if (interfaceC3213x12 != null) {
                                str2 = str4;
                                ((C3239y9) interfaceC3213x12).c(str2, "Response received for url: " + str3);
                            } else {
                                str2 = str4;
                            }
                            cb = b;
                            fo.a = str3;
                            fo.b = interfaceC3213x12;
                            fo.c = linkedHashMap;
                            fo.d = str5;
                            fo.e = interfaceC2650bf;
                            fo.f = jCurrentTimeMillis;
                            fo.i = 3;
                            if (cb.a(str3, fo) != objM18390jtfZsNJMlC) {
                                interfaceC2650bf2 = interfaceC2650bf;
                                if (interfaceC2650bf2 == null) {
                                }
                                if (interfaceC3213x12 != null) {
                                    ((C3239y9) interfaceC3213x12).b(str2, "onFailedResponse: " + str3 + " " + interfaceC2650bf2);
                                }
                                obj = obj2;
                                linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2194));
                            }
                        }
                    }
                    return objM18390jtfZsNJMlC;
                } catch (C1527zm e8) {
                    e = e8;
                    obj = obj2;
                    str3 = str;
                }
            } catch (C1527zm e9) {
                e = e9;
                obj = "errorCode";
                str2 = "WebResourceHandler";
            } catch (Exception e10) {
                e = e10;
                obj = "errorCode";
                str2 = "WebResourceHandler";
                linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2195));
                if (interfaceC3213x12 != null) {
                    ((C3239y9) interfaceC3213x12).a(str2, "Unhandled exception occurred: " + e.getMessage(), e);
                }
                linkedHashMap.put("networkType", F5.o());
                linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
                C3172vk c3172vk5 = C3172vk.a;
                C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
                return null;
            }
        } else if (i2 == 1) {
            j = fo.f;
            str5 = fo.d;
            linkedHashMap = fo.c;
            interfaceC3213x10 = fo.b;
            str3 = fo.a;
            try {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                obj2 = "errorCode";
                str2 = "WebResourceHandler";
                jCurrentTimeMillis = j;
                interfaceC3213x12 = interfaceC3213x10;
                try {
                    InterfaceC2437x288c8471 interfaceC2437x288c8472 = (InterfaceC2437x288c8471) objA;
                    str4 = str2;
                    try {
                        long jMax2 = ((long) Math.max(1, a().getMaxRetries())) * ((long) a().getTimeout());
                        Ho ho2 = new Ho(interfaceC3213x12, str3, interfaceC2437x288c8472, null);
                        fo.a = str3;
                        fo.b = interfaceC3213x12;
                        fo.c = linkedHashMap;
                        fo.d = str5;
                        fo.f = jCurrentTimeMillis;
                        fo.i = 2;
                        objA = com.dev47apps.obsdroidcam.Dm.m17260ixm(jMax2, ho2, fo);
                        if (objA == objM18390jtfZsNJMlC) {
                            interfaceC2650bf = (InterfaceC2650bf) objA;
                            if (interfaceC3213x12 != null) {
                                str2 = str4;
                                ((C3239y9) interfaceC3213x12).c(str2, "Response received for url: " + str3);
                            } else {
                                str2 = str4;
                            }
                            cb = b;
                            fo.a = str3;
                            fo.b = interfaceC3213x12;
                            fo.c = linkedHashMap;
                            fo.d = str5;
                            fo.e = interfaceC2650bf;
                            fo.f = jCurrentTimeMillis;
                            fo.i = 3;
                            if (cb.a(str3, fo) != objM18390jtfZsNJMlC) {
                                interfaceC2650bf2 = interfaceC2650bf;
                                if (interfaceC2650bf2 == null) {
                                }
                                if (interfaceC3213x12 != null) {
                                    ((C3239y9) interfaceC3213x12).b(str2, "onFailedResponse: " + str3 + " " + interfaceC2650bf2);
                                }
                                obj = obj2;
                                linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2194));
                            }
                        }
                        return objM18390jtfZsNJMlC;
                    } catch (C1527zm e11) {
                        e = e11;
                        str2 = str4;
                        obj = obj2;
                    } catch (Exception e12) {
                        e = e12;
                        str2 = str4;
                        obj = obj2;
                        linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2195));
                        if (interfaceC3213x12 != null) {
                            ((C3239y9) interfaceC3213x12).a(str2, "Unhandled exception occurred: " + e.getMessage(), e);
                        }
                        linkedHashMap.put("networkType", F5.o());
                        linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
                        C3172vk c3172vk6 = C3172vk.a;
                        C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
                        return null;
                    }
                } catch (C1527zm e13) {
                    e = e13;
                    obj = obj2;
                }
            } catch (C1527zm e14) {
                e = e14;
                obj = "errorCode";
                str2 = "WebResourceHandler";
                jCurrentTimeMillis = j;
                interfaceC3213x12 = interfaceC3213x10;
            } catch (Exception e15) {
                e = e15;
                interfaceC3213x11 = interfaceC3213x10;
                obj = "errorCode";
                str2 = "WebResourceHandler";
                jCurrentTimeMillis = j;
                interfaceC3213x12 = interfaceC3213x11;
                linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2195));
                if (interfaceC3213x12 != null) {
                    ((C3239y9) interfaceC3213x12).a(str2, "Unhandled exception occurred: " + e.getMessage(), e);
                }
                linkedHashMap.put("networkType", F5.o());
                linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
                C3172vk c3172vk7 = C3172vk.a;
                C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
                return null;
            }
        } else {
            if (i2 == 2) {
                j = fo.f;
                str5 = fo.d;
                Map map = fo.c;
                interfaceC3213x11 = fo.b;
                String str7 = fo.a;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                    obj2 = "errorCode";
                    str4 = "WebResourceHandler";
                    jCurrentTimeMillis = j;
                    interfaceC3213x12 = interfaceC3213x11;
                    str3 = str7;
                    linkedHashMap = map;
                    interfaceC2650bf = (InterfaceC2650bf) objA;
                    if (interfaceC3213x12 != null) {
                        str2 = str4;
                        ((C3239y9) interfaceC3213x12).c(str2, "Response received for url: " + str3);
                    } else {
                        str2 = str4;
                    }
                    cb = b;
                    fo.a = str3;
                    fo.b = interfaceC3213x12;
                    fo.c = linkedHashMap;
                    fo.d = str5;
                    fo.e = interfaceC2650bf;
                    fo.f = jCurrentTimeMillis;
                    fo.i = 3;
                    if (cb.a(str3, fo) != objM18390jtfZsNJMlC) {
                        interfaceC2650bf2 = interfaceC2650bf;
                        if (interfaceC2650bf2 == null) {
                        }
                        if (interfaceC3213x12 != null) {
                            ((C3239y9) interfaceC3213x12).b(str2, "onFailedResponse: " + str3 + " " + interfaceC2650bf2);
                        }
                        obj = obj2;
                        linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2194));
                    }
                    return objM18390jtfZsNJMlC;
                } catch (C1527zm e16) {
                    e = e16;
                    str3 = str7;
                    linkedHashMap = map;
                    interfaceC3213x10 = interfaceC3213x11;
                    obj = "errorCode";
                    str2 = "WebResourceHandler";
                    jCurrentTimeMillis = j;
                    interfaceC3213x12 = interfaceC3213x10;
                } catch (Exception e17) {
                    e = e17;
                    linkedHashMap = map;
                    obj = "errorCode";
                    str2 = "WebResourceHandler";
                    jCurrentTimeMillis = j;
                    interfaceC3213x12 = interfaceC3213x11;
                    linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2195));
                    if (interfaceC3213x12 != null) {
                        ((C3239y9) interfaceC3213x12).a(str2, "Unhandled exception occurred: " + e.getMessage(), e);
                    }
                    linkedHashMap.put("networkType", F5.o());
                    linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
                    C3172vk c3172vk8 = C3172vk.a;
                    C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
                    return null;
                }
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j = fo.f;
                interfaceC2650bf2 = fo.e;
                str5 = fo.d;
                linkedHashMap = fo.c;
                interfaceC3213x10 = fo.b;
                String str8 = fo.a;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
                    str3 = str8;
                    obj2 = "errorCode";
                    str2 = "WebResourceHandler";
                    jCurrentTimeMillis = j;
                    interfaceC3213x12 = interfaceC3213x10;
                    if (interfaceC2650bf2 == null && Fl.a(interfaceC2650bf2) && interfaceC2650bf2.d().mo20790RSAaY(EcrQTnpu.f22756EcrQTnpuWeUzy).length() > 0) {
                        if (interfaceC3213x12 != null) {
                            ((C3239y9) interfaceC3213x12).c(str2, "onSuccessfulResponse: " + str3);
                        }
                        linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
                        linkedHashMap.put("size", AbstractC2253ZsNJMlC.m25402oBRSAaY(((long) interfaceC2650bf2.b().c) / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE));
                        linkedHashMap.put("networkType", F5.o());
                        C3172vk c3172vk9 = C3172vk.a;
                        C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
                        C1451y c1451y = AbstractC2779gf.a;
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2650bf2, "<this>");
                        return N3.a(new ByteArrayInputStream(interfaceC2650bf2.d().mo20801jtfZsNJMlC()), str5);
                    }
                    if (interfaceC3213x12 != null) {
                        ((C3239y9) interfaceC3213x12).b(str2, "onFailedResponse: " + str3 + " " + interfaceC2650bf2);
                    }
                    obj = obj2;
                    try {
                        linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2194));
                    } catch (C1527zm e18) {
                        e = e18;
                        linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2193));
                        if (interfaceC3213x12 != null) {
                            ((C3239y9) interfaceC3213x12).a(str2, "Timeout occurred for url: " + str3, e);
                        }
                    } catch (Exception e19) {
                        e = e19;
                        linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2195));
                        if (interfaceC3213x12 != null) {
                            ((C3239y9) interfaceC3213x12).a(str2, "Unhandled exception occurred: " + e.getMessage(), e);
                        }
                    }
                } catch (C1527zm e20) {
                    e = e20;
                    str3 = str8;
                    obj = "errorCode";
                    str2 = "WebResourceHandler";
                    jCurrentTimeMillis = j;
                    interfaceC3213x12 = interfaceC3213x10;
                } catch (Exception e21) {
                    e = e21;
                    obj = "errorCode";
                    str2 = "WebResourceHandler";
                    jCurrentTimeMillis = j;
                    interfaceC3213x12 = interfaceC3213x10;
                    linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2195));
                    if (interfaceC3213x12 != null) {
                        ((C3239y9) interfaceC3213x12).a(str2, "Unhandled exception occurred: " + e.getMessage(), e);
                    }
                    linkedHashMap.put("networkType", F5.o());
                    linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
                    C3172vk c3172vk10 = C3172vk.a;
                    C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
                    return null;
                }
            }
            obj = "errorCode";
            str2 = "WebResourceHandler";
            jCurrentTimeMillis = j;
            interfaceC3213x12 = interfaceC3213x10;
            linkedHashMap.put(obj, AbstractC2253ZsNJMlC.m25401jtfZsNJMlC((short) 2193));
            if (interfaceC3213x12 != null) {
                ((C3239y9) interfaceC3213x12).a(str2, "Timeout occurred for url: " + str3, e);
            }
        }
        linkedHashMap.put("networkType", F5.o());
        linkedHashMap.put("latency", AbstractC2253ZsNJMlC.m25402oBRSAaY(System.currentTimeMillis() - jCurrentTimeMillis));
        C3172vk c3172vk11 = C3172vk.a;
        C3172vk.b("ResourceCacheMiss", linkedHashMap, EnumC3276zk.SDK);
        return null;
    }

    public static InterfaceC2437x288c8471 a(String str, InterfaceC3213x9 interfaceC3213x9) {
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("WebResourceHandler", "downloadResourceFile(): " + str);
        }
        return ((F9) Ve.d.getValue()).a(new Xe(str, null, new Ok(a().getTimeout(), a().getTimeout(), a().getTimeout()), null, new Vi(500L, a().getMaxRetries()), false, 42));
    }
}
