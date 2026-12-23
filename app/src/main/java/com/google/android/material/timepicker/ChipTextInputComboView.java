package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Checkable;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.dev47apps.obsdroidcam.AbstractC0629fm;
import com.dev47apps.obsdroidcam.AbstractC1024oe;
import com.dev47apps.obsdroidcam.AbstractC1114qe;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.C1212sm;
import com.google.android.material.chip.Chip;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes2.dex */
class ChipTextInputComboView extends FrameLayout implements Checkable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final EditText f49652VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public TextWatcher f49653RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final TextInputLayout f49654EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public TextView f49655LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Chip f49656hKqkFVOX;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.ChipTextInputComboView$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy extends AbstractC0629fm {
        public EcrQTnpuWeUzy() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (TextUtils.isEmpty(editable)) {
                ChipTextInputComboView.this.f49656hKqkFVOX.setText(ChipTextInputComboView.this.m46560ixm("00"));
                return;
            }
            String strM46560ixm = ChipTextInputComboView.this.m46560ixm(editable);
            Chip chip = ChipTextInputComboView.this.f49656hKqkFVOX;
            if (TextUtils.isEmpty(strM46560ixm)) {
                strM46560ixm = ChipTextInputComboView.this.m46560ixm("00");
            }
            chip.setText(strM46560ixm);
        }
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f49656hKqkFVOX.isChecked();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m46559RSAaYb();
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z) {
        this.f49656hKqkFVOX.setChecked(z);
        this.f49652VOXoBRSAa.setVisibility(z ? 0 : 4);
        this.f49656hKqkFVOX.setVisibility(z ? 8 : 0);
        if (isChecked()) {
            AbstractC1531zq.m22050YbLdHgwGPDjtfZsN(this.f49652VOXoBRSAa, false);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f49656hKqkFVOX.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    public void setTag(int i, Object obj) {
        this.f49656hKqkFVOX.setTag(i, obj);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        this.f49656hKqkFVOX.toggle();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m46559RSAaYb() {
        if (Build.VERSION.SDK_INT >= 24) {
            this.f49652VOXoBRSAa.setImeHintLocales(getContext().getResources().getConfiguration().getLocales());
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m46560ixm(CharSequence charSequence) {
        return C1212sm.m21385zyhKqkFVOX(getResources(), charSequence);
    }

    public ChipTextInputComboView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Chip chip = (Chip) layoutInflaterFrom.inflate(AbstractC1114qe.material_time_chip, (ViewGroup) this, false);
        this.f49656hKqkFVOX = chip;
        chip.setAccessibilityClassName("android.view.View");
        TextInputLayout textInputLayout = (TextInputLayout) layoutInflaterFrom.inflate(AbstractC1114qe.material_time_input, (ViewGroup) this, false);
        this.f49654EcrQTnpuWeUz = textInputLayout;
        EditText editText = textInputLayout.getEditText();
        this.f49652VOXoBRSAa = editText;
        editText.setVisibility(4);
        EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy();
        this.f49653RSAaY = ecrQTnpuWeUzy;
        editText.addTextChangedListener(ecrQTnpuWeUzy);
        m46559RSAaYb();
        addView(chip);
        addView(textInputLayout);
        this.f49655LdHgwGPDjtfZsNJM = (TextView) findViewById(AbstractC1024oe.material_label);
        editText.setId(View.generateViewId());
        this.f49655LdHgwGPDjtfZsNJM.setLabelFor(editText.getId());
        editText.setSaveEnabled(false);
        editText.setLongClickable(false);
    }
}
