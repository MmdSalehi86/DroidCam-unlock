package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.util.Pair;
import android.view.Surface;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.iab.omid.library.inmobi.processor.kw.dlDaqGe;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.PriorityQueue;

/* JADX INFO: loaded from: classes2.dex */
public final class zzade extends zzvt implements zzadt {

    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public static final int[] f26412oBRSAaYbL = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public static boolean f26413xe272e21e;

    /* JADX INFO: renamed from: 㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô, reason: contains not printable characters */
    public static boolean f26414zyh;

    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N, reason: contains not printable characters */
    public int f26415GPDjtfZsN;

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public Surface f26416RSAaYbLdHg;

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public boolean f26417GPDjtfZsNJ;

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public int f26418x6321fc81;

    /* JADX INFO: renamed from: ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: contains not printable characters */
    public boolean f26419npuWeUzy;

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public final zzaeo f26420xb6ca75cb;

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final PriorityQueue f26421xa7fb02d5;

    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    public int f26422EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public boolean f26423gwGPDjtfZsNJ;

    /* JADX INFO: renamed from: ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡, reason: contains not printable characters */
    public int f26424xm;

    /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ, reason: contains not printable characters */
    public long f26425YbLdHgwGPDjtf;

    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ, reason: contains not printable characters */
    public long f26426zyhKqkFVO;

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public final Context f26427vIEcrQTnpuWeUz;

    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ, reason: contains not printable characters */
    public int f26428Cixm;

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public final zzadu f26429npuWeUzy;

    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public int f26430Cixm;

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public zzadd f26431fZsNJMlCixm;

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public int f26432sNJMlCixm;

    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public int f26433EcrQTnpuWeU;

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public List f26434MlCixm;

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public final boolean f26435hKqkFVOXoB;

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public final zzads f26436ZsNJMlCixm;

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    public long f26437xd142c30e;

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public long f26438bLdHgwGPD;

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public boolean f26439Cixm;

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public zzaeu f26440fZsNJMlCixm;

    /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
    public zzeu f26441vIEcr;

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public int f26442Cixm;

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public final zzadv f26443oBRSAaYbLdHgwGPDj;

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public final boolean f26444bLdHgwGPDjt;

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public zznh f26445bLdHgwGPDj;

    /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ, reason: contains not printable characters */
    public zzadr f26446xm;

    /* JADX INFO: renamed from: 㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi, reason: contains not printable characters */
    public zzbv f26447ZsNJMlCi;

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
    public long f26448oBRSAaYbLdHgw;

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public boolean f26449hKqkFVOX;

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public final zzacn f26450VOXoBRSAa;

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
    public boolean f26451hKqkFVOXo;

    /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ, reason: contains not printable characters */
    public zzbv f26452hKqkFVOX;

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public int f26453qkFVOXoBRS;

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public long f26454gwGPDjtfZ;

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public zzadg f26455ZsNJMlCi;

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public final long f26456ixm;

    public zzade(zzadc zzadcVar) {
        super(zzadcVar.m29100oBRSAaY().getApplicationContext(), 2, zzadcVar.m29099qkFVOXoBRSAaY(), zzadcVar.m29098jtfZsNJMlC(), false, 30.0f);
        Context applicationContext = zzadcVar.m29100oBRSAaY().getApplicationContext();
        this.f26427vIEcrQTnpuWeUz = applicationContext;
        this.f26440fZsNJMlCixm = null;
        this.f26420xb6ca75cb = new zzaeo(zzadcVar.m29096puWeUzyhK(), zzadcVar.m29094lCixm());
        this.f26435hKqkFVOXoB = this.f26440fZsNJMlCixm == null;
        this.f26429npuWeUzy = new zzadu(applicationContext, this, 0L);
        this.f26436ZsNJMlCixm = new zzads();
        this.f26444bLdHgwGPDjt = "NVIDIA".equals(Build.MANUFACTURER);
        this.f26441vIEcr = zzeu.f38304ixm;
        this.f26442Cixm = 1;
        this.f26453qkFVOXoBRS = 0;
        this.f26452hKqkFVOX = zzbv.f30956RSAaYb;
        this.f26415GPDjtfZsN = 0;
        this.f26447ZsNJMlCi = null;
        this.f26424xm = -1000;
        this.f26426zyhKqkFVO = -9223372036854775807L;
        this.f26437xd142c30e = -9223372036854775807L;
        this.f26450VOXoBRSAa = new zzacn();
        this.f26421xa7fb02d5 = new PriorityQueue();
        this.f26456ixm = -15000L;
        this.f26443oBRSAaYbLdHgwGPDj = new zzadv(1.0f);
        this.f26445bLdHgwGPDj = null;
    }

    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N, reason: contains not printable characters */
    public static final boolean m29101GPDjtfZsN(zzvm zzvmVar) {
        return Build.VERSION.SDK_INT >= 35 && zzvmVar.f44895puWeUzyhK;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005c, code lost:
    
        if (r3.equals("video/x-vnd.on2.vp8") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a2, code lost:
    
        if (r3.equals("video/mp4v-es") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ba, code lost:
    
        if (r3.equals("video/av01") != false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c3, code lost:
    
        if (r3.equals("video/3gpp") != false) goto L57;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m29102EcrQTnpuWeUzy(zzvm zzvmVar, zzv zzvVar) {
        int i = zzvVar.f44849sNJMlCixm;
        int i2 = zzvVar.f44864AaYbLdHgwGPDjtfZ;
        if (i != -1 && i2 != -1) {
            String str = zzvVar.f44838EcrQTnpuWeU;
            str.getClass();
            if ("video/dolby-vision".equals(str)) {
                Pair pairM34078oBRSAaY = zzdq.m34078oBRSAaY(zzvVar);
                if (pairM34078oBRSAaY == null) {
                    str = "video/hevc";
                } else {
                    int iIntValue = ((Integer) pairM34078oBRSAaY.first).intValue();
                    if (iIntValue == 512 || iIntValue == 1 || iIntValue == 2) {
                        str = "video/avc";
                    } else if (iIntValue == 1024) {
                        str = "video/av01";
                    } else {
                        str = "video/hevc";
                    }
                }
            }
            int i3 = 4;
            switch (str.hashCode()) {
                case -1664118616:
                    break;
                case -1662735862:
                    break;
                case -1662541442:
                    if (str.equals("video/hevc")) {
                        return Math.max(2097152, ((i * i2) * 3) / 4);
                    }
                    break;
                case 1187890754:
                    break;
                case 1331836730:
                    if (str.equals("video/avc")) {
                        String str2 = Build.MODEL;
                        if (!"BRAVIA 4K 2015".equals(str2) && (!"Amazon".equals(Build.MANUFACTURER) || (!"KFSOWI".equals(str2) && (!"AFTS".equals(str2) || !zzvmVar.f44898jtfZsNJMlC)))) {
                            String str3 = zzfl.f39469zyhKqkFVOX;
                            return ((((i + 15) / 16) * ((i2 + 15) / 16)) * 768) / 4;
                        }
                    }
                    break;
                case 1599127256:
                    break;
                case 1599127257:
                    if (str.equals("video/x-vnd.on2.vp9")) {
                        i3 = 8;
                        return ((i * i2) * 3) / i3;
                    }
                    break;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U, reason: contains not printable characters */
    public static int m29105EcrQTnpuWeU(zzvm zzvmVar, zzv zzvVar) {
        int i = zzvVar.f44869zyhKqkFVOX;
        if (i == -1) {
            return m29102EcrQTnpuWeUzy(zzvmVar, zzvVar);
        }
        List list = zzvVar.f44850DjtfZsNJMl;
        int size = list.size();
        int length = 0;
        for (int i2 = 0; i2 < size; i2++) {
            length += ((byte[]) list.get(i2)).length;
        }
        return i + length;
    }

    /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ, reason: contains not printable characters */
    public static List m29106xm(Context context, zzvv zzvvVar, zzv zzvVar, boolean z, boolean z2) {
        String str = zzvVar.f44838EcrQTnpuWeU;
        if (str == null) {
            return zzgwm.m37552EcrQTnpuWeU();
        }
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !zzadb.m29091zyhKqkFVOX(context)) {
            List listM41163RSAaYb = zzwf.m41163RSAaYb(zzvvVar, zzvVar, z, z2);
            if (!listM41163RSAaYb.isEmpty()) {
                return listM41163RSAaYb;
            }
        }
        return zzwf.m41166ixm(zzvvVar, zzvVar, z, z2);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public final void mo29107GPDjtfZsNJMl() {
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            zzaeuVar.mo29062YbLdHgwGPDjtfZsN();
            long jM41148VOXoBRSAa = this.f26426zyhKqkFVO;
            if (jM41148VOXoBRSAa == -9223372036854775807L) {
                jM41148VOXoBRSAa = m41148VOXoBRSAa();
                this.f26426zyhKqkFVO = jM41148VOXoBRSAa;
            }
            this.f26440fZsNJMlCixm.mo29070oBRSAaY(-jM41148VOXoBRSAa);
        } else {
            this.f26429npuWeUzy.m29231zyhKqkFVOX(2);
        }
        this.f26419npuWeUzy = true;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x002a  */
    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final boolean mo29108yhKqkFVOX() {
        boolean z;
        zzv zzvVarM41119fZsNJMlCixm = m41119fZsNJMlCixm();
        long j = this.f26437xd142c30e;
        if (j != -9223372036854775807L) {
            if (m41145bLdHgwGPDjtfZs() + j + 1 > Long.MAX_VALUE - (m41136ZsNJMlCixm() + this.f26437xd142c30e)) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        return this.f26445bLdHgwGPDj == null || this.f26451hKqkFVOXo || (zzvVarM41119fZsNJMlCixm != null && zzvVarM41119fZsNJMlCixm.f44868OXoBRSAaYbL > 0) || z || m41146bLdHgwGPDjt() != -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void mo29109RSAaYbLdHg(boolean z, boolean z2) {
        super.mo29109RSAaYbLdHg(z, z2);
        m40134Cixm();
        this.f26420xb6ca75cb.m29279zyhKqkFVOX(this.f44966);
        if (!this.f26439Cixm) {
            if (this.f26434MlCixm != null && this.f26440fZsNJMlCixm == null) {
                zzadi zzadiVar = new zzadi(this.f26427vIEcrQTnpuWeUz, this.f26429npuWeUzy);
                zzadiVar.m29178zyhKqkFVOX(true);
                zzadiVar.m29176ixm(-this.f26456ixm);
                zzadiVar.m29172EcrQTnpuWeUzy(m40135tfZsNJMlCixm());
                zzadq zzadqVarM29173RSAaYb = zzadiVar.m29173RSAaYb();
                zzadqVarM29173RSAaYb.m29189RSAaYb(1);
                this.f26440fZsNJMlCixm = zzadqVarM29173RSAaYb.m29213oBRSAaY(0);
            }
            this.f26439Cixm = true;
        }
        int i = !z2 ? 1 : 0;
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar == null) {
            zzadu zzaduVar = this.f26429npuWeUzy;
            zzaduVar.m29235qkFVOXoBRSAaY(m40135tfZsNJMlCixm());
            zzaduVar.m29231zyhKqkFVOX(i);
            return;
        }
        zzaeuVar.mo29056ixm(new zzacz(this), zzhcn.m37826zyhKqkFVOX());
        zzadr zzadrVar = this.f26446xm;
        if (zzadrVar != null) {
            this.f26440fZsNJMlCixm.mo29063zyhKq(zzadrVar);
        }
        if (this.f26416RSAaYbLdHg != null && !this.f26441vIEcr.equals(zzeu.f38304ixm)) {
            this.f26440fZsNJMlCixm.mo29055qkFVOXoB(this.f26416RSAaYbLdHg, this.f26441vIEcr);
        }
        this.f26440fZsNJMlCixm.mo29049EcrQTnpuWeU(this.f26453qkFVOXoBRS);
        this.f26440fZsNJMlCixm.mo29067qkFVOXoBRSAaY(m41126vIEcrQTnpuWeUz());
        List list = this.f26434MlCixm;
        if (list != null) {
            this.f26440fZsNJMlCixm.mo29068OXoBRSAaYbL(list);
        }
        this.f26432sNJMlCixm = i;
        m41151jtfZsNJMl();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0077 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0080  */
    /* JADX WARN: Code duplicated, block: B:32:0x008d  */
    /* JADX WARN: Code duplicated, block: B:34:0x009a  */
    /* JADX WARN: Code duplicated, block: B:36:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d0  */
    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public final boolean mo29110sNJMl(long j, long j2, zzvj zzvjVar, ByteBuffer byteBuffer, int i, int i2, int i3, long j3, boolean z, boolean z2, zzv zzvVar) {
        long jM29215EcrQTnpuWeUzy;
        zzade zzadeVar;
        long j4;
        zzvjVar.getClass();
        long jM41136ZsNJMlCixm = j3 - m41136ZsNJMlCixm();
        int i4 = 0;
        while (true) {
            PriorityQueue priorityQueue = this.f26421xa7fb02d5;
            Long l = (Long) priorityQueue.peek();
            if (l == null || l.longValue() >= j3) {
                break;
            }
            priorityQueue.poll();
            i4++;
        }
        m29159bLdHgwGPDj(i4, 0);
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            if (!z || z2) {
                return zzaeuVar.mo29050lCixm(j3, new zzada(this, zzvjVar, i, jM41136ZsNJMlCixm));
            }
            m29133Cixm(zzvjVar, i, jM41136ZsNJMlCixm);
            return true;
        }
        zzadu zzaduVar = this.f26429npuWeUzy;
        long jM41148VOXoBRSAa = m41148VOXoBRSAa();
        zzads zzadsVar = this.f26436ZsNJMlCixm;
        int iM29232YbLdHgwGPDjtfZsN = zzaduVar.m29232YbLdHgwGPDjtfZsN(j3, j, j2, jM41148VOXoBRSAa, z, z2, zzadsVar);
        zzadv zzadvVar = this.f26443oBRSAaYbLdHgwGPDj;
        if (zzadvVar == null) {
            if (iM29232YbLdHgwGPDjtfZsN != 0) {
                long jZzc = m40135tfZsNJMlCixm().zzc();
                m29111oBRSAaYbL(jM41136ZsNJMlCixm, jZzc, zzvVar);
                m29165qkFVOXoBRS(zzvjVar, i, jM41136ZsNJMlCixm, jZzc);
                m29154Cixm(zzadsVar.m29218zyhKqkFVOX());
                return true;
            }
            if (iM29232YbLdHgwGPDjtfZsN != 1) {
                jM29215EcrQTnpuWeUzy = zzadsVar.m29215EcrQTnpuWeUzy();
                long jM29218zyhKqkFVOX = zzadsVar.m29218zyhKqkFVOX();
                if (jM29215EcrQTnpuWeUzy == this.f26425YbLdHgwGPDjtf) {
                    m29133Cixm(zzvjVar, i, jM41136ZsNJMlCixm);
                    j4 = jM29215EcrQTnpuWeUzy;
                    zzadeVar = this;
                } else {
                    m29111oBRSAaYbL(jM41136ZsNJMlCixm, jM29215EcrQTnpuWeUzy, zzvVar);
                    m29165qkFVOXoBRS(zzvjVar, i, jM41136ZsNJMlCixm, jM29215EcrQTnpuWeUzy);
                    zzadeVar = this;
                    j4 = jM29215EcrQTnpuWeUzy;
                }
                zzadeVar.m29154Cixm(jM29218zyhKqkFVOX);
                zzadeVar.f26425YbLdHgwGPDjtf = j4;
                return true;
            }
            if (iM29232YbLdHgwGPDjtfZsN != 2) {
                m29114x6321fc81(zzvjVar, i, jM41136ZsNJMlCixm);
                m29154Cixm(zzadsVar.m29218zyhKqkFVOX());
                return true;
            }
            if (iM29232YbLdHgwGPDjtfZsN == 3) {
                m29133Cixm(zzvjVar, i, jM41136ZsNJMlCixm);
                m29154Cixm(zzadsVar.m29218zyhKqkFVOX());
                return true;
            }
        } else if (iM29232YbLdHgwGPDjtfZsN != 5 && iM29232YbLdHgwGPDjtfZsN != 4) {
            zzadvVar.m29240zyhKqkFVOX(j3, zzadsVar.m29218zyhKqkFVOX());
            if (iM29232YbLdHgwGPDjtfZsN != 0) {
                long jZzc2 = m40135tfZsNJMlCixm().zzc();
                m29111oBRSAaYbL(jM41136ZsNJMlCixm, jZzc2, zzvVar);
                m29165qkFVOXoBRS(zzvjVar, i, jM41136ZsNJMlCixm, jZzc2);
                m29154Cixm(zzadsVar.m29218zyhKqkFVOX());
                return true;
            }
            if (iM29232YbLdHgwGPDjtfZsN != 1) {
                jM29215EcrQTnpuWeUzy = zzadsVar.m29215EcrQTnpuWeUzy();
                long jM29218zyhKqkFVOX2 = zzadsVar.m29218zyhKqkFVOX();
                if (jM29215EcrQTnpuWeUzy == this.f26425YbLdHgwGPDjtf) {
                    m29133Cixm(zzvjVar, i, jM41136ZsNJMlCixm);
                    j4 = jM29215EcrQTnpuWeUzy;
                    zzadeVar = this;
                } else {
                    m29111oBRSAaYbL(jM41136ZsNJMlCixm, jM29215EcrQTnpuWeUzy, zzvVar);
                    m29165qkFVOXoBRS(zzvjVar, i, jM41136ZsNJMlCixm, jM29215EcrQTnpuWeUzy);
                    zzadeVar = this;
                    j4 = jM29215EcrQTnpuWeUzy;
                }
                zzadeVar.m29154Cixm(jM29218zyhKqkFVOX2);
                zzadeVar.f26425YbLdHgwGPDjtf = j4;
                return true;
            }
            if (iM29232YbLdHgwGPDjtfZsN != 2) {
                m29114x6321fc81(zzvjVar, i, jM41136ZsNJMlCixm);
                m29154Cixm(zzadsVar.m29218zyhKqkFVOX());
                return true;
            }
            if (iM29232YbLdHgwGPDjtfZsN == 3) {
                m29133Cixm(zzvjVar, i, jM41136ZsNJMlCixm);
                m29154Cixm(zzadsVar.m29218zyhKqkFVOX());
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: በä㪁o㻿B㿏íᏕü㻽ÎṛÔ㵇ý㰳RᄧS㚰A㡀Ñშa㻩êㄗã㗫æ㨗YⅸÐᑜb㹄ÓᕿL, reason: contains not printable characters */
    public final void m29111oBRSAaYbL(long j, long j2, zzv zzvVar) {
        zzadr zzadrVar = this.f26446xm;
        if (zzadrVar != null) {
            zzadrVar.mo29040oBRSAaY(j, j2, zzvVar, m41138sNJMlC());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadt
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean mo29112RSAaYb(long j, long j2, long j3, boolean z, boolean z2) throws zzjk {
        int iM40126MlCixm;
        if (this.f26440fZsNJMlCixm != null && this.f26435hKqkFVOXoB) {
            j2 -= -this.f26426zyhKqkFVO;
        }
        if (j >= -500000 || z || (iM40126MlCixm = m40126MlCixm(j2)) == 0) {
            return false;
        }
        this.f26438bLdHgwGPD = j2;
        if (z2) {
            zzjb zzjbVar = this.f44966;
            int i = zzjbVar.f43774RSAaYb + iM40126MlCixm;
            zzjbVar.f43774RSAaYb = i;
            zzjbVar.f43781jtfZsNJMlC += this.f26418x6321fc81;
            zzjbVar.f43774RSAaYb = i + this.f26421xa7fb02d5.size();
        } else {
            this.f44966.f43775fZsNJMl++;
            m29159bLdHgwGPDj(iM40126MlCixm + this.f26421xa7fb02d5.size(), this.f26418x6321fc81);
        }
        m41114yhKqkFVOXoB();
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            zzaeuVar.mo29071oBRSAaYbLdHgwGPD(false);
        }
        return true;
    }

    /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
    public final void m29114x6321fc81(zzvj zzvjVar, int i, long j) {
        Trace.beginSection("dropVideoBuffer");
        zzvjVar.mo41031DjtfZs(i, false);
        Trace.endSection();
        m29159bLdHgwGPDj(0, 1);
    }

    @Override // com.google.android.gms.internal.ads.zzna, com.google.android.gms.internal.ads.zznc
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final String mo29115xb13f1487() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzmv
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo29116EcrQTnpuWeU(int i, Object obj) throws zzjk {
        if (i == 1) {
            m29149xd142c30e(obj);
            return;
        }
        if (i == 7) {
            obj.getClass();
            zzadr zzadrVar = (zzadr) obj;
            this.f26446xm = zzadrVar;
            zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
            if (zzaeuVar != null) {
                zzaeuVar.mo29063zyhKq(zzadrVar);
                return;
            }
            return;
        }
        if (i == 10) {
            obj.getClass();
            int iIntValue = ((Integer) obj).intValue();
            if (this.f26415GPDjtfZsN != iIntValue) {
                this.f26415GPDjtfZsN = iIntValue;
                return;
            }
            return;
        }
        if (i == 4) {
            obj.getClass();
            int iIntValue2 = ((Integer) obj).intValue();
            this.f26442Cixm = iIntValue2;
            zzvj zzvjVarM41137qkFVOXoB = m41137qkFVOXoB();
            if (zzvjVarM41137qkFVOXoB != null) {
                zzvjVarM41137qkFVOXoB.mo41038YbLdHgwG(iIntValue2);
                return;
            }
            return;
        }
        if (i == 5) {
            obj.getClass();
            int iIntValue3 = ((Integer) obj).intValue();
            this.f26453qkFVOXoBRS = iIntValue3;
            zzaeu zzaeuVar2 = this.f26440fZsNJMlCixm;
            if (zzaeuVar2 != null) {
                zzaeuVar2.mo29049EcrQTnpuWeU(iIntValue3);
                return;
            } else {
                this.f26429npuWeUzy.m29228qkFVOXoB(iIntValue3);
                return;
            }
        }
        if (i == 13) {
            obj.getClass();
            List list = (List) obj;
            if (list.equals(zzbr.f30802zyhKqkFVOX)) {
                zzaeu zzaeuVar3 = this.f26440fZsNJMlCixm;
                if (zzaeuVar3 == null || !zzaeuVar3.mo29057ixm()) {
                    return;
                }
                zzaeuVar3.mo29047RSAaYb();
                return;
            }
            this.f26434MlCixm = list;
            zzaeu zzaeuVar4 = this.f26440fZsNJMlCixm;
            if (zzaeuVar4 != null) {
                zzaeuVar4.mo29068OXoBRSAaYbL(list);
                return;
            }
            return;
        }
        if (i == 14) {
            obj.getClass();
            zzeu zzeuVar = (zzeu) obj;
            if (zzeuVar.m35222zyhKqkFVOX() == 0 || zzeuVar.m35221EcrQTnpuWeUzy() == 0) {
                return;
            }
            this.f26441vIEcr = zzeuVar;
            zzaeu zzaeuVar5 = this.f26440fZsNJMlCixm;
            if (zzaeuVar5 != null) {
                Surface surface = this.f26416RSAaYbLdHg;
                surface.getClass();
                zzaeuVar5.mo29055qkFVOXoB(surface, zzeuVar);
                return;
            }
            return;
        }
        switch (i) {
            case 16:
                obj.getClass();
                this.f26424xm = ((Integer) obj).intValue();
                zzvj zzvjVarM41137qkFVOXoB2 = m41137qkFVOXoB();
                if (zzvjVarM41137qkFVOXoB2 != null && Build.VERSION.SDK_INT >= 35) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("importance", Math.max(0, -this.f26424xm));
                    zzvjVarM41137qkFVOXoB2.mo41030yhKqkFVOX(bundle);
                    break;
                }
                break;
            case 17:
                Surface surface2 = this.f26416RSAaYbLdHg;
                m29149xd142c30e(null);
                obj.getClass();
                ((zzade) obj).mo29116EcrQTnpuWeU(1, surface2);
                break;
            case 18:
                boolean z = this.f26445bLdHgwGPDj != null;
                zznh zznhVar = (zznh) obj;
                this.f26445bLdHgwGPDj = zznhVar;
                if (z != (zznhVar != null)) {
                    m41122xb6ca75cb();
                }
                break;
            default:
                super.mo29116EcrQTnpuWeU(i, obj);
                break;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final void mo29117LdHgwGPDj() {
        super.mo29117LdHgwGPDj();
        this.f26421xa7fb02d5.clear();
        this.f26418x6321fc81 = 0;
        this.f26428Cixm = 0;
        this.f26451hKqkFVOXo = false;
        zzacn zzacnVar = this.f26450VOXoBRSAa;
        if (zzacnVar != null) {
            zzacnVar.m29037ixm();
        }
    }

    /* JADX INFO: renamed from: ᗐõᰄeῪU㖆È㜨ÉដÚ㷰zᗋû㣛yῌÅ㸮ÃℽÄ㸯ïḑÝᎊhịôᛖK㙱Ï㗁Âᜬq㩿Íₑk㤲F㖉V㜮çᳳOᥰÕネØኔXፄÞჂö㵸Òᖽä, reason: contains not printable characters */
    public final Surface m29118xe272e21e(zzvm zzvmVar) {
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            return zzaeuVar.mo29048fZsNJMl();
        }
        Surface surface = this.f26416RSAaYbLdHg;
        if (surface != null) {
            return surface;
        }
        if (m29101GPDjtfZsN(zzvmVar)) {
            return null;
        }
        zzgtj.m37382lCixm(m29167gwGPDjtfZ(zzvmVar));
        zzadg zzadgVar = this.f26455ZsNJMlCi;
        if (zzadgVar != null) {
            if (zzadgVar.f26466hKqkFVOX != zzvmVar.f44898jtfZsNJMlC) {
                m29150bLdHgwGPD();
            }
        }
        if (this.f26455ZsNJMlCi == null) {
            this.f26455ZsNJMlCi = zzadg.m29170EcrQTnpuWeUzy(this.f26427vIEcrQTnpuWeUz, zzvmVar.f44898jtfZsNJMlC);
        }
        return this.f26455ZsNJMlCi;
    }

    /* JADX INFO: renamed from: ᗝnỵÌ㒟pᘤuⴔWᛘõႁe㱅UჀÈ㮘ÉᇧÚ㸽zᨮûᚥyẨÅᬨÃ㘶Ä, reason: contains not printable characters */
    public final boolean m29119npuWeUzy(zziv zzivVar) {
        if (mo40110XoBRSAaYbLdHgw() || zzivVar.m40074RSAaYb() || this.f26437xd142c30e == -9223372036854775807L) {
            return true;
        }
        return this.f26437xd142c30e - (zzivVar.f43746jtfZsNJMlC - m41136ZsNJMlCixm()) <= 100000;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void mo29120OXoBRS() {
        if (this.f26422EcrQTnpuWeUzy > 0) {
            long jMo33866EcrQTnpuWeUzy = m40135tfZsNJMlCixm().mo33866EcrQTnpuWeUzy();
            this.f26420xb6ca75cb.m29268RSAaYb(this.f26422EcrQTnpuWeUzy, jMo33866EcrQTnpuWeUzy - this.f26454gwGPDjtfZ);
            this.f26422EcrQTnpuWeUzy = 0;
            this.f26454gwGPDjtfZ = jMo33866EcrQTnpuWeUzy;
        }
        int i = this.f26433EcrQTnpuWeU;
        if (i != 0) {
            this.f26420xb6ca75cb.m29287oBRSAaY(this.f26448oBRSAaYbLdHgw, i);
            this.f26448oBRSAaYbLdHgw = 0L;
            this.f26433EcrQTnpuWeU = 0;
        }
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            zzaeuVar.mo29043EcrQTnpuWeUzy();
        } else {
            this.f26429npuWeUzy.m29229ixm();
        }
        zzadv zzadvVar = this.f26443oBRSAaYbLdHgwGPDj;
        if (zzadvVar != null) {
            zzadvVar.m29238RSAaYb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final float mo29121kFVOXoB(float f, zzv zzvVar, zzv[] zzvVarArr) {
        zzvm zzvmVarM41132HgwGPDjtf;
        float fMax = -1.0f;
        for (zzv zzvVar2 : zzvVarArr) {
            float f2 = zzvVar2.f44842VOXoBRSAa;
            if (f2 != -1.0f) {
                fMax = Math.max(fMax, f2);
            }
        }
        float f3 = fMax == -1.0f ? -1.0f : fMax * f;
        if (this.f26445bLdHgwGPDj == null || (zzvmVarM41132HgwGPDjtf = m41132HgwGPDjtf()) == null) {
            return f3;
        }
        float fM41100puWeUzyhK = zzvmVarM41132HgwGPDjtf.m41100puWeUzyhK(zzvVar.f44849sNJMlCixm, zzvVar.f44864AaYbLdHgwGPDjtfZ);
        return f3 != -1.0f ? Math.max(f3, fM41100puWeUzyhK) : fM41100puWeUzyhK;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final void mo29122zyhKq() {
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar == null || !this.f26435hKqkFVOXoB) {
            return;
        }
        zzaeuVar.mo29046lCixm();
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void mo29123EcrQTnpuWeU(long j, long j2) throws Throwable {
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            try {
                zzaeuVar.mo29054RSAaYbLdHgwGP(j, j2);
            } catch (zzaet e) {
                throw m40103(e, e.f26594hKqkFVOX, false, 7001);
            }
        }
        super.mo29123EcrQTnpuWeU(j, j2);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public final void mo29124fZsNJMlCix(zziv zzivVar) {
        ByteBuffer byteBuffer;
        zzacn zzacnVar = this.f26450VOXoBRSAa;
        if (zzacnVar != null) {
            zzvm zzvmVarM41132HgwGPDjtf = m41132HgwGPDjtf();
            zzvmVarM41132HgwGPDjtf.getClass();
            if (zzvmVarM41132HgwGPDjtf.f44889EcrQTnpuWeUzy.equals("video/av01") && zzivVar.m40076ixm() && (byteBuffer = zzivVar.f43743RSAaYb) != null) {
                zzacnVar.m29035EcrQTnpuWeUzy(byteBuffer);
            }
        }
        this.f26428Cixm = 0;
        int iMo29134hKqkFVO = mo29134hKqkFVO(zzivVar);
        if (Build.VERSION.SDK_INT < 34 || (iMo29134hKqkFVO & 32) == 0) {
            this.f26418x6321fc81++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final int mo29125JMlC(zzvv zzvvVar, zzv zzvVar) {
        boolean z;
        String str = zzvVar.f44838EcrQTnpuWeU;
        if (!zzas.m30062EcrQTnpuWeUzy(str)) {
            return 128;
        }
        Context context = this.f26427vIEcrQTnpuWeUz;
        int i = 0;
        boolean z2 = zzvVar.f44855ixm != null;
        List listM29106xm = m29106xm(context, zzvvVar, zzvVar, z2, false);
        if (z2 && listM29106xm.isEmpty()) {
            listM29106xm = m29106xm(context, zzvvVar, zzvVar, false, false);
        }
        if (listM29106xm.isEmpty()) {
            return Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE;
        }
        if (!zzvt.m41113oBRSAaYbLdHgwGPDj(zzvVar)) {
            return Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE;
        }
        zzvm zzvmVar = (zzvm) listM29106xm.get(0);
        boolean zM41099ixm = zzvmVar.m41099ixm(context, zzvVar);
        if (!zM41099ixm) {
            int i2 = 1;
            while (true) {
                if (i2 >= listM29106xm.size()) {
                    z = true;
                    break;
                }
                zzvm zzvmVar2 = (zzvm) listM29106xm.get(i2);
                if (zzvmVar2.m41099ixm(context, zzvVar)) {
                    zM41099ixm = true;
                    z = false;
                    zzvmVar = zzvmVar2;
                    break;
                }
                i2++;
            }
        } else {
            z = true;
            break;
        }
        int i3 = true != zM41099ixm ? 3 : 4;
        int i4 = true != zzvmVar.m41104oBRSAaY(zzvVar) ? 8 : 16;
        int i5 = true != zzvmVar.f44899qkFVOXoBRSAaY ? 0 : 64;
        int i6 = true != z ? 0 : 128;
        if (Build.VERSION.SDK_INT >= 26 && "video/dolby-vision".equals(str) && !zzadb.m29091zyhKqkFVOX(context)) {
            i6 = 256;
        }
        if (zM41099ixm) {
            List listM29106xm2 = m29106xm(context, zzvvVar, zzvVar, z2, true);
            if (!listM29106xm2.isEmpty()) {
                zzvm zzvmVar3 = (zzvm) zzwf.m41171oBRSAaY(context, listM29106xm2, zzvVar).get(0);
                if (zzvmVar3.m41099ixm(context, zzvVar) && zzvmVar3.m41104oBRSAaY(zzvVar)) {
                    i = 32;
                }
            }
        }
        return i3 | i4 | i | i5 | i6;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final boolean mo29126puWeUzyh(zzv zzvVar) throws zzjk {
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar == null || zzaeuVar.mo29057ixm()) {
            return true;
        }
        try {
            zzaeuVar.mo29065jtfZsNJMlC(zzvVar);
            return true;
        } catch (zzaet e) {
            throw m40103(e, zzvVar, false, 7000);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final void mo29127NJMlC(zziz zzizVar) {
        this.f26420xb6ca75cb.m29280YbLdHgwGPDjtfZsN(zzizVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void mo29128kFVOXoBRSAaY(zzv[] zzvVarArr, long j, long j2, zzxk zzxkVar) {
        super.mo29128kFVOXoBRSAaY(zzvVarArr, j, j2, zzxkVar);
        m29129zyhKqkFVO(zzxkVar);
        zzadv zzadvVar = this.f26443oBRSAaYbLdHgwGPDj;
        if (zzadvVar != null) {
            zzadvVar.m29238RSAaYb();
        }
    }

    /* JADX INFO: renamed from: ᧀÈ㹅É㱲Ú㨵zἙûᗠyᾯÅ㿈Ã㛆Ä㵀ïᜣÝ㛪hᔅôᴲKすÏᅰÂᕭqᅌÍᣮkᦱF㮗Vᜠç㱿O㘈Õ, reason: contains not printable characters */
    public final void m29129zyhKqkFVO(zzxk zzxkVar) {
        int iMo30793oBRSAaY;
        zzbf zzbfVarM40122YbLdHgwG = m40122YbLdHgwG();
        if (zzbfVarM40122YbLdHgwG.m30953qkFVOXoBRSAaY() || (iMo30793oBRSAaY = zzbfVarM40122YbLdHgwG.mo30793oBRSAaY(zzxkVar.f45073zyhKqkFVOX)) == -1) {
            this.f26437xd142c30e = -9223372036854775807L;
        } else {
            this.f26437xd142c30e = zzbfVarM40122YbLdHgwG.mo30789RSAaYb(iMo30793oBRSAaY, new zzbd(), false).f29109RSAaYb;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final boolean mo29130eUzyhK(long j) {
        if (m41127npuWeUzy() == -9223372036854775807L || j < this.f26438bLdHgwGPD) {
            return false;
        }
        long jM41152x9b5a29ab = m41152x9b5a29ab();
        return jM41152x9b5a29ab == -9223372036854775807L || j > jM41152x9b5a29ab;
    }

    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ, reason: contains not printable characters */
    public final boolean m29131Cixm(zziv zzivVar) {
        return zzivVar.f43746jtfZsNJMlC < m40133Cixm();
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final void mo29132TnpuWeUzyhK(String str, zzvg zzvgVar, long j, long j2) {
        this.f26420xb6ca75cb.m29266EcrQTnpuWeUzy(str, j, j2);
        this.f26417GPDjtfZsNJ = m29103xm(str);
        zzvm zzvmVarM41132HgwGPDjtf = m41132HgwGPDjtf();
        zzvmVarM41132HgwGPDjtf.getClass();
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(zzvmVarM41132HgwGPDjtf.f44889EcrQTnpuWeUzy)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : zzvmVarM41132HgwGPDjtf.m41093EcrQTnpuWeUzy()) {
                if (codecProfileLevel.profile == 16384) {
                    z = true;
                    break;
                }
            }
        }
        this.f26449hKqkFVOX = z;
    }

    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
    public final void m29133Cixm(zzvj zzvjVar, int i, long j) {
        Trace.beginSection("skipVideoBuffer");
        zzvjVar.mo41031DjtfZs(i, false);
        Trace.endSection();
        this.f44966.f43781jtfZsNJMlC++;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final int mo29134hKqkFVO(zziv zzivVar) {
        return (Build.VERSION.SDK_INT < 34 || this.f26445bLdHgwGPDj == null || !m29131Cixm(zzivVar) || m29119npuWeUzy(zzivVar)) ? 0 : 32;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final void mo29135XoBRSAaYbLdH(Exception exc) {
        zzeg.m34740jtfZsNJMlC("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f26420xb6ca75cb.m29269fZsNJMl(exc);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public final void mo29136zyhKq(long j) {
        super.mo29136zyhKq(j);
        this.f26418x6321fc81--;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void mo29137OXoBRSAa(long j, boolean z, boolean z2) throws zzjk {
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null && !z) {
            zzaeuVar.mo29071oBRSAaYbLdHgwGPD(true);
        }
        if (z2) {
            this.f26438bLdHgwGPD = j;
        }
        super.mo29137OXoBRSAa(j, z, z2);
        if (this.f26440fZsNJMlCixm == null) {
            this.f26429npuWeUzy.m29223DjtfZs();
        }
        zzadv zzadvVar = this.f26443oBRSAaYbLdHgwGPDj;
        if (zzadvVar != null) {
            zzadvVar.m29238RSAaYb();
        }
        if (z) {
            zzaeu zzaeuVar2 = this.f26440fZsNJMlCixm;
            if (zzaeuVar2 != null) {
                zzaeuVar2.mo29059qkFVOXoB(false);
            } else {
                this.f26429npuWeUzy.m29225fZsNJMl(false);
            }
        }
        this.f26430Cixm = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void mo29138YbLdHgwGPDjtfZsN(zzbf zzbfVar) {
        zzxk zzxkVarM40100vIEcrQTnpuWeU = m40100vIEcrQTnpuWeU();
        if (zzxkVarM40100vIEcrQTnpuWeU != null) {
            m29129zyhKqkFVO(zzxkVarM40100vIEcrQTnpuWeU);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final void mo29139RSAaYbLdHgwGPDjt(zzv zzvVar, MediaFormat mediaFormat) {
        zzvj zzvjVarM41137qkFVOXoB = m41137qkFVOXoB();
        if (zzvjVarM41137qkFVOXoB != null) {
            zzvjVarM41137qkFVOXoB.mo41038YbLdHgwG(this.f26442Cixm);
        }
        mediaFormat.getClass();
        boolean z = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
        int integer = z ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
        int integer2 = z ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
        float f = zzvVar.f44862LdHgwGPDjtfZsNJM;
        int i = zzvVar.f44843RSAaY;
        if (i == 90 || i == 270) {
            f = 1.0f / f;
            int i2 = integer2;
            integer2 = integer;
            integer = i2;
        }
        this.f26452hKqkFVOX = new zzbv(integer, integer2, f);
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar == null || !this.f26419npuWeUzy) {
            this.f26429npuWeUzy.m29236oBRSAaY(zzvVar.f44842VOXoBRSAa);
        } else {
            zzt zztVarM41078zyhKqkFVOX = zzvVar.m41078zyhKqkFVOX();
            zztVarM41078zyhKqkFVOX.m40887Cixm(integer);
            zztVarM41078zyhKqkFVOX.m40822yhKqkFVOX(integer2);
            zztVarM41078zyhKqkFVOX.m40820EcrQTnpuWeUzy(f);
            zzv zzvVarM40858RSAaYbLdHgwGP = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
            int i3 = this.f26432sNJMlCixm;
            List listM37552EcrQTnpuWeU = this.f26434MlCixm;
            if (listM37552EcrQTnpuWeU == null) {
                listM37552EcrQTnpuWeU = zzgwm.m37552EcrQTnpuWeU();
            }
            zzaeuVar.mo29053DjtfZsNJMl(1, zzvVarM40858RSAaYbLdHgwGP, m41148VOXoBRSAa(), i3, listM37552EcrQTnpuWeU);
            this.f26432sNJMlCixm = 2;
        }
        this.f26419npuWeUzy = false;
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void mo29140sNJMlCixm() {
        try {
            super.mo29140sNJMlCixm();
        } finally {
            this.f26439Cixm = false;
            this.f26426zyhKqkFVO = -9223372036854775807L;
            m29150bLdHgwGPD();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean mo29141ixm() {
        if (!super.mo29141ixm()) {
            return false;
        }
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        return zzaeuVar == null || zzaeuVar.mo29060puWeUzyhK();
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public final zzjc mo29142qkFVOXoBRSAaY(zzlw zzlwVar) throws zzjk {
        zzjc zzjcVarMo29142qkFVOXoBRSAaY = super.mo29142qkFVOXoBRSAaY(zzlwVar);
        zzv zzvVar = zzlwVar.f44064EcrQTnpuWeUzy;
        zzvVar.getClass();
        this.f26420xb6ca75cb.m29277ixm(zzvVar, zzjcVarMo29142qkFVOXoBRSAaY);
        zzadv zzadvVar = this.f26443oBRSAaYbLdHgwGPDj;
        if (zzadvVar != null) {
            zzadvVar.m29238RSAaYb();
        }
        return zzjcVarMo29142qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void mo29143EcrQTnpuWeUz() {
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar == null) {
            this.f26429npuWeUzy.m29230puWeUzyhK();
            return;
        }
        int i = this.f26432sNJMlCixm;
        if (i == 0 || i == 1) {
            this.f26432sNJMlCixm = 0;
        } else {
            zzaeuVar.mo29069zyhKqkFVOX();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void mo29144YbLdHgw() {
        this.f26422EcrQTnpuWeUzy = 0;
        this.f26454gwGPDjtfZ = m40135tfZsNJMlCixm().mo33866EcrQTnpuWeUzy();
        this.f26448oBRSAaYbLdHgw = 0L;
        this.f26433EcrQTnpuWeU = 0;
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            zzaeuVar.mo29061zyhKqkFVOX();
        } else {
            this.f26429npuWeUzy.m29222EcrQTnpuWeUzy();
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0028  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a2  */
    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final boolean mo29145EcrQTnpuWeUzyhK(zziv zzivVar) {
        boolean z;
        ByteBuffer byteBuffer;
        boolean z2 = false;
        if (m29119npuWeUzy(zzivVar)) {
            return false;
        }
        boolean zM29131Cixm = m29131Cixm(zzivVar);
        zzadv zzadvVar = this.f26443oBRSAaYbLdHgwGPDj;
        if (zzadvVar != null) {
            long jM29237EcrQTnpuWeUzy = zzadvVar.m29237EcrQTnpuWeUzy(zzivVar.f43746jtfZsNJMlC);
            if (jM29237EcrQTnpuWeUzy == -9223372036854775807L || jM29237EcrQTnpuWeUzy >= this.f26456ixm) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        if ((!zM29131Cixm && !z) || zzivVar.m40081oBRSAaY()) {
            return false;
        }
        if (!zzivVar.m40079jtfZsNJMlC()) {
            zzacn zzacnVar = this.f26450VOXoBRSAa;
            if (zzacnVar != null) {
                zzvm zzvmVarM41132HgwGPDjtf = m41132HgwGPDjtf();
                zzvmVarM41132HgwGPDjtf.getClass();
                if (zzvmVarM41132HgwGPDjtf.f44889EcrQTnpuWeUzy.equals("video/av01") && (byteBuffer = zzivVar.f43743RSAaYb) != null) {
                    boolean z3 = zM29131Cixm || this.f26428Cixm <= 0;
                    ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                    byteBufferAsReadOnlyBuffer.flip();
                    int iM29038zyhKqkFVOX = zzacnVar.m29038zyhKqkFVOX(byteBufferAsReadOnlyBuffer, z3);
                    if (iM29038zyhKqkFVOX == 0) {
                        zzivVar.mo40078zyhKqkFVOX();
                    } else if (iM29038zyhKqkFVOX != byteBufferAsReadOnlyBuffer.limit()) {
                        zzadd zzaddVar = this.f26431fZsNJMlCixm;
                        zzaddVar.getClass();
                        if (zzaddVar.f26410ixm + iM29038zyhKqkFVOX < byteBufferAsReadOnlyBuffer.capacity() && !zzivVar.m40089YbLdHgwGPDjtfZsN()) {
                            ByteBuffer byteBuffer2 = zzivVar.f43743RSAaYb;
                            byteBuffer2.getClass();
                            byteBuffer2.position(iM29038zyhKqkFVOX);
                        }
                    }
                }
            }
            if (z2) {
                if (zM29131Cixm) {
                    this.f44966.f43774RSAaYb++;
                    return z2;
                }
                this.f26421xa7fb02d5.add(Long.valueOf(zzivVar.f43746jtfZsNJMlC));
                this.f26428Cixm++;
            }
            return z2;
        }
        zzivVar.mo40078zyhKqkFVOX();
        z2 = true;
        if (z2) {
            if (zM29131Cixm) {
                this.f44966.f43774RSAaYb++;
                return z2;
            }
            this.f26421xa7fb02d5.add(Long.valueOf(zzivVar.f43746jtfZsNJMlC));
            this.f26428Cixm++;
        }
        return z2;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final void mo29146npuWeUzy(String str) {
        this.f26420xb6ca75cb.m29278puWeUzyhK(str);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final List mo29147qkFVOXoBRSAaY(zzvv zzvvVar, zzv zzvVar, boolean z) {
        Context context = this.f26427vIEcrQTnpuWeUz;
        return zzwf.m41171oBRSAaY(context, m29106xm(context, zzvvVar, zzvVar, false, false), zzvVar);
    }

    /* JADX INFO: renamed from: 㙣ÉⳊÚ㞷z㭚û㤫y㯉Å㴻ÃⅥÄ㫏ïᘘÝữh㩳ô, reason: contains not printable characters */
    public final boolean m29148zyh(zzvm zzvmVar) {
        if (this.f26440fZsNJMlCixm != null) {
            return true;
        }
        Surface surface = this.f26416RSAaYbLdHg;
        return (surface != null && surface.isValid()) || m29101GPDjtfZsN(zzvmVar) || m29167gwGPDjtfZ(zzvmVar);
    }

    /* JADX INFO: renamed from: 㙰ãṌæ㒖YㆇÐ㲁bㄼÓὐL㖞dᎻHⶈì㔩gዚwၸá㵕G㟫P㒣D㲇jᲒÇᴐt㶽âᇝÛラf㼉Á㲻àᓺZ㝍èṞÙហsᠨN㢻J㹒Àᚲð㰐M㷘éℝú, reason: contains not printable characters */
    public final void m29149xd142c30e(Object obj) throws zzjk {
        Surface surface = obj instanceof Surface ? (Surface) obj : null;
        if (this.f26416RSAaYbLdHg == surface) {
            if (surface != null) {
                m29161oBRSAaYbLdHgw();
                Surface surface2 = this.f26416RSAaYbLdHg;
                if (surface2 == null || !this.f26423gwGPDjtfZsNJ) {
                    return;
                }
                this.f26420xb6ca75cb.m29284qkFVOXoBRSAaY(surface2);
                return;
            }
            return;
        }
        this.f26416RSAaYbLdHg = surface;
        if (this.f26440fZsNJMlCixm == null) {
            this.f26429npuWeUzy.m29224RSAaYb(surface);
        }
        this.f26423gwGPDjtfZsNJ = false;
        int iMo40121ixm = mo40121ixm();
        zzvj zzvjVarM41137qkFVOXoB = m41137qkFVOXoB();
        if (zzvjVarM41137qkFVOXoB != null && this.f26440fZsNJMlCixm == null) {
            zzvm zzvmVarM41132HgwGPDjtf = m41132HgwGPDjtf();
            zzvmVarM41132HgwGPDjtf.getClass();
            if (!m29148zyh(zzvmVarM41132HgwGPDjtf) || this.f26417GPDjtfZsNJ) {
                m41150oBRSAaYbLdHgwGPD();
                m41121x30d4d93a();
            } else {
                Surface surfaceM29118xe272e21e = m29118xe272e21e(zzvmVarM41132HgwGPDjtf);
                if (surfaceM29118xe272e21e != null) {
                    zzvjVarM41137qkFVOXoB.mo41032RSAaYb(surfaceM29118xe272e21e);
                } else {
                    if (Build.VERSION.SDK_INT < 35) {
                        throw new IllegalStateException();
                    }
                    zzvjVarM41137qkFVOXoB.mo41034EcrQTnpuWeU();
                }
            }
        }
        if (surface != null) {
            m29161oBRSAaYbLdHgw();
        } else {
            this.f26447ZsNJMlCi = null;
            zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
            if (zzaeuVar != null) {
                zzaeuVar.mo29044DjtfZs();
            }
        }
        if (iMo40121ixm == 2) {
            zzaeu zzaeuVar2 = this.f26440fZsNJMlCixm;
            if (zzaeuVar2 != null) {
                zzaeuVar2.mo29059qkFVOXoB(true);
            } else {
                this.f26429npuWeUzy.m29225fZsNJMl(true);
            }
        }
    }

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public final void m29150bLdHgwGPD() {
        zzadg zzadgVar = this.f26455ZsNJMlCi;
        if (zzadgVar != null) {
            zzadgVar.release();
            this.f26455ZsNJMlCi = null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final zzvl mo29151Cixm(Throwable th, zzvm zzvmVar) {
        return new zzacy(th, zzvmVar, this.f26416RSAaYbLdHg);
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final boolean mo29152AaYbLdHgwGPDjtfZ() {
        boolean zM41130xb182ba07 = m41130xb182ba07();
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            return zzaeuVar.mo29045hKqkFVOXoB(zM41130xb182ba07);
        }
        if (zM41130xb182ba07 && m41137qkFVOXoB() == null) {
            return true;
        }
        return this.f26429npuWeUzy.m29226lCixm(zM41130xb182ba07);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final void mo29153sNJMlCixm() {
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            zzaeuVar.mo29062YbLdHgwGPDjtfZsN();
        } else if (m41146bLdHgwGPDjt() != -9223372036854775807L) {
            m41146bLdHgwGPDjt();
        }
    }

    /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷, reason: contains not printable characters */
    public final void m29154Cixm(long j) {
        zzjb zzjbVar = this.f44966;
        zzjbVar.f43780YbLdHgwGPDjtfZsN += j;
        zzjbVar.f43773DjtfZs++;
        this.f26448oBRSAaYbLdHgw += j;
        this.f26433EcrQTnpuWeU++;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final boolean mo29155Cixm() {
        zzvm zzvmVarM41132HgwGPDjtf = m41132HgwGPDjtf();
        if (this.f26440fZsNJMlCixm != null && zzvmVarM41132HgwGPDjtf != null) {
            String str = zzvmVarM41132HgwGPDjtf.f44896zyhKqkFVOX;
            if (str.equals("c2.mtk.avc.decoder") || str.equals("c2.mtk.hevc.decoder")) {
                return true;
            }
        }
        return super.mo29155Cixm();
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void mo29157VOXoBRSAaYb() {
        this.f26447ZsNJMlCi = null;
        this.f26437xd142c30e = -9223372036854775807L;
        this.f26423gwGPDjtfZsNJ = false;
        this.f26451hKqkFVOXo = true;
        try {
            super.mo29157VOXoBRSAaYb();
        } finally {
            zzaeo zzaeoVar = this.f26420xb6ca75cb;
            zzaeoVar.m29271lCixm(this.f44966);
            zzaeoVar.m29282jtfZsNJMlC(zzbv.f30956RSAaYb);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt, com.google.android.gms.internal.ads.zzix, com.google.android.gms.internal.ads.zzna
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void mo29158jtfZsNJMlC(float f, float f2) throws zzjk {
        super.mo29158jtfZsNJMlC(f, f2);
        zzaeu zzaeuVar = this.f26440fZsNJMlCixm;
        if (zzaeuVar != null) {
            zzaeuVar.mo29067qkFVOXoBRSAaY(f);
        } else {
            this.f26429npuWeUzy.m29233zyhKq(f);
        }
        zzadv zzadvVar = this.f26443oBRSAaYbLdHgwGPDj;
        if (zzadvVar != null) {
            zzadvVar.m29239ixm(f);
        }
    }

    /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ, reason: contains not printable characters */
    public final void m29159bLdHgwGPDj(int i, int i2) {
        zzjb zzjbVar = this.f44966;
        zzjbVar.f43778puWeUzyhK += i;
        int i3 = i + i2;
        zzjbVar.f43782qkFVOXoBRSAaY += i3;
        this.f26422EcrQTnpuWeUzy += i3;
        int i4 = this.f26430Cixm + i3;
        this.f26430Cixm = i4;
        zzjbVar.f43776lCixm = Math.max(i4, zzjbVar.f43776lCixm);
    }

    /* JADX INFO: renamed from: 㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi, reason: contains not printable characters */
    public final /* synthetic */ Surface m29160ZsNJMlCi() {
        return this.f26416RSAaYbLdHg;
    }

    /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
    public final void m29161oBRSAaYbLdHgw() {
        zzbv zzbvVar = this.f26447ZsNJMlCi;
        if (zzbvVar != null) {
            this.f26420xb6ca75cb.m29282jtfZsNJMlC(zzbvVar);
        }
    }

    /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m29164hKqkFVOX() {
        this.f26420xb6ca75cb.m29284qkFVOXoBRSAaY(this.f26416RSAaYbLdHg);
        this.f26423gwGPDjtfZsNJ = true;
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public final zzjc mo29163fZsNJMl(zzvm zzvmVar, zzv zzvVar, zzv zzvVar2) {
        int i;
        int i2;
        int i3;
        zzjc zzjcVarM41102jtfZsNJMlC = zzvmVar.m41102jtfZsNJMlC(zzvVar, zzvVar2);
        int i4 = zzjcVarM41102jtfZsNJMlC.f43788oBRSAaY;
        zzadd zzaddVar = this.f26431fZsNJMlCixm;
        zzaddVar.getClass();
        if (zzvVar2.f44849sNJMlCixm > zzaddVar.f26411zyhKqkFVOX || zzvVar2.f44864AaYbLdHgwGPDjtfZ > zzaddVar.f26409EcrQTnpuWeUzy) {
            i4 |= 256;
        }
        if (m29105EcrQTnpuWeU(zzvmVar, zzvVar2) > zzaddVar.f26410ixm) {
            i4 |= 64;
        }
        if (this.f26453qkFVOXoBRS != Integer.MIN_VALUE) {
            float f = zzvVar.f44842VOXoBRSAa;
            if (f != -1.0f) {
                float f2 = zzvVar2.f44842VOXoBRSAa;
                if (f2 != -1.0f && Math.abs(f2 - f) > 1.0f && ((i3 = Build.VERSION.SDK_INT) < 30 || (i3 == 30 && Build.MODEL.startsWith("MiTV")))) {
                    i4 |= 65536;
                }
            }
        }
        String str = zzvmVar.f44896zyhKqkFVOX;
        if (i4 != 0) {
            i2 = 0;
            i = i4;
        } else {
            i = 0;
            i2 = zzjcVarM41102jtfZsNJMlC.f43785RSAaYb;
        }
        return new zzjc(str, zzvVar, zzvVar2, i2, i);
    }

    /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S, reason: contains not printable characters */
    public final void m29165qkFVOXoBRS(zzvj zzvjVar, int i, long j, long j2) {
        Trace.beginSection("releaseOutputBuffer");
        zzvjVar.mo41046zyhKqkFVOX(i, j2);
        Trace.endSection();
        this.f44966.f43783oBRSAaY++;
        this.f26430Cixm = 0;
        if (this.f26440fZsNJMlCixm == null) {
            zzbv zzbvVar = this.f26452hKqkFVOX;
            if (!zzbvVar.equals(zzbv.f30956RSAaYb) && !zzbvVar.equals(this.f26447ZsNJMlCi)) {
                this.f26447ZsNJMlCi = zzbvVar;
                this.f26420xb6ca75cb.m29282jtfZsNJMlC(zzbvVar);
            }
            if (!this.f26429npuWeUzy.m29234jtfZsNJMlC() || this.f26416RSAaYbLdHg == null) {
                return;
            }
            m29164hKqkFVOX();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final boolean mo29166oBRSAaYb(zzvm zzvmVar) {
        return m29148zyh(zzvmVar);
    }

    /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù, reason: contains not printable characters */
    public final boolean m29167gwGPDjtfZ(zzvm zzvmVar) {
        if (m29103xm(zzvmVar.f44896zyhKqkFVOX)) {
            return false;
        }
        return !zzvmVar.f44898jtfZsNJMlC || zzadg.m29171zyhKqkFVOX(this.f26427vIEcrQTnpuWeUz);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x0130  */
    /* JADX WARN: Code duplicated, block: B:105:0x013a  */
    /* JADX WARN: Code duplicated, block: B:108:0x0144  */
    /* JADX WARN: Code duplicated, block: B:111:0x014e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0158  */
    /* JADX WARN: Code duplicated, block: B:117:0x0162  */
    /* JADX WARN: Code duplicated, block: B:120:0x016c  */
    /* JADX WARN: Code duplicated, block: B:123:0x0176  */
    /* JADX WARN: Code duplicated, block: B:126:0x0180  */
    /* JADX WARN: Code duplicated, block: B:129:0x018a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0194  */
    /* JADX WARN: Code duplicated, block: B:135:0x019e  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:144:0x01bc  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:150:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:153:0x01da  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:159:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:162:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:165:0x0202  */
    /* JADX WARN: Code duplicated, block: B:168:0x020c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0216  */
    /* JADX WARN: Code duplicated, block: B:174:0x0220  */
    /* JADX WARN: Code duplicated, block: B:177:0x022a  */
    /* JADX WARN: Code duplicated, block: B:180:0x0234  */
    /* JADX WARN: Code duplicated, block: B:183:0x023e  */
    /* JADX WARN: Code duplicated, block: B:186:0x0248  */
    /* JADX WARN: Code duplicated, block: B:189:0x0253  */
    /* JADX WARN: Code duplicated, block: B:192:0x025d  */
    /* JADX WARN: Code duplicated, block: B:195:0x0267  */
    /* JADX WARN: Code duplicated, block: B:198:0x0271  */
    /* JADX WARN: Code duplicated, block: B:201:0x027b  */
    /* JADX WARN: Code duplicated, block: B:204:0x0285  */
    /* JADX WARN: Code duplicated, block: B:207:0x028f  */
    /* JADX WARN: Code duplicated, block: B:210:0x0299  */
    /* JADX WARN: Code duplicated, block: B:213:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:216:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:219:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:225:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:228:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:231:0x02df  */
    /* JADX WARN: Code duplicated, block: B:234:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:237:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:240:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:243:0x0307  */
    /* JADX WARN: Code duplicated, block: B:246:0x0311  */
    /* JADX WARN: Code duplicated, block: B:249:0x031b  */
    /* JADX WARN: Code duplicated, block: B:252:0x0325  */
    /* JADX WARN: Code duplicated, block: B:255:0x032f  */
    /* JADX WARN: Code duplicated, block: B:258:0x0339  */
    /* JADX WARN: Code duplicated, block: B:261:0x0343  */
    /* JADX WARN: Code duplicated, block: B:264:0x034d  */
    /* JADX WARN: Code duplicated, block: B:267:0x0357  */
    /* JADX WARN: Code duplicated, block: B:270:0x0362  */
    /* JADX WARN: Code duplicated, block: B:273:0x036c  */
    /* JADX WARN: Code duplicated, block: B:276:0x0376  */
    /* JADX WARN: Code duplicated, block: B:279:0x0380  */
    /* JADX WARN: Code duplicated, block: B:282:0x038a  */
    /* JADX WARN: Code duplicated, block: B:285:0x0394  */
    /* JADX WARN: Code duplicated, block: B:288:0x039e  */
    /* JADX WARN: Code duplicated, block: B:291:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:294:0x03b2  */
    /* JADX WARN: Code duplicated, block: B:297:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:300:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:303:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:306:0x03da  */
    /* JADX WARN: Code duplicated, block: B:309:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:312:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:315:0x03f8  */
    /* JADX WARN: Code duplicated, block: B:318:0x0402  */
    /* JADX WARN: Code duplicated, block: B:321:0x040c  */
    /* JADX WARN: Code duplicated, block: B:324:0x0416  */
    /* JADX WARN: Code duplicated, block: B:327:0x0420  */
    /* JADX WARN: Code duplicated, block: B:330:0x042a  */
    /* JADX WARN: Code duplicated, block: B:333:0x0434  */
    /* JADX WARN: Code duplicated, block: B:336:0x043e  */
    /* JADX WARN: Code duplicated, block: B:339:0x0448  */
    /* JADX WARN: Code duplicated, block: B:342:0x0452  */
    /* JADX WARN: Code duplicated, block: B:345:0x045c  */
    /* JADX WARN: Code duplicated, block: B:348:0x0466  */
    /* JADX WARN: Code duplicated, block: B:351:0x0470  */
    /* JADX WARN: Code duplicated, block: B:354:0x047a  */
    /* JADX WARN: Code duplicated, block: B:357:0x0484  */
    /* JADX WARN: Code duplicated, block: B:360:0x048e  */
    /* JADX WARN: Code duplicated, block: B:363:0x0498  */
    /* JADX WARN: Code duplicated, block: B:366:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:369:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:372:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:375:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:378:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:381:0x04d4  */
    /* JADX WARN: Code duplicated, block: B:384:0x04de  */
    /* JADX WARN: Code duplicated, block: B:387:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:390:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:393:0x04fc  */
    /* JADX WARN: Code duplicated, block: B:396:0x0506  */
    /* JADX WARN: Code duplicated, block: B:399:0x0510  */
    /* JADX WARN: Code duplicated, block: B:402:0x051a  */
    /* JADX WARN: Code duplicated, block: B:405:0x0524  */
    /* JADX WARN: Code duplicated, block: B:408:0x052f  */
    /* JADX WARN: Code duplicated, block: B:411:0x0539  */
    /* JADX WARN: Code duplicated, block: B:414:0x0543  */
    /* JADX WARN: Code duplicated, block: B:417:0x054d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0071  */
    /* JADX WARN: Code duplicated, block: B:420:0x0557  */
    /* JADX WARN: Code duplicated, block: B:423:0x0561  */
    /* JADX WARN: Code duplicated, block: B:426:0x056b  */
    /* JADX WARN: Code duplicated, block: B:429:0x0575  */
    /* JADX WARN: Code duplicated, block: B:432:0x057f  */
    /* JADX WARN: Code duplicated, block: B:435:0x0589  */
    /* JADX WARN: Code duplicated, block: B:438:0x0593  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075 A[Catch: all -> 0x006e, TRY_ENTER, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0673, B:10:0x0013, B:12:0x001a, B:508:0x066f, B:43:0x0075, B:46:0x0080, B:78:0x00df, B:501:0x065b), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:441:0x059d  */
    /* JADX WARN: Code duplicated, block: B:444:0x05a7  */
    /* JADX WARN: Code duplicated, block: B:447:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:450:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:453:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:456:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:459:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:462:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:465:0x05ed  */
    /* JADX WARN: Code duplicated, block: B:468:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:46:0x0080 A[Catch: all -> 0x006e, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0673, B:10:0x0013, B:12:0x001a, B:508:0x066f, B:43:0x0075, B:46:0x0080, B:78:0x00df, B:501:0x065b), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:471:0x0600  */
    /* JADX WARN: Code duplicated, block: B:474:0x0609  */
    /* JADX WARN: Code duplicated, block: B:477:0x0612  */
    /* JADX WARN: Code duplicated, block: B:480:0x061b  */
    /* JADX WARN: Code duplicated, block: B:483:0x0624  */
    /* JADX WARN: Code duplicated, block: B:486:0x062d  */
    /* JADX WARN: Code duplicated, block: B:489:0x0636  */
    /* JADX WARN: Code duplicated, block: B:492:0x063f  */
    /* JADX WARN: Code duplicated, block: B:495:0x0648  */
    /* JADX WARN: Code duplicated, block: B:498:0x0651  */
    /* JADX WARN: Code duplicated, block: B:49:0x008a  */
    /* JADX WARN: Code duplicated, block: B:501:0x065b A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0673, B:10:0x0013, B:12:0x001a, B:508:0x066f, B:43:0x0075, B:46:0x0080, B:78:0x00df, B:501:0x065b), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:505:0x0665  */
    /* JADX WARN: Code duplicated, block: B:52:0x0093  */
    /* JADX WARN: Code duplicated, block: B:55:0x009c  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:76:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00df A[Catch: all -> 0x006e, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:7:0x000d, B:509:0x0673, B:10:0x0013, B:12:0x001a, B:508:0x066f, B:43:0x0075, B:46:0x0080, B:78:0x00df, B:501:0x065b), top: B:514:0x000d }] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:87:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:90:0x0108  */
    /* JADX WARN: Code duplicated, block: B:93:0x0112  */
    /* JADX WARN: Code duplicated, block: B:96:0x011c  */
    /* JADX WARN: Code duplicated, block: B:99:0x0126  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:324:0x0416
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡, reason: contains not printable characters */
    public static final boolean m29103xm(java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 2292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzade.m29103xm(java.lang.String):boolean");
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final zzvg mo29113lCixm(zzvm zzvmVar, zzv zzvVar, MediaCrypto mediaCrypto, float f) {
        int i;
        zzadd zzaddVar;
        Point pointM41097lCixm;
        int i2;
        zzv[] zzvVarArr;
        byte b;
        boolean z;
        Pair pairM34078oBRSAaY;
        int iM29102EcrQTnpuWeUzy;
        zzv[] zzvVarArrM40127ixm = m40127ixm();
        int length = zzvVarArrM40127ixm.length;
        int iM29105EcrQTnpuWeU = m29105EcrQTnpuWeU(zzvmVar, zzvVar);
        int i3 = zzvVar.f44864AaYbLdHgwGPDjtfZ;
        int i4 = zzvVar.f44849sNJMlCixm;
        if (length == 1) {
            if (iM29105EcrQTnpuWeU != -1 && (iM29102EcrQTnpuWeUzy = m29102EcrQTnpuWeUzy(zzvmVar, zzvVar)) != -1) {
                iM29105EcrQTnpuWeU = Math.min((int) (iM29105EcrQTnpuWeU * 1.5f), iM29102EcrQTnpuWeUzy);
            }
            zzaddVar = new zzadd(i4, i3, iM29105EcrQTnpuWeU);
            i = 35;
        } else {
            int iMax = i3;
            int iMax2 = i4;
            int i5 = 0;
            boolean z2 = false;
            i = 35;
            while (i5 < length) {
                zzv zzvVarM40858RSAaYbLdHgwGP = zzvVarArrM40127ixm[i5];
                zzi zziVar = zzvVar.f44834lCixm;
                if (zziVar != null && zzvVarM40858RSAaYbLdHgwGP.f44834lCixm == null) {
                    zzt zztVarM41078zyhKqkFVOX = zzvVarM40858RSAaYbLdHgwGP.m41078zyhKqkFVOX();
                    zztVarM41078zyhKqkFVOX.m40890oBRSAaY(zziVar);
                    zzvVarM40858RSAaYbLdHgwGP = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
                }
                if (zzvmVar.m41102jtfZsNJMlC(zzvVar, zzvVarM40858RSAaYbLdHgwGP).f43785RSAaYb != 0) {
                    int i6 = zzvVarM40858RSAaYbLdHgwGP.f44849sNJMlCixm;
                    b = -1;
                    if (i6 != -1) {
                        zzvVarArr = zzvVarArrM40127ixm;
                        if (zzvVarM40858RSAaYbLdHgwGP.f44864AaYbLdHgwGPDjtfZ != -1) {
                            z = false;
                        }
                        z2 |= z;
                        iMax2 = Math.max(iMax2, i6);
                        iMax = Math.max(iMax, zzvVarM40858RSAaYbLdHgwGP.f44864AaYbLdHgwGPDjtfZ);
                        iM29105EcrQTnpuWeU = Math.max(iM29105EcrQTnpuWeU, m29105EcrQTnpuWeU(zzvmVar, zzvVarM40858RSAaYbLdHgwGP));
                    } else {
                        zzvVarArr = zzvVarArrM40127ixm;
                    }
                    z = true;
                    z2 |= z;
                    iMax2 = Math.max(iMax2, i6);
                    iMax = Math.max(iMax, zzvVarM40858RSAaYbLdHgwGP.f44864AaYbLdHgwGPDjtfZ);
                    iM29105EcrQTnpuWeU = Math.max(iM29105EcrQTnpuWeU, m29105EcrQTnpuWeU(zzvmVar, zzvVarM40858RSAaYbLdHgwGP));
                } else {
                    zzvVarArr = zzvVarArrM40127ixm;
                    b = -1;
                }
                i5++;
                zzvVarArrM40127ixm = zzvVarArr;
            }
            if (z2) {
                StringBuilder sb = new StringBuilder(String.valueOf(iMax2).length() + 44 + String.valueOf(iMax).length());
                sb.append("Resolutions unknown. Codec max resolution: ");
                sb.append(iMax2);
                sb.append("x");
                sb.append(iMax);
                zzeg.m34738ixm("MediaCodecVideoRenderer", sb.toString());
                boolean z3 = i3 > i4;
                int i7 = z3 ? i3 : i4;
                int i8 = true != z3 ? i3 : i4;
                int[] iArr = f26412oBRSAaYbL;
                int i9 = 0;
                while (true) {
                    if (i9 < 9) {
                        float f2 = i8;
                        float f3 = i7;
                        int i10 = iArr[i9];
                        int i11 = i9;
                        float f4 = i10;
                        if (i10 > i7 && (i2 = (int) (f4 * (f2 / f3))) > i8) {
                            int i12 = i7;
                            int i13 = true != z3 ? i10 : i2;
                            if (true != z3) {
                                i10 = i2;
                            }
                            pointM41097lCixm = zzvmVar.m41097lCixm(i13, i10);
                            float f5 = zzvVar.f44842VOXoBRSAa;
                            if (pointM41097lCixm != null) {
                                if (zzvmVar.m41103qkFVOXoBRSAaY(pointM41097lCixm.x, pointM41097lCixm.y, f5)) {
                                    break;
                                }
                            }
                            i9 = i11 + 1;
                            i7 = i12;
                            i8 = i8;
                            z3 = z3;
                        }
                    }
                    pointM41097lCixm = null;
                    break;
                }
                if (pointM41097lCixm != null) {
                    iMax2 = Math.max(iMax2, pointM41097lCixm.x);
                    iMax = Math.max(iMax, pointM41097lCixm.y);
                    zzt zztVarM41078zyhKqkFVOX2 = zzvVar.m41078zyhKqkFVOX();
                    zztVarM41078zyhKqkFVOX2.m40887Cixm(iMax2);
                    zztVarM41078zyhKqkFVOX2.m40822yhKqkFVOX(iMax);
                    iM29105EcrQTnpuWeU = Math.max(iM29105EcrQTnpuWeU, m29102EcrQTnpuWeUzy(zzvmVar, zztVarM41078zyhKqkFVOX2.m40858RSAaYbLdHgwGP()));
                    StringBuilder sb2 = new StringBuilder(String.valueOf(iMax2).length() + 35 + String.valueOf(iMax).length());
                    sb2.append("Codec max resolution adjusted to: ");
                    sb2.append(iMax2);
                    sb2.append("x");
                    sb2.append(iMax);
                    zzeg.m34738ixm("MediaCodecVideoRenderer", sb2.toString());
                }
            }
            zzaddVar = new zzadd(iMax2, iMax, iM29105EcrQTnpuWeU);
        }
        String str = zzvmVar.f44894ixm;
        this.f26431fZsNJMlCixm = zzaddVar;
        boolean z4 = this.f26444bLdHgwGPDjt;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", i4);
        mediaFormat.setInteger("height", i3);
        zzej.m34813zyhKqkFVOX(mediaFormat, zzvVar.f44850DjtfZsNJMl);
        float f6 = zzvVar.f44842VOXoBRSAa;
        if (f6 != -1.0f) {
            mediaFormat.setFloat("frame-rate", f6);
        }
        zzej.m34812EcrQTnpuWeUzy(mediaFormat, "rotation-degrees", zzvVar.f44843RSAaY);
        zzi zziVar2 = zzvVar.f44834lCixm;
        if (zziVar2 != null) {
            zzej.m34812EcrQTnpuWeUzy(mediaFormat, "color-transfer", zziVar2.f43180ixm);
            zzej.m34812EcrQTnpuWeUzy(mediaFormat, "color-standard", zziVar2.f43181zyhKqkFVOX);
            zzej.m34812EcrQTnpuWeUzy(mediaFormat, "color-range", zziVar2.f43178EcrQTnpuWeUzy);
            byte[] bArr = zziVar2.f43179RSAaYb;
            if (bArr != null) {
                mediaFormat.setByteBuffer("hdr-static-info", ByteBuffer.wrap(bArr));
            }
        }
        if ("video/dolby-vision".equals(zzvVar.f44838EcrQTnpuWeU) && (pairM34078oBRSAaY = zzdq.m34078oBRSAaY(zzvVar)) != null) {
            zzej.m34812EcrQTnpuWeUzy(mediaFormat, "profile", ((Integer) pairM34078oBRSAaY.first).intValue());
        }
        mediaFormat.setInteger("max-width", zzaddVar.f26411zyhKqkFVOX);
        mediaFormat.setInteger("max-height", zzaddVar.f26409EcrQTnpuWeUzy);
        zzej.m34812EcrQTnpuWeUzy(mediaFormat, "max-input-size", zzaddVar.f26410ixm);
        mediaFormat.setInteger("priority", 0);
        if (f != -1.0f) {
            mediaFormat.setFloat("operating-rate", f);
        }
        if (z4) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (Build.VERSION.SDK_INT >= i) {
            mediaFormat.setInteger("importance", Math.max(0, -this.f26424xm));
        }
        m41154ixm(mediaFormat);
        Surface surfaceM29118xe272e21e = m29118xe272e21e(zzvmVar);
        if (this.f26440fZsNJMlCixm != null && !zzfl.m35686lCixm(this.f26427vIEcrQTnpuWeUz)) {
            mediaFormat.setInteger(dlDaqGe.UnfNHQIM, 0);
        }
        return zzvg.m41088EcrQTnpuWeUzy(zzvmVar, mediaFormat, zzvVar, surfaceM29118xe272e21e, null);
    }

    @Override // com.google.android.gms.internal.ads.zzvt
    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public final void mo29156DjtfZsNJ(zziv zzivVar) {
        if (this.f26449hKqkFVOX) {
            ByteBuffer byteBuffer = zzivVar.f43747qkFVOXoBRSAaY;
            byteBuffer.getClass();
            if (byteBuffer.remaining() >= 7) {
                byte b = byteBuffer.get();
                short s = byteBuffer.getShort();
                short s2 = byteBuffer.getShort();
                byte b2 = byteBuffer.get();
                byte b3 = byteBuffer.get();
                byteBuffer.position(0);
                if (b == -75 && s == 60 && s2 == 1 && b2 == 4) {
                    if (b3 == 0 || b3 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        zzvj zzvjVarM41137qkFVOXoB = m41137qkFVOXoB();
                        zzvjVarM41137qkFVOXoB.getClass();
                        Bundle bundle = new Bundle();
                        bundle.putByteArray(heJnkK.nbMQ, bArr);
                        zzvjVarM41137qkFVOXoB.mo41030yhKqkFVOX(bundle);
                    }
                }
            }
        }
    }
}
