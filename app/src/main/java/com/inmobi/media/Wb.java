package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1803YbLdHgwGPDjtf;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class Wb {
    public final String a;
    public final long b;
    public final long c;
    public final int d;
    public final int e;
    public final WeakReference f;
    public final AtomicBoolean g;

    public Wb(Context context, String str, long j, long j2, int i, int i2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
        WeakReference weakReference = new WeakReference(context);
        this.f = weakReference;
        this.g = new AtomicBoolean(false);
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
            AbstractC2724ec.a(new Vb(this, context2, null));
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006d  */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:? A[LOOP:0: B:24:0x0067->B:34:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r7 == r1) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Context context, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Sb sb;
        Context context2;
        Iterator it;
        Db db;
        String str;
        if (abstractC1771ixm instanceof Sb) {
            sb = (Sb) abstractC1771ixm;
            int i = sb.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                sb.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                sb = new Sb(this, abstractC1771ixm);
            }
        } else {
            sb = new Sb(this, abstractC1771ixm);
        }
        Object objA = sb.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = sb.e;
        if (i2 != 0) {
            if (i2 == 1) {
                context = sb.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = sb.b;
                context2 = sb.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            }
            while (it.hasNext()) {
                db = (Db) it.next();
                str = this.a;
                sb.a = context2;
                sb.b = it;
                sb.e = 2;
                if (b(str, db, sb) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        if (this.g.get()) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        Kb kb = (Kb) Lb.a.getValue();
        sb.a = context;
        sb.e = 1;
        objA = kb.a(sb);
        context2 = context;
        it = ((List) objA).iterator();
        while (it.hasNext()) {
            db = (Db) it.next();
            str = this.a;
            sb.a = context2;
            sb.b = it;
            sb.e = 2;
            if (b(str, db, sb) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005f A[PHI: r1 r2 r4 r6
  0x005f: PHI (r1v4 com.inmobi.media.Db) = (r1v7 com.inmobi.media.Db), (r1v17 com.inmobi.media.Db) binds: [B:49:0x0102, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x005f: PHI (r2v2 com.inmobi.media.Db) = (r2v6 com.inmobi.media.Db), (r2v12 com.inmobi.media.Db) binds: [B:49:0x0102, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x005f: PHI (r4v3 com.inmobi.media.Ub) = (r4v5 com.inmobi.media.Ub), (r4v2 com.inmobi.media.Ub) binds: [B:49:0x0102, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]
  0x005f: PHI (r6v6 java.lang.String) = (r6v8 java.lang.String), (r6v23 java.lang.String) binds: [B:49:0x0102, B:19:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:54:0x0115  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0115 -> B:55:0x011c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(java.lang.String r25, com.inmobi.media.Db r26, com.dev47apps.obsdroidcam.AbstractC1771ixm r27) {
        /*
            Method dump skipped, instruction units count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Wb.b(java.lang.String, com.inmobi.media.Db, com.dev47apps.obsdroidcam.ᨻi㦝xᴥmᑫËⴍëὪㅈᵲㅕᖡⶆᑍ㰃㘼㷛ᵾᤒ㭣ᢏ㴸ሐ㐮㙪ᓇ㪼㩠ᛊᐚ㡆ṯῇ):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, Db db, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Tb tb;
        if (abstractC1771ixm instanceof Tb) {
            tb = (Tb) abstractC1771ixm;
            int i = tb.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                tb.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                tb = new Tb(this, abstractC1771ixm);
            }
        } else {
            tb = new Tb(this, abstractC1771ixm);
        }
        Object obj = tb.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = tb.c;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                return obj;
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            F9 f9 = (F9) Ve.h.getValue();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "loggingUrl");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(db, "data");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
            Ze ze = new Ze(str, null, null, new C2616a7(db.a), null, 54);
            tb.c = 1;
            Object objA = f9.a.a(ze, tb);
            return objA == objM18390jtfZsNJMlC ? objM18390jtfZsNJMlC : objA;
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0055, code lost:
    
        if (r7.a(r6, r0) == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b7, code lost:
    
        if (r7 == r1) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b9, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00b7 -> B:38:0x00ba). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Db db, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Rb rb;
        List listM24801fZsNJMl;
        Iterator it;
        String[] list;
        String str;
        if (abstractC1771ixm instanceof Rb) {
            rb = (Rb) abstractC1771ixm;
            int i = rb.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                rb.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                rb = new Rb(this, abstractC1771ixm);
            }
        } else {
            rb = new Rb(this, abstractC1771ixm);
        }
        Object objB = rb.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = rb.e;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
            AbstractC2776gc.a(db.a);
            Kb kb = (Kb) Lb.a.getValue();
            String str2 = db.a;
            rb.e = 1;
        } else {
            if (i2 == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = rb.b;
                it = rb.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objB);
            }
            if (!((Boolean) objB).booleanValue()) {
                AbstractC2776gc.a(str);
            }
            if (it.hasNext()) {
                str = (String) it.next();
                Kb kb2 = (Kb) Lb.a.getValue();
                rb.a = it;
                rb.b = str;
                rb.e = 2;
                objB = kb2.b(str, rb);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        Context context = (Context) this.f.get();
        if (context != null) {
            InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = AbstractC2750fc.a;
            String strA = AbstractC2724ec.a(context);
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(strA, "directoryPath");
            File file = new File(strA);
            if (!file.exists() || !file.isDirectory() || (list = file.list()) == null || (listM24801fZsNJMl = AbstractC1803YbLdHgwGPDjtf.m23624YbLdHgwGPDjtfZsN(list)) == null) {
                listM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
            }
            it = listM24801fZsNJMl.iterator();
            if (it.hasNext()) {
                str = (String) it.next();
                Kb kb3 = (Kb) Lb.a.getValue();
                rb.a = it;
                rb.b = str;
                rb.e = 2;
                objB = kb3.b(str, rb);
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
