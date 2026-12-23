package com.google.android.gms.internal.ads;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import java.io.File;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class zzcmh extends zzclf {
    public zzcmh(zzcku zzckuVar, zzbhp zzbhpVar, boolean z, zzekr zzekrVar) {
        super(zzckuVar, zzbhpVar, z, new zzbyf(zzckuVar, zzckuVar.mo32719VOXoBRSAaYb(), new zzbhx(zzckuVar.getContext())), null, zzekrVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public final WebResourceResponse m32833fZsNJMlCixm(WebView webView, String str, Map map) {
        String str2;
        if (!(webView instanceof zzcku)) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Tried to intercept request from a WebView that wasn't an AdWebView.");
            return null;
        }
        zzcku zzckuVar = (zzcku) webView;
        zzcdn zzcdnVar = this.f32044Cixm;
        if (zzcdnVar != null) {
            zzcdnVar.mo32162ixm(str, map, 1);
        }
        zzfzk.m36617zyhKqkFVOX();
        zzfzp zzfzpVar = zzfzp.f40297zyhKqkFVOX;
        if (!"mraid.js".equalsIgnoreCase(new File(str).getName())) {
            if (map == null) {
                map = Collections.EMPTY_MAP;
            }
            return super.m32741lCixm(str, map);
        }
        if (zzckuVar.mo32722tfZsNJMlCixm() != null) {
            zzckuVar.mo32722tfZsNJMlCixm().mo32764YbLdHgw();
        }
        if (zzckuVar.mo32708YbLdHgw().m32857qkFVOXoBRSAaY()) {
            str2 = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30151HgwGPDjtfZsNJMl);
        } else if (zzckuVar.mo32694ZsNJMlCixm()) {
            str2 = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29648LdHgwGPDj);
        } else {
            str2 = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30227bLdHgwGPDjtfZs);
        }
        com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
        return com.google.android.gms.ads.internal.util.zzs.m27269EcrQTnpuW(zzckuVar.getContext(), zzckuVar.mo32491RSAaYbLdHgwGP().f24340hKqkFVOX, str2);
    }
}
