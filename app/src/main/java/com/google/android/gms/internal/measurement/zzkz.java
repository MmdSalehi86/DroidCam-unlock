package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzkz extends zzla {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzlg f46528VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f46529EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f46530hKqkFVOX;

    public zzkz(zzlg zzlgVar) {
        Objects.requireNonNull(zzlgVar);
        this.f46528VOXoBRSAa = zzlgVar;
        this.f46530hKqkFVOX = 0;
        this.f46529EcrQTnpuWeUz = zzlgVar.mo43262jtfZsNJMlC();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46530hKqkFVOX < this.f46529EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.measurement.zzlc
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte mo43259zyhKqkFVOX() {
        int i = this.f46530hKqkFVOX;
        if (i >= this.f46529EcrQTnpuWeUz) {
            throw new NoSuchElementException();
        }
        this.f46530hKqkFVOX = i + 1;
        return this.f46528VOXoBRSAa.mo43260RSAaYb(i);
    }
}
