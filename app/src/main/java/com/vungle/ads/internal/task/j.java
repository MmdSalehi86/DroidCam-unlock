package com.vungle.ads.internal.task;

import androidx.media3.exoplayer.source.mediaparser.XJJ.QoFXof;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements com.vungle.ads.internal.executor.h {
    public abstract int a();

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        N.m18278jtfZsNJMlC(obj, QoFXof.mVyp);
        if (!(obj instanceof j)) {
            return -1;
        }
        return N.m18279qkFVOXoBRSAaY(((j) obj).a(), a());
    }
}
