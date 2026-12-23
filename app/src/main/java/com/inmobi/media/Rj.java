package com.inmobi.media;

import android.widget.ImageView;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0344Ve;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Rj extends AbstractC1771ixm {
    public List a;
    public ImageView b;
    public C0344Ve c;
    public /* synthetic */ Object d;
    public final /* synthetic */ Vj e;
    public int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Rj(Vj vj, AbstractC1771ixm abstractC1771ixm) {
        super(abstractC1771ixm);
        this.e = vj;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) {
        this.d = obj;
        this.f |= BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        return this.e.a((List) null, (ImageView) null, this);
    }
}
