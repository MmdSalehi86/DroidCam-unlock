package com.inmobi.media;

import android.content.ContentValues;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class J4 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ K4 b;
    public final /* synthetic */ C2718e6 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J4(K4 k4, C2718e6 c2718e6, long j, int i, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = k4;
        this.c = c2718e6;
        this.d = j;
        this.e = i;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new J4(this.b, this.c, this.d, this.e, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((J4) create((C3057r9) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x007b, code lost:
    
        if (r1.a(r8, r7) == r0) goto L15;
     */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C3057r9 c3057r9 = this.b.a;
        C2718e6 c2718e6 = this.c;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2718e6, "<this>");
        ContentValues contentValues = new ContentValues();
        contentValues.put("e_data", c2718e6.a);
        contentValues.put("timestamp", Long.valueOf(c2718e6.b));
        this.a = 1;
        if (c3057r9.a("c_data", contentValues, 4, this) != objM18390jtfZsNJMlC) {
        }
        return objM18390jtfZsNJMlC;
        String str = "DELETE FROM c_data WHERE id NOT IN (SELECT id FROM (SELECT id FROM c_data WHERE timestamp > " + this.d + " ORDER BY timestamp DESC LIMIT " + this.e + ") foo);";
        C3057r9 c3057r10 = this.b.a;
        this.a = 2;
    }
}
