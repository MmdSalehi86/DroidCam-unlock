package com.dev47apps.obsdroidcam;

import java.lang.annotation.Annotation;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0176Ac {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final void m16943EcrQTnpuWeUzy(AbstractC0261Kh abstractC0261Kh) {
        N.m18278jtfZsNJMlC(abstractC0261Kh, "kind");
        if (abstractC0261Kh instanceof AbstractC0261Kh.EcrQTnpuWeUzy) {
            throw new IllegalStateException("Enums cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (abstractC0261Kh instanceof AbstractC0710hd) {
            throw new IllegalStateException("Primitives cannot be serialized polymorphically with 'type' parameter. You can use 'JsonBuilder.useArrayPolymorphism' instead");
        }
        if (abstractC0261Kh instanceof AbstractC1517zc) {
            throw new IllegalStateException("Actual serializer for polymorphic cannot be polymorphic itself");
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Object m16944RSAaYb(K0 k0, InterfaceC2287lCixm interfaceC2287lCixm) {
        AbstractC0823k1 abstractC0823k1M18392DjtfZs;
        N.m18278jtfZsNJMlC(k0, "<this>");
        N.m18278jtfZsNJMlC(interfaceC2287lCixm, "deserializer");
        if (!(interfaceC2287lCixm instanceof tfZsNJMlCixm) || k0.mo17854RSAaYb().m16917oBRSAaY().m17395YbLdHgwGPDjtfZsN()) {
            return interfaceC2287lCixm.deserialize(k0);
        }
        String strM16945ixm = m16945ixm(interfaceC2287lCixm.getDescriptor(), k0.mo17854RSAaYb());
        N0 n0Mo17855RSAaYbLdHgwGP = k0.mo17855RSAaYbLdHgwGP();
        InterfaceC0213Eh descriptor = interfaceC2287lCixm.getDescriptor();
        if (n0Mo17855RSAaYbLdHgwGP instanceof C0645g1) {
            C0645g1 c0645g1 = (C0645g1) n0Mo17855RSAaYbLdHgwGP;
            N0 n0 = (N0) c0645g1.get(strM16945ixm);
            String strMo19606ixm = (n0 == null || (abstractC0823k1M18392DjtfZs = P0.m18392DjtfZs(n0)) == null) ? null : abstractC0823k1M18392DjtfZs.mo19606ixm();
            InterfaceC2287lCixm interfaceC2287lCixmM22724ixm = ((tfZsNJMlCixm) interfaceC2287lCixm).m22724ixm(k0, strMo19606ixm);
            if (interfaceC2287lCixmM22724ixm != null) {
                return AbstractC1033on.m21105EcrQTnpuWeUzy(k0.mo17854RSAaYb(), strM16945ixm, c0645g1, interfaceC2287lCixmM22724ixm);
            }
            m16948oBRSAaY(strMo19606ixm, c0645g1);
            throw new C0691h2();
        }
        throw W0.m19260oBRSAaY(-1, "Expected " + AbstractC0399af.m19654EcrQTnpuWeUzy(C0645g1.class) + " as the serialized body of " + descriptor.mo17156zyhKqkFVOX() + ", but had " + AbstractC0399af.m19654EcrQTnpuWeUzy(n0Mo17855RSAaYbLdHgwGP.getClass()));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String m16945ixm(InterfaceC0213Eh interfaceC0213Eh, A0 a0) {
        N.m18278jtfZsNJMlC(interfaceC0213Eh, "<this>");
        N.m18278jtfZsNJMlC(a0, "json");
        for (Annotation annotation : interfaceC0213Eh.getAnnotations()) {
            if (annotation instanceof E0) {
                return ((E0) annotation).discriminator();
            }
        }
        return a0.m16917oBRSAaY().m17392ixm();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Void m16948oBRSAaY(String str, C0645g1 c0645g1) {
        String str2;
        N.m18278jtfZsNJMlC(c0645g1, "jsonTree");
        if (str == null) {
            str2 = "missing class discriminator ('null')";
        } else {
            str2 = "class discriminator '" + str + '\'';
        }
        throw W0.m19258jtfZsNJMlC(-1, "Polymorphic serializer was not found for " + str2, c0645g1.toString());
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final void m16947jtfZsNJMlC(InterfaceC0309Qh interfaceC0309Qh, InterfaceC0309Qh interfaceC0309Qh2, String str) {
    }
}
