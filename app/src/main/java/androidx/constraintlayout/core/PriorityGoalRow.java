package androidx.constraintlayout.core;

import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class PriorityGoalRow extends ArrayRow {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Cache f2525DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f2526fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public SolverVariable[] f2527lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public SolverVariable[] f2528puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public GoalVariableAccessor f2529YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f2530qkFVOXoBRSAaY;

    public class GoalVariableAccessor {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public PriorityGoalRow f2532EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public SolverVariable f2534zyhKqkFVOX;

        public GoalVariableAccessor(PriorityGoalRow priorityGoalRow) {
            this.f2532EcrQTnpuWeUzy = priorityGoalRow;
        }

        public String toString() {
            String str = "[ ";
            if (this.f2534zyhKqkFVOX != null) {
                for (int i = 0; i < 9; i++) {
                    str = str + this.f2534zyhKqkFVOX.f2545ZsNJMlCixm[i] + " ";
                }
            }
            return str + "] " + this.f2534zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m2354EcrQTnpuWeUzy(SolverVariable solverVariable) {
            this.f2534zyhKqkFVOX = solverVariable;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean m2355RSAaYb(SolverVariable solverVariable) {
            for (int i = 8; i >= 0; i--) {
                float f = solverVariable.f2545ZsNJMlCixm[i];
                float f2 = this.f2534zyhKqkFVOX.f2545ZsNJMlCixm[i];
                if (f2 != f) {
                    if (f2 < f) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean m2356ixm() {
            for (int i = 8; i >= 0; i--) {
                float f = this.f2534zyhKqkFVOX.f2545ZsNJMlCixm[i];
                if (f > 0.0f) {
                    return false;
                }
                if (f < 0.0f) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m2357zyhKqkFVOX(SolverVariable solverVariable, float f) {
            boolean z = true;
            if (!this.f2534zyhKqkFVOX.f2552hKqkFVOX) {
                for (int i = 0; i < 9; i++) {
                    float f2 = solverVariable.f2545ZsNJMlCixm[i];
                    if (f2 != 0.0f) {
                        float f3 = f2 * f;
                        if (Math.abs(f3) < 1.0E-4f) {
                            f3 = 0.0f;
                        }
                        this.f2534zyhKqkFVOX.f2545ZsNJMlCixm[i] = f3;
                    } else {
                        this.f2534zyhKqkFVOX.f2545ZsNJMlCixm[i] = 0.0f;
                    }
                }
                return true;
            }
            for (int i2 = 0; i2 < 9; i2++) {
                float[] fArr = this.f2534zyhKqkFVOX.f2545ZsNJMlCixm;
                float f4 = fArr[i2] + (solverVariable.f2545ZsNJMlCixm[i2] * f);
                fArr[i2] = f4;
                if (Math.abs(f4) < 1.0E-4f) {
                    this.f2534zyhKqkFVOX.f2545ZsNJMlCixm[i2] = 0.0f;
                } else {
                    z = false;
                }
            }
            if (z) {
                PriorityGoalRow.this.m2352ZsNJMlCixm(this.f2534zyhKqkFVOX);
            }
            return false;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m2358oBRSAaY() {
            Arrays.fill(this.f2534zyhKqkFVOX.f2545ZsNJMlCixm, 0.0f);
        }
    }

    public PriorityGoalRow(Cache cache) {
        super(cache);
        this.f2530qkFVOXoBRSAaY = 128;
        this.f2528puWeUzyhK = new SolverVariable[128];
        this.f2527lCixm = new SolverVariable[128];
        this.f2526fZsNJMl = 0;
        this.f2529YbLdHgwGPDjtfZsN = new GoalVariableAccessor(this);
        this.f2525DjtfZs = cache;
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.f2526fZsNJMl = 0;
        this.f2454EcrQTnpuWeUzy = 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        return this.f2526fZsNJMl == 0;
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    public String toString() {
        String str = " goal -> (" + this.f2454EcrQTnpuWeUzy + ") : ";
        for (int i = 0; i < this.f2526fZsNJMl; i++) {
            this.f2529YbLdHgwGPDjtfZsN.m2354EcrQTnpuWeUzy(this.f2528puWeUzyhK[i]);
            str = str + this.f2529YbLdHgwGPDjtfZsN + " ";
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002e  */
    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public SolverVariable mo2287EcrQTnpuWeUzy(LinearSystem linearSystem, boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.f2526fZsNJMl; i2++) {
            SolverVariable solverVariable = this.f2528puWeUzyhK[i2];
            if (!zArr[solverVariable.f2540VOXoBRSAa]) {
                this.f2529YbLdHgwGPDjtfZsN.m2354EcrQTnpuWeUzy(solverVariable);
                if (i == -1) {
                    if (this.f2529YbLdHgwGPDjtfZsN.m2356ixm()) {
                        i = i2;
                    }
                } else if (this.f2529YbLdHgwGPDjtfZsN.m2355RSAaYb(this.f2528puWeUzyhK[i])) {
                    i = i2;
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f2528puWeUzyhK[i];
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m2351lCixm(SolverVariable solverVariable) {
        int i;
        int i2 = this.f2526fZsNJMl + 1;
        SolverVariable[] solverVariableArr = this.f2528puWeUzyhK;
        if (i2 > solverVariableArr.length) {
            SolverVariable[] solverVariableArr2 = (SolverVariable[]) Arrays.copyOf(solverVariableArr, solverVariableArr.length * 2);
            this.f2528puWeUzyhK = solverVariableArr2;
            this.f2527lCixm = (SolverVariable[]) Arrays.copyOf(solverVariableArr2, solverVariableArr2.length * 2);
        }
        SolverVariable[] solverVariableArr3 = this.f2528puWeUzyhK;
        int i3 = this.f2526fZsNJMl;
        solverVariableArr3[i3] = solverVariable;
        int i4 = i3 + 1;
        this.f2526fZsNJMl = i4;
        if (i4 > 1 && solverVariableArr3[i3].f2540VOXoBRSAa > solverVariable.f2540VOXoBRSAa) {
            int i5 = 0;
            while (true) {
                i = this.f2526fZsNJMl;
                if (i5 >= i) {
                    break;
                }
                this.f2527lCixm[i5] = this.f2528puWeUzyhK[i5];
                i5++;
            }
            Arrays.sort(this.f2527lCixm, 0, i, new Comparator<SolverVariable>() { // from class: androidx.constraintlayout.core.PriorityGoalRow.1
                @Override // java.util.Comparator
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
                public int compare(SolverVariable solverVariable2, SolverVariable solverVariable3) {
                    return solverVariable2.f2540VOXoBRSAa - solverVariable3.f2540VOXoBRSAa;
                }
            });
            for (int i6 = 0; i6 < this.f2526fZsNJMl; i6++) {
                this.f2528puWeUzyhK[i6] = this.f2527lCixm[i6];
            }
        }
        solverVariable.f2552hKqkFVOX = true;
        solverVariable.m2361RSAaYb(this);
    }

    @Override // androidx.constraintlayout.core.ArrayRow
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
    public void mo2294RSAaY(LinearSystem linearSystem, ArrayRow arrayRow, boolean z) {
        SolverVariable solverVariable = arrayRow.f2457zyhKqkFVOX;
        if (solverVariable == null) {
            return;
        }
        ArrayRow.ArrayRowVariables arrayRowVariables = arrayRow.f2459oBRSAaY;
        int iMo2282zyhKqkFVOX = arrayRowVariables.mo2282zyhKqkFVOX();
        for (int i = 0; i < iMo2282zyhKqkFVOX; i++) {
            SolverVariable solverVariableMo2286oBRSAaY = arrayRowVariables.mo2286oBRSAaY(i);
            float fMo2281puWeUzyhK = arrayRowVariables.mo2281puWeUzyhK(i);
            this.f2529YbLdHgwGPDjtfZsN.m2354EcrQTnpuWeUzy(solverVariableMo2286oBRSAaY);
            if (this.f2529YbLdHgwGPDjtfZsN.m2357zyhKqkFVOX(solverVariable, fMo2281puWeUzyhK)) {
                m2351lCixm(solverVariableMo2286oBRSAaY);
            }
            this.f2454EcrQTnpuWeUzy += arrayRow.f2454EcrQTnpuWeUzy * fMo2281puWeUzyhK;
        }
        m2352ZsNJMlCixm(solverVariable);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m2352ZsNJMlCixm(SolverVariable solverVariable) {
        int i = 0;
        while (i < this.f2526fZsNJMl) {
            if (this.f2528puWeUzyhK[i] == solverVariable) {
                while (true) {
                    int i2 = this.f2526fZsNJMl;
                    if (i >= i2 - 1) {
                        this.f2526fZsNJMl = i2 - 1;
                        solverVariable.f2552hKqkFVOX = false;
                        return;
                    } else {
                        SolverVariable[] solverVariableArr = this.f2528puWeUzyhK;
                        int i3 = i + 1;
                        solverVariableArr[i] = solverVariableArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow, androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo2301ixm(SolverVariable solverVariable) {
        this.f2529YbLdHgwGPDjtfZsN.m2354EcrQTnpuWeUzy(solverVariable);
        this.f2529YbLdHgwGPDjtfZsN.m2358oBRSAaY();
        solverVariable.f2545ZsNJMlCixm[solverVariable.f2550LdHgwGPDjtfZsNJM] = 1.0f;
        m2351lCixm(solverVariable);
    }
}
