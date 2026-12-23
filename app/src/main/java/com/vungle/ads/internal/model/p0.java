package com.vungle.ads.internal.model;

import android.util.Base64;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.A0;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.Ak;
import com.dev47apps.obsdroidcam.C1337vc;
import com.dev47apps.obsdroidcam.C1496z;
import com.dev47apps.obsdroidcam.C1805ixm;
import com.dev47apps.obsdroidcam.HgwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.Ho;
import com.dev47apps.obsdroidcam.InterfaceC1859YbLdHgwGPDj;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.S1;
import com.dev47apps.obsdroidcam.Th;
import com.dev47apps.obsdroidcam.Z0;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.List;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class p0 {
    public static final o0 Companion = new o0();
    public final Integer a;
    public final String b;
    public final List c;
    public final A0 d;
    public final h0 e;

    public /* synthetic */ p0(int i, Integer num, String str, List list, h0 h0Var) {
        String strB;
        h0 h0Var2 = null;
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = num;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = str;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = list;
        }
        A0 a0M19447EcrQTnpuWeUzy = Z0.m19447EcrQTnpuWeUzy(null, n0.a, 1, null);
        this.d = a0M19447EcrQTnpuWeUzy;
        if ((i & 8) != 0) {
            this.e = h0Var;
            return;
        }
        if (this.b != null && (strB = b()) != null) {
            S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0M19447EcrQTnpuWeUzy.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(h0.class));
            N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
            h0Var2 = (h0) a0M19447EcrQTnpuWeUzy.mo16914ixm(s1M18910EcrQTnpuWeUzy, strB);
        }
        this.e = h0Var2;
    }

    public static final void a(p0 p0Var, InterfaceC1859YbLdHgwGPDj interfaceC1859YbLdHgwGPDj, C1337vc c1337vc) {
        h0 h0Var;
        String strB;
        N.m18278jtfZsNJMlC(p0Var, "self");
        N.m18278jtfZsNJMlC(interfaceC1859YbLdHgwGPDj, "output");
        N.m18278jtfZsNJMlC(c1337vc, "serialDesc");
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 0) || p0Var.a != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 0, C1496z.f20386zyhKqkFVOX, p0Var.a);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 1) || p0Var.b != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 1, Ak.f16505zyhKqkFVOX, p0Var.b);
        }
        if (interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 2) || p0Var.c != null) {
            interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 2, new C1805ixm(Ak.f16505zyhKqkFVOX), p0Var.c);
        }
        if (!interfaceC1859YbLdHgwGPDj.mo21539zyhKq(c1337vc, 3)) {
            h0 h0Var2 = p0Var.e;
            if (p0Var.b == null || (strB = p0Var.b()) == null) {
                h0Var = null;
            } else {
                A0 a0 = p0Var.d;
                S1 s1M18910EcrQTnpuWeUzy = Th.m18910EcrQTnpuWeUzy(a0.mo16915zyhKqkFVOX(), AbstractC0399af.m19657fZsNJMl(h0.class));
                N.m18267RSAaYb(s1M18910EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                h0Var = (h0) a0.mo16914ixm(s1M18910EcrQTnpuWeUzy, strB);
            }
            if (N.m18265EcrQTnpuWeUzy(h0Var2, h0Var)) {
                return;
            }
        }
        interfaceC1859YbLdHgwGPDj.mo17502EcrQTnpuWeUz(c1337vc, 3, c.a, p0Var.e);
    }

    public final String b() throws IllegalAccessException, IOException, InvocationTargetException {
        byte[] bArrDecode = Base64.decode(this.b, 0);
        if (bArrDecode == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrDecode);
        try {
            GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream, Segment.SHARE_MINIMUM);
            try {
                byte[] bArr = new byte[Segment.SHARE_MINIMUM];
                while (true) {
                    int i = gZIPInputStream.read(bArr);
                    if (i == -1) {
                        Ho ho = Ho.f16996zyhKqkFVOX;
                        HgwGPDjtfZsNJM.m23358zyhKqkFVOX(gZIPInputStream, null);
                        HgwGPDjtfZsNJM.m23358zyhKqkFVOX(byteArrayInputStream, null);
                        String string = byteArrayOutputStream.toString();
                        N.m18281oBRSAaY(string, "result.toString()");
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                    try {
                        throw th;
                    } catch (Throwable th) {
                        HgwGPDjtfZsNJM.m23358zyhKqkFVOX(byteArrayInputStream, th);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    HgwGPDjtfZsNJM.m23358zyhKqkFVOX(gZIPInputStream, th2);
                    throw th3;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    public final Integer c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, p0Var.a) && N.m18265EcrQTnpuWeUzy(this.b, p0Var.b) && N.m18265EcrQTnpuWeUzy(this.c, p0Var.c);
    }

    public final int hashCode() {
        Integer num = this.a;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List list = this.c;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("BidPayload(version=");
        sbA.append(this.a);
        sbA.append(", adunit=");
        sbA.append(this.b);
        sbA.append(", impression=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public final h0 a() {
        return this.e;
    }
}
