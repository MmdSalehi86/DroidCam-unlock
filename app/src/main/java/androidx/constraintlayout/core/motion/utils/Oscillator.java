package androidx.constraintlayout.core.motion.utils;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class Oscillator {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f2862RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public double[] f2863ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f2866jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public MonotonicCurveFit f2868oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float[] f2865zyhKqkFVOX = new float[0];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public double[] f2861EcrQTnpuWeUzy = new double[0];

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public double f2867qkFVOXoBRSAaY = 6.283185307179586d;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f2864puWeUzyhK = false;

    public String toString() {
        return "pos =" + Arrays.toString(this.f2861EcrQTnpuWeUzy) + " period=" + Arrays.toString(this.f2865zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public double m2467EcrQTnpuWeUzy(double d) {
        if (d <= 0.0d) {
            d = 1.0E-5d;
        } else if (d >= 1.0d) {
            d = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f2861EcrQTnpuWeUzy, d);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return 0.0d;
        }
        int i = -iBinarySearch;
        int i2 = i - 1;
        float[] fArr = this.f2865zyhKqkFVOX;
        float f = fArr[i2];
        int i3 = i - 2;
        float f2 = fArr[i3];
        double[] dArr = this.f2861EcrQTnpuWeUzy;
        double d2 = dArr[i2];
        double d3 = dArr[i3];
        double d4 = ((double) (f - f2)) / (d2 - d3);
        return (d * d4) + (((double) f2) - (d4 * d3));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public double m2468RSAaYb(double d, double d2, double d3) {
        double dM2469ixm = d2 + m2469ixm(d);
        double dM2467EcrQTnpuWeUzy = m2467EcrQTnpuWeUzy(d) + d3;
        switch (this.f2866jtfZsNJMlC) {
            case 1:
                return 0.0d;
            case 2:
                return dM2467EcrQTnpuWeUzy * 4.0d * Math.signum((((dM2469ixm * 4.0d) + 3.0d) % 4.0d) - 2.0d);
            case 3:
                return dM2467EcrQTnpuWeUzy * 2.0d;
            case 4:
                return (-dM2467EcrQTnpuWeUzy) * 2.0d;
            case 5:
                double d4 = this.f2867qkFVOXoBRSAaY;
                return (-d4) * dM2467EcrQTnpuWeUzy * Math.sin(d4 * dM2469ixm);
            case 6:
                return dM2467EcrQTnpuWeUzy * 4.0d * ((((dM2469ixm * 4.0d) + 2.0d) % 4.0d) - 2.0d);
            case 7:
                return this.f2868oBRSAaY.mo2418jtfZsNJMlC(dM2469ixm % 1.0d, 0);
            default:
                double d5 = this.f2867qkFVOXoBRSAaY;
                return dM2467EcrQTnpuWeUzy * d5 * Math.cos(d5 * dM2469ixm);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public double m2469ixm(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.f2861EcrQTnpuWeUzy, d);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return 0.0d;
        }
        int i = -iBinarySearch;
        int i2 = i - 1;
        float[] fArr = this.f2865zyhKqkFVOX;
        float f = fArr[i2];
        int i3 = i - 2;
        float f2 = fArr[i3];
        double[] dArr = this.f2861EcrQTnpuWeUzy;
        double d2 = dArr[i2];
        double d3 = dArr[i3];
        double d4 = ((double) (f - f2)) / (d2 - d3);
        return this.f2863ixm[i3] + ((((double) f2) - (d4 * d3)) * (d - d3)) + ((d4 * ((d * d) - (d3 * d3))) / 2.0d);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m2470zyhKqkFVOX(double d, float f) {
        int length = this.f2865zyhKqkFVOX.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.f2861EcrQTnpuWeUzy, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.f2861EcrQTnpuWeUzy = Arrays.copyOf(this.f2861EcrQTnpuWeUzy, length);
        this.f2865zyhKqkFVOX = Arrays.copyOf(this.f2865zyhKqkFVOX, length);
        this.f2863ixm = new double[length];
        double[] dArr = this.f2861EcrQTnpuWeUzy;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.f2861EcrQTnpuWeUzy[iBinarySearch] = d;
        this.f2865zyhKqkFVOX[iBinarySearch] = f;
        this.f2864puWeUzyhK = false;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m2471jtfZsNJMlC() {
        double d = 0.0d;
        int i = 0;
        while (true) {
            float[] fArr = this.f2865zyhKqkFVOX;
            if (i >= fArr.length) {
                break;
            }
            d += (double) fArr[i];
            i++;
        }
        double d2 = 0.0d;
        int i2 = 1;
        while (true) {
            float[] fArr2 = this.f2865zyhKqkFVOX;
            if (i2 >= fArr2.length) {
                break;
            }
            int i3 = i2 - 1;
            float f = (fArr2[i3] + fArr2[i2]) / 2.0f;
            double[] dArr = this.f2861EcrQTnpuWeUzy;
            d2 += (dArr[i2] - dArr[i3]) * ((double) f);
            i2++;
        }
        int i4 = 0;
        while (true) {
            float[] fArr3 = this.f2865zyhKqkFVOX;
            if (i4 >= fArr3.length) {
                break;
            }
            fArr3[i4] = (float) (((double) fArr3[i4]) * (d / d2));
            i4++;
        }
        this.f2863ixm[0] = 0.0d;
        int i5 = 1;
        while (true) {
            float[] fArr4 = this.f2865zyhKqkFVOX;
            if (i5 >= fArr4.length) {
                this.f2864puWeUzyhK = true;
                return;
            }
            int i6 = i5 - 1;
            float f2 = (fArr4[i6] + fArr4[i5]) / 2.0f;
            double[] dArr2 = this.f2861EcrQTnpuWeUzy;
            double d3 = dArr2[i5] - dArr2[i6];
            double[] dArr3 = this.f2863ixm;
            dArr3[i5] = dArr3[i6] + (d3 * ((double) f2));
            i5++;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m2472qkFVOXoBRSAaY(int i, String str) {
        this.f2866jtfZsNJMlC = i;
        this.f2862RSAaYb = str;
        if (str != null) {
            this.f2868oBRSAaY = MonotonicCurveFit.m2465lCixm(str);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public double m2473oBRSAaY(double d, double d2) {
        double dAbs;
        double dM2469ixm = m2469ixm(d) + d2;
        switch (this.f2866jtfZsNJMlC) {
            case 1:
                return Math.signum(0.5d - (dM2469ixm % 1.0d));
            case 2:
                dAbs = Math.abs((((dM2469ixm * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((dM2469ixm * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((dM2469ixm * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.f2867qkFVOXoBRSAaY * (d2 + dM2469ixm));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((dM2469ixm * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            case 7:
                return this.f2868oBRSAaY.mo2416ixm(dM2469ixm % 1.0d, 0);
            default:
                return Math.sin(this.f2867qkFVOXoBRSAaY * dM2469ixm);
        }
        return 1.0d - dAbs;
    }
}
