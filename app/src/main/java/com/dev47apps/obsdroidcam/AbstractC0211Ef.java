package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ef, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0211Ef extends AbstractC1624fZsNJMlCixm {
    public AbstractC0211Ef(vIEcrQTn viecrqtn) {
        super(viecrqtn);
        if (viecrqtn != null && viecrqtn.getContext() != C2230YbLdHgw.f22967hKqkFVOX) {
            throw new IllegalArgumentException("Coroutines with restricted suspension must have EmptyCoroutineContext");
        }
    }

    @Override // com.dev47apps.obsdroidcam.vIEcrQTn
    public InterfaceC2263LdHgwGPDjt getContext() {
        return C2230YbLdHgw.f22967hKqkFVOX;
    }
}
