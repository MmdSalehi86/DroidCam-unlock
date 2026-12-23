package com.vungle.ads.internal.task;

import android.os.Bundle;
import com.dev47apps.obsdroidcam.N;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;

/* JADX INFO: loaded from: classes3.dex */
public final class f implements Cloneable {
    public final String a;
    public boolean b;
    public long c;
    public Bundle d;
    public int e;

    public final f a(Bundle bundle) {
        N.m18278jtfZsNJMlC(bundle, "extras");
        this.d = bundle;
        return this;
    }

    public final long b() {
        return this.c;
    }

    public final Bundle c() {
        return this.d;
    }

    public final Object clone() {
        return super.clone();
    }

    public final String d() {
        return this.a;
    }

    public final int e() {
        return this.e;
    }

    public final boolean f() {
        return this.b;
    }

    public final void g() {
        this.c = 0L;
    }

    public f(String str) {
        N.m18278jtfZsNJMlC(str, KLiisXuGtUW.QRZHXcl);
        this.a = str;
        this.d = new Bundle();
        this.e = 2;
    }

    public final f a() {
        try {
            Object objClone = super.clone();
            N.m18267RSAaYb(objClone, "null cannot be cast to non-null type com.vungle.ads.internal.task.JobInfo");
            return (f) objClone;
        } catch (CloneNotSupportedException e) {
            boolean z = u.a;
            t.a("JobInfo", "Cannot copy JobInfo " + this, e);
            return null;
        }
    }
}
