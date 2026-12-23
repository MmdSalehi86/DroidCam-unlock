package com.google.android.material.snackbar;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import com.dev47apps.obsdroidcam.AbstractC0827k5;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC0962n5;
import com.dev47apps.obsdroidcam.AbstractC1232t5;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.AbstractC2237xd714511d;
import com.dev47apps.obsdroidcam.C1007o5;
import com.dev47apps.obsdroidcam.C1028oi;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseTransientBottomBar {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final TimeInterpolator f49508zyhKqkFVOX = AbstractC2237xd714511d.f22985EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final TimeInterpolator f49505EcrQTnpuWeUzy = AbstractC2237xd714511d.f22988zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final TimeInterpolator f49507ixm = AbstractC2237xd714511d.f22986RSAaYb;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final int[] f49510oBRSAaY = {AbstractC0844ke.snackbarStyle};

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String f49509jtfZsNJMlC = BaseTransientBottomBar.class.getSimpleName();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Handler f49506RSAaYb = new Handler(Looper.getMainLooper(), new zyhKqkFVOX());

    public static class Behavior extends SwipeDismissBehavior<View> {

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final EcrQTnpuWeUzy f49511YbLdHgwGPDjtfZsN = new EcrQTnpuWeUzy(this);

        @Override // com.google.android.material.behavior.SwipeDismissBehavior
        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
        public boolean mo45754lCixm(View view) {
            return this.f49511YbLdHgwGPDjtfZsN.m46380zyhKqkFVOX(view);
        }

        @Override // com.google.android.material.behavior.SwipeDismissBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public boolean mo3466YbLdHgwGPDjtfZsN(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            this.f49511YbLdHgwGPDjtfZsN.m46379EcrQTnpuWeUzy(coordinatorLayout, view, motionEvent);
            return super.mo3466YbLdHgwGPDjtfZsN(coordinatorLayout, view, motionEvent);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {
        public EcrQTnpuWeUzy(SwipeDismissBehavior swipeDismissBehavior) {
            swipeDismissBehavior.m45757OXoBRSAa(0.1f);
            swipeDismissBehavior.m45756eUzyhK(0.6f);
            swipeDismissBehavior.m45759YbLdHgw(0);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m46379EcrQTnpuWeUzy(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                if (coordinatorLayout.m3433EcrQTnpuWeUz(view, (int) motionEvent.getX(), (int) motionEvent.getY())) {
                    com.google.android.material.snackbar.zyhKqkFVOX.m46385EcrQTnpuWeUzy().m46390oBRSAaY(null);
                }
            } else if (actionMasked == 1 || actionMasked == 3) {
                com.google.android.material.snackbar.zyhKqkFVOX.m46385EcrQTnpuWeUzy().m46389jtfZsNJMlC(null);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m46380zyhKqkFVOX(View view) {
            return view instanceof ixm;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm extends FrameLayout {

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public static final View.OnTouchListener f49512Cixm = new zyhKqkFVOX();

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public PorterDuff.Mode f49513lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public boolean f49514EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final float f49515VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final float f49516RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public ColorStateList f49517zyhKqkFVO;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public Rect f49518ZsNJMlCixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f49519EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final int f49520LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final int f49521jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public C1028oi f49522hKqkFVOX;

        /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements View.OnTouchListener {
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                return true;
            }
        }

        public ixm(Context context, AttributeSet attributeSet) {
            super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, 0, 0), attributeSet);
            Context context2 = getContext();
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, AbstractC1294ue.SnackbarLayout);
            int i = AbstractC1294ue.SnackbarLayout_elevation;
            if (typedArrayObtainStyledAttributes.hasValue(i)) {
                setElevation(typedArrayObtainStyledAttributes.getDimensionPixelSize(i, 0));
            }
            this.f49519EcrQTnpuWeUz = typedArrayObtainStyledAttributes.getInt(AbstractC1294ue.SnackbarLayout_animationMode, 0);
            if (typedArrayObtainStyledAttributes.hasValue(AbstractC1294ue.SnackbarLayout_shapeAppearance) || typedArrayObtainStyledAttributes.hasValue(AbstractC1294ue.SnackbarLayout_shapeAppearanceOverlay)) {
                this.f49522hKqkFVOX = C1028oi.m21035oBRSAaY(context2, attributeSet, 0, 0).m21078qkFVOXoB();
            }
            this.f49515VOXoBRSAa = typedArrayObtainStyledAttributes.getFloat(AbstractC1294ue.SnackbarLayout_backgroundOverlayColorAlpha, 1.0f);
            setBackgroundTintList(AbstractC0962n5.m20824zyhKqkFVOX(context2, typedArrayObtainStyledAttributes, AbstractC1294ue.SnackbarLayout_backgroundTint));
            setBackgroundTintMode(AbstractC1531zq.m22046lCixm(typedArrayObtainStyledAttributes.getInt(AbstractC1294ue.SnackbarLayout_backgroundTintMode, -1), PorterDuff.Mode.SRC_IN));
            this.f49516RSAaY = typedArrayObtainStyledAttributes.getFloat(AbstractC1294ue.SnackbarLayout_actionTextColorAlpha, 1.0f);
            this.f49520LdHgwGPDjtfZsNJM = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1294ue.SnackbarLayout_android_maxWidth, -1);
            this.f49521jtfZsNJMlC = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC1294ue.SnackbarLayout_maxActionInlineWidth, -1);
            typedArrayObtainStyledAttributes.recycle();
            setOnTouchListener(f49512Cixm);
            setFocusable(true);
            if (getBackground() == null) {
                setBackground(m46382zyhKqkFVOX());
            }
        }

        private void setBaseTransientBottomBar(BaseTransientBottomBar baseTransientBottomBar) {
        }

        public float getActionTextColorAlpha() {
            return this.f49516RSAaY;
        }

        public int getAnimationMode() {
            return this.f49519EcrQTnpuWeUz;
        }

        public float getBackgroundOverlayColorAlpha() {
            return this.f49515VOXoBRSAa;
        }

        public int getMaxInlineActionWidth() {
            return this.f49521jtfZsNJMlC;
        }

        public int getMaxWidth() {
            return this.f49520LdHgwGPDjtfZsNJM;
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onAttachedToWindow() {
            super.onAttachedToWindow();
            requestApplyInsets();
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onDetachedFromWindow() {
            super.onDetachedFromWindow();
        }

        @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            super.onLayout(z, i, i2, i3, i4);
        }

        @Override // android.widget.FrameLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (this.f49520LdHgwGPDjtfZsNJM > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = this.f49520LdHgwGPDjtfZsNJM;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                }
            }
        }

        public void setAnimationMode(int i) {
            this.f49519EcrQTnpuWeUz = i;
        }

        @Override // android.view.View
        public void setBackground(Drawable drawable) {
            setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundDrawable(Drawable drawable) {
            if (drawable != null && this.f49517zyhKqkFVO != null) {
                drawable = DrawableCompat.m4345OXoBRSAaYbL(drawable.mutate());
                drawable.setTintList(this.f49517zyhKqkFVO);
                drawable.setTintMode(this.f49513lCixm);
            }
            super.setBackgroundDrawable(drawable);
        }

        @Override // android.view.View
        public void setBackgroundTintList(ColorStateList colorStateList) {
            this.f49517zyhKqkFVO = colorStateList;
            if (getBackground() != null) {
                Drawable drawableM4345OXoBRSAaYbL = DrawableCompat.m4345OXoBRSAaYbL(getBackground().mutate());
                drawableM4345OXoBRSAaYbL.setTintList(colorStateList);
                drawableM4345OXoBRSAaYbL.setTintMode(this.f49513lCixm);
                if (drawableM4345OXoBRSAaYbL != getBackground()) {
                    super.setBackgroundDrawable(drawableM4345OXoBRSAaYbL);
                }
            }
        }

        @Override // android.view.View
        public void setBackgroundTintMode(PorterDuff.Mode mode) {
            this.f49513lCixm = mode;
            if (getBackground() != null) {
                Drawable drawableM4345OXoBRSAaYbL = DrawableCompat.m4345OXoBRSAaYbL(getBackground().mutate());
                drawableM4345OXoBRSAaYbL.setTintMode(mode);
                if (drawableM4345OXoBRSAaYbL != getBackground()) {
                    super.setBackgroundDrawable(drawableM4345OXoBRSAaYbL);
                }
            }
        }

        @Override // android.view.View
        public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
            super.setLayoutParams(layoutParams);
            if (this.f49514EcrQTnpuWeU || !(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                return;
            }
            m46381EcrQTnpuWeUzy((ViewGroup.MarginLayoutParams) layoutParams);
        }

        @Override // android.view.View
        public void setOnClickListener(View.OnClickListener onClickListener) {
            setOnTouchListener(onClickListener != null ? null : f49512Cixm);
            super.setOnClickListener(onClickListener);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m46381EcrQTnpuWeUzy(ViewGroup.MarginLayoutParams marginLayoutParams) {
            this.f49518ZsNJMlCixm = new Rect(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Drawable m46382zyhKqkFVOX() {
            int iM20611YbLdHgwGPDjtfZsN = AbstractC0827k5.m20611YbLdHgwGPDjtfZsN(this, AbstractC0844ke.colorSurface, AbstractC0844ke.colorOnSurface, getBackgroundOverlayColorAlpha());
            C1028oi c1028oi = this.f49522hKqkFVOX;
            Drawable drawableM46376RSAaYb = c1028oi != null ? BaseTransientBottomBar.m46376RSAaYb(iM20611YbLdHgwGPDjtfZsN, c1028oi) : BaseTransientBottomBar.m46377ixm(iM20611YbLdHgwGPDjtfZsN, getResources());
            if (this.f49517zyhKqkFVO == null) {
                return DrawableCompat.m4345OXoBRSAaYbL(drawableM46376RSAaYb);
            }
            Drawable drawableM4345OXoBRSAaYbL = DrawableCompat.m4345OXoBRSAaYbL(drawableM46376RSAaYb);
            drawableM4345OXoBRSAaYbL.setTintList(this.f49517zyhKqkFVO);
            return drawableM4345OXoBRSAaYbL;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.snackbar.BaseTransientBottomBar$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements Handler.Callback {
        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                AbstractC2092ixm.m24710zyhKqkFVOX(message.obj);
                throw null;
            }
            if (i != 1) {
                return false;
            }
            AbstractC2092ixm.m24710zyhKqkFVOX(message.obj);
            throw null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static C1007o5 m46376RSAaYb(int i, C1028oi c1028oi) {
        C1007o5 c1007o5 = new C1007o5(c1028oi);
        c1007o5.m20973Cixm(ColorStateList.valueOf(i));
        return c1007o5;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static GradientDrawable m46377ixm(int i, Resources resources) {
        float dimension = resources.getDimension(AbstractC0934me.mtrl_snackbar_background_corner_radius);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(dimension);
        gradientDrawable.setColor(i);
        return gradientDrawable;
    }
}
