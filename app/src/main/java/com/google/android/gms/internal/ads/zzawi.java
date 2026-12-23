package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzawi implements Comparator {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean f28645hKqkFVOX;

    public zzawi(boolean z) {
        this.f28645hKqkFVOX = z;
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Comparator comparatorM37506zyhKqkFVOX;
        Object objM30274zyhKq;
        Object objM30274zyhKq2;
        int[] iArr = {446703183, 1862618146, 1081639777, -1087935358, -803036955, 1104011716, 5522510, 2017461929, 496612959};
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        int i9 = i7 + ((((i2 & (~i)) | i3) + ((i & i4) | i5)) - i6);
        int i10 = i8 % 496612959;
        zzawm zzawmVar = (zzawm) obj;
        zzawm zzawmVar2 = (zzawm) obj2;
        int i11 = zzawmVar.f28652qkFVOXoBRSAaY;
        if (i11 != zzawmVar2.f28652qkFVOXoBRSAaY) {
            throw new IllegalArgumentException();
        }
        int i12 = i10 ^ i9;
        try {
            if (i11 == 0) {
                throw null;
            }
            switch (i11 + i12) {
                case 0:
                    return 0;
                case 1:
                    if (this.f28645hKqkFVOX) {
                        return zzawmVar.m30266DjtfZs() != zzawmVar2.m30266DjtfZs() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 2:
                    return Long.compare(zzawmVar.m30271qkFVOXoB(), zzawmVar2.m30271qkFVOXoB());
                case 3:
                    comparatorM37506zyhKqkFVOX = zzavq.f28557ixm;
                    objM30274zyhKq = zzawmVar.m30274zyhKq();
                    objM30274zyhKq2 = zzawmVar2.m30274zyhKq();
                    break;
                case 4:
                    objM30274zyhKq = zzawmVar.m30270RSAaYbLdHgwGP();
                    objM30274zyhKq2 = zzawmVar2.m30270RSAaYbLdHgwGP();
                    comparatorM37506zyhKqkFVOX = zzgvw.m37506zyhKqkFVOX(this);
                    break;
                case 5:
                    if (this.f28645hKqkFVOX) {
                        return zzawmVar.m30267EcrQTnpuWeU() != zzawmVar2.m30267EcrQTnpuWeU() ? 1 : 0;
                    }
                    throw new IllegalArgumentException();
                case 6:
                    return Double.compare(zzawmVar.m30276zyhKqkFVOX(), zzawmVar2.m30276zyhKqkFVOX());
                default:
                    return 0;
            }
            return comparatorM37506zyhKqkFVOX.compare(objM30274zyhKq, objM30274zyhKq2);
        } catch (zzawj e) {
            throw new AssertionError(zzavo.m30227zyhKqkFVOX("CEiv6BFfPnitUE+D"), e);
        }
    }
}
