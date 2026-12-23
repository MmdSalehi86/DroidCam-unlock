package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.webkit.URLUtil;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1456y4;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC2035oBRSAaYbLdH;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class Mj extends AbstractC2639b4 {
    public final Context a;
    public final C3239y9 b;
    public final String c;

    public Mj(Context context, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        this.a = context;
        this.b = c3239y9;
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        this.c = "Static-Companion-" + string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0073, code lost:
    
        if (com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(r13, r6, r0) == r1) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(Mj mj, String str, C2655bk c2655bk, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Jj jj;
        mj.getClass();
        if (abstractC1771ixm instanceof Jj) {
            jj = (Jj) abstractC1771ixm;
            int i = jj.e;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                jj.e = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                jj = new Jj(mj, abstractC1771ixm);
            }
        } else {
            jj = new Jj(mj, abstractC1771ixm);
        }
        Object objM23873qkFVOXoBRSAaY = jj.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = jj.e;
        if (i2 != 0) {
            if (i2 == 1) {
                c2655bk = jj.b;
                str = jj.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
        AbstractC1456y4 abstractC1456y4M25590ixm = C2350wGPDjtfZsNJMl.m25590ixm();
        Lj lj = new Lj(mj, null);
        jj.a = str;
        jj.b = c2655bk;
        jj.e = 1;
        objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(abstractC1456y4M25590ixm, lj, jj);
        if (objM23873qkFVOXoBRSAaY != objM18390jtfZsNJMlC) {
        }
        return objM18390jtfZsNJMlC;
        String str2 = str;
        C2655bk c2655bk2 = c2655bk;
        AbstractC2035oBRSAaYbLdH abstractC2035oBRSAaYbLdHM25589EcrQTnpuWeUzy = C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy();
        Kj kj = new Kj(c2655bk2, mj, str2, (Bitmap.Config) objM23873qkFVOXoBRSAaY, null);
        jj.a = null;
        jj.b = null;
        jj.e = 2;
    }

    public final Object a(Qi qi, R3 r3) throws C3009pc {
        if (URLUtil.isNetworkUrl(qi.a)) {
            return AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new Ij(this, qi, null), r3);
        }
        throw new C3009pc("Companion Invalid Resource Error");
    }
}
