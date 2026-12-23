package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.inmobi.media.AbstractC2899l6;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.inmobi.media.l6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2899l6 {
    public final String a;
    public final C3057r9 b;

    public AbstractC2899l6(String str, C3057r9 c3057r9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tableName");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3057r9, "databaseHelper");
        this.a = str;
        this.b = c3057r9;
    }

    public final Object a(AbstractC1771ixm abstractC1771ixm) {
        String str = NucPvexsjct.yXuIMLk + this.a;
        C3057r9 c3057r9 = this.b;
        c3057r9.getClass();
        return c3057r9.a(new C2825i9(c3057r9, str, null), abstractC1771ixm);
    }

    public abstract Object b(int i, AbstractC1771ixm abstractC1771ixm);

    public final Object a(ArrayList arrayList, AbstractC0628fl abstractC0628fl) {
        if (arrayList.isEmpty()) {
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        String strM25161x6428a58a = AbstractC2183aYbLdHgw.m25161x6428a58a(arrayList, ",", null, null, 0, null, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.sy
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return AbstractC2899l6.a(((Integer) obj).intValue());
            }
        }, 30, null);
        Object objA = C3057r9.a(this.b, this.a, "id IN (" + strM25161x6428a58a + ")", abstractC0628fl, 4);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static final CharSequence a(int i) {
        return String.valueOf(i);
    }

    public final Object a(long j, AbstractC1771ixm abstractC1771ixm) {
        Object objA = C3057r9.a(this.b, this.a, "ts < " + j, abstractC1771ixm, 4);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final Object a(int i, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        String str = this.a;
        Object objA = this.b.a("DELETE FROM " + str + " WHERE id IN (SELECT id FROM " + str + " ORDER BY ts ASC LIMIT " + i + ")", abstractC1771ixm);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
