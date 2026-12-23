package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.text.method.SingleLineTransformationMethod;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
@ViewPager.DecorView
public class PagerTitleStrip extends ViewGroup {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f15230lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f15231EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public TextView f15232VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public TextView f15233RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public WeakReference f15234XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f15235zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f15236eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f15237ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f15238OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final PageListener f15239Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public TextView f15240EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f15241LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float f15242jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public ViewPager f15243hKqkFVOX;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final int[] f15229YbLdHgw = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final int[] f15228OXoBRS = {R.attr.textAllCaps};

    public class PageListener extends DataSetObserver implements ViewPager.OnPageChangeListener, ViewPager.OnAdapterChangeListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ PagerTitleStrip f15244EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f15245zyhKqkFVOX;

        @Override // android.database.DataSetObserver
        public void onChanged() {
            PagerTitleStrip pagerTitleStrip = this.f15244EcrQTnpuWeUzy;
            pagerTitleStrip.m15359EcrQTnpuWeUzy(pagerTitleStrip.f15243hKqkFVOX.getCurrentItem(), this.f15244EcrQTnpuWeUzy.f15243hKqkFVOX.getAdapter());
            PagerTitleStrip pagerTitleStrip2 = this.f15244EcrQTnpuWeUzy;
            float f = pagerTitleStrip2.f15242jtfZsNJMlC;
            if (f < 0.0f) {
                f = 0.0f;
            }
            pagerTitleStrip2.mo15358ixm(pagerTitleStrip2.f15243hKqkFVOX.getCurrentItem(), f, true);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnAdapterChangeListener
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo15361EcrQTnpuWeUzy(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
            this.f15244EcrQTnpuWeUzy.m15360zyhKqkFVOX(pagerAdapter, pagerAdapter2);
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo15362RSAaYb(int i) {
            if (this.f15245zyhKqkFVOX == 0) {
                PagerTitleStrip pagerTitleStrip = this.f15244EcrQTnpuWeUzy;
                pagerTitleStrip.m15359EcrQTnpuWeUzy(pagerTitleStrip.f15243hKqkFVOX.getCurrentItem(), this.f15244EcrQTnpuWeUzy.f15243hKqkFVOX.getAdapter());
                PagerTitleStrip pagerTitleStrip2 = this.f15244EcrQTnpuWeUzy;
                float f = pagerTitleStrip2.f15242jtfZsNJMlC;
                if (f < 0.0f) {
                    f = 0.0f;
                }
                pagerTitleStrip2.mo15358ixm(pagerTitleStrip2.f15243hKqkFVOX.getCurrentItem(), f, true);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo15363ixm(int i) {
            this.f15245zyhKqkFVOX = i;
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo15364zyhKqkFVOX(int i, float f, int i2) {
            if (f > 0.5f) {
                i++;
            }
            this.f15244EcrQTnpuWeUzy.mo15358ixm(i, f, false);
        }
    }

    public static class SingleLineAllCapsTransform extends SingleLineTransformationMethod {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Locale f15246hKqkFVOX;

        public SingleLineAllCapsTransform(Context context) {
            this.f15246hKqkFVOX = context.getResources().getConfiguration().locale;
        }

        @Override // android.text.method.ReplacementTransformationMethod, android.text.method.TransformationMethod
        public CharSequence getTransformation(CharSequence charSequence, View view) {
            CharSequence transformation = super.getTransformation(charSequence, view);
            if (transformation != null) {
                return transformation.toString().toUpperCase(this.f15246hKqkFVOX);
            }
            return null;
        }
    }

    private static void setSingleLineAllCaps(TextView textView) {
        textView.setTransformationMethod(new SingleLineAllCapsTransform(textView.getContext()));
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f15235zyhKqkFVO;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        PagerAdapter adapter = viewPager.getAdapter();
        viewPager.m15373OXoBRS(this.f15239Cixm);
        viewPager.m15366EcrQTnpuWeUzy(this.f15239Cixm);
        this.f15243hKqkFVOX = viewPager;
        WeakReference weakReference = this.f15234XoBRSAaYbLdHgw;
        m15360zyhKqkFVOX(weakReference != null ? (PagerAdapter) weakReference.get() : null, adapter);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f15243hKqkFVOX;
        if (viewPager != null) {
            m15360zyhKqkFVOX(viewPager.getAdapter(), null);
            this.f15243hKqkFVOX.m15373OXoBRS(null);
            this.f15243hKqkFVOX.m15381ZsNJMlCixm(this.f15239Cixm);
            this.f15243hKqkFVOX = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.f15243hKqkFVOX != null) {
            float f = this.f15242jtfZsNJMlC;
            if (f < 0.0f) {
                f = 0.0f;
            }
            mo15358ixm(this.f15241LdHgwGPDjtfZsNJM, f, true);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int iMax;
        if (View.MeasureSpec.getMode(i) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i2, paddingTop, -2);
        int size = View.MeasureSpec.getSize(i);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i, (int) (size * 0.2f), -2);
        this.f15240EcrQTnpuWeUz.measure(childMeasureSpec2, childMeasureSpec);
        this.f15232VOXoBRSAa.measure(childMeasureSpec2, childMeasureSpec);
        this.f15233RSAaY.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i2);
        } else {
            iMax = Math.max(getMinHeight(), this.f15232VOXoBRSAa.getMeasuredHeight() + paddingTop);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i2, this.f15232VOXoBRSAa.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f15237ZsNJMlCixm) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i) {
        this.f15230lCixm = i;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i = ((int) (f * 255.0f)) & 255;
        this.f15236eUzyhK = i;
        int i2 = (i << 24) | (this.f15238OXoBRSAa & 16777215);
        this.f15240EcrQTnpuWeUz.setTextColor(i2);
        this.f15233RSAaY.setTextColor(i2);
    }

    public void setTextColor(int i) {
        this.f15238OXoBRSAa = i;
        this.f15232VOXoBRSAa.setTextColor(i);
        int i2 = (this.f15236eUzyhK << 24) | (this.f15238OXoBRSAa & 16777215);
        this.f15240EcrQTnpuWeUz.setTextColor(i2);
        this.f15233RSAaY.setTextColor(i2);
    }

    public void setTextSpacing(int i) {
        this.f15235zyhKqkFVO = i;
        requestLayout();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m15359EcrQTnpuWeUzy(int i, PagerAdapter pagerAdapter) {
        int iM15357oBRSAaY = pagerAdapter != null ? pagerAdapter.m15357oBRSAaY() : 0;
        this.f15237ZsNJMlCixm = true;
        CharSequence charSequenceM15354qkFVOXoBRSAaY = null;
        this.f15240EcrQTnpuWeUz.setText((i < 1 || pagerAdapter == null) ? null : pagerAdapter.m15354qkFVOXoBRSAaY(i - 1));
        this.f15232VOXoBRSAa.setText((pagerAdapter == null || i >= iM15357oBRSAaY) ? null : pagerAdapter.m15354qkFVOXoBRSAaY(i));
        int i2 = i + 1;
        if (i2 < iM15357oBRSAaY && pagerAdapter != null) {
            charSequenceM15354qkFVOXoBRSAaY = pagerAdapter.m15354qkFVOXoBRSAaY(i2);
        }
        this.f15233RSAaY.setText(charSequenceM15354qkFVOXoBRSAaY);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
        this.f15240EcrQTnpuWeUz.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f15232VOXoBRSAa.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f15233RSAaY.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f15241LdHgwGPDjtfZsNJM = i;
        if (!this.f15231EcrQTnpuWeU) {
            mo15358ixm(i, this.f15242jtfZsNJMlC, false);
        }
        this.f15237ZsNJMlCixm = false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo15358ixm(int i, float f, boolean z) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (i != this.f15241LdHgwGPDjtfZsNJM) {
            m15359EcrQTnpuWeUzy(i, this.f15243hKqkFVOX.getAdapter());
        } else if (!z && f == this.f15242jtfZsNJMlC) {
            return;
        }
        this.f15231EcrQTnpuWeU = true;
        int measuredWidth = this.f15240EcrQTnpuWeUz.getMeasuredWidth();
        int measuredWidth2 = this.f15232VOXoBRSAa.getMeasuredWidth();
        int measuredWidth3 = this.f15233RSAaY.getMeasuredWidth();
        int i6 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i7 = paddingRight + i6;
        int i8 = (width - (paddingLeft + i6)) - i7;
        float f2 = 0.5f + f;
        if (f2 > 1.0f) {
            f2 -= 1.0f;
        }
        int i9 = ((width - i7) - ((int) (i8 * f2))) - i6;
        int i10 = measuredWidth2 + i9;
        int baseline = this.f15240EcrQTnpuWeUz.getBaseline();
        int baseline2 = this.f15232VOXoBRSAa.getBaseline();
        int baseline3 = this.f15233RSAaY.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i11 = iMax - baseline;
        int i12 = iMax - baseline2;
        int i13 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(this.f15240EcrQTnpuWeUz.getMeasuredHeight() + i11, this.f15232VOXoBRSAa.getMeasuredHeight() + i12), this.f15233RSAaY.getMeasuredHeight() + i13);
        int i14 = this.f15230lCixm & 112;
        if (i14 != 16) {
            if (i14 != 80) {
                i3 = i11 + paddingTop;
                i4 = i12 + paddingTop;
                i5 = paddingTop + i13;
            } else {
                i2 = (height - paddingBottom) - iMax2;
            }
            TextView textView = this.f15232VOXoBRSAa;
            textView.layout(i9, i4, i10, textView.getMeasuredHeight() + i4);
            int iMin = Math.min(paddingLeft, (i9 - this.f15235zyhKqkFVO) - measuredWidth);
            TextView textView2 = this.f15240EcrQTnpuWeUz;
            textView2.layout(iMin, i3, iMin + measuredWidth, textView2.getMeasuredHeight() + i3);
            int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f15235zyhKqkFVO);
            TextView textView3 = this.f15233RSAaY;
            textView3.layout(iMax3, i5, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i5);
            this.f15242jtfZsNJMlC = f;
            this.f15231EcrQTnpuWeU = false;
        }
        i2 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        i3 = i11 + i2;
        i4 = i12 + i2;
        i5 = i2 + i13;
        TextView textView4 = this.f15232VOXoBRSAa;
        textView4.layout(i9, i4, i10, textView4.getMeasuredHeight() + i4);
        int iMin2 = Math.min(paddingLeft, (i9 - this.f15235zyhKqkFVO) - measuredWidth);
        TextView textView5 = this.f15240EcrQTnpuWeUz;
        textView5.layout(iMin2, i3, iMin2 + measuredWidth, textView5.getMeasuredHeight() + i3);
        int iMax4 = Math.max((width - paddingRight) - measuredWidth3, i10 + this.f15235zyhKqkFVO);
        TextView textView6 = this.f15233RSAaY;
        textView6.layout(iMax4, i5, iMax4 + measuredWidth3, textView6.getMeasuredHeight() + i5);
        this.f15242jtfZsNJMlC = f;
        this.f15231EcrQTnpuWeU = false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m15360zyhKqkFVOX(PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2) {
        if (pagerAdapter != null) {
            pagerAdapter.m15349ixm(this.f15239Cixm);
            this.f15234XoBRSAaYbLdHgw = null;
        }
        if (pagerAdapter2 != null) {
            pagerAdapter2.m15346DjtfZs(this.f15239Cixm);
            this.f15234XoBRSAaYbLdHgw = new WeakReference(pagerAdapter2);
        }
        ViewPager viewPager = this.f15243hKqkFVOX;
        if (viewPager != null) {
            this.f15241LdHgwGPDjtfZsNJM = -1;
            this.f15242jtfZsNJMlC = -1.0f;
            m15359EcrQTnpuWeUzy(viewPager.getCurrentItem(), pagerAdapter2);
            requestLayout();
        }
    }
}
