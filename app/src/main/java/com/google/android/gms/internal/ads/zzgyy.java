package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzgyy implements Iterator {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f41949hKqkFVOX;

    public zzgyy(Iterator it) {
        it.getClass();
        this.f41949hKqkFVOX = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f41949hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return mo37613EcrQTnpuWeUzy(this.f41949hKqkFVOX.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f41949hKqkFVOX.remove();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public abstract Object mo37613EcrQTnpuWeUzy(Object obj);
}
