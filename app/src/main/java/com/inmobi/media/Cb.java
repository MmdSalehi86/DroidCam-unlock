package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.oBRSAaYbLdHgw;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class Cb {
    public final com.dev47apps.obsdroidcam.U8[] a;
    public final LinkedHashMap b;

    public Cb() {
        com.dev47apps.obsdroidcam.U8[] u8Arr = new com.dev47apps.obsdroidcam.U8[16];
        for (int i = 0; i < 16; i++) {
            u8Arr[i] = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
        }
        this.a = u8Arr;
        this.b = new LinkedHashMap();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Go go, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Ab ab;
        com.dev47apps.obsdroidcam.U8 u8;
        InterfaceC1907DjtfZs interfaceC1907DjtfZs;
        com.dev47apps.obsdroidcam.U8 u9;
        Object obj;
        String str2;
        if (abstractC1771ixm instanceof Ab) {
            ab = (Ab) abstractC1771ixm;
            int i = ab.f;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                ab.f = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                ab = new Ab(this, abstractC1771ixm);
            }
        } else {
            ab = new Ab(this, abstractC1771ixm);
        }
        Object obj2 = ab.d;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = ab.f;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
                u8 = this.a[oBRSAaYbLdHgw.m22140zyhKqkFVOX(str != null ? str.hashCode() : 0, 16)];
                ab.a = str;
                ab.b = go;
                ab.c = u8;
                ab.f = 1;
                interfaceC1907DjtfZs = go;
                if (u8.mo18936EcrQTnpuWeUzy(null, ab) != objM18390jtfZsNJMlC) {
                }
                return objM18390jtfZsNJMlC;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                u9 = (com.dev47apps.obsdroidcam.U8) ab.b;
                str2 = ab.a;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
                    this.b.put(str2, obj2);
                    obj = obj2;
                    u8 = u9;
                    u8.mo18937zyhKqkFVOX(null);
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    u9.mo18937zyhKqkFVOX(null);
                    throw th;
                }
            }
            com.dev47apps.obsdroidcam.U8 u10 = ab.c;
            InterfaceC1907DjtfZs interfaceC1907DjtfZs2 = (InterfaceC1907DjtfZs) ab.b;
            String str3 = ab.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj2);
            u8 = u10;
            str = str3;
            interfaceC1907DjtfZs = interfaceC1907DjtfZs2;
            obj = this.b.get(str);
            if (obj == null) {
                ab.a = str;
                ab.b = u8;
                ab.c = null;
                ab.f = 2;
                Object objInvoke = interfaceC1907DjtfZs.invoke(ab);
                if (objInvoke != objM18390jtfZsNJMlC) {
                    str2 = str;
                    u9 = u8;
                    obj2 = objInvoke;
                    this.b.put(str2, obj2);
                    obj = obj2;
                    u8 = u9;
                }
                return objM18390jtfZsNJMlC;
            }
            u8.mo18937zyhKqkFVOX(null);
            return obj;
        } catch (Throwable th2) {
            th = th2;
            u9 = u8;
            u9.mo18937zyhKqkFVOX(null);
            throw th;
        }
    }

    public final String toString() {
        String str = this.b.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "toString(...)");
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Bb bb;
        String str2;
        com.dev47apps.obsdroidcam.U8 u8;
        if (abstractC1771ixm instanceof Bb) {
            bb = (Bb) abstractC1771ixm;
            int i = bb.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                bb.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                bb = new Bb(this, abstractC1771ixm);
            }
        } else {
            bb = new Bb(this, abstractC1771ixm);
        }
        Object obj = bb.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = bb.e;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            com.dev47apps.obsdroidcam.U8 u9 = this.a[oBRSAaYbLdHgw.m22140zyhKqkFVOX(str != null ? str.hashCode() : 0, 16)];
            bb.a = str;
            bb.b = u9;
            bb.e = 1;
            if (u9.mo18936EcrQTnpuWeUzy(null, bb) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            str2 = str;
            u8 = u9;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u8 = bb.b;
            str2 = bb.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        try {
            this.b.remove(str2);
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }
}
