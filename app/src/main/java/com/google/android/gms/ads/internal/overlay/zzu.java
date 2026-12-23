package com.google.android.gms.ads.internal.overlay;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbiq;

/* JADX INFO: loaded from: classes2.dex */
public final class zzu extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzah f24324EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final ImageButton f24325hKqkFVOX;

    public zzu(Context context, zzt zztVar, zzah zzahVar) {
        super(context);
        this.f24324EcrQTnpuWeUz = zzahVar;
        setOnClickListener(this);
        ImageButton imageButton = new ImageButton(context);
        this.f24325hKqkFVOX = imageButton;
        m26973ixm();
        imageButton.setBackgroundColor(0);
        imageButton.setOnClickListener(this);
        zzay.m26560zyhKqkFVOX();
        int iM27012oBRSAaY = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, zztVar.f24323zyhKqkFVOX);
        zzay.m26560zyhKqkFVOX();
        int iM27012oBRSAaY2 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, 0);
        zzay.m26560zyhKqkFVOX();
        int iM27012oBRSAaY3 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, zztVar.f24320EcrQTnpuWeUzy);
        zzay.m26560zyhKqkFVOX();
        imageButton.setPadding(iM27012oBRSAaY, iM27012oBRSAaY2, iM27012oBRSAaY3, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, zztVar.f24322ixm));
        imageButton.setContentDescription("Interstitial close button");
        zzay.m26560zyhKqkFVOX();
        int iM27012oBRSAaY4 = com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, zztVar.f24321RSAaYb + zztVar.f24323zyhKqkFVOX + zztVar.f24320EcrQTnpuWeUzy);
        zzay.m26560zyhKqkFVOX();
        addView(imageButton, new FrameLayout.LayoutParams(iM27012oBRSAaY4, com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, zztVar.f24321RSAaYb + zztVar.f24322ixm), 17));
        long jLongValue = ((Long) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30283ZsNJMlCi)).longValue();
        if (jLongValue <= 0) {
            return;
        }
        zzs zzsVar = ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29730xm)).booleanValue() ? new zzs(this) : null;
        imageButton.setAlpha(0.0f);
        imageButton.animate().alpha(1.0f).setDuration(jLongValue).setListener(zzsVar);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        zzah zzahVar = this.f24324EcrQTnpuWeUz;
        if (zzahVar != null) {
            zzahVar.mo26927qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ ImageButton m26972EcrQTnpuWeUzy() {
        return this.f24325hKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m26973ixm() {
        String str = (String) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30307hKqkFVOX);
        if (TextUtils.isEmpty(str) || "default".equals(str)) {
            this.f24325hKqkFVOX.setImageResource(R.drawable.btn_dialog);
            return;
        }
        Resources resourcesM32267lCixm = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32267lCixm();
        if (resourcesM32267lCixm == null) {
            this.f24325hKqkFVOX.setImageResource(R.drawable.btn_dialog);
            return;
        }
        Drawable drawable = null;
        try {
            if ("white".equals(str)) {
                drawable = resourcesM32267lCixm.getDrawable(com.google.android.gms.ads.impl.R.drawable.admob_close_button_white_circle_black_cross);
            } else if ("black".equals(str)) {
                drawable = resourcesM32267lCixm.getDrawable(com.google.android.gms.ads.impl.R.drawable.admob_close_button_black_circle_white_cross);
            }
        } catch (Resources.NotFoundException unused) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Close button resource not found, falling back to default.");
        }
        if (drawable == null) {
            this.f24325hKqkFVOX.setImageResource(R.drawable.btn_dialog);
            return;
        }
        ImageButton imageButton = this.f24325hKqkFVOX;
        imageButton.setImageDrawable(drawable);
        imageButton.setScaleType(ImageView.ScaleType.CENTER);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m26974zyhKqkFVOX(boolean z) {
        if (!z) {
            this.f24325hKqkFVOX.setVisibility(0);
            return;
        }
        ImageButton imageButton = this.f24325hKqkFVOX;
        imageButton.setVisibility(8);
        if (((Long) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30283ZsNJMlCi)).longValue() > 0) {
            imageButton.animate().cancel();
            imageButton.clearAnimation();
        }
    }
}
