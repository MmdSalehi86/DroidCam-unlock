package com.dev47apps.obsdroidcam;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Vm implements Iterator {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f18056hKqkFVOX;

    public Vm(Iterator it) {
        this.f18056hKqkFVOX = (Iterator) AbstractC0342Vc.m19211fZsNJMl(it);
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18056hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo18760EcrQTnpuWeUzy(this.f18056hKqkFVOX.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f18056hKqkFVOX.remove();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Object mo18760EcrQTnpuWeUzy(Object obj);
}
