package com.inmobi.media;

import android.content.Context;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.inmobi.media.s5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3079s5 {
    public final Context a;
    public final ArrayList b;
    public final int c;
    public final ExecutorService d;

    public C3079s5(Context context, ArrayList arrayList, int i, ExecutorService executorService) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("com.im_11.3.0.db", "name");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "tableInfos");
        this.a = context;
        this.b = arrayList;
        this.c = i;
        this.d = executorService;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3079s5)) {
            return false;
        }
        C3079s5 c3079s5 = (C3079s5) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c3079s5.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("com.im_11.3.0.db", "com.im_11.3.0.db") && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c3079s5.b) && this.c == c3079s5.c && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, c3079s5.d);
    }

    public final int hashCode() {
        Context context = this.a;
        int iA = Ai.a(this.c, (this.b.hashCode() + Ai.a(1, (((context == null ? 0 : context.hashCode()) * 31) - 1959053993) * 31, 31)) * 31, 31);
        ExecutorService executorService = this.d;
        return iA + (executorService != null ? executorService.hashCode() : 0);
    }

    public final String toString() {
        return "DatabaseConfig(context=" + this.a + ", name=com.im_11.3.0.db, version=1, tableInfos=" + this.b + ", journalMode=" + this.c + ", transactionExecutor=" + this.d + ")";
    }
}
