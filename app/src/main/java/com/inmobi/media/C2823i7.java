package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.inmobi.unifiedId.InMobiUserDataModel;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.i7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2823i7 {
    public static final C2823i7 a = new C2823i7();
    public static InMobiUserDataModel b;
    public static final com.dev47apps.obsdroidcam.U8 c;

    static {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(C2823i7.class.getSimpleName(), "getSimpleName(...)");
        c = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(InMobiUserDataModel inMobiUserDataModel, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C2797h7 c2797h7;
        com.dev47apps.obsdroidcam.U8 u8;
        if (abstractC1771ixm instanceof C2797h7) {
            c2797h7 = (C2797h7) abstractC1771ixm;
            int i = c2797h7.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c2797h7.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c2797h7 = new C2797h7(abstractC1771ixm);
            }
        } else {
            c2797h7 = new C2797h7(abstractC1771ixm);
        }
        Object obj = c2797h7.c;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c2797h7.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = c;
            c2797h7.a = inMobiUserDataModel;
            c2797h7.b = u8;
            c2797h7.d = 1;
            if (u8.mo18936EcrQTnpuWeUzy(null, c2797h7) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            com.dev47apps.obsdroidcam.U8 u9 = c2797h7.b;
            InMobiUserDataModel inMobiUserDataModel2 = c2797h7.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            u8 = u9;
            inMobiUserDataModel = inMobiUserDataModel2;
        }
        try {
            Objects.toString(b);
            Objects.toString(inMobiUserDataModel);
            b = inMobiUserDataModel;
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }

    public final String toString() {
        return String.valueOf(b);
    }
}
