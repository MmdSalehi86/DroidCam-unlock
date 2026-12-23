package com.google.ads.mediation.inmobi;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.google.ads.mediation.inmobi.renderers.InMobiNativeAd;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import com.inmobi.media.ads.nativeAd.MediaView;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class InMobiUnifiedNativeAdMapper extends UnifiedNativeAdMapper {

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean f23729zyhKq;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final MediationAdLoadCallback f23730YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final InMobiNativeWrapper f23731sNJMlCixm;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final InMobiNativeAd f23732Cixm;

    public InMobiUnifiedNativeAdMapper(InMobiNativeWrapper inMobiNativeWrapper, Boolean bool, MediationAdLoadCallback mediationAdLoadCallback, InMobiNativeAd inMobiNativeAd) {
        this.f23731sNJMlCixm = inMobiNativeWrapper;
        this.f23729zyhKq = bool.booleanValue();
        this.f23730YbLdHgwGPDjtfZsN = mediationAdLoadCallback;
        this.f23732Cixm = inMobiNativeAd;
        m27515zyhKqkFVO(true);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m26237zyhKq(Context context) {
        if (this.f23731sNJMlCixm.m26229oBRSAaY() != null) {
            m27541hKqkFVOX(this.f23731sNJMlCixm.m26229oBRSAaY());
        }
        if (this.f23731sNJMlCixm.m26215EcrQTnpuWeUzy() != null) {
            m27535xm(this.f23731sNJMlCixm.m26215EcrQTnpuWeUzy());
        }
        if (this.f23731sNJMlCixm.m26224zyhKqkFVOX() != null) {
            m27519sNJMlCixm(this.f23731sNJMlCixm.m26224zyhKqkFVOX());
        }
        if (this.f23731sNJMlCixm.m26227jtfZsNJMlC() != null) {
            m27516lCixm(this.f23731sNJMlCixm.m26227jtfZsNJMlC());
        }
        m27518ZsNJMlCixm(Double.valueOf(this.f23731sNJMlCixm.m26217RSAaYb()));
        MediaView mediaViewM26228qkFVOXoBRSAaY = this.f23731sNJMlCixm.m26228qkFVOXoBRSAaY();
        if (mediaViewM26228qkFVOXoBRSAaY != null) {
            m27531LdHgwGPDjtfZsNJM(mediaViewM26228qkFVOXoBRSAaY);
        }
        m27533AaYbLdHgwGPDjtfZ(this.f23731sNJMlCixm.m26223puWeUzyhK().booleanValue());
        if (this.f23731sNJMlCixm.m26222ixm() != null) {
            try {
                URL url = new URL(this.f23731sNJMlCixm.m26222ixm());
                final Uri uri = Uri.parse(url.toURI().toString());
                HashMap map = new HashMap();
                if (this.f23729zyhKq) {
                    m27526EcrQTnpuWeUz(new InMobiNativeMappedImage(null, uri, 1.0d));
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new InMobiNativeMappedImage(new ColorDrawable(0), null, 1.0d));
                    m27513VOXoBRSAa(arrayList);
                } else {
                    map.put("icon_key", url);
                }
                if (!this.f23729zyhKq) {
                    new ImageDownloaderAsyncTask(new ImageDownloaderAsyncTask.DrawableDownloadListener() { // from class: com.google.ads.mediation.inmobi.InMobiUnifiedNativeAdMapper.1
                        @Override // com.google.ads.mediation.inmobi.ImageDownloaderAsyncTask.DrawableDownloadListener
                        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                        public void mo26160EcrQTnpuWeUzy() {
                            AdError adErrorM26193zyhKqkFVOX = InMobiConstants.m26193zyhKqkFVOX(109, "InMobi SDK failed to download native ad image assets.");
                            Log.w(InMobiMediationAdapter.TAG, adErrorM26193zyhKqkFVOX.toString());
                            InMobiUnifiedNativeAdMapper.this.f23730YbLdHgwGPDjtfZsN.mo27438zyhKqkFVOX(adErrorM26193zyhKqkFVOX);
                        }

                        @Override // com.google.ads.mediation.inmobi.ImageDownloaderAsyncTask.DrawableDownloadListener
                        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                        public void mo26161zyhKqkFVOX(HashMap map2) {
                            Drawable drawable = (Drawable) map2.get("icon_key");
                            InMobiUnifiedNativeAdMapper.this.m27526EcrQTnpuWeUz(new InMobiNativeMappedImage(drawable, uri, 1.0d));
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(new InMobiNativeMappedImage(new ColorDrawable(0), null, 1.0d));
                            InMobiUnifiedNativeAdMapper.this.m27513VOXoBRSAa(arrayList2);
                            if (drawable != null && InMobiUnifiedNativeAdMapper.this.f23730YbLdHgwGPDjtfZsN != null) {
                                InMobiUnifiedNativeAdMapper.this.f23732Cixm.f23746RSAaY = (MediationNativeAdCallback) InMobiUnifiedNativeAdMapper.this.f23730YbLdHgwGPDjtfZsN.onSuccess(InMobiUnifiedNativeAdMapper.this);
                            } else {
                                AdError adErrorM26193zyhKqkFVOX = InMobiConstants.m26193zyhKqkFVOX(109, "InMobi SDK failed to download native ad image assets.");
                                Log.w(InMobiMediationAdapter.TAG, adErrorM26193zyhKqkFVOX.toString());
                                InMobiUnifiedNativeAdMapper.this.f23730YbLdHgwGPDjtfZsN.mo27438zyhKqkFVOX(adErrorM26193zyhKqkFVOX);
                            }
                        }
                    }).execute(map);
                    return;
                }
                MediationAdLoadCallback mediationAdLoadCallback = this.f23730YbLdHgwGPDjtfZsN;
                if (mediationAdLoadCallback != null) {
                    this.f23732Cixm.f23746RSAaY = (MediationNativeAdCallback) mediationAdLoadCallback.onSuccess(this);
                }
            } catch (MalformedURLException | URISyntaxException e) {
                AdError adErrorM26193zyhKqkFVOX = InMobiConstants.m26193zyhKqkFVOX(108, e.getLocalizedMessage());
                Log.w(InMobiMediationAdapter.TAG, adErrorM26193zyhKqkFVOX.toString());
                this.f23730YbLdHgwGPDjtfZsN.mo27438zyhKqkFVOX(adErrorM26193zyhKqkFVOX);
            }
        }
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void mo26238XoBRSAaYbLdHgw(View view) {
        this.f23731sNJMlCixm.m26220RSAaYbLdHgwGP();
    }

    @Override // com.google.android.gms.ads.mediation.UnifiedNativeAdMapper
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void mo26239Cixm(View view, Map map, Map map2) {
        m27540jtfZsNJMlC(true);
        View view2 = (View) map.get("3001");
        View view3 = (View) map.get("3004");
        View view4 = (View) map.get("3003");
        View view5 = (View) map.get("3002");
        View view6 = (View) map.get("3005");
        View view7 = (View) map.get("3009");
        InMobiNativeViewData.Builder builder = new InMobiNativeViewData.Builder((ViewGroup) view);
        if (view2 != null) {
            builder.setTitleView(view2);
        }
        if (view3 != null) {
            builder.setDescriptionView(view3);
        }
        if (view4 instanceof ImageView) {
            builder.setIconView((ImageView) view4);
        }
        if (view5 != null) {
            builder.setCTAView(view5);
        }
        if (view6 != null) {
            builder.setAdvertiserView(view6);
        }
        if (view7 != null) {
            builder.setRatingView(view7);
        }
        this.f23731sNJMlCixm.m26225YbLdHgwGPDjtfZsN(builder.build());
    }
}
