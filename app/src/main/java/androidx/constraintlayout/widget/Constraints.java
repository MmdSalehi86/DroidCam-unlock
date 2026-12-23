package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public class Constraints extends ViewGroup {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public ConstraintSet f4413hKqkFVOX;

    public ConstraintSet getConstraintSet() {
        if (this.f4413hKqkFVOX == null) {
            this.f4413hKqkFVOX = new ConstraintSet();
        }
        this.f4413hKqkFVOX.m3347EcrQTnpuWeU(this);
        return this.f4413hKqkFVOX;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public static class LayoutParams extends ConstraintLayout.LayoutParams {

        /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
        public float f4414yhKqkFVOX;

        /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
        public float f4415yhKqkFVOXoB;

        /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
        public float f4416LdHgwGPDj;

        /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
        public float f4417fZsNJMlCix;

        /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
        public float f4418puWeUzyh;

        /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
        public float f4419hKqkFVO;

        /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
        public float f4420zyhKq;

        /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
        public float f4421EcrQTnpuWeUzyhK;

        /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
        public float f4422Cixm;

        /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
        public float f4423HgwGPDjtfZsNJMl;

        /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
        public boolean f4424Cixm;

        /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
        public float f4425bLdHgwGPDjtfZs;

        /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
        public float f4426x9b5a29ab;

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f4415yhKqkFVOXoB = 1.0f;
            this.f4424Cixm = false;
            this.f4414yhKqkFVOX = 0.0f;
            this.f4425bLdHgwGPDjtfZs = 0.0f;
            this.f4416LdHgwGPDj = 0.0f;
            this.f4423HgwGPDjtfZsNJMl = 0.0f;
            this.f4422Cixm = 1.0f;
            this.f4418puWeUzyh = 1.0f;
            this.f4417fZsNJMlCix = 0.0f;
            this.f4419hKqkFVO = 0.0f;
            this.f4421EcrQTnpuWeUzyhK = 0.0f;
            this.f4426x9b5a29ab = 0.0f;
            this.f4420zyhKq = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f4415yhKqkFVOXoB = 1.0f;
            this.f4424Cixm = false;
            this.f4414yhKqkFVOX = 0.0f;
            this.f4425bLdHgwGPDjtfZs = 0.0f;
            this.f4416LdHgwGPDj = 0.0f;
            this.f4423HgwGPDjtfZsNJMl = 0.0f;
            this.f4422Cixm = 1.0f;
            this.f4418puWeUzyh = 1.0f;
            this.f4417fZsNJMlCix = 0.0f;
            this.f4419hKqkFVO = 0.0f;
            this.f4421EcrQTnpuWeUzyhK = 0.0f;
            this.f4426x9b5a29ab = 0.0f;
            this.f4420zyhKq = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ConstraintSet);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.ConstraintSet_android_alpha) {
                    this.f4415yhKqkFVOXoB = typedArrayObtainStyledAttributes.getFloat(index, this.f4415yhKqkFVOXoB);
                } else if (index == R.styleable.ConstraintSet_android_elevation) {
                    this.f4414yhKqkFVOX = typedArrayObtainStyledAttributes.getFloat(index, this.f4414yhKqkFVOX);
                    this.f4424Cixm = true;
                } else if (index == R.styleable.ConstraintSet_android_rotationX) {
                    this.f4416LdHgwGPDj = typedArrayObtainStyledAttributes.getFloat(index, this.f4416LdHgwGPDj);
                } else if (index == R.styleable.ConstraintSet_android_rotationY) {
                    this.f4423HgwGPDjtfZsNJMl = typedArrayObtainStyledAttributes.getFloat(index, this.f4423HgwGPDjtfZsNJMl);
                } else if (index == R.styleable.ConstraintSet_android_rotation) {
                    this.f4425bLdHgwGPDjtfZs = typedArrayObtainStyledAttributes.getFloat(index, this.f4425bLdHgwGPDjtfZs);
                } else if (index == R.styleable.ConstraintSet_android_scaleX) {
                    this.f4422Cixm = typedArrayObtainStyledAttributes.getFloat(index, this.f4422Cixm);
                } else if (index == R.styleable.ConstraintSet_android_scaleY) {
                    this.f4418puWeUzyh = typedArrayObtainStyledAttributes.getFloat(index, this.f4418puWeUzyh);
                } else if (index == R.styleable.ConstraintSet_android_transformPivotX) {
                    this.f4417fZsNJMlCix = typedArrayObtainStyledAttributes.getFloat(index, this.f4417fZsNJMlCix);
                } else if (index == R.styleable.ConstraintSet_android_transformPivotY) {
                    this.f4419hKqkFVO = typedArrayObtainStyledAttributes.getFloat(index, this.f4419hKqkFVO);
                } else if (index == R.styleable.ConstraintSet_android_translationX) {
                    this.f4421EcrQTnpuWeUzyhK = typedArrayObtainStyledAttributes.getFloat(index, this.f4421EcrQTnpuWeUzyhK);
                } else if (index == R.styleable.ConstraintSet_android_translationY) {
                    this.f4426x9b5a29ab = typedArrayObtainStyledAttributes.getFloat(index, this.f4426x9b5a29ab);
                } else if (index == R.styleable.ConstraintSet_android_translationZ) {
                    this.f4420zyhKq = typedArrayObtainStyledAttributes.getFloat(index, this.f4420zyhKq);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
