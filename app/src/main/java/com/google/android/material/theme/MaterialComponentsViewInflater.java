package com.google.android.material.theme;

import android.content.Context;
import android.util.AttributeSet;
import androidx.appcompat.app.AppCompatViewInflater;
import androidx.appcompat.widget.AppCompatAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.appcompat.widget.AppCompatTextView;
import com.dev47apps.obsdroidcam.C0739i5;
import com.dev47apps.obsdroidcam.C0917m5;
import com.dev47apps.obsdroidcam.C1187s5;
import com.dev47apps.obsdroidcam.Y4;
import com.google.android.material.button.MaterialButton;

/* JADX INFO: loaded from: classes2.dex */
public class MaterialComponentsViewInflater extends AppCompatViewInflater {
    @Override // androidx.appcompat.app.AppCompatViewInflater
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public AppCompatButton mo475RSAaYb(Context context, AttributeSet attributeSet) {
        return new MaterialButton(context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatViewInflater
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public AppCompatTextView mo480RSAaYbLdHgwGP(Context context, AttributeSet attributeSet) {
        return new C1187s5(context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatViewInflater
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public AppCompatAutoCompleteTextView mo483ixm(Context context, AttributeSet attributeSet) {
        return new Y4(context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatViewInflater
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public AppCompatRadioButton mo486YbLdHgwGPDjtfZsN(Context context, AttributeSet attributeSet) {
        return new C0917m5(context, attributeSet);
    }

    @Override // androidx.appcompat.app.AppCompatViewInflater
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public AppCompatCheckBox mo493oBRSAaY(Context context, AttributeSet attributeSet) {
        return new C0739i5(context, attributeSet);
    }
}
