package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CheckedTextView;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.CheckedTextViewCompat;

/* JADX INFO: loaded from: classes.dex */
class AppCompatCheckedTextViewHelper {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CheckedTextView f1148zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f1149jtfZsNJMlC;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ColorStateList f1145EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public PorterDuff.Mode f1147ixm = null;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f1146RSAaYb = false;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f1150oBRSAaY = false;

    public AppCompatCheckedTextViewHelper(CheckedTextView checkedTextView) {
        this.f1148zyhKqkFVOX = checkedTextView;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ColorStateList m1017EcrQTnpuWeUzy() {
        return this.f1145EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m1018RSAaYb(AttributeSet attributeSet, int i) {
        int i2;
        int iM1536zyhKq;
        int iM1536zyhKq2;
        Context context = this.f1148zyhKqkFVOX.getContext();
        int[] iArr = R.styleable.CheckedTextView;
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context, attributeSet, iArr, i, 0);
        CheckedTextView checkedTextView = this.f1148zyhKqkFVOX;
        ViewCompat.m4944Cixm(checkedTextView, checkedTextView.getContext(), iArr, attributeSet, tintTypedArrayM1521xm.m1540OXoBRSAaYbL(), i, 0);
        try {
            int i3 = R.styleable.CheckedTextView_checkMarkCompat;
            if (!tintTypedArrayM1521xm.m1529DjtfZsNJMl(i3) || (iM1536zyhKq2 = tintTypedArrayM1521xm.m1536zyhKq(i3, 0)) == 0) {
                i2 = R.styleable.CheckedTextView_android_checkMark;
                if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i2) && (iM1536zyhKq = tintTypedArrayM1521xm.m1536zyhKq(i2, 0)) != 0) {
                    CheckedTextView checkedTextView2 = this.f1148zyhKqkFVOX;
                    checkedTextView2.setCheckMarkDrawable(AppCompatResources.m558EcrQTnpuWeUzy(checkedTextView2.getContext(), iM1536zyhKq));
                }
            } else {
                try {
                    CheckedTextView checkedTextView3 = this.f1148zyhKqkFVOX;
                    checkedTextView3.setCheckMarkDrawable(AppCompatResources.m558EcrQTnpuWeUzy(checkedTextView3.getContext(), iM1536zyhKq2));
                } catch (Resources.NotFoundException unused) {
                    i2 = R.styleable.CheckedTextView_android_checkMark;
                    if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i2)) {
                        CheckedTextView checkedTextView4 = this.f1148zyhKqkFVOX;
                        checkedTextView4.setCheckMarkDrawable(AppCompatResources.m558EcrQTnpuWeUzy(checkedTextView4.getContext(), iM1536zyhKq));
                    }
                }
            }
            int i4 = R.styleable.CheckedTextView_checkMarkTint;
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i4)) {
                CheckedTextViewCompat.m5564EcrQTnpuWeUzy(this.f1148zyhKqkFVOX, tintTypedArrayM1521xm.m1532ixm(i4));
            }
            int i5 = R.styleable.CheckedTextView_checkMarkTintMode;
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i5)) {
                CheckedTextViewCompat.m5565ixm(this.f1148zyhKqkFVOX, DrawableUtils.m1260oBRSAaY(tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(i5, -1), null));
            }
        } finally {
            tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public PorterDuff.Mode m1019ixm() {
        return this.f1147ixm;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m1020zyhKqkFVOX() {
        Drawable drawableM5566zyhKqkFVOX = CheckedTextViewCompat.m5566zyhKqkFVOX(this.f1148zyhKqkFVOX);
        if (drawableM5566zyhKqkFVOX != null) {
            if (this.f1146RSAaYb || this.f1150oBRSAaY) {
                Drawable drawableMutate = DrawableCompat.m4345OXoBRSAaYbL(drawableM5566zyhKqkFVOX).mutate();
                if (this.f1146RSAaYb) {
                    DrawableCompat.m4336RSAaYbLdHgwGP(drawableMutate, this.f1145EcrQTnpuWeUzy);
                }
                if (this.f1150oBRSAaY) {
                    DrawableCompat.m4334EcrQTnpuWeU(drawableMutate, this.f1147ixm);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(this.f1148zyhKqkFVOX.getDrawableState());
                }
                this.f1148zyhKqkFVOX.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m1021jtfZsNJMlC(ColorStateList colorStateList) {
        this.f1145EcrQTnpuWeUzy = colorStateList;
        this.f1146RSAaYb = true;
        m1020zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m1022qkFVOXoBRSAaY(PorterDuff.Mode mode) {
        this.f1147ixm = mode;
        this.f1150oBRSAaY = true;
        m1020zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m1023oBRSAaY() {
        if (this.f1149jtfZsNJMlC) {
            this.f1149jtfZsNJMlC = false;
        } else {
            this.f1149jtfZsNJMlC = true;
            m1020zyhKqkFVOX();
        }
    }
}
