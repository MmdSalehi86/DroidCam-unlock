package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.SeekBar;
import androidx.appcompat.R;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes.dex */
class AppCompatSeekBarHelper extends AppCompatProgressBarHelper {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final SeekBar f1230RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f1231lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f1232puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ColorStateList f1233jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public PorterDuff.Mode f1234qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Drawable f1235oBRSAaY;

    public AppCompatSeekBarHelper(SeekBar seekBar) {
        super(seekBar);
        this.f1233jtfZsNJMlC = null;
        this.f1234qkFVOXoBRSAaY = null;
        this.f1232puWeUzyhK = false;
        this.f1231lCixm = false;
        this.f1230RSAaYb = seekBar;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m1102fZsNJMl(Drawable drawable) {
        Drawable drawable2 = this.f1235oBRSAaY;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f1235oBRSAaY = drawable;
        if (drawable != null) {
            drawable.setCallback(this.f1230RSAaYb);
            DrawableCompat.m4337qkFVOXoB(drawable, this.f1230RSAaYb.getLayoutDirection());
            if (drawable.isStateful()) {
                drawable.setState(this.f1230RSAaYb.getDrawableState());
            }
            m1105jtfZsNJMlC();
        }
        this.f1230RSAaYb.invalidate();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m1103lCixm() {
        Drawable drawable = this.f1235oBRSAaY;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // androidx.appcompat.widget.AppCompatProgressBarHelper
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo1092ixm(AttributeSet attributeSet, int i) {
        super.mo1092ixm(attributeSet, i);
        Context context = this.f1230RSAaYb.getContext();
        int[] iArr = R.styleable.AppCompatSeekBar;
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(context, attributeSet, iArr, i, 0);
        SeekBar seekBar = this.f1230RSAaYb;
        ViewCompat.m4944Cixm(seekBar, seekBar.getContext(), iArr, attributeSet, tintTypedArrayM1521xm.m1540OXoBRSAaYbL(), i, 0);
        Drawable drawableM1533puWeUzyhK = tintTypedArrayM1521xm.m1533puWeUzyhK(R.styleable.AppCompatSeekBar_android_thumb);
        if (drawableM1533puWeUzyhK != null) {
            this.f1230RSAaYb.setThumb(drawableM1533puWeUzyhK);
        }
        m1102fZsNJMl(tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.AppCompatSeekBar_tickMark));
        int i2 = R.styleable.AppCompatSeekBar_tickMarkTintMode;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i2)) {
            this.f1234qkFVOXoBRSAaY = DrawableUtils.m1260oBRSAaY(tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(i2, -1), this.f1234qkFVOXoBRSAaY);
            this.f1231lCixm = true;
        }
        int i3 = R.styleable.AppCompatSeekBar_tickMarkTint;
        if (tintTypedArrayM1521xm.m1529DjtfZsNJMl(i3)) {
            this.f1233jtfZsNJMlC = tintTypedArrayM1521xm.m1532ixm(i3);
            this.f1232puWeUzyhK = true;
        }
        tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
        m1105jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m1104puWeUzyhK() {
        Drawable drawable = this.f1235oBRSAaY;
        if (drawable != null && drawable.isStateful() && drawable.setState(this.f1230RSAaYb.getDrawableState())) {
            this.f1230RSAaYb.invalidateDrawable(drawable);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m1105jtfZsNJMlC() {
        Drawable drawable = this.f1235oBRSAaY;
        if (drawable != null) {
            if (this.f1232puWeUzyhK || this.f1231lCixm) {
                Drawable drawableM4345OXoBRSAaYbL = DrawableCompat.m4345OXoBRSAaYbL(drawable.mutate());
                this.f1235oBRSAaY = drawableM4345OXoBRSAaYbL;
                if (this.f1232puWeUzyhK) {
                    DrawableCompat.m4336RSAaYbLdHgwGP(drawableM4345OXoBRSAaYbL, this.f1233jtfZsNJMlC);
                }
                if (this.f1231lCixm) {
                    DrawableCompat.m4334EcrQTnpuWeU(this.f1235oBRSAaY, this.f1234qkFVOXoBRSAaY);
                }
                if (this.f1235oBRSAaY.isStateful()) {
                    this.f1235oBRSAaY.setState(this.f1230RSAaYb.getDrawableState());
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m1106qkFVOXoBRSAaY(Canvas canvas) {
        if (this.f1235oBRSAaY != null) {
            int max = this.f1230RSAaYb.getMax();
            if (max > 1) {
                int intrinsicWidth = this.f1235oBRSAaY.getIntrinsicWidth();
                int intrinsicHeight = this.f1235oBRSAaY.getIntrinsicHeight();
                int i = intrinsicWidth >= 0 ? intrinsicWidth / 2 : 1;
                int i2 = intrinsicHeight >= 0 ? intrinsicHeight / 2 : 1;
                this.f1235oBRSAaY.setBounds(-i, -i2, i, i2);
                float width = ((this.f1230RSAaYb.getWidth() - this.f1230RSAaYb.getPaddingLeft()) - this.f1230RSAaYb.getPaddingRight()) / max;
                int iSave = canvas.save();
                canvas.translate(this.f1230RSAaYb.getPaddingLeft(), this.f1230RSAaYb.getHeight() / 2);
                for (int i3 = 0; i3 <= max; i3++) {
                    this.f1235oBRSAaY.draw(canvas);
                    canvas.translate(width, 0.0f);
                }
                canvas.restoreToCount(iSave);
            }
        }
    }
}
