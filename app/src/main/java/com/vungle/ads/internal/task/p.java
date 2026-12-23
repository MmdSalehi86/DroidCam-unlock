package com.vungle.ads.internal.task;

import android.content.Context;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.internal.util.PathProvider;

/* JADX INFO: loaded from: classes3.dex */
public final class p implements e {
    public final Context a;
    public final PathProvider b;

    public p(Context context, PathProvider pathProvider) {
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(pathProvider, "pathProvider");
        this.a = context;
        this.b = pathProvider;
    }

    public final d a(String str) throws o {
        N.m18278jtfZsNJMlC(str, "tag");
        if (str.length() == 0) {
            throw new o("Job tag is null");
        }
        if (N.m18265EcrQTnpuWeUzy(str, "CleanupJob")) {
            return new c(this.a, this.b);
        }
        if (N.m18265EcrQTnpuWeUzy(str, "ResendTpatJob")) {
            return new m(this.a, this.b);
        }
        throw new o(com.iab.omid.library.vungle.d.a("Unknown Job Type ", str));
    }
}
