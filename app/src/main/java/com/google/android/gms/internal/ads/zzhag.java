package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;
import java.util.Spliterator;
import java.util.Spliterators;

/* JADX INFO: loaded from: classes2.dex */
final class zzhag extends AbstractList implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int f42003VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f42004EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final int[] f42005hKqkFVOX;

    public zzhag(int[] iArr, int i, int i2) {
        this.f42005hKqkFVOX = iArr;
        this.f42004EcrQTnpuWeUz = i;
        this.f42003VOXoBRSAa = i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return (obj instanceof Integer) && zzhah.m37720lCixm(this.f42005hKqkFVOX, ((Integer) obj).intValue(), this.f42004EcrQTnpuWeUz, this.f42003VOXoBRSAa) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzhag)) {
            return super.equals(obj);
        }
        zzhag zzhagVar = (zzhag) obj;
        int i = this.f42003VOXoBRSAa;
        int i2 = this.f42004EcrQTnpuWeUz;
        int i3 = zzhagVar.f42003VOXoBRSAa;
        int i4 = zzhagVar.f42004EcrQTnpuWeUz;
        int i5 = i - i2;
        if (i3 - i4 != i5) {
            return false;
        }
        for (int i6 = 0; i6 < i5; i6++) {
            if (this.f42005hKqkFVOX[i2 + i6] != zzhagVar.f42005hKqkFVOX[i4 + i6]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        int i2 = this.f42003VOXoBRSAa;
        int i3 = this.f42004EcrQTnpuWeUz;
        zzgtj.m37384qkFVOXoB(i, i2 - i3, "index");
        return Integer.valueOf(this.f42005hKqkFVOX[i3 + i]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i = 1;
        for (int i2 = this.f42004EcrQTnpuWeUz; i2 < this.f42003VOXoBRSAa; i2++) {
            i = (i * 31) + this.f42005hKqkFVOX[i2];
        }
        return i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int[] iArr = this.f42005hKqkFVOX;
        int iIntValue = ((Integer) obj).intValue();
        int i = this.f42004EcrQTnpuWeUz;
        int iM37720lCixm = zzhah.m37720lCixm(iArr, iIntValue, i, this.f42003VOXoBRSAa);
        if (iM37720lCixm >= 0) {
            return iM37720lCixm - i;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Integer) {
            int[] iArr = this.f42005hKqkFVOX;
            int iIntValue = ((Integer) obj).intValue();
            int i = this.f42004EcrQTnpuWeUz;
            int i2 = this.f42003VOXoBRSAa - 1;
            while (i2 >= i) {
                if (iArr[i2] != iIntValue) {
                    i2--;
                } else if (i2 >= 0) {
                    return i2 - i;
                }
            }
            i2 = -1;
            if (i2 >= 0) {
                return i2 - i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        int i2 = this.f42003VOXoBRSAa;
        int i3 = this.f42004EcrQTnpuWeUz;
        Integer num = (Integer) obj;
        zzgtj.m37384qkFVOXoB(i, i2 - i3, "index");
        int[] iArr = this.f42005hKqkFVOX;
        int i4 = i3 + i;
        int i5 = iArr[i4];
        num.getClass();
        iArr[i4] = num.intValue();
        return Integer.valueOf(i5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f42003VOXoBRSAa - this.f42004EcrQTnpuWeUz;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.List
    public final /* bridge */ /* synthetic */ Spliterator spliterator() {
        return Spliterators.spliterator(this.f42005hKqkFVOX, this.f42004EcrQTnpuWeUz, this.f42003VOXoBRSAa, 0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        int i3 = this.f42003VOXoBRSAa;
        int i4 = this.f42004EcrQTnpuWeUz;
        zzgtj.m37383RSAaYbLdHgwGP(i, i2, i3 - i4);
        return i == i2 ? Collections.EMPTY_LIST : new zzhag(this.f42005hKqkFVOX, i + i4, i4 + i2);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        int i = this.f42003VOXoBRSAa;
        int i2 = this.f42004EcrQTnpuWeUz;
        StringBuilder sb = new StringBuilder((i - i2) * 5);
        sb.append('[');
        int[] iArr = this.f42005hKqkFVOX;
        sb.append(iArr[i2]);
        while (true) {
            i2++;
            if (i2 >= i) {
                sb.append(']');
                return sb.toString();
            }
            sb.append(", ");
            sb.append(iArr[i2]);
        }
    }
}
