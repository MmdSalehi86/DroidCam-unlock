package com.google.android.gms.internal.measurement;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzoa implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzod f46691VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f46692EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Comparable f46693hKqkFVOX;

    public zzoa(zzod zzodVar, Comparable comparable, Object obj) {
        Objects.requireNonNull(zzodVar);
        this.f46691VOXoBRSAa = zzodVar;
        this.f46693hKqkFVOX = comparable;
        this.f46692EcrQTnpuWeUz = obj;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean m43557oBRSAaY(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f46693hKqkFVOX.compareTo(((zzoa) obj).f46693hKqkFVOX);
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
        return m43557oBRSAaY(this.f46693hKqkFVOX, entry.getKey()) && m43557oBRSAaY(this.f46692EcrQTnpuWeUz, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f46693hKqkFVOX;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f46692EcrQTnpuWeUz;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f46693hKqkFVOX;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f46692EcrQTnpuWeUz;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f46691VOXoBRSAa.m43568puWeUzyhK();
        Object obj2 = this.f46692EcrQTnpuWeUz;
        this.f46692EcrQTnpuWeUz = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f46693hKqkFVOX);
        String strValueOf2 = String.valueOf(this.f46692EcrQTnpuWeUz);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Comparable m43558RSAaYb() {
        return this.f46693hKqkFVOX;
    }
}
