package com.inmobi.media;

import androidx.media3.exoplayer.ExoPlayer;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: com.inmobi.media.fn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2761fn extends AbstractC1771ixm {
    public ExoPlayer a;
    public InterfaceC3213x9 b;
    public P2 c;
    public Iterator d;
    public String e;
    public boolean f;
    public int g;
    public int h;
    public /* synthetic */ Object i;
    public int j;

    public C2761fn(AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.j |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return AbstractC2916ln.a((ExoPlayer) null, (ArrayList) null, (InterfaceC3213x9) null, (P2) null, false, (AbstractC1771ixm) this);
    }
}
