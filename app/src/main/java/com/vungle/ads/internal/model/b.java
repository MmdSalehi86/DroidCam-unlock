package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.N;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final String a;
    public final String b;
    public final String c;
    public final boolean d;
    public final Integer e;
    public a f;
    public String g;
    public long h;
    public long i;
    public long j;
    public Long k;
    public final Object l;
    public final AtomicBoolean m;

    public /* synthetic */ b(String str, String str2) {
        this("vmURL", str, str2, true, null);
    }

    public final String a() {
        return this.a;
    }

    public final void b(long j) {
        this.h = j;
    }

    public final String c() {
        return this.c;
    }

    public final String d() {
        return this.g;
    }

    public final Integer e() {
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !N.m18265EcrQTnpuWeUzy(b.class, obj.getClass())) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f == bVar.f && this.h == bVar.h && this.d == bVar.d && N.m18265EcrQTnpuWeUzy(this.a, bVar.a) && N.m18265EcrQTnpuWeUzy(this.b, bVar.b) && this.i == bVar.i && N.m18265EcrQTnpuWeUzy(this.e, bVar.e)) {
            return N.m18265EcrQTnpuWeUzy(this.c, bVar.c);
        }
        return false;
    }

    public final Long f() {
        return this.k;
    }

    public final long g() {
        return this.j;
    }

    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        long j = this.h;
        int iM22674zyhKqkFVOX = (AbstractC1606lCixm.m22674zyhKqkFVOX(this.d) + ((iHashCode + ((int) (j ^ (j >>> 32)))) * 31)) * 31;
        long j2 = this.i;
        int i = (iM22674zyhKqkFVOX + ((int) ((j2 >>> 32) ^ j2))) * 31;
        Integer num = this.e;
        return i + (num != null ? num.hashCode() : 0);
    }

    public final boolean i() {
        return this.f == a.DOWNLOAD_SUCCESS;
    }

    public final boolean j() {
        return N.m18265EcrQTnpuWeUzy(this.a, "vmURL");
    }

    public final boolean k() {
        return N.m18265EcrQTnpuWeUzy(this.a, "MAIN_IMAGE") || N.m18265EcrQTnpuWeUzy(this.a, "MAIN_VIDEO");
    }

    public final boolean l() {
        return N.m18265EcrQTnpuWeUzy(this.a, "MAIN_VIDEO");
    }

    public final boolean m() {
        return N.m18265EcrQTnpuWeUzy(this.a, "VUNGLE_PRIVACY_ICON_URL");
    }

    public final boolean n() {
        return this.d;
    }

    public final boolean o() {
        return this.m.get();
    }

    public final void p() {
        if (this.m.getAndSet(false)) {
            synchronized (this.l) {
                this.l.notifyAll();
                Ho ho = Ho.f16996zyhKqkFVOX;
            }
        }
    }

    public final void q() {
        Object objM17575EcrQTnpuWeUzy;
        this.m.set(true);
        synchronized (this.l) {
            try {
                C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
                this.l.wait();
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Ho.f16996zyhKqkFVOX);
            } catch (Throwable th) {
                C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
                objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
            }
            Throwable thM17583oBRSAaY = C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy);
            if (thM17583oBRSAaY != null) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdAsset", "Interrupted while waiting for file download: " + this, thM17583oBRSAaY);
            }
        }
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdAsset(adIdentifier=");
        sbA.append(this.a);
        sbA.append(", serverPath=");
        sbA.append(this.b);
        sbA.append(", localPath=");
        sbA.append(this.c);
        sbA.append(", status=");
        sbA.append(this.f);
        sbA.append(", fileSize=");
        sbA.append(this.h);
        sbA.append(", contentLength=");
        sbA.append(this.i);
        sbA.append(", isRequired=");
        sbA.append(this.d);
        sbA.append(", percentage=");
        sbA.append(this.e);
        sbA.append(')');
        return sbA.toString();
    }

    public b(String str, String str2, String str3, boolean z, Integer num) {
        N.m18278jtfZsNJMlC(str, "adIdentifier");
        N.m18278jtfZsNJMlC(str2, "serverPath");
        N.m18278jtfZsNJMlC(str3, "localPath");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = z;
        this.e = num;
        this.f = a.NEW;
        this.g = "application/octet-stream";
        this.l = new Object();
        this.m = new AtomicBoolean(false);
    }

    public final void a(a aVar) {
        N.m18278jtfZsNJMlC(aVar, "<set-?>");
        this.f = aVar;
    }

    public final long b() {
        return this.i;
    }

    public final void c(long j) {
        this.j = j;
    }

    public final void a(String str) {
        N.m18278jtfZsNJMlC(str, "<set-?>");
        this.g = str;
    }

    public final void a(long j) {
        this.i = j;
    }

    public final void a(Long l) {
        this.k = l;
    }
}
