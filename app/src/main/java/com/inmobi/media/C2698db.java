package com.inmobi.media;

/* JADX INFO: renamed from: com.inmobi.media.db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2698db extends AbstractC2749fb {
    public final int a;

    public C2698db(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2698db) && this.a == ((C2698db) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "InValid(errorCode=" + this.a + ")";
    }
}
