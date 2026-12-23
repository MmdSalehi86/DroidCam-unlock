package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.a1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0377a1 extends AbstractC0823k1 {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean f18380VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final String f18381RSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0377a1(Object obj, boolean z) {
        super(null);
        N.m18278jtfZsNJMlC(obj, "body");
        this.f18380VOXoBRSAa = z;
        this.f18381RSAaY = obj.toString();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !N.m18265EcrQTnpuWeUzy(AbstractC0399af.m19654EcrQTnpuWeUzy(C0377a1.class), AbstractC0399af.m19654EcrQTnpuWeUzy(obj.getClass()))) {
            return false;
        }
        C0377a1 c0377a1 = (C0377a1) obj;
        return m19605RSAaYb() == c0377a1.m19605RSAaYb() && N.m18265EcrQTnpuWeUzy(mo19606ixm(), c0377a1.mo19606ixm());
    }

    public int hashCode() {
        return (AbstractC1606lCixm.m22674zyhKqkFVOX(m19605RSAaYb()) * 31) + mo19606ixm().hashCode();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0823k1
    public String toString() {
        if (!m19605RSAaYb()) {
            return mo19606ixm();
        }
        StringBuilder sb = new StringBuilder();
        AbstractC1525zk.m22023ixm(sb, mo19606ixm());
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m19605RSAaYb() {
        return this.f18380VOXoBRSAa;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0823k1
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String mo19606ixm() {
        return this.f18381RSAaY;
    }
}
