package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzigk implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzign f43559VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f43560EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Comparable f43561hKqkFVOX;

    public zzigk(zzign zzignVar, Comparable comparable, Object obj) {
        Objects.requireNonNull(zzignVar);
        this.f43559VOXoBRSAa = zzignVar;
        this.f43561hKqkFVOX = comparable;
        this.f43560EcrQTnpuWeUz = obj;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean m39799oBRSAaY(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f43561hKqkFVOX.compareTo(((zzigk) obj).f43561hKqkFVOX);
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
        return m39799oBRSAaY(this.f43561hKqkFVOX, entry.getKey()) && m39799oBRSAaY(this.f43560EcrQTnpuWeUz, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f43561hKqkFVOX;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f43560EcrQTnpuWeUz;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f43561hKqkFVOX;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f43560EcrQTnpuWeUz;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f43559VOXoBRSAa.m39810puWeUzyhK();
        Object obj2 = this.f43560EcrQTnpuWeUz;
        this.f43560EcrQTnpuWeUz = obj;
        return obj2;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f43561hKqkFVOX);
        String strValueOf2 = String.valueOf(this.f43560EcrQTnpuWeUz);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 1 + strValueOf2.length());
        sb.append(strValueOf);
        sb.append("=");
        sb.append(strValueOf2);
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Comparable m39800RSAaYb() {
        return this.f43561hKqkFVOX;
    }
}
