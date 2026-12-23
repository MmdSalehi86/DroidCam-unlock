package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzake implements Comparable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final long f27070VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f27071EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final long f27072hKqkFVOX;

    public /* synthetic */ zzake(long j, long j2, long j3, byte[] bArr) {
        this.f27072hKqkFVOX = j;
        this.f27071EcrQTnpuWeUz = j2;
        this.f27070VOXoBRSAa = j3;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return Long.compare(this.f27072hKqkFVOX, ((zzake) obj).f27072hKqkFVOX);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzake)) {
            return false;
        }
        zzake zzakeVar = (zzake) obj;
        return this.f27072hKqkFVOX == zzakeVar.f27072hKqkFVOX && this.f27071EcrQTnpuWeUz == zzakeVar.f27071EcrQTnpuWeUz && this.f27070VOXoBRSAa == zzakeVar.f27070VOXoBRSAa;
    }

    public final int hashCode() {
        return Objects.hash(Long.valueOf(this.f27072hKqkFVOX), Long.valueOf(this.f27071EcrQTnpuWeUz), Long.valueOf(this.f27070VOXoBRSAa));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ long m29538RSAaYb() {
        return this.f27072hKqkFVOX;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ long m29539puWeUzyhK() {
        return this.f27070VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ long m29540oBRSAaY() {
        return this.f27071EcrQTnpuWeUz;
    }
}
