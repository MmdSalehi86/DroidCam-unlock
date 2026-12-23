package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.g6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2770g6 {
    public static EnumC2822i6 a(int i) {
        if (400 <= i && 500 > i) {
            return EnumC2822i6.f;
        }
        if (200 < i && 300 > i) {
            return EnumC2822i6.g;
        }
        EnumC2822i6 enumC2822i6 = (EnumC2822i6) EnumC2822i6.c.get(i);
        return enumC2822i6 == null ? EnumC2822i6.d : enumC2822i6;
    }
}
