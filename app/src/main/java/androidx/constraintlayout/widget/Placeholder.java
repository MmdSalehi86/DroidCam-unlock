package androidx.constraintlayout.widget;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes.dex */
public class Placeholder extends View {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f4427VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public View f4428EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f4429hKqkFVOX;

    public View getContent() {
        return this.f4428EcrQTnpuWeUz;
    }

    public int getEmptyVisibility() {
        return this.f4427VOXoBRSAa;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (isInEditMode()) {
            canvas.drawRGB(Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
            Paint paint = new Paint();
            paint.setARGB(255, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTypeface(Typeface.create(Typeface.DEFAULT, 0));
            Rect rect = new Rect();
            canvas.getClipBounds(rect);
            paint.setTextSize(rect.height());
            int iHeight = rect.height();
            int iWidth = rect.width();
            paint.setTextAlign(Paint.Align.LEFT);
            paint.getTextBounds("?", 0, 1, rect);
            canvas.drawText("?", ((iWidth / 2.0f) - (rect.width() / 2.0f)) - rect.left, ((iHeight / 2.0f) + (rect.height() / 2.0f)) - rect.bottom, paint);
        }
    }

    public void setContentId(int i) {
        View viewFindViewById;
        if (this.f4429hKqkFVOX == i) {
            return;
        }
        View view = this.f4428EcrQTnpuWeUz;
        if (view != null) {
            view.setVisibility(0);
            ((ConstraintLayout.LayoutParams) this.f4428EcrQTnpuWeUz.getLayoutParams()).f4205kFVOXoBRSAaY = false;
            this.f4428EcrQTnpuWeUz = null;
        }
        this.f4429hKqkFVOX = i;
        if (i == -1 || (viewFindViewById = ((View) getParent()).findViewById(i)) == null) {
            return;
        }
        viewFindViewById.setVisibility(8);
    }

    public void setEmptyVisibility(int i) {
        this.f4427VOXoBRSAa = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m3396EcrQTnpuWeUzy(ConstraintLayout constraintLayout) {
        if (this.f4429hKqkFVOX == -1 && !isInEditMode()) {
            setVisibility(this.f4427VOXoBRSAa);
        }
        View viewFindViewById = constraintLayout.findViewById(this.f4429hKqkFVOX);
        this.f4428EcrQTnpuWeUz = viewFindViewById;
        if (viewFindViewById != null) {
            ((ConstraintLayout.LayoutParams) viewFindViewById.getLayoutParams()).f4205kFVOXoBRSAaY = true;
            this.f4428EcrQTnpuWeUz.setVisibility(0);
            setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m3397zyhKqkFVOX(ConstraintLayout constraintLayout) {
        if (this.f4428EcrQTnpuWeUz == null) {
            return;
        }
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f4428EcrQTnpuWeUz.getLayoutParams();
        layoutParams2.f4218HgwGPDjtf.m2602xad4fce11(0);
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY = layoutParams.f4218HgwGPDjtf.m2587RSAaY();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.FIXED;
        if (dimensionBehaviourM2587RSAaY != dimensionBehaviour) {
            layoutParams.f4218HgwGPDjtf.m2607xb182ba07(layoutParams2.f4218HgwGPDjtf.m2606x6428a58a());
        }
        if (layoutParams.f4218HgwGPDjtf.m2580zyhKq() != dimensionBehaviour) {
            layoutParams.f4218HgwGPDjtf.m2625EcrQTnpuWeUzyhK(layoutParams2.f4218HgwGPDjtf.m2662hKqkFVOX());
        }
        layoutParams2.f4218HgwGPDjtf.m2602xad4fce11(8);
    }
}
