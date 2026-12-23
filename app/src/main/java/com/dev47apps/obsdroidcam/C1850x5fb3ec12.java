package com.dev47apps.obsdroidcam;

import java.util.Iterator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ḱØ㠡XᱤÞᑢö㛱Òㆋä㑁oⅴBጴíᠭüᎈÎᚁÔㅞýᨬR㬠S㳥AᗰÑ㑍a㗿êᯚãᇞæ㻢YὶÐᱨb㩍Ó㞎Lⱼd㴀H㗾ìᦏgᅀwⵓáㅸG㬟P, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1850x5fb3ec12 implements InterfaceC1342vh, InterfaceC1628EcrQTnpuWeUzy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f21688EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC1342vh f21689zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ḱØ㠡XᱤÞᑢö㛱Òㆋä㑁oⅴBጴíᠭüᎈÎᚁÔㅞýᨬR㬠S㳥AᗰÑ㑍a㗿êᯚãᇞæ㻢YὶÐᱨb㩍Ó㞎Lⱼd㴀H㗾ìᦏgᅀwⵓáㅸG㬟P$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Iterator, K1 {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f21690EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Iterator f21691hKqkFVOX;

        public zyhKqkFVOX(C1850x5fb3ec12 c1850x5fb3ec12) {
            this.f21691hKqkFVOX = c1850x5fb3ec12.f21689zyhKqkFVOX.iterator();
            this.f21690EcrQTnpuWeUz = c1850x5fb3ec12.f21688EcrQTnpuWeUzy;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            m23796EcrQTnpuWeUzy();
            return this.f21691hKqkFVOX.hasNext();
        }

        @Override // java.util.Iterator
        public Object next() {
            m23796EcrQTnpuWeUzy();
            return this.f21691hKqkFVOX.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m23796EcrQTnpuWeUzy() {
            while (this.f21690EcrQTnpuWeUz > 0 && this.f21691hKqkFVOX.hasNext()) {
                this.f21691hKqkFVOX.next();
                this.f21690EcrQTnpuWeUz--;
            }
        }
    }

    public C1850x5fb3ec12(InterfaceC1342vh interfaceC1342vh, int i) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "sequence");
        this.f21689zyhKqkFVOX = interfaceC1342vh;
        this.f21688EcrQTnpuWeUzy = i;
        if (i >= 0) {
            return;
        }
        throw new IllegalArgumentException(("count must be non-negative, but was " + i + '.').toString());
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1342vh
    public Iterator iterator() {
        return new zyhKqkFVOX(this);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1628EcrQTnpuWeUzy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public InterfaceC1342vh mo22720zyhKqkFVOX(int i) {
        int i2 = this.f21688EcrQTnpuWeUzy + i;
        return i2 < 0 ? new C1850x5fb3ec12(this, i) : new C1850x5fb3ec12(this.f21689zyhKqkFVOX, i2);
    }
}
