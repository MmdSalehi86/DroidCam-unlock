package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.Looper;
import com.dev47apps.obsdroidcam.RH;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzwj implements zzxm {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzbf f45002jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public zzqf f45003qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Looper f45004oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ArrayList f45001zyhKqkFVOX = new ArrayList(1);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final HashSet f44998EcrQTnpuWeUzy = new HashSet(1);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzxu f45000ixm = new zzxu();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzui f44999RSAaYb = new zzui();

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo41172EcrQTnpuWeUzy(Handler handler, zzxv zzxvVar) {
        this.f45000ixm.m41255EcrQTnpuWeUzy(handler, zzxvVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo41173DjtfZs(zzxl zzxlVar, zzin zzinVar, zzqf zzqfVar) {
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f45004oBRSAaY;
        boolean z = true;
        if (looper != null && looper != looperMyLooper) {
            z = false;
        }
        zzgtj.m37387zyhKqkFVOX(z);
        this.f45003qkFVOXoBRSAaY = zzqfVar;
        zzbf zzbfVar = this.f45002jtfZsNJMlC;
        this.f45001zyhKqkFVOX.add(zzxlVar);
        if (this.f45004oBRSAaY == null) {
            this.f45004oBRSAaY = looperMyLooper;
            this.f44998EcrQTnpuWeUzy.add(zzxlVar);
            mo41187zyhKq(zzinVar);
        } else if (zzbfVar != null) {
            mo41185puWeUzyhK(zzxlVar);
            zzxlVar.mo40420zyhKqkFVOX(this, zzbfVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo41174RSAaYb(Handler handler, zzuj zzujVar) {
        this.f44999RSAaYb.m41018EcrQTnpuWeUzy(handler, zzujVar);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public abstract void mo41175EcrQTnpuWeU();

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo41176lCixm(zzxl zzxlVar) {
        ArrayList arrayList = this.f45001zyhKqkFVOX;
        arrayList.remove(zzxlVar);
        if (!arrayList.isEmpty()) {
            mo41186YbLdHgwGPDjtfZsN(zzxlVar);
            return;
        }
        this.f45004oBRSAaY = null;
        this.f45002jtfZsNJMlC = null;
        this.f45003qkFVOXoBRSAaY = null;
        this.f44998EcrQTnpuWeUzy.clear();
        mo41175EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final zzui m41177lCixm(zzxk zzxkVar) {
        return this.f44999RSAaYb.m41020zyhKqkFVOX(0, zzxkVar);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean m41178sNJMlCixm() {
        return !this.f44998EcrQTnpuWeUzy.isEmpty();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final zzxu m41179DjtfZsNJMl(zzxk zzxkVar) {
        return this.f45000ixm.m41260zyhKqkFVOX(0, zzxkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public /* synthetic */ zzbf mo41180OXoBRSAa() {
        return RH.m18705EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void mo41181RSAaYbLdHgwGP() {
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void mo41182qkFVOXoB() {
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public /* synthetic */ boolean mo41183sNJMlCixm() {
        return RH.m18706ixm(this);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final zzxu m41184ixm(int i, zzxk zzxkVar) {
        return this.f45000ixm.m41260zyhKqkFVOX(0, zzxkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo41185puWeUzyhK(zzxl zzxlVar) {
        this.f45004oBRSAaY.getClass();
        HashSet hashSet = this.f44998EcrQTnpuWeUzy;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.add(zzxlVar);
        if (zIsEmpty) {
            mo41182qkFVOXoB();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo41186YbLdHgwGPDjtfZsN(zzxl zzxlVar) {
        HashSet hashSet = this.f44998EcrQTnpuWeUzy;
        boolean zIsEmpty = hashSet.isEmpty();
        hashSet.remove(zzxlVar);
        if (zIsEmpty || !hashSet.isEmpty()) {
            return;
        }
        mo41181RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public abstract void mo41187zyhKq(zzin zzinVar);

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final zzqf m41188AaYbLdHgwGPDjtfZ() {
        zzqf zzqfVar = this.f45003qkFVOXoBRSAaY;
        zzqfVar.getClass();
        return zzqfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public /* synthetic */ void mo41189jtfZsNJMlC(zzak zzakVar) {
        RH.m18707zyhKqkFVOX(this, zzakVar);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final zzui m41190xm(int i, zzxk zzxkVar) {
        return this.f44999RSAaYb.m41020zyhKqkFVOX(0, zzxkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo41191qkFVOXoBRSAaY(zzxv zzxvVar) {
        this.f45000ixm.m41258ixm(zzxvVar);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m41192OXoBRSAaYbL(zzbf zzbfVar) {
        this.f45002jtfZsNJMlC = zzbfVar;
        ArrayList arrayList = this.f45001zyhKqkFVOX;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zzxl) arrayList.get(i)).mo40420zyhKqkFVOX(this, zzbfVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzxm
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo41193oBRSAaY(zzuj zzujVar) {
        this.f44999RSAaYb.m41019ixm(zzujVar);
    }
}
