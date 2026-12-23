package com.inmobi.media;

import android.graphics.RectF;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class O implements Runnable {
    public final /* synthetic */ U a;

    public O(U u) {
        this.a = u;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float fHeight;
        ArrayList arrayList;
        M6 m6;
        M mA = U.a(this.a);
        U u = this.a;
        u.getClass();
        if (mA == null) {
            m6 = new M6(0.0f, null, null);
        } else {
            RectF rectF = mA.a;
            if (rectF.isEmpty()) {
                m6 = new M6(0.0f, null, null);
            } else {
                float measuredHeight = u.a.getMeasuredHeight() * u.a.getMeasuredWidth();
                if (measuredHeight <= 0.0f) {
                    m6 = new M6(0.0f, null, null);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    int[] iArr = new int[2];
                    u.a.getLocationInWindow(iArr);
                    C0239Ib c0239Ib = new C0239Ib(Float.valueOf(iArr[0]), Float.valueOf(iArr[1]));
                    float fFloatValue = ((Number) c0239Ib.m17687zyhKqkFVOX()).floatValue();
                    float fFloatValue2 = ((Number) c0239Ib.m17684EcrQTnpuWeUzy()).floatValue();
                    ArrayList arrayList3 = mA.b;
                    int size = arrayList3.size();
                    int i = 0;
                    while (i < size) {
                        Object obj = arrayList3.get(i);
                        i++;
                        RectF rectF2 = (RectF) obj;
                        arrayList2.add(new RectF(rectF2.left - fFloatValue, rectF2.top - fFloatValue2, rectF2.right - fFloatValue, rectF2.bottom - fFloatValue2));
                    }
                    ArrayList arrayList4 = mA.b;
                    if (arrayList4.isEmpty()) {
                        fHeight = 0.0f;
                    } else {
                        int size2 = arrayList4.size();
                        fHeight = 0.0f;
                        int i2 = 0;
                        while (i2 < size2) {
                            Object obj2 = arrayList4.get(i2);
                            i2++;
                            RectF rectF3 = (RectF) obj2;
                            fHeight += rectF3.height() * rectF3.width();
                        }
                    }
                    float fMin = Math.min(fHeight, measuredHeight);
                    RectF rectF4 = new RectF(rectF);
                    float fWidth = rectF4.width();
                    float fHeight2 = rectF4.height();
                    float fA = N3.a(Math.min((Math.max(0.0f, ((fWidth <= 0.0f || fHeight2 <= 0.0f) ? 0.0f : Math.max(0.0f, fWidth * fHeight2)) - fMin) / measuredHeight) * 100.0f, 100.0f));
                    N6 n6 = new N6(Math.max(0.0f, N3.a(rectF.left / R5.b())), Math.max(0.0f, N3.a(rectF.top / R5.b())), Math.max(0, N3.b(rectF.width() / R5.b())), Math.max(0, N3.b(rectF.height() / R5.b())));
                    if (arrayList2.isEmpty()) {
                        arrayList = null;
                    } else {
                        ArrayList arrayList5 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList2, 10));
                        int size3 = arrayList2.size();
                        int i3 = 0;
                        while (i3 < size3) {
                            Object obj3 = arrayList2.get(i3);
                            i3++;
                            RectF rectF5 = (RectF) obj3;
                            arrayList5.add(new N6(Math.max(0.0f, N3.a(rectF5.left / R5.b())), Math.max(0.0f, N3.a(rectF5.top / R5.b())), Math.max(0, N3.b(rectF5.width() / R5.b())), Math.max(0, N3.b(N3.b(rectF5.height()) / R5.b()))));
                        }
                        arrayList = new ArrayList(AbstractC2183aYbLdHgw.m25170MlCixm(arrayList5, new P()));
                    }
                    m6 = new M6(fA, n6, arrayList);
                }
            }
        }
        U u2 = this.a;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(m6, u2.h)) {
            return;
        }
        ((C2885ki) u2.d).a(m6);
        u2.h = m6;
    }
}
