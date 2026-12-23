package com.google.android.gms.dynamic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes2.dex */
public final class SupportFragmentWrapper extends IFragmentWrapper.Stub {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Fragment f26133hKqkFVOX;

    public SupportFragmentWrapper(Fragment fragment) {
        this.f26133hKqkFVOX = fragment;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static SupportFragmentWrapper m28861AaYbLdH(Fragment fragment) {
        if (fragment != null) {
            return new SupportFragmentWrapper(fragment);
        }
        return null;
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    public final Bundle zzc() {
        return this.f26133hKqkFVOX.m6573OXoBRSAaYbL();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final IObjectWrapper mo28832EcrQTnpuWeUzy() {
        return ObjectWrapper.m28858xa7fb02d5(this.f26133hKqkFVOX.m6538qkFVOXoB());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ၺðጡMፇéᤃúបlဟþ㷩ùᰇòᨿÿ㫬CᲛµᐃñᬒå㺼iᐸx㶪mㆉËⲮë㡿ሳဥ㐭㰁ᇻ㩎㕁 */
    public final void mo28833MlCixm(Intent intent) {
        this.f26133hKqkFVOX.m6587xm(intent);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü */
    public final void mo28834yhKqkFVOXoB(boolean z) {
        this.f26133hKqkFVOX.m6559bLdHgwGPD(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final boolean mo28835DjtfZs() {
        return this.f26133hKqkFVOX.m6486x30d4d93a();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final IObjectWrapper mo28836RSAaYb() {
        return ObjectWrapper.m28858xa7fb02d5(this.f26133hKqkFVOX.m6490xb13f1487());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ᒕcጋr㵾îቦQᗅøㆼTᗫnⵯÌᾰpゾuᖋWㄥõ㸛e㕮UᮝÈ㫲ÉᲈÚ㨂zᏽû㒌yዳÅᐬÃᆦÄ㶌ï㞚ÝᢼhᏧô㴋K㤔Ï */
    public final void mo28837crQTnpuWeUzyhK(Intent intent, int i) {
        this.f26133hKqkFVOX.startActivityForResult(intent, i);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final boolean mo28838fZsNJMl() {
        return this.f26133hKqkFVOX.m6473vIEcrQTnpuWeU();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final boolean mo28839EcrQTnpuWeU() {
        return this.f26133hKqkFVOX.m6515kFVOXoBRSAaY();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final IObjectWrapper mo28840lCixm() {
        return ObjectWrapper.m28858xa7fb02d5(this.f26133hKqkFVOX.m6485());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final boolean mo28841lCixm() {
        return this.f26133hKqkFVOX.m6500AaYbLdH();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final boolean mo28842RSAaYbLdHgwGP() {
        return this.f26133hKqkFVOX.m6543xm();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo28843qkFVOXoB() {
        return this.f26133hKqkFVOX.m6493Cixm();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ⱠE㗑c㹩rㄚî㹳QユøᲝT㶀n㪨Ì㑭p㔌u㦩Wᜢõᯔe㽇U㺝È㴞ÉỳÚᜧzⱦûⰐyℛÅ㶞Ã */
    public final void mo28844EcrQTnpuWeUzy(boolean z) {
        this.f26133hKqkFVOX.m6474GPDjtfZsN(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final IFragmentWrapper mo28845ixm() {
        return m28861AaYbLdH(this.f26133hKqkFVOX.m6502EcrQTnpuWeU());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ⷀÔↅýጃR㮨S㣯AⲤÑᚒaᬑê㽅ãⲡæ㞮YᏴÐ㞟bၿÓ㽫LⲴdねHቩìἆg㓕w㬷á㪄G㬴P */
    public final void mo28846RSAaYbLdHgwGP(boolean z) {
        this.f26133hKqkFVOX.m6589oBRSAaYbLdHgw(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ */
    public final void mo28847qkFVOXoB(boolean z) {
        this.f26133hKqkFVOX.m6588ZsNJMlCi(z);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final int mo28848puWeUzyhK() {
        return this.f26133hKqkFVOX.m6549YbLdHgwG();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final IFragmentWrapper mo28849YbLdHgwGPDjtfZsN() {
        return m28861AaYbLdH(this.f26133hKqkFVOX.m6507LdHgwGPDjtfZ());
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C */
    public final void mo28850sNJMlC(IObjectWrapper iObjectWrapper) {
        View view = (View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        Preconditions.m28484qkFVOXoB(view);
        this.f26133hKqkFVOX.m6479RSAaYbLdHg(view);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final boolean mo28851zyhKq() {
        return this.f26133hKqkFVOX.m6475RSAaYbLdHg();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: 㡓UᒋÈếÉᦾÚỷzὼû㹐y㺻Å㐨ÃẢÄဏï㯖ÝἨhᏫô㿧KㇲÏ㾄Â㫴qᜟÍ */
    public final void mo28852UzyhKq(IObjectWrapper iObjectWrapper) {
        View view = (View) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        Preconditions.m28484qkFVOXoB(view);
        this.f26133hKqkFVOX.m6520Cixm(view);
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final String mo28853jtfZsNJMlC() {
        return this.f26133hKqkFVOX.m6585Cixm();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final int mo28854qkFVOXoBRSAaY() {
        return this.f26133hKqkFVOX.m6584jtfZsNJMlC();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final boolean mo28855OXoBRSAaYbL() {
        return this.f26133hKqkFVOX.m6484EcrQTnpuW();
    }

    @Override // com.google.android.gms.dynamic.IFragmentWrapper
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final boolean mo28856oBRSAaY() {
        return this.f26133hKqkFVOX.m6581VOXoBRSAaYb();
    }
}
