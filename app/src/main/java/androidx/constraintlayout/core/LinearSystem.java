package androidx.constraintlayout.core;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class LinearSystem {

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static boolean f2464lCixm = true;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static int f2465sNJMlCixm = 1000;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static boolean f2466DjtfZsNJMl = true;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static boolean f2467ixm = true;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static long f2468EcrQTnpuWeUz = 0;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static Metrics f2469AaYbLdHgwGPDjtfZ = null;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static boolean f2470xm = false;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static boolean f2471OXoBRSAaYbL = false;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static long f2472hKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Row f2475RSAaYb;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Cache f2485zyhKq;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ArrayRow[] f2487qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public Row f2488zyhKqkFVOX;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f2483zyhKqkFVOX = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f2473EcrQTnpuWeUzy = 0;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public HashMap f2481ixm = null;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f2489oBRSAaY = 32;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f2486jtfZsNJMlC = 32;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f2482puWeUzyhK = false;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f2478lCixm = false;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean[] f2476fZsNJMl = new boolean[32];

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f2484YbLdHgwGPDjtfZsN = 1;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f2474DjtfZs = 0;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f2480qkFVOXoB = 32;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public SolverVariable[] f2479RSAaYbLdHgwGP = new SolverVariable[f2465sNJMlCixm];

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f2477EcrQTnpuWeU = 0;

    public interface Row {
        void clear();

        SolverVariable getKey();

        boolean isEmpty();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        SolverVariable mo2287EcrQTnpuWeUzy(LinearSystem linearSystem, boolean[] zArr);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo2301ixm(SolverVariable solverVariable);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo2304zyhKqkFVOX(Row row);
    }

    public class ValuesRow extends ArrayRow {
        public ValuesRow(Cache cache) {
            this.f2459oBRSAaY = new SolverVariableValues(this, cache);
        }
    }

    public LinearSystem() {
        this.f2487qkFVOXoBRSAaY = null;
        this.f2487qkFVOXoBRSAaY = new ArrayRow[32];
        m2336LdHgwGPDjtfZsNJM();
        Cache cache = new Cache();
        this.f2485zyhKq = cache;
        this.f2475RSAaYb = new PriorityGoalRow(cache);
        if (f2470xm) {
            this.f2488zyhKqkFVOX = new ValuesRow(cache);
        } else {
            this.f2488zyhKqkFVOX = new ArrayRow(cache);
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static Metrics m2317sNJMlCixm() {
        return f2469AaYbLdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static ArrayRow m2318DjtfZsNJMl(LinearSystem linearSystem, SolverVariable solverVariable, SolverVariable solverVariable2, float f) {
        return linearSystem.m2342OXoBRSAaYbL().m2290fZsNJMl(solverVariable, solverVariable2, f);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m2319EcrQTnpuWeUzy(ConstraintWidget constraintWidget, ConstraintWidget constraintWidget2, float f, int i) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.LEFT;
        SolverVariable solverVariableM2343zyhKqkFVOX = m2343zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type));
        ConstraintAnchor.Type type2 = ConstraintAnchor.Type.TOP;
        SolverVariable solverVariableM2343zyhKqkFVOX2 = m2343zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type2));
        ConstraintAnchor.Type type3 = ConstraintAnchor.Type.RIGHT;
        SolverVariable solverVariableM2343zyhKqkFVOX3 = m2343zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type3));
        ConstraintAnchor.Type type4 = ConstraintAnchor.Type.BOTTOM;
        SolverVariable solverVariableM2343zyhKqkFVOX4 = m2343zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type4));
        SolverVariable solverVariableM2343zyhKqkFVOX5 = m2343zyhKqkFVOX(constraintWidget2.mo2572EcrQTnpuWeU(type));
        SolverVariable solverVariableM2343zyhKqkFVOX6 = m2343zyhKqkFVOX(constraintWidget2.mo2572EcrQTnpuWeU(type2));
        SolverVariable solverVariableM2343zyhKqkFVOX7 = m2343zyhKqkFVOX(constraintWidget2.mo2572EcrQTnpuWeU(type3));
        SolverVariable solverVariableM2343zyhKqkFVOX8 = m2343zyhKqkFVOX(constraintWidget2.mo2572EcrQTnpuWeU(type4));
        ArrayRow arrayRowM2342OXoBRSAaYbL = m2342OXoBRSAaYbL();
        double d = f;
        double d2 = i;
        arrayRowM2342OXoBRSAaYbL.m2313zyhKqkFVOX(solverVariableM2343zyhKqkFVOX2, solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX6, solverVariableM2343zyhKqkFVOX8, (float) (Math.sin(d) * d2));
        m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
        ArrayRow arrayRowM2342OXoBRSAaYbL2 = m2342OXoBRSAaYbL();
        arrayRowM2342OXoBRSAaYbL2.m2313zyhKqkFVOX(solverVariableM2343zyhKqkFVOX, solverVariableM2343zyhKqkFVOX3, solverVariableM2343zyhKqkFVOX5, solverVariableM2343zyhKqkFVOX7, (float) (Math.cos(d) * d2));
        m2321RSAaYb(arrayRowM2342OXoBRSAaYbL2);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m2320DjtfZs(ArrayRow arrayRow) {
        int i;
        if (f2467ixm && arrayRow.f2458jtfZsNJMlC) {
            arrayRow.f2457zyhKqkFVOX.m2365YbLdHgwGPDjtfZsN(this, arrayRow.f2454EcrQTnpuWeUzy);
        } else {
            ArrayRow[] arrayRowArr = this.f2487qkFVOXoBRSAaY;
            int i2 = this.f2474DjtfZs;
            arrayRowArr[i2] = arrayRow;
            SolverVariable solverVariable = arrayRow.f2457zyhKqkFVOX;
            solverVariable.f2541RSAaY = i2;
            this.f2474DjtfZs = i2 + 1;
            solverVariable.m2364qkFVOXoB(this, arrayRow);
        }
        if (f2467ixm && this.f2483zyhKqkFVOX) {
            int i3 = 0;
            while (i3 < this.f2474DjtfZs) {
                if (this.f2487qkFVOXoBRSAaY[i3] == null) {
                    System.out.println("WTF");
                }
                ArrayRow arrayRow2 = this.f2487qkFVOXoBRSAaY[i3];
                if (arrayRow2 != null && arrayRow2.f2458jtfZsNJMlC) {
                    arrayRow2.f2457zyhKqkFVOX.m2365YbLdHgwGPDjtfZsN(this, arrayRow2.f2454EcrQTnpuWeUzy);
                    if (f2470xm) {
                        this.f2485zyhKq.f2463zyhKqkFVOX.mo2347EcrQTnpuWeUzy(arrayRow2);
                    } else {
                        this.f2485zyhKq.f2460EcrQTnpuWeUzy.mo2347EcrQTnpuWeUzy(arrayRow2);
                    }
                    this.f2487qkFVOXoBRSAaY[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.f2474DjtfZs;
                        if (i4 >= i) {
                            break;
                        }
                        ArrayRow[] arrayRowArr2 = this.f2487qkFVOXoBRSAaY;
                        int i6 = i4 - 1;
                        ArrayRow arrayRow3 = arrayRowArr2[i4];
                        arrayRowArr2[i6] = arrayRow3;
                        SolverVariable solverVariable2 = arrayRow3.f2457zyhKqkFVOX;
                        if (solverVariable2.f2541RSAaY == i4) {
                            solverVariable2.f2541RSAaY = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.f2487qkFVOXoBRSAaY[i5] = null;
                    }
                    this.f2474DjtfZs = i - 1;
                    i3--;
                }
                i3++;
            }
            this.f2483zyhKqkFVOX = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x009a  */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m2321RSAaYb(ArrayRow arrayRow) {
        SolverVariable solverVariableM2310xm;
        if (arrayRow == null) {
            return;
        }
        Metrics metrics = f2469AaYbLdHgwGPDjtfZ;
        if (metrics != null) {
            metrics.f2515jtfZsNJMlC++;
            if (arrayRow.f2458jtfZsNJMlC) {
                metrics.f2517qkFVOXoBRSAaY++;
            }
        }
        boolean z = true;
        if (this.f2474DjtfZs + 1 >= this.f2480qkFVOXoB || this.f2484YbLdHgwGPDjtfZsN + 1 >= this.f2486jtfZsNJMlC) {
            m2346hKqkFVOX();
        }
        boolean z2 = false;
        if (!arrayRow.f2458jtfZsNJMlC) {
            arrayRow.m2315jtfZsNJMlC(this);
            if (arrayRow.isEmpty()) {
                return;
            }
            arrayRow.m2312OXoBRSAaYbL();
            if (arrayRow.m2309jtfZsNJMlC(this)) {
                SolverVariable solverVariableM2323EcrQTnpuWeU = m2323EcrQTnpuWeU();
                arrayRow.f2457zyhKqkFVOX = solverVariableM2323EcrQTnpuWeU;
                int i = this.f2474DjtfZs;
                m2320DjtfZs(arrayRow);
                if (this.f2474DjtfZs == i + 1) {
                    this.f2488zyhKqkFVOX.mo2304zyhKqkFVOX(arrayRow);
                    m2326RSAaY(this.f2488zyhKqkFVOX, true);
                    if (solverVariableM2323EcrQTnpuWeU.f2541RSAaY == -1) {
                        if (arrayRow.f2457zyhKqkFVOX == solverVariableM2323EcrQTnpuWeU && (solverVariableM2310xm = arrayRow.m2310xm(solverVariableM2323EcrQTnpuWeU)) != null) {
                            Metrics metrics2 = f2469AaYbLdHgwGPDjtfZ;
                            if (metrics2 != null) {
                                metrics2.f2495fZsNJMl++;
                            }
                            arrayRow.m2308AaYbLdHgwGPDjtfZ(solverVariableM2310xm);
                        }
                        if (!arrayRow.f2458jtfZsNJMlC) {
                            arrayRow.f2457zyhKqkFVOX.m2364qkFVOXoB(this, arrayRow);
                        }
                        if (f2470xm) {
                            this.f2485zyhKq.f2463zyhKqkFVOX.mo2347EcrQTnpuWeUzy(arrayRow);
                        } else {
                            this.f2485zyhKq.f2460EcrQTnpuWeUzy.mo2347EcrQTnpuWeUzy(arrayRow);
                        }
                        this.f2474DjtfZs--;
                    }
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (!arrayRow.m2297DjtfZsNJMl()) {
                return;
            } else {
                z2 = z;
            }
        }
        if (z2) {
            return;
        }
        m2320DjtfZs(arrayRow);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m2322fZsNJMl(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow arrayRowM2342OXoBRSAaYbL = m2342OXoBRSAaYbL();
        SolverVariable solverVariableM2330ixm = m2330ixm();
        solverVariableM2330ixm.f2550LdHgwGPDjtfZsNJM = 0;
        arrayRowM2342OXoBRSAaYbL.m2291EcrQTnpuWeU(solverVariable, solverVariable2, solverVariableM2330ixm, i);
        if (i2 != 8) {
            m2329qkFVOXoB(arrayRowM2342OXoBRSAaYbL, (int) (arrayRowM2342OXoBRSAaYbL.f2459oBRSAaY.mo2278fZsNJMl(solverVariableM2330ixm) * (-1.0f)), i2);
        }
        m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public SolverVariable m2323EcrQTnpuWeU() {
        Metrics metrics = f2469AaYbLdHgwGPDjtfZ;
        if (metrics != null) {
            metrics.f2513zyhKq++;
        }
        if (this.f2484YbLdHgwGPDjtfZsN + 1 >= this.f2486jtfZsNJMlC) {
            m2346hKqkFVOX();
        }
        SolverVariable solverVariableM2334zyhKqkFVOX = m2334zyhKqkFVOX(SolverVariable.Type.SLACK, null);
        int i = this.f2473EcrQTnpuWeUzy + 1;
        this.f2473EcrQTnpuWeUzy = i;
        this.f2484YbLdHgwGPDjtfZsN++;
        solverVariableM2334zyhKqkFVOX.f2540VOXoBRSAa = i;
        this.f2485zyhKq.f2461RSAaYb[i] = solverVariableM2334zyhKqkFVOX;
        return solverVariableM2334zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m2324lCixm(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        ArrayRow arrayRowM2342OXoBRSAaYbL = m2342OXoBRSAaYbL();
        SolverVariable solverVariableM2330ixm = m2330ixm();
        solverVariableM2330ixm.f2550LdHgwGPDjtfZsNJM = 0;
        arrayRowM2342OXoBRSAaYbL.m2291EcrQTnpuWeU(solverVariable, solverVariable2, solverVariableM2330ixm, i);
        m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m2325VOXoBRSAa(Row row) {
        Metrics metrics = f2469AaYbLdHgwGPDjtfZ;
        if (metrics != null) {
            metrics.f2506ixm++;
            metrics.f2501lCixm = Math.max(metrics.f2501lCixm, this.f2484YbLdHgwGPDjtfZsN);
            Metrics metrics2 = f2469AaYbLdHgwGPDjtfZ;
            metrics2.f2516xm = Math.max(metrics2.f2516xm, this.f2474DjtfZs);
        }
        m2327lCixm(row);
        m2326RSAaY(row, false);
        m2337zyhKq();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final int m2326RSAaY(Row row, boolean z) {
        Metrics metrics = f2469AaYbLdHgwGPDjtfZ;
        if (metrics != null) {
            metrics.f2509puWeUzyhK++;
        }
        for (int i = 0; i < this.f2484YbLdHgwGPDjtfZsN; i++) {
            this.f2476fZsNJMl[i] = false;
        }
        boolean z2 = false;
        int i2 = 0;
        while (!z2) {
            Metrics metrics2 = f2469AaYbLdHgwGPDjtfZ;
            if (metrics2 != null) {
                metrics2.f2497lCixm++;
            }
            i2++;
            if (i2 < this.f2484YbLdHgwGPDjtfZsN * 2) {
                if (row.getKey() != null) {
                    this.f2476fZsNJMl[row.getKey().f2540VOXoBRSAa] = true;
                }
                SolverVariable solverVariableMo2287EcrQTnpuWeUzy = row.mo2287EcrQTnpuWeUzy(this, this.f2476fZsNJMl);
                if (solverVariableMo2287EcrQTnpuWeUzy != null) {
                    boolean[] zArr = this.f2476fZsNJMl;
                    int i3 = solverVariableMo2287EcrQTnpuWeUzy.f2540VOXoBRSAa;
                    if (!zArr[i3]) {
                        zArr[i3] = true;
                    }
                }
                if (solverVariableMo2287EcrQTnpuWeUzy != null) {
                    float f = Float.MAX_VALUE;
                    int i4 = -1;
                    for (int i5 = 0; i5 < this.f2474DjtfZs; i5++) {
                        ArrayRow arrayRow = this.f2487qkFVOXoBRSAaY[i5];
                        if (arrayRow.f2457zyhKqkFVOX.f2539EcrQTnpuWeU != SolverVariable.Type.UNRESTRICTED && !arrayRow.f2458jtfZsNJMlC && arrayRow.m2300ixm(solverVariableMo2287EcrQTnpuWeUzy)) {
                            float fMo2278fZsNJMl = arrayRow.f2459oBRSAaY.mo2278fZsNJMl(solverVariableMo2287EcrQTnpuWeUzy);
                            if (fMo2278fZsNJMl < 0.0f) {
                                float f2 = (-arrayRow.f2454EcrQTnpuWeUzy) / fMo2278fZsNJMl;
                                if (f2 < f) {
                                    i4 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    if (i4 > -1) {
                        ArrayRow arrayRow2 = this.f2487qkFVOXoBRSAaY[i4];
                        arrayRow2.f2457zyhKqkFVOX.f2541RSAaY = -1;
                        Metrics metrics3 = f2469AaYbLdHgwGPDjtfZ;
                        if (metrics3 != null) {
                            metrics3.f2495fZsNJMl++;
                        }
                        arrayRow2.m2308AaYbLdHgwGPDjtfZ(solverVariableMo2287EcrQTnpuWeUzy);
                        SolverVariable solverVariable = arrayRow2.f2457zyhKqkFVOX;
                        solverVariable.f2541RSAaY = i4;
                        solverVariable.m2364qkFVOXoB(this, arrayRow2);
                    }
                } else {
                    z2 = true;
                }
            }
            return i2;
        }
        return i2;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int m2327lCixm(Row row) {
        float f;
        long j;
        for (int i = 0; i < this.f2474DjtfZs; i++) {
            ArrayRow arrayRow = this.f2487qkFVOXoBRSAaY[i];
            if (arrayRow.f2457zyhKqkFVOX.f2539EcrQTnpuWeU != SolverVariable.Type.UNRESTRICTED) {
                float f2 = 0.0f;
                if (arrayRow.f2454EcrQTnpuWeUzy < 0.0f) {
                    boolean z = false;
                    int i2 = 0;
                    while (!z) {
                        Metrics metrics = f2469AaYbLdHgwGPDjtfZ;
                        long j2 = 1;
                        if (metrics != null) {
                            metrics.f2511YbLdHgwGPDjtfZsN++;
                        }
                        i2++;
                        float f3 = Float.MAX_VALUE;
                        int i3 = 0;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        while (true) {
                            if (i3 >= this.f2474DjtfZs) {
                                break;
                            }
                            ArrayRow arrayRow2 = this.f2487qkFVOXoBRSAaY[i3];
                            if (arrayRow2.f2457zyhKqkFVOX.f2539EcrQTnpuWeU == SolverVariable.Type.UNRESTRICTED || arrayRow2.f2458jtfZsNJMlC || arrayRow2.f2454EcrQTnpuWeUzy >= f2) {
                                f = f2;
                                j = j2;
                            } else if (f2464lCixm) {
                                int iMo2282zyhKqkFVOX = arrayRow2.f2459oBRSAaY.mo2282zyhKqkFVOX();
                                int i7 = 0;
                                while (i7 < iMo2282zyhKqkFVOX) {
                                    float f4 = f2;
                                    SolverVariable solverVariableMo2286oBRSAaY = arrayRow2.f2459oBRSAaY.mo2286oBRSAaY(i7);
                                    long j3 = j2;
                                    float fMo2278fZsNJMl = arrayRow2.f2459oBRSAaY.mo2278fZsNJMl(solverVariableMo2286oBRSAaY);
                                    if (fMo2278fZsNJMl > f4) {
                                        for (int i8 = 0; i8 < 9; i8++) {
                                            float f5 = solverVariableMo2286oBRSAaY.f2536lCixm[i8] / fMo2278fZsNJMl;
                                            if ((f5 < f3 && i8 == i6) || i8 > i6) {
                                                i6 = i8;
                                                i5 = solverVariableMo2286oBRSAaY.f2540VOXoBRSAa;
                                                i4 = i3;
                                                f3 = f5;
                                            }
                                        }
                                    }
                                    i7++;
                                    f2 = f4;
                                    j2 = j3;
                                }
                                f = f2;
                                j = j2;
                            } else {
                                f = f2;
                                j = j2;
                                for (int i9 = 1; i9 < this.f2484YbLdHgwGPDjtfZsN; i9++) {
                                    SolverVariable solverVariable = this.f2485zyhKq.f2461RSAaYb[i9];
                                    float fMo2278fZsNJMl2 = arrayRow2.f2459oBRSAaY.mo2278fZsNJMl(solverVariable);
                                    if (fMo2278fZsNJMl2 > f) {
                                        for (int i10 = 0; i10 < 9; i10++) {
                                            float f6 = solverVariable.f2536lCixm[i10] / fMo2278fZsNJMl2;
                                            if ((f6 < f3 && i10 == i6) || i10 > i6) {
                                                i6 = i10;
                                                f3 = f6;
                                                i4 = i3;
                                                i5 = i9;
                                            }
                                        }
                                    }
                                }
                            }
                            i3++;
                            f2 = f;
                            j2 = j;
                        }
                        float f7 = f2;
                        long j4 = j2;
                        if (i4 != -1) {
                            ArrayRow arrayRow3 = this.f2487qkFVOXoBRSAaY[i4];
                            arrayRow3.f2457zyhKqkFVOX.f2541RSAaY = -1;
                            Metrics metrics2 = f2469AaYbLdHgwGPDjtfZ;
                            if (metrics2 != null) {
                                metrics2.f2495fZsNJMl += j4;
                            }
                            arrayRow3.m2308AaYbLdHgwGPDjtfZ(this.f2485zyhKq.f2461RSAaYb[i5]);
                            SolverVariable solverVariable2 = arrayRow3.f2457zyhKqkFVOX;
                            solverVariable2.f2541RSAaY = i4;
                            solverVariable2.m2364qkFVOXoB(this, arrayRow3);
                        } else {
                            z = true;
                        }
                        if (i2 > this.f2484YbLdHgwGPDjtfZsN / 2) {
                            z = true;
                        }
                        f2 = f7;
                    }
                    return i2;
                }
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public SolverVariable m2328RSAaYbLdHgwGP(int i, String str) {
        Metrics metrics = f2469AaYbLdHgwGPDjtfZ;
        if (metrics != null) {
            metrics.f2492DjtfZs++;
        }
        if (this.f2484YbLdHgwGPDjtfZsN + 1 >= this.f2486jtfZsNJMlC) {
            m2346hKqkFVOX();
        }
        SolverVariable solverVariableM2334zyhKqkFVOX = m2334zyhKqkFVOX(SolverVariable.Type.ERROR, str);
        int i2 = this.f2473EcrQTnpuWeUzy + 1;
        this.f2473EcrQTnpuWeUzy = i2;
        this.f2484YbLdHgwGPDjtfZsN++;
        solverVariableM2334zyhKqkFVOX.f2540VOXoBRSAa = i2;
        solverVariableM2334zyhKqkFVOX.f2550LdHgwGPDjtfZsNJM = i;
        this.f2485zyhKq.f2461RSAaYb[i2] = solverVariableM2334zyhKqkFVOX;
        this.f2475RSAaYb.mo2301ixm(solverVariableM2334zyhKqkFVOX);
        return solverVariableM2334zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m2329qkFVOXoB(ArrayRow arrayRow, int i, int i2) {
        arrayRow.m2314oBRSAaY(m2328RSAaYbLdHgwGP(i2, null), i);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public SolverVariable m2330ixm() {
        Metrics metrics = f2469AaYbLdHgwGPDjtfZ;
        if (metrics != null) {
            metrics.f2505qkFVOXoB++;
        }
        if (this.f2484YbLdHgwGPDjtfZsN + 1 >= this.f2486jtfZsNJMlC) {
            m2346hKqkFVOX();
        }
        SolverVariable solverVariableM2334zyhKqkFVOX = m2334zyhKqkFVOX(SolverVariable.Type.SLACK, null);
        int i = this.f2473EcrQTnpuWeUzy + 1;
        this.f2473EcrQTnpuWeUzy = i;
        this.f2484YbLdHgwGPDjtfZsN++;
        solverVariableM2334zyhKqkFVOX.f2540VOXoBRSAa = i;
        this.f2485zyhKq.f2461RSAaYb[i] = solverVariableM2334zyhKqkFVOX;
        return solverVariableM2334zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m2331ixm(SolverVariable solverVariable, SolverVariable solverVariable2, int i, float f, SolverVariable solverVariable3, SolverVariable solverVariable4, int i2, int i3) {
        ArrayRow arrayRowM2342OXoBRSAaYbL = m2342OXoBRSAaYbL();
        arrayRowM2342OXoBRSAaYbL.m2303puWeUzyhK(solverVariable, solverVariable2, i, f, solverVariable3, solverVariable4, i2);
        if (i3 != 8) {
            arrayRowM2342OXoBRSAaYbL.m2289RSAaYb(this, i3);
        }
        m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m2332EcrQTnpuWeUz() {
        Metrics metrics = f2469AaYbLdHgwGPDjtfZ;
        if (metrics != null) {
            metrics.f2520oBRSAaY++;
        }
        if (this.f2475RSAaYb.isEmpty()) {
            m2337zyhKq();
            return;
        }
        if (!this.f2482puWeUzyhK && !this.f2478lCixm) {
            m2325VOXoBRSAa(this.f2475RSAaYb);
            return;
        }
        Metrics metrics2 = f2469AaYbLdHgwGPDjtfZ;
        if (metrics2 != null) {
            metrics2.f2519zyhKqkFVOX++;
        }
        for (int i = 0; i < this.f2474DjtfZs; i++) {
            if (!this.f2487qkFVOXoBRSAaY[i].f2458jtfZsNJMlC) {
                m2325VOXoBRSAa(this.f2475RSAaYb);
                return;
            }
        }
        Metrics metrics3 = f2469AaYbLdHgwGPDjtfZ;
        if (metrics3 != null) {
            metrics3.f2496EcrQTnpuWeU++;
        }
        m2337zyhKq();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m2333puWeUzyhK(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        ArrayRow arrayRowM2342OXoBRSAaYbL = m2342OXoBRSAaYbL();
        SolverVariable solverVariableM2330ixm = m2330ixm();
        solverVariableM2330ixm.f2550LdHgwGPDjtfZsNJM = 0;
        arrayRowM2342OXoBRSAaYbL.m2298RSAaYbLdHgwGP(solverVariable, solverVariable2, solverVariableM2330ixm, i);
        if (i2 != 8) {
            m2329qkFVOXoB(arrayRowM2342OXoBRSAaYbL, (int) (arrayRowM2342OXoBRSAaYbL.f2459oBRSAaY.mo2278fZsNJMl(solverVariableM2330ixm) * (-1.0f)), i2);
        }
        m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SolverVariable m2334zyhKqkFVOX(SolverVariable.Type type, String str) {
        SolverVariable solverVariable = (SolverVariable) this.f2485zyhKq.f2462ixm.mo2349zyhKqkFVOX();
        if (solverVariable == null) {
            solverVariable = new SolverVariable(type, str);
            solverVariable.m2360DjtfZs(type, str);
        } else {
            solverVariable.m2362fZsNJMl();
            solverVariable.m2360DjtfZs(type, str);
        }
        int i = this.f2477EcrQTnpuWeU;
        int i2 = f2465sNJMlCixm;
        if (i >= i2) {
            int i3 = i2 * 2;
            f2465sNJMlCixm = i3;
            this.f2479RSAaYbLdHgwGP = (SolverVariable[]) Arrays.copyOf(this.f2479RSAaYbLdHgwGP, i3);
        }
        SolverVariable[] solverVariableArr = this.f2479RSAaYbLdHgwGP;
        int i4 = this.f2477EcrQTnpuWeU;
        this.f2477EcrQTnpuWeU = i4 + 1;
        solverVariableArr[i4] = solverVariable;
        return solverVariable;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m2335YbLdHgwGPDjtfZsN(SolverVariable solverVariable, SolverVariable solverVariable2, SolverVariable solverVariable3, SolverVariable solverVariable4, float f, int i) {
        ArrayRow arrayRowM2342OXoBRSAaYbL = m2342OXoBRSAaYbL();
        arrayRowM2342OXoBRSAaYbL.m2305YbLdHgwGPDjtfZsN(solverVariable, solverVariable2, solverVariable3, solverVariable4, f);
        if (i != 8) {
            arrayRowM2342OXoBRSAaYbL.m2289RSAaYb(this, i);
        }
        m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m2336LdHgwGPDjtfZsNJM() {
        int i = 0;
        if (f2470xm) {
            while (i < this.f2474DjtfZs) {
                ArrayRow arrayRow = this.f2487qkFVOXoBRSAaY[i];
                if (arrayRow != null) {
                    this.f2485zyhKq.f2463zyhKqkFVOX.mo2347EcrQTnpuWeUzy(arrayRow);
                }
                this.f2487qkFVOXoBRSAaY[i] = null;
                i++;
            }
            return;
        }
        while (i < this.f2474DjtfZs) {
            ArrayRow arrayRow2 = this.f2487qkFVOXoBRSAaY[i];
            if (arrayRow2 != null) {
                this.f2485zyhKq.f2460EcrQTnpuWeUzy.mo2347EcrQTnpuWeUzy(arrayRow2);
            }
            this.f2487qkFVOXoBRSAaY[i] = null;
            i++;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m2337zyhKq() {
        for (int i = 0; i < this.f2474DjtfZs; i++) {
            ArrayRow arrayRow = this.f2487qkFVOXoBRSAaY[i];
            arrayRow.f2457zyhKqkFVOX.f2551jtfZsNJMlC = arrayRow.f2454EcrQTnpuWeUzy;
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int m2338AaYbLdHgwGPDjtfZ(Object obj) {
        SolverVariable solverVariableM2539lCixm = ((ConstraintAnchor) obj).m2539lCixm();
        if (solverVariableM2539lCixm != null) {
            return (int) (solverVariableM2539lCixm.f2551jtfZsNJMlC + 0.5f);
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m2339jtfZsNJMlC(SolverVariable solverVariable, int i) {
        if (f2466DjtfZsNJMl && solverVariable.f2541RSAaY == -1) {
            float f = i;
            solverVariable.m2365YbLdHgwGPDjtfZsN(this, f);
            for (int i2 = 0; i2 < this.f2473EcrQTnpuWeUzy + 1; i2++) {
                SolverVariable solverVariable2 = this.f2485zyhKq.f2461RSAaYb[i2];
                if (solverVariable2 != null && solverVariable2.f2546OXoBRSAa && solverVariable2.f2549YbLdHgw == solverVariable.f2540VOXoBRSAa) {
                    solverVariable2.m2365YbLdHgwGPDjtfZsN(this, solverVariable2.f2538OXoBRS + f);
                }
            }
            return;
        }
        int i3 = solverVariable.f2541RSAaY;
        if (i3 == -1) {
            ArrayRow arrayRowM2342OXoBRSAaYbL = m2342OXoBRSAaYbL();
            arrayRowM2342OXoBRSAaYbL.m2292lCixm(solverVariable, i);
            m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
            return;
        }
        ArrayRow arrayRow = this.f2487qkFVOXoBRSAaY[i3];
        if (arrayRow.f2458jtfZsNJMlC) {
            arrayRow.f2454EcrQTnpuWeUzy = i;
            return;
        }
        if (arrayRow.f2459oBRSAaY.mo2282zyhKqkFVOX() == 0) {
            arrayRow.f2458jtfZsNJMlC = true;
            arrayRow.f2454EcrQTnpuWeUzy = i;
        } else {
            ArrayRow arrayRowM2342OXoBRSAaYbL2 = m2342OXoBRSAaYbL();
            arrayRowM2342OXoBRSAaYbL2.m2299qkFVOXoB(solverVariable, i);
            m2321RSAaYb(arrayRowM2342OXoBRSAaYbL2);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public Cache m2340xm() {
        return this.f2485zyhKq;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m2341qkFVOXoBRSAaY(SolverVariable solverVariable, SolverVariable solverVariable2, int i, boolean z) {
        ArrayRow arrayRowM2342OXoBRSAaYbL = m2342OXoBRSAaYbL();
        SolverVariable solverVariableM2330ixm = m2330ixm();
        solverVariableM2330ixm.f2550LdHgwGPDjtfZsNJM = 0;
        arrayRowM2342OXoBRSAaYbL.m2298RSAaYbLdHgwGP(solverVariable, solverVariable2, solverVariableM2330ixm, i);
        m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public ArrayRow m2342OXoBRSAaYbL() {
        ArrayRow arrayRow;
        if (f2470xm) {
            arrayRow = (ArrayRow) this.f2485zyhKq.f2463zyhKqkFVOX.mo2349zyhKqkFVOX();
            if (arrayRow == null) {
                arrayRow = new ValuesRow(this.f2485zyhKq);
                f2468EcrQTnpuWeUz++;
            } else {
                arrayRow.m2316hKqkFVOX();
            }
        } else {
            arrayRow = (ArrayRow) this.f2485zyhKq.f2460EcrQTnpuWeUzy.mo2349zyhKqkFVOX();
            if (arrayRow == null) {
                arrayRow = new ArrayRow(this.f2485zyhKq);
                f2472hKqkFVOX++;
            } else {
                arrayRow.m2316hKqkFVOX();
            }
        }
        SolverVariable.m2359puWeUzyhK();
        return arrayRow;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public SolverVariable m2343zyhKqkFVOX(Object obj) {
        SolverVariable solverVariableM2539lCixm = null;
        if (obj == null) {
            return null;
        }
        if (this.f2484YbLdHgwGPDjtfZsN + 1 >= this.f2486jtfZsNJMlC) {
            m2346hKqkFVOX();
        }
        if (obj instanceof ConstraintAnchor) {
            ConstraintAnchor constraintAnchor = (ConstraintAnchor) obj;
            solverVariableM2539lCixm = constraintAnchor.m2539lCixm();
            if (solverVariableM2539lCixm == null) {
                constraintAnchor.m2541DjtfZsNJMl(this.f2485zyhKq);
                solverVariableM2539lCixm = constraintAnchor.m2539lCixm();
            }
            int i = solverVariableM2539lCixm.f2540VOXoBRSAa;
            if (i != -1 && i <= this.f2473EcrQTnpuWeUzy && this.f2485zyhKq.f2461RSAaYb[i] != null) {
                return solverVariableM2539lCixm;
            }
            if (i != -1) {
                solverVariableM2539lCixm.m2362fZsNJMl();
            }
            int i2 = this.f2473EcrQTnpuWeUzy + 1;
            this.f2473EcrQTnpuWeUzy = i2;
            this.f2484YbLdHgwGPDjtfZsN++;
            solverVariableM2539lCixm.f2540VOXoBRSAa = i2;
            solverVariableM2539lCixm.f2539EcrQTnpuWeU = SolverVariable.Type.UNRESTRICTED;
            this.f2485zyhKq.f2461RSAaYb[i2] = solverVariableM2539lCixm;
        }
        return solverVariableM2539lCixm;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ArrayRow m2344oBRSAaY(SolverVariable solverVariable, SolverVariable solverVariable2, int i, int i2) {
        if (f2466DjtfZsNJMl && i2 == 8 && solverVariable2.f2543zyhKqkFVO && solverVariable.f2541RSAaY == -1) {
            solverVariable.m2365YbLdHgwGPDjtfZsN(this, solverVariable2.f2551jtfZsNJMlC + i);
            return null;
        }
        ArrayRow arrayRowM2342OXoBRSAaYbL = m2342OXoBRSAaYbL();
        arrayRowM2342OXoBRSAaYbL.m2307zyhKq(solverVariable, solverVariable2, i);
        if (i2 != 8) {
            arrayRowM2342OXoBRSAaYbL.m2289RSAaYb(this, i2);
        }
        m2321RSAaYb(arrayRowM2342OXoBRSAaYbL);
        return arrayRowM2342OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m2345jtfZsNJMlC() {
        Cache cache;
        int i = 0;
        while (true) {
            cache = this.f2485zyhKq;
            SolverVariable[] solverVariableArr = cache.f2461RSAaYb;
            if (i >= solverVariableArr.length) {
                break;
            }
            SolverVariable solverVariable = solverVariableArr[i];
            if (solverVariable != null) {
                solverVariable.m2362fZsNJMl();
            }
            i++;
        }
        cache.f2462ixm.mo2348ixm(this.f2479RSAaYbLdHgwGP, this.f2477EcrQTnpuWeU);
        this.f2477EcrQTnpuWeU = 0;
        Arrays.fill(this.f2485zyhKq.f2461RSAaYb, (Object) null);
        HashMap map = this.f2481ixm;
        if (map != null) {
            map.clear();
        }
        this.f2473EcrQTnpuWeUzy = 0;
        this.f2475RSAaYb.clear();
        this.f2484YbLdHgwGPDjtfZsN = 1;
        for (int i2 = 0; i2 < this.f2474DjtfZs; i2++) {
            ArrayRow arrayRow = this.f2487qkFVOXoBRSAaY[i2];
            if (arrayRow != null) {
                arrayRow.f2456ixm = false;
            }
        }
        m2336LdHgwGPDjtfZsNJM();
        this.f2474DjtfZs = 0;
        if (f2470xm) {
            this.f2488zyhKqkFVOX = new ValuesRow(this.f2485zyhKq);
        } else {
            this.f2488zyhKqkFVOX = new ArrayRow(this.f2485zyhKq);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m2346hKqkFVOX() {
        int i = this.f2489oBRSAaY * 2;
        this.f2489oBRSAaY = i;
        this.f2487qkFVOXoBRSAaY = (ArrayRow[]) Arrays.copyOf(this.f2487qkFVOXoBRSAaY, i);
        Cache cache = this.f2485zyhKq;
        cache.f2461RSAaYb = (SolverVariable[]) Arrays.copyOf(cache.f2461RSAaYb, this.f2489oBRSAaY);
        int i2 = this.f2489oBRSAaY;
        this.f2476fZsNJMl = new boolean[i2];
        this.f2486jtfZsNJMlC = i2;
        this.f2480qkFVOXoB = i2;
        Metrics metrics = f2469AaYbLdHgwGPDjtfZ;
        if (metrics != null) {
            metrics.f2494RSAaYb++;
            metrics.f2504RSAaYbLdHgwGP = Math.max(metrics.f2504RSAaYbLdHgwGP, i2);
            Metrics metrics2 = f2469AaYbLdHgwGPDjtfZ;
            metrics2.f2522hKqkFVOX = metrics2.f2504RSAaYbLdHgwGP;
        }
    }
}
