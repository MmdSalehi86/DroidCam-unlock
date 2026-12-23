package com.google.android.gms.ads.interstitial;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.ResponseInfo;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.zzb;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbko;
import com.google.android.gms.internal.ads.zzbsl;
import com.google.android.gms.internal.ads.zzbzy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class InterstitialAd {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m27422EcrQTnpuWeUzy(final Context context, final String str, final AdRequest adRequest, final InterstitialAdLoadCallback interstitialAdLoadCallback) {
        Preconditions.m28489zyhKq(context, "Context cannot be null.");
        Preconditions.m28489zyhKq(str, "AdUnitId cannot be null.");
        Preconditions.m28489zyhKq(adRequest, "AdRequest cannot be null.");
        Preconditions.m28489zyhKq(interstitialAdLoadCallback, "LoadCallback cannot be null.");
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        zzbiq.m31383zyhKqkFVOX(context);
        if (((Boolean) zzbko.f30535lCixm.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29712XoBRSAaYbLdH)).booleanValue()) {
                zzb.f24343EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.google.android.gms.ads.interstitial.zza
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        InterstitialAdLoadCallback interstitialAdLoadCallback2 = interstitialAdLoadCallback;
                        AdRequest adRequest2 = adRequest;
                        Context context2 = context;
                        try {
                            new zzbsl(context2, str).m31705jtfZsNJMlC(adRequest2.m26382zyhKqkFVOX(), interstitialAdLoadCallback2);
                        } catch (IllegalStateException e) {
                            zzbzy.m32028ixm(context2).mo32036zyhKqkFVOX(e, "InterstitialAd.load");
                        }
                    }
                });
                return;
            }
        }
        new zzbsl(context, str).m31705jtfZsNJMlC(adRequest.m26382zyhKqkFVOX(), interstitialAdLoadCallback);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract void mo27423RSAaYb(boolean z);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public abstract void mo27424ixm(FullScreenContentCallback fullScreenContentCallback);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public abstract ResponseInfo mo27425zyhKqkFVOX();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public abstract void mo27426oBRSAaY(Activity activity);
}
