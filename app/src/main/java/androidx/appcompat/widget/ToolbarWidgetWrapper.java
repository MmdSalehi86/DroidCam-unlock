package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import androidx.appcompat.R;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.view.menu.ActionMenuItem;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuPresenter;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewPropertyAnimatorCompat;
import androidx.core.view.ViewPropertyAnimatorListenerAdapter;
import com.applovin.mediation.ZD.FVRkcAUBdBL;

/* JADX INFO: loaded from: classes.dex */
public class ToolbarWidgetWrapper implements DecorToolbar {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f1770EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Window.Callback f1771DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public View f1772RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public CharSequence f1773fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f1774EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public CharSequence f1775lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f1776RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f1777qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public View f1778ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f1779puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Toolbar f1780zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public CharSequence f1781YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public ActionMenuPresenter f1782zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Drawable f1783jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Drawable f1784qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public Drawable f1785zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Drawable f1786oBRSAaY;

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z) {
        this(toolbar, z, R.string.abc_action_bar_up_description, R.drawable.abc_ic_ab_back_material);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void collapseActionView() {
        this.f1780zyhKqkFVOX.m1581qkFVOXoBRSAaY();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public Context getContext() {
        return this.f1780zyhKqkFVOX.getContext();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public CharSequence getTitle() {
        return this.f1780zyhKqkFVOX.getTitle();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setIcon(int i) {
        setIcon(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setVisibility(int i) {
        this.f1780zyhKqkFVOX.setVisibility(i);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setWindowCallback(Window.Callback callback) {
        this.f1771DjtfZs = callback;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setWindowTitle(CharSequence charSequence) {
        if (this.f1779puWeUzyhK) {
            return;
        }
        m1598lCixm(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public boolean mo1233EcrQTnpuWeUzy() {
        return this.f1780zyhKqkFVOX.m1558zyhKqkFVO();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public Menu mo1234DjtfZs() {
        return this.f1780zyhKqkFVOX.getMenu();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m1598lCixm(CharSequence charSequence) {
        this.f1775lCixm = charSequence;
        if ((this.f1770EcrQTnpuWeUzy & 8) != 0) {
            this.f1780zyhKqkFVOX.setTitle(charSequence);
            if (this.f1779puWeUzyhK) {
                ViewCompat.m4936EcrQTnpuW(this.f1780zyhKqkFVOX.getRootView(), charSequence);
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public boolean mo1235RSAaYb() {
        return this.f1780zyhKqkFVOX.m1580jtfZsNJMlC();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public boolean mo1236fZsNJMl() {
        return this.f1780zyhKqkFVOX.m1588hKqkFVOX();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public void mo1237EcrQTnpuWeU(MenuPresenter.Callback callback, MenuBuilder.Callback callback2) {
        this.f1780zyhKqkFVOX.m1549xb13f1487(callback, callback2);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo1238lCixm(ScrollingTabContainerView scrollingTabContainerView) {
        View view = this.f1778ixm;
        if (view != null) {
            ViewParent parent = view.getParent();
            Toolbar toolbar = this.f1780zyhKqkFVOX;
            if (parent == toolbar) {
                toolbar.removeView(this.f1778ixm);
            }
        }
        this.f1778ixm = scrollingTabContainerView;
        if (scrollingTabContainerView == null || this.f1776RSAaYbLdHgwGP != 2) {
            return;
        }
        this.f1780zyhKqkFVOX.addView(scrollingTabContainerView, 0);
        Toolbar.LayoutParams layoutParams = (Toolbar.LayoutParams) this.f1778ixm.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).width = -2;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = -2;
        layoutParams.f181zyhKqkFVOX = 8388691;
        scrollingTabContainerView.setAllowCollapse(true);
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m1599EcrQTnpuWeU() {
        if ((this.f1770EcrQTnpuWeUzy & 4) == 0) {
            this.f1780zyhKqkFVOX.setNavigationIcon((Drawable) null);
            return;
        }
        Toolbar toolbar = this.f1780zyhKqkFVOX;
        Drawable drawable = this.f1784qkFVOXoBRSAaY;
        if (drawable == null) {
            drawable = this.f1785zyhKqkFVOX;
        }
        toolbar.setNavigationIcon(drawable);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m1600VOXoBRSAa(Drawable drawable) {
        this.f1783jtfZsNJMlC = drawable;
        m1604Cixm();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m1601RSAaY(CharSequence charSequence) {
        this.f1781YbLdHgwGPDjtfZsN = charSequence;
        m1603ZsNJMlCixm();
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public void m1602zyhKqkFVO(CharSequence charSequence) {
        this.f1779puWeUzyhK = true;
        m1598lCixm(charSequence);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public void mo1239lCixm() {
        Log.i("ToolbarWidgetWrapper", "Progress display unsupported");
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m1603ZsNJMlCixm() {
        if ((this.f1770EcrQTnpuWeUzy & 4) != 0) {
            if (TextUtils.isEmpty(this.f1781YbLdHgwGPDjtfZsN)) {
                this.f1780zyhKqkFVOX.setNavigationContentDescription(this.f1774EcrQTnpuWeU);
            } else {
                this.f1780zyhKqkFVOX.setNavigationContentDescription(this.f1781YbLdHgwGPDjtfZsN);
            }
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public void mo1240sNJMlCixm(boolean z) {
        this.f1780zyhKqkFVOX.setCollapsible(z);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public int mo1241DjtfZsNJMl() {
        return this.f1770EcrQTnpuWeUzy;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public ViewPropertyAnimatorCompat mo1242RSAaYbLdHgwGP(final int i, long j) {
        return ViewCompat.m4996oBRSAaY(this.f1780zyhKqkFVOX).m5160EcrQTnpuWeUzy(i == 0 ? 1.0f : 0.0f).m5170oBRSAaY(j).m5169qkFVOXoBRSAaY(new ViewPropertyAnimatorListenerAdapter() { // from class: androidx.appcompat.widget.ToolbarWidgetWrapper.2

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public boolean f1791zyhKqkFVOX = false;

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public void mo427EcrQTnpuWeUzy(View view) {
                if (this.f1791zyhKqkFVOX) {
                    return;
                }
                ToolbarWidgetWrapper.this.f1780zyhKqkFVOX.setVisibility(i);
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo428ixm(View view) {
                ToolbarWidgetWrapper.this.f1780zyhKqkFVOX.setVisibility(0);
            }

            @Override // androidx.core.view.ViewPropertyAnimatorListenerAdapter, androidx.core.view.ViewPropertyAnimatorListener
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public void mo879zyhKqkFVOX(View view) {
                this.f1791zyhKqkFVOX = true;
            }
        });
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo1243qkFVOXoB(int i) {
        m1600VOXoBRSAa(i != 0 ? AppCompatResources.m558EcrQTnpuWeUzy(getContext(), i) : null);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m1604Cixm() {
        Drawable drawable;
        int i = this.f1770EcrQTnpuWeUzy;
        if ((i & 2) == 0) {
            drawable = null;
        } else if ((i & 1) == 0 || (drawable = this.f1783jtfZsNJMlC) == null) {
            drawable = this.f1786oBRSAaY;
        }
        this.f1780zyhKqkFVOX.setLogo(drawable);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo1244ixm(int i) {
        m1601RSAaY(i == 0 ? null : getContext().getString(i));
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo1245ixm() {
        this.f1777qkFVOXoB = true;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m1605EcrQTnpuWeUz(int i) {
        if (i == this.f1774EcrQTnpuWeU) {
            return;
        }
        this.f1774EcrQTnpuWeU = i;
        if (TextUtils.isEmpty(this.f1780zyhKqkFVOX.getNavigationContentDescription())) {
            mo1244ixm(this.f1774EcrQTnpuWeU);
        }
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo1246puWeUzyhK() {
        this.f1780zyhKqkFVOX.m1575puWeUzyhK();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo1247zyhKqkFVOX(Menu menu, MenuPresenter.Callback callback) {
        if (this.f1782zyhKq == null) {
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(this.f1780zyhKqkFVOX.getContext());
            this.f1782zyhKq = actionMenuPresenter;
            actionMenuPresenter.m710zyhKqkFVOX(R.id.action_menu_presenter);
        }
        this.f1782zyhKq.mo708qkFVOXoBRSAaY(callback);
        this.f1780zyhKqkFVOX.m1551OXoBRS((MenuBuilder) menu, this.f1782zyhKq);
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo1248YbLdHgwGPDjtfZsN(int i) {
        View view;
        int i2 = this.f1770EcrQTnpuWeUzy ^ i;
        this.f1770EcrQTnpuWeUzy = i;
        if (i2 != 0) {
            if ((i2 & 4) != 0) {
                if ((i & 4) != 0) {
                    m1603ZsNJMlCixm();
                }
                m1599EcrQTnpuWeU();
            }
            if ((i2 & 3) != 0) {
                m1604Cixm();
            }
            if ((i2 & 8) != 0) {
                if ((i & 8) != 0) {
                    this.f1780zyhKqkFVOX.setTitle(this.f1775lCixm);
                    this.f1780zyhKqkFVOX.setSubtitle(this.f1773fZsNJMl);
                } else {
                    this.f1780zyhKqkFVOX.setTitle((CharSequence) null);
                    this.f1780zyhKqkFVOX.setSubtitle((CharSequence) null);
                }
            }
            if ((i2 & 16) == 0 || (view = this.f1772RSAaYb) == null) {
                return;
            }
            if ((i & 16) != 0) {
                this.f1780zyhKqkFVOX.addView(view);
            } else {
                this.f1780zyhKqkFVOX.removeView(view);
            }
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m1606LdHgwGPDjtfZsNJM(Drawable drawable) {
        this.f1784qkFVOXoBRSAaY = drawable;
        m1599EcrQTnpuWeU();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public int mo1249zyhKq() {
        return this.f1776RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final int m1607AaYbLdHgwGPDjtfZ() {
        if (this.f1780zyhKqkFVOX.getNavigationIcon() == null) {
            return 11;
        }
        this.f1785zyhKqkFVOX = this.f1780zyhKqkFVOX.getNavigationIcon();
        return 15;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public boolean mo1250jtfZsNJMlC() {
        return this.f1780zyhKqkFVOX.m1573EcrQTnpuWeUz();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo1252qkFVOXoBRSAaY() {
        return this.f1780zyhKqkFVOX.m1586Cixm();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public void mo1253OXoBRSAaYbL(boolean z) {
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public ViewGroup mo1254zyhKqkFVOX() {
        return this.f1780zyhKqkFVOX;
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo1255oBRSAaY() {
        return this.f1780zyhKqkFVOX.m1587jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m1608jtfZsNJMlC(CharSequence charSequence) {
        this.f1773fZsNJMl = charSequence;
        if ((this.f1770EcrQTnpuWeUzy & 8) != 0) {
            this.f1780zyhKqkFVOX.setSubtitle(charSequence);
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m1609hKqkFVOX(View view) {
        View view2 = this.f1772RSAaYb;
        if (view2 != null && (this.f1770EcrQTnpuWeUzy & 16) != 0) {
            this.f1780zyhKqkFVOX.removeView(view2);
        }
        this.f1772RSAaYb = view;
        if (view == null || (this.f1770EcrQTnpuWeUzy & 16) == 0) {
            return;
        }
        this.f1780zyhKqkFVOX.addView(view);
    }

    public ToolbarWidgetWrapper(Toolbar toolbar, boolean z, int i, int i2) {
        Drawable drawable;
        this.f1776RSAaYbLdHgwGP = 0;
        this.f1774EcrQTnpuWeU = 0;
        this.f1780zyhKqkFVOX = toolbar;
        this.f1775lCixm = toolbar.getTitle();
        this.f1773fZsNJMl = toolbar.getSubtitle();
        this.f1779puWeUzyhK = this.f1775lCixm != null;
        this.f1784qkFVOXoBRSAaY = toolbar.getNavigationIcon();
        TintTypedArray tintTypedArrayM1521xm = TintTypedArray.m1521xm(toolbar.getContext(), null, R.styleable.ActionBar, R.attr.actionBarStyle, 0);
        this.f1785zyhKqkFVOX = tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.ActionBar_homeAsUpIndicator);
        if (z) {
            CharSequence charSequenceM1526EcrQTnpuWeU = tintTypedArrayM1521xm.m1526EcrQTnpuWeU(R.styleable.ActionBar_title);
            if (!TextUtils.isEmpty(charSequenceM1526EcrQTnpuWeU)) {
                m1602zyhKqkFVO(charSequenceM1526EcrQTnpuWeU);
            }
            CharSequence charSequenceM1526EcrQTnpuWeU2 = tintTypedArrayM1521xm.m1526EcrQTnpuWeU(R.styleable.ActionBar_subtitle);
            if (!TextUtils.isEmpty(charSequenceM1526EcrQTnpuWeU2)) {
                m1608jtfZsNJMlC(charSequenceM1526EcrQTnpuWeU2);
            }
            Drawable drawableM1539qkFVOXoBRSAaY = tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.ActionBar_logo);
            if (drawableM1539qkFVOXoBRSAaY != null) {
                m1600VOXoBRSAa(drawableM1539qkFVOXoBRSAaY);
            }
            Drawable drawableM1539qkFVOXoBRSAaY2 = tintTypedArrayM1521xm.m1539qkFVOXoBRSAaY(R.styleable.ActionBar_icon);
            if (drawableM1539qkFVOXoBRSAaY2 != null) {
                setIcon(drawableM1539qkFVOXoBRSAaY2);
            }
            if (this.f1784qkFVOXoBRSAaY == null && (drawable = this.f1785zyhKqkFVOX) != null) {
                m1606LdHgwGPDjtfZsNJM(drawable);
            }
            mo1248YbLdHgwGPDjtfZsN(tintTypedArrayM1521xm.m1535YbLdHgwGPDjtfZsN(R.styleable.ActionBar_displayOptions, 0));
            int iM1536zyhKq = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.ActionBar_customNavigationLayout, 0);
            if (iM1536zyhKq != 0) {
                m1609hKqkFVOX(LayoutInflater.from(this.f1780zyhKqkFVOX.getContext()).inflate(iM1536zyhKq, (ViewGroup) this.f1780zyhKqkFVOX, false));
                mo1248YbLdHgwGPDjtfZsN(this.f1770EcrQTnpuWeUzy | 16);
            }
            int iM1531qkFVOXoB = tintTypedArrayM1521xm.m1531qkFVOXoB(R.styleable.ActionBar_height, 0);
            if (iM1531qkFVOXoB > 0) {
                ViewGroup.LayoutParams layoutParams = this.f1780zyhKqkFVOX.getLayoutParams();
                layoutParams.height = iM1531qkFVOXoB;
                this.f1780zyhKqkFVOX.setLayoutParams(layoutParams);
            }
            int iM1542oBRSAaY = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.ActionBar_contentInsetStart, -1);
            int iM1542oBRSAaY2 = tintTypedArrayM1521xm.m1542oBRSAaY(R.styleable.ActionBar_contentInsetEnd, -1);
            if (iM1542oBRSAaY >= 0 || iM1542oBRSAaY2 >= 0) {
                this.f1780zyhKqkFVOX.m1574YbLdHgw(Math.max(iM1542oBRSAaY, 0), Math.max(iM1542oBRSAaY2, 0));
            }
            int iM1536zyhKq2 = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.ActionBar_titleTextStyle, 0);
            if (iM1536zyhKq2 != 0) {
                Toolbar toolbar2 = this.f1780zyhKqkFVOX;
                toolbar2.m1569sNJMlCixm(toolbar2.getContext(), iM1536zyhKq2);
            }
            int iM1536zyhKq3 = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.ActionBar_subtitleTextStyle, 0);
            if (iM1536zyhKq3 != 0) {
                Toolbar toolbar3 = this.f1780zyhKqkFVOX;
                toolbar3.m1585VOXoBRSAaYb(toolbar3.getContext(), iM1536zyhKq3);
            }
            int iM1536zyhKq4 = tintTypedArrayM1521xm.m1536zyhKq(R.styleable.ActionBar_popupTheme, 0);
            if (iM1536zyhKq4 != 0) {
                this.f1780zyhKqkFVOX.setPopupTheme(iM1536zyhKq4);
            }
        } else {
            this.f1770EcrQTnpuWeUzy = m1607AaYbLdHgwGPDjtfZ();
        }
        tintTypedArrayM1521xm.m1537AaYbLdHgwGPDjtfZ();
        m1605EcrQTnpuWeUz(i);
        this.f1781YbLdHgwGPDjtfZsN = this.f1780zyhKqkFVOX.getNavigationContentDescription();
        this.f1780zyhKqkFVOX.setNavigationOnClickListener(new View.OnClickListener() { // from class: androidx.appcompat.widget.ToolbarWidgetWrapper.1

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public final ActionMenuItem f1788hKqkFVOX;

            {
                this.f1788hKqkFVOX = new ActionMenuItem(ToolbarWidgetWrapper.this.f1780zyhKqkFVOX.getContext(), 0, android.R.id.home, 0, 0, ToolbarWidgetWrapper.this.f1775lCixm);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ToolbarWidgetWrapper toolbarWidgetWrapper = ToolbarWidgetWrapper.this;
                Window.Callback callback = toolbarWidgetWrapper.f1771DjtfZs;
                if (callback == null || !toolbarWidgetWrapper.f1777qkFVOXoB) {
                    return;
                }
                callback.onMenuItemSelected(0, this.f1788hKqkFVOX);
            }
        });
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    public void setIcon(Drawable drawable) {
        this.f1786oBRSAaY = drawable;
        m1604Cixm();
    }

    @Override // androidx.appcompat.widget.DecorToolbar
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public void mo1251xm() {
        Log.i(FVRkcAUBdBL.DZbfH, "Progress display unsupported");
    }
}
