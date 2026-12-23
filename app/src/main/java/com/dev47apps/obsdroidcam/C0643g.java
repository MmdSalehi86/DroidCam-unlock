package com.dev47apps.obsdroidcam;

import java.util.Arrays;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0643g extends C1337vc {

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean f19029qkFVOXoB;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0643g(String str, FVOXoBRS fVOXoBRS) {
        super(str, fVOXoBRS, 1);
        N.m18278jtfZsNJMlC(str, "name");
        N.m18278jtfZsNJMlC(fVOXoBRS, "generatedSerializer");
        this.f19029qkFVOXoB = true;
    }

    @Override // com.dev47apps.obsdroidcam.C1337vc
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0643g)) {
            return false;
        }
        InterfaceC0213Eh interfaceC0213Eh = (InterfaceC0213Eh) obj;
        if (!N.m18265EcrQTnpuWeUzy(mo17156zyhKqkFVOX(), interfaceC0213Eh.mo17156zyhKqkFVOX())) {
            return false;
        }
        C0643g c0643g = (C0643g) obj;
        if (!c0643g.isInline() || !Arrays.equals(m21651EcrQTnpuWeU(), c0643g.m21651EcrQTnpuWeU()) || mo17157jtfZsNJMlC() != interfaceC0213Eh.mo17157jtfZsNJMlC()) {
            return false;
        }
        int iMo17157jtfZsNJMlC = mo17157jtfZsNJMlC();
        for (int i = 0; i < iMo17157jtfZsNJMlC; i++) {
            if (!N.m18265EcrQTnpuWeUzy(mo17153lCixm(i).mo17156zyhKqkFVOX(), interfaceC0213Eh.mo17153lCixm(i).mo17156zyhKqkFVOX()) || !N.m18265EcrQTnpuWeUzy(mo17153lCixm(i).mo17159oBRSAaY(), interfaceC0213Eh.mo17153lCixm(i).mo17159oBRSAaY())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.C1337vc
    public int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // com.dev47apps.obsdroidcam.C1337vc, com.dev47apps.obsdroidcam.InterfaceC0213Eh
    public boolean isInline() {
        return this.f19029qkFVOXoB;
    }
}
