package com.vungle.ads.internal.network.converters;

import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.C1;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.T1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.Z0;
import com.vungle.ads.internal.network.j;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements a {
    public static final A0 b = Z0.m19447EcrQTnpuWeUzy(null, c.a, 1, null);
    public final T1 a;

    public d(T1 t1) {
        N.m18278jtfZsNJMlC(t1, "kType");
        this.a = t1;
    }

    @Override // com.vungle.ads.internal.network.converters.a
    public final Object a(j jVar) throws IllegalAccessException, IOException, InvocationTargetException {
        try {
            InputStream inputStreamByteStream = jVar.byteStream();
            if (inputStreamByteStream == null) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(jVar, null);
                return null;
            }
            Object objM17160zyhKqkFVOX = C1.m17160zyhKqkFVOX(b, Th.m18910EcrQTnpuWeUzy(A0.f16460RSAaYb.mo16915zyhKqkFVOX(), this.a), inputStreamByteStream);
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(jVar, null);
            return objM17160zyhKqkFVOX;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(jVar, th);
                throw th2;
            }
        }
    }
}
