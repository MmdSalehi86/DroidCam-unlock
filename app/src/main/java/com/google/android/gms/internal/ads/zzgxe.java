package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgxe extends zzgza {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f41900EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f41901hKqkFVOX;

    public zzgxe(Object obj) {
        this.f41901hKqkFVOX = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f41900EcrQTnpuWeUz;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f41900EcrQTnpuWeUz) {
            throw new NoSuchElementException();
        }
        this.f41900EcrQTnpuWeUz = true;
        return this.f41901hKqkFVOX;
    }
}
