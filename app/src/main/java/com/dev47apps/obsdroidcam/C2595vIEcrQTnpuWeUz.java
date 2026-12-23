package com.dev47apps.obsdroidcam;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㿌ß㴊v㠌IᓉóᗚÊᕛÜᴠÆ㟎ª㬚º㔿EᇒcᏑrឰîᨧQᨀø㑹TᤙnᓽÌᘪpხuᧇW㯠õᢰe㖑UちÈአÉ㣫Úᮯz㟴û, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C2595vIEcrQTnpuWeUz extends AbstractC0753ib implements Serializable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Comparator[] f23650hKqkFVOX;

    public C2595vIEcrQTnpuWeUz(Comparator comparator, Comparator comparator2) {
        this.f23650hKqkFVOX = new Comparator[]{comparator, comparator2};
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0753ib, java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int i = 0;
        while (true) {
            Comparator[] comparatorArr = this.f23650hKqkFVOX;
            if (i >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i].compare(obj, obj2);
            if (iCompare != 0) {
                return iCompare;
            }
            i++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2595vIEcrQTnpuWeUz) {
            return Arrays.equals(this.f23650hKqkFVOX, ((C2595vIEcrQTnpuWeUz) obj).f23650hKqkFVOX);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f23650hKqkFVOX);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f23650hKqkFVOX) + ")";
    }
}
