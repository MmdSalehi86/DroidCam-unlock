package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class Kb {
    public final C3057r9 a;
    public WeakReference b;

    public Kb(C3057r9 c3057r9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3057r9, "databaseHelper");
        this.a = c3057r9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Db db, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Ib ib;
        if (abstractC1771ixm instanceof Ib) {
            ib = (Ib) abstractC1771ixm;
            int i = ib.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                ib.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                ib = new Ib(this, abstractC1771ixm);
            }
        } else {
            ib = new Ib(this, abstractC1771ixm);
        }
        Object obj = ib.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = ib.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C3057r9 c3057r9 = this.a;
            ContentValues contentValuesA = Mb.a(db);
            ib.c = 1;
            if (c3057r9.a("logs_v2", contentValuesA, 4, ib) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        WeakReference weakReference = this.b;
        if (weakReference != null && ((C3265z9) weakReference.get()) != null) {
            C3265z9.a();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object b(Db db, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Jb jb;
        if (abstractC1771ixm instanceof Jb) {
            jb = (Jb) abstractC1771ixm;
            int i = jb.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                jb.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                jb = new Jb(this, abstractC1771ixm);
            }
        } else {
            jb = new Jb(this, abstractC1771ixm);
        }
        Jb jb2 = jb;
        Object obj = jb2.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = jb2.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C3057r9 c3057r9 = this.a;
            ContentValues contentValuesA = Mb.a(db);
            String[] strArr = {db.a};
            jb2.c = 1;
            if (C3057r9.a(c3057r9, "logs_v2", contentValuesA, "filename=?", strArr, jb2, 16) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        WeakReference weakReference = this.b;
        if (weakReference != null && ((C3265z9) weakReference.get()) != null) {
            C3265z9.a();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Fb fb;
        if (abstractC1771ixm instanceof Fb) {
            fb = (Fb) abstractC1771ixm;
            int i = fb.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                fb.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                fb = new Fb(this, abstractC1771ixm);
            }
        } else {
            fb = new Fb(this, abstractC1771ixm);
        }
        Object objA = fb.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = fb.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.a;
            fb.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, "SELECT * FROM logs_v2 WHERE hasLoggerFinished=1", null), fb);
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
            arrayList.add(Mb.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(String str, AbstractC1771ixm abstractC1771ixm) {
        Hb hb;
        if (abstractC1771ixm instanceof Hb) {
            hb = (Hb) abstractC1771ixm;
            int i = hb.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                hb.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                hb = new Hb(this, abstractC1771ixm);
            }
        } else {
            hb = new Hb(this, abstractC1771ixm);
        }
        Object objA = hb.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = hb.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.a;
            hb.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2825i9(c3057r9, "SELECT COUNT(*) FROM logs_v2 WHERE filename='" + str + "'", null), hb);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        return AbstractC2253ZsNJMlC.m25400zyhKqkFVOX(((Number) objA).intValue() != 0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Gb gb;
        if (abstractC1771ixm instanceof Gb) {
            gb = (Gb) abstractC1771ixm;
            int i = gb.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                gb.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                gb = new Gb(this, abstractC1771ixm);
            }
        } else {
            gb = new Gb(this, abstractC1771ixm);
        }
        Object objA = gb.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = gb.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.a;
            gb.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, "SELECT * FROM logs_v2 WHERE hasLoggerFinished=0", null), gb);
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
            arrayList.add(Mb.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(long j, int i, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Eb eb;
        if (abstractC1771ixm instanceof Eb) {
            eb = (Eb) abstractC1771ixm;
            int i2 = eb.c;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                eb.c = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                eb = new Eb(this, abstractC1771ixm);
            }
        } else {
            eb = new Eb(this, abstractC1771ixm);
        }
        Object objA = eb.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = eb.c;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.a;
            eb.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, "SELECT * FROM logs_v2 WHERE id NOT IN (SELECT id FROM ( SELECT id FROM logs_v2 WHERE saveTimestamp > " + j + " ORDER BY saveTimestamp DESC LIMIT " + i + ") AS recent_logs);", null), eb);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        Iterable iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Mb.a((ContentValues) it.next()));
        }
        return arrayList;
    }

    public final Object a(String str, AbstractC1771ixm abstractC1771ixm) {
        Object objA = C3057r9.a(this.a, "logs_v2", "filename='" + str + "'", abstractC1771ixm, 4);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
