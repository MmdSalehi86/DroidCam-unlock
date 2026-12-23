package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.constraintlayout.core.widgets.analyzer.DependencyGraph;
import androidx.constraintlayout.core.widgets.analyzer.Direct;
import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import com.applovin.shadow.okio.Segment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidgetContainer extends WidgetContainer {

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public int f3264GPDjtfZsNJMl;

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public int f3268lCixm;

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public int f3275xad4fce11;

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public Metrics f3285sNJMlCixm;

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public int f3286sNJMlCi;

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public int f3292OXoBRSAaYbLdHg;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public BasicMeasure f3278RSAaYbLdHgwGPDjt = new BasicMeasure(this);

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public DependencyGraph f3284 = new DependencyGraph(this);

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public BasicMeasure.Measurer f3265sNJMl = null;

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public boolean f3271NJMlC = false;

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public LinearSystem f3288DjtfZsNJ = new LinearSystem();

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public int f3276xb182ba07 = 0;

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public int f3272vIEcrQTnpuWeUz = 0;

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public ChainHead[] f3280hKqkFVOXoB = new ChainHead[4];

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public ChainHead[] f3269xb6ca75cb = new ChainHead[4];

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public boolean f3289bLdHgwGPDjt = false;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public boolean f3273npuWeUzy = false;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public boolean f3281ZsNJMlCixm = false;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public int f3291VOXoBRSAa = 0;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public int f3294ixm = 0;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public int f3287oBRSAaYbLdHgwGPDj = 257;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public boolean f3270xa7fb02d5 = false;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public boolean f3274fZsNJMlCixm = false;

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public boolean f3267GPDjtfZsNJ = false;

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public int f3290hKqkFVOX = 0;

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public WeakReference f3283fZsNJMlCixm = null;

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public WeakReference f3282Cixm = null;

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public WeakReference f3277sNJMlCixm = null;

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public WeakReference f3279MlCixm = null;

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public HashSet f3266RSAaYbLdHg = new HashSet();

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public BasicMeasure.Measure f3293ZsNJMlCi = new BasicMeasure.Measure();

    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ, reason: contains not printable characters */
    public static boolean m2663hKqkFVOX(int i, ConstraintWidget constraintWidget, BasicMeasure.Measurer measurer, BasicMeasure.Measure measure, int i2) {
        int i3;
        int i4;
        if (measurer == null) {
            return false;
        }
        if (constraintWidget.m2653Cixm() == 8 || (constraintWidget instanceof Guideline) || (constraintWidget instanceof Barrier)) {
            measure.f3378oBRSAaY = 0;
            measure.f3376jtfZsNJMlC = 0;
            return false;
        }
        measure.f3375zyhKqkFVOX = constraintWidget.m2587RSAaY();
        measure.f3369EcrQTnpuWeUzy = constraintWidget.m2580zyhKq();
        measure.f3373ixm = constraintWidget.m2606x6428a58a();
        measure.f3370RSAaYb = constraintWidget.m2662hKqkFVOX();
        measure.f3372lCixm = false;
        measure.f3371fZsNJMl = i2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = measure.f3375zyhKqkFVOX;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z = dimensionBehaviour == dimensionBehaviour2;
        boolean z2 = measure.f3369EcrQTnpuWeUzy == dimensionBehaviour2;
        boolean z3 = z && constraintWidget.f3198SAaYbLdH > 0.0f;
        boolean z4 = z2 && constraintWidget.f3198SAaYbLdH > 0.0f;
        if (z && constraintWidget.m2656tfZsNJMlCixm(0) && constraintWidget.f3238xm == 0 && !z3) {
            measure.f3375zyhKqkFVOX = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z2 && constraintWidget.f3202sNJMlCixm == 0) {
                measure.f3375zyhKqkFVOX = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z = false;
        }
        if (z2 && constraintWidget.m2656tfZsNJMlCixm(1) && constraintWidget.f3202sNJMlCixm == 0 && !z4) {
            measure.f3369EcrQTnpuWeUzy = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
            if (z && constraintWidget.f3238xm == 0) {
                measure.f3369EcrQTnpuWeUzy = ConstraintWidget.DimensionBehaviour.FIXED;
            }
            z2 = false;
        }
        if (constraintWidget.mo2516hKqkFVOXoB()) {
            measure.f3375zyhKqkFVOX = ConstraintWidget.DimensionBehaviour.FIXED;
            z = false;
        }
        if (constraintWidget.mo2528jtfZsNJMl()) {
            measure.f3369EcrQTnpuWeUzy = ConstraintWidget.DimensionBehaviour.FIXED;
            z2 = false;
        }
        if (z3) {
            if (constraintWidget.f3235AaYbLdHgwGPDjtfZ[0] == 4) {
                measure.f3375zyhKqkFVOX = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z2) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = measure.f3369EcrQTnpuWeUzy;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour3 == dimensionBehaviour4) {
                    i4 = measure.f3370RSAaYb;
                } else {
                    measure.f3375zyhKqkFVOX = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    measurer.mo2799EcrQTnpuWeUzy(constraintWidget, measure);
                    i4 = measure.f3376jtfZsNJMlC;
                }
                measure.f3375zyhKqkFVOX = dimensionBehaviour4;
                measure.f3373ixm = (int) (constraintWidget.m2603sNJMlCixm() * i4);
            }
        }
        if (z4) {
            if (constraintWidget.f3235AaYbLdHgwGPDjtfZ[1] == 4) {
                measure.f3369EcrQTnpuWeUzy = ConstraintWidget.DimensionBehaviour.FIXED;
            } else if (!z) {
                ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = measure.f3375zyhKqkFVOX;
                ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.FIXED;
                if (dimensionBehaviour5 == dimensionBehaviour6) {
                    i3 = measure.f3373ixm;
                } else {
                    measure.f3369EcrQTnpuWeUzy = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    measurer.mo2799EcrQTnpuWeUzy(constraintWidget, measure);
                    i3 = measure.f3378oBRSAaY;
                }
                measure.f3369EcrQTnpuWeUzy = dimensionBehaviour6;
                if (constraintWidget.m2638AaYbLdHgwGPDjtfZ() == -1) {
                    measure.f3370RSAaYb = (int) (i3 / constraintWidget.m2603sNJMlCixm());
                } else {
                    measure.f3370RSAaYb = (int) (constraintWidget.m2603sNJMlCixm() * i3);
                }
            }
        }
        measurer.mo2799EcrQTnpuWeUzy(constraintWidget, measure);
        constraintWidget.m2607xb182ba07(measure.f3378oBRSAaY);
        constraintWidget.m2625EcrQTnpuWeUzyhK(measure.f3376jtfZsNJMlC);
        constraintWidget.m2600hKqkFVO(measure.f3374puWeUzyhK);
        constraintWidget.m2659oBRSAaYbLdHgwGPD(measure.f3377qkFVOXoBRSAaY);
        measure.f3371fZsNJMl = BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN;
        return measure.f3372lCixm;
    }

    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N, reason: contains not printable characters */
    public void m2664GPDjtfZsN(BasicMeasure.Measurer measurer) {
        this.f3265sNJMl = measurer;
        this.f3284.m2820zyhKq(measurer);
    }

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public final void m2665RSAaYbLdHg(ConstraintWidget constraintWidget) {
        int i = this.f3272vIEcrQTnpuWeUz + 1;
        ChainHead[] chainHeadArr = this.f3280hKqkFVOXoB;
        if (i >= chainHeadArr.length) {
            this.f3280hKqkFVOXoB = (ChainHead[]) Arrays.copyOf(chainHeadArr, chainHeadArr.length * 2);
        }
        this.f3280hKqkFVOXoB[this.f3272vIEcrQTnpuWeUz] = new ChainHead(constraintWidget, 1, m2689oBRSAaYbLdHgw());
        this.f3272vIEcrQTnpuWeUz++;
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public boolean m2666GPDjtfZsNJ(LinearSystem linearSystem) {
        ConstraintWidgetContainer constraintWidgetContainer;
        LinearSystem linearSystem2;
        boolean zM2688ZsNJMlCi = m2688ZsNJMlCi(64);
        mo2525qkFVOXoBRSAaY(linearSystem, zM2688ZsNJMlCi);
        int size = this.f3362qkFVOXoBRSAaY.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i);
            constraintWidget.m2657fZsNJMl(0, false);
            constraintWidget.m2657fZsNJMl(1, false);
            if (constraintWidget instanceof Barrier) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                ConstraintWidget constraintWidget2 = (ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i2);
                if (constraintWidget2 instanceof Barrier) {
                    ((Barrier) constraintWidget2).m2524fZsNJMlCixm();
                }
            }
        }
        this.f3266RSAaYbLdHg.clear();
        for (int i3 = 0; i3 < size; i3++) {
            ConstraintWidget constraintWidget3 = (ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i3);
            if (constraintWidget3.m2641jtfZsNJMlC()) {
                if (constraintWidget3 instanceof VirtualLayout) {
                    this.f3266RSAaYbLdHg.add(constraintWidget3);
                } else {
                    constraintWidget3.mo2525qkFVOXoBRSAaY(linearSystem, zM2688ZsNJMlCi);
                }
            }
        }
        while (this.f3266RSAaYbLdHg.size() > 0) {
            int size2 = this.f3266RSAaYbLdHg.size();
            Iterator it = this.f3266RSAaYbLdHg.iterator();
            while (it.hasNext()) {
                VirtualLayout virtualLayout = (VirtualLayout) ((ConstraintWidget) it.next());
                if (virtualLayout.m2775fZsNJMlCixm(this.f3266RSAaYbLdHg)) {
                    virtualLayout.mo2525qkFVOXoBRSAaY(linearSystem, zM2688ZsNJMlCi);
                    this.f3266RSAaYbLdHg.remove(virtualLayout);
                    break;
                }
            }
            if (size2 == this.f3266RSAaYbLdHg.size()) {
                Iterator it2 = this.f3266RSAaYbLdHg.iterator();
                while (it2.hasNext()) {
                    ((ConstraintWidget) it2.next()).mo2525qkFVOXoBRSAaY(linearSystem, zM2688ZsNJMlCi);
                }
                this.f3266RSAaYbLdHg.clear();
            }
        }
        if (LinearSystem.f2471OXoBRSAaYbL) {
            HashSet<ConstraintWidget> hashSet = new HashSet();
            for (int i4 = 0; i4 < size; i4++) {
                ConstraintWidget constraintWidget4 = (ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i4);
                if (!constraintWidget4.m2641jtfZsNJMlC()) {
                    hashSet.add(constraintWidget4);
                }
            }
            constraintWidgetContainer = this;
            linearSystem2 = linearSystem;
            constraintWidgetContainer.m2650oBRSAaY(this, linearSystem2, hashSet, m2587RSAaY() == ConstraintWidget.DimensionBehaviour.WRAP_CONTENT ? 0 : 1, false);
            for (ConstraintWidget constraintWidget5 : hashSet) {
                Optimizer.m2768zyhKqkFVOX(this, linearSystem2, constraintWidget5);
                constraintWidget5.mo2525qkFVOXoBRSAaY(linearSystem2, zM2688ZsNJMlCi);
            }
        } else {
            constraintWidgetContainer = this;
            linearSystem2 = linearSystem;
            for (int i5 = 0; i5 < size; i5++) {
                ConstraintWidget constraintWidget6 = (ConstraintWidget) constraintWidgetContainer.f3362qkFVOXoBRSAaY.get(i5);
                if (constraintWidget6 instanceof ConstraintWidgetContainer) {
                    ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.f3162vIEcrQTnpuWeU;
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[1];
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.m2630qkFVOXoBRSAaY(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.m2643sNJMlCi(ConstraintWidget.DimensionBehaviour.FIXED);
                    }
                    constraintWidget6.mo2525qkFVOXoBRSAaY(linearSystem2, zM2688ZsNJMlCi);
                    if (dimensionBehaviour == dimensionBehaviour3) {
                        constraintWidget6.m2630qkFVOXoBRSAaY(dimensionBehaviour);
                    }
                    if (dimensionBehaviour2 == dimensionBehaviour3) {
                        constraintWidget6.m2643sNJMlCi(dimensionBehaviour2);
                    }
                } else {
                    Optimizer.m2768zyhKqkFVOX(this, linearSystem2, constraintWidget6);
                    if (!constraintWidget6.m2641jtfZsNJMlC()) {
                        constraintWidget6.mo2525qkFVOXoBRSAaY(linearSystem2, zM2688ZsNJMlCi);
                    }
                }
            }
        }
        if (constraintWidgetContainer.f3276xb182ba07 > 0) {
            Chain.m2529EcrQTnpuWeUzy(this, linearSystem2, null, 0);
        }
        if (constraintWidgetContainer.f3272vIEcrQTnpuWeUz > 0) {
            Chain.m2529EcrQTnpuWeUzy(this, linearSystem2, null, 1);
        }
        return true;
    }

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public boolean m2667x6321fc81() {
        return false;
    }

    /* JADX INFO: renamed from: ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: contains not printable characters */
    public boolean m2668npuWeUzy(LinearSystem linearSystem, boolean[] zArr) {
        zArr[2] = false;
        boolean zM2688ZsNJMlCi = m2688ZsNJMlCi(64);
        mo2621ZsNJMlCixm(linearSystem, zM2688ZsNJMlCi);
        int size = this.f3362qkFVOXoBRSAaY.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            ConstraintWidget constraintWidget = (ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i);
            constraintWidget.mo2621ZsNJMlCixm(linearSystem, zM2688ZsNJMlCi);
            if (constraintWidget.m2556vIEcrQTnpuWeU()) {
                z = true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    public int m2669EcrQTnpuWeUzy() {
        return this.f3287oBRSAaYbLdHgwGPDj;
    }

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public boolean m2670gwGPDjtfZsNJ(boolean z) {
        return this.f3284.m2821jtfZsNJMlC(z);
    }

    /* JADX INFO: renamed from: ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡, reason: contains not printable characters */
    public final void m2671xm() {
        this.f3276xb182ba07 = 0;
        this.f3272vIEcrQTnpuWeUz = 0;
    }

    /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ, reason: contains not printable characters */
    public long m2672YbLdHgwGPDjtf(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.f3286sNJMlCi = i8;
        this.f3292OXoBRSAaYbLdHg = i9;
        return this.f3278RSAaYbLdHgwGPDjt.m2795RSAaYb(this, i, i8, i9, i2, i3, i4, i5, i6, i7);
    }

    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ, reason: contains not printable characters */
    public void m2673zyhKqkFVO(int i) {
        this.f3264GPDjtfZsNJMl = i;
    }

    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ, reason: contains not printable characters */
    public void m2674Cixm() {
        this.f3278RSAaYbLdHgwGPDjt.m2798oBRSAaY(this);
    }

    @Override // androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä */
    public void mo2597npuWeUzy(boolean z, boolean z2) {
        super.mo2597npuWeUzy(z, z2);
        int size = this.f3362qkFVOXoBRSAaY.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i)).mo2597npuWeUzy(z, z2);
        }
    }

    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public LinearSystem m2675Cixm() {
        return this.f3288DjtfZsNJ;
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public void m2676fZsNJMlCixm(ConstraintWidget constraintWidget, int i) {
        if (i == 0) {
            m2690hKqkFVOX(constraintWidget);
        } else if (i == 1) {
            m2665RSAaYbLdHg(constraintWidget);
        }
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public final void m2677sNJMlCixm(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f3288DjtfZsNJ.m2333puWeUzyhK(solverVariable, this.f3288DjtfZsNJ.m2343zyhKqkFVOX(constraintAnchor), 0, 5);
    }

    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public boolean m2678EcrQTnpuWeU() {
        return this.f3274fZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public final void m2679MlCixm(ConstraintAnchor constraintAnchor, SolverVariable solverVariable) {
        this.f3288DjtfZsNJ.m2333puWeUzyhK(this.f3288DjtfZsNJ.m2343zyhKqkFVOX(constraintAnchor), solverVariable, 0, 5);
    }

    @Override // androidx.constraintlayout.core.widgets.WidgetContainer, androidx.constraintlayout.core.widgets.ConstraintWidget
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public void mo2623qkFVOXoB() {
        this.f3288DjtfZsNJ.m2345jtfZsNJMlC();
        this.f3286sNJMlCi = 0;
        this.f3268lCixm = 0;
        this.f3292OXoBRSAaYbLdHg = 0;
        this.f3275xad4fce11 = 0;
        this.f3270xa7fb02d5 = false;
        super.mo2623qkFVOXoB();
    }

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    public void m2680xd142c30e(boolean z) {
        this.f3271NJMlC = z;
    }

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public void m2681bLdHgwGPD() {
        this.f3284.m2819YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public void m2682Cixm(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f3282Cixm;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m2554oBRSAaY() > ((ConstraintAnchor) this.f3282Cixm.get()).m2554oBRSAaY()) {
            this.f3282Cixm = new WeakReference(constraintAnchor);
        }
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public void m2683fZsNJMlCixm(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f3279MlCixm;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m2554oBRSAaY() > ((ConstraintAnchor) this.f3279MlCixm.get()).m2554oBRSAaY()) {
            this.f3279MlCixm = new WeakReference(constraintAnchor);
        }
    }

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public void m2684vIEcr(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f3283fZsNJMlCixm;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m2554oBRSAaY() > ((ConstraintAnchor) this.f3283fZsNJMlCixm.get()).m2554oBRSAaY()) {
            this.f3283fZsNJMlCixm = new WeakReference(constraintAnchor);
        }
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public boolean m2685Cixm(boolean z) {
        return this.f3284.m2822qkFVOXoBRSAaY(z);
    }

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public void m2686bLdHgwGPDj() {
        this.f3284.m2813fZsNJMl();
    }

    /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ, reason: contains not printable characters */
    public void m2687xm(int i) {
        this.f3287oBRSAaYbLdHgwGPDj = i;
        LinearSystem.f2471OXoBRSAaYbL = m2688ZsNJMlCi(512);
    }

    /* JADX INFO: renamed from: 㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi, reason: contains not printable characters */
    public boolean m2688ZsNJMlCi(int i) {
        return (this.f3287oBRSAaYbLdHgwGPDj & i) == i;
    }

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
    public boolean m2689oBRSAaYbLdHgw() {
        return this.f3271NJMlC;
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public final void m2690hKqkFVOX(ConstraintWidget constraintWidget) {
        int i = this.f3276xb182ba07 + 1;
        ChainHead[] chainHeadArr = this.f3269xb6ca75cb;
        if (i >= chainHeadArr.length) {
            this.f3269xb6ca75cb = (ChainHead[]) Arrays.copyOf(chainHeadArr, chainHeadArr.length * 2);
        }
        this.f3269xb6ca75cb[this.f3276xb182ba07] = new ChainHead(constraintWidget, 0, m2689oBRSAaYbLdHgw());
        this.f3276xb182ba07++;
    }

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
    public boolean m2691hKqkFVOXo() {
        return this.f3267GPDjtfZsNJ;
    }

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public boolean m2692qkFVOXoBRS(boolean z, int i) {
        return this.f3284.m2817puWeUzyhK(z, i);
    }

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public BasicMeasure.Measurer m2693gwGPDjtfZ() {
        return this.f3265sNJMl;
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public void m2694ZsNJMlCi(ConstraintAnchor constraintAnchor) {
        WeakReference weakReference = this.f3277sNJMlCixm;
        if (weakReference == null || weakReference.get() == null || constraintAnchor.m2554oBRSAaY() > ((ConstraintAnchor) this.f3277sNJMlCixm.get()).m2554oBRSAaY()) {
            this.f3277sNJMlCixm = new WeakReference(constraintAnchor);
        }
    }

    /* JADX WARN: Code duplicated, block: B:124:0x021f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0228  */
    /* JADX WARN: Code duplicated, block: B:127:0x0231 A[LOOP:5: B:126:0x022f->B:127:0x0231, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:146:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:152:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:154:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:160:0x0313  */
    /* JADX WARN: Code duplicated, block: B:167:0x0334 A[PHI: r13 r19
  0x0334: PHI (r13v9 ??) = (r13v8 ??), (r13v11 ??), (r13v11 ??), (r13v11 ??) binds: [B:153:0x02f0, B:162:0x0319, B:163:0x031b, B:165:0x0321] A[DONT_GENERATE, DONT_INLINE]
  0x0334: PHI (r19v4 ??) = (r19v3 ??), (r19v6 ??), (r19v6 ??), (r19v6 ??) binds: [B:153:0x02f0, B:162:0x0319, B:163:0x031b, B:165:0x0321] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:169:0x0338  */
    /* JADX WARN: Code duplicated, block: B:170:0x033b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v45 */
    /* JADX WARN: Type inference failed for: r0v85 */
    /* JADX WARN: Type inference failed for: r0v86 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v14 */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v25 */
    /* JADX WARN: Type inference failed for: r13v26 */
    /* JADX WARN: Type inference failed for: r13v27 */
    /* JADX WARN: Type inference failed for: r13v28 */
    /* JADX WARN: Type inference failed for: r13v29 */
    /* JADX WARN: Type inference failed for: r13v30 */
    /* JADX WARN: Type inference failed for: r13v31 */
    /* JADX WARN: Type inference failed for: r13v32 */
    /* JADX WARN: Type inference failed for: r13v33 */
    /* JADX WARN: Type inference failed for: r13v34 */
    /* JADX WARN: Type inference failed for: r13v35 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v15 */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v18 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r18v1 */
    /* JADX WARN: Type inference failed for: r18v2 */
    /* JADX WARN: Type inference failed for: r18v3 */
    /* JADX WARN: Type inference failed for: r18v4 */
    /* JADX WARN: Type inference failed for: r18v5 */
    /* JADX WARN: Type inference failed for: r18v7 */
    /* JADX WARN: Type inference failed for: r18v8 */
    /* JADX WARN: Type inference failed for: r18v9 */
    /* JADX WARN: Type inference failed for: r19v0 */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v20 */
    /* JADX WARN: Type inference failed for: r19v21 */
    /* JADX WARN: Type inference failed for: r19v22 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v6, types: [boolean] */
    @Override // androidx.constraintlayout.core.widgets.WidgetContainer
    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public void mo2695ixm() {
        int i;
        int i2;
        boolean z;
        int i3;
        ?? r18;
        char c;
        ?? M2666GPDjtfZsNJ;
        int i4;
        ?? M2668npuWeUzy;
        ?? r19;
        int iMax;
        ?? r110;
        ?? r13;
        int iMax2;
        ?? r111;
        ?? r14;
        int i5;
        ?? r112;
        ?? r15;
        ?? r16;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2;
        ?? r6;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3;
        int i6 = 0;
        this.f3179Cixm = 0;
        this.f3164RSAaYbLdHg = 0;
        this.f3274fZsNJMlCixm = false;
        this.f3267GPDjtfZsNJ = false;
        int size = this.f3362qkFVOXoBRSAaY.size();
        int iMax3 = Math.max(0, m2606x6428a58a());
        int iMax4 = Math.max(0, m2662hKqkFVOX());
        ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr = this.f3162vIEcrQTnpuWeU;
        boolean z2 = true;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = dimensionBehaviourArr[1];
        ConstraintWidget.DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[0];
        Metrics metrics = this.f3285sNJMlCixm;
        if (metrics != null) {
            metrics.f2500zyhKqkFVO++;
        }
        if (this.f3264GPDjtfZsNJMl == 0 && Optimizer.m2767EcrQTnpuWeUzy(this.f3287oBRSAaYbLdHgwGPDj, 1)) {
            Direct.m2831puWeUzyhK(this, m2693gwGPDjtfZ());
            for (int i7 = 0; i7 < size; i7++) {
                ConstraintWidget constraintWidget = (ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i7);
                if (constraintWidget.m2565EcrQTnpuW() && !(constraintWidget instanceof Guideline) && !(constraintWidget instanceof Barrier) && !(constraintWidget instanceof VirtualLayout) && !constraintWidget.m2645JMlC()) {
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourM2642xm = constraintWidget.m2642xm(0);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviourM2642xm2 = constraintWidget.m2642xm(1);
                    ConstraintWidget.DimensionBehaviour dimensionBehaviour6 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (dimensionBehaviourM2642xm != dimensionBehaviour6 || constraintWidget.f3238xm == 1 || dimensionBehaviourM2642xm2 != dimensionBehaviour6 || constraintWidget.f3202sNJMlCixm == 1) {
                        m2663hKqkFVOX(0, constraintWidget, this.f3265sNJMl, new BasicMeasure.Measure(), BasicMeasure.Measure.f3368YbLdHgwGPDjtfZsN);
                    }
                }
            }
        }
        char c2 = 2;
        if (size <= 2 || !((dimensionBehaviour5 == (dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT) || dimensionBehaviour4 == dimensionBehaviour3) && Optimizer.m2767EcrQTnpuWeUzy(this.f3287oBRSAaYbLdHgwGPDj, Segment.SHARE_MINIMUM) && Grouping.m2838ixm(this, m2693gwGPDjtfZ()))) {
            i = iMax4;
            i2 = iMax3;
            z = false;
        } else {
            if (dimensionBehaviour5 == dimensionBehaviour3) {
                if (iMax3 >= m2606x6428a58a() || iMax3 <= 0) {
                    iMax3 = m2606x6428a58a();
                } else {
                    m2607xb182ba07(iMax3);
                    this.f3274fZsNJMlCixm = true;
                }
            }
            if (dimensionBehaviour4 == dimensionBehaviour3) {
                if (iMax4 >= m2662hKqkFVOX() || iMax4 <= 0) {
                    iMax4 = m2662hKqkFVOX();
                } else {
                    m2625EcrQTnpuWeUzyhK(iMax4);
                    this.f3267GPDjtfZsNJ = true;
                }
            }
            i = iMax4;
            i2 = iMax3;
            z = true;
        }
        boolean z3 = m2688ZsNJMlCi(64) || m2688ZsNJMlCi(128);
        LinearSystem linearSystem = this.f3288DjtfZsNJ;
        linearSystem.f2482puWeUzyhK = false;
        linearSystem.f2478lCixm = false;
        if (this.f3287oBRSAaYbLdHgwGPDj != 0 && z3) {
            linearSystem.f2478lCixm = true;
        }
        ArrayList arrayList = this.f3362qkFVOXoBRSAaY;
        ConstraintWidget.DimensionBehaviour dimensionBehaviourM2587RSAaY = m2587RSAaY();
        ConstraintWidget.DimensionBehaviour dimensionBehaviour7 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        boolean z4 = dimensionBehaviourM2587RSAaY == dimensionBehaviour7 || m2580zyhKq() == dimensionBehaviour7;
        m2671xm();
        for (int i8 = 0; i8 < size; i8++) {
            ConstraintWidget constraintWidget2 = (ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i8);
            if (constraintWidget2 instanceof WidgetContainer) {
                ((WidgetContainer) constraintWidget2).mo2695ixm();
            }
        }
        boolean zM2688ZsNJMlCi = m2688ZsNJMlCi(64);
        ?? r17 = z;
        int i9 = 0;
        ?? r113 = 1;
        while (r113 != 0) {
            int i10 = i9 + 1;
            try {
                this.f3288DjtfZsNJ.m2345jtfZsNJMlC();
                m2671xm();
                m2635zyhKq(this.f3288DjtfZsNJ);
                int i11 = i6;
                while (i11 < size) {
                    i3 = i6;
                    try {
                        c = c2;
                        try {
                            ((ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i11)).m2635zyhKq(this.f3288DjtfZsNJ);
                            i11++;
                            i6 = i3;
                            c2 = c;
                        } catch (Exception e) {
                            e = e;
                            r18 = z2;
                            M2666GPDjtfZsNJ = r113;
                            e.printStackTrace();
                            System.out.println("EXCEPTION : " + e);
                            if (M2666GPDjtfZsNJ != 0) {
                                M2668npuWeUzy = m2668npuWeUzy(this.f3288DjtfZsNJ, Optimizer.f3348zyhKqkFVOX);
                            } else {
                                mo2621ZsNJMlCixm(this.f3288DjtfZsNJ, zM2688ZsNJMlCi);
                                for (i4 = i3; i4 < size; i4++) {
                                    ((ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i4)).mo2621ZsNJMlCixm(this.f3288DjtfZsNJ, zM2688ZsNJMlCi);
                                }
                                M2668npuWeUzy = i3;
                            }
                            if (z4) {
                                r19 = M2668npuWeUzy == true ? 1 : 0;
                            } else {
                                r19 = M2668npuWeUzy == true ? 1 : 0;
                            }
                            iMax = Math.max(this.f3173x30d4d93a, m2606x6428a58a());
                            r13 = r17;
                            r110 = r19;
                            if (iMax > m2606x6428a58a()) {
                                m2607xb182ba07(iMax);
                                this.f3162vIEcrQTnpuWeU[i3] = ConstraintWidget.DimensionBehaviour.FIXED;
                                ?? r114 = r18;
                                r110 = r114 == true ? 1 : 0;
                                r13 = r114;
                            }
                            iMax2 = Math.max(this.f3183AaYbLdH, m2662hKqkFVOX());
                            r14 = r13;
                            r111 = r110;
                            if (iMax2 > m2662hKqkFVOX()) {
                                m2625EcrQTnpuWeUzyhK(iMax2);
                                this.f3162vIEcrQTnpuWeU[r18] = ConstraintWidget.DimensionBehaviour.FIXED;
                                ?? r115 = r18;
                                r111 = r115 == true ? 1 : 0;
                                r14 = r115;
                            }
                            if (r14 == 0) {
                                dimensionBehaviour = this.f3162vIEcrQTnpuWeU[i3];
                                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                                if (dimensionBehaviour == dimensionBehaviour2) {
                                    r6 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                } else {
                                    r6 = r18;
                                    r14 = r14;
                                    r111 = r111;
                                }
                                if (this.f3162vIEcrQTnpuWeU[r6] == dimensionBehaviour2) {
                                    i5 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                } else {
                                    i5 = 8;
                                    r15 = r14;
                                    r112 = r111;
                                }
                            } else {
                                i5 = 8;
                                r15 = r14;
                                r112 = r111;
                            }
                            if (i10 > i5) {
                                r16 = i3;
                            } else {
                                r16 = r112;
                            }
                            i9 = i10;
                            i6 = i3;
                            c2 = c;
                            z2 = true;
                            r17 = r15;
                            r113 = r16;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        c = c2;
                    }
                }
                i3 = i6;
                c = c2;
                M2666GPDjtfZsNJ = m2666GPDjtfZsNJ(this.f3288DjtfZsNJ);
                WeakReference weakReference = this.f3283fZsNJMlCixm;
                if (weakReference == null || weakReference.get() == null) {
                    r18 = z2;
                } else {
                    boolean z5 = z2;
                    try {
                        m2679MlCixm((ConstraintAnchor) this.f3283fZsNJMlCixm.get(), this.f3288DjtfZsNJ.m2343zyhKqkFVOX(this.f3212sNJMlCixm));
                        this.f3283fZsNJMlCixm = null;
                        r18 = z5;
                    } catch (Exception e3) {
                        e = e3;
                        M2666GPDjtfZsNJ = M2666GPDjtfZsNJ;
                        r18 = z5;
                        e.printStackTrace();
                        System.out.println("EXCEPTION : " + e);
                    }
                }
                WeakReference weakReference2 = this.f3277sNJMlCixm;
                if (weakReference2 != null && weakReference2.get() != null) {
                    m2677sNJMlCixm((ConstraintAnchor) this.f3277sNJMlCixm.get(), this.f3288DjtfZsNJ.m2343zyhKqkFVOX(this.f3207YbLdHgwGPDjtfZsN));
                    this.f3277sNJMlCixm = null;
                }
                WeakReference weakReference3 = this.f3282Cixm;
                if (weakReference3 != null && weakReference3.get() != null) {
                    m2679MlCixm((ConstraintAnchor) this.f3282Cixm.get(), this.f3288DjtfZsNJ.m2343zyhKqkFVOX(this.f3246VOXoBRSAaYb));
                    this.f3282Cixm = null;
                }
                WeakReference weakReference4 = this.f3279MlCixm;
                if (weakReference4 != null && weakReference4.get() != null) {
                    m2677sNJMlCixm((ConstraintAnchor) this.f3279MlCixm.get(), this.f3288DjtfZsNJ.m2343zyhKqkFVOX(this.f3184zyhKq));
                    this.f3279MlCixm = null;
                }
                if (M2666GPDjtfZsNJ != 0) {
                    this.f3288DjtfZsNJ.m2332EcrQTnpuWeUz();
                }
            } catch (Exception e4) {
                e = e4;
                i3 = i6;
                r18 = z2;
                c = c2;
                M2666GPDjtfZsNJ = r113;
            }
            if (M2666GPDjtfZsNJ != 0) {
                M2668npuWeUzy = m2668npuWeUzy(this.f3288DjtfZsNJ, Optimizer.f3348zyhKqkFVOX);
            } else {
                mo2621ZsNJMlCixm(this.f3288DjtfZsNJ, zM2688ZsNJMlCi);
                while (i4 < size) {
                    ((ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i4)).mo2621ZsNJMlCixm(this.f3288DjtfZsNJ, zM2688ZsNJMlCi);
                }
                M2668npuWeUzy = i3;
            }
            if (z4 || i10 >= 8 || !Optimizer.f3348zyhKqkFVOX[c]) {
                r19 = M2668npuWeUzy == true ? 1 : 0;
            } else {
                int i12 = i3;
                int iMax5 = i12;
                int iMax6 = iMax5;
                ?? r0 = M2668npuWeUzy;
                while (i12 < size) {
                    ConstraintWidget constraintWidget3 = (ConstraintWidget) this.f3362qkFVOXoBRSAaY.get(i12);
                    iMax5 = Math.max(iMax5, constraintWidget3.f3179Cixm + constraintWidget3.m2606x6428a58a());
                    iMax6 = Math.max(iMax6, constraintWidget3.f3164RSAaYbLdHg + constraintWidget3.m2662hKqkFVOX());
                    i12++;
                    r0 = r0 == true ? 1 : 0;
                }
                ?? r116 = r0;
                int iMax7 = Math.max(this.f3173x30d4d93a, iMax5);
                int iMax8 = Math.max(this.f3183AaYbLdH, iMax6);
                ConstraintWidget.DimensionBehaviour dimensionBehaviour8 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                r17 = r17;
                r19 = r116;
                if (dimensionBehaviour5 == dimensionBehaviour8) {
                    r17 = r17;
                    r19 = r116;
                    if (m2606x6428a58a() < iMax7) {
                        m2607xb182ba07(iMax7);
                        this.f3162vIEcrQTnpuWeU[i3] = dimensionBehaviour8;
                        ?? r117 = r18;
                        r19 = r117 == true ? 1 : 0;
                        r17 = r117;
                    }
                }
                if (dimensionBehaviour4 == dimensionBehaviour8 && m2662hKqkFVOX() < iMax8) {
                    m2625EcrQTnpuWeUzyhK(iMax8);
                    this.f3162vIEcrQTnpuWeU[r18] = dimensionBehaviour8;
                    r17 = r18;
                    r19 = r17 == true ? 1 : 0;
                }
            }
            iMax = Math.max(this.f3173x30d4d93a, m2606x6428a58a());
            r13 = r17;
            r110 = r19;
            if (iMax > m2606x6428a58a()) {
                m2607xb182ba07(iMax);
                this.f3162vIEcrQTnpuWeU[i3] = ConstraintWidget.DimensionBehaviour.FIXED;
                ?? r118 = r18;
                r110 = r118 == true ? 1 : 0;
                r13 = r118;
            }
            iMax2 = Math.max(this.f3183AaYbLdH, m2662hKqkFVOX());
            r14 = r13;
            r111 = r110;
            if (iMax2 > m2662hKqkFVOX()) {
                m2625EcrQTnpuWeUzyhK(iMax2);
                this.f3162vIEcrQTnpuWeU[r18] = ConstraintWidget.DimensionBehaviour.FIXED;
                ?? r119 = r18;
                r111 = r119 == true ? 1 : 0;
                r14 = r119;
            }
            if (r14 == 0) {
                dimensionBehaviour = this.f3162vIEcrQTnpuWeU[i3];
                dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2 || i2 <= 0 || m2606x6428a58a() <= i2) {
                    r6 = r18;
                    r14 = r14;
                    r111 = r111;
                } else {
                    ?? r7 = r18;
                    this.f3274fZsNJMlCixm = r7;
                    this.f3162vIEcrQTnpuWeU[i3] = ConstraintWidget.DimensionBehaviour.FIXED;
                    m2607xb182ba07(i2);
                    boolean z6 = r7 == true ? 1 : 0;
                    r111 = z6 ? 1 : 0;
                    r6 = r7;
                    r14 = z6;
                }
                if (this.f3162vIEcrQTnpuWeU[r6] == dimensionBehaviour2 || i <= 0 || m2662hKqkFVOX() <= i) {
                    i5 = 8;
                    r15 = r14;
                    r112 = r111;
                } else {
                    this.f3267GPDjtfZsNJ = r6;
                    this.f3162vIEcrQTnpuWeU[r6] = ConstraintWidget.DimensionBehaviour.FIXED;
                    m2625EcrQTnpuWeUzyhK(i);
                    i5 = 8;
                    r15 = 1;
                    r112 = 1;
                }
            } else {
                i5 = 8;
                r15 = r14;
                r112 = r111;
            }
            if (i10 > i5) {
                r16 = i3;
            } else {
                r16 = r112;
            }
            i9 = i10;
            i6 = i3;
            c2 = c;
            z2 = true;
            r17 = r15;
            r113 = r16;
        }
        int i13 = i6;
        this.f3362qkFVOXoBRSAaY = arrayList;
        if (r17 != 0) {
            ConstraintWidget.DimensionBehaviour[] dimensionBehaviourArr2 = this.f3162vIEcrQTnpuWeU;
            dimensionBehaviourArr2[i13] = dimensionBehaviour5;
            dimensionBehaviourArr2[1] = dimensionBehaviour4;
        }
        mo2613HgwGPDjtf(this.f3288DjtfZsNJ.m2340xm());
    }
}
