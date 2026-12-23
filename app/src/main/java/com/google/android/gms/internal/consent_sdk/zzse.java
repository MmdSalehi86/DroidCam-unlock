package com.google.android.gms.internal.consent_sdk;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzse implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzsi f45911VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f45912EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Comparable f45913hKqkFVOX;

    public zzse(zzsi zzsiVar, Comparable comparable, Object obj) {
        Objects.requireNonNull(zzsiVar);
        this.f45911VOXoBRSAa = zzsiVar;
        this.f45913hKqkFVOX = comparable;
        this.f45912EcrQTnpuWeUz = obj;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean m42065oBRSAaY(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f45913hKqkFVOX.compareTo(((zzse) obj).f45913hKqkFVOX);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return m42065oBRSAaY(this.f45913hKqkFVOX, entry.getKey()) && m42065oBRSAaY(this.f45912EcrQTnpuWeUz, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f45913hKqkFVOX;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f45912EcrQTnpuWeUz;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f45913hKqkFVOX;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f45912EcrQTnpuWeUz;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f45911VOXoBRSAa.m42075EcrQTnpuWeU();
        Object obj2 = this.f45912EcrQTnpuWeUz;
        this.f45912EcrQTnpuWeUz = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f45913hKqkFVOX) + "=" + String.valueOf(this.f45912EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Comparable m42066RSAaYb() {
        return this.f45913hKqkFVOX;
    }
}
