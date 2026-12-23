package androidx.vectordrawable.graphics.drawable;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Build;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import android.view.InflateException;
import androidx.coordinatorlayout.vvWU.tyUi;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.graphics.PathParser;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class AnimatorInflaterCompat {

    public static class PathDataEvaluator implements TypeEvaluator<PathParser.PathDataNode[]> {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public PathParser.PathDataNode[] f15107zyhKqkFVOX;

        @Override // android.animation.TypeEvaluator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public PathParser.PathDataNode[] evaluate(float f, PathParser.PathDataNode[] pathDataNodeArr, PathParser.PathDataNode[] pathDataNodeArr2) {
            if (!PathParser.m4248EcrQTnpuWeUzy(pathDataNodeArr, pathDataNodeArr2)) {
                throw new IllegalArgumentException("Can't interpolate between two incompatible pathData");
            }
            if (!PathParser.m4248EcrQTnpuWeUzy(this.f15107zyhKqkFVOX, pathDataNodeArr)) {
                this.f15107zyhKqkFVOX = PathParser.m4256jtfZsNJMlC(pathDataNodeArr);
            }
            for (int i = 0; i < pathDataNodeArr.length; i++) {
                this.f15107zyhKqkFVOX[i].m4267puWeUzyhK(pathDataNodeArr[i], pathDataNodeArr2[i], f);
            }
            return this.f15107zyhKqkFVOX;
        }
    }

    private AnimatorInflaterCompat() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Animator m15242EcrQTnpuWeUzy(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet, AnimatorSet animatorSet, int i, float f) throws XmlPullParserException, IOException {
        int i2;
        int depth = xmlPullParser.getDepth();
        Animator animatorM15243DjtfZs = null;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            i2 = 0;
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("objectAnimator")) {
                    animatorM15243DjtfZs = m15255zyhKq(context, resources, theme, attributeSet, f, xmlPullParser);
                } else if (name.equals("animator")) {
                    animatorM15243DjtfZs = m15243DjtfZs(context, resources, theme, attributeSet, null, f, xmlPullParser);
                } else if (name.equals("set")) {
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15084puWeUzyhK);
                    m15242EcrQTnpuWeUzy(context, resources, theme, xmlPullParser, attributeSet, animatorSet2, TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "ordering", 0, 0), f);
                    typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
                    animatorM15243DjtfZs = animatorSet2;
                } else {
                    if (!name.equals("propertyValuesHolder")) {
                        throw new RuntimeException("Unknown animator name: " + xmlPullParser.getName());
                    }
                    PropertyValuesHolder[] propertyValuesHolderArrM15246EcrQTnpuWeU = m15246EcrQTnpuWeU(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser));
                    if (propertyValuesHolderArrM15246EcrQTnpuWeU != null && (animatorM15243DjtfZs instanceof ValueAnimator)) {
                        ((ValueAnimator) animatorM15243DjtfZs).setValues(propertyValuesHolderArrM15246EcrQTnpuWeU);
                    }
                    i2 = 1;
                }
                if (animatorSet != null && i2 == 0) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(animatorM15243DjtfZs);
                }
            }
        }
        if (animatorSet != null && arrayList != null) {
            Animator[] animatorArr = new Animator[arrayList.size()];
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                animatorArr[i2] = (Animator) obj;
                i2++;
            }
            if (i == 0) {
                animatorSet.playTogether(animatorArr);
                return animatorM15243DjtfZs;
            }
            animatorSet.playSequentially(animatorArr);
        }
        return animatorM15243DjtfZs;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static ValueAnimator m15243DjtfZs(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, ValueAnimator valueAnimator, float f, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15088qkFVOXoBRSAaY);
        TypedArray typedArrayM4202YbLdHgwGPDjtfZsN2 = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15086YbLdHgwGPDjtfZsN);
        if (valueAnimator == null) {
            valueAnimator = new ValueAnimator();
        }
        m15259zyhKqkFVOX(valueAnimator, typedArrayM4202YbLdHgwGPDjtfZsN, typedArrayM4202YbLdHgwGPDjtfZsN2, f, xmlPullParser);
        int iM4200puWeUzyhK = TypedArrayUtils.m4200puWeUzyhK(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "interpolator", 0, 0);
        if (iM4200puWeUzyhK > 0) {
            valueAnimator.setInterpolator(AnimationUtilsCompat.m15241zyhKqkFVOX(context, iM4200puWeUzyhK));
        }
        typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        if (typedArrayM4202YbLdHgwGPDjtfZsN2 != null) {
            typedArrayM4202YbLdHgwGPDjtfZsN2.recycle();
        }
        return valueAnimator;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m15244RSAaYb(Keyframe[] keyframeArr, float f, int i, int i2) {
        float f2 = f / ((i2 - i) + 2);
        while (i <= i2) {
            keyframeArr[i].setFraction(keyframeArr[i - 1].getFraction() + f2);
            i++;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static Animator m15245fZsNJMl(Context context, Resources resources, Resources.Theme theme, int i) {
        return m15254YbLdHgwGPDjtfZsN(context, resources, theme, i, 1.0f);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static PropertyValuesHolder[] m15246EcrQTnpuWeU(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        int i;
        XmlPullParser xmlPullParser2 = xmlPullParser;
        ArrayList arrayList = null;
        while (true) {
            int eventType = xmlPullParser2.getEventType();
            if (eventType == 3 || eventType == 1) {
                break;
            }
            if (eventType != 2) {
                xmlPullParser2.next();
            } else {
                if (xmlPullParser2.getName().equals("propertyValuesHolder")) {
                    TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15082lCixm);
                    String strM4198lCixm = TypedArrayUtils.m4198lCixm(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser2, "propertyName", 3);
                    int iM4204qkFVOXoBRSAaY = TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser2, "valueType", 2, 4);
                    PropertyValuesHolder propertyValuesHolderM15249RSAaYbLdHgwGP = m15249RSAaYbLdHgwGP(context, resources, theme, xmlPullParser2, strM4198lCixm, iM4204qkFVOXoBRSAaY);
                    if (propertyValuesHolderM15249RSAaYbLdHgwGP == null) {
                        propertyValuesHolderM15249RSAaYbLdHgwGP = m15260oBRSAaY(typedArrayM4202YbLdHgwGPDjtfZsN, iM4204qkFVOXoBRSAaY, 0, 1, strM4198lCixm);
                    }
                    if (propertyValuesHolderM15249RSAaYbLdHgwGP != null) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(propertyValuesHolderM15249RSAaYbLdHgwGP);
                    }
                    typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
                }
                xmlPullParser.next();
                xmlPullParser2 = xmlPullParser;
            }
        }
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[size];
        for (i = 0; i < size; i++) {
            propertyValuesHolderArr[i] = (PropertyValuesHolder) arrayList.get(i);
        }
        return propertyValuesHolderArr;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static Animator m15247lCixm(Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? AnimatorInflater.loadAnimator(context, i) : m15245fZsNJMl(context, context.getResources(), context.getTheme(), i);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static void m15248DjtfZsNJMl(Path path, ObjectAnimator objectAnimator, float f, String str, String str2) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        ArrayList arrayList = new ArrayList();
        float f2 = 0.0f;
        arrayList.add(Float.valueOf(0.0f));
        float length = 0.0f;
        do {
            length += pathMeasure.getLength();
            arrayList.add(Float.valueOf(length));
        } while (pathMeasure.nextContour());
        PathMeasure pathMeasure2 = new PathMeasure(path, false);
        int iMin = Math.min(100, ((int) (length / f)) + 1);
        float[] fArr = new float[iMin];
        float[] fArr2 = new float[iMin];
        float[] fArr3 = new float[2];
        float f3 = length / (iMin - 1);
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= iMin) {
                break;
            }
            pathMeasure2.getPosTan(f2 - ((Float) arrayList.get(i2)).floatValue(), fArr3, null);
            fArr[i] = fArr3[0];
            fArr2[i] = fArr3[1];
            f2 += f3;
            int i3 = i2 + 1;
            if (i3 < arrayList.size() && f2 > ((Float) arrayList.get(i3)).floatValue()) {
                pathMeasure2.nextContour();
                i2 = i3;
            }
            i++;
        }
        PropertyValuesHolder propertyValuesHolderOfFloat = str != null ? PropertyValuesHolder.ofFloat(str, fArr) : null;
        PropertyValuesHolder propertyValuesHolderOfFloat2 = str2 != null ? PropertyValuesHolder.ofFloat(str2, fArr2) : null;
        if (propertyValuesHolderOfFloat == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat2);
        } else if (propertyValuesHolderOfFloat2 == null) {
            objectAnimator.setValues(propertyValuesHolderOfFloat);
        } else {
            objectAnimator.setValues(propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static PropertyValuesHolder m15249RSAaYbLdHgwGP(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, String str, int i) throws XmlPullParserException, IOException {
        int size;
        Context context2;
        Resources.Theme theme2;
        XmlPullParser xmlPullParser2;
        ArrayList arrayList = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 3 || next == 1) {
                break;
            }
            if (xmlPullParser.getName().equals("keyframe")) {
                if (i == 4) {
                    i = m15257qkFVOXoBRSAaY(resources, theme, Xml.asAttributeSet(xmlPullParser), xmlPullParser);
                }
                int i2 = i;
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
                Keyframe keyframeM15250qkFVOXoB = m15250qkFVOXoB(context2, resources, theme2, Xml.asAttributeSet(xmlPullParser), i2, xmlPullParser2);
                if (keyframeM15250qkFVOXoB != null) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(keyframeM15250qkFVOXoB);
                }
                xmlPullParser2.next();
                i = i2;
            } else {
                context2 = context;
                theme2 = theme;
                xmlPullParser2 = xmlPullParser;
            }
            context = context2;
            theme = theme2;
            xmlPullParser = xmlPullParser2;
        }
        if (arrayList == null || (size = arrayList.size()) <= 0) {
            return null;
        }
        Keyframe keyframe = (Keyframe) arrayList.get(0);
        Keyframe keyframe2 = (Keyframe) arrayList.get(size - 1);
        float fraction = keyframe2.getFraction();
        if (fraction < 1.0f) {
            if (fraction < 0.0f) {
                keyframe2.setFraction(1.0f);
            } else {
                arrayList.add(arrayList.size(), m15251ixm(keyframe2, 1.0f));
                size++;
            }
        }
        float fraction2 = keyframe.getFraction();
        if (fraction2 != 0.0f) {
            if (fraction2 < 0.0f) {
                keyframe.setFraction(0.0f);
            } else {
                arrayList.add(0, m15251ixm(keyframe, 0.0f));
                size++;
            }
        }
        Keyframe[] keyframeArr = new Keyframe[size];
        arrayList.toArray(keyframeArr);
        for (int i3 = 0; i3 < size; i3++) {
            Keyframe keyframe3 = keyframeArr[i3];
            if (keyframe3.getFraction() < 0.0f) {
                if (i3 == 0) {
                    keyframe3.setFraction(0.0f);
                } else {
                    int i4 = size - 1;
                    if (i3 == i4) {
                        keyframe3.setFraction(1.0f);
                    } else {
                        int i5 = i3;
                        for (int i6 = i3 + 1; i6 < i4 && keyframeArr[i6].getFraction() < 0.0f; i6++) {
                            i5 = i6;
                        }
                        m15244RSAaYb(keyframeArr, keyframeArr[i5 + 1].getFraction() - keyframeArr[i3 - 1].getFraction(), i3, i5);
                    }
                }
            }
        }
        PropertyValuesHolder propertyValuesHolderOfKeyframe = PropertyValuesHolder.ofKeyframe(str, keyframeArr);
        if (i == 3) {
            propertyValuesHolderOfKeyframe.setEvaluator(ArgbEvaluator.m15262zyhKqkFVOX());
        }
        return propertyValuesHolderOfKeyframe;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static Keyframe m15250qkFVOXoB(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, int i, XmlPullParser xmlPullParser) {
        Keyframe keyframeOfFloat;
        TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15081fZsNJMl);
        float fM4203jtfZsNJMlC = TypedArrayUtils.m4203jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "fraction", 3, -1.0f);
        TypedValue typedValueM4195DjtfZs = TypedArrayUtils.m4195DjtfZs(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "value", 0);
        boolean z = typedValueM4195DjtfZs != null;
        if (i == 4) {
            i = (z && m15252puWeUzyhK(typedValueM4195DjtfZs.type)) ? 3 : 0;
        }
        if (!z) {
            keyframeOfFloat = i == 0 ? Keyframe.ofFloat(fM4203jtfZsNJMlC) : Keyframe.ofInt(fM4203jtfZsNJMlC);
        } else if (i != 0) {
            keyframeOfFloat = (i == 1 || i == 3) ? Keyframe.ofInt(fM4203jtfZsNJMlC, TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "value", 0, 0)) : null;
        } else {
            keyframeOfFloat = Keyframe.ofFloat(fM4203jtfZsNJMlC, TypedArrayUtils.m4203jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "value", 0, 0.0f));
        }
        int iM4200puWeUzyhK = TypedArrayUtils.m4200puWeUzyhK(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "interpolator", 1, 0);
        if (iM4200puWeUzyhK > 0) {
            keyframeOfFloat.setInterpolator(AnimationUtilsCompat.m15241zyhKqkFVOX(context, iM4200puWeUzyhK));
        }
        typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        return keyframeOfFloat;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Keyframe m15251ixm(Keyframe keyframe, float f) {
        if (keyframe.getType() == Float.TYPE) {
            return Keyframe.ofFloat(f);
        }
        return keyframe.getType() == Integer.TYPE ? Keyframe.ofInt(f) : Keyframe.ofObject(f);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m15252puWeUzyhK(int i) {
        return i >= 28 && i <= 31;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Animator m15253zyhKqkFVOX(Context context, Resources resources, Resources.Theme theme, XmlPullParser xmlPullParser, float f) {
        return m15242EcrQTnpuWeUzy(context, resources, theme, xmlPullParser, Xml.asAttributeSet(xmlPullParser), null, 0, f);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static Animator m15254YbLdHgwGPDjtfZsN(Context context, Resources resources, Resources.Theme theme, int i, float f) {
        XmlResourceParser animation = null;
        try {
            try {
                try {
                    animation = resources.getAnimation(i);
                    Animator animatorM15253zyhKqkFVOX = m15253zyhKqkFVOX(context, resources, theme, animation, f);
                    if (animation != null) {
                        animation.close();
                    }
                    return animatorM15253zyhKqkFVOX;
                } catch (IOException e) {
                    Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                    notFoundException.initCause(e);
                    throw notFoundException;
                }
            } catch (XmlPullParserException e2) {
                Resources.NotFoundException notFoundException2 = new Resources.NotFoundException("Can't load animation resource ID #0x" + Integer.toHexString(i));
                notFoundException2.initCause(e2);
                throw notFoundException2;
            }
        } catch (Throwable th) {
            if (animation != null) {
                animation.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static ObjectAnimator m15255zyhKq(Context context, Resources resources, Resources.Theme theme, AttributeSet attributeSet, float f, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        m15243DjtfZs(context, resources, theme, attributeSet, objectAnimator, f, xmlPullParser);
        return objectAnimator;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static int m15256jtfZsNJMlC(TypedArray typedArray, int i, int i2) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        boolean z = typedValuePeekValue != null;
        int i3 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i2);
        boolean z2 = typedValuePeekValue2 != null;
        int i4 = z2 ? typedValuePeekValue2.type : 0;
        if (z && m15252puWeUzyhK(i3)) {
            return 3;
        }
        return (z2 && m15252puWeUzyhK(i4)) ? 3 : 0;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m15257qkFVOXoBRSAaY(Resources resources, Resources.Theme theme, AttributeSet attributeSet, XmlPullParser xmlPullParser) {
        TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, AndroidResources.f15081fZsNJMl);
        int i = 0;
        TypedValue typedValueM4195DjtfZs = TypedArrayUtils.m4195DjtfZs(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "value", 0);
        if (typedValueM4195DjtfZs != null && m15252puWeUzyhK(typedValueM4195DjtfZs.type)) {
            i = 3;
        }
        typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        return i;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static PropertyValuesHolder m15260oBRSAaY(TypedArray typedArray, int i, int i2, int i3, String str) {
        int color;
        int color2;
        int color3;
        PropertyValuesHolder propertyValuesHolderOfFloat;
        TypedValue typedValuePeekValue = typedArray.peekValue(i2);
        boolean z = typedValuePeekValue != null;
        int i4 = z ? typedValuePeekValue.type : 0;
        TypedValue typedValuePeekValue2 = typedArray.peekValue(i3);
        boolean z2 = typedValuePeekValue2 != null;
        int i5 = z2 ? typedValuePeekValue2.type : 0;
        if (i == 4) {
            i = ((z && m15252puWeUzyhK(i4)) || (z2 && m15252puWeUzyhK(i5))) ? 3 : 0;
        }
        boolean z3 = i == 0;
        PropertyValuesHolder propertyValuesHolderOfInt = null;
        if (i == 2) {
            String string = typedArray.getString(i2);
            String string2 = typedArray.getString(i3);
            PathParser.PathDataNode[] pathDataNodeArrM4249RSAaYb = PathParser.m4249RSAaYb(string);
            PathParser.PathDataNode[] pathDataNodeArrM4249RSAaYb2 = PathParser.m4249RSAaYb(string2);
            if (pathDataNodeArrM4249RSAaYb != null || pathDataNodeArrM4249RSAaYb2 != null) {
                if (pathDataNodeArrM4249RSAaYb != null) {
                    PathDataEvaluator pathDataEvaluator = new PathDataEvaluator();
                    if (pathDataNodeArrM4249RSAaYb2 == null) {
                        return PropertyValuesHolder.ofObject(str, pathDataEvaluator, pathDataNodeArrM4249RSAaYb);
                    }
                    if (PathParser.m4248EcrQTnpuWeUzy(pathDataNodeArrM4249RSAaYb, pathDataNodeArrM4249RSAaYb2)) {
                        return PropertyValuesHolder.ofObject(str, pathDataEvaluator, pathDataNodeArrM4249RSAaYb, pathDataNodeArrM4249RSAaYb2);
                    }
                    throw new InflateException(" Can't morph from " + string + " to " + string2);
                }
                if (pathDataNodeArrM4249RSAaYb2 != null) {
                    return PropertyValuesHolder.ofObject(str, new PathDataEvaluator(), pathDataNodeArrM4249RSAaYb2);
                }
            }
            return null;
        }
        ArgbEvaluator argbEvaluatorM15262zyhKqkFVOX = i == 3 ? ArgbEvaluator.m15262zyhKqkFVOX() : null;
        if (z3) {
            if (z) {
                float dimension = i4 == 5 ? typedArray.getDimension(i2, 0.0f) : typedArray.getFloat(i2, 0.0f);
                if (z2) {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
                } else {
                    propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, dimension);
                }
            } else {
                propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat(str, i5 == 5 ? typedArray.getDimension(i3, 0.0f) : typedArray.getFloat(i3, 0.0f));
            }
            propertyValuesHolderOfInt = propertyValuesHolderOfFloat;
        } else if (z) {
            if (i4 == 5) {
                color2 = (int) typedArray.getDimension(i2, 0.0f);
            } else {
                color2 = m15252puWeUzyhK(i4) ? typedArray.getColor(i2, 0) : typedArray.getInt(i2, 0);
            }
            if (z2) {
                if (i5 == 5) {
                    color3 = (int) typedArray.getDimension(i3, 0.0f);
                } else {
                    color3 = m15252puWeUzyhK(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0);
                }
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2, color3);
            } else {
                propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color2);
            }
        } else if (z2) {
            if (i5 == 5) {
                color = (int) typedArray.getDimension(i3, 0.0f);
            } else {
                color = m15252puWeUzyhK(i5) ? typedArray.getColor(i3, 0) : typedArray.getInt(i3, 0);
            }
            propertyValuesHolderOfInt = PropertyValuesHolder.ofInt(str, color);
        }
        if (propertyValuesHolderOfInt != null && argbEvaluatorM15262zyhKqkFVOX != null) {
            propertyValuesHolderOfInt.setEvaluator(argbEvaluatorM15262zyhKqkFVOX);
        }
        return propertyValuesHolderOfInt;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m15258OXoBRSAaYbL(ValueAnimator valueAnimator, TypedArray typedArray, int i, float f, XmlPullParser xmlPullParser) {
        ObjectAnimator objectAnimator = (ObjectAnimator) valueAnimator;
        String strM4198lCixm = TypedArrayUtils.m4198lCixm(typedArray, xmlPullParser, "pathData", 1);
        if (strM4198lCixm == null) {
            objectAnimator.setPropertyName(TypedArrayUtils.m4198lCixm(typedArray, xmlPullParser, "propertyName", 0));
            return;
        }
        String strM4198lCixm2 = TypedArrayUtils.m4198lCixm(typedArray, xmlPullParser, "propertyXName", 2);
        String strM4198lCixm3 = TypedArrayUtils.m4198lCixm(typedArray, xmlPullParser, tyUi.BGMyt, 3);
        if (i != 2) {
        }
        if (strM4198lCixm2 != null || strM4198lCixm3 != null) {
            m15248DjtfZsNJMl(PathParser.m4258oBRSAaY(strM4198lCixm), objectAnimator, f * 0.5f, strM4198lCixm2, strM4198lCixm3);
            return;
        }
        throw new InflateException(typedArray.getPositionDescription() + " propertyXName or propertyYName is needed for PathData");
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static void m15259zyhKqkFVOX(ValueAnimator valueAnimator, TypedArray typedArray, TypedArray typedArray2, float f, XmlPullParser xmlPullParser) {
        long jM4204qkFVOXoBRSAaY = TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, "duration", 1, 300);
        long jM4204qkFVOXoBRSAaY2 = TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, "startOffset", 2, 0);
        int iM4204qkFVOXoBRSAaY = TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, dlDaqGe.ncxAOjjJ, 7, 4);
        if (TypedArrayUtils.m4197fZsNJMl(xmlPullParser, "valueFrom") && TypedArrayUtils.m4197fZsNJMl(xmlPullParser, "valueTo")) {
            if (iM4204qkFVOXoBRSAaY == 4) {
                iM4204qkFVOXoBRSAaY = m15256jtfZsNJMlC(typedArray, 5, 6);
            }
            PropertyValuesHolder propertyValuesHolderM15260oBRSAaY = m15260oBRSAaY(typedArray, iM4204qkFVOXoBRSAaY, 5, 6, "");
            if (propertyValuesHolderM15260oBRSAaY != null) {
                valueAnimator.setValues(propertyValuesHolderM15260oBRSAaY);
            }
        }
        valueAnimator.setDuration(jM4204qkFVOXoBRSAaY);
        valueAnimator.setStartDelay(jM4204qkFVOXoBRSAaY2);
        valueAnimator.setRepeatCount(TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, "repeatCount", 3, 0));
        valueAnimator.setRepeatMode(TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArray, xmlPullParser, "repeatMode", 4, 1));
        if (typedArray2 != null) {
            m15258OXoBRSAaYbL(valueAnimator, typedArray2, iM4204qkFVOXoBRSAaY, f, xmlPullParser);
        }
    }
}
