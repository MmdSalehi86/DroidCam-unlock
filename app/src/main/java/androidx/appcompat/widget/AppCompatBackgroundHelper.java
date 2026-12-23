package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
class AppCompatBackgroundHelper {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public TintInfo f1105RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final View f1107zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TintInfo f1108jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public TintInfo f1109oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f1106ixm = -1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final AppCompatDrawableManager f1104EcrQTnpuWeUzy = AppCompatDrawableManager.m1031EcrQTnpuWeUzy();

    public AppCompatBackgroundHelper(View view) {
        this.f1107zyhKqkFVOX = view;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m1002EcrQTnpuWeUzy() {
        Drawable background = this.f1107zyhKqkFVOX.getBackground();
        if (background != null) {
            if (m1009YbLdHgwGPDjtfZsN() && m1008zyhKqkFVOX(background)) {
                return;
            }
            TintInfo tintInfo = this.f1109oBRSAaY;
            if (tintInfo != null) {
                AppCompatDrawableManager.m1032lCixm(background, tintInfo, this.f1107zyhKqkFVOX.getDrawableState());
                return;
            }
            TintInfo tintInfo2 = this.f1105RSAaYb;
            if (tintInfo2 != null) {
                AppCompatDrawableManager.m1032lCixm(background, tintInfo2, this.f1107zyhKqkFVOX.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public PorterDuff.Mode m1003RSAaYb() {
        TintInfo tintInfo = this.f1109oBRSAaY;
        if (tintInfo != null) {
            return tintInfo.f1685EcrQTnpuWeUzy;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m1004fZsNJMl(PorterDuff.Mode mode) {
        if (this.f1109oBRSAaY == null) {
            this.f1109oBRSAaY = new TintInfo();
        }
        TintInfo tintInfo = this.f1109oBRSAaY;
        tintInfo.f1685EcrQTnpuWeUzy = mode;
        tintInfo.f1687ixm = true;
        m1002EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m1005lCixm(ColorStateList colorStateList) {
        if (this.f1109oBRSAaY == null) {
            this.f1109oBRSAaY = new TintInfo();
        }
        TintInfo tintInfo = this.f1109oBRSAaY;
        tintInfo.f1688zyhKqkFVOX = colorStateList;
        tintInfo.f1686RSAaYb = true;
        m1002EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ColorStateList m1006ixm() {
        TintInfo tintInfo = this.f1109oBRSAaY;
        if (tintInfo != null) {
            return tintInfo.f1688zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m1007puWeUzyhK(ColorStateList colorStateList) {
        if (colorStateList != null) {
            if (this.f1105RSAaYb == null) {
                this.f1105RSAaYb = new TintInfo();
            }
            TintInfo tintInfo = this.f1105RSAaYb;
            tintInfo.f1688zyhKqkFVOX = colorStateList;
            tintInfo.f1686RSAaYb = true;
        } else {
            this.f1105RSAaYb = null;
        }
        m1002EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m1008zyhKqkFVOX(Drawable drawable) {
        if (this.f1108jtfZsNJMlC == null) {
            this.f1108jtfZsNJMlC = new TintInfo();
        }
        TintInfo tintInfo = this.f1108jtfZsNJMlC;
        tintInfo.m1518zyhKqkFVOX();
        ColorStateList colorStateListM4991OXoBRSAaYbL = ViewCompat.m4991OXoBRSAaYbL(this.f1107zyhKqkFVOX);
        if (colorStateListM4991OXoBRSAaYbL != null) {
            tintInfo.f1686RSAaYb = true;
            tintInfo.f1688zyhKqkFVOX = colorStateListM4991OXoBRSAaYbL;
        }
        PorterDuff.Mode modeM4961DjtfZsNJMl = ViewCompat.m4961DjtfZsNJMl(this.f1107zyhKqkFVOX);
        if (modeM4961DjtfZsNJMl != null) {
            tintInfo.f1687ixm = true;
            tintInfo.f1685EcrQTnpuWeUzy = modeM4961DjtfZsNJMl;
        }
        if (!tintInfo.f1686RSAaYb && !tintInfo.f1687ixm) {
            return false;
        }
        AppCompatDrawableManager.m1032lCixm(drawable, tintInfo, this.f1107zyhKqkFVOX.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m1009YbLdHgwGPDjtfZsN() {
        return this.f1105RSAaYb != null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m1010jtfZsNJMlC(Drawable drawable) {
        this.f1106ixm = -1;
        m1007puWeUzyhK(null);
        m1002EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m1011qkFVOXoBRSAaY(int i) {
        this.f1106ixm = i;
        AppCompatDrawableManager appCompatDrawableManager = this.f1104EcrQTnpuWeUzy;
        m1007puWeUzyhK(appCompatDrawableManager != null ? appCompatDrawableManager.m1038jtfZsNJMlC(this.f1107zyhKqkFVOX.getContext(), i) : null);
        m1002EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m1012oBRSAaY(AttributeSet attributeSet, int i) {
        Context context = this.f1107zyhKqkFVOX.getContext();
        int[] iArr = R.styleable.ViewBackgroundHelper;
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context, attributeSet, iArr, i, 0);
        View view = this.f1107zyhKqkFVOX;
        ViewCompat.m4944Cixm(view, view.getContext(), iArr, attributeSet, tintTypedArrayM1521xm.m1540OXoBRSAaYbL(), i, 0);
        try {
            int i2 = R.styleable.ViewBackgroundHelper_android_background;
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i2)) {
                this.f1106ixm = tintTypedArrayM1521xm.m1536zyhKq(i2, -1);
                ColorStateList colorStateListM1038jtfZsNJMlC = this.f1104EcrQTnpuWeUzy.m1038jtfZsNJMlC(this.f1107zyhKqkFVOX.getContext(), this.f1106ixm);
                if (colorStateListM1038jtfZsNJMlC != null) {
                    m1007puWeUzyhK(colorStateListM1038jtfZsNJMlC);
                }
            }
            int i3 = R.styleable.ViewBackgroundHelper_backgroundTint;
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i3)) {
                ViewCompat.m4933hKqkFVOXoB(this.f1107zyhKqkFVOX, tintTypedArrayM1521xm.m1532ixm(i3));
            }
            int i4 = R.styleable.ViewBackgroundHelper_backgroundTintMode;
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i4)) {
                ViewCompat.m5004jtfZsNJMl(this.f1107zyhKqkFVOX, DrawableUtils.m1260oBRSAaY(tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(i4, -1), null));
            }
        } finally {
            tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
        }
    }
}
