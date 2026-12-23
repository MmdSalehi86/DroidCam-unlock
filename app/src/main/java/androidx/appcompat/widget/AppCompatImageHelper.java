package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.view.ViewCompat;
import androidx.core.widget.ImageViewCompat;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageHelper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public TintInfo f1190EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public TintInfo f1191RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public TintInfo f1192ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ImageView f1193zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f1194oBRSAaY = 0;

    public AppCompatImageHelper(ImageView imageView) {
        this.f1193zyhKqkFVOX = imageView;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m1073EcrQTnpuWeUzy() {
        if (this.f1193zyhKqkFVOX.getDrawable() != null) {
            this.f1193zyhKqkFVOX.getDrawable().setLevel(this.f1194oBRSAaY);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final boolean m1074DjtfZs() {
        return this.f1190EcrQTnpuWeUzy != null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ColorStateList m1075RSAaYb() {
        TintInfo tintInfo = this.f1192ixm;
        if (tintInfo != null) {
            return tintInfo.f1688zyhKqkFVOX;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m1076fZsNJMl(ColorStateList colorStateList) {
        if (this.f1192ixm == null) {
            this.f1192ixm = new TintInfo();
        }
        TintInfo tintInfo = this.f1192ixm;
        tintInfo.f1688zyhKqkFVOX = colorStateList;
        tintInfo.f1686RSAaYb = true;
        m1078ixm();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m1077lCixm(int i) {
        if (i != 0) {
            Drawable drawableM558EcrQTnpuWeUzy = AppCompatResources.m558EcrQTnpuWeUzy(this.f1193zyhKqkFVOX.getContext(), i);
            if (drawableM558EcrQTnpuWeUzy != null) {
                DrawableUtils.m1256EcrQTnpuWeUzy(drawableM558EcrQTnpuWeUzy);
            }
            this.f1193zyhKqkFVOX.setImageDrawable(drawableM558EcrQTnpuWeUzy);
        } else {
            this.f1193zyhKqkFVOX.setImageDrawable(null);
        }
        m1078ixm();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m1078ixm() {
        Drawable drawable = this.f1193zyhKqkFVOX.getDrawable();
        if (drawable != null) {
            DrawableUtils.m1256EcrQTnpuWeUzy(drawable);
        }
        if (drawable != null) {
            if (m1074DjtfZs() && m1080zyhKqkFVOX(drawable)) {
                return;
            }
            TintInfo tintInfo = this.f1192ixm;
            if (tintInfo != null) {
                AppCompatDrawableManager.m1032lCixm(drawable, tintInfo, this.f1193zyhKqkFVOX.getDrawableState());
                return;
            }
            TintInfo tintInfo2 = this.f1190EcrQTnpuWeUzy;
            if (tintInfo2 != null) {
                AppCompatDrawableManager.m1032lCixm(drawable, tintInfo2, this.f1193zyhKqkFVOX.getDrawableState());
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m1079puWeUzyhK(Drawable drawable) {
        this.f1194oBRSAaY = drawable.getLevel();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m1080zyhKqkFVOX(Drawable drawable) {
        if (this.f1191RSAaYb == null) {
            this.f1191RSAaYb = new TintInfo();
        }
        TintInfo tintInfo = this.f1191RSAaYb;
        tintInfo.m1518zyhKqkFVOX();
        ColorStateList colorStateListM5591zyhKqkFVOX = ImageViewCompat.m5591zyhKqkFVOX(this.f1193zyhKqkFVOX);
        if (colorStateListM5591zyhKqkFVOX != null) {
            tintInfo.f1686RSAaYb = true;
            tintInfo.f1688zyhKqkFVOX = colorStateListM5591zyhKqkFVOX;
        }
        PorterDuff.Mode modeM5588EcrQTnpuWeUzy = ImageViewCompat.m5588EcrQTnpuWeUzy(this.f1193zyhKqkFVOX);
        if (modeM5588EcrQTnpuWeUzy != null) {
            tintInfo.f1687ixm = true;
            tintInfo.f1685EcrQTnpuWeUzy = modeM5588EcrQTnpuWeUzy;
        }
        if (!tintInfo.f1686RSAaYb && !tintInfo.f1687ixm) {
            return false;
        }
        AppCompatDrawableManager.m1032lCixm(drawable, tintInfo, this.f1193zyhKqkFVOX.getDrawableState());
        return true;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m1081YbLdHgwGPDjtfZsN(PorterDuff.Mode mode) {
        if (this.f1192ixm == null) {
            this.f1192ixm = new TintInfo();
        }
        TintInfo tintInfo = this.f1192ixm;
        tintInfo.f1685EcrQTnpuWeUzy = mode;
        tintInfo.f1687ixm = true;
        m1078ixm();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m1082jtfZsNJMlC() {
        return !(this.f1193zyhKqkFVOX.getBackground() instanceof RippleDrawable);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m1083qkFVOXoBRSAaY(AttributeSet attributeSet, int i) {
        int iM1536zyhKq;
        Context context = this.f1193zyhKqkFVOX.getContext();
        int[] iArr = R.styleable.AppCompatImageView;
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context, attributeSet, iArr, i, 0);
        ImageView imageView = this.f1193zyhKqkFVOX;
        ViewCompat.m4944Cixm(imageView, imageView.getContext(), iArr, attributeSet, tintTypedArrayM1521xm.m1540OXoBRSAaYbL(), i, 0);
        try {
            Drawable drawable = this.f1193zyhKqkFVOX.getDrawable();
            if (drawable == null && (iM1536zyhKq = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.AppCompatImageView_srcCompat, -1)) != -1 && (drawable = AppCompatResources.m558EcrQTnpuWeUzy(this.f1193zyhKqkFVOX.getContext(), iM1536zyhKq)) != null) {
                this.f1193zyhKqkFVOX.setImageDrawable(drawable);
            }
            if (drawable != null) {
                DrawableUtils.m1256EcrQTnpuWeUzy(drawable);
            }
            int i2 = R.styleable.AppCompatImageView_tint;
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i2)) {
                ImageViewCompat.m5590ixm(this.f1193zyhKqkFVOX, tintTypedArrayM1521xm.m1532ixm(i2));
            }
            int i3 = R.styleable.AppCompatImageView_tintMode;
            if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i3)) {
                ImageViewCompat.m5589RSAaYb(this.f1193zyhKqkFVOX, DrawableUtils.m1260oBRSAaY(tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(i3, -1), null));
            }
        } finally {
            tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public PorterDuff.Mode m1084oBRSAaY() {
        TintInfo tintInfo = this.f1192ixm;
        if (tintInfo != null) {
            return tintInfo.f1685EcrQTnpuWeUzy;
        }
        return null;
    }
}
