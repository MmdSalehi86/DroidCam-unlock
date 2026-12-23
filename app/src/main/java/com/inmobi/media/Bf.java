package com.inmobi.media;

import android.content.Context;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0584em;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.EcrQTnpu;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.R;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes3.dex */
public final class Bf extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ Context a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Bf(Context context, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = context;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new Bf(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new Bf(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        Df df = Df.a;
        Context context = this.a;
        Gf gf = Df.c;
        if (gf == null) {
            gf = new Gf(context);
            Df.c = gf;
        }
        String strA = gf.a.a("omid_js_string");
        if (strA != null) {
            return strA;
        }
        Context context2 = this.a;
        int i = R.raw.inmobi_omid_js;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context2, "<this>");
        try {
            InputStream inputStreamOpenRawResource = context2.getResources().openRawResource(i);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(inputStreamOpenRawResource, "openRawResource(...)");
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamOpenRawResource, EcrQTnpu.f22756EcrQTnpuWeUzy), Segment.SIZE);
            try {
                String strM20249ixm = AbstractC0584em.m20249ixm(bufferedReader);
                HgwGPDjtfZsNJM.m23358zyhKqkFVOX(bufferedReader, null);
                return strM20249ixm;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(bufferedReader, th);
                    throw th2;
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }
}
