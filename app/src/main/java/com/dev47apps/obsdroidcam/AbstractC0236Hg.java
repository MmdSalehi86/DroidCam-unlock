package com.dev47apps.obsdroidcam;

import androidx.coordinatorlayout.vvWU.tyUi;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0236Hg {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final void m17634EcrQTnpuWeUzy(final C0212Eg c0212Eg, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) {
        if (((Number) interfaceC2263LdHgwGPDjt.fold(0, new InterfaceC1999vIEcrQ() { // from class: com.dev47apps.obsdroidcam.Gg
            @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
            public final Object invoke(Object obj, Object obj2) {
                return Integer.valueOf(AbstractC0236Hg.m17636ixm(c0212Eg, ((Integer) obj).intValue(), (InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy) obj2));
            }
        })).intValue() == c0212Eg.f16775VOXoBRSAa) {
            return;
        }
        throw new IllegalStateException((tyUi.GZedeUPthT + c0212Eg.f16777EcrQTnpuWeUz + ",\n\t\tbut emission happened in " + interfaceC2263LdHgwGPDjt + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final InterfaceC0912m0 m17635RSAaYb(InterfaceC0912m0 interfaceC0912m0, InterfaceC0912m0 interfaceC0912m1) {
        while (interfaceC0912m0 != null) {
            if (interfaceC0912m0 == interfaceC0912m1 || !(interfaceC0912m0 instanceof C0624fh)) {
                return interfaceC0912m0;
            }
            interfaceC0912m0 = ((C0624fh) interfaceC0912m0).m21828Cixm();
        }
        return null;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final int m17636ixm(C0212Eg c0212Eg, int i, InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        InterfaceC2263LdHgwGPDjt.ixm key = ecrQTnpuWeUzy.getKey();
        InterfaceC2263LdHgwGPDjt.EcrQTnpuWeUzy ecrQTnpuWeUzy2 = c0212Eg.f16777EcrQTnpuWeUz.get(key);
        if (key != InterfaceC0912m0.f19512zyhKq) {
            return ecrQTnpuWeUzy != ecrQTnpuWeUzy2 ? BRSAaYbLdHgw.MUTABLE_FLAG_MASK : i + 1;
        }
        InterfaceC0912m0 interfaceC0912m0 = (InterfaceC0912m0) ecrQTnpuWeUzy2;
        N.m18267RSAaYb(ecrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.coroutines.Job");
        InterfaceC0912m0 interfaceC0912m0M17635RSAaYb = m17635RSAaYb((InterfaceC0912m0) ecrQTnpuWeUzy, interfaceC0912m0);
        if (interfaceC0912m0M17635RSAaYb == interfaceC0912m0) {
            return interfaceC0912m0 == null ? i : i + 1;
        }
        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + interfaceC0912m0M17635RSAaYb + ", expected child of " + interfaceC0912m0 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
    }
}
