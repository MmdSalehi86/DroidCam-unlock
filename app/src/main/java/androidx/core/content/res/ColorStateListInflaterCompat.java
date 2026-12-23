package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.core.R;
import androidx.core.math.MathUtils;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class ColorStateListInflaterCompat {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final ThreadLocal f4832zyhKqkFVOX = new ThreadLocal();

    private ColorStateListInflaterCompat() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static ColorStateList m4119EcrQTnpuWeUzy(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return m4126oBRSAaY(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static ColorStateList m4120RSAaYb(Resources resources, int i, Resources.Theme theme) {
        try {
            return m4123zyhKqkFVOX(resources, resources.getXml(i), theme);
        } catch (Exception e) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static TypedValue m4121ixm() {
        ThreadLocal threadLocal = f4832zyhKqkFVOX;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static TypedArray m4122puWeUzyhK(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static ColorStateList m4123zyhKqkFVOX(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return m4119EcrQTnpuWeUzy(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static boolean m4124jtfZsNJMlC(Resources resources, int i) {
        TypedValue typedValueM4121ixm = m4121ixm();
        resources.getValue(i, typedValueM4121ixm, true);
        int i2 = typedValueM4121ixm.type;
        return i2 >= 28 && i2 <= 31;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m4125qkFVOXoBRSAaY(int i, float f, float f2) {
        boolean z = f2 >= 0.0f && f2 <= 100.0f;
        if (f == 1.0f && !z) {
            return i;
        }
        int iM4519EcrQTnpuWeUzy = MathUtils.m4519EcrQTnpuWeUzy((int) ((Color.alpha(i) * f) + 0.5f), 0, 255);
        if (z) {
            CamColor camColorM4098ixm = CamColor.m4098ixm(i);
            i = CamColor.m4097qkFVOXoB(camColorM4098ixm.m4103fZsNJMl(), camColorM4098ixm.m4105lCixm(), f2);
        }
        return (i & 16777215) | (iM4519EcrQTnpuWeUzy << 24);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static ColorStateList m4126oBRSAaY(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        float f;
        int i = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrM4165zyhKqkFVOX = new int[20];
        int i2 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM4122puWeUzyhK = m4122puWeUzyhK(resources, theme, attributeSet, R.styleable.ColorStateListItem);
                int i3 = R.styleable.ColorStateListItem_android_color;
                int resourceId = typedArrayM4122puWeUzyhK.getResourceId(i3, -1);
                if (resourceId == -1 || m4124jtfZsNJMlC(resources, resourceId)) {
                    color = typedArrayM4122puWeUzyhK.getColor(i3, -65281);
                } else {
                    try {
                        color = m4123zyhKqkFVOX(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayM4122puWeUzyhK.getColor(R.styleable.ColorStateListItem_android_color, -65281);
                    }
                }
                int i4 = R.styleable.ColorStateListItem_android_alpha;
                float f2 = 1.0f;
                if (typedArrayM4122puWeUzyhK.hasValue(i4)) {
                    f2 = typedArrayM4122puWeUzyhK.getFloat(i4, 1.0f);
                } else {
                    int i5 = R.styleable.ColorStateListItem_alpha;
                    if (typedArrayM4122puWeUzyhK.hasValue(i5)) {
                        f2 = typedArrayM4122puWeUzyhK.getFloat(i5, 1.0f);
                    }
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    int i6 = R.styleable.ColorStateListItem_android_lStar;
                    if (typedArrayM4122puWeUzyhK.hasValue(i6)) {
                        f = typedArrayM4122puWeUzyhK.getFloat(i6, -1.0f);
                    } else {
                        f = typedArrayM4122puWeUzyhK.getFloat(R.styleable.ColorStateListItem_lStar, -1.0f);
                    }
                } else {
                    f = typedArrayM4122puWeUzyhK.getFloat(R.styleable.ColorStateListItem_lStar, -1.0f);
                }
                typedArrayM4122puWeUzyhK.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i7 = 0;
                for (int i8 = 0; i8 < attributeCount; i8++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i8);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                        int i9 = i7 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i8, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i7] = attributeNameResource;
                        i7 = i9;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i7);
                iArrM4165zyhKqkFVOX = GrowingArrayUtils.m4165zyhKqkFVOX(iArrM4165zyhKqkFVOX, i2, m4125qkFVOXoBRSAaY(color, f2, f));
                iArr = (int[][]) GrowingArrayUtils.m4163EcrQTnpuWeUzy(iArr, i2, iArrTrimStateSet);
                i2++;
            }
            i = 1;
        }
        int[] iArr3 = new int[i2];
        int[][] iArr4 = new int[i2][];
        System.arraycopy(iArrM4165zyhKqkFVOX, 0, iArr3, 0, i2);
        System.arraycopy(iArr, 0, iArr4, 0, i2);
        return new ColorStateList(iArr4, iArr3);
    }
}
