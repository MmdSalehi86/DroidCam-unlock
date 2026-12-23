package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class K4 {
    public final C3057r9 a;

    public K4(C3057r9 c3057r9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3057r9, "databaseHelper");
        this.a = c3057r9;
    }

    public final Object a(int i, long j, R4 r4) throws Throwable {
        Object objA = this.a.a("DELETE FROM c_data WHERE id NOT IN (SELECT id FROM (SELECT id FROM c_data WHERE timestamp > " + j + " ORDER BY timestamp DESC LIMIT " + i + ") foo);", r4);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        I4 i4;
        if (abstractC1771ixm instanceof I4) {
            i4 = (I4) abstractC1771ixm;
            int i = i4.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                i4.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                i4 = new I4(this, abstractC1771ixm);
            }
        } else {
            i4 = new I4(this, abstractC1771ixm);
        }
        Object objA = i4.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = i4.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.a;
            i4.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, "SELECT * FROM c_data", null), i4);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        Iterable<ContentValues> iterable = (Iterable) objA;
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable, 10));
        for (ContentValues contentValues : iterable) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(contentValues, "<this>");
            String asString = contentValues.getAsString("e_data");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asString, "getAsString(...)");
            Long asLong = contentValues.getAsLong("timestamp");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asLong, "getAsLong(...)");
            arrayList.add(new C2718e6(asString, asLong.longValue()));
        }
        return arrayList;
    }
}
