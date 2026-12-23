package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class N8 extends AbstractC3246yg {
    public final C3133u7 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N8(Fg fg) {
        super(fg);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fg, "dao");
        this.d = new C3133u7(fg, new M8(this), this.c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(C2806hg c2806hg, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        K8 k8;
        if (abstractC1771ixm instanceof K8) {
            k8 = (K8) abstractC1771ixm;
            int i = k8.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                k8.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                k8 = new K8(this, abstractC1771ixm);
            }
        } else {
            k8 = new K8(this, abstractC1771ixm);
        }
        Object objA = k8.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = k8.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3193wf c3193wf = this.c;
            k8.a = c2806hg;
            k8.d = 1;
            c3193wf.getClass();
            HashMap map = new HashMap(c2806hg.c);
            map.put("User-Agent", AbstractC2757fj.c());
            objA = c3193wf.a.a.a(new Xe(c2806hg.a, map, null, null, null, c2806hg.d, 28), k8);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2806hg = k8.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        InterfaceC2650bf interfaceC2650bf = (InterfaceC2650bf) objA;
        return new C2961ng(c2806hg, interfaceC2650bf.c(), interfaceC2650bf.e());
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00aa A[Catch: Error -> 0x00b9, Exception -> 0x00bd, TryCatch #5 {Error -> 0x00b9, Exception -> 0x00bd, blocks: (B:47:0x00a2, B:49:0x00aa, B:55:0x00c1, B:58:0x00db), top: B:104:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c1 A[Catch: Error -> 0x00b9, Exception -> 0x00bd, TryCatch #5 {Error -> 0x00b9, Exception -> 0x00bd, blocks: (B:47:0x00a2, B:49:0x00aa, B:55:0x00c1, B:58:0x00db), top: B:104:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00da  */
    /* JADX WARN: Code duplicated, block: B:58:0x00db A[Catch: Error -> 0x00b9, Exception -> 0x00bd, TRY_LEAVE, TryCatch #5 {Error -> 0x00b9, Exception -> 0x00bd, blocks: (B:47:0x00a2, B:49:0x00aa, B:55:0x00c1, B:58:0x00db), top: B:104:0x00a2 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fb A[Catch: Error -> 0x0054, Exception -> 0x0057, TryCatch #4 {Error -> 0x0054, Exception -> 0x0057, blocks: (B:24:0x004f, B:66:0x00f3, B:68:0x00fb, B:72:0x0123, B:75:0x012a, B:71:0x0121, B:78:0x0130, B:31:0x005e, B:34:0x0069), top: B:103:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0120  */
    /* JADX WARN: Code duplicated, block: B:71:0x0121 A[Catch: Error -> 0x0054, Exception -> 0x0057, TryCatch #4 {Error -> 0x0054, Exception -> 0x0057, blocks: (B:24:0x004f, B:66:0x00f3, B:68:0x00fb, B:72:0x0123, B:75:0x012a, B:71:0x0121, B:78:0x0130, B:31:0x005e, B:34:0x0069), top: B:103:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x0129  */
    /* JADX WARN: Code duplicated, block: B:75:0x012a A[Catch: Error -> 0x0054, Exception -> 0x0057, TryCatch #4 {Error -> 0x0054, Exception -> 0x0057, blocks: (B:24:0x004f, B:66:0x00f3, B:68:0x00fb, B:72:0x0123, B:75:0x012a, B:71:0x0121, B:78:0x0130, B:31:0x005e, B:34:0x0069), top: B:103:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x012e  */
    /* JADX WARN: Code duplicated, block: B:78:0x0130 A[Catch: Error -> 0x0054, Exception -> 0x0057, TRY_LEAVE, TryCatch #4 {Error -> 0x0054, Exception -> 0x0057, blocks: (B:24:0x004f, B:66:0x00f3, B:68:0x00fb, B:72:0x0123, B:75:0x012a, B:71:0x0121, B:78:0x0130, B:31:0x005e, B:34:0x0069), top: B:103:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0143  */
    /* JADX WARN: Code duplicated, block: B:88:0x0164  */
    /* JADX WARN: Code duplicated, block: B:89:0x016c  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code duplicated, block: B:96:0x019d  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a5  */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x014f, code lost:
    
        if (r0.a(r15) == r1) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0189, code lost:
    
        if (r14.a(r15) == r1) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01c1, code lost:
    
        if (r14.a(r15) == r1) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(C2806hg c2806hg, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        L8 l8;
        Exception exc;
        C2806hg c2806hg2;
        Error error;
        C2806hg c2806hg3;
        WeakReference weakReference;
        InterfaceC3168vg interfaceC3168vg;
        WeakReference weakReference2;
        InterfaceC3168vg interfaceC3168vg2;
        C2806hg c2806hg4;
        InterfaceC3168vg interfaceC3168vg3;
        Object objA;
        C2806hg c2806hg5;
        C2806hg c2806hg6;
        InterfaceC3168vg interfaceC3168vg4;
        C2961ng c2961ng;
        C2806hg c2806hg7;
        Object objA2;
        if (abstractC1771ixm instanceof L8) {
            l8 = (L8) abstractC1771ixm;
            int i = l8.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                l8.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                l8 = new L8(this, abstractC1771ixm);
            }
        } else {
            l8 = new L8(this, abstractC1771ixm);
        }
        L8 l9 = l8;
        Object objA3 = l9.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        ?? r2 = l9.e;
        try {
            try {
                switch (r2) {
                    case 0:
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA3);
                        String str = c2806hg.b;
                        WeakReference weakReference3 = (WeakReference) this.b.get(c2806hg.h);
                        InterfaceC3168vg interfaceC3168vg5 = weakReference3 != null ? (InterfaceC3168vg) weakReference3.get() : null;
                        String str2 = c2806hg.e;
                        l9.a = c2806hg;
                        l9.b = interfaceC3168vg5;
                        l9.e = 1;
                        Object objA4 = a(str2, l9);
                        if (objA4 != objM18390jtfZsNJMlC) {
                            c2806hg4 = c2806hg;
                            interfaceC3168vg3 = interfaceC3168vg5;
                            objA3 = objA4;
                            try {
                                if (!((Boolean) objA3).booleanValue()) {
                                    AbstractC3246yg.a(0, "Database capacity exceeded for pings", (short) 2248, c2806hg4, System.currentTimeMillis(), interfaceC3168vg3);
                                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                }
                                Fg fg = this.a;
                                l9.a = c2806hg4;
                                l9.b = interfaceC3168vg3;
                                l9.e = 2;
                                objA = fg.a.a("pings", Gg.a(c2806hg4), 4, l9);
                                if (objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                }
                                if (objA != objM18390jtfZsNJMlC) {
                                    c2806hg5 = c2806hg4;
                                    l9.a = c2806hg5;
                                    l9.b = interfaceC3168vg3;
                                    l9.e = 3;
                                    objA3 = a(c2806hg5, l9);
                                    if (objA3 != objM18390jtfZsNJMlC) {
                                        c2806hg6 = c2806hg5;
                                        interfaceC3168vg4 = interfaceC3168vg3;
                                        c2961ng = (C2961ng) objA3;
                                        if (AbstractC3039qg.a(c2961ng)) {
                                            String str3 = c2961ng.a.b;
                                            l9.a = c2806hg6;
                                            l9.b = null;
                                            l9.e = 4;
                                            AbstractC3246yg.a(c2961ng, interfaceC3168vg4);
                                            objA2 = this.a.a.a("pings", "id=?", new String[]{c2961ng.a.b}, l9);
                                            if (objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                                objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                            }
                                            if (objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                                objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                            }
                                            if (objA2 == objM18390jtfZsNJMlC) {
                                            }
                                            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                        }
                                        String str4 = c2961ng.a.b;
                                        l9.a = c2806hg6;
                                        l9.b = null;
                                        l9.e = 5;
                                        if (a(c2961ng, interfaceC3168vg4, l9) != objM18390jtfZsNJMlC) {
                                            c2806hg7 = c2806hg6;
                                            C3133u7 c3133u7 = this.d;
                                            l9.a = c2806hg7;
                                            l9.e = 6;
                                        }
                                    }
                                }
                            } catch (Error e) {
                                e = e;
                                c2806hg = c2806hg4;
                                c2806hg3 = c2806hg;
                                error = e;
                                error.getMessage();
                                weakReference2 = (WeakReference) this.b.get(c2806hg3.h);
                                if (weakReference2 != null) {
                                    interfaceC3168vg2 = (InterfaceC3168vg) weakReference2.get();
                                } else {
                                    interfaceC3168vg2 = null;
                                }
                                AbstractC3246yg.a(0, error.getMessage(), (short) 2251, c2806hg3, System.currentTimeMillis(), interfaceC3168vg2);
                                C3133u7 c3133u8 = this.d;
                                l9.a = null;
                                l9.b = null;
                                l9.e = 8;
                            } catch (Exception e2) {
                                e = e2;
                                c2806hg = c2806hg4;
                                c2806hg2 = c2806hg;
                                exc = e;
                                exc.getMessage();
                                weakReference = (WeakReference) this.b.get(c2806hg2.h);
                                if (weakReference != null) {
                                    interfaceC3168vg = (InterfaceC3168vg) weakReference.get();
                                } else {
                                    interfaceC3168vg = null;
                                }
                                AbstractC3246yg.a(0, exc.getMessage(), (short) 2250, c2806hg2, System.currentTimeMillis(), interfaceC3168vg);
                                C3133u7 c3133u9 = this.d;
                                l9.a = null;
                                l9.b = null;
                                l9.e = 7;
                            }
                            break;
                        }
                        return objM18390jtfZsNJMlC;
                    case 1:
                        InterfaceC3168vg interfaceC3168vg6 = l9.b;
                        C2806hg c2806hg8 = l9.a;
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA3);
                        interfaceC3168vg3 = interfaceC3168vg6;
                        c2806hg4 = c2806hg8;
                        if (!((Boolean) objA3).booleanValue()) {
                            AbstractC3246yg.a(0, "Database capacity exceeded for pings", (short) 2248, c2806hg4, System.currentTimeMillis(), interfaceC3168vg3);
                            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                        Fg fg2 = this.a;
                        l9.a = c2806hg4;
                        l9.b = interfaceC3168vg3;
                        l9.e = 2;
                        objA = fg2.a.a("pings", Gg.a(c2806hg4), 4, l9);
                        if (objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                            objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                        if (objA != objM18390jtfZsNJMlC) {
                            c2806hg5 = c2806hg4;
                            l9.a = c2806hg5;
                            l9.b = interfaceC3168vg3;
                            l9.e = 3;
                            objA3 = a(c2806hg5, l9);
                            if (objA3 != objM18390jtfZsNJMlC) {
                                c2806hg6 = c2806hg5;
                                interfaceC3168vg4 = interfaceC3168vg3;
                                c2961ng = (C2961ng) objA3;
                                if (AbstractC3039qg.a(c2961ng)) {
                                    String str5 = c2961ng.a.b;
                                    l9.a = c2806hg6;
                                    l9.b = null;
                                    l9.e = 4;
                                    AbstractC3246yg.a(c2961ng, interfaceC3168vg4);
                                    objA2 = this.a.a.a("pings", "id=?", new String[]{c2961ng.a.b}, l9);
                                    if (objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                        objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                    }
                                    if (objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                        objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                    }
                                    if (objA2 == objM18390jtfZsNJMlC) {
                                    }
                                    return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                }
                                String str6 = c2961ng.a.b;
                                l9.a = c2806hg6;
                                l9.b = null;
                                l9.e = 5;
                                if (a(c2961ng, interfaceC3168vg4, l9) != objM18390jtfZsNJMlC) {
                                    c2806hg7 = c2806hg6;
                                    C3133u7 c3133u10 = this.d;
                                    l9.a = c2806hg7;
                                    l9.e = 6;
                                }
                            }
                            break;
                        }
                        return objM18390jtfZsNJMlC;
                    case 2:
                        InterfaceC3168vg interfaceC3168vg7 = l9.b;
                        C2806hg c2806hg9 = l9.a;
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA3);
                        interfaceC3168vg3 = interfaceC3168vg7;
                        c2806hg5 = c2806hg9;
                        l9.a = c2806hg5;
                        l9.b = interfaceC3168vg3;
                        l9.e = 3;
                        objA3 = a(c2806hg5, l9);
                        if (objA3 != objM18390jtfZsNJMlC) {
                            c2806hg6 = c2806hg5;
                            interfaceC3168vg4 = interfaceC3168vg3;
                            c2961ng = (C2961ng) objA3;
                            if (AbstractC3039qg.a(c2961ng)) {
                                String str7 = c2961ng.a.b;
                                l9.a = c2806hg6;
                                l9.b = null;
                                l9.e = 4;
                                AbstractC3246yg.a(c2961ng, interfaceC3168vg4);
                                objA2 = this.a.a.a("pings", "id=?", new String[]{c2961ng.a.b}, l9);
                                if (objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                    objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                }
                                if (objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                    objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                                }
                                if (objA2 == objM18390jtfZsNJMlC) {
                                }
                                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                            }
                            String str8 = c2961ng.a.b;
                            l9.a = c2806hg6;
                            l9.b = null;
                            l9.e = 5;
                            if (a(c2961ng, interfaceC3168vg4, l9) != objM18390jtfZsNJMlC) {
                                c2806hg7 = c2806hg6;
                                C3133u7 c3133u11 = this.d;
                                l9.a = c2806hg7;
                                l9.e = 6;
                            }
                            break;
                        }
                        return objM18390jtfZsNJMlC;
                    case 3:
                        interfaceC3168vg4 = l9.b;
                        c2806hg6 = l9.a;
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA3);
                        c2961ng = (C2961ng) objA3;
                        if (AbstractC3039qg.a(c2961ng)) {
                            String str9 = c2961ng.a.b;
                            l9.a = c2806hg6;
                            l9.b = null;
                            l9.e = 4;
                            AbstractC3246yg.a(c2961ng, interfaceC3168vg4);
                            objA2 = this.a.a.a("pings", "id=?", new String[]{c2961ng.a.b}, l9);
                            if (objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                            }
                            if (objA2 == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                                objA2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                            }
                            if (objA2 == objM18390jtfZsNJMlC) {
                            }
                            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                        }
                        String str10 = c2961ng.a.b;
                        l9.a = c2806hg6;
                        l9.b = null;
                        l9.e = 5;
                        if (a(c2961ng, interfaceC3168vg4, l9) != objM18390jtfZsNJMlC) {
                            c2806hg7 = c2806hg6;
                            C3133u7 c3133u12 = this.d;
                            l9.a = c2806hg7;
                            l9.e = 6;
                        }
                        break;
                        return objM18390jtfZsNJMlC;
                    case 4:
                    case 6:
                        C2806hg c2806hg10 = l9.a;
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA3);
                        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    case 5:
                        c2806hg7 = l9.a;
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA3);
                        C3133u7 c3133u13 = this.d;
                        l9.a = c2806hg7;
                        l9.e = 6;
                        break;
                    case 7:
                    case 8:
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA3);
                        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Error e3) {
                e = e3;
            } catch (Exception e4) {
                e = e4;
            }
        } catch (Error e5) {
            error = e5;
            c2806hg3 = r2;
            error.getMessage();
            weakReference2 = (WeakReference) this.b.get(c2806hg3.h);
            if (weakReference2 != null) {
                interfaceC3168vg2 = (InterfaceC3168vg) weakReference2.get();
            } else {
                interfaceC3168vg2 = null;
            }
            AbstractC3246yg.a(0, error.getMessage(), (short) 2251, c2806hg3, System.currentTimeMillis(), interfaceC3168vg2);
            C3133u7 c3133u14 = this.d;
            l9.a = null;
            l9.b = null;
            l9.e = 8;
        } catch (Exception e6) {
            exc = e6;
            c2806hg2 = r2;
            exc.getMessage();
            weakReference = (WeakReference) this.b.get(c2806hg2.h);
            if (weakReference != null) {
                interfaceC3168vg = (InterfaceC3168vg) weakReference.get();
            } else {
                interfaceC3168vg = null;
            }
            AbstractC3246yg.a(0, exc.getMessage(), (short) 2250, c2806hg2, System.currentTimeMillis(), interfaceC3168vg);
            C3133u7 c3133u15 = this.d;
            l9.a = null;
            l9.b = null;
            l9.e = 7;
        }
    }
}
