package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgvr extends zzgvd {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzgvt f41832VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f41833EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f41834hKqkFVOX;

    public zzgvr(zzgvt zzgvtVar, int i) {
        Objects.requireNonNull(zzgvtVar);
        this.f41832VOXoBRSAa = zzgvtVar;
        this.f41834hKqkFVOX = zzgvtVar.m37482DjtfZsNJMl(i);
        this.f41833EcrQTnpuWeUz = i;
    }

    @Override // com.google.android.gms.internal.ads.zzgvd, java.util.Map.Entry
    public final Object getKey() {
        return this.f41834hKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzgvd, java.util.Map.Entry
    public final Object getValue() {
        zzgvt zzgvtVar = this.f41832VOXoBRSAa;
        Map mapM37494jtfZsNJMlC = zzgvtVar.m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.get(this.f41834hKqkFVOX);
        }
        m37471zyhKqkFVOX();
        int i = this.f41833EcrQTnpuWeUz;
        if (i == -1) {
            return null;
        }
        return zzgvtVar.m37485ixm(i);
    }

    @Override // com.google.android.gms.internal.ads.zzgvd, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zzgvt zzgvtVar = this.f41832VOXoBRSAa;
        Map mapM37494jtfZsNJMlC = zzgvtVar.m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.put(this.f41834hKqkFVOX, obj);
        }
        m37471zyhKqkFVOX();
        int i = this.f41833EcrQTnpuWeUz;
        if (i == -1) {
            zzgvtVar.put(this.f41834hKqkFVOX, obj);
            return null;
        }
        Object objM37485ixm = zzgvtVar.m37485ixm(i);
        zzgvtVar.m37480lCixm(this.f41833EcrQTnpuWeUz, obj);
        return objM37485ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m37471zyhKqkFVOX() {
        int i = this.f41833EcrQTnpuWeUz;
        if (i != -1) {
            zzgvt zzgvtVar = this.f41832VOXoBRSAa;
            if (i < zzgvtVar.size() && Objects.equals(this.f41834hKqkFVOX, zzgvtVar.m37482DjtfZsNJMl(this.f41833EcrQTnpuWeUz))) {
                return;
            }
        }
        this.f41833EcrQTnpuWeUz = this.f41832VOXoBRSAa.m37484qkFVOXoB(this.f41834hKqkFVOX);
    }
}
