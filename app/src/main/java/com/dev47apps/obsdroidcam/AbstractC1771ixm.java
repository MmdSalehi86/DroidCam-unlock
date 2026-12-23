package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᨻi㦝xᴥmᑫËⴍëὪㅈᵲㅕᖡⶆᑍ㰃㘼㷛ᵾᤒ㭣ᢏ㴸ሐ㐮㙪ᓇ㪼㩠ᛊᐚ㡆ṯῇ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1771ixm extends AbstractC1624fZsNJMlCixm {
    public final InterfaceC2263LdHgwGPDjt _context;
    public transient vIEcrQTn intercepted;

    public AbstractC1771ixm(vIEcrQTn viecrqtn, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        super(viecrqtn);
        this._context = interfaceC2263LdHgwGPDjt;
    }

    public InterfaceC2263LdHgwGPDjt getContext() {
        InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt = this._context;
        N.m18273ixm(interfaceC2263LdHgwGPDjt);
        return interfaceC2263LdHgwGPDjt;
    }

    public final vIEcrQTn intercepted() {
        vIEcrQTn viecrqtnMo24497LdHgwGPDjtfZ = this.intercepted;
        if (viecrqtnMo24497LdHgwGPDjtfZ == null) {
            InterfaceC2155QTnpuWeUzy interfaceC2155QTnpuWeUzy = (InterfaceC2155QTnpuWeUzy) getContext().get(InterfaceC2155QTnpuWeUzy.f22767oBRSAaY);
            if (interfaceC2155QTnpuWeUzy == null || (viecrqtnMo24497LdHgwGPDjtfZ = interfaceC2155QTnpuWeUzy.mo24497LdHgwGPDjtfZ(this)) == null) {
                viecrqtnMo24497LdHgwGPDjtfZ = this;
            }
            this.intercepted = viecrqtnMo24497LdHgwGPDjtfZ;
        }
        return viecrqtnMo24497LdHgwGPDjtfZ;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public void releaseIntercepted() {
        vIEcrQTn viecrqtn = this.intercepted;
        if (viecrqtn != null && viecrqtn != this) {
            InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy ecrQTnpuWeUzy = getContext().get(InterfaceC2155QTnpuWeUzy.f22767oBRSAaY);
            N.m18273ixm(ecrQTnpuWeUzy);
            ((InterfaceC2155QTnpuWeUzy) ecrQTnpuWeUzy).mo24498zyhK(viecrqtn);
        }
        this.intercepted = C0055.f20661hKqkFVOX;
    }

    public AbstractC1771ixm(vIEcrQTn viecrqtn) {
        this(viecrqtn, viecrqtn != null ? viecrqtn.getContext() : null);
    }
}
