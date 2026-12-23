package com.inmobi.media;

import com.dev47apps.obsdroidcam.InterfaceC2087eUzyhKqkFVOX;
import java.util.HashMap;

/* JADX INFO: renamed from: com.inmobi.media.g7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2771g7 extends Pi {
    public final HashMap a;

    public C2771g7(HashMap map, int i) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "payload");
        this.a = map;
    }

    @Override // com.inmobi.media.Pi
    public final void a(InterfaceC2087eUzyhKqkFVOX interfaceC2087eUzyhKqkFVOX) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2087eUzyhKqkFVOX, "bufferedSink");
        interfaceC2087eUzyhKqkFVOX.writeUtf8(N3.a(this.a));
    }

    @Override // com.inmobi.media.Pi
    public final String a() {
        return "application/x-www-form-urlencoded";
    }

    public C2771g7(HashMap map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "payload");
        this.a = map;
    }
}
