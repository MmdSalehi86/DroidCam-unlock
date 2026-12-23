package androidx.constraintlayout.core;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class ArrayRow implements LinearSystem.Row {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ArrayRowVariables f2459oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public SolverVariable f2457zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float f2454EcrQTnpuWeUzy = 0.0f;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f2456ixm = false;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ArrayList f2455RSAaYb = new ArrayList();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f2458jtfZsNJMlC = false;

    public interface ArrayRowVariables {
        void clear();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        boolean mo2276EcrQTnpuWeUzy(SolverVariable solverVariable);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        void mo2277RSAaYb(SolverVariable solverVariable, float f);

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        float mo2278fZsNJMl(SolverVariable solverVariable);

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        float mo2279lCixm(SolverVariable solverVariable, boolean z);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        float mo2280ixm(ArrayRow arrayRow, boolean z);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        float mo2281puWeUzyhK(int i);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        int mo2282zyhKqkFVOX();

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        void mo2283YbLdHgwGPDjtfZsN(float f);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        void mo2284jtfZsNJMlC(SolverVariable solverVariable, float f, boolean z);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        void mo2285qkFVOXoBRSAaY();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        SolverVariable mo2286oBRSAaY(int i);
    }

    public ArrayRow() {
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public void clear() {
        this.f2459oBRSAaY.clear();
        this.f2457zyhKqkFVOX = null;
        this.f2454EcrQTnpuWeUzy = 0.0f;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public SolverVariable getKey() {
        return this.f2457zyhKqkFVOX;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    public boolean isEmpty() {
        return this.f2457zyhKqkFVOX == null && this.f2454EcrQTnpuWeUzy == 0.0f && this.f2459oBRSAaY.mo2282zyhKqkFVOX() == 0;
    }

    public String toString() {
        return m2302EcrQTnpuWeUz();
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public SolverVariable mo2287EcrQTnpuWeUzy(LinearSystem linearSystem, boolean[] zArr) {
        return m2296sNJMlCixm(zArr, null);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public ArrayRow m2288DjtfZs(float f, float f2, float f3, SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4) {
        this.f2454EcrQTnpuWeUzy = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable4, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, -1.0f);
            return this;
        }
        if (f == 0.0f) {
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -1.0f);
            return this;
        }
        if (f3 == 0.0f) {
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable4, -1.0f);
            return this;
        }
        float f4 = (f / f2) / (f3 / f2);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, 1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable4, f4);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, -f4);
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ArrayRow m2289RSAaYb(LinearSystem linearSystem, int i) {
        this.f2459oBRSAaY.mo2277RSAaYb(linearSystem.m2328RSAaYbLdHgwGP(i, "ep"), 1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(linearSystem.m2328RSAaYbLdHgwGP(i, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public ArrayRow m2290fZsNJMl(SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, -1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, f);
        return this;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public ArrayRow m2291EcrQTnpuWeU(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f2454EcrQTnpuWeUzy = i;
        }
        if (z) {
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, 1.0f);
            return this;
        }
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, -1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, 1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ArrayRow m2292lCixm(SolverVariable solverVariable, int i) {
        this.f2457zyhKqkFVOX = solverVariable;
        float f = i;
        solverVariable.f2551jtfZsNJMlC = f;
        this.f2454EcrQTnpuWeUzy = f;
        this.f2458jtfZsNJMlC = true;
        return this;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m2293VOXoBRSAa(LinearSystem linearSystem, SolverVariable solverVariable, boolean z) {
        if (solverVariable == null || !solverVariable.f2543zyhKqkFVO) {
            return;
        }
        this.f2454EcrQTnpuWeUzy += solverVariable.f2551jtfZsNJMlC * this.f2459oBRSAaY.mo2278fZsNJMl(solverVariable);
        this.f2459oBRSAaY.mo2279lCixm(solverVariable, z);
        if (z) {
            solverVariable.m2363lCixm(this);
        }
        if (LinearSystem.f2467ixm && this.f2459oBRSAaY.mo2282zyhKqkFVOX() == 0) {
            this.f2458jtfZsNJMlC = true;
            linearSystem.f2483zyhKqkFVOX = true;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void mo2294RSAaY(LinearSystem linearSystem, ArrayRow arrayRow, boolean z) {
        this.f2454EcrQTnpuWeUzy += arrayRow.f2454EcrQTnpuWeUzy * this.f2459oBRSAaY.mo2280ixm(arrayRow, z);
        if (z) {
            arrayRow.f2457zyhKqkFVOX.m2363lCixm(this);
        }
        if (LinearSystem.f2467ixm && this.f2457zyhKqkFVOX != null && this.f2459oBRSAaY.mo2282zyhKqkFVOX() == 0) {
            this.f2458jtfZsNJMlC = true;
            linearSystem.f2483zyhKqkFVOX = true;
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m2295lCixm(SolverVariable solverVariable, LinearSystem linearSystem) {
        return solverVariable.f2544eUzyhK <= 1;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final SolverVariable m2296sNJMlCixm(boolean[] zArr, SolverVariable solverVariable) {
        SolverVariable.Type type;
        int iMo2282zyhKqkFVOX = this.f2459oBRSAaY.mo2282zyhKqkFVOX();
        SolverVariable solverVariable2 = null;
        float f = 0.0f;
        for (int i = 0; i < iMo2282zyhKqkFVOX; i++) {
            float fMo2281puWeUzyhK = this.f2459oBRSAaY.mo2281puWeUzyhK(i);
            if (fMo2281puWeUzyhK < 0.0f) {
                SolverVariable solverVariableMo2286oBRSAaY = this.f2459oBRSAaY.mo2286oBRSAaY(i);
                if ((zArr == null || !zArr[solverVariableMo2286oBRSAaY.f2540VOXoBRSAa]) && solverVariableMo2286oBRSAaY != solverVariable && (((type = solverVariableMo2286oBRSAaY.f2539EcrQTnpuWeU) == SolverVariable.Type.SLACK || type == SolverVariable.Type.ERROR) && fMo2281puWeUzyhK < f)) {
                    f = fMo2281puWeUzyhK;
                    solverVariable2 = solverVariableMo2286oBRSAaY;
                }
            }
        }
        return solverVariable2;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m2297DjtfZsNJMl() {
        SolverVariable solverVariable = this.f2457zyhKqkFVOX;
        if (solverVariable != null) {
            return solverVariable.f2539EcrQTnpuWeU == SolverVariable.Type.UNRESTRICTED || this.f2454EcrQTnpuWeUzy >= 0.0f;
        }
        return false;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public ArrayRow m2298RSAaYbLdHgwGP(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f2454EcrQTnpuWeUzy = i;
        }
        if (z) {
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, -1.0f);
            return this;
        }
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, -1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, 1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public ArrayRow m2299qkFVOXoB(SolverVariable solverVariable, int i) {
        if (i < 0) {
            this.f2454EcrQTnpuWeUzy = i * (-1);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, 1.0f);
            return this;
        }
        this.f2454EcrQTnpuWeUzy = i;
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, -1.0f);
        return this;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m2300ixm(SolverVariable solverVariable) {
        return this.f2459oBRSAaY.mo2276EcrQTnpuWeUzy(solverVariable);
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void mo2301ixm(SolverVariable solverVariable) {
        int i = solverVariable.f2550LdHgwGPDjtfZsNJM;
        float f = 1.0f;
        if (i != 1) {
            if (i == 2) {
                f = 1000.0f;
            } else if (i == 3) {
                f = 1000000.0f;
            } else if (i == 4) {
                f = 1.0E9f;
            } else if (i == 5) {
                f = 1.0E12f;
            }
        }
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, f);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public String m2302EcrQTnpuWeUz() {
        boolean z;
        String str = (this.f2457zyhKqkFVOX == null ? "0" : "" + this.f2457zyhKqkFVOX) + " = ";
        if (this.f2454EcrQTnpuWeUzy != 0.0f) {
            str = str + this.f2454EcrQTnpuWeUzy;
            z = true;
        } else {
            z = false;
        }
        int iMo2282zyhKqkFVOX = this.f2459oBRSAaY.mo2282zyhKqkFVOX();
        for (int i = 0; i < iMo2282zyhKqkFVOX; i++) {
            SolverVariable solverVariableMo2286oBRSAaY = this.f2459oBRSAaY.mo2286oBRSAaY(i);
            if (solverVariableMo2286oBRSAaY != null) {
                float fMo2281puWeUzyhK = this.f2459oBRSAaY.mo2281puWeUzyhK(i);
                if (fMo2281puWeUzyhK != 0.0f) {
                    String string = solverVariableMo2286oBRSAaY.toString();
                    if (z) {
                        if (fMo2281puWeUzyhK > 0.0f) {
                            str = str + " + ";
                        } else {
                            str = str + " - ";
                            fMo2281puWeUzyhK *= -1.0f;
                        }
                    } else if (fMo2281puWeUzyhK < 0.0f) {
                        str = str + "- ";
                        fMo2281puWeUzyhK *= -1.0f;
                    }
                    str = fMo2281puWeUzyhK == 1.0f ? str + string : str + fMo2281puWeUzyhK + " " + string;
                    z = true;
                }
            }
        }
        if (z) {
            return str;
        }
        return str + "0.0";
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ArrayRow m2303puWeUzyhK(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2) {
        if (solverVariable2 == solverVariable3) {
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable4, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, -1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f2454EcrQTnpuWeUzy = (-i) + i2;
                return this;
            }
        } else {
            if (f <= 0.0f) {
                this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, -1.0f);
                this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, 1.0f);
                this.f2454EcrQTnpuWeUzy = i;
                return this;
            }
            if (f >= 1.0f) {
                this.f2459oBRSAaY.mo2277RSAaYb(solverVariable4, -1.0f);
                this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, 1.0f);
                this.f2454EcrQTnpuWeUzy = -i2;
                return this;
            }
            float f2 = 1.0f - f;
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, f2 * 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, f2 * (-1.0f));
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, (-1.0f) * f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f2454EcrQTnpuWeUzy = ((-i) * f2) + (i2 * f);
                return this;
            }
        }
        return this;
    }

    @Override // androidx.constraintlayout.core.LinearSystem.Row
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo2304zyhKqkFVOX(LinearSystem.Row row) {
        if (row instanceof ArrayRow) {
            ArrayRow arrayRow = (ArrayRow) row;
            this.f2457zyhKqkFVOX = null;
            this.f2459oBRSAaY.clear();
            for (int i = 0; i < arrayRow.f2459oBRSAaY.mo2282zyhKqkFVOX(); i++) {
                this.f2459oBRSAaY.mo2284jtfZsNJMlC(arrayRow.f2459oBRSAaY.mo2286oBRSAaY(i), arrayRow.f2459oBRSAaY.mo2281puWeUzyhK(i), true);
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ArrayRow m2305YbLdHgwGPDjtfZsN(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, -1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, 1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable4, -f);
        return this;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m2306LdHgwGPDjtfZsNJM(LinearSystem linearSystem, SolverVariable solverVariable, boolean z) {
        if (solverVariable == null || !solverVariable.f2546OXoBRSAa) {
            return;
        }
        float fMo2278fZsNJMl = this.f2459oBRSAaY.mo2278fZsNJMl(solverVariable);
        this.f2454EcrQTnpuWeUzy += solverVariable.f2538OXoBRS * fMo2278fZsNJMl;
        this.f2459oBRSAaY.mo2279lCixm(solverVariable, z);
        if (z) {
            solverVariable.m2363lCixm(this);
        }
        this.f2459oBRSAaY.mo2284jtfZsNJMlC(linearSystem.f2485zyhKq.f2461RSAaYb[solverVariable.f2549YbLdHgw], fMo2278fZsNJMl, z);
        if (LinearSystem.f2467ixm && this.f2459oBRSAaY.mo2282zyhKqkFVOX() == 0) {
            this.f2458jtfZsNJMlC = true;
            linearSystem.f2483zyhKqkFVOX = true;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public ArrayRow m2307zyhKq(SolverVariable solverVariable, SolverVariable solverVariable2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f2454EcrQTnpuWeUzy = i;
        }
        if (z) {
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, 1.0f);
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -1.0f);
            return this;
        }
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, -1.0f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, 1.0f);
        return this;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m2308AaYbLdHgwGPDjtfZ(SolverVariable solverVariable) {
        SolverVariable solverVariable2 = this.f2457zyhKqkFVOX;
        if (solverVariable2 != null) {
            this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -1.0f);
            this.f2457zyhKqkFVOX.f2541RSAaY = -1;
            this.f2457zyhKqkFVOX = null;
        }
        float fMo2279lCixm = this.f2459oBRSAaY.mo2279lCixm(solverVariable, true) * (-1.0f);
        this.f2457zyhKqkFVOX = solverVariable;
        if (fMo2279lCixm == 1.0f) {
            return;
        }
        this.f2454EcrQTnpuWeUzy /= fMo2279lCixm;
        this.f2459oBRSAaY.mo2283YbLdHgwGPDjtfZsN(fMo2279lCixm);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m2309jtfZsNJMlC(LinearSystem linearSystem) {
        boolean z;
        SolverVariable solverVariableM2311qkFVOXoBRSAaY = m2311qkFVOXoBRSAaY(linearSystem);
        if (solverVariableM2311qkFVOXoBRSAaY == null) {
            z = true;
        } else {
            m2308AaYbLdHgwGPDjtfZ(solverVariableM2311qkFVOXoBRSAaY);
            z = false;
        }
        if (this.f2459oBRSAaY.mo2282zyhKqkFVOX() == 0) {
            this.f2458jtfZsNJMlC = true;
        }
        return z;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public SolverVariable m2310xm(SolverVariable solverVariable) {
        return m2296sNJMlCixm(null, solverVariable);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public SolverVariable m2311qkFVOXoBRSAaY(LinearSystem linearSystem) {
        int iMo2282zyhKqkFVOX = this.f2459oBRSAaY.mo2282zyhKqkFVOX();
        SolverVariable solverVariable = null;
        float f = 0.0f;
        float f2 = 0.0f;
        boolean z = false;
        boolean z2 = false;
        SolverVariable solverVariable2 = null;
        for (int i = 0; i < iMo2282zyhKqkFVOX; i++) {
            float fMo2281puWeUzyhK = this.f2459oBRSAaY.mo2281puWeUzyhK(i);
            SolverVariable solverVariableMo2286oBRSAaY = this.f2459oBRSAaY.mo2286oBRSAaY(i);
            if (solverVariableMo2286oBRSAaY.f2539EcrQTnpuWeU == SolverVariable.Type.UNRESTRICTED) {
                if (solverVariable == null || f > fMo2281puWeUzyhK) {
                    boolean zM2295lCixm = m2295lCixm(solverVariableMo2286oBRSAaY, linearSystem);
                    z = zM2295lCixm;
                    f = fMo2281puWeUzyhK;
                    solverVariable = solverVariableMo2286oBRSAaY;
                } else if (!z && m2295lCixm(solverVariableMo2286oBRSAaY, linearSystem)) {
                    f = fMo2281puWeUzyhK;
                    solverVariable = solverVariableMo2286oBRSAaY;
                    z = true;
                }
            } else if (solverVariable == null && fMo2281puWeUzyhK < 0.0f) {
                if (solverVariable2 == null || f2 > fMo2281puWeUzyhK) {
                    boolean zM2295lCixm2 = m2295lCixm(solverVariableMo2286oBRSAaY, linearSystem);
                    z2 = zM2295lCixm2;
                    f2 = fMo2281puWeUzyhK;
                    solverVariable2 = solverVariableMo2286oBRSAaY;
                } else if (!z2 && m2295lCixm(solverVariableMo2286oBRSAaY, linearSystem)) {
                    f2 = fMo2281puWeUzyhK;
                    solverVariable2 = solverVariableMo2286oBRSAaY;
                    z2 = true;
                }
            }
        }
        return solverVariable != null ? solverVariable : solverVariable2;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m2312OXoBRSAaYbL() {
        float f = this.f2454EcrQTnpuWeUzy;
        if (f < 0.0f) {
            this.f2454EcrQTnpuWeUzy = f * (-1.0f);
            this.f2459oBRSAaY.mo2285qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ArrayRow m2313zyhKqkFVOX(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f) {
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable3, 0.5f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable4, 0.5f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, -0.5f);
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable2, -0.5f);
        this.f2454EcrQTnpuWeUzy = -f;
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ArrayRow m2314oBRSAaY(SolverVariable solverVariable, int i) {
        this.f2459oBRSAaY.mo2277RSAaYb(solverVariable, i);
        return this;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m2315jtfZsNJMlC(LinearSystem linearSystem) {
        if (linearSystem.f2487qkFVOXoBRSAaY.length == 0) {
            return;
        }
        boolean z = false;
        while (!z) {
            int iMo2282zyhKqkFVOX = this.f2459oBRSAaY.mo2282zyhKqkFVOX();
            for (int i = 0; i < iMo2282zyhKqkFVOX; i++) {
                SolverVariable solverVariableMo2286oBRSAaY = this.f2459oBRSAaY.mo2286oBRSAaY(i);
                if (solverVariableMo2286oBRSAaY.f2541RSAaY != -1 || solverVariableMo2286oBRSAaY.f2543zyhKqkFVO || solverVariableMo2286oBRSAaY.f2546OXoBRSAa) {
                    this.f2455RSAaYb.add(solverVariableMo2286oBRSAaY);
                }
            }
            int size = this.f2455RSAaYb.size();
            if (size > 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    SolverVariable solverVariable = (SolverVariable) this.f2455RSAaYb.get(i2);
                    if (solverVariable.f2543zyhKqkFVO) {
                        m2293VOXoBRSAa(linearSystem, solverVariable, true);
                    } else if (solverVariable.f2546OXoBRSAa) {
                        m2306LdHgwGPDjtfZsNJM(linearSystem, solverVariable, true);
                    } else {
                        mo2294RSAaY(linearSystem, linearSystem.f2487qkFVOXoBRSAaY[solverVariable.f2541RSAaY], true);
                    }
                }
                this.f2455RSAaYb.clear();
            } else {
                z = true;
            }
        }
        if (LinearSystem.f2467ixm && this.f2457zyhKqkFVOX != null && this.f2459oBRSAaY.mo2282zyhKqkFVOX() == 0) {
            this.f2458jtfZsNJMlC = true;
            linearSystem.f2483zyhKqkFVOX = true;
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m2316hKqkFVOX() {
        this.f2457zyhKqkFVOX = null;
        this.f2459oBRSAaY.clear();
        this.f2454EcrQTnpuWeUzy = 0.0f;
        this.f2458jtfZsNJMlC = false;
    }

    public ArrayRow(Cache cache) {
        this.f2459oBRSAaY = new ArrayLinkedVariables(this, cache);
    }
}
