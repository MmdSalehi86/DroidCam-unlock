package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC2237xd714511d;
import com.dev47apps.obsdroidcam.F8;

/* JADX INFO: loaded from: classes2.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final TimeInterpolator f49523VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f49524RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Button f49525EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public TextView f49526hKqkFVOX;

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f49523VOXoBRSAa = F8.m17443qkFVOXoBRSAaY(context, AbstractC0844ke.motionEasingEmphasizedInterpolator, AbstractC2237xd714511d.f22985EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static void m46383zyhKqkFVOX(View view, int i, int i2) {
        if (view.isPaddingRelative()) {
            view.setPaddingRelative(view.getPaddingStart(), i, view.getPaddingEnd(), i2);
        } else {
            view.setPadding(view.getPaddingLeft(), i, view.getPaddingRight(), i2);
        }
    }

    public Button getActionView() {
        return this.f49525EcrQTnpuWeUz;
    }

    public TextView getMessageView() {
        return this.f49526hKqkFVOX;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f49526hKqkFVOX = (TextView) findViewById(AbstractC1024oe.snackbar_text);
        this.f49525EcrQTnpuWeUz = (Button) findViewById(AbstractC1024oe.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(AbstractC0934me.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(AbstractC0934me.design_snackbar_padding_vertical);
        Layout layout = this.f49526hKqkFVOX.getLayout();
        boolean z = layout != null && layout.getLineCount() > 1;
        if (!z || this.f49524RSAaY <= 0 || this.f49525EcrQTnpuWeUz.getMeasuredWidth() <= this.f49524RSAaY) {
            if (!z) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!m46384EcrQTnpuWeUzy(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!m46384EcrQTnpuWeUzy(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i, i2);
    }

    public void setMaxInlineActionWidth(int i) {
        this.f49524RSAaY = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m46384EcrQTnpuWeUzy(int i, int i2, int i3) {
        boolean z;
        if (i != getOrientation()) {
            setOrientation(i);
            z = true;
        } else {
            z = false;
        }
        if (this.f49526hKqkFVOX.getPaddingTop() == i2 && this.f49526hKqkFVOX.getPaddingBottom() == i3) {
            return z;
        }
        m46383zyhKqkFVOX(this.f49526hKqkFVOX, i2, i3);
        return true;
    }
}
