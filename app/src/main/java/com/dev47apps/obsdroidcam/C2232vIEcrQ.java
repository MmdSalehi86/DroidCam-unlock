package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㟋Ö㯢ßᬳv㷑I〹ó㴽Ê㨢ÜᦖÆ㩜ªᲶºცEᙙcㇰr㬱îℐQ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2232vIEcrQ implements I {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f22968zyhKqkFVOX;

    public C2232vIEcrQ(boolean z) {
        this.f22968zyhKqkFVOX = z;
    }

    @Override // com.dev47apps.obsdroidcam.I
    public C0187Bf intercept(I.zyhKqkFVOX zyhkqkfvox) throws IOException {
        boolean z;
        C0187Bf.zyhKqkFVOX zyhkqkfvoxM23374EcrQTnpuWeU;
        N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        C0322Se c0322Se = (C0322Se) zyhkqkfvox;
        YbLdHgwGPDjtfZsNJMl ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC = c0322Se.m18805jtfZsNJMlC();
        N.m18273ixm(ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC);
        C1250tf c1250tfM18804puWeUzyhK = c0322Se.m18804puWeUzyhK();
        AbstractC1295uf abstractC1295ufM21459zyhKqkFVOX = c1250tfM18804puWeUzyhK.m21459zyhKqkFVOX();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23379ixm(c1250tfM18804puWeUzyhK);
        if (!C1986qkFVOXoB.m24387EcrQTnpuWeUzy(c1250tfM18804puWeUzyhK.m21458puWeUzyhK()) || abstractC1295ufM21459zyhKqkFVOX == null) {
            ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23384zyhKq();
            z = true;
            zyhkqkfvoxM23374EcrQTnpuWeU = null;
        } else {
            if (Mk.m18205EcrQTnpuWeUz("100-continue", c1250tfM18804puWeUzyhK.m21454RSAaYb("Expect"), true)) {
                ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23385jtfZsNJMlC();
                zyhkqkfvoxM23374EcrQTnpuWeU = ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23374EcrQTnpuWeU(true);
                ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23387OXoBRSAaYbL();
                z = false;
            } else {
                z = true;
                zyhkqkfvoxM23374EcrQTnpuWeU = null;
            }
            if (zyhkqkfvoxM23374EcrQTnpuWeU != null) {
                ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23384zyhKq();
                if (!ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23381puWeUzyhK().m18674xm()) {
                    ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23378qkFVOXoB();
                }
            } else if (abstractC1295ufM21459zyhKqkFVOX.isDuplex()) {
                ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23385jtfZsNJMlC();
                abstractC1295ufM21459zyhKqkFVOX.writeTo(AbstractC0340Va.m19199ixm(ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23380ixm(c1250tfM18804puWeUzyhK, true)));
            } else {
                InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOXM19199ixm = AbstractC0340Va.m19199ixm(ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23380ixm(c1250tfM18804puWeUzyhK, false));
                abstractC1295ufM21459zyhKqkFVOX.writeTo(interfaceC2087eUzyhKqkFVOXM19199ixm);
                interfaceC2087eUzyhKqkFVOXM19199ixm.close();
            }
        }
        if (abstractC1295ufM21459zyhKqkFVOX == null || !abstractC1295ufM21459zyhKqkFVOX.isDuplex()) {
            ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23389oBRSAaY();
        }
        if (zyhkqkfvoxM23374EcrQTnpuWeU == null) {
            zyhkqkfvoxM23374EcrQTnpuWeU = ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23374EcrQTnpuWeU(false);
            N.m18273ixm(zyhkqkfvoxM23374EcrQTnpuWeU);
            if (z) {
                ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23387OXoBRSAaYbL();
                z = false;
            }
        }
        C0187Bf c0187BfM17046ixm = zyhkqkfvoxM23374EcrQTnpuWeU.m17042DjtfZsNJMl(c1250tfM18804puWeUzyhK).m17034fZsNJMl(ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23381puWeUzyhK().m18676OXoBRSAaYbL()).m17045ixm(jCurrentTimeMillis).m17057OXoBRSAaYbL(System.currentTimeMillis()).m17046ixm();
        int iM17015lCixm = c0187BfM17046ixm.m17015lCixm();
        if (iM17015lCixm == 100) {
            C0187Bf.zyhKqkFVOX zyhkqkfvoxM23374EcrQTnpuWeU2 = ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23374EcrQTnpuWeU(false);
            N.m18273ixm(zyhkqkfvoxM23374EcrQTnpuWeU2);
            if (z) {
                ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23387OXoBRSAaYbL();
            }
            c0187BfM17046ixm = zyhkqkfvoxM23374EcrQTnpuWeU2.m17042DjtfZsNJMl(c1250tfM18804puWeUzyhK).m17034fZsNJMl(ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23381puWeUzyhK().m18676OXoBRSAaYbL()).m17045ixm(jCurrentTimeMillis).m17057OXoBRSAaYbL(System.currentTimeMillis()).m17046ixm();
            iM17015lCixm = c0187BfM17046ixm.m17015lCixm();
        }
        ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23388zyhKqkFVOX(c0187BfM17046ixm);
        C0187Bf c0187BfM17046ixm2 = (this.f22968zyhKqkFVOX && iM17015lCixm == 101) ? c0187BfM17046ixm.m17021YbLdHgwGPDjtfZsN().m17030EcrQTnpuWeUzy(Jp.f17128ixm).m17046ixm() : c0187BfM17046ixm.m17021YbLdHgwGPDjtfZsN().m17030EcrQTnpuWeUzy(ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23377RSAaYbLdHgwGP(c0187BfM17046ixm)).m17046ixm();
        if (Mk.m18205EcrQTnpuWeUz("close", c0187BfM17046ixm2.m17029tfZsNJMlCixm().m21454RSAaYb("Connection"), true) || Mk.m18205EcrQTnpuWeUz("close", C0187Bf.m17009RSAaY(c0187BfM17046ixm2, "Connection", null, 2, null), true)) {
            ybLdHgwGPDjtfZsNJMlM18805jtfZsNJMlC.m23378qkFVOXoB();
        }
        if (iM17015lCixm == 204 || iM17015lCixm == 205) {
            AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187BfM17046ixm2.m17025zyhKqkFVOX();
            if ((abstractC0195CfM17025zyhKqkFVOX == null ? -1L : abstractC0195CfM17025zyhKqkFVOX.contentLength()) > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append("HTTP ");
                sb.append(iM17015lCixm);
                sb.append(" had non-zero Content-Length: ");
                AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX2 = c0187BfM17046ixm2.m17025zyhKqkFVOX();
                sb.append(abstractC0195CfM17025zyhKqkFVOX2 != null ? Long.valueOf(abstractC0195CfM17025zyhKqkFVOX2.contentLength()) : null);
                throw new ProtocolException(sb.toString());
            }
        }
        return c0187BfM17046ixm2;
    }
}
