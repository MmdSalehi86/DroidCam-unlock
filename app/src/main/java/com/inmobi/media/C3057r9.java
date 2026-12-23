package com.inmobi.media;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.r9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3057r9 {
    public final I9 a;
    public final C3079s5 b;
    public SQLiteDatabase c;
    public SQLiteDatabase d;
    public AbstractC2035oBRSAaYbLdH e;

    public C3057r9(I9 i9, C3079s5 c3079s5) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(i9, "sqLiteOpenHelper");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3079s5, "databaseConfig");
        this.a = i9;
        this.b = c3079s5;
    }

    public final Object a(String str, ContentValues contentValues, int i, AbstractC1771ixm abstractC1771ixm) {
        Object objA = a(new C3032q9(this, new C2980o9(str, contentValues, i, null), null), abstractC1771ixm);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static Object a(C3057r9 c3057r9, String str, ContentValues contentValues, String str2, String[] strArr, AbstractC1771ixm abstractC1771ixm, int i) throws Throwable {
        String str3 = (i & 4) != 0 ? null : str2;
        String[] strArr2 = (i & 8) != 0 ? null : strArr;
        c3057r9.getClass();
        Object objA = c3057r9.a(new C3032q9(c3057r9, new C3006p9(str, contentValues, str3, strArr2, null), null), abstractC1771ixm);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static /* synthetic */ Object a(C3057r9 c3057r9, String str, String str2, AbstractC1771ixm abstractC1771ixm, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return c3057r9.a(str, str2, (String[]) null, abstractC1771ixm);
    }

    public final Object a(String str, String str2, String[] strArr, vIEcrQTn viecrqtn) throws Throwable {
        Object objA = a(new C3032q9(this, new C2850j9(str, str2, strArr, null), null), viecrqtn);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final Object a(String str, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Object objA = a(new C3032q9(this, new C2876k9(str, null), null), abstractC1771ixm);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0061 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004f, code lost:
    
        if (r8 == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(InterfaceC1907DjtfZs interfaceC1907DjtfZs, vIEcrQTn viecrqtn) throws Throwable {
        C2902l9 c2902l9;
        Object objInvoke;
        if (viecrqtn instanceof C2902l9) {
            c2902l9 = (C2902l9) viecrqtn;
            int i = c2902l9.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2902l9.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2902l9 = new C2902l9(this, viecrqtn);
            }
        } else {
            c2902l9 = new C2902l9(this, viecrqtn);
        }
        Object objM23873qkFVOXoBRSAaY = c2902l9.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2902l9.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            AbstractC2035oBRSAaYbLdH abstractC2035oBRSAaYbLdH = this.e;
            if (abstractC2035oBRSAaYbLdH != null) {
                C2928m9 c2928m9 = new C2928m9(interfaceC1907DjtfZs, null);
                c2902l9.a = interfaceC1907DjtfZs;
                c2902l9.d = 1;
                objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(abstractC2035oBRSAaYbLdH, c2928m9, c2902l9);
            } else {
                c2902l9.a = null;
                c2902l9.d = 2;
                objInvoke = interfaceC1907DjtfZs.invoke(c2902l9);
                if (objInvoke != objM18390jtfZsNJMlC) {
                    return objInvoke;
                }
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            return objM23873qkFVOXoBRSAaY;
        }
        interfaceC1907DjtfZs = c2902l9.a;
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
        if (objM23873qkFVOXoBRSAaY != null) {
            return objM23873qkFVOXoBRSAaY;
        }
        c2902l9.a = null;
        c2902l9.d = 2;
        objInvoke = interfaceC1907DjtfZs.invoke(c2902l9);
        if (objInvoke != objM18390jtfZsNJMlC) {
            return objM18390jtfZsNJMlC;
        }
        return objInvoke;
    }
}
