package androidx.appcompat.view;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.MenuBuilder;
import androidx.appcompat.view.menu.MenuItemImpl;
import androidx.appcompat.view.menu.MenuItemWrapperICS;
import androidx.appcompat.widget.DrawableUtils;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.internal.view.SupportMenu;
import androidx.core.view.ActionProvider;
import androidx.core.view.MenuItemCompat;
import com.applovin.shadow.okhttp3.internal.http2.Settings;
import com.applovin.shadow.okio.internal.Buffer;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class SupportMenuInflater extends MenuInflater {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final Class[] f633jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final Class[] f634oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Object[] f635EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Object f636RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Context f637ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object[] f638zyhKqkFVOX;

    public static class InflatedOnMenuItemClickListener implements MenuItem.OnMenuItemClickListener {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Class[] f639ixm = {MenuItem.class};

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Method f640EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Object f641zyhKqkFVOX;

        public InflatedOnMenuItemClickListener(Object obj, String str) {
            this.f641zyhKqkFVOX = obj;
            Class<?> cls = obj.getClass();
            try {
                this.f640EcrQTnpuWeUzy = cls.getMethod(str, f639ixm);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.f640EcrQTnpuWeUzy.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.f640EcrQTnpuWeUzy.invoke(this.f641zyhKqkFVOX, menuItem)).booleanValue();
                }
                this.f640EcrQTnpuWeUzy.invoke(this.f641zyhKqkFVOX, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public class MenuState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f642EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public CharSequence f643DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f645RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f646fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public char f647EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f648lCixm;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public ActionProvider f649VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public CharSequence f650RSAaY;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public boolean f652lCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public int f653sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public boolean f654DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f655RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f656qkFVOXoB;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public boolean f657ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f658ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public String f659EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f660puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Menu f661zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public CharSequence f662YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public CharSequence f663LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public char f664zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public String f665AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f666jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public int f667xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean f668qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f669OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f670zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f671oBRSAaY;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public String f673hKqkFVOX;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public ColorStateList f672jtfZsNJMlC = null;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public PorterDuff.Mode f651zyhKqkFVO = null;

        public MenuState(Menu menu) {
            this.f661zyhKqkFVOX = menu;
            m660puWeUzyhK();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public SubMenu m656EcrQTnpuWeUzy() {
            this.f660puWeUzyhK = true;
            SubMenu subMenuAddSubMenu = this.f661zyhKqkFVOX.addSubMenu(this.f642EcrQTnpuWeUzy, this.f648lCixm, this.f646fZsNJMl, this.f662YbLdHgwGPDjtfZsN);
            m658lCixm(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m657RSAaYb() {
            return this.f660puWeUzyhK;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m658lCixm(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.f654DjtfZsNJMl).setVisible(this.f657ixm).setEnabled(this.f652lCixm).setCheckable(this.f669OXoBRSAaYbL >= 1).setTitleCondensed(this.f643DjtfZs).setIcon(this.f656qkFVOXoB);
            int i = this.f667xm;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.f659EcrQTnpuWeUz != null) {
                if (SupportMenuInflater.this.f637ixm.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new InflatedOnMenuItemClickListener(SupportMenuInflater.this.m653EcrQTnpuWeUzy(), this.f659EcrQTnpuWeUz));
            }
            if (this.f669OXoBRSAaYbL >= 2) {
                if (menuItem instanceof MenuItemImpl) {
                    ((MenuItemImpl) menuItem).m825ixm(true);
                } else if (menuItem instanceof MenuItemWrapperICS) {
                    ((MenuItemWrapperICS) menuItem).m839puWeUzyhK(true);
                }
            }
            String str = this.f665AaYbLdHgwGPDjtfZ;
            if (str != null) {
                menuItem.setActionView((View) m664oBRSAaY(str, SupportMenuInflater.f634oBRSAaY, SupportMenuInflater.this.f638zyhKqkFVOX));
                z = true;
            }
            int i2 = this.f653sNJMlCixm;
            if (i2 > 0) {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i2);
                }
            }
            ActionProvider actionProvider = this.f649VOXoBRSAa;
            if (actionProvider != null) {
                MenuItemCompat.m4854zyhKqkFVOX(menuItem, actionProvider);
            }
            MenuItemCompat.m4853ixm(menuItem, this.f650RSAaY);
            MenuItemCompat.m4856qkFVOXoBRSAaY(menuItem, this.f663LdHgwGPDjtfZsNJM);
            MenuItemCompat.m4851EcrQTnpuWeUzy(menuItem, this.f664zyhKq, this.f655RSAaYbLdHgwGP);
            MenuItemCompat.m4855jtfZsNJMlC(menuItem, this.f647EcrQTnpuWeU, this.f670zyhKqkFVOX);
            PorterDuff.Mode mode = this.f651zyhKqkFVO;
            if (mode != null) {
                MenuItemCompat.m4857oBRSAaY(menuItem, mode);
            }
            ColorStateList colorStateList = this.f672jtfZsNJMlC;
            if (colorStateList != null) {
                MenuItemCompat.m4852RSAaYb(menuItem, colorStateList);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final char m659ixm(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m660puWeUzyhK() {
            this.f642EcrQTnpuWeUzy = 0;
            this.f658ixm = 0;
            this.f645RSAaYb = 0;
            this.f671oBRSAaY = 0;
            this.f666jtfZsNJMlC = true;
            this.f668qkFVOXoBRSAaY = true;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m661zyhKqkFVOX() {
            this.f660puWeUzyhK = true;
            m658lCixm(this.f661zyhKqkFVOX.add(this.f642EcrQTnpuWeUzy, this.f648lCixm, this.f646fZsNJMl, this.f662YbLdHgwGPDjtfZsN));
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m662jtfZsNJMlC(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = SupportMenuInflater.this.f637ixm.obtainStyledAttributes(attributeSet, R.styleable.MenuGroup);
            this.f642EcrQTnpuWeUzy = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MenuGroup_android_id, 0);
            this.f658ixm = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_menuCategory, 0);
            this.f645RSAaYb = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_orderInCategory, 0);
            this.f671oBRSAaY = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.f666jtfZsNJMlC = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_visible, true);
            this.f668qkFVOXoBRSAaY = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m663qkFVOXoBRSAaY(AttributeSet attributeSet) {
            TintTypedArray tintTypedArrayM1519lCixm = TintTypedArray.m1519lCixm(SupportMenuInflater.this.f637ixm, attributeSet, R.styleable.MenuItem);
            this.f648lCixm = tintTypedArrayM1519lCixm.m1536zyhKq(R.styleable.MenuItem_android_id, 0);
            this.f646fZsNJMl = (tintTypedArrayM1519lCixm.m1535YbLdHgwGPDjtfZsN(R.styleable.MenuItem_android_menuCategory, this.f658ixm) & (-65536)) | (tintTypedArrayM1519lCixm.m1535YbLdHgwGPDjtfZsN(R.styleable.MenuItem_android_orderInCategory, this.f645RSAaYb) & Settings.DEFAULT_INITIAL_WINDOW_SIZE);
            this.f662YbLdHgwGPDjtfZsN = tintTypedArrayM1519lCixm.m1526EcrQTnpuWeU(R.styleable.MenuItem_android_title);
            this.f643DjtfZs = tintTypedArrayM1519lCixm.m1526EcrQTnpuWeU(R.styleable.MenuItem_android_titleCondensed);
            this.f656qkFVOXoB = tintTypedArrayM1519lCixm.m1536zyhKq(R.styleable.MenuItem_android_icon, 0);
            this.f664zyhKq = m659ixm(tintTypedArrayM1519lCixm.m1530RSAaYbLdHgwGP(R.styleable.MenuItem_android_alphabeticShortcut));
            this.f655RSAaYbLdHgwGP = tintTypedArrayM1519lCixm.m1535YbLdHgwGPDjtfZsN(R.styleable.MenuItem_alphabeticModifiers, Buffer.SEGMENTING_THRESHOLD);
            this.f647EcrQTnpuWeU = m659ixm(tintTypedArrayM1519lCixm.m1530RSAaYbLdHgwGP(R.styleable.MenuItem_android_numericShortcut));
            this.f670zyhKqkFVOX = tintTypedArrayM1519lCixm.m1535YbLdHgwGPDjtfZsN(R.styleable.MenuItem_numericModifiers, Buffer.SEGMENTING_THRESHOLD);
            int i = R.styleable.MenuItem_android_checkable;
            if (tintTypedArrayM1519lCixm.m1529DjtfZsNJMl(i)) {
                this.f669OXoBRSAaYbL = tintTypedArrayM1519lCixm.m1534zyhKqkFVOX(i, false) ? 1 : 0;
            } else {
                this.f669OXoBRSAaYbL = this.f671oBRSAaY;
            }
            this.f654DjtfZsNJMl = tintTypedArrayM1519lCixm.m1534zyhKqkFVOX(R.styleable.MenuItem_android_checked, false);
            this.f657ixm = tintTypedArrayM1519lCixm.m1534zyhKqkFVOX(R.styleable.MenuItem_android_visible, this.f666jtfZsNJMlC);
            this.f652lCixm = tintTypedArrayM1519lCixm.m1534zyhKqkFVOX(R.styleable.MenuItem_android_enabled, this.f668qkFVOXoBRSAaY);
            this.f667xm = tintTypedArrayM1519lCixm.m1535YbLdHgwGPDjtfZsN(R.styleable.MenuItem_showAsAction, -1);
            this.f659EcrQTnpuWeUz = tintTypedArrayM1519lCixm.m1530RSAaYbLdHgwGP(R.styleable.MenuItem_android_onClick);
            this.f653sNJMlCixm = tintTypedArrayM1519lCixm.m1536zyhKq(R.styleable.MenuItem_actionLayout, 0);
            this.f665AaYbLdHgwGPDjtfZ = tintTypedArrayM1519lCixm.m1530RSAaYbLdHgwGP(R.styleable.MenuItem_actionViewClass);
            String strM1530RSAaYbLdHgwGP = tintTypedArrayM1519lCixm.m1530RSAaYbLdHgwGP(R.styleable.MenuItem_actionProviderClass);
            this.f673hKqkFVOX = strM1530RSAaYbLdHgwGP;
            boolean z = strM1530RSAaYbLdHgwGP != null;
            if (z && this.f653sNJMlCixm == 0 && this.f665AaYbLdHgwGPDjtfZ == null) {
                this.f649VOXoBRSAa = (ActionProvider) m664oBRSAaY(strM1530RSAaYbLdHgwGP, SupportMenuInflater.f633jtfZsNJMlC, SupportMenuInflater.this.f635EcrQTnpuWeUzy);
            } else {
                if (z) {
                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.f649VOXoBRSAa = null;
            }
            this.f650RSAaY = tintTypedArrayM1519lCixm.m1526EcrQTnpuWeU(R.styleable.MenuItem_contentDescription);
            this.f663LdHgwGPDjtfZsNJM = tintTypedArrayM1519lCixm.m1526EcrQTnpuWeU(R.styleable.MenuItem_tooltipText);
            int i2 = R.styleable.MenuItem_iconTintMode;
            if (tintTypedArrayM1519lCixm.m1529DjtfZsNJMl(i2)) {
                this.f651zyhKqkFVO = DrawableUtils.m1260oBRSAaY(tintTypedArrayM1519lCixm.m1535YbLdHgwGPDjtfZsN(i2, -1), this.f651zyhKqkFVO);
            } else {
                this.f651zyhKqkFVO = null;
            }
            int i3 = R.styleable.MenuItem_iconTint;
            if (tintTypedArrayM1519lCixm.m1529DjtfZsNJMl(i3)) {
                this.f672jtfZsNJMlC = tintTypedArrayM1519lCixm.m1532ixm(i3);
            } else {
                this.f672jtfZsNJMlC = null;
            }
            tintTypedArrayM1519lCixm.m1537AaYbLdHgwGPDjtfZ();
            this.f660puWeUzyhK = false;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Object m664oBRSAaY(String str, Class[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, SupportMenuInflater.this.f637ixm.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e);
                return null;
            }
        }
    }

    static {
        Class[] clsArr = {Context.class};
        f634oBRSAaY = clsArr;
        f633jtfZsNJMlC = clsArr;
    }

    public SupportMenuInflater(Context context) {
        super(context);
        this.f637ixm = context;
        Object[] objArr = {context};
        this.f638zyhKqkFVOX = objArr;
        this.f635EcrQTnpuWeUzy = objArr;
    }

    @Override // android.view.MenuInflater
    public void inflate(int i, Menu menu) {
        if (!(menu instanceof SupportMenu)) {
            super.inflate(i, menu);
            return;
        }
        XmlResourceParser layout = null;
        boolean z = false;
        try {
            try {
                layout = this.f637ixm.getResources().getLayout(i);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                if (menu instanceof MenuBuilder) {
                    MenuBuilder menuBuilder = (MenuBuilder) menu;
                    if (menuBuilder.m759lCixm()) {
                        menuBuilder.m775SAaYbLdH();
                        z = true;
                    }
                }
                m654ixm(layout, attributeSetAsAttributeSet, menu);
                if (z) {
                    ((MenuBuilder) menu).m796MlCixm();
                }
                if (layout != null) {
                    layout.close();
                }
            } catch (IOException e) {
                throw new InflateException("Error inflating menu XML", e);
            } catch (XmlPullParserException e2) {
                throw new InflateException("Error inflating menu XML", e2);
            }
        } catch (Throwable th) {
            if (z) {
                ((MenuBuilder) menu).m796MlCixm();
            }
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Object m653EcrQTnpuWeUzy() {
        if (this.f636RSAaYb == null) {
            this.f636RSAaYb = m655zyhKqkFVOX(this.f637ixm);
        }
        return this.f636RSAaYb;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m654ixm(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        MenuState menuState = new MenuState(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("menu")) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        z2 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        menuState.m660puWeUzyhK();
                    } else if (name2.equals("item")) {
                        if (!menuState.m657RSAaYb()) {
                            ActionProvider actionProvider = menuState.f649VOXoBRSAa;
                            if (actionProvider == null || !actionProvider.mo845zyhKqkFVOX()) {
                                menuState.m661zyhKqkFVOX();
                            } else {
                                menuState.m656EcrQTnpuWeUzy();
                            }
                        }
                    } else if (name2.equals("menu")) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    menuState.m662jtfZsNJMlC(attributeSet);
                } else if (name3.equals("item")) {
                    menuState.m663qkFVOXoBRSAaY(attributeSet);
                } else if (name3.equals("menu")) {
                    m654ixm(xmlPullParser, attributeSet, menuState.m656EcrQTnpuWeUzy());
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object m655zyhKqkFVOX(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? m655zyhKqkFVOX(((ContextWrapper) obj).getBaseContext()) : obj;
    }
}
