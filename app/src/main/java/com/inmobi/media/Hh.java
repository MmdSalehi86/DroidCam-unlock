package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2263LdHgwGPDjt;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public final class Hh {
    public final com.dev47apps.obsdroidcam.U8 a = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
    public WeakReference b = new WeakReference(null);
    public int c;

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Fh fh;
        InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt;
        if (abstractC1771ixm instanceof Fh) {
            fh = (Fh) abstractC1771ixm;
            int i = fh.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                fh.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                fh = new Fh(this, abstractC1771ixm);
            }
        } else {
            fh = new Fh(this, abstractC1771ixm);
        }
        Object obj = fh.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = fh.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC2263LdHgwGPDjt context = fh.getContext();
            System.out.println(fh.getContext());
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b.get(), context)) {
                this.c++;
                return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            com.dev47apps.obsdroidcam.U8 u8 = this.a;
            fh.a = context;
            fh.d = 1;
            if (com.dev47apps.obsdroidcam.U8.zyhKqkFVOX.m18939zyhKqkFVOX(u8, null, fh, 1, null) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            interfaceC2263LdHgwGPDjt = context;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC2263LdHgwGPDjt = fh.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        this.b = new WeakReference(interfaceC2263LdHgwGPDjt);
        this.c = 1;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final com.dev47apps.obsdroidcam.Ho a(Gh gh) {
        InterfaceC2263LdHgwGPDjt context = gh.getContext();
        System.out.println(gh.getContext());
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b.get(), context)) {
            int i = this.c - 1;
            this.c = i;
            if (i == 0) {
                this.b = new WeakReference(null);
                com.dev47apps.obsdroidcam.U8.zyhKqkFVOX.m18938EcrQTnpuWeUzy(this.a, null, 1, null);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        throw new IllegalStateException("ReentrantMutex is not locked by this coroutine.");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0077 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(M3 m3, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Gh gh;
        InterfaceC1907DjtfZs interfaceC1907DjtfZs;
        if (abstractC1771ixm instanceof Gh) {
            gh = (Gh) abstractC1771ixm;
            int i = gh.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                gh.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                gh = new Gh(this, abstractC1771ixm);
            }
        } else {
            gh = new Gh(this, abstractC1771ixm);
        }
        Object objInvoke = gh.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = gh.d;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objInvoke);
                gh.a = m3;
                gh.d = 1;
                interfaceC1907DjtfZs = m3;
                if (a((AbstractC1771ixm) gh) != objM18390jtfZsNJMlC) {
                }
                return objM18390jtfZsNJMlC;
            }
            if (i2 == 1) {
                InterfaceC1907DjtfZs interfaceC1907DjtfZs2 = (InterfaceC1907DjtfZs) gh.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objInvoke);
                interfaceC1907DjtfZs = interfaceC1907DjtfZs2;
            } else {
                if (i2 != 2) {
                    if (i2 == 3) {
                        Object obj = gh.a;
                        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objInvoke);
                        return obj;
                    }
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Throwable th = (Throwable) gh.a;
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(objInvoke);
                    throw th;
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objInvoke);
            }
            gh.a = objInvoke;
            gh.d = 3;
            if (a(gh) != objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            return objInvoke;
            gh.a = null;
            gh.d = 2;
            objInvoke = interfaceC1907DjtfZs.invoke(gh);
            if (objInvoke != objM18390jtfZsNJMlC) {
                gh.a = objInvoke;
                gh.d = 3;
                if (a(gh) != objM18390jtfZsNJMlC) {
                    return objInvoke;
                }
            }
        } catch (Throwable th2) {
            gh.a = th2;
            gh.d = 4;
            if (a(gh) != objM18390jtfZsNJMlC) {
                throw th2;
            }
        }
        return objM18390jtfZsNJMlC;
    }
}
