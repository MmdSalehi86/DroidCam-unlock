package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaf implements zzao {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean f46118hKqkFVOX;

    public zzaf(Boolean bool) {
        this.f46118hKqkFVOX = bool == null ? false : bool.booleanValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zzaf) && this.f46118hKqkFVOX == ((zzaf) obj).f46118hKqkFVOX;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.f46118hKqkFVOX).hashCode();
    }

    public final String toString() {
        return String.valueOf(this.f46118hKqkFVOX);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    public final String zzc() {
        return Boolean.toString(this.f46118hKqkFVOX);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final zzao mo42268DjtfZs(String str, zzg zzgVar, List list) {
        if ("toString".equals(str)) {
            return new zzas(Boolean.toString(this.f46118hKqkFVOX));
        }
        throw new IllegalArgumentException(String.format("%s.%s is not a function.", Boolean.toString(this.f46118hKqkFVOX), str));
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final Iterator mo42269RSAaYb() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final Boolean mo42278ixm() {
        return Boolean.valueOf(this.f46118hKqkFVOX);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final Double mo42284qkFVOXoBRSAaY() {
        return Double.valueOf(true != this.f46118hKqkFVOX ? 0.0d : 1.0d);
    }

    @Override // com.google.android.gms.internal.measurement.zzao
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final zzao mo42286zyhKqkFVOX() {
        return new zzaf(Boolean.valueOf(this.f46118hKqkFVOX));
    }
}
