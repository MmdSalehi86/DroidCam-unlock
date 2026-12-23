package com.google.android.gms.ads.internal;

import android.os.RemoteException;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import com.google.android.gms.internal.ads.zzfma;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzo extends WebViewClient {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final /* synthetic */ zzs f24626zyhKqkFVOX;

    public zzo(zzs zzsVar) {
        Objects.requireNonNull(zzsVar);
        this.f24626zyhKqkFVOX = zzsVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        zzs zzsVar = this.f24626zyhKqkFVOX;
        if (zzsVar.m27390WeUzyhKqkFVO() != null) {
            try {
                zzsVar.m27390WeUzyhKqkFVO().mo26577kFVOXoBRSAaY(zzfma.m35795RSAaYb(1, null, null));
            } catch (RemoteException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e);
            }
        }
        zzs zzsVar2 = this.f24626zyhKqkFVOX;
        if (zzsVar2.m27390WeUzyhKqkFVO() != null) {
            try {
                zzsVar2.m27390WeUzyhKqkFVO().mo26578x6428a58a(0);
            } catch (RemoteException e2) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm("#007 Could not call remote method.", e2);
            }
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        zzs zzsVar = this.f24626zyhKqkFVOX;
        if (str.startsWith(zzsVar.m27388QTnpuWeUzyhK())) {
            return false;
        }
        boolean zStartsWith = str.startsWith("gmsg://noAdLoaded");
        String str2 = KLiisXuGtUW.BFiroE;
        if (zStartsWith) {
            if (zzsVar.m27390WeUzyhKqkFVO() != null) {
                try {
                    zzsVar.m27390WeUzyhKqkFVO().mo26577kFVOXoBRSAaY(zzfma.m35795RSAaYb(3, null, null));
                } catch (RemoteException e) {
                    int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm(str2, e);
                }
            }
            zzs zzsVar2 = this.f24626zyhKqkFVOX;
            if (zzsVar2.m27390WeUzyhKqkFVO() != null) {
                try {
                    zzsVar2.m27390WeUzyhKqkFVO().mo26578x6428a58a(3);
                } catch (RemoteException e2) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm(str2, e2);
                }
            }
            this.f24626zyhKqkFVOX.m27386RSAaY(0);
            return true;
        }
        if (str.startsWith("gmsg://scriptLoadFailed")) {
            zzs zzsVar3 = this.f24626zyhKqkFVOX;
            if (zzsVar3.m27390WeUzyhKqkFVO() != null) {
                try {
                    zzsVar3.m27390WeUzyhKqkFVO().mo26577kFVOXoBRSAaY(zzfma.m35795RSAaYb(1, null, null));
                } catch (RemoteException e3) {
                    int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm(str2, e3);
                }
            }
            zzs zzsVar4 = this.f24626zyhKqkFVOX;
            if (zzsVar4.m27390WeUzyhKqkFVO() != null) {
                try {
                    zzsVar4.m27390WeUzyhKqkFVO().mo26578x6428a58a(0);
                } catch (RemoteException e4) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm(str2, e4);
                }
            }
            this.f24626zyhKqkFVOX.m27386RSAaY(0);
            return true;
        }
        if (str.startsWith("gmsg://adResized")) {
            zzs zzsVar5 = this.f24626zyhKqkFVOX;
            if (zzsVar5.m27390WeUzyhKqkFVO() != null) {
                try {
                    zzsVar5.m27390WeUzyhKqkFVO().mo26576RSAaYb();
                } catch (RemoteException e5) {
                    int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm(str2, e5);
                }
            }
            zzs zzsVar6 = this.f24626zyhKqkFVOX;
            zzsVar6.m27386RSAaY(zzsVar6.m27391gwGPDjtfZsNJMl(str));
            return true;
        }
        if (str.startsWith("gmsg://")) {
            return true;
        }
        zzs zzsVar7 = this.f24626zyhKqkFVOX;
        if (zzsVar7.m27390WeUzyhKqkFVO() != null) {
            try {
                zzsVar7.m27390WeUzyhKqkFVO().mo26582jtfZsNJMlC();
                zzsVar7.m27390WeUzyhKqkFVO().mo26579ixm();
            } catch (RemoteException e6) {
                int i6 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27054lCixm(str2, e6);
            }
        }
        this.f24626zyhKqkFVOX.m27385EcrQTnpuWeUzy(str);
        return true;
    }
}
