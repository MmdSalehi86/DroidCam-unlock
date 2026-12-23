package com.dev47apps.obsdroidcam;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Zc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC0370Zc {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Zc$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy implements InterfaceC0363Yc, Serializable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final List f18317hKqkFVOX;

        @Override // com.dev47apps.obsdroidcam.InterfaceC0363Yc
        public boolean apply(Object obj) {
            for (int i = 0; i < this.f18317hKqkFVOX.size(); i++) {
                if (!((InterfaceC0363Yc) this.f18317hKqkFVOX.get(i)).apply(obj)) {
                    return false;
                }
            }
            return true;
        }

        public boolean equals(Object obj) {
            if (obj instanceof EcrQTnpuWeUzy) {
                return this.f18317hKqkFVOX.equals(((EcrQTnpuWeUzy) obj).f18317hKqkFVOX);
            }
            return false;
        }

        public int hashCode() {
            return this.f18317hKqkFVOX.hashCode() + 306654252;
        }

        public String toString() {
            return AbstractC0370Zc.m19508RSAaYb("and", this.f18317hKqkFVOX);
        }

        public EcrQTnpuWeUzy(List list) {
            this.f18317hKqkFVOX = list;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static InterfaceC0363Yc m19507EcrQTnpuWeUzy(InterfaceC0363Yc interfaceC0363Yc, InterfaceC0363Yc interfaceC0363Yc2) {
        return new EcrQTnpuWeUzy(m19509ixm((InterfaceC0363Yc) AbstractC0342Vc.m19211fZsNJMl(interfaceC0363Yc), (InterfaceC0363Yc) AbstractC0342Vc.m19211fZsNJMl(interfaceC0363Yc2)));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static String m19508RSAaYb(String str, Iterable iterable) {
        StringBuilder sb = new StringBuilder("Predicates.");
        sb.append(str);
        sb.append('(');
        boolean z = true;
        for (Object obj : iterable) {
            if (!z) {
                sb.append(',');
            }
            sb.append(obj);
            z = false;
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static List m19509ixm(InterfaceC0363Yc interfaceC0363Yc, InterfaceC0363Yc interfaceC0363Yc2) {
        return Arrays.asList(interfaceC0363Yc, interfaceC0363Yc2);
    }
}
