package androidx.media3.datasource.cache;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
final class CachedContent {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f8583EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ArrayList f8584RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final TreeSet f8585ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f8586zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public DefaultContentMetadata f8587oBRSAaY;

    public static final class Range {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f8588EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f8589zyhKqkFVOX;

        public Range(long j, long j2) {
            this.f8589zyhKqkFVOX = j;
            this.f8588EcrQTnpuWeUzy = j2;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m8687EcrQTnpuWeUzy(long j, long j2) {
            long j3 = this.f8589zyhKqkFVOX;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.f8588EcrQTnpuWeUzy;
            return j4 == -1 || j3 + j4 > j;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m8688zyhKqkFVOX(long j, long j2) {
            long j3 = this.f8588EcrQTnpuWeUzy;
            if (j3 == -1) {
                return j >= this.f8589zyhKqkFVOX;
            }
            if (j2 == -1) {
                return false;
            }
            long j4 = this.f8589zyhKqkFVOX;
            return j4 <= j && j + j2 <= j4 + j3;
        }
    }

    public CachedContent(int i, String str) {
        this(i, str, DefaultContentMetadata.f8610ixm);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && CachedContent.class == obj.getClass()) {
            CachedContent cachedContent = (CachedContent) obj;
            if (this.f8586zyhKqkFVOX == cachedContent.f8586zyhKqkFVOX && this.f8583EcrQTnpuWeUzy.equals(cachedContent.f8583EcrQTnpuWeUzy) && this.f8585ixm.equals(cachedContent.f8585ixm) && this.f8587oBRSAaY.equals(cachedContent.f8587oBRSAaY)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f8586zyhKqkFVOX * 31) + this.f8583EcrQTnpuWeUzy.hashCode()) * 31) + this.f8587oBRSAaY.hashCode();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m8674EcrQTnpuWeUzy(ContentMetadataMutations contentMetadataMutations) {
        DefaultContentMetadata defaultContentMetadata = this.f8587oBRSAaY;
        DefaultContentMetadata defaultContentMetadataM8743oBRSAaY = defaultContentMetadata.m8743oBRSAaY(contentMetadataMutations);
        this.f8587oBRSAaY = defaultContentMetadataM8743oBRSAaY;
        return !defaultContentMetadataM8743oBRSAaY.equals(defaultContentMetadata);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public SimpleCacheSpan m8675DjtfZs(SimpleCacheSpan simpleCacheSpan, long j, boolean z) {
        long j2;
        Assertions.m8065qkFVOXoBRSAaY(this.f8585ixm.remove(simpleCacheSpan));
        File file = (File) Assertions.m8066oBRSAaY(simpleCacheSpan.f8570LdHgwGPDjtfZsNJM);
        if (z) {
            j2 = j;
            File fileM8769EcrQTnpuWeU = SimpleCacheSpan.m8769EcrQTnpuWeU((File) Assertions.m8066oBRSAaY(file.getParentFile()), this.f8586zyhKqkFVOX, simpleCacheSpan.f8569EcrQTnpuWeUz, j2);
            if (file.renameTo(fileM8769EcrQTnpuWeU)) {
                file = fileM8769EcrQTnpuWeU;
            } else {
                Log.m8166puWeUzyhK("CachedContent", "Failed to rename " + file + " to " + fileM8769EcrQTnpuWeU);
            }
        } else {
            j2 = j;
        }
        SimpleCacheSpan simpleCacheSpanM8773lCixm = simpleCacheSpan.m8773lCixm(file, j2);
        this.f8585ixm.add(simpleCacheSpanM8773lCixm);
        return simpleCacheSpanM8773lCixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public DefaultContentMetadata m8676RSAaYb() {
        return this.f8587oBRSAaY;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m8677fZsNJMl(long j, long j2) {
        for (int i = 0; i < this.f8584RSAaYb.size(); i++) {
            if (((Range) this.f8584RSAaYb.get(i)).m8687EcrQTnpuWeUzy(j, j2)) {
                return false;
            }
        }
        this.f8584RSAaYb.add(new Range(j, j2));
        return true;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m8678lCixm() {
        return this.f8584RSAaYb.isEmpty();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m8679qkFVOXoB(long j) {
        for (int i = 0; i < this.f8584RSAaYb.size(); i++) {
            if (((Range) this.f8584RSAaYb.get(i)).f8589zyhKqkFVOX == j) {
                this.f8584RSAaYb.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long m8680ixm(long j, long j2) {
        Assertions.m8063zyhKqkFVOX(j >= 0);
        Assertions.m8063zyhKqkFVOX(j2 >= 0);
        SimpleCacheSpan simpleCacheSpanM8686oBRSAaY = m8686oBRSAaY(j, j2);
        if (simpleCacheSpanM8686oBRSAaY.m8665oBRSAaY()) {
            return -Math.min(simpleCacheSpanM8686oBRSAaY.m8664puWeUzyhK() ? Long.MAX_VALUE : simpleCacheSpanM8686oBRSAaY.f8567VOXoBRSAa, j2);
        }
        long j3 = j + j2;
        long j4 = j3 >= 0 ? j3 : Long.MAX_VALUE;
        long jMax = simpleCacheSpanM8686oBRSAaY.f8569EcrQTnpuWeUz + simpleCacheSpanM8686oBRSAaY.f8567VOXoBRSAa;
        if (jMax < j4) {
            for (SimpleCacheSpan simpleCacheSpan : this.f8585ixm.tailSet(simpleCacheSpanM8686oBRSAaY, false)) {
                long j5 = simpleCacheSpan.f8569EcrQTnpuWeUz;
                if (j5 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j5 + simpleCacheSpan.f8567VOXoBRSAa);
                if (jMax >= j4) {
                    break;
                }
            }
        }
        return Math.min(jMax - j, j2);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean m8681puWeUzyhK(long j, long j2) {
        for (int i = 0; i < this.f8584RSAaYb.size(); i++) {
            if (((Range) this.f8584RSAaYb.get(i)).m8688zyhKqkFVOX(j, j2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m8682zyhKqkFVOX(SimpleCacheSpan simpleCacheSpan) {
        this.f8585ixm.add(simpleCacheSpan);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean m8683YbLdHgwGPDjtfZsN(CacheSpan cacheSpan) {
        if (!this.f8585ixm.remove(cacheSpan)) {
            return false;
        }
        File file = cacheSpan.f8570LdHgwGPDjtfZsNJM;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TreeSet m8684jtfZsNJMlC() {
        return this.f8585ixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean m8685qkFVOXoBRSAaY() {
        return this.f8585ixm.isEmpty();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public SimpleCacheSpan m8686oBRSAaY(long j, long j2) {
        SimpleCacheSpan simpleCacheSpanM8770qkFVOXoB = SimpleCacheSpan.m8770qkFVOXoB(this.f8583EcrQTnpuWeUzy, j);
        SimpleCacheSpan simpleCacheSpan = (SimpleCacheSpan) this.f8585ixm.floor(simpleCacheSpanM8770qkFVOXoB);
        if (simpleCacheSpan != null && simpleCacheSpan.f8569EcrQTnpuWeUz + simpleCacheSpan.f8567VOXoBRSAa > j) {
            return simpleCacheSpan;
        }
        SimpleCacheSpan simpleCacheSpan2 = (SimpleCacheSpan) this.f8585ixm.ceiling(simpleCacheSpanM8770qkFVOXoB);
        if (simpleCacheSpan2 != null) {
            long j3 = simpleCacheSpan2.f8569EcrQTnpuWeUz - j;
            j2 = j2 == -1 ? j3 : Math.min(j3, j2);
        }
        return SimpleCacheSpan.m8767DjtfZs(this.f8583EcrQTnpuWeUzy, j, j2);
    }

    public CachedContent(int i, String str, DefaultContentMetadata defaultContentMetadata) {
        this.f8586zyhKqkFVOX = i;
        this.f8583EcrQTnpuWeUzy = str;
        this.f8587oBRSAaY = defaultContentMetadata;
        this.f8585ixm = new TreeSet();
        this.f8584RSAaYb = new ArrayList();
    }
}
