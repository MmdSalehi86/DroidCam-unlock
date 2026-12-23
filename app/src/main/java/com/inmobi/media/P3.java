package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class P3 {
    public static final Object a(gwGPDjtfZ gwgpdjtfz) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "block");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            return C0227Gf.m17575EcrQTnpuWeUzy(gwgpdjtfz.invoke());
        } catch (Error e) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            return C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(e));
        } catch (Exception e2) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox3 = C0227Gf.f16917EcrQTnpuWeUz;
            return C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(e2));
        }
    }

    public static final String a(String str, Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "macros");
        String strM18194EcrQTnpuWeU = str;
        for (Map.Entry entry : map.entrySet()) {
            strM18194EcrQTnpuWeU = com.dev47apps.obsdroidcam.Mk.m18194EcrQTnpuWeU(strM18194EcrQTnpuWeU, (String) entry.getKey(), (String) entry.getValue(), false, 4, null);
        }
        return strM18194EcrQTnpuWeU;
    }
}
