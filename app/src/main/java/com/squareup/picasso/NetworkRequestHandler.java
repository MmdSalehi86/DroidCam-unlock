package com.squareup.picasso;

import android.net.NetworkInfo;
import com.dev47apps.obsdroidcam.AbstractC0195Cf;
import com.dev47apps.obsdroidcam.C0187Bf;
import com.dev47apps.obsdroidcam.C1250tf;
import com.dev47apps.obsdroidcam.UzyhKqkFVOXo;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
class NetworkRequestHandler extends RequestHandler {
    private static final String SCHEME_HTTP = "http";
    private static final String SCHEME_HTTPS = "https";
    private final Downloader downloader;
    private final Stats stats;

    public static class ContentLengthException extends IOException {
        public ContentLengthException(String str) {
            super(str);
        }
    }

    public static final class ResponseException extends IOException {
        final int code;
        final int networkPolicy;

        public ResponseException(int i, int i2) {
            super("HTTP " + i);
            this.code = i;
            this.networkPolicy = i2;
        }
    }

    public NetworkRequestHandler(Downloader downloader, Stats stats) {
        this.downloader = downloader;
        this.stats = stats;
    }

    private static C1250tf createRequest(Request request, int i) {
        UzyhKqkFVOXo uzyhKqkFVOXoM24863zyhKqkFVOX;
        if (i == 0) {
            uzyhKqkFVOXoM24863zyhKqkFVOX = null;
        } else if (NetworkPolicy.isOfflineOnly(i)) {
            uzyhKqkFVOXoM24863zyhKqkFVOX = UzyhKqkFVOXo.f22540EcrQTnpuWeU;
        } else {
            UzyhKqkFVOXo.zyhKqkFVOX zyhkqkfvox = new UzyhKqkFVOXo.zyhKqkFVOX();
            if (!NetworkPolicy.shouldReadFromDiskCache(i)) {
                zyhkqkfvox.m24861RSAaYb();
            }
            if (!NetworkPolicy.shouldWriteToDiskCache(i)) {
                zyhkqkfvox.m24865oBRSAaY();
            }
            uzyhKqkFVOXoM24863zyhKqkFVOX = zyhkqkfvox.m24863zyhKqkFVOX();
        }
        C1250tf.zyhKqkFVOX zyhkqkfvoxM21470lCixm = new C1250tf.zyhKqkFVOX().m21470lCixm(request.uri.toString());
        if (uzyhKqkFVOXoM24863zyhKqkFVOX != null) {
            zyhkqkfvoxM21470lCixm.m21475ixm(uzyhKqkFVOXoM24863zyhKqkFVOX);
        }
        return zyhkqkfvoxM21470lCixm.m21464EcrQTnpuWeUzy();
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean canHandleRequest(Request request) {
        String scheme = request.uri.getScheme();
        return SCHEME_HTTP.equals(scheme) || SCHEME_HTTPS.equals(scheme);
    }

    @Override // com.squareup.picasso.RequestHandler
    public int getRetryCount() {
        return 2;
    }

    @Override // com.squareup.picasso.RequestHandler
    public RequestHandler.Result load(Request request, int i) throws IOException {
        C0187Bf c0187BfLoad = this.downloader.load(createRequest(request, i));
        AbstractC0195Cf abstractC0195CfM17025zyhKqkFVOX = c0187BfLoad.m17025zyhKqkFVOX();
        if (!c0187BfLoad.m17024YbLdHgw()) {
            abstractC0195CfM17025zyhKqkFVOX.close();
            throw new ResponseException(c0187BfLoad.m17015lCixm(), request.networkPolicy);
        }
        Picasso.LoadedFrom loadedFrom = c0187BfLoad.m17011RSAaYb() == null ? Picasso.LoadedFrom.NETWORK : Picasso.LoadedFrom.DISK;
        if (loadedFrom == Picasso.LoadedFrom.DISK && abstractC0195CfM17025zyhKqkFVOX.contentLength() == 0) {
            abstractC0195CfM17025zyhKqkFVOX.close();
            throw new ContentLengthException("Received response with 0 content-length header.");
        }
        if (loadedFrom == Picasso.LoadedFrom.NETWORK && abstractC0195CfM17025zyhKqkFVOX.contentLength() > 0) {
            this.stats.dispatchDownloadFinished(abstractC0195CfM17025zyhKqkFVOX.contentLength());
        }
        return new RequestHandler.Result(abstractC0195CfM17025zyhKqkFVOX.source(), loadedFrom);
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean shouldRetry(boolean z, NetworkInfo networkInfo) {
        return networkInfo == null || networkInfo.isConnected();
    }

    @Override // com.squareup.picasso.RequestHandler
    public boolean supportsReplay() {
        return true;
    }
}
