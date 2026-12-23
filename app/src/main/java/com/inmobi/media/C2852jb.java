package com.inmobi.media;

import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.inmobi.media.jb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2852jb {
    public final C2904lb a;
    public final C2667c6 b;
    public final LinkedHashSet c;
    public String d;
    public boolean e;

    public C2852jb(C2904lb c2904lb, C2667c6 c2667c6) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2667c6, "embeddedBrowserViewClient");
        this.a = c2904lb;
        this.b = c2667c6;
        this.c = new LinkedHashSet();
    }

    public final void a(int i, boolean z, String str, Integer num) {
        try {
            if (this.e) {
                return;
            }
            C2904lb c2904lb = this.a;
            if (c2904lb != null) {
                c2904lb.f = "IN_CUSTOM";
            }
            int i2 = 8100;
            switch (i) {
                case 1:
                    if (z) {
                        this.d = str;
                        C2667c6 c2667c6 = this.b;
                        Za za = Za.LPPageStart;
                        c2667c6.getClass();
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za, "funnelState");
                        AbstractC2672cb.a(za, c2904lb, (Integer) null, c2667c6.i);
                    }
                    break;
                case 2:
                    if (z) {
                        this.d = str;
                        this.e = true;
                        if (!this.c.contains(1)) {
                            C2667c6 c2667c7 = this.b;
                            Za za2 = Za.LPPageStart;
                            C2904lb c2904lb2 = this.a;
                            c2667c7.getClass();
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za2, "funnelState");
                            AbstractC2672cb.a(za2, c2904lb2, (Integer) 8006, c2667c7.i);
                        }
                        this.b.g.invoke();
                        C2667c6 c2667c8 = this.b;
                        Za za3 = Za.LPCompleteSuccess;
                        C2904lb c2904lb3 = this.a;
                        c2667c8.getClass();
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za3, "funnelState");
                        AbstractC2672cb.a(za3, c2904lb3, (Integer) null, c2667c8.i);
                    }
                    break;
                case 3:
                    if (z || (str != null && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, this.d))) {
                        this.e = true;
                        if (!this.c.contains(1)) {
                            C2667c6 c2667c9 = this.b;
                            Za za4 = Za.LPPageStart;
                            C2904lb c2904lb4 = this.a;
                            c2667c9.getClass();
                            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za4, "funnelState");
                            AbstractC2672cb.a(za4, c2904lb4, (Integer) 8006, c2667c9.i);
                        }
                        C2667c6 c2667c10 = this.b;
                        Za za5 = Za.j;
                        C2904lb c2904lb5 = this.a;
                        Integer numValueOf = Integer.valueOf(num != null ? num.intValue() : 8100);
                        c2667c10.getClass();
                        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za5, "funnelState");
                        AbstractC2672cb.a(za5, c2904lb5, numValueOf, c2667c10.i);
                    }
                    break;
                case 4:
                    if (z) {
                        this.d = str;
                    }
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    this.e = true;
                    switch (i) {
                        case 5:
                            i2 = 8200;
                            break;
                        case 6:
                            i2 = 8300;
                            break;
                        case 7:
                            i2 = 8400;
                            break;
                        case 8:
                            i2 = 8600;
                            break;
                        case 9:
                            i2 = 8500;
                            break;
                    }
                    int i3 = 4;
                    if (!this.c.contains(4)) {
                        i3 = 0;
                    }
                    int i4 = i2 + i3;
                    C2667c6 c2667c11 = this.b;
                    Za za6 = Za.j;
                    C2904lb c2904lb6 = this.a;
                    Integer numValueOf2 = Integer.valueOf(i4);
                    c2667c11.getClass();
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(za6, "funnelState");
                    AbstractC2672cb.a(za6, c2904lb6, numValueOf2, c2667c11.i);
                    break;
            }
            this.c.add(Integer.valueOf(i));
        } catch (Exception e) {
            e.toString();
        }
    }
}
