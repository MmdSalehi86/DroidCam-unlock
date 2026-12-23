package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.png.rRMJ.SqRlGGiSd;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0932mc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static volatile C0932mc f19535EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Logger f19536ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zyhKqkFVOX f19537zyhKqkFVOX;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.mc$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final List m20774EcrQTnpuWeUzy(List list) {
            N.m18278jtfZsNJMlC(list, "protocols");
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((EnumC0350Wd) obj) != EnumC0350Wd.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                arrayList2.add(((EnumC0350Wd) obj2).toString());
            }
            return arrayList2;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final C0932mc m20775RSAaYb() {
            C2347RSAaYbLdHgw.f23130zyhKqkFVOX.m25577EcrQTnpuWeUzy();
            C0932mc c0932mcM24475zyhKqkFVOX = C2024puWeUzyhKqkFVO.f22322oBRSAaY.m24475zyhKqkFVOX();
            if (c0932mcM24475zyhKqkFVOX != null) {
                return c0932mcM24475zyhKqkFVOX;
            }
            C0932mc c0932mcM25181zyhKqkFVOX = C2185ixm.f22817jtfZsNJMlC.m25181zyhKqkFVOX();
            N.m18273ixm(c0932mcM25181zyhKqkFVOX);
            return c0932mcM25181zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final boolean m20776fZsNJMl() {
            return N.m18265EcrQTnpuWeUzy("Conscrypt", Security.getProviders()[0].getName());
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean m20777lCixm() {
            return N.m18265EcrQTnpuWeUzy("BC", Security.getProviders()[0].getName());
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final byte[] m20778ixm(List list) {
            N.m18278jtfZsNJMlC(list, "protocols");
            oBRSAaYbLdH obrsaaybldh = new oBRSAaYbLdH();
            for (String str : m20774EcrQTnpuWeUzy(list)) {
                obrsaaybldh.writeByte(str.length());
                obrsaaybldh.writeUtf8(str);
            }
            return obrsaaybldh.readByteArray();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final boolean m20779puWeUzyhK() {
            return N.m18265EcrQTnpuWeUzy("Dalvik", System.getProperty("java.vm.name"));
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final boolean m20780YbLdHgwGPDjtfZsN() {
            return N.m18265EcrQTnpuWeUzy("OpenJSSE", Security.getProviders()[0].getName());
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final C0932mc m20781jtfZsNJMlC() {
            return m20779puWeUzyhK() ? m20775RSAaYb() : m20783oBRSAaY();
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final C0932mc m20782qkFVOXoBRSAaY() {
            return C0932mc.f19535EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final C0932mc m20783oBRSAaY() {
            C0484cb c0484cbM19748zyhKqkFVOX;
            C1651yhKqkFVOXoB c1651yhKqkFVOXoBM22770zyhKqkFVOX;
            KqkFVOX kqkFVOXM22817EcrQTnpuWeUzy;
            if (m20776fZsNJMl() && (kqkFVOXM22817EcrQTnpuWeUzy = KqkFVOX.f20968oBRSAaY.m22817EcrQTnpuWeUzy()) != null) {
                return kqkFVOXM22817EcrQTnpuWeUzy;
            }
            if (m20777lCixm() && (c1651yhKqkFVOXoBM22770zyhKqkFVOX = C1651yhKqkFVOXoB.f20922oBRSAaY.m22770zyhKqkFVOX()) != null) {
                return c1651yhKqkFVOXoBM22770zyhKqkFVOX;
            }
            if (m20780YbLdHgwGPDjtfZsN() && (c0484cbM19748zyhKqkFVOX = C0484cb.f18532oBRSAaY.m19748zyhKqkFVOX()) != null) {
                return c0484cbM19748zyhKqkFVOX;
            }
            C0867l0 c0867l0M20667zyhKqkFVOX = C0867l0.f19384RSAaYb.m20667zyhKqkFVOX();
            if (c0867l0M20667zyhKqkFVOX != null) {
                return c0867l0M20667zyhKqkFVOX;
            }
            C0932mc c0932mcM20446zyhKqkFVOX = C0734i0.f19160lCixm.m20446zyhKqkFVOX();
            return c0932mcM20446zyhKqkFVOX != null ? c0932mcM20446zyhKqkFVOX : new C0932mc();
        }

        public zyhKqkFVOX() {
        }
    }

    static {
        zyhKqkFVOX zyhkqkfvox = new zyhKqkFVOX(null);
        f19537zyhKqkFVOX = zyhkqkfvox;
        f19535EcrQTnpuWeUzy = zyhkqkfvox.m20781jtfZsNJMlC();
        f19536ixm = Logger.getLogger(C0333Ua.class.getName());
    }

    public String toString() {
        String simpleName = getClass().getSimpleName();
        N.m18281oBRSAaY(simpleName, "javaClass.simpleName");
        return simpleName;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo20445EcrQTnpuWeUzy(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public InterfaceC1213sn mo20764RSAaYb(X509TrustManager x509TrustManager) {
        N.m18278jtfZsNJMlC(x509TrustManager, "trustManager");
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        N.m18281oBRSAaY(acceptedIssuers, "trustManager.acceptedIssuers");
        return new C1573kFVOXoB((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean mo20765fZsNJMl(String str) {
        N.m18278jtfZsNJMlC(str, "hostname");
        return true;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public X509TrustManager mo19743EcrQTnpuWeU() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Object mo20766lCixm(String str) {
        N.m18278jtfZsNJMlC(str, "closer");
        if (f19536ixm.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public SSLSocketFactory mo20767RSAaYbLdHgwGP(X509TrustManager x509TrustManager) {
        N.m18278jtfZsNJMlC(x509TrustManager, "trustManager");
        try {
            SSLContext sSLContextMo19745zyhKq = mo19745zyhKq();
            sSLContextMo19745zyhKq.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextMo19745zyhKq.getSocketFactory();
            N.m18281oBRSAaY(socketFactory, "newSSLContext().apply {\n…ll)\n      }.socketFactory");
            return socketFactory;
        } catch (GeneralSecurityException e) {
            throw new AssertionError(N.m18266DjtfZs("No System TLS: ", e), e);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo20768qkFVOXoB(String str, Object obj) {
        N.m18278jtfZsNJMlC(str, "message");
        if (obj == null) {
            str = N.m18266DjtfZs(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        m20770YbLdHgwGPDjtfZsN(str, 5, (Throwable) obj);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public AbstractC2099XoBRSAaYbLdHgw mo20769ixm(X509TrustManager x509TrustManager) {
        N.m18278jtfZsNJMlC(x509TrustManager, "trustManager");
        return new bLdHgwGPDj(mo20764RSAaYb(x509TrustManager));
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public String mo19744puWeUzyhK(SSLSocket sSLSocket) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        return null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m20770YbLdHgwGPDjtfZsN(String str, int i, Throwable th) {
        N.m18278jtfZsNJMlC(str, "message");
        f19536ixm.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public SSLContext mo19745zyhKq() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        N.m18281oBRSAaY(sSLContext, "getInstance(\"TLS\")");
        return sSLContext;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo20771jtfZsNJMlC(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        N.m18278jtfZsNJMlC(socket, "socket");
        N.m18278jtfZsNJMlC(inetSocketAddress, "address");
        socket.connect(inetSocketAddress, i);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String m20772qkFVOXoBRSAaY() {
        return "OkHttp";
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo19746oBRSAaY(SSLSocket sSLSocket, String str, List list) {
        N.m18278jtfZsNJMlC(sSLSocket, "sslSocket");
        N.m18278jtfZsNJMlC(list, "protocols");
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static /* synthetic */ void m20762DjtfZs(C0932mc c0932mc, String str, int i, Throwable th, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException(SqRlGGiSd.rKLGnDRqFZSBj);
        }
        if ((i2 & 2) != 0) {
            i = 4;
        }
        if ((i2 & 4) != 0) {
            th = null;
        }
        c0932mc.m20770YbLdHgwGPDjtfZsN(str, i, th);
    }
}
