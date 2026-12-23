package com.google.android.gms.ads;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzek;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbko;
import com.google.android.gms.internal.ads.zzbzy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseAdView extends ViewGroup {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzek f23886hKqkFVOX;

    public BaseAdView(Context context, int i) {
        super(context);
        this.f23886hKqkFVOX = new zzek(this, i);
    }

    public AdListener getAdListener() {
        return this.f23886hKqkFVOX.m26791lCixm();
    }

    public AdSize getAdSize() {
        return this.f23886hKqkFVOX.m26789fZsNJMl();
    }

    public String getAdUnitId() {
        return this.f23886hKqkFVOX.m26787DjtfZs();
    }

    public OnPaidEventListener getOnPaidEventListener() {
        return this.f23886hKqkFVOX.m26793RSAaY();
    }

    public long getPlacementId() {
        return this.f23886hKqkFVOX.m26801EcrQTnpuWeUz();
    }

    public ResponseInfo getResponseInfo() {
        return this.f23886hKqkFVOX.m26807AaYbLdHgwGPDjtfZ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            return;
        }
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        int i5 = ((i3 - i) - measuredWidth) / 2;
        int i6 = ((i4 - i2) - measuredHeight) / 2;
        childAt.layout(i5, i6, measuredWidth + i5, measuredHeight + i6);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        AdSize adSize;
        int iM26386EcrQTnpuWeUzy;
        int measuredWidth = 0;
        View childAt = getChildAt(0);
        if (childAt == null || childAt.getVisibility() == 8) {
            try {
                adSize = getAdSize();
            } catch (NullPointerException e) {
                zzo.m27052RSAaYb("Unable to retrieve ad size.", e);
                adSize = null;
            }
            if (adSize != null) {
                Context context = getContext();
                int iM26400oBRSAaY = adSize.m26400oBRSAaY(context);
                iM26386EcrQTnpuWeUzy = adSize.m26386EcrQTnpuWeUzy(context);
                measuredWidth = iM26400oBRSAaY;
            } else {
                iM26386EcrQTnpuWeUzy = 0;
            }
        } else {
            measureChild(childAt, i, i2);
            measuredWidth = childAt.getMeasuredWidth();
            iM26386EcrQTnpuWeUzy = childAt.getMeasuredHeight();
        }
        setMeasuredDimension(View.resolveSize(Math.max(measuredWidth, getSuggestedMinimumWidth()), i), View.resolveSize(Math.max(iM26386EcrQTnpuWeUzy, getSuggestedMinimumHeight()), i2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setAdListener(AdListener adListener) {
        zzek zzekVar = this.f23886hKqkFVOX;
        zzekVar.m26810zyhKqkFVOX(adListener);
        if (adListener == 0) {
            zzekVar.m26809OXoBRSAaYbL(null);
            return;
        }
        if (adListener instanceof com.google.android.gms.ads.internal.client.zza) {
            zzekVar.m26809OXoBRSAaYbL((com.google.android.gms.ads.internal.client.zza) adListener);
        }
        if (adListener instanceof AppEventListener) {
            zzekVar.m26808xm((AppEventListener) adListener);
        }
    }

    public void setAdSize(AdSize adSize) {
        this.f23886hKqkFVOX.m26796DjtfZsNJMl(adSize);
    }

    public void setAdUnitId(String str) {
        this.f23886hKqkFVOX.m26794lCixm(str);
    }

    public void setOnPaidEventListener(OnPaidEventListener onPaidEventListener) {
        this.f23886hKqkFVOX.m26813hKqkFVOX(onPaidEventListener);
    }

    public void setPlacementId(long j) {
        this.f23886hKqkFVOX.m26792VOXoBRSAa(j);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m26409EcrQTnpuWeUzy(final AdRequest adRequest) {
        Preconditions.m28490jtfZsNJMlC("#008 Must be called on the main UI thread.");
        zzbiq.m31383zyhKqkFVOX(getContext());
        if (((Boolean) zzbko.f30540jtfZsNJMlC.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29712XoBRSAaYbLdH)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.google.android.gms.ads.zzd
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        AdRequest adRequest2 = adRequest;
                        BaseAdView baseAdView = this.f25063hKqkFVOX;
                        try {
                            baseAdView.f23886hKqkFVOX.m26806zyhKq(adRequest2.f23861zyhKqkFVOX);
                        } catch (IllegalStateException e) {
                            zzbzy.m32028ixm(baseAdView.getContext()).mo32036zyhKqkFVOX(e, "BaseAdView.loadAd");
                        }
                    }
                });
                return;
            }
        }
        this.f23886hKqkFVOX.m26806zyhKq(adRequest.f23861zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m26410RSAaYb() {
        zzbiq.m31383zyhKqkFVOX(getContext());
        if (((Boolean) zzbko.f30537puWeUzyhK.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29825bLdHgwGPDjtfZsNJMl)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.google.android.gms.ads.zzf
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        BaseAdView baseAdView = this.f25065hKqkFVOX;
                        try {
                            baseAdView.f23886hKqkFVOX.m26790EcrQTnpuWeU();
                        } catch (IllegalStateException e) {
                            zzbzy.m32028ixm(baseAdView.getContext()).mo32036zyhKqkFVOX(e, "BaseAdView.resume");
                        }
                    }
                });
                return;
            }
        }
        this.f23886hKqkFVOX.m26790EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m26411ixm() {
        zzbiq.m31383zyhKqkFVOX(getContext());
        if (((Boolean) zzbko.f30541qkFVOXoBRSAaY.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29992kFVOXoBRSAaY)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.google.android.gms.ads.zze
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        BaseAdView baseAdView = this.f25064hKqkFVOX;
                        try {
                            baseAdView.f23886hKqkFVOX.m26797RSAaYbLdHgwGP();
                        } catch (IllegalStateException e) {
                            zzbzy.m32028ixm(baseAdView.getContext()).mo32036zyhKqkFVOX(e, "BaseAdView.pause");
                        }
                    }
                });
                return;
            }
        }
        this.f23886hKqkFVOX.m26797RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m26412zyhKqkFVOX() {
        zzbiq.m31383zyhKqkFVOX(getContext());
        if (((Boolean) zzbko.f30542oBRSAaY.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30066YbLdHgwGPDjtfZ)).booleanValue()) {
                com.google.android.gms.ads.internal.util.client.zzb.f24343EcrQTnpuWeUzy.execute(new Runnable() { // from class: com.google.android.gms.ads.zzg
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        BaseAdView baseAdView = this.f25066hKqkFVOX;
                        try {
                            baseAdView.f23886hKqkFVOX.m26802puWeUzyhK();
                        } catch (IllegalStateException e) {
                            zzbzy.m32028ixm(baseAdView.getContext()).mo32036zyhKqkFVOX(e, "BaseAdView.destroy");
                        }
                    }
                });
                return;
            }
        }
        this.f23886hKqkFVOX.m26802puWeUzyhK();
    }
}
