package com.dev47apps.obsdroidcam;

import java.security.GeneralSecurityException;
import java.security.cert.X509Certificate;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᕄbᣤÓ㥶Lᣒd㷓Hᛗìᕖg㰦w㬤áᴓG㓤PᬬDჽj, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public final class bLdHgwGPDj extends AbstractC2099XoBRSAaYbLdHgw {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zyhKqkFVOX f20894ixm = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final InterfaceC1213sn f20895EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᕄbᣤÓ㥶Lᣒd㷓Hᛗìᕖg㰦w㬤áᴓG㓤PᬬDჽj$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        public zyhKqkFVOX() {
        }
    }

    public bLdHgwGPDj(InterfaceC1213sn interfaceC1213sn) {
        N.m18278jtfZsNJMlC(interfaceC1213sn, "trustRootIndex");
        this.f20895EcrQTnpuWeUzy = interfaceC1213sn;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return (obj instanceof bLdHgwGPDj) && N.m18265EcrQTnpuWeUzy(((bLdHgwGPDj) obj).f20895EcrQTnpuWeUzy, this.f20895EcrQTnpuWeUzy);
    }

    public int hashCode() {
        return this.f20895EcrQTnpuWeUzy.hashCode();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m22747EcrQTnpuWeUzy(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        if (!N.m18265EcrQTnpuWeUzy(x509Certificate.getIssuerDN(), x509Certificate2.getSubjectDN())) {
            return false;
        }
        try {
            x509Certificate.verify(x509Certificate2.getPublicKey());
            return true;
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC2099XoBRSAaYbLdHgw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public List mo22056zyhKqkFVOX(List list, String str) throws SSLPeerUnverifiedException {
        X509Certificate x509Certificate;
        N.m18278jtfZsNJMlC(list, "chain");
        N.m18278jtfZsNJMlC(str, "hostname");
        ArrayDeque arrayDeque = new ArrayDeque(list);
        ArrayList arrayList = new ArrayList();
        Object objRemoveFirst = arrayDeque.removeFirst();
        N.m18281oBRSAaY(objRemoveFirst, "queue.removeFirst()");
        arrayList.add(objRemoveFirst);
        int i = 0;
        boolean z = false;
        while (i < 9) {
            i++;
            X509Certificate x509Certificate2 = (X509Certificate) arrayList.get(arrayList.size() - 1);
            X509Certificate x509CertificateFindByIssuerAndSignature = this.f20895EcrQTnpuWeUzy.findByIssuerAndSignature(x509Certificate2);
            if (x509CertificateFindByIssuerAndSignature != null) {
                if (arrayList.size() > 1 || !N.m18265EcrQTnpuWeUzy(x509Certificate2, x509CertificateFindByIssuerAndSignature)) {
                    arrayList.add(x509CertificateFindByIssuerAndSignature);
                }
                if (m22747EcrQTnpuWeUzy(x509CertificateFindByIssuerAndSignature, x509CertificateFindByIssuerAndSignature)) {
                    return arrayList;
                }
                z = true;
            } else {
                Iterator it = arrayDeque.iterator();
                N.m18281oBRSAaY(it, "queue.iterator()");
                do {
                    if (!it.hasNext()) {
                        if (!z) {
                            throw new SSLPeerUnverifiedException(N.m18266DjtfZs("Failed to find a trusted cert that signed ", x509Certificate2));
                        }
                        return arrayList;
                    }
                    Object next = it.next();
                    if (next == null) {
                        throw new NullPointerException("null cannot be cast to non-null type java.security.cert.X509Certificate");
                    }
                    x509Certificate = (X509Certificate) next;
                } while (!m22747EcrQTnpuWeUzy(x509Certificate2, x509Certificate));
                it.remove();
                arrayList.add(x509Certificate);
            }
        }
        throw new SSLPeerUnverifiedException(N.m18266DjtfZs("Certificate chain too long: ", arrayList));
    }
}
