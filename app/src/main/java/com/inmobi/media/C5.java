package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class C5 implements A5 {
    public volatile CrashConfig a;
    public final Kc b;
    public final List c;

    /* JADX WARN: Code duplicated, block: B:10:0x0080  */
    public C5(Context context, CrashConfig crashConfig, Kc kc) {
        C5 c5;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(crashConfig, "crashConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(kc, "eventBus");
        this.a = crashConfig;
        this.b = kc;
        List listSynchronizedList = Collections.synchronizedList(new ArrayList());
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(listSynchronizedList, "synchronizedList(...)");
        this.c = listSynchronizedList;
        if (this.a.getCrashConfig().getEnabled()) {
            listSynchronizedList.add(new C2614a5(Thread.getDefaultUncaughtExceptionHandler(), this));
        }
        if (this.a.getAnr().getAppExitReason().getEnabled()) {
            F5.a.getClass();
            if (F5.t()) {
                c5 = this;
                listSynchronizedList.add(new C1(context, c5, this.a.getAnr().getAppExitReason().getIncidentWaitInterval(), this.a.getAnr().getAppExitReason().getMaxNumberOfLines()));
            } else {
                c5 = this;
            }
        } else {
            c5 = this;
        }
        if (c5.a.getAnr().getWatchdog().getEnabled()) {
            listSynchronizedList.add(new C2660c(c5.a.getAnr().getWatchdog().getInterval(), this));
        }
    }

    public final void a(C2645ba c2645ba) {
        int i;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2645ba, IYMZFCeqcg.Vkhlbva);
        if ((c2645ba instanceof D1) && this.a.getAnr().getAppExitReason().getEnabled()) {
            i = ModuleDescriptor.MODULE_VERSION;
        } else if ((c2645ba instanceof C2640b5) && this.a.getCrashConfig().getEnabled()) {
            i = 150;
        } else if (!(c2645ba instanceof C3202wo) || !this.a.getAnr().getWatchdog().getEnabled()) {
            return;
        } else {
            i = 151;
        }
        this.b.b(new N2(i, c2645ba.a, com.dev47apps.obsdroidcam.U4.m18934ixm(AbstractC1393wn.m21734zyhKqkFVOX("data", c2645ba))));
    }
}
