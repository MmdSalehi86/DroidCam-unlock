package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class l0 {
    public m0 a;
    public m0 b;

    public l0(m0 m0Var, m0 m0Var2) {
        N.m18278jtfZsNJMlC(m0Var, "downCoordinate");
        N.m18278jtfZsNJMlC(m0Var2, "upCoordinate");
        this.a = m0Var;
        this.b = m0Var2;
    }

    public final m0 a() {
        return this.a;
    }

    public final m0 b() {
        return this.b;
    }

    public final boolean c() {
        m0 m0Var = this.a;
        if (m0Var.a == Integer.MIN_VALUE || m0Var.b == Integer.MIN_VALUE) {
            return false;
        }
        m0 m0Var2 = this.b;
        return (m0Var2.a == Integer.MIN_VALUE || m0Var2.b == Integer.MIN_VALUE) ? false : true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l0)) {
            return false;
        }
        l0 l0Var = (l0) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, l0Var.a) && N.m18265EcrQTnpuWeUzy(this.b, l0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("ClickCoordinate(downCoordinate=");
        sbA.append(this.a);
        sbA.append(", upCoordinate=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }

    public final void a(m0 m0Var) {
        N.m18278jtfZsNJMlC(m0Var, "<set-?>");
        this.a = m0Var;
    }

    public final void b(m0 m0Var) {
        N.m18278jtfZsNJMlC(m0Var, "<set-?>");
        this.b = m0Var;
    }
}
