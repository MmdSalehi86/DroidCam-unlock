package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzics extends zzict {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzida f43325VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f43326EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f43327hKqkFVOX;

    public zzics(zzida zzidaVar) {
        Objects.requireNonNull(zzidaVar);
        this.f43325VOXoBRSAa = zzidaVar;
        this.f43327hKqkFVOX = 0;
        this.f43326EcrQTnpuWeUz = zzidaVar.mo39329qkFVOXoB();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43327hKqkFVOX < this.f43326EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.ads.zzicv
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte mo39320zyhKqkFVOX() {
        int i = this.f43327hKqkFVOX;
        if (i >= this.f43326EcrQTnpuWeUz) {
            throw new NoSuchElementException();
        }
        this.f43327hKqkFVOX = i + 1;
        return this.f43325VOXoBRSAa.mo39321DjtfZs(i);
    }
}
