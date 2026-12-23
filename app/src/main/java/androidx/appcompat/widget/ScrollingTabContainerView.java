package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import androidx.appcompat.R;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.view.ActionBarPolicy;

/* JADX INFO: loaded from: classes.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final Interpolator f1486Cixm = new DecelerateInterpolator();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f1487lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ViewPropertyAnimator f1488EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public LinearLayoutCompat f1489VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Spinner f1490RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f1491zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f1492ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public TabClickListener f1493EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f1494LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f1495jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Runnable f1496hKqkFVOX;

    public class TabAdapter extends BaseAdapter {
        public TabAdapter() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.f1489VOXoBRSAa.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return ((TabView) ScrollingTabContainerView.this.f1489VOXoBRSAa.getChildAt(i)).m1407EcrQTnpuWeUzy();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            if (view == null) {
                return ScrollingTabContainerView.this.m1403ixm((ActionBar.Tab) getItem(i), true);
            }
            ((TabView) view).m1409zyhKqkFVOX((ActionBar.Tab) getItem(i));
            return view;
        }
    }

    public class TabClickListener implements View.OnClickListener {
        public TabClickListener() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((TabView) view).m1407EcrQTnpuWeUzy().mo238jtfZsNJMlC();
            int childCount = ScrollingTabContainerView.this.f1489VOXoBRSAa.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = ScrollingTabContainerView.this.f1489VOXoBRSAa.getChildAt(i);
                childAt.setSelected(childAt == view);
            }
        }
    }

    public class TabView extends LinearLayout {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public TextView f1501VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public ImageView f1502RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public ActionBar.Tab f1503EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public View f1504LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int[] f1506hKqkFVOX;

        /* JADX WARN: Illegal instructions before constructor call */
        public TabView(Context context, ActionBar.Tab tab, boolean z) {
            int i = R.attr.actionBarTabStyle;
            super(context, null, i);
            int[] iArr = {android.R.attr.background};
            this.f1506hKqkFVOX = iArr;
            this.f1503EcrQTnpuWeUz = tab;
            TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context, null, iArr, i, 0);
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(0)) {
                setBackgroundDrawable(tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(0));
            }
            tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
            if (z) {
                setGravity(8388627);
            }
            m1408ixm();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i, int i2) {
            super.onMeasure(i, i2);
            if (ScrollingTabContainerView.this.f1495jtfZsNJMlC > 0) {
                int measuredWidth = getMeasuredWidth();
                int i3 = ScrollingTabContainerView.this.f1495jtfZsNJMlC;
                if (measuredWidth > i3) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), i2);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z) {
            boolean z2 = isSelected() != z;
            super.setSelected(z);
            if (z2 && z) {
                sendAccessibilityEvent(4);
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ActionBar.Tab m1407EcrQTnpuWeUzy() {
            return this.f1503EcrQTnpuWeUz;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m1408ixm() {
            ActionBar.Tab tab = this.f1503EcrQTnpuWeUz;
            View viewMo234EcrQTnpuWeUzy = tab.mo234EcrQTnpuWeUzy();
            if (viewMo234EcrQTnpuWeUzy != null) {
                ViewParent parent = viewMo234EcrQTnpuWeUzy.getParent();
                if (parent != this) {
                    if (parent != null) {
                        ((ViewGroup) parent).removeView(viewMo234EcrQTnpuWeUzy);
                    }
                    addView(viewMo234EcrQTnpuWeUzy);
                }
                this.f1504LdHgwGPDjtfZsNJM = viewMo234EcrQTnpuWeUzy;
                TextView textView = this.f1501VOXoBRSAa;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.f1502RSAaY;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.f1502RSAaY.setImageDrawable(null);
                    return;
                }
                return;
            }
            View view = this.f1504LdHgwGPDjtfZsNJM;
            if (view != null) {
                removeView(view);
                this.f1504LdHgwGPDjtfZsNJM = null;
            }
            Drawable drawableMo236ixm = tab.mo236ixm();
            CharSequence charSequenceMo239oBRSAaY = tab.mo239oBRSAaY();
            if (drawableMo236ixm != null) {
                if (this.f1502RSAaY == null) {
                    AppCompatImageView appCompatImageView = new AppCompatImageView(getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.gravity = 16;
                    appCompatImageView.setLayoutParams(layoutParams);
                    addView(appCompatImageView, 0);
                    this.f1502RSAaY = appCompatImageView;
                }
                this.f1502RSAaY.setImageDrawable(drawableMo236ixm);
                this.f1502RSAaY.setVisibility(0);
            } else {
                ImageView imageView2 = this.f1502RSAaY;
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                    this.f1502RSAaY.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceMo239oBRSAaY);
            if (zIsEmpty) {
                TextView textView2 = this.f1501VOXoBRSAa;
                if (textView2 != null) {
                    textView2.setVisibility(8);
                    this.f1501VOXoBRSAa.setText((CharSequence) null);
                }
            } else {
                if (this.f1501VOXoBRSAa == null) {
                    AppCompatTextView appCompatTextView = new AppCompatTextView(getContext(), null, R.attr.actionBarTabTextStyle);
                    appCompatTextView.setEllipsize(TextUtils.TruncateAt.END);
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams2.gravity = 16;
                    appCompatTextView.setLayoutParams(layoutParams2);
                    addView(appCompatTextView);
                    this.f1501VOXoBRSAa = appCompatTextView;
                }
                this.f1501VOXoBRSAa.setText(charSequenceMo239oBRSAaY);
                this.f1501VOXoBRSAa.setVisibility(0);
            }
            ImageView imageView3 = this.f1502RSAaY;
            if (imageView3 != null) {
                imageView3.setContentDescription(tab.mo237zyhKqkFVOX());
            }
            TooltipCompat.m1610zyhKqkFVOX(this, zIsEmpty ? tab.mo237zyhKqkFVOX() : null);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m1409zyhKqkFVOX(ActionBar.Tab tab) {
            this.f1503EcrQTnpuWeUz = tab;
            m1408ixm();
        }
    }

    public class VisibilityAnimListener extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f1507EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final /* synthetic */ ScrollingTabContainerView f1508ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f1509zyhKqkFVOX;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f1509zyhKqkFVOX = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.f1509zyhKqkFVOX) {
                return;
            }
            ScrollingTabContainerView scrollingTabContainerView = this.f1508ixm;
            scrollingTabContainerView.f1488EcrQTnpuWeU = null;
            scrollingTabContainerView.setVisibility(this.f1507EcrQTnpuWeUzy);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.f1508ixm.setVisibility(0);
            this.f1509zyhKqkFVOX = false;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.f1496hKqkFVOX;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionBarPolicy actionBarPolicyM634EcrQTnpuWeUzy = ActionBarPolicy.m634EcrQTnpuWeUzy(getContext());
        setContentHeight(actionBarPolicyM634EcrQTnpuWeUzy.m639jtfZsNJMlC());
        this.f1491zyhKqkFVO = actionBarPolicyM634EcrQTnpuWeUzy.m641oBRSAaY();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f1496hKqkFVOX;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        ((TabView) view).m1407EcrQTnpuWeUzy().mo238jtfZsNJMlC();
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        boolean z = mode == 1073741824;
        setFillViewport(z);
        int childCount = this.f1489VOXoBRSAa.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.f1495jtfZsNJMlC = -1;
        } else {
            if (childCount > 2) {
                this.f1495jtfZsNJMlC = (int) (View.MeasureSpec.getSize(i) * 0.4f);
            } else {
                this.f1495jtfZsNJMlC = View.MeasureSpec.getSize(i) / 2;
            }
            this.f1495jtfZsNJMlC = Math.min(this.f1495jtfZsNJMlC, this.f1491zyhKqkFVO);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.f1487lCixm, 1073741824);
        if (z || !this.f1494LdHgwGPDjtfZsNJM) {
            m1405jtfZsNJMlC();
        } else {
            this.f1489VOXoBRSAa.measure(0, iMakeMeasureSpec);
            if (this.f1489VOXoBRSAa.getMeasuredWidth() > View.MeasureSpec.getSize(i)) {
                m1406oBRSAaY();
            } else {
                m1405jtfZsNJMlC();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.f1492ZsNJMlCixm);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }

    public void setAllowCollapse(boolean z) {
        this.f1494LdHgwGPDjtfZsNJM = z;
    }

    public void setContentHeight(int i) {
        this.f1487lCixm = i;
        requestLayout();
    }

    public void setTabSelected(int i) {
        this.f1492ZsNJMlCixm = i;
        int childCount = this.f1489VOXoBRSAa.getChildCount();
        int i2 = 0;
        while (i2 < childCount) {
            View childAt = this.f1489VOXoBRSAa.getChildAt(i2);
            boolean z = i2 == i;
            childAt.setSelected(z);
            if (z) {
                m1404zyhKqkFVOX(i);
            }
            i2++;
        }
        Spinner spinner = this.f1490RSAaY;
        if (spinner == null || i < 0) {
            return;
        }
        spinner.setSelection(i);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Spinner m1401EcrQTnpuWeUzy() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, R.attr.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m1402RSAaYb() {
        Spinner spinner = this.f1490RSAaY;
        return spinner != null && spinner.getParent() == this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TabView m1403ixm(ActionBar.Tab tab, boolean z) {
        TabView tabView = new TabView(getContext(), tab, z);
        if (z) {
            tabView.setBackgroundDrawable(null);
            tabView.setLayoutParams(new AbsListView.LayoutParams(-1, this.f1487lCixm));
            return tabView;
        }
        tabView.setFocusable(true);
        if (this.f1493EcrQTnpuWeUz == null) {
            this.f1493EcrQTnpuWeUz = new TabClickListener();
        }
        tabView.setOnClickListener(this.f1493EcrQTnpuWeUz);
        return tabView;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m1404zyhKqkFVOX(int i) {
        final View childAt = this.f1489VOXoBRSAa.getChildAt(i);
        Runnable runnable = this.f1496hKqkFVOX;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: androidx.appcompat.widget.ScrollingTabContainerView.1
            @Override // java.lang.Runnable
            public void run() {
                ScrollingTabContainerView.this.smoothScrollTo(childAt.getLeft() - ((ScrollingTabContainerView.this.getWidth() - childAt.getWidth()) / 2), 0);
                ScrollingTabContainerView.this.f1496hKqkFVOX = null;
            }
        };
        this.f1496hKqkFVOX = runnable2;
        post(runnable2);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m1405jtfZsNJMlC() {
        if (!m1402RSAaYb()) {
            return false;
        }
        removeView(this.f1490RSAaY);
        addView(this.f1489VOXoBRSAa, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.f1490RSAaY.getSelectedItemPosition());
        return false;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m1406oBRSAaY() {
        if (m1402RSAaYb()) {
            return;
        }
        if (this.f1490RSAaY == null) {
            this.f1490RSAaY = m1401EcrQTnpuWeUzy();
        }
        removeView(this.f1489VOXoBRSAa);
        addView(this.f1490RSAaY, new ViewGroup.LayoutParams(-2, -1));
        if (this.f1490RSAaY.getAdapter() == null) {
            this.f1490RSAaY.setAdapter((SpinnerAdapter) new TabAdapter());
        }
        Runnable runnable = this.f1496hKqkFVOX;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.f1496hKqkFVOX = null;
        }
        this.f1490RSAaY.setSelection(this.f1492ZsNJMlCixm);
    }
}
