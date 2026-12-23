package com.inmobi.media;

import android.database.sqlite.SQLiteException;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.inmobi.adquality.models.AdQualityResult;

/* JADX INFO: loaded from: classes3.dex */
public final class Ch implements N0 {
    public final AdQualityResult a;

    public Ch(AdQualityResult adQualityResult) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(adQualityResult, "result");
        this.a = adQualityResult;
    }

    @Override // com.inmobi.media.N0
    public final Object a() {
        boolean z;
        try {
            z = true;
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new Bh(this, null), 1, null);
        } catch (SQLiteException unused) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
