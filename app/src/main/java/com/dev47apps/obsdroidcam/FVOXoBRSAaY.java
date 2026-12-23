package com.dev47apps.obsdroidcam;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ဣF㪌VᩐçሌOᬠÕ㘡ØᑿX㜦ÞㆨöょÒᴧäᲖo㛳Bぁí㫰ü㰻ÎᏘÔᬏý㺎R㺋SᢶAᶙÑ㙔aゆê㩞ãቝæὊY, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class FVOXoBRSAaY extends C1007o5 {

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public EcrQTnpuWeUzy f20466RSAaYbLdHg;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ဣF㪌VᩐçሌOᬠÕ㘡ØᑿX㜦ÞㆨöょÒᴧäᲖo㛳Bぁí㫰ü㰻ÎᏘÔᬏý㺎R㺋SᢶAᶙÑ㙔aゆê㩞ãቝæὊY$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public static class ixm extends FVOXoBRSAaY {
        public ixm(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
            super(ecrQTnpuWeUzy);
        }

        @Override // com.dev47apps.obsdroidcam.C1007o5
        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
        public void mo20967sNJMlCixm(Canvas canvas) {
            if (this.f20466RSAaYbLdHg.f20467AaYbLdHgwGPDjtfZ.isEmpty()) {
                super.mo20967sNJMlCixm(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f20466RSAaYbLdHg.f20467AaYbLdHgwGPDjtfZ);
            } else {
                canvas.clipRect(this.f20466RSAaYbLdHg.f20467AaYbLdHgwGPDjtfZ, Region.Op.DIFFERENCE);
            }
            super.mo20967sNJMlCixm(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public static FVOXoBRSAaY m22068HgwGPDjtf(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        return new ixm(ecrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public static FVOXoBRSAaY m22070oBRSAaYbLdHgwGPD(C1028oi c1028oi) {
        if (c1028oi == null) {
            c1028oi = new C1028oi();
        }
        return m22068HgwGPDjtf(new EcrQTnpuWeUzy(c1028oi, new RectF()));
    }

    @Override // com.dev47apps.obsdroidcam.C1007o5, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f20466RSAaYbLdHg = new EcrQTnpuWeUzy(this.f20466RSAaYbLdHg);
        return this;
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public void m22071yhKqkFVOX(float f, float f2, float f3, float f4) {
        if (f == this.f20466RSAaYbLdHg.f20467AaYbLdHgwGPDjtfZ.left && f2 == this.f20466RSAaYbLdHg.f20467AaYbLdHgwGPDjtfZ.top && f3 == this.f20466RSAaYbLdHg.f20467AaYbLdHgwGPDjtfZ.right && f4 == this.f20466RSAaYbLdHg.f20467AaYbLdHgwGPDjtfZ.bottom) {
            return;
        }
        this.f20466RSAaYbLdHg.f20467AaYbLdHgwGPDjtfZ.set(f, f2, f3, f4);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public boolean m22072yhKqkFVOXoB() {
        return !this.f20466RSAaYbLdHg.f20467AaYbLdHgwGPDjtfZ.isEmpty();
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public void m22073Cixm() {
        m22071yhKqkFVOX(0.0f, 0.0f, 0.0f, 0.0f);
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public void m22074bLdHgwGPDjtfZs(RectF rectF) {
        m22071yhKqkFVOX(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ဣF㪌VᩐçሌOᬠÕ㘡ØᑿX㜦ÞㆨöょÒᴧäᲖo㛳Bぁí㫰ü㰻ÎᏘÔᬏý㺎R㺋SᢶAᶙÑ㙔aゆê㩞ãቝæὊY$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy extends C1007o5.ixm {

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public final RectF f20467AaYbLdHgwGPDjtfZ;

        @Override // com.dev47apps.obsdroidcam.C1007o5.ixm, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            FVOXoBRSAaY fVOXoBRSAaYM22068HgwGPDjtf = FVOXoBRSAaY.m22068HgwGPDjtf(this);
            fVOXoBRSAaYM22068HgwGPDjtf.invalidateSelf();
            return fVOXoBRSAaYM22068HgwGPDjtf;
        }

        public EcrQTnpuWeUzy(C1028oi c1028oi, RectF rectF) {
            super(c1028oi, null);
            this.f20467AaYbLdHgwGPDjtfZ = rectF;
        }

        public EcrQTnpuWeUzy(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
            super(ecrQTnpuWeUzy);
            this.f20467AaYbLdHgwGPDjtfZ = ecrQTnpuWeUzy.f20467AaYbLdHgwGPDjtfZ;
        }
    }

    public FVOXoBRSAaY(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        super(ecrQTnpuWeUzy);
        this.f20466RSAaYbLdHg = ecrQTnpuWeUzy;
    }
}
