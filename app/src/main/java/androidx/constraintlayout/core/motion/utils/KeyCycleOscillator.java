package androidx.constraintlayout.core.motion.utils;

import java.lang.reflect.Array;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public abstract class KeyCycleOscillator {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public CycleOscillator f2813EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f2815ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public CurveFit f2816zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f2814RSAaYb = 0;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f2819oBRSAaY = null;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f2817jtfZsNJMlC = 0;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ArrayList f2818qkFVOXoBRSAaY = new ArrayList();

    public static class CoreSpline extends KeyCycleOscillator {
    }

    public static class CycleOscillator {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Oscillator f2821EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f2822DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f2823RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public float[] f2824fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public float f2825EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public float[] f2826lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public double[] f2827RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public CurveFit f2828qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f2829ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public float[] f2830puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f2831zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public float[] f2832YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public double[] f2833zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public float[] f2834jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public double[] f2835qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f2836oBRSAaY;

        public CycleOscillator(int i, String str, int i2, int i3) {
            Oscillator oscillator = new Oscillator();
            this.f2821EcrQTnpuWeUzy = oscillator;
            this.f2829ixm = 0;
            this.f2823RSAaYb = 1;
            this.f2836oBRSAaY = 2;
            this.f2822DjtfZs = i;
            this.f2831zyhKqkFVOX = i2;
            oscillator.m2472qkFVOXoBRSAaY(i, str);
            this.f2834jtfZsNJMlC = new float[i3];
            this.f2835qkFVOXoBRSAaY = new double[i3];
            this.f2830puWeUzyhK = new float[i3];
            this.f2826lCixm = new float[i3];
            this.f2824fZsNJMl = new float[i3];
            this.f2832YbLdHgwGPDjtfZsN = new float[i3];
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public double m2450EcrQTnpuWeUzy(float f) {
            CurveFit curveFit = this.f2828qkFVOXoB;
            if (curveFit != null) {
                curveFit.mo2415RSAaYb(f, this.f2833zyhKq);
            } else {
                double[] dArr = this.f2833zyhKq;
                dArr[0] = this.f2826lCixm[0];
                dArr[1] = this.f2824fZsNJMl[0];
                dArr[2] = this.f2834jtfZsNJMlC[0];
            }
            double[] dArr2 = this.f2833zyhKq;
            return dArr2[0] + (this.f2821EcrQTnpuWeUzy.m2473oBRSAaY(f, dArr2[1]) * this.f2833zyhKq[2]);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m2451RSAaYb(float f) {
            this.f2825EcrQTnpuWeU = f;
            double[][] dArr = (double[][]) Array.newInstance((Class<?>) Double.TYPE, this.f2835qkFVOXoBRSAaY.length, 3);
            float[] fArr = this.f2834jtfZsNJMlC;
            this.f2833zyhKq = new double[fArr.length + 2];
            this.f2827RSAaYbLdHgwGP = new double[fArr.length + 2];
            if (this.f2835qkFVOXoBRSAaY[0] > 0.0d) {
                this.f2821EcrQTnpuWeUzy.m2470zyhKqkFVOX(0.0d, this.f2830puWeUzyhK[0]);
            }
            double[] dArr2 = this.f2835qkFVOXoBRSAaY;
            int length = dArr2.length - 1;
            if (dArr2[length] < 1.0d) {
                this.f2821EcrQTnpuWeUzy.m2470zyhKqkFVOX(1.0d, this.f2830puWeUzyhK[length]);
            }
            for (int i = 0; i < dArr.length; i++) {
                double[] dArr3 = dArr[i];
                dArr3[0] = this.f2826lCixm[i];
                dArr3[1] = this.f2824fZsNJMl[i];
                dArr3[2] = this.f2834jtfZsNJMlC[i];
                this.f2821EcrQTnpuWeUzy.m2470zyhKqkFVOX(this.f2835qkFVOXoBRSAaY[i], this.f2830puWeUzyhK[i]);
            }
            this.f2821EcrQTnpuWeUzy.m2471jtfZsNJMlC();
            double[] dArr4 = this.f2835qkFVOXoBRSAaY;
            if (dArr4.length > 1) {
                this.f2828qkFVOXoB = CurveFit.m2433zyhKqkFVOX(0, dArr4, dArr);
            } else {
                this.f2828qkFVOXoB = null;
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m2452ixm(int i, int i2, float f, float f2, float f3, float f4) {
            this.f2835qkFVOXoBRSAaY[i] = ((double) i2) / 100.0d;
            this.f2830puWeUzyhK[i] = f;
            this.f2826lCixm[i] = f2;
            this.f2824fZsNJMl[i] = f3;
            this.f2834jtfZsNJMlC[i] = f4;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public double m2453zyhKqkFVOX(float f) {
            CurveFit curveFit = this.f2828qkFVOXoB;
            if (curveFit != null) {
                double d = f;
                curveFit.mo2419qkFVOXoBRSAaY(d, this.f2827RSAaYbLdHgwGP);
                this.f2828qkFVOXoB.mo2415RSAaYb(d, this.f2833zyhKq);
            } else {
                double[] dArr = this.f2827RSAaYbLdHgwGP;
                dArr[0] = 0.0d;
                dArr[1] = 0.0d;
                dArr[2] = 0.0d;
            }
            double d2 = f;
            double dM2473oBRSAaY = this.f2821EcrQTnpuWeUzy.m2473oBRSAaY(d2, this.f2833zyhKq[1]);
            double dM2468RSAaYb = this.f2821EcrQTnpuWeUzy.m2468RSAaYb(d2, this.f2833zyhKq[1], this.f2827RSAaYbLdHgwGP[1]);
            double[] dArr2 = this.f2827RSAaYbLdHgwGP;
            return dArr2[0] + (dM2473oBRSAaY * dArr2[2]) + (dM2468RSAaYb * this.f2833zyhKq[2]);
        }
    }

    public static class IntDoubleSort {
        private IntDoubleSort() {
        }
    }

    public static class IntFloatFloatSort {
        private IntFloatFloatSort() {
        }
    }

    public static class PathRotateSet extends KeyCycleOscillator {
    }

    public static class WavePoint {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f2837EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f2838RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f2839ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f2840zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f2841oBRSAaY;

        public WavePoint(int i, float f, float f2, float f3, float f4) {
            this.f2840zyhKqkFVOX = i;
            this.f2837EcrQTnpuWeUzy = f4;
            this.f2839ixm = f2;
            this.f2838RSAaYb = f;
            this.f2841oBRSAaY = f3;
        }
    }

    public String toString() {
        String str = this.f2815ixm;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        ArrayList arrayList = this.f2818qkFVOXoBRSAaY;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            WavePoint wavePoint = (WavePoint) obj;
            str = str + "[" + wavePoint.f2840zyhKqkFVOX + " , " + decimalFormat.format(wavePoint.f2837EcrQTnpuWeUzy) + "] ";
        }
        return str;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float m2441EcrQTnpuWeUzy(float f) {
        return (float) this.f2813EcrQTnpuWeUzy.m2453zyhKqkFVOX(f);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m2442RSAaYb(int i, int i2, String str, int i3, float f, float f2, float f3, float f4) {
        this.f2818qkFVOXoBRSAaY.add(new WavePoint(i, f, f2, f3, f4));
        if (i3 != -1) {
            this.f2817jtfZsNJMlC = i3;
        }
        this.f2814RSAaYb = i2;
        this.f2819oBRSAaY = str;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo2443ixm(Object obj) {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m2444puWeUzyhK() {
        return this.f2817jtfZsNJMlC == 1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float m2445zyhKqkFVOX(float f) {
        return (float) this.f2813EcrQTnpuWeUzy.m2450EcrQTnpuWeUzy(f);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m2446jtfZsNJMlC(String str) {
        this.f2815ixm = str;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m2447qkFVOXoBRSAaY(float f) {
        int size = this.f2818qkFVOXoBRSAaY.size();
        if (size == 0) {
            return;
        }
        Collections.sort(this.f2818qkFVOXoBRSAaY, new Comparator<WavePoint>() { // from class: androidx.constraintlayout.core.motion.utils.KeyCycleOscillator.1
            @Override // java.util.Comparator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public int compare(WavePoint wavePoint, WavePoint wavePoint2) {
                return Integer.compare(wavePoint.f2840zyhKqkFVOX, wavePoint2.f2840zyhKqkFVOX);
            }
        });
        double[] dArr = new double[size];
        char c = 2;
        double[][] dArr2 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, size, 3);
        this.f2813EcrQTnpuWeUzy = new CycleOscillator(this.f2814RSAaYb, this.f2819oBRSAaY, this.f2817jtfZsNJMlC, size);
        ArrayList arrayList = this.f2818qkFVOXoBRSAaY;
        int size2 = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i < size2) {
            int i3 = i + 1;
            WavePoint wavePoint = (WavePoint) arrayList.get(i);
            float f2 = wavePoint.f2838RSAaYb;
            dArr[i2] = ((double) f2) * 0.01d;
            double[] dArr3 = dArr2[i2];
            float f3 = wavePoint.f2837EcrQTnpuWeUzy;
            dArr3[0] = f3;
            float f4 = wavePoint.f2839ixm;
            char c2 = c;
            dArr3[1] = f4;
            float f5 = wavePoint.f2841oBRSAaY;
            dArr3[c2] = f5;
            this.f2813EcrQTnpuWeUzy.m2452ixm(i2, wavePoint.f2840zyhKqkFVOX, f2, f4, f5, f3);
            i2++;
            i = i3;
            c = c2;
            dArr2 = dArr2;
        }
        this.f2813EcrQTnpuWeUzy.m2451RSAaYb(f);
        this.f2816zyhKqkFVOX = CurveFit.m2433zyhKqkFVOX(0, dArr, dArr2);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m2448oBRSAaY(int i, int i2, String str, int i3, float f, float f2, float f3, float f4, Object obj) {
        this.f2818qkFVOXoBRSAaY.add(new WavePoint(i, f, f2, f3, f4));
        if (i3 != -1) {
            this.f2817jtfZsNJMlC = i3;
        }
        this.f2814RSAaYb = i2;
        mo2443ixm(obj);
        this.f2819oBRSAaY = str;
    }
}
