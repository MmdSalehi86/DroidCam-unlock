package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
final class zzhz extends zzgwc {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map f43127hKqkFVOX;

    public zzhz(Map map) {
        this.f43127hKqkFVOX = map;
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, java.util.Map
    public final boolean containsKey(Object obj) {
        return obj != null && super.containsKey(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, java.util.Map
    public final boolean containsValue(Object obj) {
        return super.m37530OXoBRSAaYbL(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, java.util.Map
    public final Set entrySet() {
        return zzgyw.m37638EcrQTnpuWeUzy(this.f43127hKqkFVOX.entrySet(), new zzgtk() { // from class: com.google.android.gms.internal.ads.zzhx
            @Override // com.google.android.gms.internal.ads.zzgtk
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ boolean mo28890RSAaYb(Object obj) {
                return ((Map.Entry) obj).getKey() != null;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, java.util.Map
    public final boolean equals(Object obj) {
        return obj != null && super.m37528DjtfZsNJMl(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, java.util.Map
    public final /* synthetic */ Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return (List) this.f43127hKqkFVOX.get(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, java.util.Map
    public final int hashCode() {
        return super.m37529ixm();
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, java.util.Map
    public final boolean isEmpty() {
        if (this.f43127hKqkFVOX.isEmpty()) {
            return true;
        }
        return super.size() == 1 && super.containsKey(null);
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, java.util.Map
    public final Set keySet() {
        return zzgyw.m37638EcrQTnpuWeUzy(this.f43127hKqkFVOX.keySet(), new zzgtk() { // from class: com.google.android.gms.internal.ads.zzhy
            @Override // com.google.android.gms.internal.ads.zzgtk
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ boolean mo28890RSAaYb(Object obj) {
                return ((String) obj) != null;
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, java.util.Map
    public final int size() {
        return super.size() - (super.containsKey(null) ? 1 : 0);
    }

    @Override // com.google.android.gms.internal.ads.zzgwc, com.google.android.gms.internal.ads.zzgwd
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final /* synthetic */ Object mo36299RSAaYb() {
        return this.f43127hKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzgwc
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final Map mo37531zyhKqkFVOX() {
        return this.f43127hKqkFVOX;
    }
}
