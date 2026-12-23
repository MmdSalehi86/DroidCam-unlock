package com.google.android.gms.internal.play_billing;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcd extends zzbs {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient Object[] f46985VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final transient int f46986RSAaY;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final transient int f46987LdHgwGPDjtfZsNJM;

    public zzcd(Object[] objArr, int i, int i2) {
        this.f46985VOXoBRSAa = objArr;
        this.f46986RSAaY = i;
        this.f46987LdHgwGPDjtfZsNJM = i2;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzbf.m43943zyhKqkFVOX(i, this.f46987LdHgwGPDjtfZsNJM, "index");
        Object obj = this.f46985VOXoBRSAa[i + i + this.f46986RSAaY];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46987LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo43964qkFVOXoB() {
        return true;
    }
}
