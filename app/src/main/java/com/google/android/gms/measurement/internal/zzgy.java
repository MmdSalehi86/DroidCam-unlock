package com.google.android.gms.measurement.internal;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.google.android.gms.common.internal.Preconditions;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgy extends zzor {
    public zzgy(zzpf zzpfVar) {
        super(zzpfVar);
    }

    @Override // com.google.android.gms.measurement.internal.zzor
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo44655DjtfZs() {
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m44935RSAaYbLdHgwGP(zzh zzhVar, Map map, zzgv zzgvVar) {
        zzgy zzgyVar;
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        Preconditions.m28484qkFVOXoB(zzhVar);
        Preconditions.m28484qkFVOXoB(zzgvVar);
        zzot zzotVarM45512Cixm = this.f48736EcrQTnpuWeUzy.m45512Cixm();
        Uri.Builder builder = new Uri.Builder();
        Uri.Builder builderAppendQueryParameter = builder.scheme((String) zzfx.f47982jtfZsNJMlC.m44837EcrQTnpuWeUzy(null)).encodedAuthority((String) zzfx.f47985qkFVOXoBRSAaY.m44837EcrQTnpuWeUzy(null)).path("config/app/".concat(String.valueOf(zzhVar.m44993qkFVOXoB()))).appendQueryParameter("platform", "android");
        zzotVarM45512Cixm.f48345zyhKqkFVOX.m45141sNJMlCixm().m44674VOXoBRSAa();
        builderAppendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(130000L)).appendQueryParameter("runtime_version", "0");
        String string = builder.build().toString();
        try {
            URL url = new URI(string).toURL();
            zzgyVar = this;
            try {
                this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45106sNJMlCixm(new zzgx(zzgyVar, zzhVar.m44958AaYbLdH(), url, null, map, zzgvVar));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                zzgyVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to parse config URL. Not fetching. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(zzhVar.m44958AaYbLdH()), string);
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            zzgyVar = this;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m44936qkFVOXoB() {
        m45418fZsNJMl();
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f48345zyhKqkFVOX.mo45158oBRSAaY().getSystemService("connectivity");
        NetworkInfo activeNetworkInfo = null;
        if (connectivityManager != null) {
            try {
                activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            } catch (SecurityException unused) {
            }
        }
        return activeNetworkInfo != null && activeNetworkInfo.isConnected();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m44937zyhKq(String str, zzos zzosVar, com.google.android.gms.internal.measurement.zzib zzibVar, zzgv zzgvVar) {
        zzgy zzgyVar;
        String str2;
        mo44836puWeUzyhK();
        m45418fZsNJMl();
        try {
            URL url = new URI(zzosVar.m45424zyhKqkFVOX()).toURL();
            this.f48736EcrQTnpuWeUzy.m45507qkFVOXoBRSAaY();
            byte[] bArrM43228oBRSAaY = zzibVar.m43228oBRSAaY();
            zzgyVar = this;
            str2 = str;
            try {
                this.f48345zyhKqkFVOX.mo45126EcrQTnpuWeUzy().m45106sNJMlCixm(new zzgx(zzgyVar, str2, url, bArrM43228oBRSAaY, zzosVar.m45421EcrQTnpuWeUzy(), zzgvVar));
            } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused) {
                zzgyVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44910ixm("Failed to parse URL. Not uploading MeasurementBatch. appId", zzgt.m44916AaYbLdHgwGPDjtfZ(str2), zzosVar.m45424zyhKqkFVOX());
            }
        } catch (IllegalArgumentException | MalformedURLException | URISyntaxException unused2) {
            zzgyVar = this;
            str2 = str;
        }
    }
}
