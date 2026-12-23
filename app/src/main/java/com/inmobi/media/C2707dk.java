package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.google.android.gms.common.api.internal.TC.NIUmUeJA;
import com.inmobi.ads.core.JI.hMPwF;
import java.io.File;
import java.io.FileOutputStream;
import java.util.UUID;

/* JADX INFO: renamed from: com.inmobi.media.dk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2707dk implements N0 {
    public final byte[] a;
    public final String b;

    @Override // com.inmobi.media.N0
    public final Object a() {
        byte[] bArr = this.a;
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
        com.dev47apps.obsdroidcam.N.m18273ixm(bitmapDecodeByteArray);
        return a(bitmapDecodeByteArray);
    }

    public C2707dk(String str, byte[] bArr) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bArr, "imageBytes");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, NIUmUeJA.wlTjmTZ);
        this.a = bArr;
        this.b = str;
    }

    public final String a(Bitmap bitmap) {
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, hMPwF.IAoAODBEhV);
        String str = string + ".jpg";
        File file = new File(this.b);
        if (!file.exists()) {
            file.mkdirs();
        }
        bitmap.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(new File(this.b + "/" + str)));
        return this.b + "/" + str;
    }
}
