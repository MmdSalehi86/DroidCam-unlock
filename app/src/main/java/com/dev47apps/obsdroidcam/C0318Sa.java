package com.dev47apps.obsdroidcam;

import java.security.cert.Certificate;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Sa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C0318Sa implements HostnameVerifier {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C0318Sa f17708zyhKqkFVOX = new C0318Sa();

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        N.m18278jtfZsNJMlC(str, "host");
        N.m18278jtfZsNJMlC(sSLSession, "session");
        if (!m18773RSAaYb(str)) {
            return false;
        }
        try {
            Certificate certificate = sSLSession.getPeerCertificates()[0];
            if (certificate != null) {
                return m18779oBRSAaY(str, (X509Certificate) certificate);
            }
            throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
        } catch (SSLException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m18772EcrQTnpuWeUzy(String str) {
        if (!m18773RSAaYb(str)) {
            return str;
        }
        Locale locale = Locale.US;
        N.m18281oBRSAaY(locale, "US");
        String lowerCase = str.toLowerCase(locale);
        N.m18281oBRSAaY(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return lowerCase;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m18773RSAaYb(String str) {
        return str.length() == ((int) AbstractC1440xp.m21914EcrQTnpuWeUzy(str, 0, 0, 3, null));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List m18774ixm(X509Certificate x509Certificate, int i) {
        Object obj;
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
            }
            ArrayList arrayList = new ArrayList();
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && N.m18265EcrQTnpuWeUzy(list.get(0), Integer.valueOf(i)) && (obj = list.get(1)) != null) {
                    arrayList.add((String) obj);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m18775puWeUzyhK(String str, X509Certificate x509Certificate) {
        String strM24619oBRSAaY = AbstractC2046lCixm.m24619oBRSAaY(str);
        List listM18774ixm = m18774ixm(x509Certificate, 7);
        if (AbstractC0361Ya.m19411zyhKqkFVOX(listM18774ixm) && listM18774ixm.isEmpty()) {
            return false;
        }
        Iterator it = listM18774ixm.iterator();
        while (it.hasNext()) {
            if (N.m18265EcrQTnpuWeUzy(strM24619oBRSAaY, AbstractC2046lCixm.m24619oBRSAaY((String) it.next()))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List m18776zyhKqkFVOX(X509Certificate x509Certificate) {
        N.m18278jtfZsNJMlC(x509Certificate, "certificate");
        return AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm(m18774ixm(x509Certificate, 7), m18774ixm(x509Certificate, 2));
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m18777jtfZsNJMlC(String str, String str2) {
        if (str != null && str.length() != 0 && !Mk.m18203OXoBRSAa(str, ".", false, 2, null) && !Mk.m18210hKqkFVOX(str, "..", false, 2, null) && str2 != null && str2.length() != 0 && !Mk.m18203OXoBRSAa(str2, ".", false, 2, null) && !Mk.m18210hKqkFVOX(str2, "..", false, 2, null)) {
            if (!Mk.m18210hKqkFVOX(str, ".", false, 2, null)) {
                str = N.m18266DjtfZs(str, ".");
            }
            String str3 = str;
            if (!Mk.m18210hKqkFVOX(str2, ".", false, 2, null)) {
                str2 = N.m18266DjtfZs(str2, ".");
            }
            String strM18772EcrQTnpuWeUzy = m18772EcrQTnpuWeUzy(str2);
            if (!Pk.m18505zyhKq(strM18772EcrQTnpuWeUzy, "*", false, 2, null)) {
                return N.m18265EcrQTnpuWeUzy(str3, strM18772EcrQTnpuWeUzy);
            }
            if (!Mk.m18203OXoBRSAa(strM18772EcrQTnpuWeUzy, "*.", false, 2, null) || Pk.m18519Cixm(strM18772EcrQTnpuWeUzy, '*', 1, false, 4, null) != -1 || str3.length() < strM18772EcrQTnpuWeUzy.length() || N.m18265EcrQTnpuWeUzy("*.", strM18772EcrQTnpuWeUzy)) {
                return false;
            }
            String strSubstring = strM18772EcrQTnpuWeUzy.substring(1);
            N.m18281oBRSAaY(strSubstring, "this as java.lang.String).substring(startIndex)");
            if (!Mk.m18210hKqkFVOX(str3, strSubstring, false, 2, null)) {
                return false;
            }
            int length = str3.length() - strSubstring.length();
            return length <= 0 || Pk.m18511kFVOXoBRSAaY(str3, '.', length + (-1), false, 4, null) == -1;
        }
        return false;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m18778qkFVOXoBRSAaY(String str, X509Certificate x509Certificate) {
        String strM18772EcrQTnpuWeUzy = m18772EcrQTnpuWeUzy(str);
        List listM18774ixm = m18774ixm(x509Certificate, 2);
        if (AbstractC0361Ya.m19411zyhKqkFVOX(listM18774ixm) && listM18774ixm.isEmpty()) {
            return false;
        }
        Iterator it = listM18774ixm.iterator();
        while (it.hasNext()) {
            if (f17708zyhKqkFVOX.m18777jtfZsNJMlC(strM18772EcrQTnpuWeUzy, (String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean m18779oBRSAaY(String str, X509Certificate x509Certificate) {
        N.m18278jtfZsNJMlC(str, "host");
        N.m18278jtfZsNJMlC(x509Certificate, "certificate");
        return Jp.m17807lCixm(str) ? m18775puWeUzyhK(str, x509Certificate) : m18778qkFVOXoBRSAaY(str, x509Certificate);
    }
}
