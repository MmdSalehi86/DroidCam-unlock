package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.RSAaYbLdHgwGPDjtfZ;
import com.iab.omid.library.inmobi.adsession.AdSessionContext;
import com.iab.omid.library.inmobi.adsession.Partner;
import com.iab.omid.library.inmobi.adsession.VerificationScriptResource;
import com.inmobi.media.core.config.models.AdConfig;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class X0 {
    public static final Partner a;

    static {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        String partnerKey = ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getViewability().getOmidConfig().getPartnerKey();
        if (partnerKey.length() == 0) {
            partnerKey = "Inmobi";
        }
        Partner partnerCreatePartner = Partner.createPartner(partnerKey, a());
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(partnerCreatePartner, "createPartner(...)");
        a = partnerCreatePartner;
    }

    public static AdSessionContext a(String str, List list, Map map, String str2, String str3) {
        VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithoutParameters;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "omsdkScript");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "omidTrackers");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "customReferenceData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(list, "adVerifications");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        ArrayList arrayList = new ArrayList(RSAaYbLdHgwGPDjtfZ.m24611ixm(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Nf nf = (Nf) it.next();
            try {
                String str4 = nf.a;
                if (map != null) {
                    String strM18194EcrQTnpuWeU = str4;
                    for (Map.Entry entry : map.entrySet()) {
                        strM18194EcrQTnpuWeU = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
                    }
                    str4 = strM18194EcrQTnpuWeU;
                }
                URL url = new URL(str4);
                String str5 = nf.c;
                String str6 = nf.d;
                verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = (str5.length() <= 0 || !N3.a(str6)) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(str5, url, str6);
            } catch (MalformedURLException unused) {
                verificationScriptResourceCreateVerificationScriptResourceWithoutParameters = null;
            }
            arrayList.add(verificationScriptResourceCreateVerificationScriptResourceWithoutParameters);
        }
        AdSessionContext adSessionContextCreateNativeAdSessionContext = AdSessionContext.createNativeAdSessionContext(a, str, AbstractC2183aYbLdHgw.m25166Cixm(arrayList), str2, str3);
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(adSessionContextCreateNativeAdSessionContext, "createNativeAdSessionContext(...)");
        return adSessionContextCreateNativeAdSessionContext;
    }

    public static String a() {
        return "a" + com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU("11.3.0", ".", "", false, 4, null);
    }
}
