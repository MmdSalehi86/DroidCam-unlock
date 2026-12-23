package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㚛ÉၹÚ㹹zⰖûᲄy㬺ÅᐕÃ㭦Ä㑧ïቢÝℤhᝊô㳱K㨶ÏᕧÂ㠟qᎩÍ㬕k㤬FᜐVⅣç㜹O㿕Õ㝣ØᒠX㺚ÞჴöᴂÒḅäታo㓺B, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2178zyhKqkFVOXoB implements I {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final InterfaceC1608Cixm f22803zyhKqkFVOX;

    public C2178zyhKqkFVOXoB(InterfaceC1608Cixm interfaceC1608Cixm) {
        N.m18278jtfZsNJMlC(interfaceC1608Cixm, "cookieJar");
        this.f22803zyhKqkFVOX = interfaceC1608Cixm;
    }

    @Override // com.dev47apps.obsdroidcam.I
    public C0187Bf intercept(I.zyhKqkFVOX zyhkqkfvox) throws IOException {
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX;
        N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        C1250tf c1250tfRequest = zyhkqkfvox.request();
        C1250tf.zyhKqkFVOX zyhkqkfvoxM21456lCixm = c1250tfRequest.m21456lCixm();
        AbstractC1295uf abstractC1295ufM21459zyhKqkFVOX = c1250tfRequest.m21459zyhKqkFVOX();
        if (abstractC1295ufM21459zyhKqkFVOX != null) {
            X7 x7ContentType = abstractC1295ufM21459zyhKqkFVOX.contentType();
            if (x7ContentType != null) {
                zyhkqkfvoxM21456lCixm.m21476puWeUzyhK("Content-Type", x7ContentType.toString());
            }
            long jContentLength = abstractC1295ufM21459zyhKqkFVOX.contentLength();
            if (jContentLength != -1) {
                zyhkqkfvoxM21456lCixm.m21476puWeUzyhK("Content-Length", String.valueOf(jContentLength));
                zyhkqkfvoxM21456lCixm.m21465DjtfZs("Transfer-Encoding");
            } else {
                zyhkqkfvoxM21456lCixm.m21476puWeUzyhK("Transfer-Encoding", "chunked");
                zyhkqkfvoxM21456lCixm.m21465DjtfZs("Content-Length");
            }
        }
        boolean z = false;
        if (c1250tfRequest.m21454RSAaYb("Host") == null) {
            zyhkqkfvoxM21456lCixm.m21476puWeUzyhK("Host", Jp.m17822YbLdHgwGPDjtfZsN(c1250tfRequest.m21453DjtfZs(), false, 1, null));
        }
        if (c1250tfRequest.m21454RSAaYb("Connection") == null) {
            zyhkqkfvoxM21456lCixm.m21476puWeUzyhK("Connection", "Keep-Alive");
        }
        if (c1250tfRequest.m21454RSAaYb("Accept-Encoding") == null && c1250tfRequest.m21454RSAaYb("Range") == null) {
            zyhkqkfvoxM21456lCixm.m21476puWeUzyhK("Accept-Encoding", "gzip");
            z = true;
        }
        List listMo22676EcrQTnpuWeUzy = this.f22803zyhKqkFVOX.mo22676EcrQTnpuWeUzy(c1250tfRequest.m21453DjtfZs());
        if (!listMo22676EcrQTnpuWeUzy.isEmpty()) {
            zyhkqkfvoxM21456lCixm.m21476puWeUzyhK("Cookie", m25121zyhKqkFVOX(listMo22676EcrQTnpuWeUzy));
        }
        if (c1250tfRequest.m21454RSAaYb("User-Agent") == null) {
            zyhkqkfvoxM21456lCixm.m21476puWeUzyhK("User-Agent", "okhttp/4.10.0");
        }
        C0187Bf c0187BfMo17650zyhKqkFVOX = zyhkqkfvox.mo17650zyhKqkFVOX(zyhkqkfvoxM21456lCixm.m21464EcrQTnpuWeUzy());
        AbstractC2521ixm.m25967jtfZsNJMlC(this.f22803zyhKqkFVOX, c1250tfRequest.m21453DjtfZs(), c0187BfMo17650zyhKqkFVOX.m17018ZsNJMlCixm());
        C0187Bf.zyhKqkFVOX zyhkqkfvoxM17042DjtfZsNJMl = c0187BfMo17650zyhKqkFVOX.m17021YbLdHgwGPDjtfZsN().m17042DjtfZsNJMl(c1250tfRequest);
        if (z && Mk.m18205EcrQTnpuWeUz("gzip", C0187Bf.m17009RSAaY(c0187BfMo17650zyhKqkFVOX, "Content-Encoding", null, 2, null), true) && AbstractC2521ixm.m25962EcrQTnpuWeUzy(c0187BfMo17650zyhKqkFVOX) && (abstractC0195CfM17025zyhKqkFVOX = c0187BfMo17650zyhKqkFVOX.m17025zyhKqkFVOX()) != null) {
            C2552wGPDjtfZsNJ c2552wGPDjtfZsNJ = new C2552wGPDjtfZsNJ(abstractC0195CfM17025zyhKqkFVOX.source());
            zyhkqkfvoxM17042DjtfZsNJMl.m17031DjtfZs(c0187BfMo17650zyhKqkFVOX.m17018ZsNJMlCixm().m25481jtfZsNJMlC().m25497qkFVOXoBRSAaY("Content-Encoding").m25497qkFVOXoBRSAaY("Content-Length").m25492RSAaYb());
            zyhkqkfvoxM17042DjtfZsNJMl.m17030EcrQTnpuWeUzy(new C0330Te(C0187Bf.m17009RSAaY(c0187BfMo17650zyhKqkFVOX, "Content-Type", null, 2, null), -1L, AbstractC0340Va.m19196RSAaYb(c2552wGPDjtfZsNJ)));
        }
        return zyhkqkfvoxM17042DjtfZsNJMl.m17046ixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String m25121zyhKqkFVOX(List list) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
            }
            C2073xd68f2968 c2073xd68f2968 = (C2073xd68f2968) obj;
            if (i > 0) {
                sb.append("; ");
            }
            sb.append(c2073xd68f2968.m24676lCixm());
            sb.append('=');
            sb.append(c2073xd68f2968.m24680zyhKq());
            i = i2;
        }
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
