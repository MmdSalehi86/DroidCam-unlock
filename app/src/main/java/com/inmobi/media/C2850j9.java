package com.inmobi.media;

import android.database.sqlite.SQLiteDatabase;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC2253ZsNJMlC;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.j9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2850j9 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String[] d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2850j9(String str, String str2, String[] strArr, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = str;
        this.c = str2;
        this.d = strArr;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        C2850j9 c2850j9 = new C2850j9(this.b, this.c, this.d, viecrqtn);
        c2850j9.a = obj;
        return c2850j9;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C2850j9) create((C3057r9) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        SQLiteDatabase sQLiteDatabase = ((C3057r9) this.a).c;
        if (sQLiteDatabase != null) {
            AbstractC2253ZsNJMlC.m25398RSAaYb(sQLiteDatabase.delete(this.b, this.c, this.d));
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
