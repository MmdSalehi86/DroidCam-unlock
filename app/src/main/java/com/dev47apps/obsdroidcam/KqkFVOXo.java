package com.dev47apps.obsdroidcam;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㽨ô㧳KᮽÏ㽑Âㅡq㲡Í㹱kᝫF㨒VᴏçᝈO㣎ÕⰛØ㬭XᕈÞၮöᡋÒ㗈äሼo, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class KqkFVOXo {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㽨ô㧳KᮽÏ㽑Âㅡq㲡Í㹱kᝫF㨒VᴏçᝈO㣎ÕⰛØ㬭XᕈÞၮöᡋÒ㗈äሼo$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX extends AbstractCollection {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final InterfaceC0363Yc f23570EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Collection f23571hKqkFVOX;

        public zyhKqkFVOX(Collection collection, InterfaceC0363Yc interfaceC0363Yc) {
            this.f23571hKqkFVOX = collection;
            this.f23570EcrQTnpuWeUz = interfaceC0363Yc;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean add(Object obj) {
            AbstractC0342Vc.m19210RSAaYb(this.f23570EcrQTnpuWeUz.apply(obj));
            return this.f23571hKqkFVOX.add(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean addAll(Collection collection) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                AbstractC0342Vc.m19210RSAaYb(this.f23570EcrQTnpuWeUz.apply(it.next()));
            }
            return this.f23571hKqkFVOX.addAll(collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public void clear() {
            X.m19301puWeUzyhK(this.f23571hKqkFVOX, this.f23570EcrQTnpuWeUz);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean contains(Object obj) {
            if (KqkFVOXo.m26051ixm(this.f23571hKqkFVOX, obj)) {
                return this.f23570EcrQTnpuWeUz.apply(obj);
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean containsAll(Collection collection) {
            return KqkFVOXo.m26052zyhKqkFVOX(this, collection);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean isEmpty() {
            return !X.m19302zyhKqkFVOX(this.f23571hKqkFVOX, this.f23570EcrQTnpuWeUz);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
        public Iterator iterator() {
            return Y.m19386qkFVOXoBRSAaY(this.f23571hKqkFVOX.iterator(), this.f23570EcrQTnpuWeUz);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean remove(Object obj) {
            return contains(obj) && this.f23571hKqkFVOX.remove(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean removeAll(Collection collection) {
            Iterator it = this.f23571hKqkFVOX.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f23570EcrQTnpuWeUz.apply(next) && collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public boolean retainAll(Collection collection) {
            Iterator it = this.f23571hKqkFVOX.iterator();
            boolean z = false;
            while (it.hasNext()) {
                Object next = it.next();
                if (this.f23570EcrQTnpuWeUz.apply(next) && !collection.contains(next)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public int size() {
            Iterator it = this.f23571hKqkFVOX.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (this.f23570EcrQTnpuWeUz.apply(it.next())) {
                    i++;
                }
            }
            return i;
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray() {
            return AbstractC0870l3.m20675puWeUzyhK(iterator()).toArray();
        }

        @Override // java.util.AbstractCollection, java.util.Collection
        public Object[] toArray(Object[] objArr) {
            return AbstractC0870l3.m20675puWeUzyhK(iterator()).toArray(objArr);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static StringBuilder m26050EcrQTnpuWeUzy(int i) {
        AbstractC2271ixm.m25425EcrQTnpuWeUzy(i, "size");
        return new StringBuilder((int) Math.min(((long) i) * 8, 1073741824L));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m26051ixm(Collection collection, Object obj) {
        AbstractC0342Vc.m19211fZsNJMl(collection);
        try {
            return collection.contains(obj);
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m26052zyhKqkFVOX(Collection collection, Collection collection2) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!collection.contains(it.next())) {
                return false;
            }
        }
        return true;
    }
}
