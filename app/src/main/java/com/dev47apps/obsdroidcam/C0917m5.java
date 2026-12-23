package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import androidx.core.widget.CompoundButtonCompat;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.m5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C0917m5 extends AppCompatRadioButton {

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public ColorStateList f19519LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f19520jtfZsNJMlC;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final int f19518zyhKqkFVO = AbstractC1249te.Widget_MaterialComponents_CompoundButton_RadioButton;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final int[][] f19517lCixm = {new int[]{android.R.attr.state_enabled, android.R.attr.state_checked}, new int[]{android.R.attr.state_enabled, -16842912}, new int[]{-16842910, android.R.attr.state_checked}, new int[]{-16842910, -16842912}};

    public C0917m5(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.appcompat.R.attr.radioButtonStyle);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.f19519LdHgwGPDjtfZsNJM == null) {
            int iM20605RSAaYb = AbstractC0827k5.m20605RSAaYb(this, androidx.appcompat.R.attr.colorControlActivated);
            int iM20605RSAaYb2 = AbstractC0827k5.m20605RSAaYb(this, AbstractC0844ke.colorOnSurface);
            int iM20605RSAaYb3 = AbstractC0827k5.m20605RSAaYb(this, AbstractC0844ke.colorSurface);
            int[][] iArr = f19517lCixm;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = AbstractC0827k5.m20606fZsNJMl(iM20605RSAaYb3, iM20605RSAaYb, 1.0f);
            iArr2[1] = AbstractC0827k5.m20606fZsNJMl(iM20605RSAaYb3, iM20605RSAaYb2, 0.54f);
            iArr2[2] = AbstractC0827k5.m20606fZsNJMl(iM20605RSAaYb3, iM20605RSAaYb2, 0.38f);
            iArr2[3] = AbstractC0827k5.m20606fZsNJMl(iM20605RSAaYb3, iM20605RSAaYb2, 0.38f);
            this.f19519LdHgwGPDjtfZsNJM = new ColorStateList(iArr, iArr2);
        }
        return this.f19519LdHgwGPDjtfZsNJM;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19520jtfZsNJMlC && CompoundButtonCompat.m5569EcrQTnpuWeUzy(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z) {
        this.f19520jtfZsNJMlC = z;
        if (z) {
            CompoundButtonCompat.m5570RSAaYb(this, getMaterialThemeColorsTintList());
        } else {
            CompoundButtonCompat.m5570RSAaYb(this, null);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0917m5(Context context, AttributeSet attributeSet, int i) {
        int i2 = f19518zyhKqkFVO;
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, i2), attributeSet, i);
        Context context2 = getContext();
        TypedArray typedArrayM20378lCixm = AbstractC0674gm.m20378lCixm(context2, attributeSet, AbstractC1294ue.MaterialRadioButton, i, i2, new int[0]);
        int i3 = AbstractC1294ue.MaterialRadioButton_buttonTint;
        if (typedArrayM20378lCixm.hasValue(i3)) {
            CompoundButtonCompat.m5570RSAaYb(this, AbstractC0962n5.m20824zyhKqkFVOX(context2, typedArrayM20378lCixm, i3));
        }
        this.f19520jtfZsNJMlC = typedArrayM20378lCixm.getBoolean(AbstractC1294ue.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayM20378lCixm.recycle();
    }
}
