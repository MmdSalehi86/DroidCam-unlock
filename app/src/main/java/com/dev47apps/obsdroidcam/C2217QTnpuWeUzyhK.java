package com.dev47apps.obsdroidcam;

import androidx.emoji2.fD.IlwauBJaofeFM;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2217QTnpuWeUzyhK {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AbstractC2099XoBRSAaYbLdHgw f22939EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Set f22940zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f22938ixm = new EcrQTnpuWeUzy(null);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final C2217QTnpuWeUzyhK f22937RSAaYb = new zyhKqkFVOX().m25339zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {
        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final C0100 m25337EcrQTnpuWeUzy(X509Certificate x509Certificate) {
            N.m18278jtfZsNJMlC(x509Certificate, "<this>");
            C0100.zyhKqkFVOX zyhkqkfvox = C0100.f23351RSAaY;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            N.m18281oBRSAaY(encoded, "publicKey.encoded");
            return C0100.zyhKqkFVOX.m25768jtfZsNJMlC(zyhkqkfvox, encoded, 0, 0, 3, null).m25767hKqkFVOX();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final String m25338zyhKqkFVOX(Certificate certificate) {
            N.m18278jtfZsNJMlC(certificate, "certificate");
            if (certificate instanceof X509Certificate) {
                return N.m18266DjtfZs("sha256/", m25337EcrQTnpuWeUzy((X509Certificate) certificate).mo20788RSAaYb());
            }
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static final class ixm extends AbstractC1004o2 implements gwGPDjtfZ {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final /* synthetic */ String f22941VOXoBRSAa;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ List f22942EcrQTnpuWeUz;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ixm(List list, String str) {
            super(0);
            this.f22942EcrQTnpuWeUz = list;
            this.f22941VOXoBRSAa = str;
        }

        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final List invoke() {
            AbstractC2099XoBRSAaYbLdHgw abstractC2099XoBRSAaYbLdHgwM25333RSAaYb = C2217QTnpuWeUzyhK.this.m25333RSAaYb();
            List listMo22056zyhKqkFVOX = abstractC2099XoBRSAaYbLdHgwM25333RSAaYb == null ? null : abstractC2099XoBRSAaYbLdHgwM25333RSAaYb.mo22056zyhKqkFVOX(this.f22942EcrQTnpuWeUz, this.f22941VOXoBRSAa);
            if (listMo22056zyhKqkFVOX == null) {
                listMo22056zyhKqkFVOX = this.f22942EcrQTnpuWeUz;
            }
            ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(listMo22056zyhKqkFVOX, 10));
            Iterator it = listMo22056zyhKqkFVOX.iterator();
            while (it.hasNext()) {
                arrayList.add((X509Certificate) ((Certificate) it.next()));
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final List f22944zyhKqkFVOX = new ArrayList();

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final C2217QTnpuWeUzyhK m25339zyhKqkFVOX() {
            return new C2217QTnpuWeUzyhK(AbstractC2183aYbLdHgw.m25151AaYbLdH(this.f22944zyhKqkFVOX), null, 2, 0 == true ? 1 : 0);
        }
    }

    public C2217QTnpuWeUzyhK(Set set, AbstractC2099XoBRSAaYbLdHgw abstractC2099XoBRSAaYbLdHgw) {
        N.m18278jtfZsNJMlC(set, "pins");
        this.f22940zyhKqkFVOX = set;
        this.f22939EcrQTnpuWeUzy = abstractC2099XoBRSAaYbLdHgw;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C2217QTnpuWeUzyhK)) {
            return false;
        }
        C2217QTnpuWeUzyhK c2217QTnpuWeUzyhK = (C2217QTnpuWeUzyhK) obj;
        return N.m18265EcrQTnpuWeUzy(c2217QTnpuWeUzyhK.f22940zyhKqkFVOX, this.f22940zyhKqkFVOX) && N.m18265EcrQTnpuWeUzy(c2217QTnpuWeUzyhK.f22939EcrQTnpuWeUzy, this.f22939EcrQTnpuWeUzy);
    }

    public int hashCode() {
        int iHashCode = (1517 + this.f22940zyhKqkFVOX.hashCode()) * 41;
        AbstractC2099XoBRSAaYbLdHgw abstractC2099XoBRSAaYbLdHgw = this.f22939EcrQTnpuWeUzy;
        return iHashCode + (abstractC2099XoBRSAaYbLdHgw != null ? abstractC2099XoBRSAaYbLdHgw.hashCode() : 0);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m25332EcrQTnpuWeUzy(String str, gwGPDjtfZ gwgpdjtfz) throws SSLPeerUnverifiedException {
        N.m18278jtfZsNJMlC(str, "hostname");
        N.m18278jtfZsNJMlC(gwgpdjtfz, "cleanedPeerCertificatesFn");
        List listM25334ixm = m25334ixm(str);
        if (listM25334ixm.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) gwgpdjtfz.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it = listM25334ixm.iterator();
            if (it.hasNext()) {
                AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Certificate pinning failure!");
        sb.append("\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(f22938ixm.m25338zyhKqkFVOX(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        Iterator it2 = listM25334ixm.iterator();
        while (it2.hasNext()) {
            AbstractC2092ixm.m24710zyhKqkFVOX(it2.next());
            sb.append("\n    ");
            sb.append((Object) null);
        }
        String string = sb.toString();
        N.m18281oBRSAaY(string, "StringBuilder().apply(builderAction).toString()");
        throw new SSLPeerUnverifiedException(string);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final AbstractC2099XoBRSAaYbLdHgw m25333RSAaYb() {
        return this.f22939EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m25335zyhKqkFVOX(String str, List list) {
        N.m18278jtfZsNJMlC(str, "hostname");
        N.m18278jtfZsNJMlC(list, "peerCertificates");
        m25332EcrQTnpuWeUzy(str, new ixm(list, str));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final C2217QTnpuWeUzyhK m25336oBRSAaY(AbstractC2099XoBRSAaYbLdHgw abstractC2099XoBRSAaYbLdHgw) {
        N.m18278jtfZsNJMlC(abstractC2099XoBRSAaYbLdHgw, "certificateChainCleaner");
        return N.m18265EcrQTnpuWeUzy(this.f22939EcrQTnpuWeUzy, abstractC2099XoBRSAaYbLdHgw) ? this : new C2217QTnpuWeUzyhK(this.f22940zyhKqkFVOX, abstractC2099XoBRSAaYbLdHgw);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List m25334ixm(String str) {
        N.m18278jtfZsNJMlC(str, IlwauBJaofeFM.czAZhdrXSGLw);
        Set set = this.f22940zyhKqkFVOX;
        List listM24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return listM24801fZsNJMl;
        }
        AbstractC2092ixm.m24710zyhKqkFVOX(it.next());
        throw null;
    }

    public /* synthetic */ C2217QTnpuWeUzyhK(Set set, AbstractC2099XoBRSAaYbLdHgw abstractC2099XoBRSAaYbLdHgw, int i, AbstractC2384x95afd76d abstractC2384x95afd76d) {
        this(set, (i & 2) != 0 ? null : abstractC2099XoBRSAaYbLdHgw);
    }
}
