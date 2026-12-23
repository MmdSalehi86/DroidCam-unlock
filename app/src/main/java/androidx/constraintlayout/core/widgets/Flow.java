package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class Flow extends VirtualLayout {

    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public ConstraintWidget[] f3303Cixm;

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public int f3298xb6ca75cb = -1;

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public int f3313bLdHgwGPDjt = -1;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public int f3302npuWeUzy = -1;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public int f3307ZsNJMlCixm = -1;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public int f3315VOXoBRSAa = -1;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public int f3319ixm = -1;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public float f3312oBRSAaYbLdHgwGPDj = 0.5f;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public float f3299xa7fb02d5 = 0.5f;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public float f3304fZsNJMlCixm = 0.5f;

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public float f3296GPDjtfZsNJ = 0.5f;

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public float f3314hKqkFVOX = 0.5f;

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public float f3309fZsNJMlCixm = 0.5f;

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public int f3308Cixm = 0;

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public int f3305sNJMlCixm = 0;

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public int f3306MlCixm = 2;

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public int f3295RSAaYbLdHg = 2;

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public int f3318ZsNJMlCi = 0;

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public int f3310vIEcr = -1;

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public int f3301gwGPDjtfZsNJ = 0;

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public ArrayList f3311Cixm = new ArrayList();

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public ConstraintWidget[] f3316qkFVOXoBRS = null;

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public ConstraintWidget[] f3317gwGPDjtfZ = null;

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    public int[] f3300EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public int f3297x6321fc81 = 0;

    public class WidgetsList {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public ConstraintAnchor f3322RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f3323fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f3325lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f3329puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f3330zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f3331YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public ConstraintAnchor f3333jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public ConstraintAnchor f3334qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f3336zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public ConstraintAnchor f3337oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ConstraintWidget f3320EcrQTnpuWeUzy = null;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f3328ixm = 0;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f3321DjtfZs = 0;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f3327qkFVOXoB = 0;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f3332zyhKq = 0;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f3326RSAaYbLdHgwGP = 0;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f3324EcrQTnpuWeU = 0;

        public WidgetsList(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2) {
            this.f3329puWeUzyhK = 0;
            this.f3325lCixm = 0;
            this.f3323fZsNJMl = 0;
            this.f3331YbLdHgwGPDjtfZsN = 0;
            this.f3336zyhKqkFVOX = 0;
            this.f3330zyhKqkFVOX = i;
            this.f3322RSAaYb = constraintAnchor;
            this.f3337oBRSAaY = constraintAnchor2;
            this.f3333jtfZsNJMlC = constraintAnchor3;
            this.f3334qkFVOXoBRSAaY = constraintAnchor4;
            this.f3329puWeUzyhK = Flow.this.m2779Cixm();
            this.f3325lCixm = Flow.this.m2777MlCixm();
            this.f3323fZsNJMl = Flow.this.m2776sNJMlCixm();
            this.f3331YbLdHgwGPDjtfZsN = Flow.this.m2780fZsNJMlCixm();
            this.f3336zyhKqkFVOX = i2;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m2743EcrQTnpuWeUzy(ConstraintWidget constraintWidget) {
            if (this.f3330zyhKqkFVOX == 0) {
                int iM2726Cixm = Flow.this.m2726Cixm(constraintWidget, this.f3336zyhKqkFVOX);
                if (constraintWidget.m2587RSAaY() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3324EcrQTnpuWeU++;
                    iM2726Cixm = 0;
                }
                this.f3321DjtfZs += iM2726Cixm + (constraintWidget.m2653Cixm() != 8 ? Flow.this.f3308Cixm : 0);
                int iM2723tfZsNJM = Flow.this.m2723tfZsNJM(constraintWidget, this.f3336zyhKqkFVOX);
                if (this.f3320EcrQTnpuWeUzy == null || this.f3328ixm < iM2723tfZsNJM) {
                    this.f3320EcrQTnpuWeUzy = constraintWidget;
                    this.f3328ixm = iM2723tfZsNJM;
                    this.f3327qkFVOXoB = iM2723tfZsNJM;
                }
            } else {
                int iM2726Cixm2 = Flow.this.m2726Cixm(constraintWidget, this.f3336zyhKqkFVOX);
                int iM2723tfZsNJM2 = Flow.this.m2723tfZsNJM(constraintWidget, this.f3336zyhKqkFVOX);
                if (constraintWidget.m2580zyhKq() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    this.f3324EcrQTnpuWeU++;
                    iM2723tfZsNJM2 = 0;
                }
                this.f3327qkFVOXoB += iM2723tfZsNJM2 + (constraintWidget.m2653Cixm() != 8 ? Flow.this.f3305sNJMlCixm : 0);
                if (this.f3320EcrQTnpuWeUzy == null || this.f3328ixm < iM2726Cixm2) {
                    this.f3320EcrQTnpuWeUzy = constraintWidget;
                    this.f3328ixm = iM2726Cixm2;
                    this.f3321DjtfZs = iM2726Cixm2;
                }
            }
            this.f3326RSAaYbLdHgwGP++;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m2744RSAaYb(boolean z, int i, boolean z2) {
            ConstraintWidget constraintWidget;
            int i2;
            char c;
            float f;
            float f2;
            int i3 = this.f3326RSAaYbLdHgwGP;
            for (int i4 = 0; i4 < i3 && this.f3332zyhKq + i4 < Flow.this.f3297x6321fc81; i4++) {
                ConstraintWidget constraintWidget2 = Flow.this.f3303Cixm[this.f3332zyhKq + i4];
                if (constraintWidget2 != null) {
                    constraintWidget2.m2563fZsNJMlCixm();
                }
            }
            if (i3 == 0 || this.f3320EcrQTnpuWeUzy == null) {
                return;
            }
            boolean z3 = z2 && i == 0;
            int i5 = -1;
            int i6 = -1;
            for (int i7 = 0; i7 < i3; i7++) {
                int i8 = z ? (i3 - 1) - i7 : i7;
                if (this.f3332zyhKq + i8 >= Flow.this.f3297x6321fc81) {
                    break;
                }
                if (Flow.this.f3303Cixm[this.f3332zyhKq + i8].m2653Cixm() == 0) {
                    if (i5 == -1) {
                        i5 = i7;
                    }
                    i6 = i7;
                }
            }
            ConstraintWidget constraintWidget3 = null;
            if (this.f3330zyhKqkFVOX != 0) {
                ConstraintWidget constraintWidget4 = this.f3320EcrQTnpuWeUzy;
                constraintWidget4.m2604zyhKq(Flow.this.f3298xb6ca75cb);
                int i9 = this.f3329puWeUzyhK;
                if (i > 0) {
                    i9 += Flow.this.f3308Cixm;
                }
                if (z) {
                    constraintWidget4.f3184zyhKq.m2547zyhKqkFVOX(this.f3333jtfZsNJMlC, i9);
                    if (z2) {
                        constraintWidget4.f3246VOXoBRSAaYb.m2547zyhKqkFVOX(this.f3322RSAaYb, this.f3323fZsNJMl);
                    }
                    if (i > 0) {
                        this.f3333jtfZsNJMlC.f3141RSAaYb.f3246VOXoBRSAaYb.m2547zyhKqkFVOX(constraintWidget4.f3184zyhKq, 0);
                    }
                } else {
                    constraintWidget4.f3246VOXoBRSAaYb.m2547zyhKqkFVOX(this.f3322RSAaYb, i9);
                    if (z2) {
                        constraintWidget4.f3184zyhKq.m2547zyhKqkFVOX(this.f3333jtfZsNJMlC, this.f3323fZsNJMl);
                    }
                    if (i > 0) {
                        this.f3322RSAaYb.f3141RSAaYb.f3184zyhKq.m2547zyhKqkFVOX(constraintWidget4.f3246VOXoBRSAaYb, 0);
                    }
                }
                int i10 = 0;
                while (i10 < i3 && this.f3332zyhKq + i10 < Flow.this.f3297x6321fc81) {
                    ConstraintWidget constraintWidget5 = Flow.this.f3303Cixm[this.f3332zyhKq + i10];
                    if (i10 == 0) {
                        constraintWidget5.m2629YbLdHgwGPDjtfZsN(constraintWidget5.f3212sNJMlCixm, this.f3337oBRSAaY, this.f3325lCixm);
                        int i11 = Flow.this.f3313bLdHgwGPDjt;
                        float f3 = Flow.this.f3299xa7fb02d5;
                        if (this.f3332zyhKq == 0 && Flow.this.f3307ZsNJMlCixm != -1) {
                            i11 = Flow.this.f3307ZsNJMlCixm;
                            f3 = Flow.this.f3296GPDjtfZsNJ;
                        } else if (z2 && Flow.this.f3319ixm != -1) {
                            i11 = Flow.this.f3319ixm;
                            f3 = Flow.this.f3309fZsNJMlCixm;
                        }
                        constraintWidget5.m2640sNJMlCixm(i11);
                        constraintWidget5.m2590NJMlC(f3);
                    }
                    if (i10 == i3 - 1) {
                        constraintWidget5.m2629YbLdHgwGPDjtfZsN(constraintWidget5.f3207YbLdHgwGPDjtfZsN, this.f3334qkFVOXoBRSAaY, this.f3331YbLdHgwGPDjtfZsN);
                    }
                    if (constraintWidget3 != null) {
                        constraintWidget5.f3212sNJMlCixm.m2547zyhKqkFVOX(constraintWidget3.f3207YbLdHgwGPDjtfZsN, Flow.this.f3305sNJMlCixm);
                        if (i10 == i5) {
                            constraintWidget5.f3212sNJMlCixm.m2540lCixm(this.f3325lCixm);
                        }
                        constraintWidget3.f3207YbLdHgwGPDjtfZsN.m2547zyhKqkFVOX(constraintWidget5.f3212sNJMlCixm, 0);
                        if (i10 == i6 + 1) {
                            constraintWidget3.f3207YbLdHgwGPDjtfZsN.m2540lCixm(this.f3331YbLdHgwGPDjtfZsN);
                        }
                    }
                    if (constraintWidget5 != constraintWidget4) {
                        if (z) {
                            int i12 = Flow.this.f3306MlCixm;
                            if (i12 == 0) {
                                constraintWidget5.f3184zyhKq.m2547zyhKqkFVOX(constraintWidget4.f3184zyhKq, 0);
                            } else if (i12 == 1) {
                                constraintWidget5.f3246VOXoBRSAaYb.m2547zyhKqkFVOX(constraintWidget4.f3246VOXoBRSAaYb, 0);
                            } else if (i12 == 2) {
                                constraintWidget5.f3246VOXoBRSAaYb.m2547zyhKqkFVOX(constraintWidget4.f3246VOXoBRSAaYb, 0);
                                constraintWidget5.f3184zyhKq.m2547zyhKqkFVOX(constraintWidget4.f3184zyhKq, 0);
                            }
                        } else {
                            int i13 = Flow.this.f3306MlCixm;
                            if (i13 == 0) {
                                constraintWidget5.f3246VOXoBRSAaYb.m2547zyhKqkFVOX(constraintWidget4.f3246VOXoBRSAaYb, 0);
                            } else if (i13 == 1) {
                                constraintWidget5.f3184zyhKq.m2547zyhKqkFVOX(constraintWidget4.f3184zyhKq, 0);
                            } else if (i13 == 2) {
                                if (z3) {
                                    constraintWidget5.f3246VOXoBRSAaYb.m2547zyhKqkFVOX(this.f3322RSAaYb, this.f3329puWeUzyhK);
                                    constraintWidget5.f3184zyhKq.m2547zyhKqkFVOX(this.f3333jtfZsNJMlC, this.f3323fZsNJMl);
                                } else {
                                    constraintWidget5.f3246VOXoBRSAaYb.m2547zyhKqkFVOX(constraintWidget4.f3246VOXoBRSAaYb, 0);
                                    constraintWidget5.f3184zyhKq.m2547zyhKqkFVOX(constraintWidget4.f3184zyhKq, 0);
                                }
                            }
                        }
                    }
                    i10++;
                    constraintWidget3 = constraintWidget5;
                }
                return;
            }
            ConstraintWidget constraintWidget6 = this.f3320EcrQTnpuWeUzy;
            constraintWidget6.m2640sNJMlCixm(Flow.this.f3313bLdHgwGPDjt);
            int i14 = this.f3325lCixm;
            if (i > 0) {
                i14 += Flow.this.f3305sNJMlCixm;
            }
            constraintWidget6.f3212sNJMlCixm.m2547zyhKqkFVOX(this.f3337oBRSAaY, i14);
            if (z2) {
                constraintWidget6.f3207YbLdHgwGPDjtfZsN.m2547zyhKqkFVOX(this.f3334qkFVOXoBRSAaY, this.f3331YbLdHgwGPDjtfZsN);
            }
            if (i > 0) {
                this.f3337oBRSAaY.f3141RSAaYb.f3207YbLdHgwGPDjtfZsN.m2547zyhKqkFVOX(constraintWidget6.f3212sNJMlCixm, 0);
            }
            if (Flow.this.f3295RSAaYbLdHg != 3 || constraintWidget6.m2585LdHgwGPDjtfZ()) {
                constraintWidget = constraintWidget6;
                break;
            }
            int i15 = 0;
            while (true) {
                if (i15 < i3) {
                    int i16 = z ? (i3 - 1) - i15 : i15;
                    if (this.f3332zyhKq + i16 < Flow.this.f3297x6321fc81) {
                        constraintWidget = Flow.this.f3303Cixm[this.f3332zyhKq + i16];
                        if (constraintWidget.m2585LdHgwGPDjtfZ()) {
                            break;
                        } else {
                            i15++;
                        }
                    }
                }
                constraintWidget = constraintWidget6;
                break;
            }
            int i17 = 0;
            while (i17 < i3) {
                int i18 = z ? (i3 - 1) - i17 : i17;
                if (this.f3332zyhKq + i18 >= Flow.this.f3297x6321fc81) {
                    return;
                }
                ConstraintWidget constraintWidget7 = Flow.this.f3303Cixm[this.f3332zyhKq + i18];
                if (i17 == 0) {
                    i2 = 1;
                    constraintWidget7.m2629YbLdHgwGPDjtfZsN(constraintWidget7.f3246VOXoBRSAaYb, this.f3322RSAaYb, this.f3329puWeUzyhK);
                } else {
                    i2 = 1;
                }
                if (i18 == 0) {
                    int i19 = Flow.this.f3298xb6ca75cb;
                    float f4 = Flow.this.f3312oBRSAaYbLdHgwGPDj;
                    if (z) {
                        f4 = 1.0f - f4;
                    }
                    if (this.f3332zyhKq == 0 && Flow.this.f3302npuWeUzy != -1) {
                        i19 = Flow.this.f3302npuWeUzy;
                        if (z) {
                            f2 = Flow.this.f3304fZsNJMlCixm;
                            f = 1.0f - f2;
                        } else {
                            f = Flow.this.f3304fZsNJMlCixm;
                        }
                        f4 = f;
                    } else if (z2 && Flow.this.f3315VOXoBRSAa != -1) {
                        i19 = Flow.this.f3315VOXoBRSAa;
                        if (z) {
                            f2 = Flow.this.f3314hKqkFVOX;
                            f = 1.0f - f2;
                        } else {
                            f = Flow.this.f3314hKqkFVOX;
                        }
                        f4 = f;
                    }
                    constraintWidget7.m2604zyhKq(i19);
                    constraintWidget7.m2661x9b5a29ab(f4);
                }
                if (i17 == i3 - 1) {
                    constraintWidget7.m2629YbLdHgwGPDjtfZsN(constraintWidget7.f3184zyhKq, this.f3333jtfZsNJMlC, this.f3323fZsNJMl);
                }
                if (constraintWidget3 != null) {
                    constraintWidget7.f3246VOXoBRSAaYb.m2547zyhKqkFVOX(constraintWidget3.f3184zyhKq, Flow.this.f3308Cixm);
                    if (i17 == i5) {
                        constraintWidget7.f3246VOXoBRSAaYb.m2540lCixm(this.f3329puWeUzyhK);
                    }
                    constraintWidget3.f3184zyhKq.m2547zyhKqkFVOX(constraintWidget7.f3246VOXoBRSAaYb, 0);
                    if (i17 == i6 + 1) {
                        constraintWidget3.f3184zyhKq.m2540lCixm(this.f3323fZsNJMl);
                    }
                }
                if (constraintWidget7 != constraintWidget6) {
                    c = 3;
                    if (Flow.this.f3295RSAaYbLdHg == 3 && constraintWidget.m2585LdHgwGPDjtfZ() && constraintWidget7 != constraintWidget && constraintWidget7.m2585LdHgwGPDjtfZ()) {
                        constraintWidget7.f3247Cixm.m2547zyhKqkFVOX(constraintWidget.f3247Cixm, 0);
                    } else {
                        int i20 = Flow.this.f3295RSAaYbLdHg;
                        if (i20 == 0) {
                            constraintWidget7.f3212sNJMlCixm.m2547zyhKqkFVOX(constraintWidget6.f3212sNJMlCixm, 0);
                        } else if (i20 == i2) {
                            constraintWidget7.f3207YbLdHgwGPDjtfZsN.m2547zyhKqkFVOX(constraintWidget6.f3207YbLdHgwGPDjtfZsN, 0);
                        } else if (z3) {
                            constraintWidget7.f3212sNJMlCixm.m2547zyhKqkFVOX(this.f3337oBRSAaY, this.f3325lCixm);
                            constraintWidget7.f3207YbLdHgwGPDjtfZsN.m2547zyhKqkFVOX(this.f3334qkFVOXoBRSAaY, this.f3331YbLdHgwGPDjtfZsN);
                        } else {
                            constraintWidget7.f3212sNJMlCixm.m2547zyhKqkFVOX(constraintWidget6.f3212sNJMlCixm, 0);
                            constraintWidget7.f3207YbLdHgwGPDjtfZsN.m2547zyhKqkFVOX(constraintWidget6.f3207YbLdHgwGPDjtfZsN, 0);
                        }
                    }
                } else {
                    c = 3;
                }
                i17++;
                constraintWidget3 = constraintWidget7;
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m2745fZsNJMl(int i, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, ConstraintAnchor constraintAnchor3, ConstraintAnchor constraintAnchor4, int i2, int i3, int i4, int i5, int i6) {
            this.f3330zyhKqkFVOX = i;
            this.f3322RSAaYb = constraintAnchor;
            this.f3337oBRSAaY = constraintAnchor2;
            this.f3333jtfZsNJMlC = constraintAnchor3;
            this.f3334qkFVOXoBRSAaY = constraintAnchor4;
            this.f3329puWeUzyhK = i2;
            this.f3325lCixm = i3;
            this.f3323fZsNJMl = i4;
            this.f3331YbLdHgwGPDjtfZsN = i5;
            this.f3336zyhKqkFVOX = i6;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m2746lCixm(int i) {
            this.f3332zyhKq = i;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m2747ixm() {
            this.f3328ixm = 0;
            this.f3320EcrQTnpuWeUzy = null;
            this.f3321DjtfZs = 0;
            this.f3327qkFVOXoB = 0;
            this.f3332zyhKq = 0;
            this.f3326RSAaYbLdHgwGP = 0;
            this.f3324EcrQTnpuWeU = 0;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m2748puWeUzyhK() {
            this.f3321DjtfZs = 0;
            this.f3327qkFVOXoB = 0;
            this.f3320EcrQTnpuWeUzy = null;
            this.f3328ixm = 0;
            int i = this.f3326RSAaYbLdHgwGP;
            for (int i2 = 0; i2 < i && this.f3332zyhKq + i2 < Flow.this.f3297x6321fc81; i2++) {
                ConstraintWidget constraintWidget = Flow.this.f3303Cixm[this.f3332zyhKq + i2];
                if (this.f3330zyhKqkFVOX == 0) {
                    int iM2606x6428a58a = constraintWidget.m2606x6428a58a();
                    int i3 = Flow.this.f3308Cixm;
                    if (constraintWidget.m2653Cixm() == 8) {
                        i3 = 0;
                    }
                    this.f3321DjtfZs += iM2606x6428a58a + i3;
                    int iM2723tfZsNJM = Flow.this.m2723tfZsNJM(constraintWidget, this.f3336zyhKqkFVOX);
                    if (this.f3320EcrQTnpuWeUzy == null || this.f3328ixm < iM2723tfZsNJM) {
                        this.f3320EcrQTnpuWeUzy = constraintWidget;
                        this.f3328ixm = iM2723tfZsNJM;
                        this.f3327qkFVOXoB = iM2723tfZsNJM;
                    }
                } else {
                    int iM2726Cixm = Flow.this.m2726Cixm(constraintWidget, this.f3336zyhKqkFVOX);
                    int iM2723tfZsNJM2 = Flow.this.m2723tfZsNJM(constraintWidget, this.f3336zyhKqkFVOX);
                    int i4 = Flow.this.f3305sNJMlCixm;
                    if (constraintWidget.m2653Cixm() == 8) {
                        i4 = 0;
                    }
                    this.f3327qkFVOXoB += iM2723tfZsNJM2 + i4;
                    if (this.f3320EcrQTnpuWeUzy == null || this.f3328ixm < iM2726Cixm) {
                        this.f3320EcrQTnpuWeUzy = constraintWidget;
                        this.f3328ixm = iM2726Cixm;
                        this.f3321DjtfZs = iM2726Cixm;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m2749jtfZsNJMlC() {
            return this.f3330zyhKqkFVOX == 0 ? this.f3321DjtfZs - Flow.this.f3308Cixm : this.f3321DjtfZs;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m2750qkFVOXoBRSAaY(int i) {
            int i2 = this.f3324EcrQTnpuWeU;
            if (i2 == 0) {
                return;
            }
            int i3 = this.f3326RSAaYbLdHgwGP;
            int i4 = i / i2;
            for (int i5 = 0; i5 < i3 && this.f3332zyhKq + i5 < Flow.this.f3297x6321fc81; i5++) {
                ConstraintWidget constraintWidget = Flow.this.f3303Cixm[this.f3332zyhKq + i5];
                if (this.f3330zyhKqkFVOX == 0) {
                    if (constraintWidget != null && constraintWidget.m2587RSAaY() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3238xm == 0) {
                        Flow.this.m2789ZsNJMlCi(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i4, constraintWidget.m2580zyhKq(), constraintWidget.m2662hKqkFVOX());
                    }
                } else if (constraintWidget != null && constraintWidget.m2580zyhKq() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && constraintWidget.f3202sNJMlCixm == 0) {
                    int i6 = i4;
                    Flow.this.m2789ZsNJMlCi(constraintWidget, constraintWidget.m2587RSAaY(), constraintWidget.m2606x6428a58a(), ConstraintWidget.DimensionBehaviour.FIXED, i6);
                    i4 = i6;
                }
            }
            m2748puWeUzyhK();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int m2751oBRSAaY() {
            return this.f3330zyhKqkFVOX == 1 ? this.f3327qkFVOXoB - Flow.this.f3305sNJMlCixm : this.f3327qkFVOXoB;
        }
    }

    /* JADX INFO: renamed from: ခø㽊T㽺n㲑Ì㼡pᨕu㮬Wᔛõ㲢eኇUḘÈ㔬É㲺ÚᎤzᐈûᐌy㯪Å㻞ÃᵒÄ㪶ïၻÝῐh, reason: contains not printable characters */
    public final void m2716TnpuWeUzyh(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        int i4;
        Flow flow;
        int i5;
        ConstraintAnchor constraintAnchor;
        int i6;
        Flow flow2 = this;
        if (i == 0) {
            return;
        }
        flow2.f3311Cixm.clear();
        int i7 = i3;
        WidgetsList widgetsList = flow2.new WidgetsList(i2, flow2.f3246VOXoBRSAaYb, flow2.f3212sNJMlCixm, flow2.f3184zyhKq, flow2.f3207YbLdHgwGPDjtfZsN, i7);
        flow2.f3311Cixm.add(widgetsList);
        if (i2 == 0) {
            i4 = 0;
            int i8 = 0;
            int i9 = 0;
            while (i9 < i) {
                ConstraintWidget constraintWidget = constraintWidgetArr[i9];
                int iM2726Cixm = flow2.m2726Cixm(constraintWidget, i7);
                if (constraintWidget.m2587RSAaY() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i10 = i4;
                boolean z = (i8 == i7 || (flow2.f3308Cixm + i8) + iM2726Cixm > i7) && widgetsList.f3320EcrQTnpuWeUzy != null;
                if (!z && i9 > 0 && (i6 = flow2.f3310vIEcr) > 0 && i9 % i6 == 0) {
                    z = true;
                }
                if (z) {
                    widgetsList = flow2.new WidgetsList(i2, flow2.f3246VOXoBRSAaYb, flow2.f3212sNJMlCixm, flow2.f3184zyhKq, flow2.f3207YbLdHgwGPDjtfZsN, i7);
                    widgetsList.m2746lCixm(i9);
                    flow2.f3311Cixm.add(widgetsList);
                } else {
                    if (i9 > 0) {
                        i8 += flow2.f3308Cixm + iM2726Cixm;
                    }
                    widgetsList.m2743EcrQTnpuWeUzy(constraintWidget);
                    i9++;
                    i4 = i10;
                }
                i8 = iM2726Cixm;
                widgetsList.m2743EcrQTnpuWeUzy(constraintWidget);
                i9++;
                i4 = i10;
            }
        } else {
            i4 = 0;
            int i11 = 0;
            int i12 = 0;
            while (i12 < i) {
                ConstraintWidget constraintWidget2 = constraintWidgetArr[i12];
                int iM2723tfZsNJM = flow2.m2723tfZsNJM(constraintWidget2, i7);
                if (constraintWidget2.m2580zyhKq() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                    i4++;
                }
                int i13 = i4;
                boolean z2 = (i11 == i7 || (flow2.f3305sNJMlCixm + i11) + iM2723tfZsNJM > i7) && widgetsList.f3320EcrQTnpuWeUzy != null;
                if (!z2 && i12 > 0 && (i5 = flow2.f3310vIEcr) > 0 && i12 % i5 == 0) {
                    z2 = true;
                }
                if (z2) {
                    widgetsList = flow2.new WidgetsList(i2, flow2.f3246VOXoBRSAaYb, flow2.f3212sNJMlCixm, flow2.f3184zyhKq, flow2.f3207YbLdHgwGPDjtfZsN, i7);
                    flow = flow2;
                    widgetsList.m2746lCixm(i12);
                    flow.f3311Cixm.add(widgetsList);
                } else {
                    flow = flow2;
                    if (i12 > 0) {
                        i11 += flow.f3305sNJMlCixm + iM2723tfZsNJM;
                    }
                    widgetsList.m2743EcrQTnpuWeUzy(constraintWidget2);
                    i12++;
                    i7 = i3;
                    i4 = i13;
                    flow2 = flow;
                }
                i11 = iM2723tfZsNJM;
                widgetsList.m2743EcrQTnpuWeUzy(constraintWidget2);
                i12++;
                i7 = i3;
                i4 = i13;
                flow2 = flow;
            }
        }
        Flow flow3 = flow2;
        int size = flow3.f3311Cixm.size();
        ConstraintAnchor constraintAnchor2 = flow3.f3246VOXoBRSAaYb;
        ConstraintAnchor constraintAnchor3 = flow3.f3212sNJMlCixm;
        ConstraintAnchor constraintAnchor4 = flow3.f3184zyhKq;
        ConstraintAnchor constraintAnchor5 = flow3.f3207YbLdHgwGPDjtfZsN;
        int iM2779Cixm = flow3.m2779Cixm();
        int iM2777MlCixm = flow3.m2777MlCixm();
        int iM2776sNJMlCixm = flow3.m2776sNJMlCixm();
        int iM2780fZsNJMlCixm = flow3.m2780fZsNJMlCixm();
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY = flow3.m2587RSAaY();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z3 = dimensionBehaviourM2587RSAaY == dimensionBehaviour || flow3.m2580zyhKq() == dimensionBehaviour;
        if (i4 > 0 && z3) {
            for (int i14 = 0; i14 < size; i14++) {
                WidgetsList widgetsList2 = (WidgetsList) flow3.f3311Cixm.get(i14);
                if (i2 == 0) {
                    widgetsList2.m2750qkFVOXoBRSAaY(i3 - widgetsList2.m2749jtfZsNJMlC());
                } else {
                    widgetsList2.m2750qkFVOXoBRSAaY(i3 - widgetsList2.m2751oBRSAaY());
                }
            }
        }
        ConstraintAnchor constraintAnchor6 = constraintAnchor2;
        int iM2780fZsNJMlCixm2 = iM2780fZsNJMlCixm;
        int i15 = 0;
        int iM2776sNJMlCixm2 = iM2776sNJMlCixm;
        int i16 = iM2777MlCixm;
        int i17 = iM2779Cixm;
        ConstraintAnchor constraintAnchor7 = constraintAnchor5;
        ConstraintAnchor constraintAnchor8 = constraintAnchor4;
        ConstraintAnchor constraintAnchor9 = constraintAnchor3;
        int i18 = 0;
        for (int i19 = 0; i19 < size; i19++) {
            WidgetsList widgetsList3 = (WidgetsList) flow3.f3311Cixm.get(i19);
            if (i2 == 0) {
                if (i19 < size - 1) {
                    constraintAnchor7 = ((WidgetsList) flow3.f3311Cixm.get(i19 + 1)).f3320EcrQTnpuWeUzy.f3212sNJMlCixm;
                    iM2780fZsNJMlCixm2 = 0;
                } else {
                    constraintAnchor7 = flow3.f3207YbLdHgwGPDjtfZsN;
                    iM2780fZsNJMlCixm2 = flow3.m2780fZsNJMlCixm();
                }
                ConstraintAnchor constraintAnchor10 = widgetsList3.f3320EcrQTnpuWeUzy.f3207YbLdHgwGPDjtfZsN;
                int i20 = i18;
                widgetsList3.m2745fZsNJMl(i2, constraintAnchor6, constraintAnchor9, constraintAnchor8, constraintAnchor7, i17, i16, iM2776sNJMlCixm2, iM2780fZsNJMlCixm2, i3);
                int iMax = Math.max(i15, widgetsList3.m2749jtfZsNJMlC());
                int iM2751oBRSAaY = widgetsList3.m2751oBRSAaY() + i20;
                if (i19 > 0) {
                    iM2751oBRSAaY += flow3.f3305sNJMlCixm;
                }
                i18 = iM2751oBRSAaY;
                i15 = iMax;
                constraintAnchor9 = constraintAnchor10;
                i16 = 0;
            } else {
                int i21 = i15;
                int i22 = i18;
                if (i19 < size - 1) {
                    constraintAnchor = ((WidgetsList) flow3.f3311Cixm.get(i19 + 1)).f3320EcrQTnpuWeUzy.f3246VOXoBRSAaYb;
                    iM2776sNJMlCixm2 = 0;
                } else {
                    constraintAnchor = flow3.f3184zyhKq;
                    iM2776sNJMlCixm2 = flow3.m2776sNJMlCixm();
                }
                constraintAnchor8 = constraintAnchor;
                ConstraintAnchor constraintAnchor11 = widgetsList3.f3320EcrQTnpuWeUzy.f3184zyhKq;
                widgetsList3.m2745fZsNJMl(i2, constraintAnchor6, constraintAnchor9, constraintAnchor8, constraintAnchor7, i17, i16, iM2776sNJMlCixm2, iM2780fZsNJMlCixm2, i3);
                int iM2749jtfZsNJMlC = widgetsList3.m2749jtfZsNJMlC() + i21;
                int iMax2 = Math.max(i22, widgetsList3.m2751oBRSAaY());
                if (i19 > 0) {
                    iM2749jtfZsNJMlC += flow3.f3308Cixm;
                }
                int i23 = iM2749jtfZsNJMlC;
                i18 = iMax2;
                i15 = i23;
                i17 = 0;
                constraintAnchor6 = constraintAnchor11;
            }
        }
        iArr[0] = i15;
        iArr[1] = i18;
    }

    /* JADX INFO: renamed from: ჷÄⷁïᙶÝ㡺hᖩôὄK㠵ÏᐜÂ㔸qᎧÍ㿇k㦒FᛛVᓒçᣜOᑴÕ㮜Ø㨁XᢓÞእöᲣÒᤑäញo㞋Bⰸíⵖü㻤ÎㅌÔዞýᕳR㸟S㯹A㑵Ñ, reason: contains not printable characters */
    public void m2717x2c73e2ee(int i) {
        this.f3313bLdHgwGPDjt = i;
    }

    /* JADX INFO: renamed from: ሥxṼmᄉËᶭëⵊᏣ㩊Ⱜ㽄㵌Ẃ㬞㾪ᧅ㑌㣋㷿㸭Ἴዕᄌ㛨㸝ℼ㚢㐎㝻ᱽ㞑ᴈし㙌㘠ᡍ, reason: contains not printable characters */
    public void m2718xm(int i) {
        this.f3298xb6ca75cb = i;
    }

    @Override // androidx.constraintlayout.core.widgets.VirtualLayout
    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public void mo2719RSAaYbLdHg(int i, int i2, int i3, int i4) {
        int i5;
        ConstraintWidget[] constraintWidgetArr;
        if (this.f3346RSAaYbLdHgwGPDjt > 0 && !m2781vIEcr()) {
            m2787qkFVOXoBRS(0, 0);
            m2782Cixm(false);
            return;
        }
        int iM2779Cixm = m2779Cixm();
        int iM2776sNJMlCixm = m2776sNJMlCixm();
        int iM2777MlCixm = m2777MlCixm();
        int iM2780fZsNJMlCixm = m2780fZsNJMlCixm();
        int[] iArr = new int[2];
        int i6 = (i2 - iM2779Cixm) - iM2776sNJMlCixm;
        int i7 = this.f3301gwGPDjtfZsNJ;
        if (i7 == 1) {
            i6 = (i4 - iM2777MlCixm) - iM2780fZsNJMlCixm;
        }
        int i8 = i6;
        if (i7 == 0) {
            if (this.f3298xb6ca75cb == -1) {
                this.f3298xb6ca75cb = 0;
            }
            if (this.f3313bLdHgwGPDjt == -1) {
                this.f3313bLdHgwGPDjt = 0;
            }
        } else {
            if (this.f3298xb6ca75cb == -1) {
                this.f3298xb6ca75cb = 0;
            }
            if (this.f3313bLdHgwGPDjt == -1) {
                this.f3313bLdHgwGPDjt = 0;
            }
        }
        ConstraintWidget[] constraintWidgetArr2 = this.f3347qkFVOXoBRSAaY;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i5 = this.f3346RSAaYbLdHgwGPDjt;
            if (i9 >= i5) {
                break;
            }
            if (this.f3347qkFVOXoBRSAaY[i9].m2653Cixm() == 8) {
                i10++;
            }
            i9++;
        }
        if (i10 > 0) {
            ConstraintWidget[] constraintWidgetArr3 = new ConstraintWidget[i5 - i10];
            int i11 = 0;
            i5 = 0;
            while (i11 < this.f3346RSAaYbLdHgwGPDjt) {
                ConstraintWidget constraintWidget = this.f3347qkFVOXoBRSAaY[i11];
                ConstraintWidget[] constraintWidgetArr4 = constraintWidgetArr3;
                if (constraintWidget.m2653Cixm() != 8) {
                    constraintWidgetArr4[i5] = constraintWidget;
                    i5++;
                }
                i11++;
                constraintWidgetArr3 = constraintWidgetArr4;
            }
            constraintWidgetArr = constraintWidgetArr3;
        } else {
            constraintWidgetArr = constraintWidgetArr2;
        }
        int i12 = i5;
        this.f3303Cixm = constraintWidgetArr;
        this.f3297x6321fc81 = i12;
        int i13 = this.f3318ZsNJMlCi;
        if (i13 == 0) {
            m2728oBRS(constraintWidgetArr, i12, this.f3301gwGPDjtfZsNJ, i8, iArr);
        } else if (i13 == 1) {
            m2716TnpuWeUzyh(constraintWidgetArr, i12, this.f3301gwGPDjtfZsNJ, i8, iArr);
        } else if (i13 == 2) {
            m2722oBRSAaYb(constraintWidgetArr, i12, this.f3301gwGPDjtfZsNJ, i8, iArr);
        }
        int iMin = iArr[0] + iM2779Cixm + iM2776sNJMlCixm;
        int iMin2 = iArr[1] + iM2777MlCixm + iM2780fZsNJMlCixm;
        if (i == 1073741824) {
            iMin = i2;
        } else if (i == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i2);
        } else if (i != 0) {
            iMin = 0;
        }
        if (i3 == 1073741824) {
            iMin2 = i4;
        } else if (i3 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i4);
        } else if (i3 != 0) {
            iMin2 = 0;
        }
        m2787qkFVOXoBRS(iMin, iMin2);
        m2607xb182ba07(iMin);
        m2625EcrQTnpuWeUzyhK(iMin2);
        m2782Cixm(this.f3346RSAaYbLdHgwGPDjt > 0);
    }

    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê, reason: contains not printable characters */
    public void m2720VOXoBRSAa(float f) {
        this.f3299xa7fb02d5 = f;
    }

    /* JADX INFO: renamed from: ᐑàᏐZ㩤è㢔ÙႪs㟗NÅJ㭜Àᦶð㚚MẊéᵄúᗸlᥖþ㤖ù, reason: contains not printable characters */
    public void m2721ZsNJMl(int i) {
        this.f3308Cixm = i;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ᔧÒẜäᇊo㰟B㮡íჁüⷘÎℬÔ㩒ýᕩR㧭S㴐AざÑ㛰aሓêḩãᎶæ㗲YῗÐᦙb㡤Ó, reason: contains not printable characters */
    public final void m2722oBRSAaYb(androidx.constraintlayout.core.widgets.ConstraintWidget[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.core.widgets.Flow.m2722oBRSAaYb(androidx.constraintlayout.core.widgets.ConstraintWidget[], int, int, int, int[]):void");
    }

    /* JADX INFO: renamed from: ᗛtἢâヤÛ㛌f㩴Á㠫àṫZ㟓è㛡ÙᚡsίNᎁJ㷝ÀဩðḂM㶟é, reason: contains not printable characters */
    public final int m2723tfZsNJM(ConstraintWidget constraintWidget, int i) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m2580zyhKq() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.f3202sNJMlCixm;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.f3248jtfZsNJMlC * i);
                if (i3 != constraintWidget.m2662hKqkFVOX()) {
                    constraintWidget.m2618qkFVOXoBRSAaY(true);
                    m2789ZsNJMlCi(constraintWidget, constraintWidget.m2587RSAaY(), constraintWidget.m2606x6428a58a(), ConstraintWidget.DimensionBehaviour.FIXED, i3);
                }
                return i3;
            }
            constraintWidget2 = constraintWidget;
            if (i2 == 1) {
                return constraintWidget2.m2662hKqkFVOX();
            }
            if (i2 == 3) {
                return (int) ((constraintWidget2.m2606x6428a58a() * constraintWidget2.f3198SAaYbLdH) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.m2662hKqkFVOX();
    }

    /* JADX INFO: renamed from: ᠮSႀA㒛Ñύa㘩ê㩼ãሊæფY㶈Ð㙵b㮀Ó㱬L㚠d㪫H㯚ìὔg㷣wᛤá㮍GⅬPヰDᔘjጆÇ㴚t㱽â㷎Û㗤fⰫÁ㶭à㥸ZᛳèᮜÙ㱶s㯄N, reason: contains not printable characters */
    public final void m2724x28790d1(boolean z) {
        ConstraintWidget constraintWidget;
        float f;
        int i;
        if (this.f3300EcrQTnpuWeUzy == null || this.f3317gwGPDjtfZ == null || this.f3316qkFVOXoBRS == null) {
            return;
        }
        for (int i2 = 0; i2 < this.f3297x6321fc81; i2++) {
            this.f3303Cixm[i2].m2563fZsNJMlCixm();
        }
        int[] iArr = this.f3300EcrQTnpuWeUzy;
        int i3 = iArr[0];
        int i4 = iArr[1];
        float f2 = this.f3312oBRSAaYbLdHgwGPDj;
        ConstraintWidget constraintWidget2 = null;
        int i5 = 0;
        while (i5 < i3) {
            if (z) {
                i = (i3 - i5) - 1;
                f = 1.0f - this.f3312oBRSAaYbLdHgwGPDj;
            } else {
                f = f2;
                i = i5;
            }
            ConstraintWidget constraintWidget3 = this.f3317gwGPDjtfZ[i];
            if (constraintWidget3 != null && constraintWidget3.m2653Cixm() != 8) {
                if (i5 == 0) {
                    constraintWidget3.m2629YbLdHgwGPDjtfZsN(constraintWidget3.f3246VOXoBRSAaYb, this.f3246VOXoBRSAaYb, m2779Cixm());
                    constraintWidget3.m2604zyhKq(this.f3298xb6ca75cb);
                    constraintWidget3.m2661x9b5a29ab(f);
                }
                if (i5 == i3 - 1) {
                    constraintWidget3.m2629YbLdHgwGPDjtfZsN(constraintWidget3.f3184zyhKq, this.f3184zyhKq, m2776sNJMlCixm());
                }
                if (i5 > 0 && constraintWidget2 != null) {
                    constraintWidget3.m2629YbLdHgwGPDjtfZsN(constraintWidget3.f3246VOXoBRSAaYb, constraintWidget2.f3184zyhKq, this.f3308Cixm);
                    constraintWidget2.m2629YbLdHgwGPDjtfZsN(constraintWidget2.f3184zyhKq, constraintWidget3.f3246VOXoBRSAaYb, 0);
                }
                constraintWidget2 = constraintWidget3;
            }
            i5++;
            f2 = f;
        }
        for (int i6 = 0; i6 < i4; i6++) {
            ConstraintWidget constraintWidget4 = this.f3316qkFVOXoBRS[i6];
            if (constraintWidget4 != null && constraintWidget4.m2653Cixm() != 8) {
                if (i6 == 0) {
                    constraintWidget4.m2629YbLdHgwGPDjtfZsN(constraintWidget4.f3212sNJMlCixm, this.f3212sNJMlCixm, m2777MlCixm());
                    constraintWidget4.m2640sNJMlCixm(this.f3313bLdHgwGPDjt);
                    constraintWidget4.m2590NJMlC(this.f3299xa7fb02d5);
                }
                if (i6 == i4 - 1) {
                    constraintWidget4.m2629YbLdHgwGPDjtfZsN(constraintWidget4.f3207YbLdHgwGPDjtfZsN, this.f3207YbLdHgwGPDjtfZsN, m2780fZsNJMlCixm());
                }
                if (i6 > 0 && constraintWidget2 != null) {
                    constraintWidget4.m2629YbLdHgwGPDjtfZsN(constraintWidget4.f3212sNJMlCixm, constraintWidget2.f3207YbLdHgwGPDjtfZsN, this.f3305sNJMlCixm);
                    constraintWidget2.m2629YbLdHgwGPDjtfZsN(constraintWidget2.f3207YbLdHgwGPDjtfZsN, constraintWidget4.f3212sNJMlCixm, 0);
                }
                constraintWidget2 = constraintWidget4;
            }
        }
        for (int i7 = 0; i7 < i3; i7++) {
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = (i8 * i3) + i7;
                if (this.f3301gwGPDjtfZsNJ == 1) {
                    i9 = (i7 * i4) + i8;
                }
                ConstraintWidget[] constraintWidgetArr = this.f3303Cixm;
                if (i9 < constraintWidgetArr.length && (constraintWidget = constraintWidgetArr[i9]) != null && constraintWidget.m2653Cixm() != 8) {
                    ConstraintWidget constraintWidget5 = this.f3317gwGPDjtfZ[i7];
                    ConstraintWidget constraintWidget6 = this.f3316qkFVOXoBRS[i8];
                    if (constraintWidget != constraintWidget5) {
                        constraintWidget.m2629YbLdHgwGPDjtfZsN(constraintWidget.f3246VOXoBRSAaYb, constraintWidget5.f3246VOXoBRSAaYb, 0);
                        constraintWidget.m2629YbLdHgwGPDjtfZsN(constraintWidget.f3184zyhKq, constraintWidget5.f3184zyhKq, 0);
                    }
                    if (constraintWidget != constraintWidget6) {
                        constraintWidget.m2629YbLdHgwGPDjtfZsN(constraintWidget.f3212sNJMlCixm, constraintWidget6.f3212sNJMlCixm, 0);
                        constraintWidget.m2629YbLdHgwGPDjtfZsN(constraintWidget.f3207YbLdHgwGPDjtfZsN, constraintWidget6.f3207YbLdHgwGPDjtfZsN, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᳪQ㼿ø㬌TሎnἔÌ㥱pፌuⲾWKõヽeᙐUᵬÈᦟÉⵋÚᴙz㰫ûᔥyᑥÅጜÃ㼼ÄⳙïᘹÝᘦhめô㓱KᓟÏ, reason: contains not printable characters */
    public void m2725QTnpuWeUzyhK(int i) {
        this.f3306MlCixm = i;
    }

    /* JADX INFO: renamed from: ᵻþᦢùⴂòᘏÿ〣C㥾µᨤñ㙰åṌi㒖xㆇm㲁Ëㄼëὐ, reason: contains not printable characters */
    public final int m2726Cixm(ConstraintWidget constraintWidget, int i) {
        ConstraintWidget constraintWidget2;
        if (constraintWidget == null) {
            return 0;
        }
        if (constraintWidget.m2587RSAaY() == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
            int i2 = constraintWidget.f3238xm;
            if (i2 == 0) {
                return 0;
            }
            if (i2 == 2) {
                int i3 = (int) (constraintWidget.f3186VOXoBRSAa * i);
                if (i3 != constraintWidget.m2606x6428a58a()) {
                    constraintWidget.m2618qkFVOXoBRSAaY(true);
                    m2789ZsNJMlCi(constraintWidget, ConstraintWidget.DimensionBehaviour.FIXED, i3, constraintWidget.m2580zyhKq(), constraintWidget.m2662hKqkFVOX());
                }
                return i3;
            }
            constraintWidget2 = constraintWidget;
            if (i2 == 1) {
                return constraintWidget2.m2606x6428a58a();
            }
            if (i2 == 3) {
                return (int) ((constraintWidget2.m2662hKqkFVOX() * constraintWidget2.f3198SAaYbLdH) + 0.5f);
            }
        } else {
            constraintWidget2 = constraintWidget;
        }
        return constraintWidget2.m2606x6428a58a();
    }

    /* JADX INFO: renamed from: ửH㜛ì㞬gᵹw㗧áヷGᮚP㚴DᎭj㥟Çῲtῢâ㨖Û㚙f㮋Á㫾à㛠ZᅤèㄷÙ㶮s㷐N㠩J㨇À㩷ð㯍M㓪é, reason: contains not printable characters */
    public void m2727HgwGPDjtfZsNJM(int i) {
        this.f3307ZsNJMlCixm = i;
    }

    @Override // androidx.constraintlayout.core.widgets.HelperWidget, androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo2520qkFVOXoB(ConstraintWidget constraintWidget, HashMap map) {
        super.mo2520qkFVOXoB(constraintWidget, map);
        Flow flow = (Flow) constraintWidget;
        this.f3298xb6ca75cb = flow.f3298xb6ca75cb;
        this.f3313bLdHgwGPDjt = flow.f3313bLdHgwGPDjt;
        this.f3302npuWeUzy = flow.f3302npuWeUzy;
        this.f3307ZsNJMlCixm = flow.f3307ZsNJMlCixm;
        this.f3315VOXoBRSAa = flow.f3315VOXoBRSAa;
        this.f3319ixm = flow.f3319ixm;
        this.f3312oBRSAaYbLdHgwGPDj = flow.f3312oBRSAaYbLdHgwGPDj;
        this.f3299xa7fb02d5 = flow.f3299xa7fb02d5;
        this.f3304fZsNJMlCixm = flow.f3304fZsNJMlCixm;
        this.f3296GPDjtfZsNJ = flow.f3296GPDjtfZsNJ;
        this.f3314hKqkFVOX = flow.f3314hKqkFVOX;
        this.f3309fZsNJMlCixm = flow.f3309fZsNJMlCixm;
        this.f3308Cixm = flow.f3308Cixm;
        this.f3305sNJMlCixm = flow.f3305sNJMlCixm;
        this.f3306MlCixm = flow.f3306MlCixm;
        this.f3295RSAaYbLdHg = flow.f3295RSAaYbLdHg;
        this.f3318ZsNJMlCi = flow.f3318ZsNJMlCi;
        this.f3310vIEcr = flow.f3310vIEcr;
        this.f3301gwGPDjtfZsNJ = flow.f3301gwGPDjtfZsNJ;
    }

    /* JADX INFO: renamed from: ㄒö㩄Ò㱯ä㠁oᠶBᘠíᒕüጋÎ㵾ÔቦýᗅRㆼS, reason: contains not printable characters */
    public final void m2728oBRS(ConstraintWidget[] constraintWidgetArr, int i, int i2, int i3, int[] iArr) {
        WidgetsList widgetsList;
        if (i == 0) {
            return;
        }
        if (this.f3311Cixm.size() == 0) {
            widgetsList = new WidgetsList(i2, this.f3246VOXoBRSAaYb, this.f3212sNJMlCixm, this.f3184zyhKq, this.f3207YbLdHgwGPDjtfZsN, i3);
            this.f3311Cixm.add(widgetsList);
        } else {
            WidgetsList widgetsList2 = (WidgetsList) this.f3311Cixm.get(0);
            widgetsList2.m2747ixm();
            widgetsList2.m2745fZsNJMl(i2, this.f3246VOXoBRSAaYb, this.f3212sNJMlCixm, this.f3184zyhKq, this.f3207YbLdHgwGPDjtfZsN, m2779Cixm(), m2777MlCixm(), m2776sNJMlCixm(), m2780fZsNJMlCixm(), i3);
            widgetsList = widgetsList2;
        }
        for (int i4 = 0; i4 < i; i4++) {
            widgetsList.m2743EcrQTnpuWeUzy(constraintWidgetArr[i4]);
        }
        iArr[0] = widgetsList.m2749jtfZsNJMlC();
        iArr[1] = widgetsList.m2751oBRSAaY();
    }

    /* JADX INFO: renamed from: 㖬áᦜGệPㅁDዮjᎲÇẩt㳦â㞔Û㠲fẦÁ㶫àᮊZṲèᯛÙㆃs㧟NᑭJᄑÀᗢð, reason: contains not printable characters */
    public void m2729GPDjtfZsNJ(float f) {
        this.f3314hKqkFVOX = f;
    }

    /* JADX INFO: renamed from: 㗉Õ㡷ØᲸX㓟Þ㣰ö㾷Òㅛä㦄o㑊B㼰íᴼüᓀÎၷÔ㣨ý, reason: contains not printable characters */
    public void m2730XoB(int i) {
        this.f3301gwGPDjtfZsNJ = i;
    }

    /* JADX INFO: renamed from: 㚒pⶴuᇙWᮌõἁeⰅU㫯È㘳ÉⴕÚᚘzᓘû㙆y㨪Å㖫Ã㳳ÄᣚïᓧÝ㖥h㸕ôᐺK㶜Ï㒂Âᔢq㱝Í㯟kᚋFㆆV, reason: contains not printable characters */
    public void m2731puWeUzyhKqkFV(int i) {
        this.f3305sNJMlCixm = i;
    }

    /* JADX INFO: renamed from: 㛁ñỰåᧉi㵹xⰆmⶕËᦝëᕀᮞ㡭㳗ᨳ㪆ႠⰪ㮦㟱Ⳍㅅ, reason: contains not printable characters */
    public void m2732ixm(float f) {
        this.f3312oBRSAaYbLdHgwGPDj = f;
    }

    /* JADX INFO: renamed from: 㟪îឈQᣟøጠTᵙnヶÌ㨫p㧈u㞅W㦸õ㮳eထU㵏ÈⶲÉᾃÚᛄz㲃û㒼yᭈÅ㚿Ã㺦Ä㡱ïㆬÝ㬳h㑐ôὋK㷭ÏⱰÂ㨟qᶬÍⰶk㨙FᥡVዽç, reason: contains not printable characters */
    public void m2733xd714511d(int i) {
        this.f3310vIEcr = i;
    }

    /* JADX INFO: renamed from: 㠧mᶑË㓄ëᐩ㦦㐏㱸ᄽ㛻ᨡỞ㑿㴟ᄦ㰗ᅝ㡴ᄙ㘝ⳝ㼷㿂㱖ヺᙧ㫞㽤ⁱ㠮ⴝᩔ㔃, reason: contains not printable characters */
    public void m2734m(int i) {
        this.f3318ZsNJMlCi = i;
    }

    /* JADX INFO: renamed from: 㢅nᵴÌ㽱p㥀uⳘW㥕õᴣe㹕UᾮÈḷÉℍÚ㭰z㨔û㝅yℹÅ, reason: contains not printable characters */
    public void m2735npuWeUzy(int i) {
        this.f3302npuWeUzy = i;
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo2525qkFVOXoBRSAaY(LinearSystem linearSystem, boolean z) {
        super.mo2525qkFVOXoBRSAaY(linearSystem, z);
        boolean z2 = m2608OXoBRSAa() != null && ((ConstraintWidgetContainer) m2608OXoBRSAa()).m2689oBRSAaYbLdHgw();
        int i = this.f3318ZsNJMlCi;
        if (i != 0) {
            if (i == 1) {
                int size = this.f3311Cixm.size();
                int i2 = 0;
                while (i2 < size) {
                    ((WidgetsList) this.f3311Cixm.get(i2)).m2744RSAaYb(z2, i2, i2 == size + (-1));
                    i2++;
                }
            } else if (i == 2) {
                m2724x28790d1(z2);
            }
        } else if (this.f3311Cixm.size() > 0) {
            ((WidgetsList) this.f3311Cixm.get(0)).m2744RSAaYb(z2, 0, true);
        }
        m2782Cixm(false);
    }

    /* JADX INFO: renamed from: 㪴Î㸀Ô㤀ý㹞RㆷSⰼAᆾÑ㦢a㐲ê㻏ãᒻæᔕYᾳÐ㝩bⅳÓ㙉LᴑdᰑH㓔ì㜣gቕw, reason: contains not printable characters */
    public void m2736RSAaYbLdHgw(float f) {
        this.f3296GPDjtfZsNJ = f;
    }

    /* JADX INFO: renamed from: 㰖ë㚒ⶴᇙᮌἁⰅ㫯㘳ⴕᚘᓘ㙆㨪㖫㳳ᣚᓧ㖥㸕ᐺ㶜㒂ᔢ㱝㯟ᚋ, reason: contains not printable characters */
    public void m2737(int i) {
        this.f3295RSAaYbLdHg = i;
    }

    /* JADX INFO: renamed from: 㳿òたÿᔏCⳭµᅹñᕇåሱiᕠxፍm㗳Ë㕡ëᇿựῷᱟၝ㭫ဝ㠝㭹㝊ሑᨹ, reason: contains not printable characters */
    public void m2738Cixm(int i) {
        this.f3315VOXoBRSAa = i;
    }

    /* JADX INFO: renamed from: 㶏NᖫJ㽁ÀḋðᴊMᅐéᙝúᩇl㺞þᏂùⶀòㆭÿガC㪎µ㢬ñᚳåⶮi㶻xᙨm㮁Ë㖒ë㲽㒳ᇆ㨞㠅, reason: contains not printable characters */
    public void m2739NJMlCixm(float f) {
        this.f3309fZsNJMlCixm = f;
    }

    /* JADX INFO: renamed from: 㼂òṮÿ㫉C㹢µ㒹ñቿåⅷi㞣xᛢmᛥËℷë㬯Ჟ㢮㥠㧦ᵊᚄんῴᏻᶤᯈℯↄ㳄ᕟᒸᜨ, reason: contains not printable characters */
    public void m2740Cixm(float f) {
        this.f3304fZsNJMlCixm = f;
    }

    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ, reason: contains not printable characters */
    public void m2741x6fab2f24(int i) {
        this.f3319ixm = i;
    }
}
