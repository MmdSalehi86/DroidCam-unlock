package com.google.android.gms.internal.ads;

import android.media.MediaFormat;
import android.view.Surface;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzacv implements zzaeu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzadv f26375EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Queue f26376RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public zzadr f26377fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Executor f26378lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzaec f26379ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public zzaer f26380puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzadu f26381zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzv f26382jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f26383qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Surface f26384oBRSAaY;

    public zzacv(zzadu zzaduVar, zzadv zzadvVar, zzdo zzdoVar) {
        this.f26381zyhKqkFVOX = zzaduVar;
        this.f26375EcrQTnpuWeUzy = zzadvVar;
        zzaduVar.m29235qkFVOXoBRSAaY(zzdoVar);
        this.f26379ixm = new zzaec(new zzacu(this, null), zzaduVar, zzadvVar);
        this.f26376RSAaYb = new ArrayDeque();
        this.f26382jtfZsNJMlC = new zzt().m40858RSAaYbLdHgwGP();
        this.f26383qkFVOXoBRSAaY = -9223372036854775807L;
        this.f26380puWeUzyhK = zzaer.f26593zyhKqkFVOX;
        this.f26378lCixm = new Executor() { // from class: com.google.android.gms.internal.ads.zzacq
            @Override // java.util.concurrent.Executor
            public final /* synthetic */ void execute(Runnable runnable) {
            }
        };
        this.f26377fZsNJMl = new zzadr() { // from class: com.google.android.gms.internal.ads.zzaco
            @Override // com.google.android.gms.internal.ads.zzadr
            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public final /* synthetic */ void mo29040oBRSAaY(long j, long j2, zzv zzvVar, MediaFormat mediaFormat) {
            }
        };
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo29043EcrQTnpuWeUzy() {
        this.f26375EcrQTnpuWeUzy.m29238RSAaYb();
        this.f26381zyhKqkFVOX.m29229ixm();
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo29044DjtfZs() {
        this.f26384oBRSAaY = null;
        this.f26381zyhKqkFVOX.m29224RSAaYb(null);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final boolean mo29045hKqkFVOXoB(boolean z) {
        return this.f26381zyhKqkFVOX.m29226lCixm(z);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void mo29046lCixm() {
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo29047RSAaYb() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Surface mo29048fZsNJMl() {
        Surface surface = this.f26384oBRSAaY;
        surface.getClass();
        return surface;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo29049EcrQTnpuWeU(int i) {
        this.f26381zyhKqkFVOX.m29228qkFVOXoB(i);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean mo29050lCixm(long j, zzaes zzaesVar) {
        this.f26376RSAaYb.add(zzaesVar);
        this.f26379ixm.m29265oBRSAaY(j);
        this.f26378lCixm.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzacp
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f26367hKqkFVOX.m29072hKqkFVOX();
            }
        });
        return true;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final /* synthetic */ Surface m29051lCixm() {
        return this.f26384oBRSAaY;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final /* synthetic */ Executor m29052sNJMlCixm() {
        return this.f26378lCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void mo29053DjtfZsNJMl(int i, zzv zzvVar, long j, int i2, List list) {
        zzgtj.m37382lCixm(list.isEmpty());
        int i3 = zzvVar.f44849sNJMlCixm;
        zzv zzvVar2 = this.f26382jtfZsNJMlC;
        if (i3 != zzvVar2.f44849sNJMlCixm || zzvVar.f44864AaYbLdHgwGPDjtfZ != zzvVar2.f44864AaYbLdHgwGPDjtfZ) {
            this.f26379ixm.m29261ixm(i3, zzvVar.f44864AaYbLdHgwGPDjtfZ);
        }
        float f = zzvVar.f44842VOXoBRSAa;
        if (f != this.f26382jtfZsNJMlC.f44842VOXoBRSAa) {
            this.f26381zyhKqkFVOX.m29236oBRSAaY(f);
        }
        this.f26382jtfZsNJMlC = zzvVar;
        if (j != this.f26383qkFVOXoBRSAaY) {
            this.f26379ixm.m29260RSAaYb(i2, j);
            this.f26383qkFVOXoBRSAaY = j;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo29054RSAaYbLdHgwGP(long j, long j2) throws zzaet {
        try {
            this.f26379ixm.m29259EcrQTnpuWeUzy(j, j2);
        } catch (zzjk e) {
            throw new zzaet(e, this.f26382jtfZsNJMlC);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void mo29055qkFVOXoB(Surface surface, zzeu zzeuVar) {
        this.f26384oBRSAaY = surface;
        this.f26381zyhKqkFVOX.m29224RSAaYb(surface);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo29056ixm(zzaer zzaerVar, Executor executor) {
        this.f26380puWeUzyhK = zzaerVar;
        this.f26378lCixm = executor;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean mo29057ixm() {
        return true;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ Queue m29058EcrQTnpuWeUz() {
        return this.f26376RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void mo29059qkFVOXoB(boolean z) {
        this.f26381zyhKqkFVOX.m29225fZsNJMl(z);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean mo29060puWeUzyhK() {
        return this.f26379ixm.m29264qkFVOXoBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo29061zyhKqkFVOX() {
        this.f26375EcrQTnpuWeUzy.m29238RSAaYb();
        this.f26381zyhKqkFVOX.m29222EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo29062YbLdHgwGPDjtfZsN() {
        this.f26379ixm.m29263jtfZsNJMlC();
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void mo29063zyhKq(zzadr zzadrVar) {
        this.f26377fZsNJMl = zzadrVar;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final /* synthetic */ zzadr m29064AaYbLdHgwGPDjtfZ() {
        return this.f26377fZsNJMl;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean mo29065jtfZsNJMlC(zzv zzvVar) {
        return true;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final /* synthetic */ zzaer m29066xm() {
        return this.f26380puWeUzyhK;
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo29067qkFVOXoBRSAaY(float f) {
        this.f26381zyhKqkFVOX.m29233zyhKq(f);
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo29068OXoBRSAaYbL(List list) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo29069zyhKqkFVOX() {
        this.f26381zyhKqkFVOX.m29230puWeUzyhK();
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo29070oBRSAaY(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.ads.zzaeu
    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void mo29071oBRSAaYbLdHgwGPD(boolean z) {
        if (z) {
            this.f26381zyhKqkFVOX.m29223DjtfZs();
        }
        this.f26375EcrQTnpuWeUzy.m29238RSAaYb();
        this.f26379ixm.m29262zyhKqkFVOX();
        this.f26376RSAaYb.clear();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ void m29072hKqkFVOX() {
        this.f26380puWeUzyhK.mo29088zyhKqkFVOX();
    }
}
