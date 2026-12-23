package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᓘÙ㙆s㨪N㖫J㳳ÀᣚðᓧM㖥é㸕úᐺl㶜þ㒂ùᔢò㱝ÿ㯟Cᚋµㆆñ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1616sNJMlC implements InterfaceC1342vh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean f20858EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final InterfaceC1907DjtfZs f20859ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC1342vh f20860zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᓘÙ㙆s㨪N㖫J㳳ÀᣚðᓧM㖥é㸕úᐺl㶜þ㒂ùᔢò㱝ÿ㯟Cᚋµㆆñ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Iterator, K1 {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public Object f20861VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f20863EcrQTnpuWeUz = -1;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Iterator f20864hKqkFVOX;

        public zyhKqkFVOX() {
            this.f20864hKqkFVOX = C1616sNJMlC.this.f20860zyhKqkFVOX.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f20863EcrQTnpuWeUz == -1) {
                m22717EcrQTnpuWeUzy();
            }
            return this.f20863EcrQTnpuWeUz == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f20863EcrQTnpuWeUz == -1) {
                m22717EcrQTnpuWeUzy();
            }
            if (this.f20863EcrQTnpuWeUz == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f20861VOXoBRSAa;
            this.f20861VOXoBRSAa = null;
            this.f20863EcrQTnpuWeUz = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m22717EcrQTnpuWeUzy() {
            while (this.f20864hKqkFVOX.hasNext()) {
                Object next = this.f20864hKqkFVOX.next();
                if (((Boolean) C1616sNJMlC.this.f20859ixm.invoke(next)).booleanValue() == C1616sNJMlC.this.f20858EcrQTnpuWeUzy) {
                    this.f20861VOXoBRSAa = next;
                    this.f20863EcrQTnpuWeUz = 1;
                    return;
                }
            }
            this.f20863EcrQTnpuWeUz = 0;
        }
    }

    public C1616sNJMlC(InterfaceC1342vh interfaceC1342vh, boolean z, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(interfaceC1342vh, "sequence");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "predicate");
        this.f20860zyhKqkFVOX = interfaceC1342vh;
        this.f20858EcrQTnpuWeUzy = z;
        this.f20859ixm = interfaceC1907DjtfZs;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1342vh
    public Iterator iterator() {
        return new zyhKqkFVOX();
    }
}
