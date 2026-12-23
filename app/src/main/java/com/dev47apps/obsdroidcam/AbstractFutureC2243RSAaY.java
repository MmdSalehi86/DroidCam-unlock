package com.dev47apps.obsdroidcam;

import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㠊Î㠢Ôㅻý㟡RᎾSᮃA㡙Ñ㚷a㟉êᦍãㆢæṬY㯈Ð, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractFutureC2243RSAaY extends AbstractC2593YbLdHgwGPDjt implements Future {
    public boolean cancel(boolean z) {
        return mo22230oBRSAaY().cancel(z);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return mo22230oBRSAaY().get();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return mo22230oBRSAaY().isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return mo22230oBRSAaY().isDone();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public abstract Future mo22230oBRSAaY();

    @Override // java.util.concurrent.Future
    public Object get(long j, TimeUnit timeUnit) {
        return mo22230oBRSAaY().get(j, timeUnit);
    }
}
