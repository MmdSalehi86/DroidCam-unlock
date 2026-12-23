package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgvh extends zzgyg implements Serializable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzgyg f41819EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzgta f41820hKqkFVOX;

    public zzgvh(zzgta zzgtaVar, zzgyg zzgygVar) {
        this.f41820hKqkFVOX = zzgtaVar;
        this.f41819EcrQTnpuWeUz = zzgygVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgyg, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzgta zzgtaVar = this.f41820hKqkFVOX;
        return this.f41819EcrQTnpuWeUz.compare(zzgtaVar.apply(obj), zzgtaVar.apply(obj2));
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgvh) {
            zzgvh zzgvhVar = (zzgvh) obj;
            if (this.f41820hKqkFVOX.equals(zzgvhVar.f41820hKqkFVOX) && this.f41819EcrQTnpuWeUz.equals(zzgvhVar.f41819EcrQTnpuWeUz)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f41820hKqkFVOX, this.f41819EcrQTnpuWeUz);
    }

    public final String toString() {
        String string = this.f41819EcrQTnpuWeUz.toString();
        int length = string.length();
        String string2 = this.f41820hKqkFVOX.toString();
        StringBuilder sb = new StringBuilder(length + 12 + string2.length() + 1);
        sb.append(string);
        sb.append(".onResultOf(");
        sb.append(string2);
        sb.append(")");
        return sb.toString();
    }
}
