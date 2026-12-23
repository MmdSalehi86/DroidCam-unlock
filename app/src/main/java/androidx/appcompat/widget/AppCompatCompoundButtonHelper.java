package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CompoundButtonCompat;

/* JADX INFO: loaded from: classes.dex */
class AppCompatCompoundButtonHelper {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CompoundButton f1154zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f1155jtfZsNJMlC;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ColorStateList f1151EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public PorterDuff.Mode f1153ixm = null;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f1152RSAaYb = false;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f1156oBRSAaY = false;

    public AppCompatCompoundButtonHelper(CompoundButton compoundButton) {
        this.f1154zyhKqkFVOX = compoundButton;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ColorStateList m1024EcrQTnpuWeUzy() {
        return this.f1151EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m1025RSAaYb(AttributeSet attributeSet, int i) {
        int i2;
        int iM1536zyhKq;
        int iM1536zyhKq2;
        Context context = this.f1154zyhKqkFVOX.getContext();
        int[] iArr = R.styleable.CompoundButton;
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context, attributeSet, iArr, i, 0);
        CompoundButton compoundButton = this.f1154zyhKqkFVOX;
        ViewCompat.m4944Cixm(compoundButton, compoundButton.getContext(), iArr, attributeSet, tintTypedArrayM1521xm.m1540OXoBRSAaYbL(), i, 0);
        try {
            int i3 = R.styleable.CompoundButton_buttonCompat;
            if (!tintTypedArrayM1521xm.m1529DjtfZsNJMl(i3) || (iM1536zyhKq2 = tintTypedArrayM1521xm.m1536zyhKq(i3, 0)) == 0) {
                i2 = R.styleable.CompoundButton_android_button;
                if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i2) && (iM1536zyhKq = tintTypedArrayM1521xm.m1536zyhKq(i2, 0)) != 0) {
                    CompoundButton compoundButton2 = this.f1154zyhKqkFVOX;
                    compoundButton2.setButtonDrawable(AppCompatResources.m558EcrQTnpuWeUzy(compoundButton2.getContext(), iM1536zyhKq));
                }
            } else {
                try {
                    CompoundButton compoundButton3 = this.f1154zyhKqkFVOX;
                    compoundButton3.setButtonDrawable(AppCompatResources.m558EcrQTnpuWeUzy(compoundButton3.getContext(), iM1536zyhKq2));
                } catch (Resources.NotFoundException unused) {
                    i2 = R.styleable.CompoundButton_android_button;
                    if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i2)) {
                        CompoundButton compoundButton4 = this.f1154zyhKqkFVOX;
                        compoundButton4.setButtonDrawable(AppCompatResources.m558EcrQTnpuWeUzy(compoundButton4.getContext(), iM1536zyhKq));
                    }
                }
            }
            int i4 = R.styleable.CompoundButton_buttonTint;
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i4)) {
                CompoundButtonCompat.m5570RSAaYb(this.f1154zyhKqkFVOX, tintTypedArrayM1521xm.m1532ixm(i4));
            }
            int i5 = R.styleable.CompoundButton_buttonTintMode;
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i5)) {
                CompoundButtonCompat.m5573oBRSAaY(this.f1154zyhKqkFVOX, DrawableUtils.m1260oBRSAaY(tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(i5, -1), null));
            }
        } finally {
            tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public PorterDuff.Mode m1026ixm() {
        return this.f1153ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m1027zyhKqkFVOX() {
        Drawable drawableM5572zyhKqkFVOX = CompoundButtonCompat.m5572zyhKqkFVOX(this.f1154zyhKqkFVOX);
        if (drawableM5572zyhKqkFVOX != null) {
            if (this.f1152RSAaYb || this.f1156oBRSAaY) {
                Drawable drawableMutate = DrawableCompat.m4345OXoBRSAaYbL(drawableM5572zyhKqkFVOX).mutate();
                if (this.f1152RSAaYb) {
                    DrawableCompat.m4336RSAaYbLdHgwGP(drawableMutate, this.f1151EcrQTnpuWeUzy);
                }
                if (this.f1156oBRSAaY) {
                    DrawableCompat.m4334EcrQTnpuWeU(drawableMutate, this.f1153ixm);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1154zyhKqkFVOX.getDrawableState());
                }
                this.f1154zyhKqkFVOX.setButtonDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m1028jtfZsNJMlC(ColorStateList colorStateList) {
        this.f1151EcrQTnpuWeUzy = colorStateList;
        this.f1152RSAaYb = true;
        m1027zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m1029qkFVOXoBRSAaY(PorterDuff.Mode mode) {
        this.f1153ixm = mode;
        this.f1156oBRSAaY = true;
        m1027zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m1030oBRSAaY() {
        if (this.f1155jtfZsNJMlC) {
            this.f1155jtfZsNJMlC = false;
        } else {
            this.f1155jtfZsNJMlC = true;
            m1027zyhKqkFVOX();
        }
    }
}
