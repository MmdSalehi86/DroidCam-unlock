package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzaq implements Iterator {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzas f46139EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f46140hKqkFVOX;

    public zzaq(zzas zzasVar) {
        Objects.requireNonNull(zzasVar);
        this.f46139EcrQTnpuWeUz = zzasVar;
        this.f46140hKqkFVOX = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46140hKqkFVOX < this.f46139EcrQTnpuWeUz.m42294jtfZsNJMlC().length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        String strM42294jtfZsNJMlC = this.f46139EcrQTnpuWeUz.m42294jtfZsNJMlC();
        int i = this.f46140hKqkFVOX;
        if (i >= strM42294jtfZsNJMlC.length()) {
            throw new NoSuchElementException();
        }
        this.f46140hKqkFVOX = i + 1;
        return new zzas(String.valueOf(i));
    }
}
