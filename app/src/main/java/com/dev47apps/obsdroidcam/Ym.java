package com.dev47apps.obsdroidcam;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class Ym implements InterfaceC1342vh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC1907DjtfZs f18226EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC1342vh f18227zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ym$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Iterator, K1 {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Iterator f18229hKqkFVOX;

        public zyhKqkFVOX() {
            this.f18229hKqkFVOX = Ym.this.f18227zyhKqkFVOX.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f18229hKqkFVOX.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            return Ym.this.f18226EcrQTnpuWeUzy.invoke(this.f18229hKqkFVOX.next());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public Ym(InterfaceC1342vh interfaceC1342vh, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "sequence");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "transformer");
        this.f18227zyhKqkFVOX = interfaceC1342vh;
        this.f18226EcrQTnpuWeUzy = interfaceC1907DjtfZs;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1342vh
    public Iterator iterator() {
        return new zyhKqkFVOX();
    }
}
