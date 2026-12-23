package com.vungle.ads.internal.network;

import androidx.media3.extractor.flv.ME.GTuSOo;
import com.dev47apps.obsdroidcam.AaYbLdHgwGP;
import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.AbstractC0340Va;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.X7;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends AbstractC0195Cf {
    public final AbstractC0195Cf a;
    public final AaYbLdHgwGP b;
    public IOException c;

    public final void a(IOException iOException) {
        this.c = iOException;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
    public final long contentLength() {
        return this.a.contentLength();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
    public final X7 contentType() {
        return this.a.contentType();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC0195Cf
    public final AaYbLdHgwGP source() {
        return this.b;
    }

    public j(AbstractC0195Cf abstractC0195Cf) {
        N.m18278jtfZsNJMlC(abstractC0195Cf, GTuSOo.hby);
        this.a = abstractC0195Cf;
        this.b = AbstractC0340Va.m19196RSAaYb(new i(this, abstractC0195Cf.source()));
    }

    public final void a() throws IOException {
        IOException iOException = this.c;
        if (iOException != null) {
            throw iOException;
        }
    }
}
