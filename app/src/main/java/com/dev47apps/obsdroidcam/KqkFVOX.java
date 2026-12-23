package com.dev47apps.obsdroidcam;

import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.conscrypt.Conscrypt;
import org.conscrypt.ConscryptHostnameVerifier;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿK㪓ÏႴÂᾚqᚍÍዼkᗾFᔈVぎçნO㗔Õ㾅Ø㗜XㄱÞჿöႣÒ㾞ä, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class KqkFVOX extends C0932mc {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final boolean f20967jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zyhKqkFVOX f20968oBRSAaY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Provider f20969RSAaYb;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿK㪓ÏႴÂᾚqᚍÍዼkᗾFᔈVぎçნO㗔Õ㾅Ø㗜XㄱÞჿöႣÒ㾞ä$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy implements ConscryptHostnameVerifier {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final EcrQTnpuWeUzy f20970zyhKqkFVOX = new EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘿK㪓ÏႴÂᾚqᚍÍዼkᗾFᔈVぎçნO㗔Õ㾅Ø㗜XㄱÞჿöႣÒ㾞ä$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final KqkFVOX m22817EcrQTnpuWeUzy() {
            AbstractC2384x95afd76d abstractC2384x95afd76d = null;
            if (m22818ixm()) {
                return new KqkFVOX(abstractC2384x95afd76d);
            }
            return null;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean m22818ixm() {
            return KqkFVOX.f20967jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final boolean m22819zyhKqkFVOX(int i, int i2, int i3) {
            Conscrypt.Version version = Conscrypt.version();
            if (version.major() != i) {
                return version.major() > i;
            }
            if (version.minor() != i2) {
                return version.minor() > i2;
            }
            return version.patch() >= i3;
        }

        public zyhKqkFVOX() {
        }
    }

    static {
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(null);
        f20968oBRSAaY = zyhkqkfvox;
        boolean z = false;
        try {
            Class.forName("org.conscrypt.Conscrypt$Version", false, zyhkqkfvox.getClass().getClassLoader());
            if (Conscrypt.isAvailable() && zyhkqkfvox.m22819zyhKqkFVOX(2, 1, 0)) {
                z = true;
            }
        } catch (ClassNotFoundException | NoClassDefFoundError unused) {
        }
        f20967jtfZsNJMlC = z;
    }

    public /* synthetic */ KqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this();
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public X509TrustManager mo19743EcrQTnpuWeU() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        N.m18273ixm(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                if (trustManager == null) {
                    throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                }
                X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                Conscrypt.setHostnameVerifier(x509TrustManager, EcrQTnpuWeUzy.f20970zyhKqkFVOX);
                return x509TrustManager;
            }
        }
        String string = Arrays.toString(trustManagers);
        N.m18281oBRSAaY(string, "toString(this)");
        throw new IllegalStateException(N.m18266DjtfZs("Unexpected default trust managers: ", string).toString());
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public SSLSocketFactory mo20767RSAaYbLdHgwGP(X509TrustManager x509TrustManager) throws NoSuchAlgorithmException, KeyManagementException {
        N.m18278jtfZsNJMlC(x509TrustManager, "trustManager");
        SSLContext sSLContextMo19745zyhKq = mo19745zyhKq();
        sSLContextMo19745zyhKq.init(null, new TrustManager[]{x509TrustManager}, null);
        SSLSocketFactory socketFactory = sSLContextMo19745zyhKq.getSocketFactory();
        N.m18281oBRSAaY(socketFactory, "newSSLContext().apply {\n…null)\n    }.socketFactory");
        return socketFactory;
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public String mo19744puWeUzyhK(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        return Conscrypt.isConscrypt(sSLSocket) ? Conscrypt.getApplicationProtocol(sSLSocket) : super.mo19744puWeUzyhK(sSLSocket);
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public SSLContext mo19745zyhKq() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f20969RSAaYb);
        N.m18281oBRSAaY(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo19746oBRSAaY(SSLSocket sSLSocket, String str, List list) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        N.m18278jtfZsNJMlC(list, "protocols");
        if (!Conscrypt.isConscrypt(sSLSocket)) {
            super.mo19746oBRSAaY(sSLSocket, str, list);
            return;
        }
        Conscrypt.setUseSessionTickets(sSLSocket, true);
        Object[] array = C0932mc.f19537zyhKqkFVOX.m20774EcrQTnpuWeUzy(list).toArray(new String[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
    }

    public KqkFVOX() {
        Provider providerNewProvider = Conscrypt.newProvider();
        N.m18281oBRSAaY(providerNewProvider, "newProvider()");
        this.f20969RSAaYb = providerNewProvider;
    }
}
