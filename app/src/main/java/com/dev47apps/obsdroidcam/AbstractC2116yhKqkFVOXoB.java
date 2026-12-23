package com.dev47apps.obsdroidcam;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㕂yဣÅ㪌ÃᩐÄሌïᬠÝ㘡hᑿô㜦KㆨÏょÂᴧqᲖÍ㛳kぁF㫰V㰻çᏘOᬏÕ㺎Ø㺋XᢶÞᶙö㙔Òゆä㩞oቝBὊí㺨ü, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2116yhKqkFVOXoB {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C0673gl f22583zyhKqkFVOX = new C0673gl("UNDEFINED");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C0673gl f22582EcrQTnpuWeUzy = new C0673gl("REUSABLE_CLAIMED");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final void m24872EcrQTnpuWeUzy(vIEcrQTn viecrqtn, Object obj) throws vIEcrQTnpuWeUz {
        if (!(viecrqtn instanceof C1975gwGPDjtfZsNJM)) {
            viecrqtn.resumeWith(obj);
            return;
        }
        C1975gwGPDjtfZsNJM c1975gwGPDjtfZsNJM = (C1975gwGPDjtfZsNJM) viecrqtn;
        Object objM25861EcrQTnpuWeUzy = AbstractC2469KqkFVOX.m25861EcrQTnpuWeUzy(obj);
        if (m24873RSAaYb(c1975gwGPDjtfZsNJM.f22109RSAaY, c1975gwGPDjtfZsNJM.getContext())) {
            c1975gwGPDjtfZsNJM.f22112jtfZsNJMlC = objM25861EcrQTnpuWeUzy;
            c1975gwGPDjtfZsNJM.f20662VOXoBRSAa = 1;
            m24874ixm(c1975gwGPDjtfZsNJM.f22109RSAaY, c1975gwGPDjtfZsNJM.getContext(), c1975gwGPDjtfZsNJM);
            return;
        }
        AbstractC1954hKqkFVOX abstractC1954hKqkFVOXM20803EcrQTnpuWeUzy = C0942mm.f19545zyhKqkFVOX.m20803EcrQTnpuWeUzy();
        if (abstractC1954hKqkFVOXM20803EcrQTnpuWeUzy.m24214yhKqkFVOX()) {
            c1975gwGPDjtfZsNJM.f22112jtfZsNJMlC = objM25861EcrQTnpuWeUzy;
            c1975gwGPDjtfZsNJM.f20662VOXoBRSAa = 1;
            abstractC1954hKqkFVOXM20803EcrQTnpuWeUzy.m24216HgwGPDjtf(c1975gwGPDjtfZsNJM);
            return;
        }
        abstractC1954hKqkFVOXM20803EcrQTnpuWeUzy.m24215yhKqkFVOXoB(true);
        try {
            InterfaceC0912m0 interfaceC0912m0 = (InterfaceC0912m0) c1975gwGPDjtfZsNJM.getContext().get(InterfaceC0912m0.f19512zyhKq);
            if (interfaceC0912m0 == null || interfaceC0912m0.mo20345ixm()) {
                vIEcrQTn viecrqtn2 = c1975gwGPDjtfZsNJM.f22111LdHgwGPDjtfZsNJM;
                Object obj2 = c1975gwGPDjtfZsNJM.f22110zyhKqkFVO;
                InterfaceC2263LdHgwGPDjt context = viecrqtn2.getContext();
                Object objM20718lCixm = AbstractC0897lm.m20718lCixm(context, obj2);
                Ao aoM25714qkFVOXoB = objM20718lCixm != AbstractC0897lm.f19489zyhKqkFVOX ? npuWeUzyhKqk.m25714qkFVOXoB(viecrqtn2, context, objM20718lCixm) : null;
                try {
                    c1975gwGPDjtfZsNJM.f22111LdHgwGPDjtfZsNJM.resumeWith(obj);
                    Ho ho = Ho.f16996zyhKqkFVOX;
                    if (aoM25714qkFVOXoB == null || aoM25714qkFVOXoB.m16963XoBRSAaYbLdH()) {
                        AbstractC0897lm.m20722jtfZsNJMlC(context, objM20718lCixm);
                    }
                } catch (Throwable th) {
                    if (aoM25714qkFVOXoB == null || aoM25714qkFVOXoB.m16963XoBRSAaYbLdH()) {
                        AbstractC0897lm.m20722jtfZsNJMlC(context, objM20718lCixm);
                    }
                    throw th;
                }
            } else {
                CancellationException cancellationExceptionMo20346EcrQTnpuWeUz = interfaceC0912m0.mo20346EcrQTnpuWeUz();
                c1975gwGPDjtfZsNJM.mo22323zyhKqkFVOX(objM25861EcrQTnpuWeUzy, cancellationExceptionMo20346EcrQTnpuWeUz);
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                c1975gwGPDjtfZsNJM.resumeWith(C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(cancellationExceptionMo20346EcrQTnpuWeUz)));
            }
            while (abstractC1954hKqkFVOXM20803EcrQTnpuWeUzy.m24220HgwGPDjtfZsNJMl()) {
            }
        } catch (Throwable th2) {
            try {
                c1975gwGPDjtfZsNJM.m22321fZsNJMl(th2);
            } finally {
                abstractC1954hKqkFVOXM20803EcrQTnpuWeUzy.m24217qkFVOXoB(true);
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final boolean m24873RSAaYb(AbstractC2035oBRSAaYbLdH abstractC2035oBRSAaYbLdH, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt) throws vIEcrQTnpuWeUz {
        try {
            return abstractC2035oBRSAaYbLdH.mo7141AaYbLdH(interfaceC2263LdHgwGPDjt);
        } catch (Throwable th) {
            throw new vIEcrQTnpuWeUz(th, abstractC2035oBRSAaYbLdH, interfaceC2263LdHgwGPDjt);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final void m24874ixm(AbstractC2035oBRSAaYbLdH abstractC2035oBRSAaYbLdH, InterfaceC2263LdHgwGPDjt interfaceC2263LdHgwGPDjt, Runnable runnable) throws vIEcrQTnpuWeUz {
        try {
            abstractC2035oBRSAaYbLdH.mo7140x30d4d93a(interfaceC2263LdHgwGPDjt, runnable);
        } catch (Throwable th) {
            throw new vIEcrQTnpuWeUz(th, abstractC2035oBRSAaYbLdH, interfaceC2263LdHgwGPDjt);
        }
    }
}
