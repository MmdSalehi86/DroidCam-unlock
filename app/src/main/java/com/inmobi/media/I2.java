package com.inmobi.media;

import android.util.Base64;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import java.util.BitSet;

/* JADX INFO: loaded from: classes3.dex */
public final class I2 {
    public BitSet a;

    public final void a(String str) {
        byte[] bArrDecode;
        BitSet bitSetValueOf;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "b64String");
        try {
            bArrDecode = Base64.decode(str, 0);
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
            bArrDecode = null;
        }
        if (bArrDecode != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bArrDecode, "value");
            F5.a.getClass();
            if (F5.w()) {
                bitSetValueOf = BitSet.valueOf(bArrDecode);
            } else {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bArrDecode, "<this>");
                BitSet bitSet = new BitSet(bArrDecode.length * 8);
                int i = 0;
                for (byte b : bArrDecode) {
                    int i2 = 0;
                    while (i2 < 8) {
                        boolean z = true;
                        int i3 = i + 1;
                        if (((b >> ((byte) i2)) & 1) != 1) {
                            z = false;
                        }
                        bitSet.set(i, z);
                        i2++;
                        i = i3;
                    }
                }
                bitSetValueOf = bitSet;
            }
            this.a = bitSetValueOf;
        }
    }
}
