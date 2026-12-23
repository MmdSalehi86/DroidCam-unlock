package com.inmobi.media;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2996p extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ InterfaceC3213x9 a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ long c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2996p(InterfaceC3213x9 interfaceC3213x9, Context context, long j, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = interfaceC3213x9;
        this.b = context;
        this.c = j;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2996p(this.a, this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((C2996p) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        InterfaceC3213x9 interfaceC3213x9 = this.a;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).c("AdAudioTracker", "Starting audio volume tracking");
        }
        if (C3022q.b == null) {
            Object systemService = this.b.getSystemService("audio");
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            C3022q.b = (AudioManager) systemService;
        }
        C3022q c3022q = C3022q.a;
        C3022q.f = N3.a(C3022q.g, 0L, this.c, new C2970o(null));
        C3022q.a(this.c);
        Context context = this.b;
        C3022q.c = new C2866k();
        N3.a(context, C3022q.c, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
        C3022q.a(Float.valueOf(c3022q.a()));
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
