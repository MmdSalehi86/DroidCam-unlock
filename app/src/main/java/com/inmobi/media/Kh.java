package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0365Ye;
import com.dev47apps.obsdroidcam.C0572ea;
import com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.core.config.models.Config;
import com.inmobi.media.core.config.models.RootConfig;

/* JADX INFO: loaded from: classes3.dex */
public final class Kh implements InterfaceC2025vIEcrQTnpuWeUzy {
    public final /* synthetic */ Mh a;
    public final /* synthetic */ InterfaceC2025vIEcrQTnpuWeUzy b;
    public final /* synthetic */ C0365Ye c;

    public Kh(Mh mh, InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy, C0365Ye c0365Ye) {
        this.a = mh;
        this.b = interfaceC2025vIEcrQTnpuWeUzy;
        this.c = c0365Ye;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00fb, code lost:
    
        if (r13.emit(r1, r6) == r0) goto L44;
     */
    @Override // com.dev47apps.obsdroidcam.InterfaceC2025vIEcrQTnpuWeUzy
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(AbstractC3208x4 abstractC3208x4, vIEcrQTn viecrqtn) throws Throwable {
        Jh jh;
        Object objA;
        if (viecrqtn instanceof Jh) {
            jh = (Jh) viecrqtn;
            int i = jh.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                jh.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                jh = new Jh(this, viecrqtn);
            }
        } else {
            jh = new Jh(this, viecrqtn);
        }
        Jh jh2 = jh;
        Object obj = jh2.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = jh2.d;
        if (i2 != 0) {
            if (i2 == 1) {
                abstractC3208x4 = jh2.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                abstractC3208x4 = jh2.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            if (((C3234y4) abstractC3208x4).b instanceof RootConfig) {
                this.c.f18220hKqkFVOX = Mh.a(this.a);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        if (abstractC3208x4 instanceof C3234y4) {
            Mh mh = this.a;
            C3234y4 c3234y4 = (C3234y4) abstractC3208x4;
            jh2.a = abstractC3208x4;
            jh2.d = 1;
            int i3 = c3234y4.a;
            if (i3 == 200) {
                C2820i4 c2820i4 = mh.a;
                Config config = c3234y4.b;
                C3057r9 c3057r9 = c2820i4.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(config, "<this>");
                ContentValues contentValues = new ContentValues();
                contentValues.put("config_value", config.toJson().toString());
                contentValues.put("config_type", config.getType());
                contentValues.put("update_ts", Long.valueOf(config.getLastUpdateTimeStamp()));
                objA = c3057r9.a("config_db", contentValues, 5, jh2);
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            } else if (i3 == 304) {
                C2820i4 c2820i5 = mh.a;
                String type = c3234y4.b.getType();
                long lastUpdateTimeStamp = c3234y4.b.getLastUpdateTimeStamp();
                c2820i5.getClass();
                ContentValues contentValues2 = new ContentValues();
                contentValues2.put("update_ts", AbstractC2253ZsNJMlC.m25402oBRSAaY(lastUpdateTimeStamp));
                objA = C3057r9.a(c2820i5.a, "config_db", contentValues2, "config_type=?", new String[]{type}, jh2, 16);
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            } else {
                objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objA != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (!(abstractC3208x4 instanceof C2845j4)) {
            throw new C0572ea();
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        InterfaceC2025vIEcrQTnpuWeUzy interfaceC2025vIEcrQTnpuWeUzy = this.b;
        Config config2 = ((C3234y4) abstractC3208x4).b;
        jh2.a = abstractC3208x4;
        jh2.d = 2;
    }
}
