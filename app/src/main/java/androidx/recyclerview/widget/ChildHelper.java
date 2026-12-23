package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class ChildHelper {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Bucket f13897EcrQTnpuWeUzy = new Bucket();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final List f13898ixm = new ArrayList();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Callback f13899zyhKqkFVOX;

    public static class Bucket {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Bucket f13900EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f13901zyhKqkFVOX = 0;

        public String toString() {
            if (this.f13900EcrQTnpuWeUzy == null) {
                return Long.toBinaryString(this.f13901zyhKqkFVOX);
            }
            return this.f13900EcrQTnpuWeUzy.toString() + "xx" + Long.toBinaryString(this.f13901zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m13807EcrQTnpuWeUzy(int i) {
            Bucket bucket = this.f13900EcrQTnpuWeUzy;
            if (bucket == null) {
                return i >= 64 ? Long.bitCount(this.f13901zyhKqkFVOX) : Long.bitCount(this.f13901zyhKqkFVOX & ((1 << i) - 1));
            }
            return i < 64 ? Long.bitCount(this.f13901zyhKqkFVOX & ((1 << i) - 1)) : bucket.m13807EcrQTnpuWeUzy(i - 64) + Long.bitCount(this.f13901zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m13808RSAaYb(int i) {
            if (i < 64) {
                return (this.f13901zyhKqkFVOX & (1 << i)) != 0;
            }
            m13809ixm();
            return this.f13900EcrQTnpuWeUzy.m13808RSAaYb(i - 64);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m13809ixm() {
            if (this.f13900EcrQTnpuWeUzy == null) {
                this.f13900EcrQTnpuWeUzy = new Bucket();
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m13810puWeUzyhK(int i) {
            if (i < 64) {
                this.f13901zyhKqkFVOX |= 1 << i;
            } else {
                m13809ixm();
                this.f13900EcrQTnpuWeUzy.m13810puWeUzyhK(i - 64);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m13811zyhKqkFVOX(int i) {
            if (i < 64) {
                this.f13901zyhKqkFVOX &= ~(1 << i);
                return;
            }
            Bucket bucket = this.f13900EcrQTnpuWeUzy;
            if (bucket != null) {
                bucket.m13811zyhKqkFVOX(i - 64);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean m13812jtfZsNJMlC(int i) {
            if (i >= 64) {
                m13809ixm();
                return this.f13900EcrQTnpuWeUzy.m13812jtfZsNJMlC(i - 64);
            }
            long j = 1 << i;
            long j2 = this.f13901zyhKqkFVOX;
            boolean z = (j2 & j) != 0;
            long j3 = j2 & (~j);
            this.f13901zyhKqkFVOX = j3;
            long j4 = j - 1;
            this.f13901zyhKqkFVOX = (j3 & j4) | Long.rotateRight((~j4) & j3, 1);
            Bucket bucket = this.f13900EcrQTnpuWeUzy;
            if (bucket != null) {
                if (bucket.m13808RSAaYb(0)) {
                    m13810puWeUzyhK(63);
                }
                this.f13900EcrQTnpuWeUzy.m13812jtfZsNJMlC(0);
            }
            return z;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m13813qkFVOXoBRSAaY() {
            this.f13901zyhKqkFVOX = 0L;
            Bucket bucket = this.f13900EcrQTnpuWeUzy;
            if (bucket != null) {
                bucket.m13813qkFVOXoBRSAaY();
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m13814oBRSAaY(int i, boolean z) {
            if (i >= 64) {
                m13809ixm();
                this.f13900EcrQTnpuWeUzy.m13814oBRSAaY(i - 64, z);
                return;
            }
            long j = this.f13901zyhKqkFVOX;
            boolean z2 = (Long.MIN_VALUE & j) != 0;
            long j2 = (1 << i) - 1;
            this.f13901zyhKqkFVOX = ((j & (~j2)) << 1) | (j & j2);
            if (z) {
                m13810puWeUzyhK(i);
            } else {
                m13811zyhKqkFVOX(i);
            }
            if (z2 || this.f13900EcrQTnpuWeUzy != null) {
                m13809ixm();
                this.f13900EcrQTnpuWeUzy.m13814oBRSAaY(0, z2);
            }
        }
    }

    public interface Callback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo13815EcrQTnpuWeUzy(View view);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        void mo13816RSAaYb();

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        void mo13817fZsNJMl(int i);

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        void mo13818lCixm(View view, int i);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        int mo13819ixm();

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        void mo13820puWeUzyhK(View view);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        View mo13821zyhKqkFVOX(int i);

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        void mo13822YbLdHgwGPDjtfZsN(View view, int i, ViewGroup.LayoutParams layoutParams);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        RecyclerView.ViewHolder mo13823jtfZsNJMlC(View view);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        void mo13824qkFVOXoBRSAaY(int i);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        int mo13825oBRSAaY(View view);
    }

    public ChildHelper(Callback callback) {
        this.f13899zyhKqkFVOX = callback;
    }

    public String toString() {
        return this.f13897EcrQTnpuWeUzy.toString() + ", hidden list:" + this.f13898ixm.size();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m13787EcrQTnpuWeUzy(View view, boolean z) {
        m13799zyhKqkFVOX(view, -1, z);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m13788DjtfZs(View view) {
        this.f13898ixm.add(view);
        this.f13899zyhKqkFVOX.mo13815EcrQTnpuWeUzy(view);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m13789RSAaYb(int i) {
        int iM13798puWeUzyhK = m13798puWeUzyhK(i);
        this.f13897EcrQTnpuWeUzy.m13812jtfZsNJMlC(iM13798puWeUzyhK);
        this.f13899zyhKqkFVOX.mo13824qkFVOXoBRSAaY(iM13798puWeUzyhK);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int m13790fZsNJMl() {
        return this.f13899zyhKqkFVOX.mo13819ixm();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m13791EcrQTnpuWeU(View view) {
        int iMo13825oBRSAaY = this.f13899zyhKqkFVOX.mo13825oBRSAaY(view);
        if (iMo13825oBRSAaY < 0) {
            return;
        }
        if (this.f13897EcrQTnpuWeUzy.m13812jtfZsNJMlC(iMo13825oBRSAaY)) {
            m13796ixm(view);
        }
        this.f13899zyhKqkFVOX.mo13817fZsNJMl(iMo13825oBRSAaY);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public View m13792lCixm(int i) {
        return this.f13899zyhKqkFVOX.mo13821zyhKqkFVOX(i);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m13793DjtfZsNJMl(View view) {
        int iMo13825oBRSAaY = this.f13899zyhKqkFVOX.mo13825oBRSAaY(view);
        if (iMo13825oBRSAaY < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f13897EcrQTnpuWeUzy.m13808RSAaYb(iMo13825oBRSAaY)) {
            this.f13897EcrQTnpuWeUzy.m13811zyhKqkFVOX(iMo13825oBRSAaY);
            m13796ixm(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m13794RSAaYbLdHgwGP() {
        this.f13897EcrQTnpuWeUzy.m13813qkFVOXoBRSAaY();
        for (int size = this.f13898ixm.size() - 1; size >= 0; size--) {
            this.f13899zyhKqkFVOX.mo13820puWeUzyhK((View) this.f13898ixm.get(size));
            this.f13898ixm.remove(size);
        }
        this.f13899zyhKqkFVOX.mo13816RSAaYb();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m13795qkFVOXoB(View view) {
        int iMo13825oBRSAaY = this.f13899zyhKqkFVOX.mo13825oBRSAaY(view);
        if (iMo13825oBRSAaY == -1 || this.f13897EcrQTnpuWeUzy.m13808RSAaYb(iMo13825oBRSAaY)) {
            return -1;
        }
        return iMo13825oBRSAaY - this.f13897EcrQTnpuWeUzy.m13807EcrQTnpuWeUzy(iMo13825oBRSAaY);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final boolean m13796ixm(View view) {
        if (!this.f13898ixm.remove(view)) {
            return false;
        }
        this.f13899zyhKqkFVOX.mo13820puWeUzyhK(view);
        return true;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m13797ixm(View view, int i, ViewGroup.LayoutParams layoutParams, boolean z) {
        int iMo13819ixm = i < 0 ? this.f13899zyhKqkFVOX.mo13819ixm() : m13798puWeUzyhK(i);
        this.f13897EcrQTnpuWeUzy.m13814oBRSAaY(iMo13819ixm, z);
        if (z) {
            m13788DjtfZs(view);
        }
        this.f13899zyhKqkFVOX.mo13822YbLdHgwGPDjtfZsN(view, iMo13819ixm, layoutParams);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m13798puWeUzyhK(int i) {
        if (i < 0) {
            return -1;
        }
        int iMo13819ixm = this.f13899zyhKqkFVOX.mo13819ixm();
        int i2 = i;
        while (i2 < iMo13819ixm) {
            int iM13807EcrQTnpuWeUzy = i - (i2 - this.f13897EcrQTnpuWeUzy.m13807EcrQTnpuWeUzy(i2));
            if (iM13807EcrQTnpuWeUzy == 0) {
                while (this.f13897EcrQTnpuWeUzy.m13808RSAaYb(i2)) {
                    i2++;
                }
                return i2;
            }
            i2 += iM13807EcrQTnpuWeUzy;
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m13799zyhKqkFVOX(View view, int i, boolean z) {
        int iMo13819ixm = i < 0 ? this.f13899zyhKqkFVOX.mo13819ixm() : m13798puWeUzyhK(i);
        this.f13897EcrQTnpuWeUzy.m13814oBRSAaY(iMo13819ixm, z);
        if (z) {
            m13788DjtfZs(view);
        }
        this.f13899zyhKqkFVOX.mo13818lCixm(view, iMo13819ixm);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m13800YbLdHgwGPDjtfZsN(View view) {
        int iMo13825oBRSAaY = this.f13899zyhKqkFVOX.mo13825oBRSAaY(view);
        if (iMo13825oBRSAaY >= 0) {
            this.f13897EcrQTnpuWeUzy.m13810puWeUzyhK(iMo13825oBRSAaY);
            m13788DjtfZs(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean m13801zyhKq(View view) {
        return this.f13898ixm.contains(view);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public View m13802jtfZsNJMlC(int i) {
        return this.f13899zyhKqkFVOX.mo13821zyhKqkFVOX(m13798puWeUzyhK(i));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m13803qkFVOXoBRSAaY() {
        return this.f13899zyhKqkFVOX.mo13819ixm() - this.f13898ixm.size();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean m13804OXoBRSAaYbL(View view) {
        int iMo13825oBRSAaY = this.f13899zyhKqkFVOX.mo13825oBRSAaY(view);
        if (iMo13825oBRSAaY == -1) {
            m13796ixm(view);
            return true;
        }
        if (!this.f13897EcrQTnpuWeUzy.m13808RSAaYb(iMo13825oBRSAaY)) {
            return false;
        }
        this.f13897EcrQTnpuWeUzy.m13812jtfZsNJMlC(iMo13825oBRSAaY);
        m13796ixm(view);
        this.f13899zyhKqkFVOX.mo13817fZsNJMl(iMo13825oBRSAaY);
        return true;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m13805zyhKqkFVOX(int i) {
        int iM13798puWeUzyhK = m13798puWeUzyhK(i);
        View viewMo13821zyhKqkFVOX = this.f13899zyhKqkFVOX.mo13821zyhKqkFVOX(iM13798puWeUzyhK);
        if (viewMo13821zyhKqkFVOX == null) {
            return;
        }
        if (this.f13897EcrQTnpuWeUzy.m13812jtfZsNJMlC(iM13798puWeUzyhK)) {
            m13796ixm(viewMo13821zyhKqkFVOX);
        }
        this.f13899zyhKqkFVOX.mo13817fZsNJMl(iM13798puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public View m13806oBRSAaY(int i) {
        int size = this.f13898ixm.size();
        for (int i2 = 0; i2 < size; i2++) {
            View view = (View) this.f13898ixm.get(i2);
            RecyclerView.ViewHolder viewHolderMo13823jtfZsNJMlC = this.f13899zyhKqkFVOX.mo13823jtfZsNJMlC(view);
            if (viewHolderMo13823jtfZsNJMlC.getLayoutPosition() == i && !viewHolderMo13823jtfZsNJMlC.isInvalid() && !viewHolderMo13823jtfZsNJMlC.isRemoved()) {
                return view;
            }
        }
        return null;
    }
}
