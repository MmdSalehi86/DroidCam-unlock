package androidx.core.content.res;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import androidx.core.R;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
final class GradientColorInflaterCompat {
    private GradientColorInflaterCompat() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Shader m4159EcrQTnpuWeUzy(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, R.styleable.GradientColor);
        float fM4203jtfZsNJMlC = TypedArrayUtils.m4203jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "startX", R.styleable.GradientColor_android_startX, 0.0f);
        float fM4203jtfZsNJMlC2 = TypedArrayUtils.m4203jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "startY", R.styleable.GradientColor_android_startY, 0.0f);
        float fM4203jtfZsNJMlC3 = TypedArrayUtils.m4203jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "endX", R.styleable.GradientColor_android_endX, 0.0f);
        float fM4203jtfZsNJMlC4 = TypedArrayUtils.m4203jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "endY", R.styleable.GradientColor_android_endY, 0.0f);
        float fM4203jtfZsNJMlC5 = TypedArrayUtils.m4203jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "centerX", R.styleable.GradientColor_android_centerX, 0.0f);
        float fM4203jtfZsNJMlC6 = TypedArrayUtils.m4203jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "centerY", R.styleable.GradientColor_android_centerY, 0.0f);
        int iM4204qkFVOXoBRSAaY = TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "type", R.styleable.GradientColor_android_type, 0);
        int iM4194EcrQTnpuWeUzy = TypedArrayUtils.m4194EcrQTnpuWeUzy(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "startColor", R.styleable.GradientColor_android_startColor, 0);
        boolean zM4197fZsNJMl = TypedArrayUtils.m4197fZsNJMl(xmlPullParser, "centerColor");
        int iM4194EcrQTnpuWeUzy2 = TypedArrayUtils.m4194EcrQTnpuWeUzy(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "centerColor", R.styleable.GradientColor_android_centerColor, 0);
        int iM4194EcrQTnpuWeUzy3 = TypedArrayUtils.m4194EcrQTnpuWeUzy(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "endColor", R.styleable.GradientColor_android_endColor, 0);
        int iM4204qkFVOXoBRSAaY2 = TypedArrayUtils.m4204qkFVOXoBRSAaY(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "tileMode", R.styleable.GradientColor_android_tileMode, 0);
        float fM4203jtfZsNJMlC7 = TypedArrayUtils.m4203jtfZsNJMlC(typedArrayM4202YbLdHgwGPDjtfZsN, xmlPullParser, "gradientRadius", R.styleable.GradientColor_android_gradientRadius, 0.0f);
        typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
        ColorStops colorStopsM4162zyhKqkFVOX = m4162zyhKqkFVOX(m4161ixm(resources, xmlPullParser, attributeSet, theme), iM4194EcrQTnpuWeUzy, iM4194EcrQTnpuWeUzy3, zM4197fZsNJMl, iM4194EcrQTnpuWeUzy2);
        if (iM4204qkFVOXoBRSAaY != 1) {
            return iM4204qkFVOXoBRSAaY != 2 ? new LinearGradient(fM4203jtfZsNJMlC, fM4203jtfZsNJMlC2, fM4203jtfZsNJMlC3, fM4203jtfZsNJMlC4, colorStopsM4162zyhKqkFVOX.f4848zyhKqkFVOX, colorStopsM4162zyhKqkFVOX.f4847EcrQTnpuWeUzy, m4160RSAaYb(iM4204qkFVOXoBRSAaY2)) : new SweepGradient(fM4203jtfZsNJMlC5, fM4203jtfZsNJMlC6, colorStopsM4162zyhKqkFVOX.f4848zyhKqkFVOX, colorStopsM4162zyhKqkFVOX.f4847EcrQTnpuWeUzy);
        }
        if (fM4203jtfZsNJMlC7 > 0.0f) {
            return new RadialGradient(fM4203jtfZsNJMlC5, fM4203jtfZsNJMlC6, fM4203jtfZsNJMlC7, colorStopsM4162zyhKqkFVOX.f4848zyhKqkFVOX, colorStopsM4162zyhKqkFVOX.f4847EcrQTnpuWeUzy, m4160RSAaYb(iM4204qkFVOXoBRSAaY2));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Shader.TileMode m4160RSAaYb(int i) {
        if (i != 1) {
            return i != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static ColorStops m4161ixm(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayM4202YbLdHgwGPDjtfZsN = TypedArrayUtils.m4202YbLdHgwGPDjtfZsN(resources, theme, attributeSet, R.styleable.GradientColorItem);
                int i = R.styleable.GradientColorItem_android_color;
                boolean zHasValue = typedArrayM4202YbLdHgwGPDjtfZsN.hasValue(i);
                int i2 = R.styleable.GradientColorItem_android_offset;
                boolean zHasValue2 = typedArrayM4202YbLdHgwGPDjtfZsN.hasValue(i2);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayM4202YbLdHgwGPDjtfZsN.getColor(i, 0);
                float f = typedArrayM4202YbLdHgwGPDjtfZsN.getFloat(i2, 0.0f);
                typedArrayM4202YbLdHgwGPDjtfZsN.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f));
            }
        }
        if (arrayList2.size() > 0) {
            return new ColorStops(arrayList2, arrayList);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static ColorStops m4162zyhKqkFVOX(ColorStops colorStops, int i, int i2, boolean z, int i3) {
        if (colorStops != null) {
            return colorStops;
        }
        return z ? new ColorStops(i, i3, i2) : new ColorStops(i, i2);
    }

    public static final class ColorStops {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final float[] f4847EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int[] f4848zyhKqkFVOX;

        public ColorStops(List list, List list2) {
            int size = list.size();
            this.f4848zyhKqkFVOX = new int[size];
            this.f4847EcrQTnpuWeUzy = new float[size];
            for (int i = 0; i < size; i++) {
                this.f4848zyhKqkFVOX[i] = ((Integer) list.get(i)).intValue();
                this.f4847EcrQTnpuWeUzy[i] = ((Float) list2.get(i)).floatValue();
            }
        }

        public ColorStops(int i, int i2) {
            this.f4848zyhKqkFVOX = new int[]{i, i2};
            this.f4847EcrQTnpuWeUzy = new float[]{0.0f, 1.0f};
        }

        public ColorStops(int i, int i2, int i3) {
            this.f4848zyhKqkFVOX = new int[]{i, i2, i3};
            this.f4847EcrQTnpuWeUzy = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
