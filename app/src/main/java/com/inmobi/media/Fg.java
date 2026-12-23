package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class Fg {
    public final C3057r9 a;

    public Fg(C3057r9 c3057r9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3057r9, "databaseHelper");
        this.a = c3057r9;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Integer num, String str, long j, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Eg eg;
        String str2;
        if (abstractC1771ixm instanceof Eg) {
            eg = (Eg) abstractC1771ixm;
            int i = eg.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                eg.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                eg = new Eg(this, abstractC1771ixm);
            }
        } else {
            eg = new Eg(this, abstractC1771ixm);
        }
        Object objA = eg.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = eg.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            if (num != null) {
                str2 = " LIMIT " + num.intValue();
                if (str2 == null) {
                    str2 = "";
                }
            } else {
                str2 = "";
            }
            String str3 = "SELECT * FROM pings WHERE priority='" + str + "' AND retry_count=0 AND time_created<" + j + " ORDER BY time_created ASC" + str2;
            C3057r9 c3057r9 = this.a;
            eg.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, str3, null), eg);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Gg.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    public final Object b(String str, AbstractC1771ixm abstractC1771ixm) {
        String str2 = "SELECT COUNT(*) FROM pings WHERE priority='" + str + "'";
        C3057r9 c3057r9 = this.a;
        c3057r9.getClass();
        return c3057r9.a(new C2825i9(c3057r9, str2, null), abstractC1771ixm);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, Integer num, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Dg dg;
        String str2;
        if (abstractC1771ixm instanceof Dg) {
            dg = (Dg) abstractC1771ixm;
            int i = dg.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                dg.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                dg = new Dg(this, abstractC1771ixm);
            }
        } else {
            dg = new Dg(this, abstractC1771ixm);
        }
        Object objA = dg.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = dg.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (num != null) {
                str2 = " LIMIT " + num.intValue();
                if (str2 == null) {
                    str2 = "";
                }
            } else {
                str2 = "";
            }
            String str3 = "SELECT * FROM pings WHERE priority='" + str + "' AND retry_count>=1 AND retryAfter<=" + jCurrentTimeMillis + " ORDER BY time_created ASC" + str2;
            C3057r9 c3057r9 = this.a;
            dg.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, str3, null), dg);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Gg.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Integer num, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Cg cg;
        String str2;
        if (abstractC1771ixm instanceof Cg) {
            cg = (Cg) abstractC1771ixm;
            int i = cg.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                cg.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                cg = new Cg(this, abstractC1771ixm);
            }
        } else {
            cg = new Cg(this, abstractC1771ixm);
        }
        Object objA = cg.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = cg.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (num != null) {
                str2 = " LIMIT " + num.intValue();
                if (str2 == null) {
                    str2 = "";
                }
            } else {
                str2 = "";
            }
            String str3 = "SELECT * FROM pings WHERE priority='" + str + "' AND retryAfter<=" + jCurrentTimeMillis + " ORDER BY time_created ASC" + str2;
            C3057r9 c3057r9 = this.a;
            cg.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, str3, null), cg);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Gg.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Bg bg;
        if (abstractC1771ixm instanceof Bg) {
            bg = (Bg) abstractC1771ixm;
            int i = bg.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                bg.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                bg = new Bg(this, abstractC1771ixm);
            }
        } else {
            bg = new Bg(this, abstractC1771ixm);
        }
        Object objA = bg.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = bg.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.a;
            bg.d = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, "SELECT * FROM pings WHERE priority='" + str + "' ORDER BY time_created ASC LIMIT 1", null), bg);
            if (objA != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C2806hg c2806hg = bg.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            return c2806hg;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Gg.a((ContentValues) it.next()));
        }
        C2806hg c2806hg2 = (C2806hg) AbstractC2183aYbLdHgw.m25150OXoBRS(arrayList);
        if (c2806hg2 != null) {
            C3057r9 c3057r10 = this.a;
            String[] strArr = {c2806hg2.b};
            bg.a = c2806hg2;
            bg.d = 2;
            if (c3057r10.a("pings", "id=?", strArr, bg) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        }
        return c2806hg2;
    }

    public final Object a(long j, AbstractC1771ixm abstractC1771ixm) {
        String strValueOf = String.valueOf(System.currentTimeMillis() - j);
        Object objA = C3057r9.a(this.a, "pings", "time_created<" + strValueOf, abstractC1771ixm, 4);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
