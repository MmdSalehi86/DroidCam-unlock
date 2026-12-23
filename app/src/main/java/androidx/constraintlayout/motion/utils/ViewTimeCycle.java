package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.constraintlayout.core.motion.utils.CurveFit;
import androidx.constraintlayout.core.motion.utils.KeyCache;
import androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.Array;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public abstract class ViewTimeCycle extends TimeCycleSplineSet {

    public static class AlphaSet extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setAlpha(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    public static class CustomSet extends ViewTimeCycle {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public String f3536DjtfZs;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public float[] f3537EcrQTnpuWeU;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public float[] f3538RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public SparseArray f3539qkFVOXoB;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public SparseArray f3540zyhKq = new SparseArray();

        public CustomSet(String str, SparseArray sparseArray) {
            this.f3536DjtfZs = str.split(",")[1];
            this.f3539qkFVOXoB = sparseArray;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo2493EcrQTnpuWeUzy(int i, float f, float f2, int i2, float f3) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute,...)");
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m2919fZsNJMl(int i, ConstraintAttribute constraintAttribute, float f, int i2, float f2) {
            this.f3539qkFVOXoB.append(i, constraintAttribute);
            this.f3540zyhKq.append(i, new float[]{f, f2});
            this.f2908EcrQTnpuWeUzy = Math.max(this.f2908EcrQTnpuWeUzy, i2);
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            this.f2914zyhKqkFVOX.mo2420oBRSAaY(f, this.f3538RSAaYbLdHgwGP);
            float[] fArr = this.f3538RSAaYbLdHgwGP;
            float f2 = fArr[fArr.length - 2];
            float f3 = fArr[fArr.length - 1];
            long j2 = j - this.f2911lCixm;
            if (Float.isNaN(this.f2910fZsNJMl)) {
                float fM2440zyhKqkFVOX = keyCache.m2440zyhKqkFVOX(view, this.f3536DjtfZs, 0);
                this.f2910fZsNJMl = fM2440zyhKqkFVOX;
                if (Float.isNaN(fM2440zyhKqkFVOX)) {
                    this.f2910fZsNJMl = 0.0f;
                }
            }
            float f4 = (float) ((((double) this.f2910fZsNJMl) + ((j2 * 1.0E-9d) * ((double) f2))) % 1.0d);
            this.f2910fZsNJMl = f4;
            this.f2911lCixm = j;
            float fM2496zyhKqkFVOX = m2496zyhKqkFVOX(f4);
            this.f2913puWeUzyhK = false;
            int i = 0;
            while (true) {
                float[] fArr2 = this.f3537EcrQTnpuWeU;
                if (i >= fArr2.length) {
                    break;
                }
                boolean z = this.f2913puWeUzyhK;
                float f5 = this.f3538RSAaYbLdHgwGP[i];
                this.f2913puWeUzyhK = z | (((double) f5) != 0.0d);
                fArr2[i] = (f5 * fM2496zyhKqkFVOX) + f3;
                i++;
            }
            ((ConstraintAttribute) this.f3539qkFVOXoB.valueAt(0)).m3282YbLdHgwGPDjtfZsN(view, this.f3537EcrQTnpuWeU);
            if (f2 != 0.0f) {
                this.f2913puWeUzyhK = true;
            }
            return this.f2913puWeUzyhK;
        }

        @Override // androidx.constraintlayout.core.motion.utils.TimeCycleSplineSet
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo2497oBRSAaY(int i) {
            int size = this.f3539qkFVOXoB.size();
            int iM3280puWeUzyhK = ((ConstraintAttribute) this.f3539qkFVOXoB.valueAt(0)).m3280puWeUzyhK();
            double[] dArr = new double[size];
            int i2 = iM3280puWeUzyhK + 2;
            this.f3538RSAaYbLdHgwGP = new float[i2];
            this.f3537EcrQTnpuWeU = new float[iM3280puWeUzyhK];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, i2);
            for (int i3 = 0; i3 < size; i3++) {
                int iKeyAt = this.f3539qkFVOXoB.keyAt(i3);
                ConstraintAttribute constraintAttribute = (ConstraintAttribute) this.f3539qkFVOXoB.valueAt(i3);
                float[] fArr = (float[]) this.f3540zyhKq.valueAt(i3);
                dArr[i3] = ((double) iKeyAt) * 0.01d;
                constraintAttribute.m3283jtfZsNJMlC(this.f3538RSAaYbLdHgwGP);
                int i4 = 0;
                while (true) {
                    float[] fArr2 = this.f3538RSAaYbLdHgwGP;
                    if (i4 < fArr2.length) {
                        dArr2[i3][i4] = fArr2[i4];
                        i4++;
                    }
                }
                double[] dArr3 = dArr2[i3];
                dArr3[iM3280puWeUzyhK] = fArr[0];
                dArr3[iM3280puWeUzyhK + 1] = fArr[1];
            }
            this.f2914zyhKqkFVOX = CurveFit.m2433zyhKqkFVOX(i, dArr, dArr2);
        }
    }

    public static class ElevationSet extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setElevation(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    public static class PathRotate extends ViewTimeCycle {
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean m2920fZsNJMl(View view, KeyCache keyCache, float f, long j, double d, double d2) {
            view.setRotation(m2918jtfZsNJMlC(f, j, view, keyCache) + ((float) Math.toDegrees(Math.atan2(d2, d))));
            return this.f2913puWeUzyhK;
        }

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            return this.f2913puWeUzyhK;
        }
    }

    public static class ProgressSet extends ViewTimeCycle {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean f3541DjtfZs = false;

        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            ProgressSet progressSet;
            Method method;
            if (view instanceof MotionLayout) {
                progressSet = this;
                ((MotionLayout) view).setProgress(m2918jtfZsNJMlC(f, j, view, keyCache));
            } else {
                progressSet = this;
                if (progressSet.f3541DjtfZs) {
                    return false;
                }
                try {
                    method = view.getClass().getMethod("setProgress", Float.TYPE);
                } catch (NoSuchMethodException unused) {
                    progressSet.f3541DjtfZs = true;
                    method = null;
                }
                if (method != null) {
                    try {
                        method.invoke(view, Float.valueOf(progressSet.m2918jtfZsNJMlC(f, j, view, keyCache)));
                    } catch (IllegalAccessException e) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e);
                    } catch (InvocationTargetException e2) {
                        Log.e("ViewTimeCycle", "unable to setProgress", e2);
                    }
                }
            }
            return progressSet.f2913puWeUzyhK;
        }
    }

    public static class RotationSet extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setRotation(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    public static class RotationXset extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setRotationX(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    public static class RotationYset extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setRotationY(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    public static class ScaleXset extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setScaleX(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    public static class ScaleYset extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setScaleY(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    public static class TranslationXset extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationX(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    public static class TranslationYset extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationY(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    public static class TranslationZset extends ViewTimeCycle {
        @Override // androidx.constraintlayout.motion.utils.ViewTimeCycle
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache) {
            view.setTranslationZ(m2918jtfZsNJMlC(f, j, view, keyCache));
            return this.f2913puWeUzyhK;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static ViewTimeCycle m2916qkFVOXoBRSAaY(String str, SparseArray sparseArray) {
        return new CustomSet(str, sparseArray);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public abstract boolean mo2917lCixm(View view, float f, long j, KeyCache keyCache);

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float m2918jtfZsNJMlC(float f, long j, View view, KeyCache keyCache) {
        this.f2914zyhKqkFVOX.mo2420oBRSAaY(f, this.f2916qkFVOXoBRSAaY);
        float[] fArr = this.f2916qkFVOXoBRSAaY;
        float f2 = fArr[1];
        if (f2 == 0.0f) {
            this.f2913puWeUzyhK = false;
            return fArr[2];
        }
        if (Float.isNaN(this.f2910fZsNJMl)) {
            float fM2440zyhKqkFVOX = keyCache.m2440zyhKqkFVOX(view, this.f2915jtfZsNJMlC, 0);
            this.f2910fZsNJMl = fM2440zyhKqkFVOX;
            if (Float.isNaN(fM2440zyhKqkFVOX)) {
                this.f2910fZsNJMl = 0.0f;
            }
        }
        float f3 = (float) ((((double) this.f2910fZsNJMl) + (((j - this.f2911lCixm) * 1.0E-9d) * ((double) f2))) % 1.0d);
        this.f2910fZsNJMl = f3;
        keyCache.m2439EcrQTnpuWeUzy(view, this.f2915jtfZsNJMlC, 0, f3);
        this.f2911lCixm = j;
        float f4 = this.f2916qkFVOXoBRSAaY[0];
        float fM2496zyhKqkFVOX = (m2496zyhKqkFVOX(this.f2910fZsNJMl) * f4) + this.f2916qkFVOXoBRSAaY[2];
        this.f2913puWeUzyhK = (f4 == 0.0f && f2 == 0.0f) ? false : true;
        return fM2496zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static ViewTimeCycle m2915puWeUzyhK(String str, long j) {
        ViewTimeCycle rotationXset;
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1249320806:
                if (str.equals(WjRk.sLUrHyzXVH)) {
                    b = 0;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    b = 1;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    b = 2;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    b = 3;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    b = 4;
                }
                break;
            case -1001078227:
                if (str.equals("progress")) {
                    b = 5;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 6;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 7;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    b = 8;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    b = 9;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    b = 10;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    b = 11;
                }
                break;
        }
        switch (b) {
            case 0:
                rotationXset = new RotationXset();
                break;
            case 1:
                rotationXset = new RotationYset();
                break;
            case 2:
                rotationXset = new TranslationXset();
                break;
            case 3:
                rotationXset = new TranslationYset();
                break;
            case 4:
                rotationXset = new TranslationZset();
                break;
            case 5:
                rotationXset = new ProgressSet();
                break;
            case 6:
                rotationXset = new ScaleXset();
                break;
            case 7:
                rotationXset = new ScaleYset();
                break;
            case 8:
                rotationXset = new RotationSet();
                break;
            case 9:
                rotationXset = new ElevationSet();
                break;
            case 10:
                rotationXset = new PathRotate();
                break;
            case 11:
                rotationXset = new AlphaSet();
                break;
            default:
                return null;
        }
        rotationXset.m2495ixm(j);
        return rotationXset;
    }
}
