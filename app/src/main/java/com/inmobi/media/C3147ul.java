package com.inmobi.media;

import android.content.ComponentName;
import android.content.Context;
import androidx.window.embedding.ActivityFilter;
import androidx.window.embedding.ActivityRule;
import androidx.window.embedding.RuleController;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC0625fi;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.C0488cf;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.rendering.InMobiAdActivity;
import com.inmobi.media.core.config.models.AdConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.inmobi.media.ul, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3147ul extends AbstractC0628fl implements InterfaceC1907DjtfZs {
    public int a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3147ul(Context context, vIEcrQTn viecrqtn) {
        super(1, viecrqtn);
        this.b = context;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(vIEcrQTn viecrqtn) {
        return new C3147ul(this.b, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
    public final Object invoke(Object obj) {
        return new C3147ul(this.b, (vIEcrQTn) obj).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.ArrayList] */
    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        String string;
        ?? M24801fZsNJMl;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i = this.a;
        if (i == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC1049p2 interfaceC1049p2 = AbstractC3083s9.a;
            Context context = AbstractC2757fj.a;
            if (context != null) {
                String[] strArrDatabaseList = context.databaseList();
                if (strArrDatabaseList != null) {
                    M24801fZsNJMl = new ArrayList();
                    for (String str : strArrDatabaseList) {
                        com.dev47apps.obsdroidcam.N.m18273ixm(str);
                        if (new C0488cf("com\\.im_([0-9]+\\.){2}[0-9]+([-.\\w]*).db(-wal)?(-shm)?").m19754EcrQTnpuWeUzy(str) && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "com.im_11.3.0.db")) {
                            M24801fZsNJMl.add(str);
                        }
                    }
                } else {
                    M24801fZsNJMl = AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
                }
                for (String str2 : M24801fZsNJMl) {
                    File databasePath = context.getDatabasePath(str2);
                    if (databasePath != null && databasePath.exists()) {
                        context.deleteDatabase(str2);
                    }
                }
            }
            S4 s4 = S4.a;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new N4(null), 1, null);
            if (F0.b == null) {
                F0.b = new B0();
            }
            C3027q4 c3027q4 = AbstractC2768g4.a;
            AbstractC2768g4.a("ads", F0.d);
            B0 b0 = F0.b;
            if (b0 == null) {
                com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("executor");
                b0 = null;
            }
            if (!b0.a.get()) {
                B0 b1 = F0.b;
                if (b1 == null) {
                    com.dev47apps.obsdroidcam.N.m18280zyhKqkFVOX("executor");
                    b1 = null;
                }
                if (!b1.a.get()) {
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
                    if (((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getAdQuality().getEnabled()) {
                        b1.a();
                    }
                }
            }
            Q9.b();
            Q9.a();
            T5 t5 = R5.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
            AdConfig adConfig = (AdConfig) AbstractC2768g4.a.a(AdConfig.class);
            O0 adReqDeprecateChecker = adConfig.getAdReqDeprecateChecker();
            boolean zA = adReqDeprecateChecker != null ? adReqDeprecateChecker.a(true) : true;
            R5.e = zA;
            if (!zA && R5.c == null) {
                Context context2 = AbstractC2757fj.a;
                if (context2 == null) {
                    string = null;
                } else {
                    ConcurrentHashMap concurrentHashMap = Qa.b;
                    Qa qaA = Pa.a(context2, "display_info_store");
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("gesture_margin", "key");
                    string = qaA.a.getString("gesture_margin", null);
                }
                R5.c = string;
            }
            if (adConfig.getRendering().getEnableImmersive()) {
                R5.j();
                R5.i();
            }
            AbstractC2936mh.b();
            C3225xl c3225xl = C3225xl.a;
            this.a = 1;
            if (c3225xl.b(this) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        Context context3 = this.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context3, "context");
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(ActivityFilter.class).mo17399RSAaYb();
            AbstractC0399af.m19654EcrQTnpuWeUzy(ActivityRule.class).mo17399RSAaYb();
            AbstractC0399af.m19654EcrQTnpuWeUzy(RuleController.class).mo17399RSAaYb();
            RuleController.Companion.getInstance(context3).addRule(new ActivityRule.Builder(AbstractC0625fi.m20303zyhKqkFVOX(new ActivityFilter(new ComponentName(context3, (Class<?>) InMobiAdActivity.class), (String) null))).setAlwaysExpand(true).build());
        } catch (NoClassDefFoundError unused) {
        }
        Context context4 = this.b;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context4, "context");
        ConcurrentHashMap concurrentHashMap2 = Qa.b;
        Pa.a(context4, "sdk_version_store").a("sdk_version", "11.3.0", false);
        C3225xl.b = true;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
