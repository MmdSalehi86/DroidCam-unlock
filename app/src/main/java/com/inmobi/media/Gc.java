package com.inmobi.media;

import android.content.Context;
import android.media.AudioManager;
import androidx.media3.extractor.flv.ME.GTuSOo;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: loaded from: classes3.dex */
public final class Gc extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Hc a;
    public final /* synthetic */ Jc b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Gc(Hc hc, Jc jc, boolean z, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = hc;
        this.b = jc;
        this.c = z;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Gc(this.a, this.b, this.c, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return ((Gc) create((InterfaceC2206gwGPDjtfZsNJM) obj, (vIEcrQTn) obj2)).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Context context = this.a.b;
        if (context != null) {
            AudioManager audioManager = null;
            try {
                Object systemService = context.getSystemService("audio");
                if (!(systemService instanceof AudioManager)) {
                    systemService = null;
                }
                audioManager = (AudioManager) systemService;
            } catch (Throwable unused) {
            }
            if (audioManager != null) {
                try {
                    int streamVolume = audioManager.getStreamVolume(3);
                    Hc hc = this.a;
                    if (streamVolume != hc.c) {
                        hc.c = streamVolume;
                        InterfaceC3213x9 interfaceC3213x9 = this.b.b;
                        if (interfaceC3213x9 != null) {
                            ((C3239y9) interfaceC3213x9).a("MraidMediaProcessor", "volume change detected - " + this.c);
                        }
                        this.b.a(this.a.a, streamVolume);
                    }
                } catch (Exception e) {
                    InterfaceC3213x9 interfaceC3213x10 = this.b.b;
                    if (interfaceC3213x10 != null) {
                        ((C3239y9) interfaceC3213x10).a("MraidMediaProcessor", GTuSOo.SuEPLOYHXxHO, e);
                    }
                }
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
