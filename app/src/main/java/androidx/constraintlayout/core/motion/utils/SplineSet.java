package androidx.constraintlayout.core.motion.utils;

import androidx.constraintlayout.core.motion.CustomAttribute;
import androidx.constraintlayout.core.motion.CustomVariable;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class SplineSet {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f2872RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public CurveFit f2874zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f2875oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int[] f2871EcrQTnpuWeUzy = new int[10];

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public float[] f2873ixm = new float[10];

    public static class CoreSpline extends SplineSet {
    }

    public static class CustomSet extends SplineSet {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public KeyFrameArray.CustomArray f2876jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public float[] f2877qkFVOXoBRSAaY;

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo2478ixm(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo2480oBRSAaY(int i) {
            int iM2456ixm = this.f2876jtfZsNJMlC.m2456ixm();
            int iM2374EcrQTnpuWeUzy = this.f2876jtfZsNJMlC.m2455RSAaYb(0).m2374EcrQTnpuWeUzy();
            double[] dArr = new double[iM2456ixm];
            this.f2877qkFVOXoBRSAaY = new float[iM2374EcrQTnpuWeUzy];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iM2456ixm, iM2374EcrQTnpuWeUzy);
            for (int i2 = 0; i2 < iM2456ixm; i2++) {
                int iM2454EcrQTnpuWeUzy = this.f2876jtfZsNJMlC.m2454EcrQTnpuWeUzy(i2);
                CustomAttribute customAttributeM2455RSAaYb = this.f2876jtfZsNJMlC.m2455RSAaYb(i2);
                dArr[i2] = ((double) iM2454EcrQTnpuWeUzy) * 0.01d;
                customAttributeM2455RSAaYb.m2375zyhKqkFVOX(this.f2877qkFVOXoBRSAaY);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.f2877qkFVOXoBRSAaY;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.f2874zyhKqkFVOX = CurveFit.m2433zyhKqkFVOX(i, dArr, dArr2);
        }
    }

    public static class CustomSpline extends SplineSet {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public KeyFrameArray.CustomVar f2878jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public float[] f2879qkFVOXoBRSAaY;

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo2478ixm(int i, float f) {
            throw new RuntimeException("don't call for custom attribute call setPoint(pos, ConstraintAttribute)");
        }

        @Override // androidx.constraintlayout.core.motion.utils.SplineSet
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo2480oBRSAaY(int i) {
            int iM2460ixm = this.f2878jtfZsNJMlC.m2460ixm();
            int iM2378RSAaYb = this.f2878jtfZsNJMlC.m2459RSAaYb(0).m2378RSAaYb();
            double[] dArr = new double[iM2460ixm];
            this.f2879qkFVOXoBRSAaY = new float[iM2378RSAaYb];
            double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, iM2460ixm, iM2378RSAaYb);
            for (int i2 = 0; i2 < iM2460ixm; i2++) {
                int iM2458EcrQTnpuWeUzy = this.f2878jtfZsNJMlC.m2458EcrQTnpuWeUzy(i2);
                CustomVariable customVariableM2459RSAaYb = this.f2878jtfZsNJMlC.m2459RSAaYb(i2);
                dArr[i2] = ((double) iM2458EcrQTnpuWeUzy) * 0.01d;
                customVariableM2459RSAaYb.m2377EcrQTnpuWeUzy(this.f2879qkFVOXoBRSAaY);
                int i3 = 0;
                while (true) {
                    float[] fArr = this.f2879qkFVOXoBRSAaY;
                    if (i3 < fArr.length) {
                        dArr2[i2][i3] = fArr[i3];
                        i3++;
                    }
                }
            }
            this.f2874zyhKqkFVOX = CurveFit.m2433zyhKqkFVOX(i, dArr, dArr2);
        }
    }

    public static class Sort {
        private Sort() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static int m2481EcrQTnpuWeUzy(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i2];
            int i4 = i;
            while (i < i2) {
                if (iArr[i] <= i3) {
                    m2482ixm(iArr, fArr, i4, i);
                    i4++;
                }
                i++;
            }
            m2482ixm(iArr, fArr, i4, i2);
            return i4;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static void m2482ixm(int[] iArr, float[] fArr, int i, int i2) {
            int i3 = iArr[i];
            iArr[i] = iArr[i2];
            iArr[i2] = i3;
            float f = fArr[i];
            fArr[i] = fArr[i2];
            fArr[i2] = f;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m2483zyhKqkFVOX(int[] iArr, float[] fArr, int i, int i2) {
            int[] iArr2 = new int[iArr.length + 10];
            iArr2[0] = i2;
            iArr2[1] = i;
            int i3 = 2;
            while (i3 > 0) {
                int i4 = iArr2[i3 - 1];
                int i5 = i3 - 2;
                int i6 = iArr2[i5];
                if (i4 < i6) {
                    int iM2481EcrQTnpuWeUzy = m2481EcrQTnpuWeUzy(iArr, fArr, i4, i6);
                    iArr2[i5] = iM2481EcrQTnpuWeUzy - 1;
                    iArr2[i3 - 1] = i4;
                    int i7 = i3 + 1;
                    iArr2[i3] = i6;
                    i3 += 2;
                    iArr2[i7] = iM2481EcrQTnpuWeUzy + 1;
                } else {
                    i3 = i5;
                }
            }
        }
    }

    public String toString() {
        String str = this.f2875oBRSAaY;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i = 0; i < this.f2872RSAaYb; i++) {
            str = str + "[" + this.f2871EcrQTnpuWeUzy[i] + " , " + decimalFormat.format(this.f2873ixm[i]) + "] ";
        }
        return str;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float m2476EcrQTnpuWeUzy(float f) {
        return (float) this.f2874zyhKqkFVOX.mo2418jtfZsNJMlC(f, 0);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m2477RSAaYb(String str) {
        this.f2875oBRSAaY = str;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo2478ixm(int i, float f) {
        int[] iArr = this.f2871EcrQTnpuWeUzy;
        if (iArr.length < this.f2872RSAaYb + 1) {
            this.f2871EcrQTnpuWeUzy = Arrays.copyOf(iArr, iArr.length * 2);
            float[] fArr = this.f2873ixm;
            this.f2873ixm = Arrays.copyOf(fArr, fArr.length * 2);
        }
        int[] iArr2 = this.f2871EcrQTnpuWeUzy;
        int i2 = this.f2872RSAaYb;
        iArr2[i2] = i;
        this.f2873ixm[i2] = f;
        this.f2872RSAaYb = i2 + 1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float m2479zyhKqkFVOX(float f) {
        return (float) this.f2874zyhKqkFVOX.mo2416ixm(f, 0);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0048  */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo2480oBRSAaY(int i) {
        int i2 = this.f2872RSAaYb;
        if (i2 == 0) {
            return;
        }
        Sort.m2483zyhKqkFVOX(this.f2871EcrQTnpuWeUzy, this.f2873ixm, 0, i2 - 1);
        int i3 = 1;
        for (int i4 = 1; i4 < this.f2872RSAaYb; i4++) {
            int[] iArr = this.f2871EcrQTnpuWeUzy;
            if (iArr[i4 - 1] != iArr[i4]) {
                i3++;
            }
        }
        double[] dArr = new double[i3];
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i3, 1);
        int i5 = 0;
        for (int i6 = 0; i6 < this.f2872RSAaYb; i6++) {
            if (i6 > 0) {
                int[] iArr2 = this.f2871EcrQTnpuWeUzy;
                if (iArr2[i6] != iArr2[i6 - 1]) {
                    dArr[i5] = ((double) this.f2871EcrQTnpuWeUzy[i6]) * 0.01d;
                    dArr2[i5][0] = this.f2873ixm[i6];
                    i5++;
                }
            } else {
                dArr[i5] = ((double) this.f2871EcrQTnpuWeUzy[i6]) * 0.01d;
                dArr2[i5][0] = this.f2873ixm[i6];
                i5++;
            }
        }
        this.f2874zyhKqkFVOX = CurveFit.m2433zyhKqkFVOX(i, dArr, dArr2);
    }
}
