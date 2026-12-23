package com.google.android.gms.internal.ads;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
public final class zziml extends AbstractList {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final zzimm f43688VOXoBRSAa = zzimm.m40041EcrQTnpuWeUzy(zziml.class);

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Iterator f43689EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List f43690hKqkFVOX;

    public zziml(List list, Iterator it) {
        this.f43690hKqkFVOX = list;
        this.f43689EcrQTnpuWeUz = it;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        List list = this.f43690hKqkFVOX;
        if (list.size() > i) {
            return list.get(i);
        }
        Iterator it = this.f43689EcrQTnpuWeUz;
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        list.add(it.next());
        return get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new zzimk(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        zzimm zzimmVar = f43688VOXoBRSAa;
        zzimmVar.mo40039zyhKqkFVOX("potentially expensive size() call");
        zzimmVar.mo40039zyhKqkFVOX("blowup running");
        while (true) {
            Iterator it = this.f43689EcrQTnpuWeUz;
            if (!it.hasNext()) {
                return this.f43690hKqkFVOX.size();
            }
            this.f43690hKqkFVOX.add(it.next());
        }
    }
}
