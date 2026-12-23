package androidx.viewpager2.widget;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class ScrollEventAdapter extends RecyclerView.OnScrollListener {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ViewPager2 f15364EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f15365DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final LinearLayoutManager f15366RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f15367fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f15368lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f15369qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final RecyclerView f15370ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f15371puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ViewPager2.OnPageChangeCallback f15372zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f15373YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f15374jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public ScrollEventValues f15375qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f15376oBRSAaY;

    public static final class ScrollEventValues {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f15377EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f15378ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f15379zyhKqkFVOX;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m15472zyhKqkFVOX() {
            this.f15379zyhKqkFVOX = -1;
            this.f15377EcrQTnpuWeUzy = 0.0f;
            this.f15378ixm = 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001f  */
    /* JADX WARN: Code duplicated, block: B:14:0x0025  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo13925EcrQTnpuWeUzy(RecyclerView recyclerView, int i, int i2) {
        ScrollEventValues scrollEventValues;
        int i3;
        this.f15373YbLdHgwGPDjtfZsN = true;
        m15461EcrQTnpuWeU();
        if (this.f15367fZsNJMl) {
            this.f15367fZsNJMl = false;
            if (i2 > 0) {
                scrollEventValues = this.f15375qkFVOXoBRSAaY;
                if (scrollEventValues.f15378ixm != 0) {
                    i3 = scrollEventValues.f15379zyhKqkFVOX + 1;
                } else {
                    i3 = this.f15375qkFVOXoBRSAaY.f15379zyhKqkFVOX;
                }
            } else {
                if (i2 == 0) {
                    if ((i < 0) == this.f15364EcrQTnpuWeUzy.m15473EcrQTnpuWeUzy()) {
                        scrollEventValues = this.f15375qkFVOXoBRSAaY;
                        if (scrollEventValues.f15378ixm != 0) {
                            i3 = scrollEventValues.f15379zyhKqkFVOX + 1;
                        }
                    }
                }
                i3 = this.f15375qkFVOXoBRSAaY.f15379zyhKqkFVOX;
            }
            this.f15368lCixm = i3;
            if (this.f15371puWeUzyhK != i3) {
                m15459RSAaYb(i3);
            }
        } else if (this.f15376oBRSAaY == 0) {
            int i4 = this.f15375qkFVOXoBRSAaY.f15379zyhKqkFVOX;
            if (i4 == -1) {
                i4 = 0;
            }
            m15459RSAaYb(i4);
        }
        ScrollEventValues scrollEventValues2 = this.f15375qkFVOXoBRSAaY;
        int i5 = scrollEventValues2.f15379zyhKqkFVOX;
        if (i5 == -1) {
            i5 = 0;
        }
        m15465ixm(i5, scrollEventValues2.f15377EcrQTnpuWeUzy, scrollEventValues2.f15378ixm);
        ScrollEventValues scrollEventValues3 = this.f15375qkFVOXoBRSAaY;
        int i6 = scrollEventValues3.f15379zyhKqkFVOX;
        int i7 = this.f15368lCixm;
        if ((i6 == i7 || i7 == -1) && scrollEventValues3.f15378ixm == 0 && this.f15374jtfZsNJMlC != 1) {
            m15471oBRSAaY(0);
            m15468zyhKq();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m15458DjtfZs() {
        this.f15365DjtfZs = true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m15459RSAaYb(int i) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f15372zyhKqkFVOX;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.mo15440ixm(i);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m15460fZsNJMl() {
        return this.f15374jtfZsNJMlC == 0;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m15461EcrQTnpuWeU() {
        int top;
        ScrollEventValues scrollEventValues = this.f15375qkFVOXoBRSAaY;
        int iM14100puWeUzyhKqkFVO = this.f15366RSAaYb.m14100puWeUzyhKqkFVO();
        scrollEventValues.f15379zyhKqkFVOX = iM14100puWeUzyhKqkFVO;
        if (iM14100puWeUzyhKqkFVO == -1) {
            scrollEventValues.m15472zyhKqkFVOX();
            return;
        }
        View viewMo14094Cixm = this.f15366RSAaYb.mo14094Cixm(iM14100puWeUzyhKqkFVO);
        if (viewMo14094Cixm == null) {
            scrollEventValues.m15472zyhKqkFVOX();
            return;
        }
        int iM14453zyhK = this.f15366RSAaYb.m14453zyhK(viewMo14094Cixm);
        int iM14413AaYbLdH = this.f15366RSAaYb.m14413AaYbLdH(viewMo14094Cixm);
        int iM14449qkFVOXoB = this.f15366RSAaYb.m14449qkFVOXoB(viewMo14094Cixm);
        int iM14411OXoBRS = this.f15366RSAaYb.m14411OXoBRS(viewMo14094Cixm);
        ViewGroup.LayoutParams layoutParams = viewMo14094Cixm.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            iM14453zyhK += marginLayoutParams.leftMargin;
            iM14413AaYbLdH += marginLayoutParams.rightMargin;
            iM14449qkFVOXoB += marginLayoutParams.topMargin;
            iM14411OXoBRS += marginLayoutParams.bottomMargin;
        }
        int height = viewMo14094Cixm.getHeight() + iM14449qkFVOXoB + iM14411OXoBRS;
        int width = viewMo14094Cixm.getWidth() + iM14453zyhK + iM14413AaYbLdH;
        if (this.f15366RSAaYb.m14077ZsNJMl() == 0) {
            top = (viewMo14094Cixm.getLeft() - iM14453zyhK) - this.f15370ixm.getPaddingLeft();
            if (this.f15364EcrQTnpuWeUzy.m15473EcrQTnpuWeUzy()) {
                top = -top;
            }
            height = width;
        } else {
            top = (viewMo14094Cixm.getTop() - iM14449qkFVOXoB) - this.f15370ixm.getPaddingTop();
        }
        int i = -top;
        scrollEventValues.f15378ixm = i;
        if (i >= 0) {
            scrollEventValues.f15377EcrQTnpuWeUzy = height == 0 ? 0.0f : i / height;
        } else {
            if (!new AnimateLayoutChangeDetector(this.f15366RSAaYb).m15446RSAaYb()) {
                throw new IllegalStateException(String.format(Locale.US, "Page can only be offset by a positive amount, not by %d", Integer.valueOf(scrollEventValues.f15378ixm)));
            }
            throw new IllegalStateException("Page(s) contain a ViewGroup with a LayoutTransition (or animateLayoutChanges=\"true\"), which interferes with the scrolling animation. Make sure to call getLayoutTransition().setAnimateParentHierarchy(false) on all ViewGroups with a LayoutTransition before an animation is started.");
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m15462lCixm() {
        return this.f15369qkFVOXoB;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m15463RSAaYbLdHgwGP(boolean z) {
        this.f15369qkFVOXoB = z;
        this.f15376oBRSAaY = z ? 4 : 1;
        int i = this.f15368lCixm;
        if (i != -1) {
            this.f15371puWeUzyhK = i;
            this.f15368lCixm = -1;
        } else if (this.f15371puWeUzyhK == -1) {
            this.f15371puWeUzyhK = m15469jtfZsNJMlC();
        }
        m15471oBRSAaY(1);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m15464qkFVOXoB(int i, boolean z) {
        this.f15376oBRSAaY = z ? 2 : 3;
        this.f15369qkFVOXoB = false;
        boolean z2 = this.f15368lCixm != i;
        this.f15368lCixm = i;
        m15471oBRSAaY(2);
        if (z2) {
            m15459RSAaYb(i);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m15465ixm(int i, float f, int i2) {
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f15372zyhKqkFVOX;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.mo15449EcrQTnpuWeUzy(i, f, i2);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int m15466puWeUzyhK() {
        return this.f15374jtfZsNJMlC;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo14498zyhKqkFVOX(RecyclerView recyclerView, int i) {
        if (!(this.f15376oBRSAaY == 1 && this.f15374jtfZsNJMlC == 1) && i == 1) {
            m15463RSAaYbLdHgwGP(false);
            return;
        }
        if (m15467YbLdHgwGPDjtfZsN() && i == 2) {
            if (this.f15373YbLdHgwGPDjtfZsN) {
                m15471oBRSAaY(2);
                this.f15367fZsNJMl = true;
                return;
            }
            return;
        }
        if (m15467YbLdHgwGPDjtfZsN() && i == 0) {
            m15461EcrQTnpuWeU();
            if (this.f15373YbLdHgwGPDjtfZsN) {
                ScrollEventValues scrollEventValues = this.f15375qkFVOXoBRSAaY;
                if (scrollEventValues.f15378ixm == 0) {
                    int i2 = this.f15371puWeUzyhK;
                    int i3 = scrollEventValues.f15379zyhKqkFVOX;
                    if (i2 != i3) {
                        m15459RSAaYb(i3);
                    }
                }
            } else {
                int i4 = this.f15375qkFVOXoBRSAaY.f15379zyhKqkFVOX;
                if (i4 != -1) {
                    m15465ixm(i4, 0.0f, 0);
                }
            }
            m15471oBRSAaY(0);
            m15468zyhKq();
        }
        if (this.f15376oBRSAaY == 2 && i == 0 && this.f15365DjtfZs) {
            m15461EcrQTnpuWeU();
            ScrollEventValues scrollEventValues2 = this.f15375qkFVOXoBRSAaY;
            if (scrollEventValues2.f15378ixm == 0) {
                int i5 = this.f15368lCixm;
                int i6 = scrollEventValues2.f15379zyhKqkFVOX;
                if (i5 != i6) {
                    if (i6 == -1) {
                        i6 = 0;
                    }
                    m15459RSAaYb(i6);
                }
                m15471oBRSAaY(0);
                m15468zyhKq();
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m15467YbLdHgwGPDjtfZsN() {
        int i = this.f15376oBRSAaY;
        return i == 1 || i == 4;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m15468zyhKq() {
        this.f15376oBRSAaY = 0;
        this.f15374jtfZsNJMlC = 0;
        this.f15375qkFVOXoBRSAaY.m15472zyhKqkFVOX();
        this.f15371puWeUzyhK = -1;
        this.f15368lCixm = -1;
        this.f15367fZsNJMl = false;
        this.f15373YbLdHgwGPDjtfZsN = false;
        this.f15369qkFVOXoB = false;
        this.f15365DjtfZs = false;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int m15469jtfZsNJMlC() {
        return this.f15366RSAaYb.m14100puWeUzyhKqkFVO();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public double m15470qkFVOXoBRSAaY() {
        m15461EcrQTnpuWeU();
        ScrollEventValues scrollEventValues = this.f15375qkFVOXoBRSAaY;
        return ((double) scrollEventValues.f15379zyhKqkFVOX) + ((double) scrollEventValues.f15377EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m15471oBRSAaY(int i) {
        if ((this.f15376oBRSAaY == 3 && this.f15374jtfZsNJMlC == 0) || this.f15374jtfZsNJMlC == i) {
            return;
        }
        this.f15374jtfZsNJMlC = i;
        ViewPager2.OnPageChangeCallback onPageChangeCallback = this.f15372zyhKqkFVOX;
        if (onPageChangeCallback != null) {
            onPageChangeCallback.mo15441zyhKqkFVOX(i);
        }
    }
}
