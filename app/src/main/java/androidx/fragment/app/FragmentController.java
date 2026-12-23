package androidx.fragment.app;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import androidx.core.util.Preconditions;

/* JADX INFO: loaded from: classes.dex */
public class FragmentController {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FragmentHostCallback f6512zyhKqkFVOX;

    public FragmentController(FragmentHostCallback fragmentHostCallback) {
        this.f6512zyhKqkFVOX = fragmentHostCallback;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static FragmentController m6636EcrQTnpuWeUzy(FragmentHostCallback fragmentHostCallback) {
        return new FragmentController((FragmentHostCallback) Preconditions.m4745lCixm(fragmentHostCallback, "callbacks == null"));
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public FragmentManager m6637DjtfZs() {
        return this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m6638RSAaYb(MenuItem menuItem) {
        return this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6794jtfZsNJMlC(menuItem);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m6639fZsNJMl() {
        this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6795Cixm();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m6640lCixm() {
        this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6742x6428a58a();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m6641qkFVOXoB() {
        this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6694sNJMl();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m6642ixm() {
        this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6716VOXoBRSAa();
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m6643puWeUzyhK() {
        this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6793Cixm();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m6644zyhKqkFVOX(Fragment fragment) {
        FragmentHostCallback fragmentHostCallback = this.f6512zyhKqkFVOX;
        fragmentHostCallback.f6517LdHgwGPDjtfZsNJM.m6775zyhKq(fragmentHostCallback, fragmentHostCallback, fragment);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m6645YbLdHgwGPDjtfZsN() {
        return this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6773MlCixm(true);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public View m6646zyhKq(View view, String str, Context context, AttributeSet attributeSet) {
        return this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6780HgwGPDjtfZsNJMl().onCreateView(view, str, context, attributeSet);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m6647jtfZsNJMlC() {
        this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6735ZsNJMlCixm();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m6648qkFVOXoBRSAaY() {
        this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6791VOXoBRSAaYb();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m6649oBRSAaY() {
        this.f6512zyhKqkFVOX.f6517LdHgwGPDjtfZsNJM.m6724zyhKqkFVO();
    }
}
