package com.google.android.gms.measurement.internal;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzkw implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ String f48459VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ String f48460RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ Uri f48461EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzkx f48462LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ boolean f48463hKqkFVOX;

    public zzkw(zzkx zzkxVar, boolean z, Uri uri, String str, String str2) {
        this.f48463hKqkFVOX = z;
        this.f48461EcrQTnpuWeUz = uri;
        this.f48459VOXoBRSAa = str;
        this.f48460RSAaY = str2;
        Objects.requireNonNull(zzkxVar);
        this.f48462LdHgwGPDjtfZsNJM = zzkxVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bundle bundleM45605fZsNJMlCixm;
        Bundle bundleM45605fZsNJMlCixm2;
        zzkx zzkxVar = this.f48462LdHgwGPDjtfZsNJM;
        zzli zzliVar = zzkxVar.f48464hKqkFVOX;
        zzliVar.mo44836puWeUzyhK();
        String str = this.f48460RSAaY;
        Uri uri = this.f48461EcrQTnpuWeUz;
        try {
            zzib zzibVar = zzliVar.f48345zyhKqkFVOX;
            zzpo zzpoVarM45152LdHgwGPDjtfZsNJM = zzibVar.m45152LdHgwGPDjtfZsNJM();
            if (TextUtils.isEmpty(str)) {
                bundleM45605fZsNJMlCixm = null;
            } else if (str.contains("gclid") || str.contains("gbraid") || str.contains("utm_campaign") || str.contains("utm_source") || str.contains("utm_medium") || str.contains("utm_id") || str.contains("dclid") || str.contains("srsltid") || str.contains("sfmc_id")) {
                bundleM45605fZsNJMlCixm = zzpoVarM45152LdHgwGPDjtfZsNJM.m45605fZsNJMlCixm(Uri.parse("https://google.com/search?".concat(str)));
                if (bundleM45605fZsNJMlCixm != null) {
                    bundleM45605fZsNJMlCixm.putString("_cis", "referrer");
                }
            } else {
                zzpoVarM45152LdHgwGPDjtfZsNJM.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Activity created with data 'referrer' without required params");
                bundleM45605fZsNJMlCixm = null;
            }
            String str2 = this.f48459VOXoBRSAa;
            if (!this.f48463hKqkFVOX || (bundleM45605fZsNJMlCixm2 = zzibVar.m45152LdHgwGPDjtfZsNJM().m45605fZsNJMlCixm(uri)) == null) {
                zzibVar = zzibVar;
            } else {
                bundleM45605fZsNJMlCixm2.putString("_cis", "intent");
                if (!bundleM45605fZsNJMlCixm2.containsKey("gclid") && bundleM45605fZsNJMlCixm != null && bundleM45605fZsNJMlCixm.containsKey("gclid")) {
                    bundleM45605fZsNJMlCixm2.putString("_cer", String.format("gclid=%s", bundleM45605fZsNJMlCixm.getString("gclid")));
                }
                zzliVar.m45253ixm(str2, "_cmp", bundleM45605fZsNJMlCixm2);
                zzliVar.f48502OXoBRSAaYbL.m45658EcrQTnpuWeUzy(str2, bundleM45605fZsNJMlCixm2);
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            zzibVar.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Activity created with referrer", str);
            if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f48004x9b5a29ab)) {
                if (bundleM45605fZsNJMlCixm != null) {
                    zzliVar.m45253ixm(str2, "_cmp", bundleM45605fZsNJMlCixm);
                    zzliVar.f48502OXoBRSAaYbL.m45658EcrQTnpuWeUzy(str2, bundleM45605fZsNJMlCixm);
                } else {
                    zzibVar.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Referrer does not contain valid parameters", str);
                }
                zzliVar.m45276hKqkFVOX("auto", "_ldl", null, true);
                return;
            }
            if (!str.contains("gclid") || (!str.contains("utm_campaign") && !str.contains("utm_source") && !str.contains("utm_medium") && !str.contains("utm_term") && !str.contains("utm_content"))) {
                zzibVar.mo45150zyhKqkFVOX().m44927xm().m44911zyhKqkFVOX("Activity created with data 'referrer' without required params");
            } else {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                zzliVar.m45276hKqkFVOX("auto", "_ldl", str, true);
            }
        } catch (RuntimeException e) {
            zzkxVar.f48464hKqkFVOX.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Throwable caught in handleReferrerForOnActivityCreated", e);
        }
    }
}
