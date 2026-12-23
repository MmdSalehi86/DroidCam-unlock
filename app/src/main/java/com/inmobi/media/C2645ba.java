package com.inmobi.media;

import java.util.UUID;

/* JADX INFO: renamed from: com.inmobi.media.ba, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C2645ba extends AbstractC2947n2 {
    public final String e;
    public final String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2645ba(String str, String str2, String str3, String str4) {
        super(str3, str4);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "eventId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "componentType");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "eventType");
        this.e = str;
        this.f = str2;
    }

    public final String toString() {
        return this.a + "@" + this.f + " ";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2645ba(String str, String str2, String str3) {
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        this(string, str, str2, str3);
    }
}
