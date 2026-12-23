package com.dev47apps.obsdroidcam;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.s5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class C1187s5 extends AppCompatTextView {
    public C1187s5(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static boolean m21341lCixm(Context context, Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, AbstractC1294ue.MaterialTextView, i, i2);
        int iM21343zyhKqkFVO = m21343zyhKqkFVO(context, typedArrayObtainStyledAttributes, AbstractC1294ue.MaterialTextView_android_lineHeight, AbstractC1294ue.MaterialTextView_lineHeight);
        typedArrayObtainStyledAttributes.recycle();
        return iM21343zyhKqkFVO != -1;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static boolean m21342RSAaY(Context context) {
        return X4.m19320EcrQTnpuWeUzy(context, AbstractC0844ke.textAppearanceLineHeightEnabled, true);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static int m21343zyhKqkFVO(Context context, TypedArray typedArray, int... iArr) {
        int iM20822ixm = -1;
        for (int i = 0; i < iArr.length && iM20822ixm < 0; i++) {
            iM20822ixm = AbstractC0962n5.m20822ixm(context, typedArray, iArr[i], -1);
        }
        return iM20822ixm;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static int m21344LdHgwGPDjtfZsNJM(Resources.Theme theme, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, AbstractC1294ue.MaterialTextView, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(AbstractC1294ue.MaterialTextView_android_textAppearance, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        if (m21342RSAaY(context)) {
            m21345VOXoBRSAa(context.getTheme(), i);
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m21345VOXoBRSAa(Resources.Theme theme, int i) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i, AbstractC1294ue.MaterialTextAppearance);
        int iM21343zyhKqkFVO = m21343zyhKqkFVO(getContext(), typedArrayObtainStyledAttributes, AbstractC1294ue.MaterialTextAppearance_android_lineHeight, AbstractC1294ue.MaterialTextAppearance_lineHeight);
        typedArrayObtainStyledAttributes.recycle();
        if (iM21343zyhKqkFVO >= 0) {
            setLineHeight(iM21343zyhKqkFVO);
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m21346jtfZsNJMlC(AttributeSet attributeSet, int i, int i2) {
        int iM21344LdHgwGPDjtfZsNJM;
        Context context = getContext();
        if (m21342RSAaY(context)) {
            Resources.Theme theme = context.getTheme();
            if (m21341lCixm(context, theme, attributeSet, i, i2) || (iM21344LdHgwGPDjtfZsNJM = m21344LdHgwGPDjtfZsNJM(theme, attributeSet, i, i2)) == -1) {
                return;
            }
            m21345VOXoBRSAa(theme, iM21344LdHgwGPDjtfZsNJM);
        }
    }

    public C1187s5(Context context, AttributeSet attributeSet, int i) {
        super(AbstractC1232t5.m21396RSAaYb(context, attributeSet, i, 0), attributeSet, i);
        m21346jtfZsNJMlC(attributeSet, i, 0);
    }
}
