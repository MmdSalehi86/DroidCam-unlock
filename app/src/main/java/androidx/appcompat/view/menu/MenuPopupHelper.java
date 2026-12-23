package androidx.appcompat.view.menu;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import androidx.appcompat.R;
import androidx.core.view.GravityCompat;

/* JADX INFO: loaded from: classes.dex */
public class MenuPopupHelper implements MenuHelper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final MenuBuilder f877EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final PopupWindow.OnDismissListener f878DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f879RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public MenuPopup f880fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public MenuPresenter.Callback f881lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f882ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f883puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f884zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f885YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public View f886jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f887qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f888oBRSAaY;

    public MenuPopupHelper(Context context, MenuBuilder menuBuilder, View view, boolean z, int i) {
        this(context, menuBuilder, view, z, i, 0);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m855EcrQTnpuWeUzy() {
        if (m857RSAaYb()) {
            this.f880fZsNJMl.dismiss();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m856DjtfZs(int i, int i2, boolean z, boolean z2) {
        MenuPopup menuPopupM861ixm = m861ixm();
        menuPopupM861ixm.mo722lCixm(z2);
        if (z) {
            if ((GravityCompat.m4834EcrQTnpuWeUzy(this.f887qkFVOXoBRSAaY, this.f886jtfZsNJMlC.getLayoutDirection()) & 7) == 5) {
                i -= this.f886jtfZsNJMlC.getWidth();
            }
            menuPopupM861ixm.mo723DjtfZsNJMl(i);
            menuPopupM861ixm.mo730xm(i2);
            int i3 = (int) ((this.f884zyhKqkFVOX.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            menuPopupM861ixm.m853EcrQTnpuWeU(new Rect(i - i3, i2 - i3, i + i3, i2 + i3));
        }
        menuPopupM861ixm.show();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m857RSAaYb() {
        MenuPopup menuPopup = this.f880fZsNJMl;
        return menuPopup != null && menuPopup.mo727zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m858fZsNJMl(MenuPresenter.Callback callback) {
        this.f881lCixm = callback;
        MenuPopup menuPopup = this.f880fZsNJMl;
        if (menuPopup != null) {
            menuPopup.mo708qkFVOXoBRSAaY(callback);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m859lCixm(PopupWindow.OnDismissListener onDismissListener) {
        this.f885YbLdHgwGPDjtfZsN = onDismissListener;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m860qkFVOXoB() {
        if (m857RSAaYb()) {
            return true;
        }
        if (this.f886jtfZsNJMlC == null) {
            return false;
        }
        m856DjtfZs(0, 0, false, false);
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public MenuPopup m861ixm() {
        if (this.f880fZsNJMl == null) {
            this.f880fZsNJMl = m863zyhKqkFVOX();
        }
        return this.f880fZsNJMl;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m862puWeUzyhK(int i) {
        this.f887qkFVOXoBRSAaY = i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MenuPopup m863zyhKqkFVOX() {
        Display defaultDisplay = ((WindowManager) this.f884zyhKqkFVOX.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        MenuPopup cascadingMenuPopup = Math.min(point.x, point.y) >= this.f884zyhKqkFVOX.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width) ? new CascadingMenuPopup(this.f884zyhKqkFVOX, this.f886jtfZsNJMlC, this.f879RSAaYb, this.f888oBRSAaY, this.f882ixm) : new StandardMenuPopup(this.f884zyhKqkFVOX, this.f877EcrQTnpuWeUzy, this.f886jtfZsNJMlC, this.f879RSAaYb, this.f888oBRSAaY, this.f882ixm);
        cascadingMenuPopup.mo728YbLdHgwGPDjtfZsN(this.f877EcrQTnpuWeUzy);
        cascadingMenuPopup.mo725ixm(this.f878DjtfZs);
        cascadingMenuPopup.mo724RSAaYbLdHgwGP(this.f886jtfZsNJMlC);
        cascadingMenuPopup.mo708qkFVOXoBRSAaY(this.f881lCixm);
        cascadingMenuPopup.mo732zyhKqkFVOX(this.f883puWeUzyhK);
        cascadingMenuPopup.mo731OXoBRSAaYbL(this.f887qkFVOXoBRSAaY);
        return cascadingMenuPopup;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m864YbLdHgwGPDjtfZsN() {
        if (!m860qkFVOXoB()) {
            throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m865zyhKq(int i, int i2) {
        if (m857RSAaYb()) {
            return true;
        }
        if (this.f886jtfZsNJMlC == null) {
            return false;
        }
        m856DjtfZs(i, i2, true, true);
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m866jtfZsNJMlC(View view) {
        this.f886jtfZsNJMlC = view;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m867qkFVOXoBRSAaY(boolean z) {
        this.f883puWeUzyhK = z;
        MenuPopup menuPopup = this.f880fZsNJMl;
        if (menuPopup != null) {
            menuPopup.mo732zyhKqkFVOX(z);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo868oBRSAaY() {
        this.f880fZsNJMl = null;
        PopupWindow.OnDismissListener onDismissListener = this.f885YbLdHgwGPDjtfZsN;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public MenuPopupHelper(Context context, MenuBuilder menuBuilder, View view, boolean z, int i, int i2) {
        this.f887qkFVOXoBRSAaY = 8388611;
        this.f878DjtfZs = new PopupWindow.OnDismissListener() { // from class: androidx.appcompat.view.menu.MenuPopupHelper.1
            @Override // android.widget.PopupWindow.OnDismissListener
            public void onDismiss() {
                MenuPopupHelper.this.mo868oBRSAaY();
            }
        };
        this.f884zyhKqkFVOX = context;
        this.f877EcrQTnpuWeUzy = menuBuilder;
        this.f886jtfZsNJMlC = view;
        this.f882ixm = z;
        this.f879RSAaYb = i;
        this.f888oBRSAaY = i2;
    }
}
