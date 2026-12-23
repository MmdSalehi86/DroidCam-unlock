package com.inmobi.media;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.q9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3032q9 extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public SQLiteDatabase a;
    public int b;
    public final /* synthetic */ C3057r9 c;
    public final /* synthetic */ AbstractC0628fl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C3032q9(C3057r9 c3057r9, InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.c = c3057r9;
        this.d = (AbstractC0628fl) interfaceC1999vIEcrQ;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.dev47apps.obsdroidcam.fl, com.dev47apps.obsdroidcam.ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ] */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C3032q9(this.c, this.d, viecrqtn);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.dev47apps.obsdroidcam.fl, com.dev47apps.obsdroidcam.ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ] */
    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new C3032q9(this.c, this.d, (vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0063 A[Catch: SQLiteException -> 0x0067, TRY_LEAVE, TryCatch #1 {SQLiteException -> 0x0067, blocks: (B:37:0x005d, B:39:0x0063), top: B:55:0x005d }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.dev47apps.obsdroidcam.fl, com.dev47apps.obsdroidcam.ⵜvᯄIἊó㸙ÊᣇÜㇳÆ㤙ªᶪºᰅE㘛cᙦr㞠îᡢQ] */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.b;
        try {
            if (i == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                C3057r9 c3057r9 = this.c;
                sQLiteDatabase = c3057r9.c;
                if (sQLiteDatabase == 0) {
                    return null;
                }
                ?? r3 = this.d;
                if (c3057r9.b.c == 2) {
                    sQLiteDatabase.beginTransactionNonExclusive();
                } else {
                    sQLiteDatabase.beginTransaction();
                }
                try {
                    this.a = sQLiteDatabase;
                    this.b = 1;
                    if (r3.invoke(c3057r9, this) == objM18390jtfZsNJMlC) {
                        return objM18390jtfZsNJMlC;
                    }
                    sQLiteDatabase2 = sQLiteDatabase;
                } catch (SQLiteException e) {
                    e = e;
                    sQLiteDatabase2 = sQLiteDatabase;
                    e.getMessage();
                    if (sQLiteDatabase2.inTransaction()) {
                        sQLiteDatabase2.endTransaction();
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        if (sQLiteDatabase.inTransaction()) {
                            sQLiteDatabase.endTransaction();
                        }
                    } catch (SQLiteException e2) {
                        e2.getMessage();
                    }
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sQLiteDatabase2 = this.a;
                try {
                    AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                    sQLiteDatabase2 = sQLiteDatabase2;
                } catch (SQLiteException e3) {
                    e = e3;
                    e.getMessage();
                    try {
                        if (sQLiteDatabase2.inTransaction()) {
                            sQLiteDatabase2.endTransaction();
                        }
                    } catch (SQLiteException e4) {
                        e4.getMessage();
                    }
                }
            }
            sQLiteDatabase2.setTransactionSuccessful();
            try {
                if (sQLiteDatabase2.inTransaction()) {
                    sQLiteDatabase2.endTransaction();
                }
            } catch (SQLiteException e5) {
                e5.getMessage();
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } catch (Throwable th2) {
            th = th2;
            sQLiteDatabase = objM18390jtfZsNJMlC;
        }
    }
}
