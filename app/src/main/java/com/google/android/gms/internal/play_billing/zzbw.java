package com.google.android.gms.internal.play_billing;

import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzbw extends zzbp implements Set {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public transient zzbs f46974EcrQTnpuWeUz;

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return zzcf.m44007zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public abstract zzcg iterator();

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public zzbs mo43985RSAaYbLdHgwGP() {
        Object[] array = toArray();
        zzch zzchVar = zzbs.f46964EcrQTnpuWeUz;
        return zzbs.m43970EcrQTnpuWeU(array, array.length);
    }

    @Override // com.google.android.gms.internal.play_billing.zzbp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public zzbs mo43968qkFVOXoBRSAaY() {
        zzbs zzbsVar = this.f46974EcrQTnpuWeUz;
        if (zzbsVar != null) {
            return zzbsVar;
        }
        zzbs zzbsVarMo43985RSAaYbLdHgwGP = mo43985RSAaYbLdHgwGP();
        this.f46974EcrQTnpuWeUz = zzbsVarMo43985RSAaYbLdHgwGP;
        return zzbsVarMo43985RSAaYbLdHgwGP;
    }
}
