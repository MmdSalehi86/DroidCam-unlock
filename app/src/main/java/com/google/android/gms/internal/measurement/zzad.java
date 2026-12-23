package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzad implements Iterator {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzae f46114EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f46115hKqkFVOX;

    public zzad(zzae zzaeVar) {
        Objects.requireNonNull(zzaeVar);
        this.f46114EcrQTnpuWeUz = zzaeVar;
        this.f46115hKqkFVOX = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46115hKqkFVOX < this.f46114EcrQTnpuWeUz.m42274RSAaYbLdHgwGP();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzae zzaeVar = this.f46114EcrQTnpuWeUz;
        if (this.f46115hKqkFVOX < zzaeVar.m42274RSAaYbLdHgwGP()) {
            int i = this.f46115hKqkFVOX;
            this.f46115hKqkFVOX = i + 1;
            return zzaeVar.m42285OXoBRSAaYbL(i);
        }
        int i2 = this.f46115hKqkFVOX;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 21);
        sb.append("Out of bounds index: ");
        sb.append(i2);
        throw new NoSuchElementException(sb.toString());
    }
}
