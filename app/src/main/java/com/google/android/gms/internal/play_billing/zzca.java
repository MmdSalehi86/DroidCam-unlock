package com.google.android.gms.internal.play_billing;

import java.util.AbstractMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzca extends zzbs {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzcb f46979VOXoBRSAa;

    public zzca(zzcb zzcbVar) {
        Objects.requireNonNull(zzcbVar);
        this.f46979VOXoBRSAa = zzcbVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        zzcb zzcbVar = this.f46979VOXoBRSAa;
        zzbf.m43943zyhKqkFVOX(i, zzcbVar.f46982LdHgwGPDjtfZsNJM, "index");
        int i2 = i + i;
        Object obj = zzcbVar.f46981RSAaY[i2];
        Objects.requireNonNull(obj);
        Object obj2 = zzcbVar.f46981RSAaY[i2 + 1];
        Objects.requireNonNull(obj2);
        return new AbstractMap.SimpleImmutableEntry(obj, obj2);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f46979VOXoBRSAa.f46982LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo43964qkFVOXoB() {
        return true;
    }
}
