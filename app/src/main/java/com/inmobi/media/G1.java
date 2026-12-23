package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: classes3.dex */
public final class G1 extends Handler {
    public boolean a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G1(Looper looper) {
        super(looper);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(looper, "looper");
        this.a = true;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(message, "msg");
        int i = message.what;
        if (i == 1001 && this.a) {
            this.a = false;
            I1.a(false);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("I1", "access$getTAG$p(...)");
        } else {
            if (i != 1002 || this.a) {
                return;
            }
            this.a = true;
            I1.a(true);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("I1", "access$getTAG$p(...)");
        }
    }
}
