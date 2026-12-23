package com.google.android.gms.internal.ads;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyi extends zzgwm {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzgyj f41921VOXoBRSAa;

    public zzgyi(zzgyj zzgyjVar) {
        Objects.requireNonNull(zzgyjVar);
        this.f41921VOXoBRSAa = zzgyjVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        zzgyj zzgyjVar = this.f41921VOXoBRSAa;
        zzgtj.m37384qkFVOXoB(i, zzgyjVar.m37632Cixm(), "index");
        int i2 = i + i;
        Object obj = zzgyjVar.m37631EcrQTnpuWeU()[i2];
        Objects.requireNonNull(obj);
        Object obj2 = zzgyjVar.m37631EcrQTnpuWeU()[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f41921VOXoBRSAa.m37632Cixm();
    }

    @Override // com.google.android.gms.internal.ads.zzgwi
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo37542qkFVOXoB() {
        return true;
    }
}
