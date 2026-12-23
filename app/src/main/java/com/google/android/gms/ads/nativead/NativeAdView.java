package com.google.android.gms.ads.nativead;

import android.content.Context;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzfb;
import com.google.android.gms.ads.internal.util.client.zzo;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzblq;
import com.google.android.gms.internal.ads.zzbls;
import com.google.android.gms.internal.ads.zzbmi;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeAdView extends FrameLayout {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzbmi f24764EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final FrameLayout f24765hKqkFVOX;

    public NativeAdView(Context context) {
        super(context);
        this.f24765hKqkFVOX = m27594oBRSAaY(context);
        this.f24764EcrQTnpuWeUz = m27593jtfZsNJMlC();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        super.bringChildToFront(this.f24765hKqkFVOX);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(View view) {
        super.bringChildToFront(view);
        FrameLayout frameLayout = this.f24765hKqkFVOX;
        if (frameLayout != view) {
            super.bringChildToFront(frameLayout);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        zzbmi zzbmiVar = this.f24764EcrQTnpuWeUz;
        if (zzbmiVar != null) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29579xc5994df8)).booleanValue()) {
                try {
                    zzbmiVar.mo26843x4ee7de3e(ObjectWrapper.m28858xa7fb02d5(motionEvent));
                } catch (RemoteException e) {
                    zzo.m27052RSAaYb("Unable to call handleTouchEvent on delegate", e);
                }
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public AdChoicesView getAdChoicesView() {
        View viewM27592zyhKqkFVOX = m27592zyhKqkFVOX("3011");
        if (viewM27592zyhKqkFVOX instanceof AdChoicesView) {
            return (AdChoicesView) viewM27592zyhKqkFVOX;
        }
        return null;
    }

    public final View getAdvertiserView() {
        return m27592zyhKqkFVOX("3005");
    }

    public final View getBodyView() {
        return m27592zyhKqkFVOX("3004");
    }

    public final View getCallToActionView() {
        return m27592zyhKqkFVOX("3002");
    }

    public final View getHeadlineView() {
        return m27592zyhKqkFVOX("3001");
    }

    public final View getIconView() {
        return m27592zyhKqkFVOX("3003");
    }

    public final View getImageView() {
        return m27592zyhKqkFVOX("3008");
    }

    public final MediaView getMediaView() {
        View viewM27592zyhKqkFVOX = m27592zyhKqkFVOX("3010");
        if (viewM27592zyhKqkFVOX instanceof MediaView) {
            return (MediaView) viewM27592zyhKqkFVOX;
        }
        if (viewM27592zyhKqkFVOX == null) {
            return null;
        }
        zzo.m27057zyhKqkFVOX("View is not an instance of MediaView");
        return null;
    }

    public final View getPriceView() {
        return m27592zyhKqkFVOX("3007");
    }

    public final View getStarRatingView() {
        return m27592zyhKqkFVOX("3009");
    }

    public final View getStoreView() {
        return m27592zyhKqkFVOX("3006");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        zzbmi zzbmiVar = this.f24764EcrQTnpuWeUz;
        if (zzbmiVar == null) {
            return;
        }
        try {
            zzbmiVar.mo26846EcrQTnpuWeUzyhK(ObjectWrapper.m28858xa7fb02d5(view), i);
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Unable to call onVisibilityChanged on delegate", e);
        }
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        super.addView(this.f24765hKqkFVOX);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.f24765hKqkFVOX == view) {
            return;
        }
        super.removeView(view);
    }

    public void setAdChoicesView(AdChoicesView adChoicesView) {
        m27590RSAaYb("3011", adChoicesView);
    }

    public final void setAdvertiserView(View view) {
        m27590RSAaYb("3005", view);
    }

    public final void setBodyView(View view) {
        m27590RSAaYb("3004", view);
    }

    public final void setCallToActionView(View view) {
        m27590RSAaYb("3002", view);
    }

    public final void setClickConfirmingView(View view) {
        zzbmi zzbmiVar = this.f24764EcrQTnpuWeUz;
        if (zzbmiVar == null) {
            return;
        }
        try {
            zzbmiVar.mo26849zyhKqkFVO(ObjectWrapper.m28858xa7fb02d5(view));
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Unable to call setClickConfirmingView on delegate", e);
        }
    }

    public final void setHeadlineView(View view) {
        m27590RSAaYb("3001", view);
    }

    public final void setIconView(View view) {
        m27590RSAaYb("3003", view);
    }

    public final void setImageView(View view) {
        m27590RSAaYb("3008", view);
    }

    public final void setMediaView(MediaView mediaView) {
        m27590RSAaYb("3010", mediaView);
        if (mediaView == null) {
            return;
        }
        mediaView.m27549zyhKqkFVOX(new zzblq() { // from class: com.google.android.gms.ads.nativead.zzb
            @Override // com.google.android.gms.internal.ads.zzblq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final /* synthetic */ void mo27598zyhKqkFVOX(MediaContent mediaContent) {
                this.f24767zyhKqkFVOX.m27589EcrQTnpuWeUzy(mediaContent);
            }
        });
        mediaView.m27548EcrQTnpuWeUzy(new zzbls() { // from class: com.google.android.gms.ads.nativead.zza
            @Override // com.google.android.gms.internal.ads.zzbls
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final /* synthetic */ void mo27597zyhKqkFVOX(ImageView.ScaleType scaleType) {
                this.f24766zyhKqkFVOX.m27591ixm(scaleType);
            }
        });
    }

    public void setNativeAd(NativeAd nativeAd) {
        zzbmi zzbmiVar = this.f24764EcrQTnpuWeUz;
        if (zzbmiVar == null) {
            return;
        }
        try {
            zzbmiVar.mo26844xm((IObjectWrapper) nativeAd.mo27551RSAaYb());
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Unable to call setNativeAd on delegate", e);
        }
    }

    public final void setPriceView(View view) {
        m27590RSAaYb("3007", view);
    }

    public final void setStarRatingView(View view) {
        m27590RSAaYb("3009", view);
    }

    public final void setStoreView(View view) {
        m27590RSAaYb("3006", view);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m27589EcrQTnpuWeUzy(MediaContent mediaContent) {
        zzbmi zzbmiVar = this.f24764EcrQTnpuWeUz;
        if (zzbmiVar == null) {
            return;
        }
        try {
            if (mediaContent instanceof zzfb) {
                zzbmiVar.mo26847RSAaYbLdHgwGPDjt(((zzfb) mediaContent).m26834RSAaYb());
            } else if (mediaContent == null) {
                zzbmiVar.mo26847RSAaYbLdHgwGPDjt(null);
            } else {
                zzo.m27057zyhKqkFVOX("Use MediaContent provided by NativeAd.getMediaContent");
            }
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Unable to call setMediaContent on delegate", e);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m27590RSAaYb(String str, View view) {
        zzbmi zzbmiVar = this.f24764EcrQTnpuWeUz;
        if (zzbmiVar == null) {
            return;
        }
        try {
            zzbmiVar.mo26841uWeUzyhKqkFV(str, ObjectWrapper.m28858xa7fb02d5(view));
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Unable to call setAssetView on delegate", e);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m27591ixm(ImageView.ScaleType scaleType) {
        zzbmi zzbmiVar = this.f24764EcrQTnpuWeUz;
        if (zzbmiVar == null || scaleType == null) {
            return;
        }
        try {
            zzbmiVar.mo26848XoBRS(ObjectWrapper.m28858xa7fb02d5(scaleType));
        } catch (RemoteException e) {
            zzo.m27052RSAaYb("Unable to call setMediaViewImageScaleType on delegate", e);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final View m27592zyhKqkFVOX(String str) {
        zzbmi zzbmiVar = this.f24764EcrQTnpuWeUz;
        if (zzbmiVar != null) {
            try {
                IObjectWrapper iObjectWrapperMo26842zyhKq = zzbmiVar.mo26842zyhKq(str);
                if (iObjectWrapperMo26842zyhKq != null) {
                    return (View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo26842zyhKq);
                }
            } catch (RemoteException e) {
                zzo.m27052RSAaYb("Unable to call getAssetView on delegate", e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzbmi m27593jtfZsNJMlC() {
        if (isInEditMode()) {
            return null;
        }
        FrameLayout frameLayout = this.f24765hKqkFVOX;
        return zzay.m26556EcrQTnpuWeUzy().m26552oBRSAaY(frameLayout.getContext(), this, frameLayout);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final FrameLayout m27594oBRSAaY(Context context) {
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(frameLayout);
        return frameLayout;
    }
}
