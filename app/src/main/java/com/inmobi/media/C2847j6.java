package com.inmobi.media;

import com.dev47apps.obsdroidcam.C0100;

/* JADX INFO: renamed from: com.inmobi.media.j6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2847j6 implements InterfaceC2650bf {
    public final EnumC2822i6 a;
    public final C0100 b;

    public C2847j6(String str, EnumC2822i6 enumC2822i6) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(enumC2822i6, "errorCode");
        this.a = enumC2822i6;
        this.b = C0100.f23352LdHgwGPDjtfZsNJM;
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final Object a() {
        return null;
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final We b() {
        return new We(0L, com.dev47apps.obsdroidcam.V4.m19188oBRSAaY(), 0, "");
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final int c() {
        return this.a.a;
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final C0100 d() {
        return this.b;
    }

    @Override // com.inmobi.media.InterfaceC2650bf
    public final String e() {
        return this.a.name();
    }
}
