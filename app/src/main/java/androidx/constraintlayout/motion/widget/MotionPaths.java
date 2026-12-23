package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.core.motion.utils.Easing;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.ConstraintSet;
import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
class MotionPaths implements Comparable<MotionPaths> {

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static String[] f3855zyhKq = {"position", "x", "y", "width", "height", "pathRotate"};

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public float f3856lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f3857xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f3858OXoBRS;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public float f3860VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public float f3861RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f3862XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public float f3863zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public float f3864eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public MotionController f3866OXoBRSAa;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public double[] f3867sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f3868Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public LinkedHashMap f3870YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public float f3871LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public double[] f3872VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float f3873jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Easing f3874hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f3869EcrQTnpuWeUz = 0;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public float f3865ZsNJMlCixm = Float.NaN;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public float f3859EcrQTnpuWeU = Float.NaN;

    public MotionPaths() {
        int i = Key.f3549jtfZsNJMlC;
        this.f3868Cixm = i;
        this.f3862XoBRSAaYbLdHgw = i;
        this.f3864eUzyhK = Float.NaN;
        this.f3866OXoBRSAa = null;
        this.f3870YbLdHgw = new LinkedHashMap();
        this.f3858OXoBRS = 0;
        this.f3872VOXoBRSAaYb = new double[18];
        this.f3867sNJMlCixm = new double[18];
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m3110DjtfZs(double d, int[] iArr, double[] dArr, float[] fArr, double[] dArr2, float[] fArr2) {
        float f;
        float fSin = this.f3871LdHgwGPDjtfZsNJM;
        float fCos = this.f3873jtfZsNJMlC;
        float f2 = this.f3863zyhKqkFVO;
        float f3 = this.f3856lCixm;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        float f7 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f8 = (float) dArr[i];
            float f9 = (float) dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                fSin = f8;
                f4 = f9;
            } else if (i2 == 2) {
                fCos = f8;
                f6 = f9;
            } else if (i2 == 3) {
                f2 = f8;
                f5 = f9;
            } else if (i2 == 4) {
                f3 = f8;
                f7 = f9;
            }
        }
        float f10 = (f5 / 2.0f) + f4;
        float fCos2 = (f7 / 2.0f) + f6;
        MotionController motionController = this.f3866OXoBRSAa;
        if (motionController != null) {
            float[] fArr3 = new float[2];
            float[] fArr4 = new float[2];
            motionController.m2970lCixm(d, fArr3, fArr4);
            float f11 = fArr3[0];
            float f12 = fArr3[1];
            float f13 = fArr4[0];
            float f14 = fArr4[1];
            f = 2.0f;
            double d2 = fSin;
            double d3 = fCos;
            fSin = (float) ((((double) f11) + (Math.sin(d3) * d2)) - ((double) (f2 / 2.0f)));
            fCos = (float) ((((double) f12) - (Math.cos(d3) * d2)) - ((double) (f3 / 2.0f)));
            double d4 = f4;
            double dSin = ((double) f13) + (Math.sin(d3) * d4);
            double d5 = f6;
            float fCos3 = (float) (dSin + (Math.cos(d3) * d5));
            fCos2 = (float) ((((double) f14) - (d4 * Math.cos(d3))) + (Math.sin(d3) * d5));
            f10 = fCos3;
        } else {
            f = 2.0f;
        }
        fArr[0] = fSin + (f2 / f) + 0.0f;
        fArr[1] = fCos + (f3 / f) + 0.0f;
        fArr2[0] = f10;
        fArr2[1] = fCos2;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m3111RSAaYb(ConstraintSet.Constraint constraint) {
        this.f3874hKqkFVOX = Easing.m2434ixm(constraint.f4290RSAaYb.f4381RSAaYb);
        ConstraintSet.Motion motion = constraint.f4290RSAaYb;
        this.f3868Cixm = motion.f4392oBRSAaY;
        this.f3862XoBRSAaYbLdHgw = motion.f4379EcrQTnpuWeUzy;
        this.f3865ZsNJMlCixm = motion.f4383lCixm;
        this.f3869EcrQTnpuWeUz = motion.f4390jtfZsNJMlC;
        this.f3857xb13f1487 = motion.f4385ixm;
        this.f3859EcrQTnpuWeU = constraint.f4291ixm.f4397oBRSAaY;
        this.f3864eUzyhK = constraint.f4296oBRSAaY.f4358LdHgwGPDjtfZsNJM;
        for (String str : constraint.f4295qkFVOXoBRSAaY.keySet()) {
            ConstraintAttribute constraintAttribute = (ConstraintAttribute) constraint.f4295qkFVOXoBRSAaY.get(str);
            if (constraintAttribute != null && constraintAttribute.m3284qkFVOXoBRSAaY()) {
                this.f3870YbLdHgw.put(str, constraintAttribute);
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m3112fZsNJMl(double[] dArr, int[] iArr) {
        float[] fArr = {this.f3861RSAaY, this.f3871LdHgwGPDjtfZsNJM, this.f3873jtfZsNJMlC, this.f3863zyhKqkFVO, this.f3856lCixm, this.f3865ZsNJMlCixm};
        int i = 0;
        for (int i2 : iArr) {
            if (i2 < 6) {
                dArr[i] = fArr[i2];
                i++;
            }
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int m3113EcrQTnpuWeU(String str) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3870YbLdHgw.get(str);
        if (constraintAttribute == null) {
            return 0;
        }
        return constraintAttribute.m3280puWeUzyhK();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m3114lCixm(MotionPaths motionPaths, boolean[] zArr, String[] strArr, boolean z) {
        boolean zM3121puWeUzyhK = m3121puWeUzyhK(this.f3871LdHgwGPDjtfZsNJM, motionPaths.f3871LdHgwGPDjtfZsNJM);
        boolean zM3121puWeUzyhK2 = m3121puWeUzyhK(this.f3873jtfZsNJMlC, motionPaths.f3873jtfZsNJMlC);
        zArr[0] = zArr[0] | m3121puWeUzyhK(this.f3861RSAaY, motionPaths.f3861RSAaY);
        boolean z2 = zM3121puWeUzyhK | zM3121puWeUzyhK2 | z;
        zArr[1] = zArr[1] | z2;
        zArr[2] = z2 | zArr[2];
        zArr[3] = zArr[3] | m3121puWeUzyhK(this.f3863zyhKqkFVO, motionPaths.f3863zyhKqkFVO);
        zArr[4] = m3121puWeUzyhK(this.f3856lCixm, motionPaths.f3856lCixm) | zArr[4];
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m3115lCixm(int i, int i2, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float fMin;
        float f;
        float f2 = keyPosition.f3553zyhKqkFVOX / 100.0f;
        this.f3860VOXoBRSAa = f2;
        this.f3869EcrQTnpuWeUz = keyPosition.f3597fZsNJMl;
        this.f3858OXoBRS = keyPosition.f3607zyhKqkFVOX;
        float f3 = Float.isNaN(keyPosition.f3604YbLdHgwGPDjtfZsN) ? f2 : keyPosition.f3604YbLdHgwGPDjtfZsN;
        float f4 = Float.isNaN(keyPosition.f3596DjtfZs) ? f2 : keyPosition.f3596DjtfZs;
        float f5 = motionPaths2.f3863zyhKqkFVO;
        float f6 = motionPaths.f3863zyhKqkFVO;
        float f7 = motionPaths2.f3856lCixm;
        float f8 = motionPaths.f3856lCixm;
        this.f3861RSAaY = this.f3860VOXoBRSAa;
        this.f3863zyhKqkFVO = (int) (f6 + ((f5 - f6) * f3));
        this.f3856lCixm = (int) (f8 + ((f7 - f8) * f4));
        int i3 = keyPosition.f3607zyhKqkFVOX;
        if (i3 == 1) {
            float f9 = Float.isNaN(keyPosition.f3602qkFVOXoB) ? f2 : keyPosition.f3602qkFVOXoB;
            float f10 = motionPaths2.f3871LdHgwGPDjtfZsNJM;
            float f11 = motionPaths.f3871LdHgwGPDjtfZsNJM;
            this.f3871LdHgwGPDjtfZsNJM = (f9 * (f10 - f11)) + f11;
            if (!Float.isNaN(keyPosition.f3605zyhKq)) {
                f2 = keyPosition.f3605zyhKq;
            }
            float f12 = motionPaths2.f3873jtfZsNJMlC;
            float f13 = motionPaths.f3873jtfZsNJMlC;
            this.f3873jtfZsNJMlC = (f2 * (f12 - f13)) + f13;
        } else if (i3 != 2) {
            float f14 = Float.isNaN(keyPosition.f3602qkFVOXoB) ? f2 : keyPosition.f3602qkFVOXoB;
            float f15 = motionPaths2.f3871LdHgwGPDjtfZsNJM;
            float f16 = motionPaths.f3871LdHgwGPDjtfZsNJM;
            this.f3871LdHgwGPDjtfZsNJM = (f14 * (f15 - f16)) + f16;
            if (!Float.isNaN(keyPosition.f3605zyhKq)) {
                f2 = keyPosition.f3605zyhKq;
            }
            float f17 = motionPaths2.f3873jtfZsNJMlC;
            float f18 = motionPaths.f3873jtfZsNJMlC;
            this.f3873jtfZsNJMlC = (f2 * (f17 - f18)) + f18;
        } else {
            if (Float.isNaN(keyPosition.f3602qkFVOXoB)) {
                float f19 = motionPaths2.f3871LdHgwGPDjtfZsNJM;
                float f20 = motionPaths.f3871LdHgwGPDjtfZsNJM;
                fMin = ((f19 - f20) * f2) + f20;
            } else {
                fMin = Math.min(f4, f3) * keyPosition.f3602qkFVOXoB;
            }
            this.f3871LdHgwGPDjtfZsNJM = fMin;
            if (Float.isNaN(keyPosition.f3605zyhKq)) {
                float f21 = motionPaths2.f3873jtfZsNJMlC;
                float f22 = motionPaths.f3873jtfZsNJMlC;
                f = (f2 * (f21 - f22)) + f22;
            } else {
                f = keyPosition.f3605zyhKq;
            }
            this.f3873jtfZsNJMlC = f;
        }
        this.f3862XoBRSAaYbLdHgw = motionPaths.f3862XoBRSAaYbLdHgw;
        this.f3874hKqkFVOX = Easing.m2434ixm(keyPosition.f3603puWeUzyhK);
        this.f3868Cixm = keyPosition.f3599lCixm;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m3116sNJMlCixm(float f, float f2, float f3, float f4) {
        this.f3871LdHgwGPDjtfZsNJM = f;
        this.f3873jtfZsNJMlC = f2;
        this.f3863zyhKqkFVO = f3;
        this.f3856lCixm = f4;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m3117DjtfZsNJMl(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f = keyPosition.f3553zyhKqkFVOX / 100.0f;
        this.f3860VOXoBRSAa = f;
        this.f3869EcrQTnpuWeUz = keyPosition.f3597fZsNJMl;
        float f2 = Float.isNaN(keyPosition.f3604YbLdHgwGPDjtfZsN) ? f : keyPosition.f3604YbLdHgwGPDjtfZsN;
        float f3 = Float.isNaN(keyPosition.f3596DjtfZs) ? f : keyPosition.f3596DjtfZs;
        float f4 = motionPaths2.f3863zyhKqkFVO;
        float f5 = motionPaths.f3863zyhKqkFVO;
        float f6 = motionPaths2.f3856lCixm;
        float f7 = motionPaths.f3856lCixm;
        this.f3861RSAaY = this.f3860VOXoBRSAa;
        float f8 = motionPaths.f3871LdHgwGPDjtfZsNJM;
        float f9 = motionPaths.f3873jtfZsNJMlC;
        float f10 = f;
        float f11 = (motionPaths2.f3871LdHgwGPDjtfZsNJM + (f4 / 2.0f)) - ((f5 / 2.0f) + f8);
        float f12 = (motionPaths2.f3873jtfZsNJMlC + (f6 / 2.0f)) - (f9 + (f7 / 2.0f));
        float f13 = (f4 - f5) * f2;
        float f14 = f13 / 2.0f;
        this.f3871LdHgwGPDjtfZsNJM = (int) ((f8 + (f11 * f10)) - f14);
        float f15 = (f6 - f7) * f3;
        float f16 = f15 / 2.0f;
        this.f3873jtfZsNJMlC = (int) ((f9 + (f12 * f10)) - f16);
        this.f3863zyhKqkFVO = (int) (f5 + f13);
        this.f3856lCixm = (int) (f7 + f15);
        float f17 = Float.isNaN(keyPosition.f3602qkFVOXoB) ? f10 : keyPosition.f3602qkFVOXoB;
        float f18 = Float.isNaN(keyPosition.f3598EcrQTnpuWeU) ? 0.0f : keyPosition.f3598EcrQTnpuWeU;
        if (!Float.isNaN(keyPosition.f3605zyhKq)) {
            f10 = keyPosition.f3605zyhKq;
        }
        float f19 = Float.isNaN(keyPosition.f3601RSAaYbLdHgwGP) ? 0.0f : keyPosition.f3601RSAaYbLdHgwGP;
        this.f3858OXoBRS = 0;
        this.f3871LdHgwGPDjtfZsNJM = (int) (((motionPaths.f3871LdHgwGPDjtfZsNJM + (f17 * f11)) + (f19 * f12)) - f14);
        this.f3873jtfZsNJMlC = (int) (((motionPaths.f3873jtfZsNJMlC + (f11 * f18)) + (f12 * f10)) - f16);
        this.f3874hKqkFVOX = Easing.m2434ixm(keyPosition.f3603puWeUzyhK);
        this.f3868Cixm = keyPosition.f3599lCixm;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m3118qkFVOXoB(String str, double[] dArr, int i) {
        ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3870YbLdHgw.get(str);
        int i2 = 0;
        if (constraintAttribute == null) {
            return 0;
        }
        if (constraintAttribute.m3280puWeUzyhK() == 1) {
            dArr[i] = constraintAttribute.m3285oBRSAaY();
            return 1;
        }
        int iM3280puWeUzyhK = constraintAttribute.m3280puWeUzyhK();
        float[] fArr = new float[iM3280puWeUzyhK];
        constraintAttribute.m3283jtfZsNJMlC(fArr);
        while (i2 < iM3280puWeUzyhK) {
            dArr[i] = fArr[i2];
            i2++;
            i++;
        }
        return iM3280puWeUzyhK;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m3119ixm(KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f = keyPosition.f3553zyhKqkFVOX / 100.0f;
        this.f3860VOXoBRSAa = f;
        this.f3869EcrQTnpuWeUz = keyPosition.f3597fZsNJMl;
        float f2 = Float.isNaN(keyPosition.f3604YbLdHgwGPDjtfZsN) ? f : keyPosition.f3604YbLdHgwGPDjtfZsN;
        float f3 = Float.isNaN(keyPosition.f3596DjtfZs) ? f : keyPosition.f3596DjtfZs;
        float f4 = motionPaths2.f3863zyhKqkFVO - motionPaths.f3863zyhKqkFVO;
        float f5 = motionPaths2.f3856lCixm - motionPaths.f3856lCixm;
        this.f3861RSAaY = this.f3860VOXoBRSAa;
        if (!Float.isNaN(keyPosition.f3602qkFVOXoB)) {
            f = keyPosition.f3602qkFVOXoB;
        }
        float f6 = motionPaths.f3871LdHgwGPDjtfZsNJM;
        float f7 = motionPaths.f3863zyhKqkFVO;
        float f8 = motionPaths.f3873jtfZsNJMlC;
        float f9 = motionPaths.f3856lCixm;
        float f10 = f;
        float f11 = (motionPaths2.f3871LdHgwGPDjtfZsNJM + (motionPaths2.f3863zyhKqkFVO / 2.0f)) - ((f7 / 2.0f) + f6);
        float f12 = (motionPaths2.f3873jtfZsNJMlC + (motionPaths2.f3856lCixm / 2.0f)) - ((f9 / 2.0f) + f8);
        float f13 = f11 * f10;
        float f14 = f4 * f2;
        float f15 = f14 / 2.0f;
        this.f3871LdHgwGPDjtfZsNJM = (int) ((f6 + f13) - f15);
        float f16 = f12 * f10;
        float f17 = f5 * f3;
        float f18 = f17 / 2.0f;
        this.f3873jtfZsNJMlC = (int) ((f8 + f16) - f18);
        this.f3863zyhKqkFVO = (int) (f7 + f14);
        this.f3856lCixm = (int) (f9 + f17);
        float f19 = Float.isNaN(keyPosition.f3605zyhKq) ? 0.0f : keyPosition.f3605zyhKq;
        this.f3858OXoBRS = 1;
        float f20 = (int) ((motionPaths.f3871LdHgwGPDjtfZsNJM + f13) - f15);
        float f21 = (int) ((motionPaths.f3873jtfZsNJMlC + f16) - f18);
        this.f3871LdHgwGPDjtfZsNJM = f20 + ((-f12) * f19);
        this.f3873jtfZsNJMlC = f21 + (f11 * f19);
        this.f3862XoBRSAaYbLdHgw = this.f3862XoBRSAaYbLdHgw;
        this.f3874hKqkFVOX = Easing.m2434ixm(keyPosition.f3603puWeUzyhK);
        this.f3868Cixm = keyPosition.f3599lCixm;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m3120EcrQTnpuWeUz(MotionController motionController, MotionPaths motionPaths) {
        double d = ((this.f3871LdHgwGPDjtfZsNJM + (this.f3863zyhKqkFVO / 2.0f)) - motionPaths.f3871LdHgwGPDjtfZsNJM) - (motionPaths.f3863zyhKqkFVO / 2.0f);
        double d2 = ((this.f3873jtfZsNJMlC + (this.f3856lCixm / 2.0f)) - motionPaths.f3873jtfZsNJMlC) - (motionPaths.f3856lCixm / 2.0f);
        this.f3866OXoBRSAa = motionController;
        this.f3871LdHgwGPDjtfZsNJM = (float) Math.hypot(d2, d);
        if (Float.isNaN(this.f3864eUzyhK)) {
            this.f3873jtfZsNJMlC = (float) (Math.atan2(d2, d) + 1.5707963267948966d);
        } else {
            this.f3873jtfZsNJMlC = (float) Math.toRadians(this.f3864eUzyhK);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m3121puWeUzyhK(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m3122YbLdHgwGPDjtfZsN(double d, int[] iArr, double[] dArr, float[] fArr, int i) {
        float fSin = this.f3871LdHgwGPDjtfZsNJM;
        float fCos = this.f3873jtfZsNJMlC;
        float f = this.f3863zyhKqkFVO;
        float f2 = this.f3856lCixm;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f3 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                fSin = f3;
            } else if (i3 == 2) {
                fCos = f3;
            } else if (i3 == 3) {
                f = f3;
            } else if (i3 == 4) {
                f2 = f3;
            }
        }
        MotionController motionController = this.f3866OXoBRSAa;
        if (motionController != null) {
            float[] fArr2 = new float[2];
            motionController.m2970lCixm(d, fArr2, new float[2]);
            float f4 = fArr2[0];
            float f5 = fArr2[1];
            double d2 = f4;
            double d3 = fSin;
            double d4 = fCos;
            fSin = (float) ((d2 + (Math.sin(d4) * d3)) - ((double) (f / 2.0f)));
            fCos = (float) ((((double) f5) - (d3 * Math.cos(d4))) - ((double) (f2 / 2.0f)));
        }
        fArr[i] = fSin + (f / 2.0f) + 0.0f;
        fArr[i + 1] = fCos + (f2 / 2.0f) + 0.0f;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m3123AaYbLdHgwGPDjtfZ(float f, float f2, float[] fArr, int[] iArr, double[] dArr, double[] dArr2) {
        float f3 = 0.0f;
        float f4 = 0.0f;
        float f5 = 0.0f;
        float f6 = 0.0f;
        for (int i = 0; i < iArr.length; i++) {
            float f7 = (float) dArr[i];
            double d = dArr2[i];
            int i2 = iArr[i];
            if (i2 == 1) {
                f3 = f7;
            } else if (i2 == 2) {
                f5 = f7;
            } else if (i2 == 3) {
                f4 = f7;
            } else if (i2 == 4) {
                f6 = f7;
            }
        }
        float f8 = f3 - ((0.0f * f4) / 2.0f);
        float f9 = f5 - ((0.0f * f6) / 2.0f);
        fArr[0] = (f8 * (1.0f - f)) + (((f4 * 1.0f) + f8) * f) + 0.0f;
        fArr[1] = (f9 * (1.0f - f2)) + (((f6 * 1.0f) + f9) * f2) + 0.0f;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public void m3124xm(int i, int i2, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        float f = keyPosition.f3553zyhKqkFVOX / 100.0f;
        this.f3860VOXoBRSAa = f;
        this.f3869EcrQTnpuWeUz = keyPosition.f3597fZsNJMl;
        float f2 = Float.isNaN(keyPosition.f3604YbLdHgwGPDjtfZsN) ? f : keyPosition.f3604YbLdHgwGPDjtfZsN;
        float f3 = Float.isNaN(keyPosition.f3596DjtfZs) ? f : keyPosition.f3596DjtfZs;
        float f4 = motionPaths2.f3863zyhKqkFVO;
        float f5 = motionPaths.f3863zyhKqkFVO;
        float f6 = motionPaths2.f3856lCixm;
        float f7 = motionPaths.f3856lCixm;
        this.f3861RSAaY = this.f3860VOXoBRSAa;
        float f8 = motionPaths.f3871LdHgwGPDjtfZsNJM;
        float f9 = motionPaths.f3873jtfZsNJMlC;
        float f10 = motionPaths2.f3871LdHgwGPDjtfZsNJM + (f4 / 2.0f);
        float f11 = motionPaths2.f3873jtfZsNJMlC + (f6 / 2.0f);
        float f12 = (f4 - f5) * f2;
        this.f3871LdHgwGPDjtfZsNJM = (int) ((f8 + ((f10 - ((f5 / 2.0f) + f8)) * f)) - (f12 / 2.0f));
        float f13 = (f6 - f7) * f3;
        this.f3873jtfZsNJMlC = (int) ((f9 + ((f11 - (f9 + (f7 / 2.0f))) * f)) - (f13 / 2.0f));
        this.f3863zyhKqkFVO = (int) (f5 + f12);
        this.f3856lCixm = (int) (f7 + f13);
        this.f3858OXoBRS = 2;
        if (!Float.isNaN(keyPosition.f3602qkFVOXoB)) {
            this.f3871LdHgwGPDjtfZsNJM = (int) (keyPosition.f3602qkFVOXoB * ((int) (i - this.f3863zyhKqkFVO)));
        }
        if (!Float.isNaN(keyPosition.f3605zyhKq)) {
            this.f3873jtfZsNJMlC = (int) (keyPosition.f3605zyhKq * ((int) (i2 - this.f3856lCixm)));
        }
        this.f3862XoBRSAaYbLdHgw = this.f3862XoBRSAaYbLdHgw;
        this.f3874hKqkFVOX = Easing.m2434ixm(keyPosition.f3603puWeUzyhK);
        this.f3868Cixm = keyPosition.f3599lCixm;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean m3125OXoBRSAaYbL(String str) {
        return this.f3870YbLdHgw.containsKey(str);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m3126zyhKqkFVOX(int[] iArr, double[] dArr, float[] fArr, int i) {
        float f = this.f3871LdHgwGPDjtfZsNJM;
        float fCos = this.f3873jtfZsNJMlC;
        float f2 = this.f3863zyhKqkFVO;
        float f3 = this.f3856lCixm;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            float f4 = (float) dArr[i2];
            int i3 = iArr[i2];
            if (i3 == 1) {
                f = f4;
            } else if (i3 == 2) {
                fCos = f4;
            } else if (i3 == 3) {
                f2 = f4;
            } else if (i3 == 4) {
                f3 = f4;
            }
        }
        MotionController motionController = this.f3866OXoBRSAa;
        if (motionController != null) {
            float fM2969fZsNJMl = motionController.m2969fZsNJMl();
            float fM2987YbLdHgwGPDjtfZsN = this.f3866OXoBRSAa.m2987YbLdHgwGPDjtfZsN();
            double d = f;
            double d2 = fCos;
            float fSin = (float) ((((double) fM2969fZsNJMl) + (Math.sin(d2) * d)) - ((double) (f2 / 2.0f)));
            fCos = (float) ((((double) fM2987YbLdHgwGPDjtfZsN) - (d * Math.cos(d2))) - ((double) (f3 / 2.0f)));
            f = fSin;
        }
        float f5 = f2 + f;
        float f6 = f3 + fCos;
        Float.isNaN(Float.NaN);
        Float.isNaN(Float.NaN);
        fArr[i] = f + 0.0f;
        fArr[i + 1] = fCos + 0.0f;
        fArr[i + 2] = f5 + 0.0f;
        fArr[i + 3] = fCos + 0.0f;
        fArr[i + 4] = f5 + 0.0f;
        fArr[i + 5] = f6 + 0.0f;
        fArr[i + 6] = f + 0.0f;
        fArr[i + 7] = f6 + 0.0f;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(MotionPaths motionPaths) {
        return Float.compare(this.f3861RSAaY, motionPaths.f3861RSAaY);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m3128hKqkFVOX(float f, View view, int[] iArr, double[] dArr, double[] dArr2, double[] dArr3) {
        float f2;
        float fSin = this.f3871LdHgwGPDjtfZsNJM;
        float fCos = this.f3873jtfZsNJMlC;
        float f3 = this.f3863zyhKqkFVO;
        float f4 = this.f3856lCixm;
        if (iArr.length != 0 && this.f3872VOXoBRSAaYb.length <= iArr[iArr.length - 1]) {
            int i = iArr[iArr.length - 1] + 1;
            this.f3872VOXoBRSAaYb = new double[i];
            this.f3867sNJMlCixm = new double[i];
        }
        Arrays.fill(this.f3872VOXoBRSAaYb, Double.NaN);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            double[] dArr4 = this.f3872VOXoBRSAaYb;
            int i3 = iArr[i2];
            dArr4[i3] = dArr[i2];
            this.f3867sNJMlCixm[i3] = dArr2[i2];
        }
        float f5 = Float.NaN;
        int i4 = 0;
        float f6 = 0.0f;
        float f7 = 0.0f;
        float f8 = 0.0f;
        float f9 = 0.0f;
        while (true) {
            double[] dArr5 = this.f3872VOXoBRSAaYb;
            if (i4 >= dArr5.length) {
                break;
            }
            if (Double.isNaN(dArr5[i4]) && (dArr3 == null || dArr3[i4] == 0.0d)) {
                f2 = f5;
            } else {
                double d = dArr3 != null ? dArr3[i4] : 0.0d;
                if (!Double.isNaN(this.f3872VOXoBRSAaYb[i4])) {
                    d = this.f3872VOXoBRSAaYb[i4] + d;
                }
                f2 = f5;
                float f10 = (float) d;
                float f11 = (float) this.f3867sNJMlCixm[i4];
                if (i4 == 1) {
                    f5 = f2;
                    f6 = f11;
                    fSin = f10;
                } else if (i4 == 2) {
                    f5 = f2;
                    f7 = f11;
                    fCos = f10;
                } else if (i4 == 3) {
                    f5 = f2;
                    f8 = f11;
                    f3 = f10;
                } else if (i4 == 4) {
                    f5 = f2;
                    f9 = f11;
                    f4 = f10;
                } else if (i4 == 5) {
                    f5 = f10;
                }
                i4++;
            }
            f5 = f2;
            i4++;
        }
        float f12 = f5;
        MotionController motionController = this.f3866OXoBRSAa;
        if (motionController != null) {
            float[] fArr = new float[2];
            float[] fArr2 = new float[2];
            motionController.m2970lCixm(f, fArr, fArr2);
            float f13 = fArr[0];
            float f14 = fArr[1];
            float f15 = fArr2[0];
            float f16 = fArr2[1];
            double d2 = f13;
            double d3 = fSin;
            double d4 = fCos;
            fSin = (float) ((d2 + (Math.sin(d4) * d3)) - ((double) (f3 / 2.0f)));
            fCos = (float) ((((double) f14) - (Math.cos(d4) * d3)) - ((double) (f4 / 2.0f)));
            double d5 = f15;
            double d6 = f6;
            double dSin = d5 + (Math.sin(d4) * d6);
            double dCos = Math.cos(d4) * d3;
            double d7 = f7;
            float f17 = (float) (dSin + (dCos * d7));
            float fCos2 = (float) ((((double) f16) - (d6 * Math.cos(d4))) + (Math.sin(d4) * d3 * d7));
            if (dArr2.length >= 2) {
                dArr2[0] = f17;
                dArr2[1] = fCos2;
            }
            if (!Float.isNaN(f12)) {
                view.setRotation((float) (((double) f12) + Math.toDegrees(Math.atan2(fCos2, f17))));
            }
        } else if (!Float.isNaN(f12)) {
            view.setRotation((float) (((double) 0.0f) + ((double) f12) + Math.toDegrees(Math.atan2(f7 + (f9 / 2.0f), f6 + (f8 / 2.0f)))));
        }
        if (view instanceof FloatLayout) {
            ((FloatLayout) view).mo2928zyhKqkFVOX(fSin, fCos, f3 + fSin, f4 + fCos);
            return;
        }
        float f18 = fSin + 0.5f;
        int i5 = (int) f18;
        float f19 = fCos + 0.5f;
        int i6 = (int) f19;
        int i7 = (int) (f18 + f3);
        int i8 = (int) (f19 + f4);
        int i9 = i7 - i5;
        int i10 = i8 - i6;
        if (i9 != view.getMeasuredWidth() || i10 != view.getMeasuredHeight()) {
            view.measure(View.MeasureSpec.makeMeasureSpec(i9, 1073741824), View.MeasureSpec.makeMeasureSpec(i10, 1073741824));
        }
        view.layout(i5, i6, i7, i8);
    }

    public MotionPaths(int i, int i2, KeyPosition keyPosition, MotionPaths motionPaths, MotionPaths motionPaths2) {
        int i3 = Key.f3549jtfZsNJMlC;
        this.f3868Cixm = i3;
        this.f3862XoBRSAaYbLdHgw = i3;
        this.f3864eUzyhK = Float.NaN;
        this.f3866OXoBRSAa = null;
        this.f3870YbLdHgw = new LinkedHashMap();
        this.f3858OXoBRS = 0;
        this.f3872VOXoBRSAaYb = new double[18];
        this.f3867sNJMlCixm = new double[18];
        if (motionPaths.f3862XoBRSAaYbLdHgw != Key.f3549jtfZsNJMlC) {
            m3115lCixm(i, i2, keyPosition, motionPaths, motionPaths2);
            return;
        }
        int i4 = keyPosition.f3607zyhKqkFVOX;
        if (i4 == 1) {
            m3119ixm(keyPosition, motionPaths, motionPaths2);
        } else if (i4 != 2) {
            m3117DjtfZsNJMl(keyPosition, motionPaths, motionPaths2);
        } else {
            m3124xm(i, i2, keyPosition, motionPaths, motionPaths2);
        }
    }
}
