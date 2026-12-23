package com.inmobi.media;

import android.media.MediaPlayer;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.inmobi.media.en, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2735en extends AbstractC1771ixm {
    public MediaPlayer a;
    public InterfaceC3213x9 b;
    public Iterator c;
    public String d;
    public /* synthetic */ Object e;
    public int f;

    public C2735en(AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.f |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return AbstractC2916ln.a((MediaPlayer) null, (ArrayList) null, (C3239y9) null, this);
    }
}
