package com.vungle.ads.internal.task;

import android.content.Context;
import android.os.Bundle;
import com.dev47apps.obsdroidcam.A2;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.util.PathProvider;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements d {
    public final Context a;

    public m(Context context, PathProvider pathProvider) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
        this.a = context;
    }

    @Override // com.vungle.ads.internal.task.d
    public final int a(Bundle bundle, h hVar) {
        N.m18278jtfZsNJMlC(bundle, "bundle");
        N.m18278jtfZsNJMlC(hVar, "jobRunner");
        ((com.vungle.ads.internal.network.r) AbstractC1274u2.m21560EcrQTnpuWeUzy(A2.SYNCHRONIZED, new l(this.a)).getValue()).b();
        return 0;
    }
}
