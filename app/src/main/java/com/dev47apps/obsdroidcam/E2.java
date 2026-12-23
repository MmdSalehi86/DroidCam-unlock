package com.dev47apps.obsdroidcam;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;

/* JADX INFO: loaded from: classes2.dex */
public final class E2 extends AbstractC1523zi {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SideSheetBehavior f16748zyhKqkFVOX;

    public E2(SideSheetBehavior sideSheetBehavior) {
        this.f16748zyhKqkFVOX = sideSheetBehavior;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float mo17294EcrQTnpuWeUzy(int i) {
        float fMo17296RSAaYb = mo17296RSAaYb();
        return (i - fMo17296RSAaYb) / (mo17300ixm() - fMo17296RSAaYb);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean mo17295DjtfZs(float f, float f2) {
        return Ai.m16957zyhKqkFVOX(f, f2) && Math.abs(f) > ((float) this.f16748zyhKqkFVOX.m46335RSAaYbLdHg());
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int mo17296RSAaYb() {
        return (-this.f16748zyhKqkFVOX.m46365tfZsNJMlCixm()) - this.f16748zyhKqkFVOX.m46356MlCixm();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean mo17297fZsNJMl(float f) {
        return f > 0.0f;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int mo17298lCixm() {
        return 1;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean mo17299qkFVOXoB(View view, float f) {
        return Math.abs(((float) view.getLeft()) + (f * this.f16748zyhKqkFVOX.m46340())) > this.f16748zyhKqkFVOX.m46349Cixm();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int mo17300ixm() {
        return Math.max(0, this.f16748zyhKqkFVOX.m46355zyhK() + this.f16748zyhKqkFVOX.m46356MlCixm());
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int mo17301puWeUzyhK(CoordinatorLayout coordinatorLayout) {
        return coordinatorLayout.getLeft();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int mo17302zyhKqkFVOX(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.leftMargin;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean mo17303YbLdHgwGPDjtfZsN(View view) {
        return view.getRight() < (mo17300ixm() - mo17296RSAaYb()) / 2;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void mo17304zyhKq(ViewGroup.MarginLayoutParams marginLayoutParams, int i, int i2) {
        if (i <= this.f16748zyhKqkFVOX.m46342Cixm()) {
            marginLayoutParams.leftMargin = i2;
        }
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int mo17305jtfZsNJMlC() {
        return -this.f16748zyhKqkFVOX.m46365tfZsNJMlCixm();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int mo17306qkFVOXoBRSAaY(View view) {
        return view.getRight() + this.f16748zyhKqkFVOX.m46356MlCixm();
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1523zi
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int mo17307oBRSAaY() {
        return this.f16748zyhKqkFVOX.m46356MlCixm();
    }
}
