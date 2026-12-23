package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Ck extends AbstractC2899l6 {
    public final C3057r9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ck(C3057r9 c3057r9) {
        super("telemetry", c3057r9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3057r9, "databaseHelper");
        this.c = c3057r9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.inmobi.media.AbstractC2899l6
    public final Object b(int i, AbstractC1771ixm abstractC1771ixm) {
        Bk bk;
        if (abstractC1771ixm instanceof Bk) {
            bk = (Bk) abstractC1771ixm;
            int i2 = bk.c;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                bk.c = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                bk = new Bk(this, abstractC1771ixm);
            }
        } else {
            bk = new Bk(this, abstractC1771ixm);
        }
        Object objA = bk.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = bk.c;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.c;
            bk.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, "SELECT * FROM telemetry ORDER BY ts ASC LIMIT " + i, null), bk);
            if (objA == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
        }
        List<ContentValues> list = (List) objA;
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
        for (ContentValues contentValues : list) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(contentValues, "contentValues");
            String asString = contentValues.getAsString("eventType");
            String asString2 = contentValues.getAsString("payload");
            String asString3 = contentValues.getAsString("eventSource");
            String asString4 = contentValues.getAsString("ts");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asString4, "getAsString(...)");
            long j = Long.parseLong(asString4);
            com.dev47apps.obsdroidcam.N.m18273ixm(asString);
            com.dev47apps.obsdroidcam.N.m18273ixm(asString3);
            Dk dk = new Dk(asString, asString2, asString3);
            dk.c = j;
            Integer asInteger = contentValues.getAsInteger("id");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asInteger, "getAsInteger(...)");
            dk.d = asInteger.intValue();
            arrayList.add(dk);
        }
        return arrayList;
    }
}
