package com.inmobi.media;

/* JADX INFO: loaded from: classes3.dex */
public final class Pg extends AbstractC3124to {
    public final int a;

    public Pg(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Pg) && this.a == ((Pg) obj).a;
    }

    public final int hashCode() {
        return this.a;
    }

    public final String toString() {
        return "PollingVisibilityTrackerConfig(pollingIntervalInMillis=" + this.a + ")";
    }
}
