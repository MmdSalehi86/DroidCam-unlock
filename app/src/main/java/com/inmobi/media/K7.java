package com.inmobi.media;

import android.os.Looper;
import androidx.media3.exoplayer.ExoPlayer;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class K7 extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public int a;
    public final /* synthetic */ V7 b;
    public final /* synthetic */ ArrayList c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K7(V7 v7, ArrayList arrayList, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.b = v7;
        this.c = arrayList;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new K7(this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new K7(this.b, this.c, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        K7 k7;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            V7 v7 = this.b;
            if (!v7.f.get()) {
                v7.f.set(true);
                if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(Looper.myLooper(), Looper.getMainLooper())) {
                    v7.p.mo7670Cixm(v7.B);
                } else {
                    AbstractC1972bLdHgwGPDjt.m24308RSAaYb(v7.c, null, null, new A7(null, v7), 3, null);
                }
            }
            this.b.u = System.currentTimeMillis();
            V7 v8 = this.b;
            ExoPlayer exoPlayer = v8.p;
            ArrayList arrayList = this.c;
            InterfaceC3213x9 interfaceC3213x9 = v8.b;
            P2 p2 = v8.w;
            boolean isCache = v8.a.getIsCache();
            this.a = 1;
            k7 = this;
            obj = AbstractC2916ln.a(exoPlayer, arrayList, interfaceC3213x9, p2, isCache, k7);
            if (obj == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            k7 = this;
        }
        k7.b.a((AbstractC2927m8) obj);
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
