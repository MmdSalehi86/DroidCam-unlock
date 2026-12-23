package com.dev47apps.obsdroidcam;

import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Mf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0275Mf implements I {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final zyhKqkFVOX f17319EcrQTnpuWeUzy = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C0333Ua f17320zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Mf$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public zyhKqkFVOX() {
        }
    }

    public C0275Mf(C0333Ua c0333Ua) {
        N.m18278jtfZsNJMlC(c0333Ua, "client");
        this.f17320zyhKqkFVOX = c0333Ua;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final C1250tf m18185EcrQTnpuWeUzy(C0187Bf c0187Bf, YbLdHgwGPDjtfZsNJMl ybLdHgwGPDjtfZsNJMl) throws ProtocolException {
        C0306Qe c0306QeM23381puWeUzyhK;
        C0338Uf c0338UfM18666EcrQTnpuWeUz = (ybLdHgwGPDjtfZsNJMl == null || (c0306QeM23381puWeUzyhK = ybLdHgwGPDjtfZsNJMl.m23381puWeUzyhK()) == null) ? null : c0306QeM23381puWeUzyhK.m18666EcrQTnpuWeUz();
        int iM17015lCixm = c0187Bf.m17015lCixm();
        String strM21458puWeUzyhK = c0187Bf.m17029tfZsNJMlCixm().m21458puWeUzyhK();
        if (iM17015lCixm != 307 && iM17015lCixm != 308) {
            if (iM17015lCixm == 401) {
                return this.f17320zyhKqkFVOX.m18959RSAaYb().mo19736zyhKqkFVOX(c0338UfM18666EcrQTnpuWeUz, c0187Bf);
            }
            if (iM17015lCixm == 421) {
                AbstractC1295uf abstractC1295ufM21459zyhKqkFVOX = c0187Bf.m17029tfZsNJMlCixm().m21459zyhKqkFVOX();
                if ((abstractC1295ufM21459zyhKqkFVOX != null && abstractC1295ufM21459zyhKqkFVOX.isOneShot()) || ybLdHgwGPDjtfZsNJMl == null || !ybLdHgwGPDjtfZsNJMl.m23383YbLdHgwGPDjtfZsN()) {
                    return null;
                }
                ybLdHgwGPDjtfZsNJMl.m23381puWeUzyhK().m18672AaYbLdHgwGPDjtfZ();
                return c0187Bf.m17029tfZsNJMlCixm();
            }
            if (iM17015lCixm == 503) {
                C0187Bf c0187BfM17028Cixm = c0187Bf.m17028Cixm();
                if ((c0187BfM17028Cixm == null || c0187BfM17028Cixm.m17015lCixm() != 503) && m18189jtfZsNJMlC(c0187Bf, Integer.MAX_VALUE) == 0) {
                    return c0187Bf.m17029tfZsNJMlCixm();
                }
                return null;
            }
            if (iM17015lCixm == 407) {
                N.m18273ixm(c0338UfM18666EcrQTnpuWeUz);
                if (c0338UfM18666EcrQTnpuWeUz.m19052EcrQTnpuWeUzy().type() == Proxy.Type.HTTP) {
                    return this.f17320zyhKqkFVOX.m18976LdHgwGPDjtfZsNJM().mo19736zyhKqkFVOX(c0338UfM18666EcrQTnpuWeUz, c0187Bf);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iM17015lCixm == 408) {
                if (!this.f17320zyhKqkFVOX.m18958lCixm()) {
                    return null;
                }
                AbstractC1295uf abstractC1295ufM21459zyhKqkFVOX2 = c0187Bf.m17029tfZsNJMlCixm().m21459zyhKqkFVOX();
                if (abstractC1295ufM21459zyhKqkFVOX2 != null && abstractC1295ufM21459zyhKqkFVOX2.isOneShot()) {
                    return null;
                }
                C0187Bf c0187BfM17028Cixm2 = c0187Bf.m17028Cixm();
                if ((c0187BfM17028Cixm2 == null || c0187BfM17028Cixm2.m17015lCixm() != 408) && m18189jtfZsNJMlC(c0187Bf, 0) <= 0) {
                    return c0187Bf.m17029tfZsNJMlCixm();
                }
                return null;
            }
            switch (iM17015lCixm) {
                case 300:
                case MRAID_ERROR_VALUE:
                case INVALID_IFA_STATUS_VALUE:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        return m18188zyhKqkFVOX(c0187Bf, strM21458puWeUzyhK);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m18186RSAaYb(IOException iOException, C0298Pe c0298Pe, C1250tf c1250tf, boolean z) {
        if (this.f17320zyhKqkFVOX.m18958lCixm()) {
            return !(z && m18190oBRSAaY(iOException, c1250tf)) && m18187ixm(iOException, z) && c0298Pe.m18478hKqkFVOX();
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m18187ixm(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final C1250tf m18188zyhKqkFVOX(C0187Bf c0187Bf, String str) {
        String strM17009RSAaY;
        C2102zyhKqkFVOXoB c2102zyhKqkFVOXoBM24732EcrQTnpuWeU;
        if (!this.f17320zyhKqkFVOX.m18982OXoBRSAaYbL() || (strM17009RSAaY = C0187Bf.m17009RSAaY(c0187Bf, "Location", null, 2, null)) == null || (c2102zyhKqkFVOXoBM24732EcrQTnpuWeU = c0187Bf.m17029tfZsNJMlCixm().m21453DjtfZs().m24732EcrQTnpuWeU(strM17009RSAaY)) == null) {
            return null;
        }
        if (!N.m18265EcrQTnpuWeUzy(c2102zyhKqkFVOXoBM24732EcrQTnpuWeU.m24744zyhKqkFVOX(), c0187Bf.m17029tfZsNJMlCixm().m21453DjtfZs().m24744zyhKqkFVOX()) && !this.f17320zyhKqkFVOX.m18969DjtfZsNJMl()) {
            return null;
        }
        C1250tf.zyhKqkFVOX zyhkqkfvoxM21456lCixm = c0187Bf.m17029tfZsNJMlCixm().m21456lCixm();
        if (C1986qkFVOXoB.m24387EcrQTnpuWeUzy(str)) {
            int iM17015lCixm = c0187Bf.m17015lCixm();
            C1986qkFVOXoB c1986qkFVOXoB = C1986qkFVOXoB.f22132zyhKqkFVOX;
            boolean z = c1986qkFVOXoB.m24389RSAaYb(str) || iM17015lCixm == 308 || iM17015lCixm == 307;
            if (!c1986qkFVOXoB.m24390ixm(str) || iM17015lCixm == 308 || iM17015lCixm == 307) {
                zyhkqkfvoxM21456lCixm.m21467fZsNJMl(str, z ? c0187Bf.m17029tfZsNJMlCixm().m21459zyhKqkFVOX() : null);
            } else {
                zyhkqkfvoxM21456lCixm.m21467fZsNJMl("GET", null);
            }
            if (!z) {
                zyhkqkfvoxM21456lCixm.m21465DjtfZs("Transfer-Encoding");
                zyhkqkfvoxM21456lCixm.m21465DjtfZs("Content-Length");
                zyhkqkfvoxM21456lCixm.m21465DjtfZs("Content-Type");
            }
        }
        if (!Jp.m17803fZsNJMl(c0187Bf.m17029tfZsNJMlCixm().m21453DjtfZs(), c2102zyhKqkFVOXoBM24732EcrQTnpuWeU)) {
            zyhkqkfvoxM21456lCixm.m21465DjtfZs("Authorization");
        }
        return zyhkqkfvoxM21456lCixm.m21474ixm(c2102zyhKqkFVOXoBM24732EcrQTnpuWeU).m21464EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m18189jtfZsNJMlC(C0187Bf c0187Bf, int i) {
        String strM17009RSAaY = C0187Bf.m17009RSAaY(c0187Bf, "Retry-After", null, 2, null);
        if (strM17009RSAaY == null) {
            return i;
        }
        if (!new C0488cf("\\d+").m19754EcrQTnpuWeUzy(strM17009RSAaY)) {
            return Integer.MAX_VALUE;
        }
        Integer numValueOf = Integer.valueOf(strM17009RSAaY);
        N.m18281oBRSAaY(numValueOf, "valueOf(header)");
        return numValueOf.intValue();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m18190oBRSAaY(IOException iOException, C1250tf c1250tf) {
        AbstractC1295uf abstractC1295ufM21459zyhKqkFVOX = c1250tf.m21459zyhKqkFVOX();
        return (abstractC1295ufM21459zyhKqkFVOX != null && abstractC1295ufM21459zyhKqkFVOX.isOneShot()) || (iOException instanceof FileNotFoundException);
    }

    @Override // com.dev47apps.obsdroidcam.I
    public C0187Bf intercept(I.zyhKqkFVOX zyhkqkfvox) {
        C0187Bf c0187BfMo17650zyhKqkFVOX;
        N.m18278jtfZsNJMlC(zyhkqkfvox, "chain");
        C0322Se c0322Se = (C0322Se) zyhkqkfvox;
        C1250tf c1250tfM18804puWeUzyhK = c0322Se.m18804puWeUzyhK();
        C0298Pe c0298PeM18801RSAaYb = c0322Se.m18801RSAaYb();
        List listM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        int i = 0;
        C0187Bf c0187Bf = null;
        while (true) {
            boolean z = true;
            while (true) {
                c0298PeM18801RSAaYb.m18457lCixm(c1250tfM18804puWeUzyhK, z);
                try {
                    if (c0298PeM18801RSAaYb.isCanceled()) {
                        throw new IOException(UnvuQm.iGjaU);
                    }
                    try {
                        c0187BfMo17650zyhKqkFVOX = c0322Se.mo17650zyhKqkFVOX(c1250tfM18804puWeUzyhK);
                    } catch (C0352Wf e) {
                        if (!m18186RSAaYb(e.m19284ixm(), c0298PeM18801RSAaYb, c1250tfM18804puWeUzyhK, false)) {
                            throw Jp.m17830YbLdHgwG(e.m19283EcrQTnpuWeUzy(), listM24801fZsNJMl);
                        }
                        listM24801fZsNJMl = AbstractC2183aYbLdHgw.m25167YbLdHgwG(listM24801fZsNJMl, e.m19283EcrQTnpuWeUzy());
                        c0298PeM18801RSAaYb.m18454DjtfZs(true);
                        z = false;
                    } catch (IOException e2) {
                        if (!m18186RSAaYb(e2, c0298PeM18801RSAaYb, c1250tfM18804puWeUzyhK, !(e2 instanceof C1761oBRSAaYbLdHgw))) {
                            throw Jp.m17830YbLdHgwG(e2, listM24801fZsNJMl);
                        }
                        listM24801fZsNJMl = AbstractC2183aYbLdHgw.m25167YbLdHgwG(listM24801fZsNJMl, e2);
                        c0298PeM18801RSAaYb.m18454DjtfZs(true);
                        z = false;
                    }
                    c0298PeM18801RSAaYb.m18454DjtfZs(true);
                    z = false;
                } catch (Throwable th) {
                    c0298PeM18801RSAaYb.m18454DjtfZs(true);
                    throw th;
                }
            }
            if (c0187Bf != null) {
                c0187BfMo17650zyhKqkFVOX = c0187BfMo17650zyhKqkFVOX.m17021YbLdHgwGPDjtfZsN().m17035EcrQTnpuWeU(c0187Bf.m17021YbLdHgwGPDjtfZsN().m17030EcrQTnpuWeUzy(null).m17046ixm()).m17046ixm();
            }
            c0187Bf = c0187BfMo17650zyhKqkFVOX;
            YbLdHgwGPDjtfZsNJMl ybLdHgwGPDjtfZsNJMlM18476zyhKqkFVOX = c0298PeM18801RSAaYb.m18476zyhKqkFVOX();
            C1250tf c1250tfM18185EcrQTnpuWeUzy = m18185EcrQTnpuWeUzy(c0187Bf, ybLdHgwGPDjtfZsNJMlM18476zyhKqkFVOX);
            if (c1250tfM18185EcrQTnpuWeUzy == null) {
                if (ybLdHgwGPDjtfZsNJMlM18476zyhKqkFVOX != null && ybLdHgwGPDjtfZsNJMlM18476zyhKqkFVOX.m23371DjtfZs()) {
                    c0298PeM18801RSAaYb.m18469LdHgwGPDjtfZsNJM();
                }
                c0298PeM18801RSAaYb.m18454DjtfZs(false);
                return c0187Bf;
            }
            AbstractC1295uf abstractC1295ufM21459zyhKqkFVOX = c1250tfM18185EcrQTnpuWeUzy.m21459zyhKqkFVOX();
            if (abstractC1295ufM21459zyhKqkFVOX != null && abstractC1295ufM21459zyhKqkFVOX.isOneShot()) {
                c0298PeM18801RSAaYb.m18454DjtfZs(false);
                return c0187Bf;
            }
            AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187Bf.m17025zyhKqkFVOX();
            if (abstractC0195CfM17025zyhKqkFVOX != null) {
                Jp.m17824qkFVOXoB(abstractC0195CfM17025zyhKqkFVOX);
            }
            i++;
            if (i > 20) {
                throw new ProtocolException(N.m18266DjtfZs("Too many follow-up requests: ", Integer.valueOf(i)));
            }
            c0298PeM18801RSAaYb.m18454DjtfZs(true);
            c1250tfM18804puWeUzyhK = c1250tfM18185EcrQTnpuWeUzy;
        }
    }
}
