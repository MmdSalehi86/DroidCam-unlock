package com.google.android.gms.common;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.common.internal.zaz;
import com.google.android.gms.dynamic.RemoteCreator;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public View f25157VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public View.OnClickListener f25158RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f25159EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f25160hKqkFVOX;

    @Retention(RetentionPolicy.SOURCE)
    public @interface ButtonSize {
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface ColorScheme {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        View.OnClickListener onClickListener = this.f25158RSAaY;
        if (onClickListener == null || view != this.f25157VOXoBRSAa) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i) {
        m27879zyhKqkFVOX(this.f25160hKqkFVOX, i);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.f25157VOXoBRSAa.setEnabled(z);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f25158RSAaY = onClickListener;
        View view = this.f25157VOXoBRSAa;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(Scope[] scopeArr) {
        m27879zyhKqkFVOX(this.f25160hKqkFVOX, this.f25159EcrQTnpuWeUz);
    }

    public void setSize(int i) {
        m27879zyhKqkFVOX(i, this.f25159EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m27878EcrQTnpuWeUzy(Context context) {
        View view = this.f25157VOXoBRSAa;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f25157VOXoBRSAa = zaz.m28617ixm(context, this.f25160hKqkFVOX, this.f25159EcrQTnpuWeUz);
        } catch (RemoteCreator.RemoteCreatorException unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i = this.f25160hKqkFVOX;
            int i2 = this.f25159EcrQTnpuWeUz;
            zaaa zaaaVar = new zaaa(context, null);
            zaaaVar.m28589zyhKqkFVOX(context.getResources(), i, i2);
            this.f25157VOXoBRSAa = zaaaVar;
        }
        addView(this.f25157VOXoBRSAa);
        this.f25157VOXoBRSAa.setEnabled(isEnabled());
        this.f25157VOXoBRSAa.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m27879zyhKqkFVOX(int i, int i2) {
        this.f25160hKqkFVOX = i;
        this.f25159EcrQTnpuWeUz = i2;
        m27878EcrQTnpuWeUzy(getContext());
    }
}
