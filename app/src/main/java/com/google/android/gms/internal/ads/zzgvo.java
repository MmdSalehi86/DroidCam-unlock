package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgvo extends AbstractSet {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzgvt f41826hKqkFVOX;

    public /* synthetic */ zzgvo(zzgvt zzgvtVar, byte[] bArr) {
        Objects.requireNonNull(zzgvtVar);
        this.f41826hKqkFVOX = zzgvtVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f41826hKqkFVOX.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        zzgvt zzgvtVar = this.f41826hKqkFVOX;
        Map mapM37494jtfZsNJMlC = zzgvtVar.m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.entrySet().contains(obj);
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            int iM37484qkFVOXoB = zzgvtVar.m37484qkFVOXoB(entry.getKey());
            if (iM37484qkFVOXoB != -1 && Objects.equals(zzgvtVar.m37485ixm(iM37484qkFVOXoB), entry.getValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zzgvt zzgvtVar = this.f41826hKqkFVOX;
        Map mapM37494jtfZsNJMlC = zzgvtVar.m37494jtfZsNJMlC();
        return mapM37494jtfZsNJMlC != null ? mapM37494jtfZsNJMlC.entrySet().iterator() : new zzgvm(zzgvtVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iM37490YbLdHgwGPDjtfZsN;
        int iM37505oBRSAaY;
        zzgvt zzgvtVar = this.f41826hKqkFVOX;
        Map mapM37494jtfZsNJMlC = zzgvtVar.m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.entrySet().remove(obj);
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        if (zzgvtVar.m37498oBRSAaY() || (iM37505oBRSAaY = zzgvu.m37505oBRSAaY(entry.getKey(), entry.getValue(), (iM37490YbLdHgwGPDjtfZsN = zzgvtVar.m37490YbLdHgwGPDjtfZsN()), zzgvtVar.m37483RSAaYbLdHgwGP(), zzgvtVar.m37476EcrQTnpuWeU(), zzgvtVar.m37497zyhKqkFVOX(), zzgvtVar.m37496OXoBRSAaYbL())) == -1) {
            return false;
        }
        zzgvtVar.m37488puWeUzyhK(iM37505oBRSAaY, iM37490YbLdHgwGPDjtfZsN);
        zzgvtVar.m37500hKqkFVOX(zzgvtVar.m37493AaYbLdHgwGPDjtfZ() - 1);
        zzgvtVar.m37495qkFVOXoBRSAaY();
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f41826hKqkFVOX.size();
    }
}
