package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: loaded from: classes.dex */
public class LinearCurveFit extends CurveFit {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public double[][] f2851EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f2852RSAaYb = true;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public double f2853ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public double[] f2854zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public double[] f2855oBRSAaY;

    public LinearCurveFit(double[] dArr, double[][] dArr2) {
        this.f2853ixm = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.f2855oBRSAaY = new double[length2];
        this.f2854zyhKqkFVOX = dArr;
        this.f2851EcrQTnpuWeUzy = dArr2;
        if (length2 <= 2) {
            return;
        }
        int i = 0;
        double d = 0.0d;
        while (true) {
            double d2 = d;
            if (i >= dArr.length) {
                this.f2853ixm = 0.0d;
                return;
            }
            double d3 = dArr2[i][0];
            if (i > 0) {
                Math.hypot(d3 - d, d3 - d2);
            }
            i++;
            d = d3;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo2415RSAaYb(double d, double[] dArr) {
        double[] dArr2 = this.f2854zyhKqkFVOX;
        int length = dArr2.length;
        int i = 0;
        int length2 = this.f2851EcrQTnpuWeUzy[0].length;
        if (this.f2852RSAaYb) {
            double d2 = dArr2[0];
            if (d <= d2) {
                mo2419qkFVOXoBRSAaY(d2, this.f2855oBRSAaY);
                for (int i2 = 0; i2 < length2; i2++) {
                    dArr[i2] = this.f2851EcrQTnpuWeUzy[0][i2] + ((d - this.f2854zyhKqkFVOX[0]) * this.f2855oBRSAaY[i2]);
                }
                return;
            }
            int i3 = length - 1;
            double d3 = dArr2[i3];
            if (d >= d3) {
                mo2419qkFVOXoBRSAaY(d3, this.f2855oBRSAaY);
                while (i < length2) {
                    dArr[i] = this.f2851EcrQTnpuWeUzy[i3][i] + ((d - this.f2854zyhKqkFVOX[i3]) * this.f2855oBRSAaY[i]);
                    i++;
                }
                return;
            }
        } else {
            if (d <= dArr2[0]) {
                for (int i4 = 0; i4 < length2; i4++) {
                    dArr[i4] = this.f2851EcrQTnpuWeUzy[0][i4];
                }
                return;
            }
            int i5 = length - 1;
            if (d >= dArr2[i5]) {
                while (i < length2) {
                    dArr[i] = this.f2851EcrQTnpuWeUzy[i5][i];
                    i++;
                }
                return;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            if (d == this.f2854zyhKqkFVOX[i6]) {
                for (int i7 = 0; i7 < length2; i7++) {
                    dArr[i7] = this.f2851EcrQTnpuWeUzy[i6][i7];
                }
            }
            double[] dArr3 = this.f2854zyhKqkFVOX;
            int i8 = i6 + 1;
            double d4 = dArr3[i8];
            if (d < d4) {
                double d5 = dArr3[i6];
                double d6 = (d - d5) / (d4 - d5);
                while (i < length2) {
                    double[][] dArr4 = this.f2851EcrQTnpuWeUzy;
                    dArr[i] = (dArr4[i6][i] * (1.0d - d6)) + (dArr4[i8][i] * d6);
                    i++;
                }
                return;
            }
            i6 = i8;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public double mo2416ixm(double d, int i) {
        double d2;
        double d3;
        double dMo2418jtfZsNJMlC;
        double[] dArr = this.f2854zyhKqkFVOX;
        int length = dArr.length;
        int i2 = 0;
        if (this.f2852RSAaYb) {
            double d4 = dArr[0];
            if (d <= d4) {
                d2 = this.f2851EcrQTnpuWeUzy[0][i];
                d3 = d - d4;
                dMo2418jtfZsNJMlC = mo2418jtfZsNJMlC(d4, i);
            } else {
                int i3 = length - 1;
                double d5 = dArr[i3];
                if (d >= d5) {
                    d2 = this.f2851EcrQTnpuWeUzy[i3][i];
                    d3 = d - d5;
                    dMo2418jtfZsNJMlC = mo2418jtfZsNJMlC(d5, i);
                }
            }
            return d2 + (d3 * dMo2418jtfZsNJMlC);
        }
        if (d <= dArr[0]) {
            return this.f2851EcrQTnpuWeUzy[0][i];
        }
        int i4 = length - 1;
        if (d >= dArr[i4]) {
            return this.f2851EcrQTnpuWeUzy[i4][i];
        }
        while (i2 < length - 1) {
            double[] dArr2 = this.f2854zyhKqkFVOX;
            double d6 = dArr2[i2];
            if (d == d6) {
                return this.f2851EcrQTnpuWeUzy[i2][i];
            }
            int i5 = i2 + 1;
            double d7 = dArr2[i5];
            if (d < d7) {
                double d8 = (d - d6) / (d7 - d6);
                double[][] dArr3 = this.f2851EcrQTnpuWeUzy;
                return (dArr3[i2][i] * (1.0d - d8)) + (dArr3[i5][i] * d8);
            }
            i2 = i5;
        }
        return 0.0d;
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public double[] mo2417puWeUzyhK() {
        return this.f2854zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000a A[PHI: r3
  0x000a: PHI (r3v4 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public double mo2418jtfZsNJMlC(double d, int i) {
        double[] dArr = this.f2854zyhKqkFVOX;
        int length = dArr.length;
        int i2 = 0;
        double d2 = dArr[0];
        if (d < d2) {
            d = d2;
        } else {
            d2 = dArr[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        while (i2 < length - 1) {
            double[] dArr2 = this.f2854zyhKqkFVOX;
            int i3 = i2 + 1;
            double d3 = dArr2[i3];
            if (d <= d3) {
                double d4 = d3 - dArr2[i2];
                double[][] dArr3 = this.f2851EcrQTnpuWeUzy;
                return (dArr3[i3][i] - dArr3[i2][i]) / d4;
            }
            i2 = i3;
        }
        return 0.0d;
    }

    /* JADX WARN: Code duplicated, block: B:4:0x000f A[PHI: r4
  0x000f: PHI (r4v5 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo2419qkFVOXoBRSAaY(double d, double[] dArr) {
        double[] dArr2 = this.f2854zyhKqkFVOX;
        int length = dArr2.length;
        int length2 = this.f2851EcrQTnpuWeUzy[0].length;
        double d2 = dArr2[0];
        if (d <= d2) {
            d = d2;
        } else {
            d2 = dArr2[length - 1];
            if (d >= d2) {
                d = d2;
            }
        }
        int i = 0;
        while (i < length - 1) {
            double[] dArr3 = this.f2854zyhKqkFVOX;
            int i2 = i + 1;
            double d3 = dArr3[i2];
            if (d <= d3) {
                double d4 = d3 - dArr3[i];
                for (int i3 = 0; i3 < length2; i3++) {
                    double[][] dArr4 = this.f2851EcrQTnpuWeUzy;
                    dArr[i3] = (dArr4[i2][i3] - dArr4[i][i3]) / d4;
                }
                return;
            }
            i = i2;
        }
    }

    @Override // androidx.constraintlayout.core.motion.utils.CurveFit
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo2420oBRSAaY(double d, float[] fArr) {
        double[] dArr = this.f2854zyhKqkFVOX;
        int length = dArr.length;
        int i = 0;
        int length2 = this.f2851EcrQTnpuWeUzy[0].length;
        if (this.f2852RSAaYb) {
            double d2 = dArr[0];
            if (d <= d2) {
                mo2419qkFVOXoBRSAaY(d2, this.f2855oBRSAaY);
                for (int i2 = 0; i2 < length2; i2++) {
                    fArr[i2] = (float) (this.f2851EcrQTnpuWeUzy[0][i2] + ((d - this.f2854zyhKqkFVOX[0]) * this.f2855oBRSAaY[i2]));
                }
                return;
            }
            int i3 = length - 1;
            double d3 = dArr[i3];
            if (d >= d3) {
                mo2419qkFVOXoBRSAaY(d3, this.f2855oBRSAaY);
                while (i < length2) {
                    fArr[i] = (float) (this.f2851EcrQTnpuWeUzy[i3][i] + ((d - this.f2854zyhKqkFVOX[i3]) * this.f2855oBRSAaY[i]));
                    i++;
                }
                return;
            }
        } else {
            if (d <= dArr[0]) {
                for (int i4 = 0; i4 < length2; i4++) {
                    fArr[i4] = (float) this.f2851EcrQTnpuWeUzy[0][i4];
                }
                return;
            }
            int i5 = length - 1;
            if (d >= dArr[i5]) {
                while (i < length2) {
                    fArr[i] = (float) this.f2851EcrQTnpuWeUzy[i5][i];
                    i++;
                }
                return;
            }
        }
        int i6 = 0;
        while (i6 < length - 1) {
            if (d == this.f2854zyhKqkFVOX[i6]) {
                for (int i7 = 0; i7 < length2; i7++) {
                    fArr[i7] = (float) this.f2851EcrQTnpuWeUzy[i6][i7];
                }
            }
            double[] dArr2 = this.f2854zyhKqkFVOX;
            int i8 = i6 + 1;
            double d4 = dArr2[i8];
            if (d < d4) {
                double d5 = dArr2[i6];
                double d6 = (d - d5) / (d4 - d5);
                while (i < length2) {
                    double[][] dArr3 = this.f2851EcrQTnpuWeUzy;
                    fArr[i] = (float) ((dArr3[i6][i] * (1.0d - d6)) + (dArr3[i8][i] * d6));
                    i++;
                }
                return;
            }
            i6 = i8;
        }
    }
}
