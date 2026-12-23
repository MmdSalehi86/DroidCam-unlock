package com.google.android.gms.internal.play_billing;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzdy extends zzdz {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzeg f47049VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f47050EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f47051hKqkFVOX;

    public zzdy(zzeg zzegVar) {
        Objects.requireNonNull(zzegVar);
        this.f47049VOXoBRSAa = zzegVar;
        this.f47051hKqkFVOX = 0;
        this.f47050EcrQTnpuWeUz = zzegVar.mo44102qkFVOXoBRSAaY();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f47051hKqkFVOX < this.f47050EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.play_billing.zzeb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte mo44093zyhKqkFVOX() {
        int i = this.f47051hKqkFVOX;
        if (i >= this.f47050EcrQTnpuWeUz) {
            throw new NoSuchElementException();
        }
        this.f47051hKqkFVOX = i + 1;
        return this.f47049VOXoBRSAa.mo44097RSAaYb(i);
    }
}
