package com.google.android.gms.internal.common;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzaf extends zzah {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final transient zzah f45386VOXoBRSAa;

    public zzaf(zzah zzahVar) {
        this.f45386VOXoBRSAa = zzahVar;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return this.f45386VOXoBRSAa.contains(obj);
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzah zzahVar = this.f45386VOXoBRSAa;
        zzr.m41479EcrQTnpuWeUzy(i, zzahVar.size(), "index");
        return zzahVar.get(m41451hKqkFVOX(i));
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int indexOf(Object obj) {
        int iLastIndexOf = this.f45386VOXoBRSAa.lastIndexOf(obj);
        if (iLastIndexOf >= 0) {
            return m41451hKqkFVOX(iLastIndexOf);
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final int lastIndexOf(Object obj) {
        int iIndexOf = this.f45386VOXoBRSAa.indexOf(obj);
        if (iIndexOf >= 0) {
            return m41451hKqkFVOX(iIndexOf);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f45386VOXoBRSAa.size();
    }

    @Override // com.google.android.gms.internal.common.zzah, java.util.List
    public final /* bridge */ /* synthetic */ List subList(int i, int i2) {
        return subList(i, i2);
    }

    @Override // com.google.android.gms.internal.common.zzah
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzah subList(int i, int i2) {
        zzah zzahVar = this.f45386VOXoBRSAa;
        zzr.m41480RSAaYb(i, i2, zzahVar.size());
        return zzahVar.subList(zzahVar.size() - i2, zzahVar.size() - i).mo41450RSAaYbLdHgwGP();
    }

    @Override // com.google.android.gms.internal.common.zzah
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzah mo41450RSAaYbLdHgwGP() {
        return this.f45386VOXoBRSAa;
    }

    @Override // com.google.android.gms.internal.common.zzac
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo41441qkFVOXoB() {
        return this.f45386VOXoBRSAa.mo41441qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int m41451hKqkFVOX(int i) {
        return (this.f45386VOXoBRSAa.size() - 1) - i;
    }
}
