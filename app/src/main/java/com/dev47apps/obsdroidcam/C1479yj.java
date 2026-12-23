package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.yj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1479yj extends AbstractC1801Cixm {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient Object f20365VOXoBRSAa;

    public C1479yj(Object obj) {
        this.f20365VOXoBRSAa = AbstractC0342Vc.m19211fZsNJMl(obj);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f20365VOXoBRSAa.equals(obj);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1801Cixm, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f20365VOXoBRSAa.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return '[' + this.f20365VOXoBRSAa.toString() + ']';
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public int mo20010RSAaYb(Object[] objArr, int i) {
        objArr[i] = this.f20365VOXoBRSAa;
        return i + 1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo20011qkFVOXoB() {
        return false;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1801Cixm, com.dev47apps.obsdroidcam.AbstractC1686sNJMlCixm
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public TnpuWeUzyhK mo20167ixm() {
        return TnpuWeUzyhK.m22172hKqkFVOX(this.f20365VOXoBRSAa);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public Oo iterator() {
        return Y.m19387zyhKqkFVOX(this.f20365VOXoBRSAa);
    }
}
