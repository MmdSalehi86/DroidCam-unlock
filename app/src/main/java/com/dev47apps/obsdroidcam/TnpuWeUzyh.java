package com.dev47apps.obsdroidcam;

import android.net.http.X509TrustManagerExtensions;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class TnpuWeUzyh extends AbstractC2099XoBRSAaYbLdHgw {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final zyhKqkFVOX f20453RSAaYb = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final X509TrustManager f20454EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final X509TrustManagerExtensions f20455ixm;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TnpuWeUzyh m22057zyhKqkFVOX(X509TrustManager x509TrustManager) {
            X509TrustManagerExtensions x509TrustManagerExtensions;
            N.m18278jtfZsNJMlC(x509TrustManager, "trustManager");
            try {
                x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
            } catch (IllegalArgumentException unused) {
                x509TrustManagerExtensions = null;
            }
            if (x509TrustManagerExtensions != null) {
                return new TnpuWeUzyh(x509TrustManager, x509TrustManagerExtensions);
            }
            return null;
        }

        public zyhKqkFVOX() {
        }
    }

    public TnpuWeUzyh(X509TrustManager x509TrustManager, X509TrustManagerExtensions x509TrustManagerExtensions) {
        N.m18278jtfZsNJMlC(x509TrustManager, "trustManager");
        N.m18278jtfZsNJMlC(x509TrustManagerExtensions, "x509TrustManagerExtensions");
        this.f20454EcrQTnpuWeUzy = x509TrustManager;
        this.f20455ixm = x509TrustManagerExtensions;
    }

    public boolean equals(Object obj) {
        return (obj instanceof TnpuWeUzyh) && ((TnpuWeUzyh) obj).f20454EcrQTnpuWeUzy == this.f20454EcrQTnpuWeUzy;
    }

    public int hashCode() {
        return System.identityHashCode(this.f20454EcrQTnpuWeUzy);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2099XoBRSAaYbLdHgw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public List mo22056zyhKqkFVOX(List list, String str) throws SSLPeerUnverifiedException {
        N.m18278jtfZsNJMlC(list, "chain");
        N.m18278jtfZsNJMlC(str, "hostname");
        Object[] array = list.toArray(new X509Certificate[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        try {
            List<X509Certificate> listCheckServerTrusted = this.f20455ixm.checkServerTrusted((X509Certificate[]) array, "RSA", str);
            N.m18281oBRSAaY(listCheckServerTrusted, "x509TrustManagerExtensio…ficates, \"RSA\", hostname)");
            return listCheckServerTrusted;
        } catch (CertificateException e) {
            SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e.getMessage());
            sSLPeerUnverifiedException.initCause(e);
            throw sSLPeerUnverifiedException;
        }
    }
}
