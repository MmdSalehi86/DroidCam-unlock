package androidx.recyclerview.widget;

import androidx.collection.LongSparseArray;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;

/* JADX INFO: loaded from: classes.dex */
class ViewInfoStore {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SimpleArrayMap f14506zyhKqkFVOX = new SimpleArrayMap();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final LongSparseArray f14505EcrQTnpuWeUzy = new LongSparseArray();

    public static class InfoRecord {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static Pools.Pool f14507RSAaYb = new Pools.SimplePool(20);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public RecyclerView.ItemAnimator.ItemHolderInfo f14508EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public RecyclerView.ItemAnimator.ItemHolderInfo f14509ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f14510zyhKqkFVOX;

        private InfoRecord() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static InfoRecord m14759EcrQTnpuWeUzy() {
            InfoRecord infoRecord = (InfoRecord) f14507RSAaYb.mo4740zyhKqkFVOX();
            return infoRecord == null ? new InfoRecord() : infoRecord;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static void m14760ixm(InfoRecord infoRecord) {
            infoRecord.f14510zyhKqkFVOX = 0;
            infoRecord.f14508EcrQTnpuWeUzy = null;
            infoRecord.f14509ixm = null;
            f14507RSAaYb.mo4739EcrQTnpuWeUzy(infoRecord);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static void m14761zyhKqkFVOX() {
            while (f14507RSAaYb.mo4740zyhKqkFVOX() != null) {
            }
        }
    }

    public interface ProcessCallback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo14347EcrQTnpuWeUzy(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        void mo14348RSAaYb(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo14349ixm(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo2);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo14350zyhKqkFVOX(RecyclerView.ViewHolder viewHolder);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m14742EcrQTnpuWeUzy(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecordM14759EcrQTnpuWeUzy = (InfoRecord) this.f14506zyhKqkFVOX.get(viewHolder);
        if (infoRecordM14759EcrQTnpuWeUzy == null) {
            infoRecordM14759EcrQTnpuWeUzy = InfoRecord.m14759EcrQTnpuWeUzy();
            this.f14506zyhKqkFVOX.put(viewHolder, infoRecordM14759EcrQTnpuWeUzy);
        }
        infoRecordM14759EcrQTnpuWeUzy.f14510zyhKqkFVOX |= 1;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final RecyclerView.ItemAnimator.ItemHolderInfo m14743DjtfZs(RecyclerView.ViewHolder viewHolder, int i) {
        InfoRecord infoRecord;
        RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo;
        int iM2203RSAaYb = this.f14506zyhKqkFVOX.m2203RSAaYb(viewHolder);
        if (iM2203RSAaYb >= 0 && (infoRecord = (InfoRecord) this.f14506zyhKqkFVOX.m2204fZsNJMl(iM2203RSAaYb)) != null) {
            int i2 = infoRecord.f14510zyhKqkFVOX;
            if ((i2 & i) != 0) {
                int i3 = (~i) & i2;
                infoRecord.f14510zyhKqkFVOX = i3;
                if (i == 4) {
                    itemHolderInfo = infoRecord.f14508EcrQTnpuWeUzy;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    itemHolderInfo = infoRecord.f14509ixm;
                }
                if ((i3 & 12) == 0) {
                    this.f14506zyhKqkFVOX.m2207puWeUzyhK(iM2203RSAaYb);
                    InfoRecord.m14760ixm(infoRecord);
                }
                return itemHolderInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void m14744RSAaYb(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordM14759EcrQTnpuWeUzy = (InfoRecord) this.f14506zyhKqkFVOX.get(viewHolder);
        if (infoRecordM14759EcrQTnpuWeUzy == null) {
            infoRecordM14759EcrQTnpuWeUzy = InfoRecord.m14759EcrQTnpuWeUzy();
            this.f14506zyhKqkFVOX.put(viewHolder, infoRecordM14759EcrQTnpuWeUzy);
        }
        infoRecordM14759EcrQTnpuWeUzy.f14509ixm = itemHolderInfo;
        infoRecordM14759EcrQTnpuWeUzy.f14510zyhKqkFVOX |= 8;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m14745fZsNJMl() {
        InfoRecord.m14761zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m14746EcrQTnpuWeU(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = (InfoRecord) this.f14506zyhKqkFVOX.get(viewHolder);
        if (infoRecord == null) {
            return;
        }
        infoRecord.f14510zyhKqkFVOX &= -2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m14747lCixm(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = (InfoRecord) this.f14506zyhKqkFVOX.get(viewHolder);
        return (infoRecord == null || (infoRecord.f14510zyhKqkFVOX & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m14748RSAaYbLdHgwGP(ProcessCallback processCallback) {
        for (int size = this.f14506zyhKqkFVOX.getSize() - 1; size >= 0; size--) {
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) this.f14506zyhKqkFVOX.m2209jtfZsNJMlC(size);
            InfoRecord infoRecord = (InfoRecord) this.f14506zyhKqkFVOX.m2207puWeUzyhK(size);
            int i = infoRecord.f14510zyhKqkFVOX;
            if ((i & 3) == 3) {
                processCallback.mo14350zyhKqkFVOX(viewHolder);
            } else if ((i & 1) != 0) {
                RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo = infoRecord.f14508EcrQTnpuWeUzy;
                if (itemHolderInfo == null) {
                    processCallback.mo14350zyhKqkFVOX(viewHolder);
                } else {
                    processCallback.mo14349ixm(viewHolder, itemHolderInfo, infoRecord.f14509ixm);
                }
            } else if ((i & 14) == 14) {
                processCallback.mo14347EcrQTnpuWeUzy(viewHolder, infoRecord.f14508EcrQTnpuWeUzy, infoRecord.f14509ixm);
            } else if ((i & 12) == 12) {
                processCallback.mo14348RSAaYb(viewHolder, infoRecord.f14508EcrQTnpuWeUzy, infoRecord.f14509ixm);
            } else if ((i & 4) != 0) {
                processCallback.mo14349ixm(viewHolder, infoRecord.f14508EcrQTnpuWeUzy, null);
            } else if ((i & 8) != 0) {
                processCallback.mo14347EcrQTnpuWeUzy(viewHolder, infoRecord.f14508EcrQTnpuWeUzy, infoRecord.f14509ixm);
            }
            InfoRecord.m14760ixm(infoRecord);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public RecyclerView.ItemAnimator.ItemHolderInfo m14749qkFVOXoB(RecyclerView.ViewHolder viewHolder) {
        return m14743DjtfZs(viewHolder, 8);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m14750ixm(long j, RecyclerView.ViewHolder viewHolder) {
        this.f14505EcrQTnpuWeUzy.m2015qkFVOXoB(j, viewHolder);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m14751puWeUzyhK(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = (InfoRecord) this.f14506zyhKqkFVOX.get(viewHolder);
        return (infoRecord == null || (infoRecord.f14510zyhKqkFVOX & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m14752zyhKqkFVOX(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordM14759EcrQTnpuWeUzy = (InfoRecord) this.f14506zyhKqkFVOX.get(viewHolder);
        if (infoRecordM14759EcrQTnpuWeUzy == null) {
            infoRecordM14759EcrQTnpuWeUzy = InfoRecord.m14759EcrQTnpuWeUzy();
            this.f14506zyhKqkFVOX.put(viewHolder, infoRecordM14759EcrQTnpuWeUzy);
        }
        infoRecordM14759EcrQTnpuWeUzy.f14510zyhKqkFVOX |= 2;
        infoRecordM14759EcrQTnpuWeUzy.f14508EcrQTnpuWeUzy = itemHolderInfo;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m14753YbLdHgwGPDjtfZsN(RecyclerView.ViewHolder viewHolder) {
        m14746EcrQTnpuWeU(viewHolder);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public RecyclerView.ItemAnimator.ItemHolderInfo m14754zyhKq(RecyclerView.ViewHolder viewHolder) {
        return m14743DjtfZs(viewHolder, 4);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m14755jtfZsNJMlC() {
        this.f14506zyhKqkFVOX.clear();
        this.f14505EcrQTnpuWeUzy.m2009EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public RecyclerView.ViewHolder m14756qkFVOXoBRSAaY(long j) {
        return (RecyclerView.ViewHolder) this.f14505EcrQTnpuWeUzy.m2020jtfZsNJMlC(j);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m14757zyhKqkFVOX(RecyclerView.ViewHolder viewHolder) {
        for (int iM2012EcrQTnpuWeU = this.f14505EcrQTnpuWeUzy.m2012EcrQTnpuWeU() - 1; iM2012EcrQTnpuWeU >= 0; iM2012EcrQTnpuWeU--) {
            if (viewHolder == this.f14505EcrQTnpuWeUzy.m2022zyhKqkFVOX(iM2012EcrQTnpuWeU)) {
                this.f14505EcrQTnpuWeUzy.m2014RSAaYbLdHgwGP(iM2012EcrQTnpuWeU);
                break;
            }
        }
        InfoRecord infoRecord = (InfoRecord) this.f14506zyhKqkFVOX.remove(viewHolder);
        if (infoRecord != null) {
            InfoRecord.m14760ixm(infoRecord);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m14758oBRSAaY(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        InfoRecord infoRecordM14759EcrQTnpuWeUzy = (InfoRecord) this.f14506zyhKqkFVOX.get(viewHolder);
        if (infoRecordM14759EcrQTnpuWeUzy == null) {
            infoRecordM14759EcrQTnpuWeUzy = InfoRecord.m14759EcrQTnpuWeUzy();
            this.f14506zyhKqkFVOX.put(viewHolder, infoRecordM14759EcrQTnpuWeUzy);
        }
        infoRecordM14759EcrQTnpuWeUzy.f14508EcrQTnpuWeUzy = itemHolderInfo;
        infoRecordM14759EcrQTnpuWeUzy.f14510zyhKqkFVOX |= 4;
    }
}
