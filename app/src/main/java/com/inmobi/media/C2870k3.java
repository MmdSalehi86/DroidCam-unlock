package com.inmobi.media;

import android.os.Message;

/* JADX INFO: renamed from: com.inmobi.media.k3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2870k3 implements InterfaceC3103t3 {
    public final /* synthetic */ HandlerC2974o3 a;

    public C2870k3(HandlerC2974o3 handlerC2974o3) {
        this.a = handlerC2974o3;
    }

    @Override // com.inmobi.media.InterfaceC3103t3
    public final void a(Z2 z2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z2, "click");
        HandlerC2974o3 handlerC2974o3 = this.a;
        Message messageObtain = Message.obtain();
        messageObtain.what = 4;
        messageObtain.obj = z2;
        handlerC2974o3.sendMessage(messageObtain);
    }

    @Override // com.inmobi.media.InterfaceC3103t3
    public final void a(Z2 z2, EnumC2822i6 enumC2822i6) {
        EnumC2822i6 enumC2822i7 = EnumC2822i6.d;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(z2, "click");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2822i7, "errorCode");
        E3 e3 = E3.a;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("E3", "access$getTAG$p(...)");
        String str = z2.b;
        E3.b(z2);
        this.a.b(z2);
    }
}
