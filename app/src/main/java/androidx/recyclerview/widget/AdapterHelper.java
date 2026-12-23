package androidx.recyclerview.widget;

import androidx.core.util.Pools;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class AdapterHelper implements OpReorderer.Callback {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ArrayList f13836EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Callback f13837RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ArrayList f13838ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f13839puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Pools.Pool f13840zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean f13841jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final OpReorderer f13842qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Runnable f13843oBRSAaY;

    public interface Callback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        void mo13738EcrQTnpuWeUzy(UpdateOp updateOp);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        void mo13739RSAaYb(UpdateOp updateOp);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        void mo13740ixm(int i, int i2, Object obj);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        void mo13741puWeUzyhK(int i, int i2);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo13742zyhKqkFVOX(int i, int i2);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        void mo13743jtfZsNJMlC(int i, int i2);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        void mo13744qkFVOXoBRSAaY(int i, int i2);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        RecyclerView.ViewHolder mo13745oBRSAaY(int i);
    }

    public static final class UpdateOp {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f13844EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f13845RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Object f13846ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f13847zyhKqkFVOX;

        public UpdateOp(int i, int i2, int i3, Object obj) {
            this.f13847zyhKqkFVOX = i;
            this.f13844EcrQTnpuWeUzy = i2;
            this.f13845RSAaYb = i3;
            this.f13846ixm = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof UpdateOp)) {
                return false;
            }
            UpdateOp updateOp = (UpdateOp) obj;
            int i = this.f13847zyhKqkFVOX;
            if (i != updateOp.f13847zyhKqkFVOX) {
                return false;
            }
            if (i == 8 && Math.abs(this.f13845RSAaYb - this.f13844EcrQTnpuWeUzy) == 1 && this.f13845RSAaYb == updateOp.f13844EcrQTnpuWeUzy && this.f13844EcrQTnpuWeUzy == updateOp.f13845RSAaYb) {
                return true;
            }
            if (this.f13845RSAaYb != updateOp.f13845RSAaYb || this.f13844EcrQTnpuWeUzy != updateOp.f13844EcrQTnpuWeUzy) {
                return false;
            }
            Object obj2 = this.f13846ixm;
            if (obj2 != null) {
                if (!obj2.equals(updateOp.f13846ixm)) {
                    return false;
                }
            } else if (updateOp.f13846ixm != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f13847zyhKqkFVOX * 31) + this.f13844EcrQTnpuWeUzy) * 31) + this.f13845RSAaYb;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m13746zyhKqkFVOX() + ",s:" + this.f13844EcrQTnpuWeUzy + "c:" + this.f13845RSAaYb + ",p:" + this.f13846ixm + "]";
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public String m13746zyhKqkFVOX() {
            int i = this.f13847zyhKqkFVOX;
            if (i == 1) {
                return "add";
            }
            if (i == 2) {
                return "rm";
            }
            if (i != 4) {
                return i != 8 ? "??" : "mv";
            }
            return "up";
        }
    }

    public AdapterHelper(Callback callback) {
        this(callback, false);
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public UpdateOp mo13712EcrQTnpuWeUzy(int i, int i2, int i3, Object obj) {
        UpdateOp updateOp = (UpdateOp) this.f13840zyhKqkFVOX.mo4740zyhKqkFVOX();
        if (updateOp == null) {
            return new UpdateOp(i, i2, i3, obj);
        }
        updateOp.f13847zyhKqkFVOX = i;
        updateOp.f13844EcrQTnpuWeUzy = i2;
        updateOp.f13845RSAaYb = i3;
        updateOp.f13846ixm = obj;
        return updateOp;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m13713DjtfZs(UpdateOp updateOp, int i) {
        this.f13837RSAaYb.mo13738EcrQTnpuWeUzy(updateOp);
        int i2 = updateOp.f13847zyhKqkFVOX;
        if (i2 == 2) {
            this.f13837RSAaYb.mo13741puWeUzyhK(i, updateOp.f13845RSAaYb);
        } else {
            if (i2 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f13837RSAaYb.mo13740ixm(i, updateOp.f13845RSAaYb, updateOp.f13846ixm);
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m13714RSAaYb(UpdateOp updateOp) {
        m13732xm(updateOp);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m13715fZsNJMl() {
        m13717lCixm();
        int size = this.f13836EcrQTnpuWeUzy.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = (UpdateOp) this.f13836EcrQTnpuWeUzy.get(i);
            int i2 = updateOp.f13847zyhKqkFVOX;
            if (i2 == 1) {
                this.f13837RSAaYb.mo13739RSAaYb(updateOp);
                this.f13837RSAaYb.mo13744qkFVOXoBRSAaY(updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb);
            } else if (i2 == 2) {
                this.f13837RSAaYb.mo13739RSAaYb(updateOp);
                this.f13837RSAaYb.mo13741puWeUzyhK(updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb);
            } else if (i2 == 4) {
                this.f13837RSAaYb.mo13739RSAaYb(updateOp);
                this.f13837RSAaYb.mo13740ixm(updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb, updateOp.f13846ixm);
            } else if (i2 == 8) {
                this.f13837RSAaYb.mo13739RSAaYb(updateOp);
                this.f13837RSAaYb.mo13742zyhKqkFVOX(updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb);
            }
            Runnable runnable = this.f13843oBRSAaY;
            if (runnable != null) {
                runnable.run();
            }
        }
        m13730AaYbLdHgwGPDjtfZ(this.f13836EcrQTnpuWeUzy);
        this.f13839puWeUzyhK = 0;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m13716EcrQTnpuWeU() {
        return this.f13836EcrQTnpuWeUzy.size() > 0;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m13717lCixm() {
        int size = this.f13838ixm.size();
        for (int i = 0; i < size; i++) {
            this.f13837RSAaYb.mo13739RSAaYb((UpdateOp) this.f13838ixm.get(i));
        }
        m13730AaYbLdHgwGPDjtfZ(this.f13838ixm);
        this.f13839puWeUzyhK = 0;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean m13718lCixm(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f13836EcrQTnpuWeUzy.add(mo13712EcrQTnpuWeUzy(2, i, i2, null));
        this.f13839puWeUzyhK |= 2;
        return this.f13836EcrQTnpuWeUzy.size() == 1;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m13719sNJMlCixm() {
        this.f13842qkFVOXoBRSAaY.m14186EcrQTnpuWeUzy(this.f13836EcrQTnpuWeUzy);
        int size = this.f13836EcrQTnpuWeUzy.size();
        for (int i = 0; i < size; i++) {
            UpdateOp updateOp = (UpdateOp) this.f13836EcrQTnpuWeUzy.get(i);
            int i2 = updateOp.f13847zyhKqkFVOX;
            if (i2 == 1) {
                m13724ixm(updateOp);
            } else if (i2 == 2) {
                m13731jtfZsNJMlC(updateOp);
            } else if (i2 == 4) {
                m13733qkFVOXoBRSAaY(updateOp);
            } else if (i2 == 8) {
                m13714RSAaYb(updateOp);
            }
            Runnable runnable = this.f13843oBRSAaY;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f13836EcrQTnpuWeUzy.clear();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean m13720DjtfZsNJMl(int i, int i2) {
        if (i2 < 1) {
            return false;
        }
        this.f13836EcrQTnpuWeUzy.add(mo13712EcrQTnpuWeUzy(1, i, i2, null));
        this.f13839puWeUzyhK |= 1;
        return this.f13836EcrQTnpuWeUzy.size() == 1;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m13721RSAaYbLdHgwGP(int i) {
        return (i & this.f13839puWeUzyhK) != 0;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int m13722qkFVOXoB(int i) {
        return m13729zyhKq(i, 0);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean m13723ixm(int i, int i2, int i3) {
        if (i == i2) {
            return false;
        }
        if (i3 != 1) {
            throw new IllegalArgumentException("Moving more than 1 item is not supported yet");
        }
        this.f13836EcrQTnpuWeUzy.add(mo13712EcrQTnpuWeUzy(8, i, i2, null));
        this.f13839puWeUzyhK |= 8;
        return this.f13836EcrQTnpuWeUzy.size() == 1;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m13724ixm(UpdateOp updateOp) {
        m13732xm(updateOp);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int m13725EcrQTnpuWeUz(int i, int i2) {
        int i3;
        int i4;
        for (int size = this.f13838ixm.size() - 1; size >= 0; size--) {
            UpdateOp updateOp = (UpdateOp) this.f13838ixm.get(size);
            int i5 = updateOp.f13847zyhKqkFVOX;
            if (i5 == 8) {
                int i6 = updateOp.f13844EcrQTnpuWeUzy;
                int i7 = updateOp.f13845RSAaYb;
                if (i6 < i7) {
                    i4 = i6;
                    i3 = i7;
                } else {
                    i3 = i6;
                    i4 = i7;
                }
                if (i < i4 || i > i3) {
                    if (i < i6) {
                        if (i2 == 1) {
                            updateOp.f13844EcrQTnpuWeUzy = i6 + 1;
                            updateOp.f13845RSAaYb = i7 + 1;
                        } else if (i2 == 2) {
                            updateOp.f13844EcrQTnpuWeUzy = i6 - 1;
                            updateOp.f13845RSAaYb = i7 - 1;
                        }
                    }
                } else if (i4 == i6) {
                    if (i2 == 1) {
                        updateOp.f13845RSAaYb = i7 + 1;
                    } else if (i2 == 2) {
                        updateOp.f13845RSAaYb = i7 - 1;
                    }
                    i++;
                } else {
                    if (i2 == 1) {
                        updateOp.f13844EcrQTnpuWeUzy = i6 + 1;
                    } else if (i2 == 2) {
                        updateOp.f13844EcrQTnpuWeUzy = i6 - 1;
                    }
                    i--;
                }
            } else {
                int i8 = updateOp.f13844EcrQTnpuWeUzy;
                if (i8 <= i) {
                    if (i5 == 1) {
                        i -= updateOp.f13845RSAaYb;
                    } else if (i5 == 2) {
                        i += updateOp.f13845RSAaYb;
                    }
                } else if (i2 == 1) {
                    updateOp.f13844EcrQTnpuWeUzy = i8 + 1;
                } else if (i2 == 2) {
                    updateOp.f13844EcrQTnpuWeUzy = i8 - 1;
                }
            }
        }
        for (int size2 = this.f13838ixm.size() - 1; size2 >= 0; size2--) {
            UpdateOp updateOp2 = (UpdateOp) this.f13838ixm.get(size2);
            if (updateOp2.f13847zyhKqkFVOX == 8) {
                int i9 = updateOp2.f13845RSAaYb;
                if (i9 == updateOp2.f13844EcrQTnpuWeUzy || i9 < 0) {
                    this.f13838ixm.remove(size2);
                    mo13727zyhKqkFVOX(updateOp2);
                }
            } else if (updateOp2.f13845RSAaYb <= 0) {
                this.f13838ixm.remove(size2);
                mo13727zyhKqkFVOX(updateOp2);
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m13726puWeUzyhK(int i) {
        int size = this.f13838ixm.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = (UpdateOp) this.f13838ixm.get(i2);
            int i3 = updateOp.f13847zyhKqkFVOX;
            if (i3 == 8) {
                if (m13729zyhKq(updateOp.f13845RSAaYb, i2 + 1) == i) {
                    return true;
                }
            } else if (i3 == 1) {
                int i4 = updateOp.f13844EcrQTnpuWeUzy;
                int i5 = updateOp.f13845RSAaYb + i4;
                while (i4 < i5) {
                    if (m13729zyhKq(i4, i2 + 1) == i) {
                        return true;
                    }
                    i4++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.OpReorderer.Callback
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo13727zyhKqkFVOX(UpdateOp updateOp) {
        if (this.f13841jtfZsNJMlC) {
            return;
        }
        updateOp.f13846ixm = null;
        this.f13840zyhKqkFVOX.mo4739EcrQTnpuWeUzy(updateOp);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int m13729zyhKq(int i, int i2) {
        int size = this.f13838ixm.size();
        while (i2 < size) {
            UpdateOp updateOp = (UpdateOp) this.f13838ixm.get(i2);
            int i3 = updateOp.f13847zyhKqkFVOX;
            if (i3 == 8) {
                int i4 = updateOp.f13844EcrQTnpuWeUzy;
                if (i4 == i) {
                    i = updateOp.f13845RSAaYb;
                } else {
                    if (i4 < i) {
                        i--;
                    }
                    if (updateOp.f13845RSAaYb <= i) {
                        i++;
                    }
                }
            } else {
                int i5 = updateOp.f13844EcrQTnpuWeUzy;
                if (i5 > i) {
                    continue;
                } else if (i3 == 2) {
                    int i6 = updateOp.f13845RSAaYb;
                    if (i < i5 + i6) {
                        return -1;
                    }
                    i -= i6;
                } else if (i3 == 1) {
                    i += updateOp.f13845RSAaYb;
                }
            }
            i2++;
        }
        return i;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public void m13730AaYbLdHgwGPDjtfZ(List list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            mo13727zyhKqkFVOX((UpdateOp) list.get(i));
        }
        list.clear();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m13731jtfZsNJMlC(UpdateOp updateOp) {
        boolean z;
        byte b;
        int i = updateOp.f13844EcrQTnpuWeUzy;
        int i2 = updateOp.f13845RSAaYb + i;
        byte b2 = -1;
        int i3 = i;
        int i4 = 0;
        while (i3 < i2) {
            if (this.f13837RSAaYb.mo13745oBRSAaY(i3) != null || m13726puWeUzyhK(i3)) {
                if (b2 == 0) {
                    m13728YbLdHgwGPDjtfZsN(mo13712EcrQTnpuWeUzy(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 1;
            } else {
                if (b2 == 1) {
                    m13732xm(mo13712EcrQTnpuWeUzy(2, i, i4, null));
                    z = true;
                } else {
                    z = false;
                }
                b = 0;
            }
            if (z) {
                i3 -= i4;
                i2 -= i4;
                i4 = 1;
            } else {
                i4++;
            }
            i3++;
            b2 = b;
        }
        if (i4 != updateOp.f13845RSAaYb) {
            mo13727zyhKqkFVOX(updateOp);
            updateOp = mo13712EcrQTnpuWeUzy(2, i, i4, null);
        }
        if (b2 == 0) {
            m13728YbLdHgwGPDjtfZsN(updateOp);
        } else {
            m13732xm(updateOp);
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m13732xm(UpdateOp updateOp) {
        this.f13838ixm.add(updateOp);
        int i = updateOp.f13847zyhKqkFVOX;
        if (i == 1) {
            this.f13837RSAaYb.mo13744qkFVOXoBRSAaY(updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb);
            return;
        }
        if (i == 2) {
            this.f13837RSAaYb.mo13743jtfZsNJMlC(updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb);
            return;
        }
        if (i == 4) {
            this.f13837RSAaYb.mo13740ixm(updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb, updateOp.f13846ixm);
        } else {
            if (i == 8) {
                this.f13837RSAaYb.mo13742zyhKqkFVOX(updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + updateOp);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m13733qkFVOXoBRSAaY(UpdateOp updateOp) {
        int i = updateOp.f13844EcrQTnpuWeUzy;
        int i2 = updateOp.f13845RSAaYb + i;
        int i3 = 0;
        byte b = -1;
        int i4 = i;
        while (i < i2) {
            if (this.f13837RSAaYb.mo13745oBRSAaY(i) != null || m13726puWeUzyhK(i)) {
                if (b == 0) {
                    m13728YbLdHgwGPDjtfZsN(mo13712EcrQTnpuWeUzy(4, i4, i3, updateOp.f13846ixm));
                    i4 = i;
                    i3 = 0;
                }
                b = 1;
            } else {
                if (b == 1) {
                    m13732xm(mo13712EcrQTnpuWeUzy(4, i4, i3, updateOp.f13846ixm));
                    i4 = i;
                    i3 = 0;
                }
                b = 0;
            }
            i3++;
            i++;
        }
        if (i3 != updateOp.f13845RSAaYb) {
            Object obj = updateOp.f13846ixm;
            mo13727zyhKqkFVOX(updateOp);
            updateOp = mo13712EcrQTnpuWeUzy(4, i4, i3, obj);
        }
        if (b == 0) {
            m13728YbLdHgwGPDjtfZsN(updateOp);
        } else {
            m13732xm(updateOp);
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean m13734OXoBRSAaYbL(int i, int i2, Object obj) {
        if (i2 < 1) {
            return false;
        }
        this.f13836EcrQTnpuWeUzy.add(mo13712EcrQTnpuWeUzy(4, i, i2, obj));
        this.f13839puWeUzyhK |= 4;
        return this.f13836EcrQTnpuWeUzy.size() == 1;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean m13735zyhKqkFVOX() {
        return (this.f13838ixm.isEmpty() || this.f13836EcrQTnpuWeUzy.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int m13736oBRSAaY(int i) {
        int size = this.f13836EcrQTnpuWeUzy.size();
        for (int i2 = 0; i2 < size; i2++) {
            UpdateOp updateOp = (UpdateOp) this.f13836EcrQTnpuWeUzy.get(i2);
            int i3 = updateOp.f13847zyhKqkFVOX;
            if (i3 != 1) {
                if (i3 == 2) {
                    int i4 = updateOp.f13844EcrQTnpuWeUzy;
                    if (i4 <= i) {
                        int i5 = updateOp.f13845RSAaYb;
                        if (i4 + i5 > i) {
                            return -1;
                        }
                        i -= i5;
                    } else {
                        continue;
                    }
                } else if (i3 == 8) {
                    int i6 = updateOp.f13844EcrQTnpuWeUzy;
                    if (i6 == i) {
                        i = updateOp.f13845RSAaYb;
                    } else {
                        if (i6 < i) {
                            i--;
                        }
                        if (updateOp.f13845RSAaYb <= i) {
                            i++;
                        }
                    }
                }
            } else if (updateOp.f13844EcrQTnpuWeUzy <= i) {
                i += updateOp.f13845RSAaYb;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m13737hKqkFVOX() {
        m13730AaYbLdHgwGPDjtfZ(this.f13836EcrQTnpuWeUzy);
        m13730AaYbLdHgwGPDjtfZ(this.f13838ixm);
        this.f13839puWeUzyhK = 0;
    }

    public AdapterHelper(Callback callback, boolean z) {
        this.f13840zyhKqkFVOX = new Pools.SimplePool(30);
        this.f13836EcrQTnpuWeUzy = new ArrayList();
        this.f13838ixm = new ArrayList();
        this.f13839puWeUzyhK = 0;
        this.f13837RSAaYb = callback;
        this.f13841jtfZsNJMlC = z;
        this.f13842qkFVOXoBRSAaY = new OpReorderer(this);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m13728YbLdHgwGPDjtfZsN(UpdateOp updateOp) {
        int i;
        int i2 = updateOp.f13847zyhKqkFVOX;
        if (i2 == 1 || i2 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM13725EcrQTnpuWeUz = m13725EcrQTnpuWeUz(updateOp.f13844EcrQTnpuWeUzy, i2);
        int i3 = updateOp.f13844EcrQTnpuWeUzy;
        int i4 = updateOp.f13847zyhKqkFVOX;
        if (i4 == 2) {
            i = 0;
        } else {
            if (i4 != 4) {
                throw new IllegalArgumentException(Rmgpdv.NMjTRYBJ + updateOp);
            }
            i = 1;
        }
        int i5 = 1;
        for (int i6 = 1; i6 < updateOp.f13845RSAaYb; i6++) {
            int iM13725EcrQTnpuWeUz2 = m13725EcrQTnpuWeUz(updateOp.f13844EcrQTnpuWeUzy + (i * i6), updateOp.f13847zyhKqkFVOX);
            int i7 = updateOp.f13847zyhKqkFVOX;
            if (i7 == 2 ? iM13725EcrQTnpuWeUz2 != iM13725EcrQTnpuWeUz : !(i7 == 4 && iM13725EcrQTnpuWeUz2 == iM13725EcrQTnpuWeUz + 1)) {
                UpdateOp updateOpMo13712EcrQTnpuWeUzy = mo13712EcrQTnpuWeUzy(i7, iM13725EcrQTnpuWeUz, i5, updateOp.f13846ixm);
                m13713DjtfZs(updateOpMo13712EcrQTnpuWeUzy, i3);
                mo13727zyhKqkFVOX(updateOpMo13712EcrQTnpuWeUzy);
                if (updateOp.f13847zyhKqkFVOX == 4) {
                    i3 += i5;
                }
                i5 = 1;
                iM13725EcrQTnpuWeUz = iM13725EcrQTnpuWeUz2;
            } else {
                i5++;
            }
        }
        Object obj = updateOp.f13846ixm;
        mo13727zyhKqkFVOX(updateOp);
        if (i5 > 0) {
            UpdateOp updateOpMo13712EcrQTnpuWeUzy2 = mo13712EcrQTnpuWeUzy(updateOp.f13847zyhKqkFVOX, iM13725EcrQTnpuWeUz, i5, obj);
            m13713DjtfZs(updateOpMo13712EcrQTnpuWeUzy2, i3);
            mo13727zyhKqkFVOX(updateOpMo13712EcrQTnpuWeUzy2);
        }
    }
}
