package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.inmobi.adquality.models.AdQualityResult;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class I0 {
    public final C3057r9 a;
    public WeakReference b;

    public I0(C3057r9 c3057r9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3057r9, "databaseHelper");
        this.a = c3057r9;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AdQualityResult adQualityResult, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        H0 h0;
        A0 a0;
        if (abstractC1771ixm instanceof H0) {
            h0 = (H0) abstractC1771ixm;
            int i = h0.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                h0.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                h0 = new H0(this, abstractC1771ixm);
            }
        } else {
            h0 = new H0(this, abstractC1771ixm);
        }
        Object obj = h0.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = h0.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            C3057r9 c3057r9 = this.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityResult, "<this>");
            ContentValues contentValues = new ContentValues();
            contentValues.put("image_location", adQualityResult.getImageLocation());
            String sdkModelResult = adQualityResult.getSdkModelResult();
            if (sdkModelResult == null) {
                sdkModelResult = "";
            }
            contentValues.put("sdk_model_result", sdkModelResult);
            contentValues.put("beacon_url", adQualityResult.getBeaconUrl());
            contentValues.put("extras", adQualityResult.getExtras());
            h0.c = 1;
            if (c3057r9.a("ad_quality_db", contentValues, 4, h0) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        WeakReference weakReference = this.b;
        if (weakReference != null && (a0 = (A0) weakReference.get()) != null && a0.a.b.get()) {
            a0.a.b.set(false);
            a0.a.a();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        G0 g0;
        if (abstractC1771ixm instanceof G0) {
            g0 = (G0) abstractC1771ixm;
            int i = g0.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                g0.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                g0 = new G0(this, abstractC1771ixm);
            }
        } else {
            g0 = new G0(this, abstractC1771ixm);
        }
        Object objA = g0.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = g0.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objA);
            C3057r9 c3057r9 = this.a;
            g0.c = 1;
            c3057r9.getClass();
            objA = c3057r9.a(new C2954n9(c3057r9, "SELECT * FROM ad_quality_db", null), g0);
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
            String asString = contentValues.getAsString("image_location");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asString, "getAsString(...)");
            String asString2 = contentValues.getAsString("sdk_model_result");
            String asString3 = contentValues.getAsString("beacon_url");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(asString3, "getAsString(...)");
            arrayList.add(new AdQualityResult(asString, asString2, asString3, contentValues.getAsString("extras")));
        }
        return arrayList;
    }
}
