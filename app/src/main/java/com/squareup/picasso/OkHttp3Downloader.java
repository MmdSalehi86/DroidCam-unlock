package com.squareup.picasso;

import android.content.Context;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C0333Ua;
import com.dev47apps.obsdroidcam.C1250tf;
import com.dev47apps.obsdroidcam.C1869x8c2bc7ca;
import com.dev47apps.obsdroidcam.InterfaceC2377fZsNJMl;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class OkHttp3Downloader implements Downloader {
    private final C1869x8c2bc7ca cache;
    final InterfaceC2377fZsNJMl.zyhKqkFVOX client;
    private boolean sharedClient;

    public OkHttp3Downloader(Context context) {
        this(Utils.createDefaultCacheDir(context));
    }

    @Override // com.squareup.picasso.Downloader
    public C0187Bf load(C1250tf c1250tf) throws IOException {
        return this.client.mo18975zyhKqkFVOX(c1250tf).execute();
    }

    @Override // com.squareup.picasso.Downloader
    public void shutdown() {
        C1869x8c2bc7ca c1869x8c2bc7ca;
        if (this.sharedClient || (c1869x8c2bc7ca = this.cache) == null) {
            return;
        }
        try {
            c1869x8c2bc7ca.close();
        } catch (IOException unused) {
        }
    }

    public OkHttp3Downloader(File file) {
        this(file, Utils.calculateDiskCacheSize(file));
    }

    public OkHttp3Downloader(Context context, long j) {
        this(Utils.createDefaultCacheDir(context), j);
    }

    public OkHttp3Downloader(File file, long j) {
        this(new C0333Ua.zyhKqkFVOX().m18991RSAaYb(new C1869x8c2bc7ca(file, j)).m19017ixm());
        this.sharedClient = false;
    }

    public OkHttp3Downloader(C0333Ua c0333Ua) {
        this.sharedClient = true;
        this.client = c0333Ua;
        this.cache = c0333Ua.m18979jtfZsNJMlC();
    }

    public OkHttp3Downloader(InterfaceC2377fZsNJMl.zyhKqkFVOX zyhkqkfvox) {
        this.sharedClient = true;
        this.client = zyhkqkfvox;
        this.cache = null;
    }
}
