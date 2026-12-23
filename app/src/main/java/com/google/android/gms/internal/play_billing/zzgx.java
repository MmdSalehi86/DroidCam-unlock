package com.google.android.gms.internal.play_billing;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgx implements Map.Entry, Comparable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzhb f47210VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Object f47211EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Comparable f47212hKqkFVOX;

    public zzgx(zzhb zzhbVar, Comparable comparable, Object obj) {
        Objects.requireNonNull(zzhbVar);
        this.f47210VOXoBRSAa = zzhbVar;
        this.f47212hKqkFVOX = comparable;
        this.f47211EcrQTnpuWeUz = obj;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final boolean m44375oBRSAaY(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return this.f47212hKqkFVOX.compareTo(((zzgx) obj).f47212hKqkFVOX);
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
        return m44375oBRSAaY(this.f47212hKqkFVOX, entry.getKey()) && m44375oBRSAaY(this.f47211EcrQTnpuWeUz, entry.getValue());
    }

    @Override // java.util.Map.Entry
    public final /* synthetic */ Object getKey() {
        return this.f47212hKqkFVOX;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f47211EcrQTnpuWeUz;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Comparable comparable = this.f47212hKqkFVOX;
        int iHashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.f47211EcrQTnpuWeUz;
        return iHashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.f47210VOXoBRSAa.m44385EcrQTnpuWeU();
        Object obj2 = this.f47211EcrQTnpuWeUz;
        this.f47211EcrQTnpuWeUz = obj;
        return obj2;
    }

    public final String toString() {
        return String.valueOf(this.f47212hKqkFVOX) + "=" + String.valueOf(this.f47211EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Comparable m44376RSAaYb() {
        return this.f47212hKqkFVOX;
    }
}
