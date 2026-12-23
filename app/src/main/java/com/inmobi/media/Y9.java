package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Y9 extends AbstractC2899l6 {
    public final C3057r9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y9(C3057r9 c3057r9) {
        super("crash", c3057r9);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3057r9, "databaseHelper");
        this.c = c3057r9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.inmobi.media.AbstractC2899l6
    public final Object b(int i, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        X9 x9;
        if (abstractC1771ixm instanceof X9) {
            x9 = (X9) abstractC1771ixm;
            int i2 = x9.c;
            if ((i2 & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                x9.c = i2 - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                x9 = new X9(this, abstractC1771ixm);
            }
        } else {
            x9 = new X9(this, abstractC1771ixm);
        }
        Object objA = x9.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i3 = x9.c;
        if (i3 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.c;
            x9.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, "SELECT * FROM crash ORDER BY ts ASC LIMIT " + i, null), x9);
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
            String asString = contentValues.getAsString("eventId");
            String asString2 = contentValues.getAsString("eventType");
            String asString3 = contentValues.getAsString("componentType");
            String asString4 = contentValues.getAsString("payload");
            String asString5 = contentValues.getAsString("ts");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asString5, "getAsString(...)");
            long j = Long.parseLong(asString5);
            com.dev47apps.obsdroidcam.N.m18273ixm(asString);
            com.dev47apps.obsdroidcam.N.m18273ixm(asString3);
            com.dev47apps.obsdroidcam.N.m18273ixm(asString2);
            C2645ba c2645ba = new C2645ba(asString, asString3, asString2, asString4);
            c2645ba.c = j;
            Integer asInteger = contentValues.getAsInteger("id");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asInteger, "getAsInteger(...)");
            c2645ba.d = asInteger.intValue();
            arrayList.add(c2645ba);
        }
        return arrayList;
    }
}
