package androidx.core.view;

import android.view.View;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes.dex */
public class NestedScrollingChildHelper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ViewParent f5368EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f5369RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final View f5370ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ViewParent f5371zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int[] f5372oBRSAaY;

    public NestedScrollingChildHelper(View view) {
        this.f5370ixm = view;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m4878EcrQTnpuWeUzy(float f, float f2) {
        ViewParent viewParentM4887puWeUzyhK;
        if (!m4879DjtfZs() || (viewParentM4887puWeUzyhK = m4887puWeUzyhK(0)) == null) {
            return false;
        }
        return ViewParentCompat.m5145EcrQTnpuWeUzy(viewParentM4887puWeUzyhK, this.f5370ixm, f, f2);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m4879DjtfZs() {
        return this.f5369RSAaYb;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m4880RSAaYb(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        ViewParent viewParentM4887puWeUzyhK;
        int i4;
        int i5;
        if (!m4879DjtfZs() || (viewParentM4887puWeUzyhK = m4887puWeUzyhK(i3)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0) {
            if (iArr2 != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
            }
            return false;
        }
        if (iArr2 != null) {
            this.f5370ixm.getLocationInWindow(iArr2);
            i4 = iArr2[0];
            i5 = iArr2[1];
        } else {
            i4 = 0;
            i5 = 0;
        }
        if (iArr == null) {
            iArr = m4883lCixm();
        }
        int[] iArr3 = iArr;
        iArr3[0] = 0;
        iArr3[1] = 0;
        ViewParentCompat.m5147ixm(viewParentM4887puWeUzyhK, this.f5370ixm, i, i2, iArr3, i3);
        if (iArr2 != null) {
            this.f5370ixm.getLocationInWindow(iArr2);
            iArr2[0] = iArr2[0] - i4;
            iArr2[1] = iArr2[1] - i5;
        }
        return (iArr3[0] == 0 && iArr3[1] == 0) ? false : true;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m4881fZsNJMl() {
        return m4889YbLdHgwGPDjtfZsN(0);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m4882EcrQTnpuWeU(int i, int i2) {
        if (m4889YbLdHgwGPDjtfZsN(i2)) {
            return true;
        }
        if (!m4879DjtfZs()) {
            return false;
        }
        View view = this.f5370ixm;
        for (ViewParent parent = this.f5370ixm.getParent(); parent != null; parent = parent.getParent()) {
            if (ViewParentCompat.m5149jtfZsNJMlC(parent, view, this.f5370ixm, i, i2)) {
                m4890zyhKq(i2, parent);
                ViewParentCompat.m5151oBRSAaY(parent, view, this.f5370ixm, i, i2);
                return true;
            }
            if (parent instanceof View) {
                view = (View) parent;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int[] m4883lCixm() {
        if (this.f5372oBRSAaY == null) {
            this.f5372oBRSAaY = new int[2];
        }
        return this.f5372oBRSAaY;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m4884RSAaYbLdHgwGP(int i) {
        return m4882EcrQTnpuWeU(i, 0);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m4885qkFVOXoB(boolean z) {
        if (this.f5369RSAaYb) {
            ViewCompat.m4943LdHgwGPDj(this.f5370ixm);
        }
        this.f5369RSAaYb = z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m4886ixm(int i, int i2, int[] iArr, int[] iArr2) {
        return m4880RSAaYb(i, i2, iArr, iArr2, 0);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final ViewParent m4887puWeUzyhK(int i) {
        if (i == 0) {
            return this.f5371zyhKqkFVOX;
        }
        if (i != 1) {
            return null;
        }
        return this.f5368EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m4888zyhKqkFVOX(float f, float f2, boolean z) {
        ViewParent viewParentM4887puWeUzyhK;
        if (!m4879DjtfZs() || (viewParentM4887puWeUzyhK = m4887puWeUzyhK(0)) == null) {
            return false;
        }
        return ViewParentCompat.m5148zyhKqkFVOX(viewParentM4887puWeUzyhK, this.f5370ixm, f, f2, z);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m4889YbLdHgwGPDjtfZsN(int i) {
        return m4887puWeUzyhK(i) != null;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m4890zyhKq(int i, ViewParent viewParent) {
        if (i == 0) {
            this.f5371zyhKqkFVOX = viewParent;
        } else {
            if (i != 1) {
                return;
            }
            this.f5368EcrQTnpuWeUzy = viewParent;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m4891jtfZsNJMlC(int i, int i2, int i3, int i4, int[] iArr) {
        return m4892qkFVOXoBRSAaY(i, i2, i3, i4, iArr, 0, null);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m4892qkFVOXoBRSAaY(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        ViewParent viewParentM4887puWeUzyhK;
        int i6;
        int i7;
        int[] iArr3;
        if (!m4879DjtfZs() || (viewParentM4887puWeUzyhK = m4887puWeUzyhK(i5)) == null) {
            return false;
        }
        if (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            if (iArr != null) {
                iArr[0] = 0;
                iArr[1] = 0;
            }
            return false;
        }
        if (iArr != null) {
            this.f5370ixm.getLocationInWindow(iArr);
            i6 = iArr[0];
            i7 = iArr[1];
        } else {
            i6 = 0;
            i7 = 0;
        }
        if (iArr2 == null) {
            int[] iArrM4883lCixm = m4883lCixm();
            iArrM4883lCixm[0] = 0;
            iArrM4883lCixm[1] = 0;
            iArr3 = iArrM4883lCixm;
        } else {
            iArr3 = iArr2;
        }
        ViewParentCompat.m5146RSAaYb(viewParentM4887puWeUzyhK, this.f5370ixm, i, i2, i3, i4, i5, iArr3);
        if (iArr != null) {
            this.f5370ixm.getLocationInWindow(iArr);
            iArr[0] = iArr[0] - i6;
            iArr[1] = iArr[1] - i7;
        }
        return true;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m4893OXoBRSAaYbL(int i) {
        ViewParent viewParentM4887puWeUzyhK = m4887puWeUzyhK(i);
        if (viewParentM4887puWeUzyhK != null) {
            ViewParentCompat.m5150qkFVOXoBRSAaY(viewParentM4887puWeUzyhK, this.f5370ixm, i);
            m4890zyhKq(i, null);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m4894zyhKqkFVOX() {
        m4893OXoBRSAaYbL(0);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m4895oBRSAaY(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        m4892qkFVOXoBRSAaY(i, i2, i3, i4, iArr, i5, iArr2);
    }
}
