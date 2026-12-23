package com.dev47apps.obsdroidcam;

import java.io.Serializable;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.dl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0539dl {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.dl$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy implements InterfaceC0494cl {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public static final InterfaceC0494cl f18845VOXoBRSAa = new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.el
            @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
            public final Object get() {
                return AbstractC0539dl.EcrQTnpuWeUzy.m20069zyhKqkFVOX();
            }
        };

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public Object f18846EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public volatile InterfaceC0494cl f18847hKqkFVOX;

        public EcrQTnpuWeUzy(InterfaceC0494cl interfaceC0494cl) {
            this.f18847hKqkFVOX = (InterfaceC0494cl) AbstractC0342Vc.m19211fZsNJMl(interfaceC0494cl);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static /* synthetic */ Void m20069zyhKqkFVOX() {
            throw new IllegalStateException();
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
        public Object get() {
            InterfaceC0494cl interfaceC0494cl = this.f18847hKqkFVOX;
            InterfaceC0494cl interfaceC0494cl2 = f18845VOXoBRSAa;
            if (interfaceC0494cl != interfaceC0494cl2) {
                synchronized (this) {
                    try {
                        if (this.f18847hKqkFVOX != interfaceC0494cl2) {
                            Object obj = this.f18847hKqkFVOX.get();
                            this.f18846EcrQTnpuWeUz = obj;
                            this.f18847hKqkFVOX = interfaceC0494cl2;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return AbstractC0214Fa.m17449zyhKqkFVOX(this.f18846EcrQTnpuWeUz);
        }

        public String toString() {
            Object obj = this.f18847hKqkFVOX;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (obj == f18845VOXoBRSAa) {
                obj = "<supplier that returned " + this.f18846EcrQTnpuWeUz + ">";
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.dl$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm implements InterfaceC0494cl, Serializable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final Object f18848hKqkFVOX;

        public ixm(Object obj) {
            this.f18848hKqkFVOX = obj;
        }

        public boolean equals(Object obj) {
            if (obj instanceof ixm) {
                return AbstractC0254Ka.m17897zyhKqkFVOX(this.f18848hKqkFVOX, ((ixm) obj).f18848hKqkFVOX);
            }
            return false;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
        public Object get() {
            return this.f18848hKqkFVOX;
        }

        public int hashCode() {
            return AbstractC0254Ka.m17896EcrQTnpuWeUzy(this.f18848hKqkFVOX);
        }

        public String toString() {
            return "Suppliers.ofInstance(" + this.f18848hKqkFVOX + ")";
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.dl$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static class zyhKqkFVOX implements InterfaceC0494cl, Serializable {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public transient Object f18849VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public volatile transient boolean f18850EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final InterfaceC0494cl f18851hKqkFVOX;

        public zyhKqkFVOX(InterfaceC0494cl interfaceC0494cl) {
            this.f18851hKqkFVOX = (InterfaceC0494cl) AbstractC0342Vc.m19211fZsNJMl(interfaceC0494cl);
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
        public Object get() {
            if (!this.f18850EcrQTnpuWeUz) {
                synchronized (this) {
                    try {
                        if (!this.f18850EcrQTnpuWeUz) {
                            Object obj = this.f18851hKqkFVOX.get();
                            this.f18849VOXoBRSAa = obj;
                            this.f18850EcrQTnpuWeUz = true;
                            return obj;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            return AbstractC0214Fa.m17449zyhKqkFVOX(this.f18849VOXoBRSAa);
        }

        public String toString() {
            Object obj;
            StringBuilder sb = new StringBuilder();
            sb.append("Suppliers.memoize(");
            if (this.f18850EcrQTnpuWeUz) {
                obj = "<supplier that returned " + this.f18849VOXoBRSAa + ">";
            } else {
                obj = this.f18851hKqkFVOX;
            }
            sb.append(obj);
            sb.append(")");
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static InterfaceC0494cl m20067EcrQTnpuWeUzy(Object obj) {
        return new ixm(obj);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static InterfaceC0494cl m20068zyhKqkFVOX(InterfaceC0494cl interfaceC0494cl) {
        if ((interfaceC0494cl instanceof EcrQTnpuWeUzy) || (interfaceC0494cl instanceof zyhKqkFVOX)) {
            return interfaceC0494cl;
        }
        return interfaceC0494cl instanceof Serializable ? new zyhKqkFVOX(interfaceC0494cl) : new EcrQTnpuWeUzy(interfaceC0494cl);
    }
}
