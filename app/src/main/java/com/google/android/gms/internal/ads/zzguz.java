package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class zzguz extends AbstractCollection {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzguz f41806VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Collection f41807RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Collection f41808EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzgvc f41809LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f41810hKqkFVOX;

    public zzguz(zzgvc zzgvcVar, Object obj, Collection collection, zzguz zzguzVar) {
        Objects.requireNonNull(zzgvcVar);
        this.f41809LdHgwGPDjtfZsNJM = zzgvcVar;
        this.f41810hKqkFVOX = obj;
        this.f41808EcrQTnpuWeUz = collection;
        this.f41806VOXoBRSAa = zzguzVar;
        this.f41807RSAaY = zzguzVar == null ? null : zzguzVar.f41808EcrQTnpuWeUz;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        m37438ixm();
        boolean zIsEmpty = this.f41808EcrQTnpuWeUz.isEmpty();
        boolean zAdd = this.f41808EcrQTnpuWeUz.add(obj);
        if (zAdd) {
            zzgvc zzgvcVar = this.f41809LdHgwGPDjtfZsNJM;
            zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() + 1);
            if (zIsEmpty) {
                m37437RSAaYb();
                return true;
            }
        }
        return zAdd;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zAddAll = this.f41808EcrQTnpuWeUz.addAll(collection);
        if (!zAddAll) {
            return zAddAll;
        }
        int size2 = this.f41808EcrQTnpuWeUz.size();
        zzgvc zzgvcVar = this.f41809LdHgwGPDjtfZsNJM;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() + (size2 - size));
        if (size != 0) {
            return zAddAll;
        }
        m37437RSAaYb();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        int size = size();
        if (size == 0) {
            return;
        }
        this.f41808EcrQTnpuWeUz.clear();
        zzgvc zzgvcVar = this.f41809LdHgwGPDjtfZsNJM;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() - size);
        m37436EcrQTnpuWeUzy();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        m37438ixm();
        return this.f41808EcrQTnpuWeUz.contains(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        m37438ixm();
        return this.f41808EcrQTnpuWeUz.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        m37438ixm();
        return this.f41808EcrQTnpuWeUz.equals(obj);
    }

    @Override // java.util.Collection
    public final int hashCode() {
        m37438ixm();
        return this.f41808EcrQTnpuWeUz.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        m37438ixm();
        return new zzguy(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        m37438ixm();
        boolean zRemove = this.f41808EcrQTnpuWeUz.remove(obj);
        if (zRemove) {
            zzgvc zzgvcVar = this.f41809LdHgwGPDjtfZsNJM;
            zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() - 1);
            m37436EcrQTnpuWeUzy();
        }
        return zRemove;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        int size = size();
        boolean zRemoveAll = this.f41808EcrQTnpuWeUz.removeAll(collection);
        if (zRemoveAll) {
            int size2 = this.f41808EcrQTnpuWeUz.size();
            zzgvc zzgvcVar = this.f41809LdHgwGPDjtfZsNJM;
            zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() + (size2 - size));
            m37436EcrQTnpuWeUzy();
        }
        return zRemoveAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        int size = size();
        boolean zRetainAll = this.f41808EcrQTnpuWeUz.retainAll(collection);
        if (zRetainAll) {
            int size2 = this.f41808EcrQTnpuWeUz.size();
            zzgvc zzgvcVar = this.f41809LdHgwGPDjtfZsNJM;
            zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() + (size2 - size));
            m37436EcrQTnpuWeUzy();
        }
        return zRetainAll;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        m37438ixm();
        return this.f41808EcrQTnpuWeUz.size();
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        m37438ixm();
        return this.f41808EcrQTnpuWeUz.toString();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m37436EcrQTnpuWeUzy() {
        zzguz zzguzVar = this.f41806VOXoBRSAa;
        if (zzguzVar != null) {
            zzguzVar.m37436EcrQTnpuWeUzy();
        } else if (this.f41808EcrQTnpuWeUz.isEmpty()) {
            zzgvc zzgvcVar = this.f41809LdHgwGPDjtfZsNJM;
            zzgvcVar.m37460OXoBRSAaYbL().remove(this.f41810hKqkFVOX);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m37437RSAaYb() {
        zzguz zzguzVar = this.f41806VOXoBRSAa;
        if (zzguzVar != null) {
            zzguzVar.m37437RSAaYb();
            return;
        }
        zzgvc zzgvcVar = this.f41809LdHgwGPDjtfZsNJM;
        zzgvcVar.m37460OXoBRSAaYbL().put(this.f41810hKqkFVOX, this.f41808EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m37438ixm() {
        zzguz zzguzVar = this.f41806VOXoBRSAa;
        if (zzguzVar != null) {
            zzguzVar.m37438ixm();
            if (zzguzVar.f41808EcrQTnpuWeUz != this.f41807RSAaY) {
                throw new ConcurrentModificationException();
            }
            return;
        }
        if (this.f41808EcrQTnpuWeUz.isEmpty()) {
            zzgvc zzgvcVar = this.f41809LdHgwGPDjtfZsNJM;
            Collection collection = (Collection) zzgvcVar.m37460OXoBRSAaYbL().get(this.f41810hKqkFVOX);
            if (collection != null) {
                this.f41808EcrQTnpuWeUz = collection;
            }
        }
    }
}
