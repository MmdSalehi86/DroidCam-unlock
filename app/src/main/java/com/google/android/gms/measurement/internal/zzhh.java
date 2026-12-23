package com.google.android.gms.measurement.internal;

import android.content.ServiceConnection;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzhh implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzhi f48176VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ ServiceConnection f48177EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.internal.measurement.zzbq f48178hKqkFVOX;

    public zzhh(zzhi zzhiVar, com.google.android.gms.internal.measurement.zzbq zzbqVar, ServiceConnection serviceConnection) {
        this.f48178hKqkFVOX = zzbqVar;
        this.f48177EcrQTnpuWeUz = serviceConnection;
        Objects.requireNonNull(zzhiVar);
        this.f48176VOXoBRSAa = zzhiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleMo42323RSAaYbLdHg;
        zzhi zzhiVar = this.f48176VOXoBRSAa;
        zzhj zzhjVar = zzhiVar.f48179EcrQTnpuWeUz;
        zzib zzibVar = zzhjVar.f48181zyhKqkFVOX;
        zzibVar.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        Bundle bundle = new Bundle();
        String strM45057zyhKqkFVOX = zzhiVar.m45057zyhKqkFVOX();
        bundle.putString("package_name", strM45057zyhKqkFVOX);
        try {
            bundleMo42323RSAaYbLdHg = this.f48178hKqkFVOX.mo42323RSAaYbLdHg(bundle);
            if (bundleMo42323RSAaYbLdHg == null) {
                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Install Referrer Service returned a null response");
                bundleMo42323RSAaYbLdHg = null;
            }
        } catch (Exception e) {
            zzhjVar.f48181zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Exception occurred while retrieving the Install Referrer", e.getMessage());
        }
        zzib zzibVar2 = zzhjVar.f48181zyhKqkFVOX;
        zzibVar2.mo45126EcrQTnpuWeUzy().mo44836puWeUzyhK();
        zzib.m45125zyhKqkFVOX();
        if (bundleMo42323RSAaYbLdHg != null) {
            long j = bundleMo42323RSAaYbLdHg.getLong("install_begin_timestamp_seconds", 0L) * 1000;
            if (j == 0) {
                zzibVar2.mo45150zyhKqkFVOX().m44928OXoBRSAaYbL().m44911zyhKqkFVOX("Service response is missing Install Referrer install timestamp");
            } else {
                String string = bundleMo42323RSAaYbLdHg.getString("install_referrer");
                if (string == null || string.isEmpty()) {
                    zzibVar2.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("No referrer defined in Install Referrer response");
                } else {
                    zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("InstallReferrer API result", string);
                    Bundle bundleM45605fZsNJMlCixm = zzibVar2.m45152LdHgwGPDjtfZsNJM().m45605fZsNJMlCixm(Uri.parse("?".concat(string)));
                    if (bundleM45605fZsNJMlCixm == null) {
                        zzibVar2.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("No campaign params defined in Install Referrer result");
                    } else {
                        List listAsList = Arrays.asList(((String) zzfx.f47913xb6ca75cb.m44837EcrQTnpuWeUzy(null)).split(","));
                        Iterator<String> it = bundleM45605fZsNJMlCixm.keySet().iterator();
                        while (it.hasNext()) {
                            if (listAsList.contains(it.next())) {
                                long j2 = bundleMo42323RSAaYbLdHg.getLong("referrer_click_timestamp_server_seconds", 0L) * 1000;
                                if (j2 <= 0) {
                                    break;
                                }
                                bundleM45605fZsNJMlCixm.putLong("click_timestamp", j2);
                                break;
                            }
                        }
                        if (j == zzibVar2.m45154AaYbLdHgwGPDjtfZ().f48171qkFVOXoBRSAaY.m45036zyhKqkFVOX()) {
                            zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44911zyhKqkFVOX("Logging Install Referrer campaign from module while it may have already been logged.");
                        }
                        if (zzibVar2.m45157qkFVOXoBRSAaY()) {
                            zzibVar2.m45154AaYbLdHgwGPDjtfZ().f48171qkFVOXoBRSAaY.m45035EcrQTnpuWeUzy(j);
                            zzibVar2.mo45150zyhKqkFVOX().m44922sNJMlCixm().m44908EcrQTnpuWeUzy("Logging Install Referrer campaign from gmscore with ", "referrer API v2");
                            bundleM45605fZsNJMlCixm.putString("_cis", "referrer API v2");
                            zzibVar2.m45136RSAaY().m45242sNJMlCixm("auto", "_cmp", bundleM45605fZsNJMlCixm, strM45057zyhKqkFVOX);
                        }
                    }
                }
            }
        }
        ConnectionTracker.m28709EcrQTnpuWeUzy().m28714ixm(zzibVar2.mo45158oBRSAaY(), this.f48177EcrQTnpuWeUz);
    }
}
