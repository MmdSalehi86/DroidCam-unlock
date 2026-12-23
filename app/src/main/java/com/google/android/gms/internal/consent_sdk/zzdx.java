package com.google.android.gms.internal.consent_sdk;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes2.dex */
final class zzdx extends zzeb {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean f45655EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f45656hKqkFVOX;

    public zzdx(Object obj) {
        this.f45656hKqkFVOX = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.f45655EcrQTnpuWeUz;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f45655EcrQTnpuWeUz) {
            throw new NoSuchElementException();
        }
        this.f45655EcrQTnpuWeUz = true;
        return this.f45656hKqkFVOX;
    }
}
