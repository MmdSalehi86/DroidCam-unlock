package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.SolverVariable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Guideline extends ConstraintWidget {

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public boolean f3344sNJMlCixm;

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public float f3342qkFVOXoBRSAaY = -1.0f;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public int f3341RSAaYbLdHgwGPDjt = -1;

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public int f3343 = -1;

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public ConstraintAnchor f3338GPDjtfZsNJMl = this.f3212sNJMlCixm;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public int f3339sNJMl = 0;

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public int f3340NJMlC = 0;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.Guideline$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3345zyhKqkFVOX;

        static {
            int[] iArr = new int[ConstraintAnchor.Type.values().length];
            f3345zyhKqkFVOX = iArr;
            try {
                iArr[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3345zyhKqkFVOX[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3345zyhKqkFVOX[ConstraintAnchor.Type.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3345zyhKqkFVOX[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3345zyhKqkFVOX[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3345zyhKqkFVOX[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3345zyhKqkFVOX[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3345zyhKqkFVOX[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3345zyhKqkFVOX[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public Guideline() {
        this.f3250tfZsNJMlCixm.clear();
        this.f3250tfZsNJMlCixm.add(this.f3338GPDjtfZsNJMl);
        int length = this.f3189LdHgwGPDjtfZ.length;
        for (int i = 0; i < length; i++) {
            this.f3189LdHgwGPDjtfZ[i] = this.f3338GPDjtfZsNJMl;
        }
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public void m2752GPDjtfZsNJ(int i) {
        this.f3338GPDjtfZsNJMl.m2544ixm(i);
        this.f3344sNJMlCixm = true;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public boolean mo2516hKqkFVOXoB() {
        return this.f3344sNJMlCixm;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public ConstraintAnchor mo2572EcrQTnpuWeU(ConstraintAnchor.Type type) {
        int i = AnonymousClass1.f3345zyhKqkFVOX[type.ordinal()];
        if (i == 1 || i == 2) {
            if (this.f3339sNJMl == 1) {
                return this.f3338GPDjtfZsNJMl;
            }
            return null;
        }
        if ((i == 3 || i == 4) && this.f3339sNJMl == 0) {
            return this.f3338GPDjtfZsNJMl;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public int m2753xa7fb02d5() {
        return this.f3343;
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public float m2754fZsNJMlCixm() {
        return this.f3342qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public void m2755sNJMlCixm(int i) {
        if (this.f3339sNJMl == i) {
            return;
        }
        this.f3339sNJMl = i;
        this.f3250tfZsNJMlCixm.clear();
        if (this.f3339sNJMl == 1) {
            this.f3338GPDjtfZsNJMl = this.f3246VOXoBRSAaYb;
        } else {
            this.f3338GPDjtfZsNJMl = this.f3212sNJMlCixm;
        }
        this.f3250tfZsNJMlCixm.add(this.f3338GPDjtfZsNJMl);
        int length = this.f3189LdHgwGPDjtfZ.length;
        for (int i2 = 0; i2 < length; i2++) {
            this.f3189LdHgwGPDjtfZ[i2] = this.f3338GPDjtfZsNJMl;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo2520qkFVOXoB(ConstraintWidget constraintWidget, HashMap map) {
        super.mo2520qkFVOXoB(constraintWidget, map);
        Guideline guideline = (Guideline) constraintWidget;
        this.f3342qkFVOXoBRSAaY = guideline.f3342qkFVOXoBRSAaY;
        this.f3341RSAaYbLdHgwGPDjt = guideline.f3341RSAaYbLdHgwGPDjt;
        this.f3343 = guideline.f3343;
        m2755sNJMlCixm(guideline.f3339sNJMl);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥 */
    public void mo2621ZsNJMlCixm(LinearSystem linearSystem, boolean z) {
        if (m2608OXoBRSAa() == null) {
            return;
        }
        int iM2338AaYbLdHgwGPDjtfZ = linearSystem.m2338AaYbLdHgwGPDjtfZ(this.f3338GPDjtfZsNJMl);
        if (this.f3339sNJMl == 1) {
            m2620hKqkFVOXoB(iM2338AaYbLdHgwGPDjtfZ);
            m2575xb6ca75cb(0);
            m2625EcrQTnpuWeUzyhK(m2608OXoBRSAa().m2662hKqkFVOX());
            m2607xb182ba07(0);
            return;
        }
        m2620hKqkFVOXoB(0);
        m2575xb6ca75cb(iM2338AaYbLdHgwGPDjtfZ);
        m2607xb182ba07(m2608OXoBRSAa().m2606x6428a58a());
        m2625EcrQTnpuWeUzyhK(0);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public boolean mo2522puWeUzyhK() {
        return true;
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public void m2756Cixm(float f) {
        if (f > -1.0f) {
            this.f3342qkFVOXoBRSAaY = f;
            this.f3341RSAaYbLdHgwGPDjt = -1;
            this.f3343 = -1;
        }
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public void m2757fZsNJMlCixm(int i) {
        if (i > -1) {
            this.f3342qkFVOXoBRSAaY = -1.0f;
            this.f3341RSAaYbLdHgwGPDjt = -1;
            this.f3343 = i;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo2525qkFVOXoBRSAaY(LinearSystem linearSystem, boolean z) {
        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) m2608OXoBRSAa();
        if (constraintWidgetContainer == null) {
            return;
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU2 = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT);
        ConstraintWidget constraintWidget = this.f3172;
        boolean z2 = constraintWidget != null && constraintWidget.f3162vIEcrQTnpuWeU[0] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (this.f3339sNJMl == 0) {
            constraintAnchorMo2572EcrQTnpuWeU = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.TOP);
            constraintAnchorMo2572EcrQTnpuWeU2 = constraintWidgetContainer.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM);
            ConstraintWidget constraintWidget2 = this.f3172;
            z2 = constraintWidget2 != null && constraintWidget2.f3162vIEcrQTnpuWeU[1] == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        }
        if (this.f3344sNJMlCixm && this.f3338GPDjtfZsNJMl.m2549zyhKq()) {
            SolverVariable solverVariableM2343zyhKqkFVOX = linearSystem.m2343zyhKqkFVOX(this.f3338GPDjtfZsNJMl);
            linearSystem.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX, this.f3338GPDjtfZsNJMl.m2554oBRSAaY());
            if (this.f3341RSAaYbLdHgwGPDjt != -1) {
                if (z2) {
                    linearSystem.m2333puWeUzyhK(linearSystem.m2343zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU2), solverVariableM2343zyhKqkFVOX, 0, 5);
                }
            } else if (this.f3343 != -1 && z2) {
                SolverVariable solverVariableM2343zyhKqkFVOX2 = linearSystem.m2343zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU2);
                linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX, linearSystem.m2343zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU), 0, 5);
                linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX2, solverVariableM2343zyhKqkFVOX, 0, 5);
            }
            this.f3344sNJMlCixm = false;
            return;
        }
        if (this.f3341RSAaYbLdHgwGPDjt != -1) {
            SolverVariable solverVariableM2343zyhKqkFVOX3 = linearSystem.m2343zyhKqkFVOX(this.f3338GPDjtfZsNJMl);
            linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX3, linearSystem.m2343zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU), this.f3341RSAaYbLdHgwGPDjt, 8);
            if (z2) {
                linearSystem.m2333puWeUzyhK(linearSystem.m2343zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU2), solverVariableM2343zyhKqkFVOX3, 0, 5);
                return;
            }
            return;
        }
        if (this.f3343 == -1) {
            if (this.f3342qkFVOXoBRSAaY != -1.0f) {
                linearSystem.m2321RSAaYb(LinearSystem.m2318DjtfZsNJMl(linearSystem, linearSystem.m2343zyhKqkFVOX(this.f3338GPDjtfZsNJMl), linearSystem.m2343zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU2), this.f3342qkFVOXoBRSAaY));
                return;
            }
            return;
        }
        SolverVariable solverVariableM2343zyhKqkFVOX4 = linearSystem.m2343zyhKqkFVOX(this.f3338GPDjtfZsNJMl);
        SolverVariable solverVariableM2343zyhKqkFVOX5 = linearSystem.m2343zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU2);
        linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX5, -this.f3343, 8);
        if (z2) {
            linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX4, linearSystem.m2343zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU), 0, 5);
            linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX5, solverVariableM2343zyhKqkFVOX4, 0, 5);
        }
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public int m2758oBRSAaYbLdHgwGPDj() {
        return this.f3341RSAaYbLdHgwGPDjt;
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public void m2759hKqkFVOX(int i) {
        if (i > -1) {
            this.f3342qkFVOXoBRSAaY = -1.0f;
            this.f3341RSAaYbLdHgwGPDjt = i;
            this.f3343 = -1;
        }
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public ConstraintAnchor m2760VOXoBRSAa() {
        return this.f3338GPDjtfZsNJMl;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public boolean mo2528jtfZsNJMl() {
        return this.f3344sNJMlCixm;
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public int m2761ixm() {
        return this.f3339sNJMl;
    }
}
