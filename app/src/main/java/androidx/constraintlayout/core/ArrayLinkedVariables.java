package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class ArrayLinkedVariables implements ArrayRow.ArrayRowVariables {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static float f2442DjtfZs = 0.001f;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayRow f2443EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Cache f2447ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f2449zyhKqkFVOX = 0;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f2444RSAaYb = 8;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public SolverVariable f2453oBRSAaY = null;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int[] f2451jtfZsNJMlC = new int[8];

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int[] f2452qkFVOXoBRSAaY = new int[8];

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public float[] f2448puWeUzyhK = new float[8];

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f2446lCixm = -1;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f2445fZsNJMl = -1;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f2450YbLdHgwGPDjtfZsN = false;

    public ArrayLinkedVariables(ArrayRow arrayRow, Cache cache) {
        this.f2443EcrQTnpuWeUzy = arrayRow;
        this.f2447ixm = cache;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public final void clear() {
        int i = this.f2446lCixm;
        for (int i2 = 0; i != -1 && i2 < this.f2449zyhKqkFVOX; i2++) {
            SolverVariable solverVariable = this.f2447ixm.f2461RSAaYb[this.f2451jtfZsNJMlC[i]];
            if (solverVariable != null) {
                solverVariable.m2363lCixm(this.f2443EcrQTnpuWeUzy);
            }
            i = this.f2452qkFVOXoBRSAaY[i];
        }
        this.f2446lCixm = -1;
        this.f2445fZsNJMl = -1;
        this.f2450YbLdHgwGPDjtfZsN = false;
        this.f2449zyhKqkFVOX = 0;
    }

    public String toString() {
        int i = this.f2446lCixm;
        String str = "";
        for (int i2 = 0; i != -1 && i2 < this.f2449zyhKqkFVOX; i2++) {
            str = ((str + " -> ") + this.f2448puWeUzyhK[i] + " : ") + this.f2447ixm.f2461RSAaYb[this.f2451jtfZsNJMlC[i]];
            i = this.f2452qkFVOXoBRSAaY[i];
        }
        return str;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean mo2276EcrQTnpuWeUzy(SolverVariable solverVariable) {
        int i = this.f2446lCixm;
        if (i == -1) {
            return false;
        }
        for (int i2 = 0; i != -1 && i2 < this.f2449zyhKqkFVOX; i2++) {
            if (this.f2451jtfZsNJMlC[i] == solverVariable.f2540VOXoBRSAa) {
                return true;
            }
            i = this.f2452qkFVOXoBRSAaY[i];
        }
        return false;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo2277RSAaYb(SolverVariable solverVariable, float f) {
        if (f == 0.0f) {
            mo2279lCixm(solverVariable, true);
            return;
        }
        int i = this.f2446lCixm;
        if (i == -1) {
            this.f2446lCixm = 0;
            this.f2448puWeUzyhK[0] = f;
            this.f2451jtfZsNJMlC[0] = solverVariable.f2540VOXoBRSAa;
            this.f2452qkFVOXoBRSAaY[0] = -1;
            solverVariable.f2544eUzyhK++;
            solverVariable.m2361RSAaYb(this.f2443EcrQTnpuWeUzy);
            this.f2449zyhKqkFVOX++;
            if (this.f2450YbLdHgwGPDjtfZsN) {
                return;
            }
            int i2 = this.f2445fZsNJMl + 1;
            this.f2445fZsNJMl = i2;
            int[] iArr = this.f2451jtfZsNJMlC;
            if (i2 >= iArr.length) {
                this.f2450YbLdHgwGPDjtfZsN = true;
                this.f2445fZsNJMl = iArr.length - 1;
                return;
            }
            return;
        }
        int i3 = -1;
        for (int i4 = 0; i != -1 && i4 < this.f2449zyhKqkFVOX; i4++) {
            int i5 = this.f2451jtfZsNJMlC[i];
            int i6 = solverVariable.f2540VOXoBRSAa;
            if (i5 == i6) {
                this.f2448puWeUzyhK[i] = f;
                return;
            }
            if (i5 < i6) {
                i3 = i;
            }
            i = this.f2452qkFVOXoBRSAaY[i];
        }
        int length = this.f2445fZsNJMl;
        int i7 = length + 1;
        if (this.f2450YbLdHgwGPDjtfZsN) {
            int[] iArr2 = this.f2451jtfZsNJMlC;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i7;
        }
        int[] iArr3 = this.f2451jtfZsNJMlC;
        if (length >= iArr3.length && this.f2449zyhKqkFVOX < iArr3.length) {
            int i8 = 0;
            while (true) {
                int[] iArr4 = this.f2451jtfZsNJMlC;
                if (i8 >= iArr4.length) {
                    break;
                }
                if (iArr4[i8] == -1) {
                    length = i8;
                    break;
                }
                i8++;
            }
        }
        int[] iArr5 = this.f2451jtfZsNJMlC;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i9 = this.f2444RSAaYb * 2;
            this.f2444RSAaYb = i9;
            this.f2450YbLdHgwGPDjtfZsN = false;
            this.f2445fZsNJMl = length - 1;
            this.f2448puWeUzyhK = Arrays.copyOf(this.f2448puWeUzyhK, i9);
            this.f2451jtfZsNJMlC = Arrays.copyOf(this.f2451jtfZsNJMlC, this.f2444RSAaYb);
            this.f2452qkFVOXoBRSAaY = Arrays.copyOf(this.f2452qkFVOXoBRSAaY, this.f2444RSAaYb);
        }
        this.f2451jtfZsNJMlC[length] = solverVariable.f2540VOXoBRSAa;
        this.f2448puWeUzyhK[length] = f;
        if (i3 != -1) {
            int[] iArr6 = this.f2452qkFVOXoBRSAaY;
            iArr6[length] = iArr6[i3];
            iArr6[i3] = length;
        } else {
            this.f2452qkFVOXoBRSAaY[length] = this.f2446lCixm;
            this.f2446lCixm = length;
        }
        solverVariable.f2544eUzyhK++;
        solverVariable.m2361RSAaYb(this.f2443EcrQTnpuWeUzy);
        int i10 = this.f2449zyhKqkFVOX + 1;
        this.f2449zyhKqkFVOX = i10;
        if (!this.f2450YbLdHgwGPDjtfZsN) {
            this.f2445fZsNJMl++;
        }
        int[] iArr7 = this.f2451jtfZsNJMlC;
        if (i10 >= iArr7.length) {
            this.f2450YbLdHgwGPDjtfZsN = true;
        }
        if (this.f2445fZsNJMl >= iArr7.length) {
            this.f2450YbLdHgwGPDjtfZsN = true;
            this.f2445fZsNJMl = iArr7.length - 1;
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final float mo2278fZsNJMl(SolverVariable solverVariable) {
        int i = this.f2446lCixm;
        for (int i2 = 0; i != -1 && i2 < this.f2449zyhKqkFVOX; i2++) {
            if (this.f2451jtfZsNJMlC[i] == solverVariable.f2540VOXoBRSAa) {
                return this.f2448puWeUzyhK[i];
            }
            i = this.f2452qkFVOXoBRSAaY[i];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final float mo2279lCixm(SolverVariable solverVariable, boolean z) {
        if (this.f2453oBRSAaY == solverVariable) {
            this.f2453oBRSAaY = null;
        }
        int i = this.f2446lCixm;
        if (i == -1) {
            return 0.0f;
        }
        int i2 = 0;
        int i3 = -1;
        while (i != -1 && i2 < this.f2449zyhKqkFVOX) {
            if (this.f2451jtfZsNJMlC[i] == solverVariable.f2540VOXoBRSAa) {
                if (i == this.f2446lCixm) {
                    this.f2446lCixm = this.f2452qkFVOXoBRSAaY[i];
                } else {
                    int[] iArr = this.f2452qkFVOXoBRSAaY;
                    iArr[i3] = iArr[i];
                }
                if (z) {
                    solverVariable.m2363lCixm(this.f2443EcrQTnpuWeUzy);
                }
                solverVariable.f2544eUzyhK--;
                this.f2449zyhKqkFVOX--;
                this.f2451jtfZsNJMlC[i] = -1;
                if (this.f2450YbLdHgwGPDjtfZsN) {
                    this.f2445fZsNJMl = i;
                }
                return this.f2448puWeUzyhK[i];
            }
            i2++;
            i3 = i;
            i = this.f2452qkFVOXoBRSAaY[i];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public float mo2280ixm(ArrayRow arrayRow, boolean z) {
        float fMo2278fZsNJMl = mo2278fZsNJMl(arrayRow.f2457zyhKqkFVOX);
        mo2279lCixm(arrayRow.f2457zyhKqkFVOX, z);
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.f2459oBRSAaY;
        int iMo2282zyhKqkFVOX = arrayRowVariables.mo2282zyhKqkFVOX();
        for (int i = 0; i < iMo2282zyhKqkFVOX; i++) {
            SolverVariable solverVariableMo2286oBRSAaY = arrayRowVariables.mo2286oBRSAaY(i);
            mo2284jtfZsNJMlC(solverVariableMo2286oBRSAaY, arrayRowVariables.mo2278fZsNJMl(solverVariableMo2286oBRSAaY) * fMo2278fZsNJMl, z);
        }
        return fMo2278fZsNJMl;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public float mo2281puWeUzyhK(int i) {
        int i2 = this.f2446lCixm;
        for (int i3 = 0; i2 != -1 && i3 < this.f2449zyhKqkFVOX; i3++) {
            if (i3 == i) {
                return this.f2448puWeUzyhK[i2];
            }
            i2 = this.f2452qkFVOXoBRSAaY[i2];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int mo2282zyhKqkFVOX() {
        return this.f2449zyhKqkFVOX;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void mo2283YbLdHgwGPDjtfZsN(float f) {
        int i = this.f2446lCixm;
        for (int i2 = 0; i != -1 && i2 < this.f2449zyhKqkFVOX; i2++) {
            float[] fArr = this.f2448puWeUzyhK;
            fArr[i] = fArr[i] / f;
            i = this.f2452qkFVOXoBRSAaY[i];
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo2284jtfZsNJMlC(SolverVariable solverVariable, float f, boolean z) {
        float f2 = f2442DjtfZs;
        if (f <= (-f2) || f >= f2) {
            int i = this.f2446lCixm;
            if (i == -1) {
                this.f2446lCixm = 0;
                this.f2448puWeUzyhK[0] = f;
                this.f2451jtfZsNJMlC[0] = solverVariable.f2540VOXoBRSAa;
                this.f2452qkFVOXoBRSAaY[0] = -1;
                solverVariable.f2544eUzyhK++;
                solverVariable.m2361RSAaYb(this.f2443EcrQTnpuWeUzy);
                this.f2449zyhKqkFVOX++;
                if (this.f2450YbLdHgwGPDjtfZsN) {
                    return;
                }
                int i2 = this.f2445fZsNJMl + 1;
                this.f2445fZsNJMl = i2;
                int[] iArr = this.f2451jtfZsNJMlC;
                if (i2 >= iArr.length) {
                    this.f2450YbLdHgwGPDjtfZsN = true;
                    this.f2445fZsNJMl = iArr.length - 1;
                    return;
                }
                return;
            }
            int i3 = -1;
            for (int i4 = 0; i != -1 && i4 < this.f2449zyhKqkFVOX; i4++) {
                int i5 = this.f2451jtfZsNJMlC[i];
                int i6 = solverVariable.f2540VOXoBRSAa;
                if (i5 == i6) {
                    float[] fArr = this.f2448puWeUzyhK;
                    float f3 = fArr[i] + f;
                    float f4 = f2442DjtfZs;
                    if (f3 > (-f4) && f3 < f4) {
                        f3 = 0.0f;
                    }
                    fArr[i] = f3;
                    if (f3 == 0.0f) {
                        if (i == this.f2446lCixm) {
                            this.f2446lCixm = this.f2452qkFVOXoBRSAaY[i];
                        } else {
                            int[] iArr2 = this.f2452qkFVOXoBRSAaY;
                            iArr2[i3] = iArr2[i];
                        }
                        if (z) {
                            solverVariable.m2363lCixm(this.f2443EcrQTnpuWeUzy);
                        }
                        if (this.f2450YbLdHgwGPDjtfZsN) {
                            this.f2445fZsNJMl = i;
                        }
                        solverVariable.f2544eUzyhK--;
                        this.f2449zyhKqkFVOX--;
                        return;
                    }
                    return;
                }
                if (i5 < i6) {
                    i3 = i;
                }
                i = this.f2452qkFVOXoBRSAaY[i];
            }
            int length = this.f2445fZsNJMl;
            int i7 = length + 1;
            if (this.f2450YbLdHgwGPDjtfZsN) {
                int[] iArr3 = this.f2451jtfZsNJMlC;
                if (iArr3[length] != -1) {
                    length = iArr3.length;
                }
            } else {
                length = i7;
            }
            int[] iArr4 = this.f2451jtfZsNJMlC;
            if (length >= iArr4.length && this.f2449zyhKqkFVOX < iArr4.length) {
                int i8 = 0;
                while (true) {
                    int[] iArr5 = this.f2451jtfZsNJMlC;
                    if (i8 >= iArr5.length) {
                        break;
                    }
                    if (iArr5[i8] == -1) {
                        length = i8;
                        break;
                    }
                    i8++;
                }
            }
            int[] iArr6 = this.f2451jtfZsNJMlC;
            if (length >= iArr6.length) {
                length = iArr6.length;
                int i9 = this.f2444RSAaYb * 2;
                this.f2444RSAaYb = i9;
                this.f2450YbLdHgwGPDjtfZsN = false;
                this.f2445fZsNJMl = length - 1;
                this.f2448puWeUzyhK = Arrays.copyOf(this.f2448puWeUzyhK, i9);
                this.f2451jtfZsNJMlC = Arrays.copyOf(this.f2451jtfZsNJMlC, this.f2444RSAaYb);
                this.f2452qkFVOXoBRSAaY = Arrays.copyOf(this.f2452qkFVOXoBRSAaY, this.f2444RSAaYb);
            }
            this.f2451jtfZsNJMlC[length] = solverVariable.f2540VOXoBRSAa;
            this.f2448puWeUzyhK[length] = f;
            if (i3 != -1) {
                int[] iArr7 = this.f2452qkFVOXoBRSAaY;
                iArr7[length] = iArr7[i3];
                iArr7[i3] = length;
            } else {
                this.f2452qkFVOXoBRSAaY[length] = this.f2446lCixm;
                this.f2446lCixm = length;
            }
            solverVariable.f2544eUzyhK++;
            solverVariable.m2361RSAaYb(this.f2443EcrQTnpuWeUzy);
            this.f2449zyhKqkFVOX++;
            if (!this.f2450YbLdHgwGPDjtfZsN) {
                this.f2445fZsNJMl++;
            }
            int i10 = this.f2445fZsNJMl;
            int[] iArr8 = this.f2451jtfZsNJMlC;
            if (i10 >= iArr8.length) {
                this.f2450YbLdHgwGPDjtfZsN = true;
                this.f2445fZsNJMl = iArr8.length - 1;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void mo2285qkFVOXoBRSAaY() {
        int i = this.f2446lCixm;
        for (int i2 = 0; i != -1 && i2 < this.f2449zyhKqkFVOX; i2++) {
            float[] fArr = this.f2448puWeUzyhK;
            fArr[i] = fArr[i] * (-1.0f);
            i = this.f2452qkFVOXoBRSAaY[i];
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public SolverVariable mo2286oBRSAaY(int i) {
        int i2 = this.f2446lCixm;
        for (int i3 = 0; i2 != -1 && i3 < this.f2449zyhKqkFVOX; i3++) {
            if (i3 == i) {
                return this.f2447ixm.f2461RSAaYb[this.f2451jtfZsNJMlC[i2]];
            }
            i2 = this.f2452qkFVOXoBRSAaY[i2];
        }
        return null;
    }
}
