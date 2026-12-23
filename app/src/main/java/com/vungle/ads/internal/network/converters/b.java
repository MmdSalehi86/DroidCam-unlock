package com.vungle.ads.internal.network.converters;

import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.Ho;
import com.vungle.ads.internal.network.j;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements a {
    @Override // com.vungle.ads.internal.network.converters.a
    public final Object a(j jVar) throws IllegalAccessException, IOException, InvocationTargetException {
        try {
            jVar.close();
            Ho ho = Ho.f16996zyhKqkFVOX;
            HgwGPDjtfZsNJM.m23358zyhKqkFVOX(jVar, null);
            return null;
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
