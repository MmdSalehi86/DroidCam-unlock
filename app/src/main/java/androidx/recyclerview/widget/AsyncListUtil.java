package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;

/* JADX INFO: loaded from: classes.dex */
public class AsyncListUtil<T> {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f13868EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f13869DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ViewCallback f13870RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int[] f13871fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final SparseIntArray f13872EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int[] f13873lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f13874RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f13875qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final DataCallback f13876ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int[] f13877puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Class f13878zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f13879YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f13880zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ThreadUtil.MainThreadCallback f13881jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ThreadUtil.BackgroundCallback f13882qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final TileList f13883oBRSAaY;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListUtil$1, reason: invalid class name */
    public class AnonymousClass1 implements ThreadUtil.MainThreadCallback<T> {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ AsyncListUtil f13884zyhKqkFVOX;

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo13762EcrQTnpuWeUzy(int i, int i2) {
            if (m13763RSAaYb(i)) {
                TileList.Tile tileM14731RSAaYb = this.f13884zyhKqkFVOX.f13883oBRSAaY.m14731RSAaYb(i2);
                if (tileM14731RSAaYb != null) {
                    this.f13884zyhKqkFVOX.f13882qkFVOXoBRSAaY.mo13767EcrQTnpuWeUzy(tileM14731RSAaYb);
                    return;
                }
                Log.e("AsyncListUtil", "tile not found @" + i2);
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean m13763RSAaYb(int i) {
            return i == this.f13884zyhKqkFVOX.f13874RSAaYbLdHgwGP;
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo13764ixm(int i, int i2) {
            if (m13763RSAaYb(i)) {
                AsyncListUtil asyncListUtil = this.f13884zyhKqkFVOX;
                asyncListUtil.f13875qkFVOXoB = i2;
                asyncListUtil.f13870RSAaYb.m13784ixm();
                AsyncListUtil asyncListUtil2 = this.f13884zyhKqkFVOX;
                asyncListUtil2.f13880zyhKq = asyncListUtil2.f13874RSAaYbLdHgwGP;
                m13766oBRSAaY();
                AsyncListUtil asyncListUtil3 = this.f13884zyhKqkFVOX;
                asyncListUtil3.f13879YbLdHgwGPDjtfZsN = false;
                asyncListUtil3.m13761zyhKqkFVOX();
            }
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.MainThreadCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo13765zyhKqkFVOX(int i, TileList.Tile tile) {
            if (!m13763RSAaYb(i)) {
                this.f13884zyhKqkFVOX.f13882qkFVOXoBRSAaY.mo13767EcrQTnpuWeUzy(tile);
                return;
            }
            TileList.Tile tileM14733zyhKqkFVOX = this.f13884zyhKqkFVOX.f13883oBRSAaY.m14733zyhKqkFVOX(tile);
            if (tileM14733zyhKqkFVOX != null) {
                Log.e("AsyncListUtil", "duplicate tile @" + tileM14733zyhKqkFVOX.f14494EcrQTnpuWeUzy);
                this.f13884zyhKqkFVOX.f13882qkFVOXoBRSAaY.mo13767EcrQTnpuWeUzy(tileM14733zyhKqkFVOX);
            }
            int i2 = tile.f14494EcrQTnpuWeUzy + tile.f14496ixm;
            int i3 = 0;
            while (i3 < this.f13884zyhKqkFVOX.f13872EcrQTnpuWeU.size()) {
                int iKeyAt = this.f13884zyhKqkFVOX.f13872EcrQTnpuWeU.keyAt(i3);
                if (tile.f14494EcrQTnpuWeUzy > iKeyAt || iKeyAt >= i2) {
                    i3++;
                } else {
                    this.f13884zyhKqkFVOX.f13872EcrQTnpuWeU.removeAt(i3);
                    this.f13884zyhKqkFVOX.f13870RSAaYb.m13783RSAaYb(iKeyAt);
                }
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final void m13766oBRSAaY() {
            for (int i = 0; i < this.f13884zyhKqkFVOX.f13883oBRSAaY.m14734oBRSAaY(); i++) {
                AsyncListUtil asyncListUtil = this.f13884zyhKqkFVOX;
                asyncListUtil.f13882qkFVOXoBRSAaY.mo13767EcrQTnpuWeUzy(asyncListUtil.f13883oBRSAaY.m14732ixm(i));
            }
            this.f13884zyhKqkFVOX.f13883oBRSAaY.m14730EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.AsyncListUtil$2, reason: invalid class name */
    public class AnonymousClass2 implements ThreadUtil.BackgroundCallback<T> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final SparseBooleanArray f13885EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f13886RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f13887ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public TileList.Tile f13888zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f13889jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final /* synthetic */ AsyncListUtil f13890qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f13891oBRSAaY;

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void mo13767EcrQTnpuWeUzy(TileList.Tile tile) {
            this.f13890qkFVOXoBRSAaY.f13876ixm.m13780ixm(tile.f14497zyhKqkFVOX, tile.f14496ixm);
            tile.f14495RSAaYb = this.f13888zyhKqkFVOX;
            this.f13888zyhKqkFVOX = tile;
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void mo13768RSAaYb(int i) {
            this.f13887ixm = i;
            this.f13885EcrQTnpuWeUzy.clear();
            int iM13779RSAaYb = this.f13890qkFVOXoBRSAaY.f13876ixm.m13779RSAaYb();
            this.f13886RSAaYb = iM13779RSAaYb;
            this.f13890qkFVOXoBRSAaY.f13881jtfZsNJMlC.mo13764ixm(this.f13887ixm, iM13779RSAaYb);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final void m13769fZsNJMl(int i) {
            this.f13885EcrQTnpuWeUzy.delete(i);
            this.f13890qkFVOXoBRSAaY.f13881jtfZsNJMlC.mo13762EcrQTnpuWeUzy(this.f13887ixm, i);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean m13770lCixm(int i) {
            return this.f13885EcrQTnpuWeUzy.get(i);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void mo13771ixm(int i, int i2) {
            if (m13770lCixm(i)) {
                return;
            }
            TileList.Tile tileM13777oBRSAaY = m13777oBRSAaY();
            tileM13777oBRSAaY.f14494EcrQTnpuWeUzy = i;
            int iMin = Math.min(this.f13890qkFVOXoBRSAaY.f13868EcrQTnpuWeUzy, this.f13886RSAaYb - i);
            tileM13777oBRSAaY.f14496ixm = iMin;
            this.f13890qkFVOXoBRSAaY.f13876ixm.m13781zyhKqkFVOX(tileM13777oBRSAaY.f14497zyhKqkFVOX, tileM13777oBRSAaY.f14494EcrQTnpuWeUzy, iMin);
            m13776qkFVOXoBRSAaY(i2);
            m13775jtfZsNJMlC(tileM13777oBRSAaY);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final int m13772puWeUzyhK(int i) {
            return i - (i % this.f13890qkFVOXoBRSAaY.f13868EcrQTnpuWeUzy);
        }

        @Override // androidx.recyclerview.widget.ThreadUtil.BackgroundCallback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo13773zyhKqkFVOX(int i, int i2, int i3, int i4, int i5) {
            if (i > i2) {
                return;
            }
            int iM13772puWeUzyhK = m13772puWeUzyhK(i);
            int iM13772puWeUzyhK2 = m13772puWeUzyhK(i2);
            this.f13891oBRSAaY = m13772puWeUzyhK(i3);
            int iM13772puWeUzyhK3 = m13772puWeUzyhK(i4);
            this.f13889jtfZsNJMlC = iM13772puWeUzyhK3;
            if (i5 == 1) {
                m13774YbLdHgwGPDjtfZsN(this.f13891oBRSAaY, iM13772puWeUzyhK2, i5, true);
                m13774YbLdHgwGPDjtfZsN(iM13772puWeUzyhK2 + this.f13890qkFVOXoBRSAaY.f13868EcrQTnpuWeUzy, this.f13889jtfZsNJMlC, i5, false);
            } else {
                m13774YbLdHgwGPDjtfZsN(iM13772puWeUzyhK, iM13772puWeUzyhK3, i5, false);
                m13774YbLdHgwGPDjtfZsN(this.f13891oBRSAaY, iM13772puWeUzyhK - this.f13890qkFVOXoBRSAaY.f13868EcrQTnpuWeUzy, i5, true);
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final void m13774YbLdHgwGPDjtfZsN(int i, int i2, int i3, boolean z) {
            int i4 = i;
            while (i4 <= i2) {
                this.f13890qkFVOXoBRSAaY.f13882qkFVOXoBRSAaY.mo13771ixm(z ? (i2 + i) - i4 : i4, i3);
                i4 += this.f13890qkFVOXoBRSAaY.f13868EcrQTnpuWeUzy;
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m13775jtfZsNJMlC(TileList.Tile tile) {
            this.f13885EcrQTnpuWeUzy.put(tile.f14494EcrQTnpuWeUzy, true);
            this.f13890qkFVOXoBRSAaY.f13881jtfZsNJMlC.mo13765zyhKqkFVOX(this.f13887ixm, tile);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final void m13776qkFVOXoBRSAaY(int i) {
            int iM13778EcrQTnpuWeUzy = this.f13890qkFVOXoBRSAaY.f13876ixm.m13778EcrQTnpuWeUzy();
            while (this.f13885EcrQTnpuWeUzy.size() >= iM13778EcrQTnpuWeUzy) {
                int iKeyAt = this.f13885EcrQTnpuWeUzy.keyAt(0);
                SparseBooleanArray sparseBooleanArray = this.f13885EcrQTnpuWeUzy;
                int iKeyAt2 = sparseBooleanArray.keyAt(sparseBooleanArray.size() - 1);
                int i2 = this.f13891oBRSAaY - iKeyAt;
                int i3 = iKeyAt2 - this.f13889jtfZsNJMlC;
                if (i2 > 0 && (i2 >= i3 || i == 2)) {
                    m13769fZsNJMl(iKeyAt);
                } else {
                    if (i3 <= 0) {
                        return;
                    }
                    if (i2 >= i3 && i != 1) {
                        return;
                    } else {
                        m13769fZsNJMl(iKeyAt2);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final TileList.Tile m13777oBRSAaY() {
            TileList.Tile tile = this.f13888zyhKqkFVOX;
            if (tile != null) {
                this.f13888zyhKqkFVOX = tile.f14495RSAaYb;
                return tile;
            }
            AsyncListUtil asyncListUtil = this.f13890qkFVOXoBRSAaY;
            return new TileList.Tile(asyncListUtil.f13878zyhKqkFVOX, asyncListUtil.f13868EcrQTnpuWeUzy);
        }
    }

    public static abstract class DataCallback<T> {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m13778EcrQTnpuWeUzy() {
            return 10;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract int m13779RSAaYb();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m13780ixm(Object[] objArr, int i) {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract void m13781zyhKqkFVOX(Object[] objArr, int i, int i2);
    }

    public static abstract class ViewCallback {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract void m13782EcrQTnpuWeUzy(int[] iArr);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract void m13783RSAaYb(int i);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public abstract void m13784ixm();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m13785zyhKqkFVOX(int[] iArr, int[] iArr2, int i) {
            int i2 = iArr[1];
            int i3 = iArr[0];
            int i4 = (i2 - i3) + 1;
            int i5 = i4 / 2;
            iArr2[0] = i3 - (i == 1 ? i4 : i5);
            if (i != 2) {
                i4 = i5;
            }
            iArr2[1] = i2 + i4;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m13761zyhKqkFVOX() {
        int i;
        this.f13870RSAaYb.m13782EcrQTnpuWeUzy(this.f13877puWeUzyhK);
        int[] iArr = this.f13877puWeUzyhK;
        int i2 = iArr[0];
        int i3 = iArr[1];
        if (i2 > i3 || i2 < 0 || i3 >= this.f13875qkFVOXoB) {
            return;
        }
        if (this.f13879YbLdHgwGPDjtfZsN) {
            int[] iArr2 = this.f13873lCixm;
            if (i2 > iArr2[1] || (i = iArr2[0]) > i3) {
                this.f13869DjtfZs = 0;
            } else if (i2 < i) {
                this.f13869DjtfZs = 1;
            } else if (i2 > i) {
                this.f13869DjtfZs = 2;
            }
        } else {
            this.f13869DjtfZs = 0;
        }
        int[] iArr3 = this.f13873lCixm;
        iArr3[0] = i2;
        iArr3[1] = i3;
        this.f13870RSAaYb.m13785zyhKqkFVOX(iArr, this.f13871fZsNJMl, this.f13869DjtfZs);
        int[] iArr4 = this.f13871fZsNJMl;
        iArr4[0] = Math.min(this.f13877puWeUzyhK[0], Math.max(iArr4[0], 0));
        int[] iArr5 = this.f13871fZsNJMl;
        iArr5[1] = Math.max(this.f13877puWeUzyhK[1], Math.min(iArr5[1], this.f13875qkFVOXoB - 1));
        ThreadUtil.BackgroundCallback backgroundCallback = this.f13882qkFVOXoBRSAaY;
        int[] iArr6 = this.f13877puWeUzyhK;
        int i4 = iArr6[0];
        int i5 = iArr6[1];
        int[] iArr7 = this.f13871fZsNJMl;
        backgroundCallback.mo13773zyhKqkFVOX(i4, i5, iArr7[0], iArr7[1], this.f13869DjtfZs);
    }
}
