package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class zzgvb extends zzguz implements List {

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ zzgvc f41812jtfZsNJMlC;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgvb(zzgvc zzgvcVar, Object obj, List list, zzguz zzguzVar) {
        super(zzgvcVar, obj, list, zzguzVar);
        Objects.requireNonNull(zzgvcVar);
        this.f41812jtfZsNJMlC = zzgvcVar;
    }

    @Override // java.util.List
    public final void add(int i, Object obj) {
        m37438ixm();
        boolean zIsEmpty = this.f41808EcrQTnpuWeUz.isEmpty();
        ((List) this.f41808EcrQTnpuWeUz).add(i, obj);
        zzgvc zzgvcVar = this.f41812jtfZsNJMlC;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() + 1);
        if (zIsEmpty) {
            m37437RSAaYb();
        }
    }

    @Override // java.util.List
    public final boolean addAll(int i, Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = ((List) this.f41808EcrQTnpuWeUz).addAll(i, collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f41808EcrQTnpuWeUz.size();
        zzgvc zzgvcVar = this.f41812jtfZsNJMlC;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() + (size2 - size));
        if (size != 0) {
            return zAddAll;
        }
        m37437RSAaYb();
        return true;
    }

    @Override // java.util.List
    public final Object get(int i) {
        m37438ixm();
        return ((List) this.f41808EcrQTnpuWeUz).get(i);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        m37438ixm();
        return ((List) this.f41808EcrQTnpuWeUz).indexOf(obj);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        m37438ixm();
        return ((List) this.f41808EcrQTnpuWeUz).lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        m37438ixm();
        return new zzgva(this);
    }

    @Override // java.util.List
    public final Object remove(int i) {
        m37438ixm();
        Object objRemove = ((List) this.f41808EcrQTnpuWeUz).remove(i);
        zzgvc zzgvcVar = this.f41812jtfZsNJMlC;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() - 1);
        m37436EcrQTnpuWeUzy();
        return objRemove;
    }

    @Override // java.util.List
    public final Object set(int i, Object obj) {
        m37438ixm();
        return ((List) this.f41808EcrQTnpuWeUz).set(i, obj);
    }

    @Override // java.util.List
    public final List subList(int i, int i2) {
        m37438ixm();
        List listSubList = ((List) this.f41808EcrQTnpuWeUz).subList(i, i2);
        zzguz zzguzVar = this.f41806VOXoBRSAa;
        if (zzguzVar == null) {
            zzguzVar = this;
        }
        return this.f41812jtfZsNJMlC.m37453qkFVOXoB(this.f41810hKqkFVOX, listSubList, zzguzVar);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i) {
        m37438ixm();
        return new zzgva(this, i);
    }
}
