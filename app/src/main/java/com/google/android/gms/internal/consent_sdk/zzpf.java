package com.google.android.gms.internal.consent_sdk;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzpf extends zzpg {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzpm f45751VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f45752EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f45753hKqkFVOX;

    public zzpf(zzpm zzpmVar) {
        Objects.requireNonNull(zzpmVar);
        this.f45751VOXoBRSAa = zzpmVar;
        this.f45753hKqkFVOX = 0;
        this.f45752EcrQTnpuWeUz = zzpmVar.mo41810jtfZsNJMlC();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f45753hKqkFVOX < this.f45752EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte mo41806zyhKqkFVOX() {
        int i = this.f45753hKqkFVOX;
        if (i >= this.f45752EcrQTnpuWeUz) {
            throw new NoSuchElementException();
        }
        this.f45753hKqkFVOX = i + 1;
        return this.f45751VOXoBRSAa.mo41807RSAaYb(i);
    }
}
