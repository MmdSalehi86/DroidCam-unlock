package com.google.firebase.analytics.connector.internal;

import android.content.Context;
import com.dev47apps.obsdroidcam.C1881gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.C2235KqkFVOXoB;
import com.dev47apps.obsdroidcam.C2379GPDjtfZsNJMlC;
import com.dev47apps.obsdroidcam.I2;
import com.dev47apps.obsdroidcam.InterfaceC1807xm;
import com.dev47apps.obsdroidcam.InterfaceC2009RSAaYbLdHgwGP;
import com.dev47apps.obsdroidcam.InterfaceC2328lCixm;
import com.dev47apps.obsdroidcam.Uk;
import com.dev47apps.obsdroidcam.sNJMlCixm;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class AnalyticsConnectorRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ InterfaceC2009RSAaYbLdHgwGP lambda$getComponents$0(InterfaceC1807xm interfaceC1807xm) {
        return C1881gwGPDjtfZsNJM.m23954zyhKqkFVOX((sNJMlCixm) interfaceC1807xm.mo17245zyhKqkFVOX(sNJMlCixm.class), (Context) interfaceC1807xm.mo17245zyhKqkFVOX(Context.class), (Uk) interfaceC1807xm.mo17245zyhKqkFVOX(Uk.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<C2379GPDjtfZsNJMlC> getComponents() {
        return Arrays.asList(C2379GPDjtfZsNJMlC.m25681oBRSAaY(InterfaceC2009RSAaYbLdHgwGP.class).m25692EcrQTnpuWeUzy(C2235KqkFVOXoB.m25367lCixm(sNJMlCixm.class)).m25692EcrQTnpuWeUzy(C2235KqkFVOXoB.m25367lCixm(Context.class)).m25692EcrQTnpuWeUzy(C2235KqkFVOXoB.m25367lCixm(Uk.class)).m25698oBRSAaY(new InterfaceC2328lCixm() { // from class: com.dev47apps.obsdroidcam.gF
            @Override // com.dev47apps.obsdroidcam.InterfaceC2328lCixm
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ Object mo17600zyhKqkFVOX(InterfaceC1807xm interfaceC1807xm) {
                return AnalyticsConnectorRegistrar.lambda$getComponents$0(interfaceC1807xm);
            }
        }).m25693RSAaYb().m25694ixm(), I2.m17651EcrQTnpuWeUzy("fire-analytics", "22.5.0"));
    }
}
