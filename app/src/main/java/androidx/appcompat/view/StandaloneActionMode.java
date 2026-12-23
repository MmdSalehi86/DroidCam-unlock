package androidx.appcompat.view;

import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public class StandaloneActionMode extends ActionMode implements MenuBuilder.Callback {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f620lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Context f621VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public ActionBarContextView f622RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f623zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public MenuBuilder f624ZsNJMlCixm;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public ActionMode.Callback f625LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public WeakReference f626jtfZsNJMlC;

    public StandaloneActionMode(Context context, ActionBarContextView actionBarContextView, ActionMode.Callback callback, boolean z) {
        this.f621VOXoBRSAa = context;
        this.f622RSAaY = actionBarContextView;
        this.f625LdHgwGPDjtfZsNJM = callback;
        MenuBuilder menuBuilderM806Cixm = new MenuBuilder(actionBarContextView.getContext()).m806Cixm(1);
        this.f624ZsNJMlCixm = menuBuilderM806Cixm;
        menuBuilderM806Cixm.mo781YbLdHgwGPDjtfZsN(this);
        this.f620lCixm = z;
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo355EcrQTnpuWeUzy(MenuBuilder menuBuilder) {
        mo550YbLdHgwGPDjtfZsN();
        this.f622RSAaY.mo876qkFVOXoBRSAaY();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo542DjtfZs() {
        return this.f622RSAaY.m888YbLdHgwGPDjtfZsN();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public View mo543RSAaYb() {
        WeakReference weakReference = this.f626jtfZsNJMlC;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public CharSequence mo544lCixm() {
        return this.f622RSAaY.getTitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public void mo545DjtfZsNJMl(boolean z) {
        super.mo545DjtfZsNJMl(z);
        this.f622RSAaY.setTitleOptional(z);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public void mo546RSAaYbLdHgwGP(CharSequence charSequence) {
        this.f622RSAaY.setSubtitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo547qkFVOXoB(View view) {
        this.f622RSAaY.setCustomView(view);
        this.f626jtfZsNJMlC = view != null ? new WeakReference(view) : null;
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo549ixm() {
        if (this.f623zyhKqkFVO) {
            return;
        }
        this.f623zyhKqkFVO = true;
        this.f625LdHgwGPDjtfZsNJM.mo435zyhKqkFVOX(this);
    }

    @Override // androidx.appcompat.view.menu.MenuBuilder.Callback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public boolean mo396zyhKqkFVOX(MenuBuilder menuBuilder, MenuItem menuItem) {
        return this.f625LdHgwGPDjtfZsNJM.mo433RSAaYb(this, menuItem);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo550YbLdHgwGPDjtfZsN() {
        this.f625LdHgwGPDjtfZsNJM.mo434ixm(this, this.f624ZsNJMlCixm);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public void mo551zyhKq(int i) {
        mo546RSAaYbLdHgwGP(this.f621VOXoBRSAa.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public MenuInflater mo552jtfZsNJMlC() {
        return new SupportMenuInflater(this.f622RSAaY.getContext());
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public CharSequence mo553qkFVOXoBRSAaY() {
        return this.f622RSAaY.getSubtitle();
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo554OXoBRSAaYbL(CharSequence charSequence) {
        this.f622RSAaY.setTitle(charSequence);
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo555zyhKqkFVOX(int i) {
        mo554OXoBRSAaYbL(this.f621VOXoBRSAa.getString(i));
    }

    @Override // androidx.appcompat.view.ActionMode
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public Menu mo556oBRSAaY() {
        return this.f624ZsNJMlCixm;
    }
}
