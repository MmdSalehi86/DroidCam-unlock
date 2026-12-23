package com.dev47apps.obsdroidcam;

import java.security.cert.X509Certificate;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ኃÍ㸬kォF㙕V㒇çቼOᒭÕㅶØ㟄XᯒÞ㫠ö㕷Ò㰯äᆌoⲶB, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1573kFVOXoB implements InterfaceC1213sn {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f20685zyhKqkFVOX;

    public C1573kFVOXoB(X509Certificate... x509CertificateArr) {
        N.m18278jtfZsNJMlC(x509CertificateArr, "caCerts");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int length = x509CertificateArr.length;
        int i = 0;
        while (i < length) {
            X509Certificate x509Certificate = x509CertificateArr[i];
            i++;
            X500Principal subjectX500Principal = x509Certificate.getSubjectX500Principal();
            N.m18281oBRSAaY(subjectX500Principal, "caCert.subjectX500Principal");
            Object linkedHashSet = linkedHashMap.get(subjectX500Principal);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                linkedHashMap.put(subjectX500Principal, linkedHashSet);
            }
            ((Set) linkedHashSet).add(x509Certificate);
        }
        this.f20685zyhKqkFVOX = linkedHashMap;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C1573kFVOXoB) && N.m18265EcrQTnpuWeUzy(((C1573kFVOXoB) obj).f20685zyhKqkFVOX, this.f20685zyhKqkFVOX);
        }
        return true;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1213sn
    public X509Certificate findByIssuerAndSignature(X509Certificate x509Certificate) {
        N.m18278jtfZsNJMlC(x509Certificate, "cert");
        Set set = (Set) this.f20685zyhKqkFVOX.get(x509Certificate.getIssuerX500Principal());
        Object obj = null;
        if (set == null) {
            return null;
        }
        for (Object obj2 : set) {
            try {
                x509Certificate.verify(((X509Certificate) obj2).getPublicKey());
                obj = obj2;
                break;
            } catch (Exception unused) {
            }
        }
        return (X509Certificate) obj;
    }

    public int hashCode() {
        return this.f20685zyhKqkFVOX.hashCode();
    }
}
