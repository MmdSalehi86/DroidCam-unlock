package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class SolverVariableValues implements ArrayRow.ArrayRowVariables {

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static float f2560zyhKq = 0.001f;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final ArrayRow f2562DjtfZs;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Cache f2566qkFVOXoB;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f2569zyhKqkFVOX = -1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f2561EcrQTnpuWeUzy = 16;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f2567ixm = 16;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int[] f2563RSAaYb = new int[16];

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int[] f2573oBRSAaY = new int[16];

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int[] f2571jtfZsNJMlC = new int[16];

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float[] f2572qkFVOXoBRSAaY = new float[16];

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int[] f2568puWeUzyhK = new int[16];

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int[] f2565lCixm = new int[16];

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f2564fZsNJMl = 0;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f2570YbLdHgwGPDjtfZsN = -1;

    public SolverVariableValues(ArrayRow arrayRow, Cache cache) {
        this.f2562DjtfZs = arrayRow;
        this.f2566qkFVOXoB = cache;
        clear();
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void clear() {
        int i = this.f2564fZsNJMl;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable solverVariableMo2286oBRSAaY = mo2286oBRSAaY(i2);
            if (solverVariableMo2286oBRSAaY != null) {
                solverVariableMo2286oBRSAaY.m2363lCixm(this.f2562DjtfZs);
            }
        }
        for (int i3 = 0; i3 < this.f2561EcrQTnpuWeUzy; i3++) {
            this.f2571jtfZsNJMlC[i3] = -1;
            this.f2573oBRSAaY[i3] = -1;
        }
        for (int i4 = 0; i4 < this.f2567ixm; i4++) {
            this.f2563RSAaYb[i4] = -1;
        }
        this.f2564fZsNJMl = 0;
        this.f2570YbLdHgwGPDjtfZsN = -1;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i = this.f2564fZsNJMl;
        for (int i2 = 0; i2 < i; i2++) {
            SolverVariable solverVariableMo2286oBRSAaY = mo2286oBRSAaY(i2);
            if (solverVariableMo2286oBRSAaY != null) {
                String str2 = str + solverVariableMo2286oBRSAaY + " = " + mo2281puWeUzyhK(i2) + " ";
                int iM2368EcrQTnpuWeU = m2368EcrQTnpuWeU(solverVariableMo2286oBRSAaY);
                String str3 = str2 + "[p: ";
                String str4 = (this.f2568puWeUzyhK[iM2368EcrQTnpuWeU] != -1 ? str3 + this.f2566qkFVOXoB.f2461RSAaYb[this.f2571jtfZsNJMlC[this.f2568puWeUzyhK[iM2368EcrQTnpuWeU]]] : str3 + "none") + ", n: ";
                str = (this.f2565lCixm[iM2368EcrQTnpuWeU] != -1 ? str4 + this.f2566qkFVOXoB.f2461RSAaYb[this.f2571jtfZsNJMlC[this.f2565lCixm[iM2368EcrQTnpuWeU]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo2276EcrQTnpuWeUzy(SolverVariable solverVariable) {
        return m2368EcrQTnpuWeU(solverVariable) != -1;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m2367DjtfZs(SolverVariable solverVariable, int i) {
        int[] iArr;
        int i2 = solverVariable.f2540VOXoBRSAa % this.f2567ixm;
        int[] iArr2 = this.f2563RSAaYb;
        int i3 = iArr2[i2];
        if (i3 == -1) {
            iArr2[i2] = i;
        } else {
            while (true) {
                iArr = this.f2573oBRSAaY;
                int i4 = iArr[i3];
                if (i4 == -1) {
                    break;
                } else {
                    i3 = i4;
                }
            }
            iArr[i3] = i;
        }
        this.f2573oBRSAaY[i] = -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public void mo2277RSAaYb(SolverVariable solverVariable, float f) {
        float f2 = f2560zyhKq;
        if (f > (-f2) && f < f2) {
            mo2279lCixm(solverVariable, true);
            return;
        }
        if (this.f2564fZsNJMl == 0) {
            m2370qkFVOXoB(0, solverVariable, f);
            m2367DjtfZs(solverVariable, 0);
            this.f2570YbLdHgwGPDjtfZsN = 0;
            return;
        }
        int iM2368EcrQTnpuWeU = m2368EcrQTnpuWeU(solverVariable);
        if (iM2368EcrQTnpuWeU != -1) {
            this.f2572qkFVOXoBRSAaY[iM2368EcrQTnpuWeU] = f;
            return;
        }
        if (this.f2564fZsNJMl + 1 >= this.f2561EcrQTnpuWeUzy) {
            m2369RSAaYbLdHgwGP();
        }
        int i = this.f2564fZsNJMl;
        int i2 = this.f2570YbLdHgwGPDjtfZsN;
        int i3 = -1;
        for (int i4 = 0; i4 < i; i4++) {
            int i5 = this.f2571jtfZsNJMlC[i2];
            int i6 = solverVariable.f2540VOXoBRSAa;
            if (i5 == i6) {
                this.f2572qkFVOXoBRSAaY[i2] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i2;
            }
            i2 = this.f2565lCixm[i2];
            if (i2 == -1) {
                break;
            }
        }
        m2373zyhKqkFVOX(i3, solverVariable, f);
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public float mo2278fZsNJMl(SolverVariable solverVariable) {
        int iM2368EcrQTnpuWeU = m2368EcrQTnpuWeU(solverVariable);
        if (iM2368EcrQTnpuWeU != -1) {
            return this.f2572qkFVOXoBRSAaY[iM2368EcrQTnpuWeU];
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int m2368EcrQTnpuWeU(SolverVariable solverVariable) {
        if (this.f2564fZsNJMl != 0 && solverVariable != null) {
            int i = solverVariable.f2540VOXoBRSAa;
            int i2 = this.f2563RSAaYb[i % this.f2567ixm];
            if (i2 == -1) {
                return -1;
            }
            if (this.f2571jtfZsNJMlC[i2] == i) {
                return i2;
            }
            do {
                i2 = this.f2573oBRSAaY[i2];
                if (i2 == -1) {
                    break;
                }
            } while (this.f2571jtfZsNJMlC[i2] != i);
            if (i2 != -1 && this.f2571jtfZsNJMlC[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public float mo2279lCixm(SolverVariable solverVariable, boolean z) {
        int iM2368EcrQTnpuWeU = m2368EcrQTnpuWeU(solverVariable);
        if (iM2368EcrQTnpuWeU == -1) {
            return 0.0f;
        }
        m2372OXoBRSAaYbL(solverVariable);
        float f = this.f2572qkFVOXoBRSAaY[iM2368EcrQTnpuWeU];
        if (this.f2570YbLdHgwGPDjtfZsN == iM2368EcrQTnpuWeU) {
            this.f2570YbLdHgwGPDjtfZsN = this.f2565lCixm[iM2368EcrQTnpuWeU];
        }
        this.f2571jtfZsNJMlC[iM2368EcrQTnpuWeU] = -1;
        int[] iArr = this.f2568puWeUzyhK;
        int i = iArr[iM2368EcrQTnpuWeU];
        if (i != -1) {
            int[] iArr2 = this.f2565lCixm;
            iArr2[i] = iArr2[iM2368EcrQTnpuWeU];
        }
        int i2 = this.f2565lCixm[iM2368EcrQTnpuWeU];
        if (i2 != -1) {
            iArr[i2] = iArr[iM2368EcrQTnpuWeU];
        }
        this.f2564fZsNJMl--;
        solverVariable.f2544eUzyhK--;
        if (z) {
            solverVariable.m2363lCixm(this.f2562DjtfZs);
        }
        return f;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m2369RSAaYbLdHgwGP() {
        int i = this.f2561EcrQTnpuWeUzy * 2;
        this.f2571jtfZsNJMlC = Arrays.copyOf(this.f2571jtfZsNJMlC, i);
        this.f2572qkFVOXoBRSAaY = Arrays.copyOf(this.f2572qkFVOXoBRSAaY, i);
        this.f2568puWeUzyhK = Arrays.copyOf(this.f2568puWeUzyhK, i);
        this.f2565lCixm = Arrays.copyOf(this.f2565lCixm, i);
        this.f2573oBRSAaY = Arrays.copyOf(this.f2573oBRSAaY, i);
        for (int i2 = this.f2561EcrQTnpuWeUzy; i2 < i; i2++) {
            this.f2571jtfZsNJMlC[i2] = -1;
            this.f2573oBRSAaY[i2] = -1;
        }
        this.f2561EcrQTnpuWeUzy = i;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m2370qkFVOXoB(int i, SolverVariable solverVariable, float f) {
        this.f2571jtfZsNJMlC[i] = solverVariable.f2540VOXoBRSAa;
        this.f2572qkFVOXoBRSAaY[i] = f;
        this.f2568puWeUzyhK[i] = -1;
        this.f2565lCixm[i] = -1;
        solverVariable.m2361RSAaYb(this.f2562DjtfZs);
        solverVariable.f2544eUzyhK++;
        this.f2564fZsNJMl++;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public float mo2280ixm(ArrayRow arrayRow, boolean z) {
        float fMo2278fZsNJMl = mo2278fZsNJMl(arrayRow.f2457zyhKqkFVOX);
        mo2279lCixm(arrayRow.f2457zyhKqkFVOX, z);
        SolverVariableValues solverVariableValues = (SolverVariableValues) arrayRow.f2459oBRSAaY;
        int iMo2282zyhKqkFVOX = solverVariableValues.mo2282zyhKqkFVOX();
        int i = 0;
        int i2 = 0;
        while (i < iMo2282zyhKqkFVOX) {
            int i3 = solverVariableValues.f2571jtfZsNJMlC[i2];
            if (i3 != -1) {
                mo2284jtfZsNJMlC(this.f2566qkFVOXoB.f2461RSAaYb[i3], solverVariableValues.f2572qkFVOXoBRSAaY[i2] * fMo2278fZsNJMl, z);
                i++;
            }
            i2++;
        }
        return fMo2278fZsNJMl;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public float mo2281puWeUzyhK(int i) {
        int i2 = this.f2564fZsNJMl;
        int i3 = this.f2570YbLdHgwGPDjtfZsN;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i) {
                return this.f2572qkFVOXoBRSAaY[i3];
            }
            i3 = this.f2565lCixm[i3];
            if (i3 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public int mo2282zyhKqkFVOX() {
        return this.f2564fZsNJMl;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo2283YbLdHgwGPDjtfZsN(float f) {
        int i = this.f2564fZsNJMl;
        int i2 = this.f2570YbLdHgwGPDjtfZsN;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f2572qkFVOXoBRSAaY;
            fArr[i2] = fArr[i2] / f;
            i2 = this.f2565lCixm[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m2371zyhKq() {
        for (int i = 0; i < this.f2561EcrQTnpuWeUzy; i++) {
            if (this.f2571jtfZsNJMlC[i] == -1) {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo2284jtfZsNJMlC(SolverVariable solverVariable, float f, boolean z) {
        float f2 = f2560zyhKq;
        if (f <= (-f2) || f >= f2) {
            int iM2368EcrQTnpuWeU = m2368EcrQTnpuWeU(solverVariable);
            if (iM2368EcrQTnpuWeU == -1) {
                mo2277RSAaYb(solverVariable, f);
                return;
            }
            float[] fArr = this.f2572qkFVOXoBRSAaY;
            float f3 = fArr[iM2368EcrQTnpuWeU] + f;
            fArr[iM2368EcrQTnpuWeU] = f3;
            float f4 = f2560zyhKq;
            if (f3 <= (-f4) || f3 >= f4) {
                return;
            }
            fArr[iM2368EcrQTnpuWeU] = 0.0f;
            mo2279lCixm(solverVariable, z);
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo2285qkFVOXoBRSAaY() {
        int i = this.f2564fZsNJMl;
        int i2 = this.f2570YbLdHgwGPDjtfZsN;
        for (int i3 = 0; i3 < i; i3++) {
            float[] fArr = this.f2572qkFVOXoBRSAaY;
            fArr[i2] = fArr[i2] * (-1.0f);
            i2 = this.f2565lCixm[i2];
            if (i2 == -1) {
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m2372OXoBRSAaYbL(SolverVariable solverVariable) {
        int[] iArr;
        int i;
        int i2 = solverVariable.f2540VOXoBRSAa;
        int i3 = i2 % this.f2567ixm;
        int[] iArr2 = this.f2563RSAaYb;
        int i4 = iArr2[i3];
        if (i4 == -1) {
            return;
        }
        if (this.f2571jtfZsNJMlC[i4] == i2) {
            int[] iArr3 = this.f2573oBRSAaY;
            iArr2[i3] = iArr3[i4];
            iArr3[i4] = -1;
            return;
        }
        while (true) {
            iArr = this.f2573oBRSAaY;
            i = iArr[i4];
            if (i == -1 || this.f2571jtfZsNJMlC[i] == i2) {
                break;
            } else {
                i4 = i;
            }
        }
        if (i == -1 || this.f2571jtfZsNJMlC[i] != i2) {
            return;
        }
        iArr[i4] = iArr[i];
        iArr[i] = -1;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m2373zyhKqkFVOX(int i, SolverVariable solverVariable, float f) {
        int iM2371zyhKq = m2371zyhKq();
        m2370qkFVOXoB(iM2371zyhKq, solverVariable, f);
        if (i != -1) {
            this.f2568puWeUzyhK[iM2371zyhKq] = i;
            int[] iArr = this.f2565lCixm;
            iArr[iM2371zyhKq] = iArr[i];
            iArr[i] = iM2371zyhKq;
        } else {
            this.f2568puWeUzyhK[iM2371zyhKq] = -1;
            if (this.f2564fZsNJMl > 0) {
                this.f2565lCixm[iM2371zyhKq] = this.f2570YbLdHgwGPDjtfZsN;
                this.f2570YbLdHgwGPDjtfZsN = iM2371zyhKq;
            } else {
                this.f2565lCixm[iM2371zyhKq] = -1;
            }
        }
        int i2 = this.f2565lCixm[iM2371zyhKq];
        if (i2 != -1) {
            this.f2568puWeUzyhK[i2] = iM2371zyhKq;
        }
        m2367DjtfZs(solverVariable, iM2371zyhKq);
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public SolverVariable mo2286oBRSAaY(int i) {
        int i2 = this.f2564fZsNJMl;
        if (i2 == 0) {
            return null;
        }
        int i3 = this.f2570YbLdHgwGPDjtfZsN;
        for (int i4 = 0; i4 < i2; i4++) {
            if (i4 == i && i3 != -1) {
                return this.f2566qkFVOXoB.f2461RSAaYb[this.f2571jtfZsNJMlC[i3]];
            }
            i3 = this.f2565lCixm[i3];
            if (i3 == -1) {
                break;
            }
        }
        return null;
    }
}
