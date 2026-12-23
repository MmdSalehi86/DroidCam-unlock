package com.dev47apps.obsdroidcam;

import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0465c0 implements kFVOXo {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final InterfaceC2505RSAaYbLdHgwGPDjt f18503RSAaYb;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.c0$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public /* synthetic */ class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f18504zyhKqkFVOX;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            f18504zyhKqkFVOX = iArr;
        }
    }

    public C0465c0(InterfaceC2505RSAaYbLdHgwGPDjt interfaceC2505RSAaYbLdHgwGPDjt) {
        N.m18278jtfZsNJMlC(interfaceC2505RSAaYbLdHgwGPDjt, "defaultDns");
        this.f18503RSAaYb = interfaceC2505RSAaYbLdHgwGPDjt;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InetAddress m19735EcrQTnpuWeUzy(Proxy proxy, C2102zyhKqkFVOXoB c2102zyhKqkFVOXoB, InterfaceC2505RSAaYbLdHgwGPDjt interfaceC2505RSAaYbLdHgwGPDjt) {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : zyhKqkFVOX.f18504zyhKqkFVOX[type.ordinal()]) == 1) {
            return (InetAddress) AbstractC2183aYbLdHgw.m25162OXoBRSAa(interfaceC2505RSAaYbLdHgwGPDjt.lookup(c2102zyhKqkFVOXoB.m24738puWeUzyhK()));
        }
        SocketAddress socketAddressAddress = proxy.address();
        if (socketAddressAddress == null) {
            throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
        }
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        N.m18281oBRSAaY(address, "address() as InetSocketAddress).address");
        return address;
    }

    @Override // com.dev47apps.obsdroidcam.kFVOXo
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public C1250tf mo19736zyhKqkFVOX(C0338Uf c0338Uf, C0187Bf c0187Bf) {
        C1569RSAaYbLdHg c1569RSAaYbLdHgM19055zyhKqkFVOX;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        N.m18278jtfZsNJMlC(c0187Bf, "response");
        List<C1749EcrQTnpuWeUzy> listM17027oBRSAaY = c0187Bf.m17027oBRSAaY();
        C1250tf c1250tfM17029tfZsNJMlCixm = c0187Bf.m17029tfZsNJMlCixm();
        C2102zyhKqkFVOXoB c2102zyhKqkFVOXoBM21453DjtfZs = c1250tfM17029tfZsNJMlCixm.m21453DjtfZs();
        boolean z = c0187Bf.m17015lCixm() == 407;
        Proxy proxyM19052EcrQTnpuWeUzy = c0338Uf == null ? null : c0338Uf.m19052EcrQTnpuWeUzy();
        if (proxyM19052EcrQTnpuWeUzy == null) {
            proxyM19052EcrQTnpuWeUzy = Proxy.NO_PROXY;
        }
        for (C1749EcrQTnpuWeUzy c1749EcrQTnpuWeUzy : listM17027oBRSAaY) {
            if (Mk.m18205EcrQTnpuWeUz("Basic", c1749EcrQTnpuWeUzy.m23335ixm(), true)) {
                InterfaceC2505RSAaYbLdHgwGPDjt interfaceC2505RSAaYbLdHgwGPDjtM22313ixm = (c0338Uf == null || (c1569RSAaYbLdHgM19055zyhKqkFVOX = c0338Uf.m19055zyhKqkFVOX()) == null) ? null : c1569RSAaYbLdHgM19055zyhKqkFVOX.m22313ixm();
                if (interfaceC2505RSAaYbLdHgwGPDjtM22313ixm == null) {
                    interfaceC2505RSAaYbLdHgwGPDjtM22313ixm = this.f18503RSAaYb;
                }
                if (z) {
                    SocketAddress socketAddressAddress = proxyM19052EcrQTnpuWeUzy.address();
                    if (socketAddressAddress == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.net.InetSocketAddress");
                    }
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    String hostName = inetSocketAddress.getHostName();
                    N.m18281oBRSAaY(proxyM19052EcrQTnpuWeUzy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(hostName, m19735EcrQTnpuWeUzy(proxyM19052EcrQTnpuWeUzy, c2102zyhKqkFVOXoBM21453DjtfZs, interfaceC2505RSAaYbLdHgwGPDjtM22313ixm), inetSocketAddress.getPort(), c2102zyhKqkFVOXoBM21453DjtfZs.m24744zyhKqkFVOX(), c1749EcrQTnpuWeUzy.m23334EcrQTnpuWeUzy(), c1749EcrQTnpuWeUzy.m23335ixm(), c2102zyhKqkFVOXoBM21453DjtfZs.m24734DjtfZsNJMl(), Authenticator.RequestorType.PROXY);
                } else {
                    String strM24738puWeUzyhK = c2102zyhKqkFVOXoBM21453DjtfZs.m24738puWeUzyhK();
                    N.m18281oBRSAaY(proxyM19052EcrQTnpuWeUzy, "proxy");
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(strM24738puWeUzyhK, m19735EcrQTnpuWeUzy(proxyM19052EcrQTnpuWeUzy, c2102zyhKqkFVOXoBM21453DjtfZs, interfaceC2505RSAaYbLdHgwGPDjtM22313ixm), c2102zyhKqkFVOXoBM21453DjtfZs.m24736qkFVOXoB(), c2102zyhKqkFVOXoBM21453DjtfZs.m24744zyhKqkFVOX(), c1749EcrQTnpuWeUzy.m23334EcrQTnpuWeUzy(), c1749EcrQTnpuWeUzy.m23335ixm(), c2102zyhKqkFVOXoBM21453DjtfZs.m24734DjtfZsNJMl(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str = z ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    N.m18281oBRSAaY(userName, "auth.userName");
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    N.m18281oBRSAaY(password, "auth.password");
                    return c1250tfM17029tfZsNJMlCixm.m21456lCixm().m21476puWeUzyhK(str, C2341kFVOXoBRSA.m25562zyhKqkFVOX(userName, new String(password), c1749EcrQTnpuWeUzy.m23336zyhKqkFVOX())).m21464EcrQTnpuWeUzy();
                }
            }
        }
        return null;
    }

    public /* synthetic */ C0465c0(InterfaceC2505RSAaYbLdHgwGPDjt interfaceC2505RSAaYbLdHgwGPDjt, int i, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this((i & 1) != 0 ? InterfaceC2505RSAaYbLdHgwGPDjt.f23484EcrQTnpuWeUzy : interfaceC2505RSAaYbLdHgwGPDjt);
    }
}
