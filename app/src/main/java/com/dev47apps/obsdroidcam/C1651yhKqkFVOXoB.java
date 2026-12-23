package com.dev47apps.obsdroidcam;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᖦyᕎÅ㢉Ã㥥Ä㻸ïᢹÝ㙧hᛎô㾥KⷉÏᕺÂ㡹qㄢÍ㱍kⶁF㲄Vⳡç㻃O㨘ÕᦗØこXᕻÞᛂö㚞Ò㨷äṇo㕚B㯝í㭬üᧆÎ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1651yhKqkFVOXoB extends C0932mc {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final boolean f20921jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final zyhKqkFVOX f20922oBRSAaY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Provider f20923RSAaYb;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᖦyᕎÅ㢉Ã㥥Ä㻸ïᢹÝ㙧hᛎô㾥KⷉÏᕺÂ㡹qㄢÍ㱍kⶁF㲄Vⳡç㻃O㨘ÕᦗØこXᕻÞᛂö㚞Ò㨷äṇo㕚B㯝í㭬üᧆÎ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean m22769EcrQTnpuWeUzy() {
            return C1651yhKqkFVOXoB.f20921jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C1651yhKqkFVOXoB m22770zyhKqkFVOX() {
            AbstractC2384x95afd76d abstractC2384x95afd76d = null;
            if (m22769EcrQTnpuWeUzy()) {
                return new C1651yhKqkFVOXoB(abstractC2384x95afd76d);
            }
            return null;
        }

        public zyhKqkFVOX() {
        }
    }

    static {
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(null);
        f20922oBRSAaY = zyhkqkfvox;
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, zyhkqkfvox.getClass().getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f20921jtfZsNJMlC = z;
    }

    public /* synthetic */ C1651yhKqkFVOXoB(AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this();
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public X509TrustManager mo19743EcrQTnpuWeU() throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        N.m18273ixm(trustManagers);
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                if (trustManager != null) {
                    return (X509TrustManager) trustManager;
                }
                throw new NullPointerException("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
            }
        }
        String string = Arrays.toString(trustManagers);
        N.m18281oBRSAaY(string, "toString(this)");
        throw new IllegalStateException(N.m18266DjtfZs("Unexpected default trust managers: ", string).toString());
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public String mo19744puWeUzyhK(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        return super.mo19744puWeUzyhK(sSLSocket);
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public SSLContext mo19745zyhKq() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.f20923RSAaYb);
        N.m18281oBRSAaY(sSLContext, "getInstance(\"TLS\", provider)");
        return sSLContext;
    }

    @Override // com.dev47apps.obsdroidcam.C0932mc
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo19746oBRSAaY(SSLSocket sSLSocket, String str, List list) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        N.m18278jtfZsNJMlC(list, "protocols");
        super.mo19746oBRSAaY(sSLSocket, str, list);
    }

    public C1651yhKqkFVOXoB() {
        this.f20923RSAaYb = new BouncyCastleJsseProvider();
    }
}
