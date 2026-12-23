package com.dev47apps.obsdroidcam;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ቿéⅷú㞣lᛢþᛥùℷò㬯ÿᲟC㢮µ㥠ñ㧦åᵊiᚄxんmῴËᏻëᶤᯈℯↄ㳄ᕟᒸᜨ㮛ᢁ㤾ⵏ㐛ᖅ㷴㬨ᙛ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1572lCixm implements InterfaceC1342vh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC1907DjtfZs f20680EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final gwGPDjtfZ f20681zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ቿéⅷú㞣lᛢþᛥùℷò㬯ÿᲟC㢮µ㥠ñ㧦åᵊiᚄxんmῴËᏻëᶤᯈℯↄ㳄ᕟᒸᜨ㮛ᢁ㤾ⵏ㐛ᖅ㷴㬨ᙛ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements Iterator, K1 {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f20683EcrQTnpuWeUz = -2;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Object f20684hKqkFVOX;

        public zyhKqkFVOX() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        private final void m22338EcrQTnpuWeUzy() {
            Object objInvoke;
            if (this.f20683EcrQTnpuWeUz == -2) {
                objInvoke = C1572lCixm.this.f20681zyhKqkFVOX.invoke();
            } else {
                InterfaceC1907DjtfZs interfaceC1907DjtfZs = C1572lCixm.this.f20680EcrQTnpuWeUzy;
                Object obj = this.f20684hKqkFVOX;
                N.m18273ixm(obj);
                objInvoke = interfaceC1907DjtfZs.invoke(obj);
            }
            this.f20684hKqkFVOX = objInvoke;
            this.f20683EcrQTnpuWeUz = objInvoke == null ? 0 : 1;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f20683EcrQTnpuWeUz < 0) {
                m22338EcrQTnpuWeUzy();
            }
            return this.f20683EcrQTnpuWeUz == 1;
        }

        @Override // java.util.Iterator
        public Object next() {
            if (this.f20683EcrQTnpuWeUz < 0) {
                m22338EcrQTnpuWeUzy();
            }
            if (this.f20683EcrQTnpuWeUz == 0) {
                throw new NoSuchElementException();
            }
            Object obj = this.f20684hKqkFVOX;
            N.m18267RSAaYb(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f20683EcrQTnpuWeUz = -1;
            return obj;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C1572lCixm(gwGPDjtfZ gwgpdjtfz, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(gwgpdjtfz, "getInitialValue");
        N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "getNextValue");
        this.f20681zyhKqkFVOX = gwgpdjtfz;
        this.f20680EcrQTnpuWeUzy = interfaceC1907DjtfZs;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1342vh
    public Iterator iterator() {
        return new zyhKqkFVOX();
    }
}
