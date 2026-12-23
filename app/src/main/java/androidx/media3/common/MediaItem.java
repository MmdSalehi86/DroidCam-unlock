package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class MediaItem {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final LocalConfiguration f7356EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final LiveConfiguration f7357RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final LocalConfiguration f7358ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final RequestMetadata f7359puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f7360zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ClippingConfiguration f7361jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ClippingProperties f7362qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final MediaMetadata f7363oBRSAaY;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final MediaItem f7351lCixm = new Builder().m7506zyhKqkFVOX();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final String f7350fZsNJMl = Util.m8424oBRSAaYbLdHgwGPD(0);

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final String f7354YbLdHgwGPDjtfZsN = Util.m8424oBRSAaYbLdHgwGPD(1);

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static final String f7349DjtfZs = Util.m8424oBRSAaYbLdHgwGPD(2);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static final String f7353qkFVOXoB = Util.m8424oBRSAaYbLdHgwGPD(3);

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static final String f7355zyhKq = Util.m8424oBRSAaYbLdHgwGPD(4);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final String f7352RSAaYbLdHgwGP = Util.m8424oBRSAaYbLdHgwGPD(5);

    public static final class AdsConfiguration {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final String f7364ixm = Util.m8424oBRSAaYbLdHgwGPD(0);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Object f7365EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Uri f7366zyhKqkFVOX;

        public static final class Builder {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AdsConfiguration)) {
                return false;
            }
            AdsConfiguration adsConfiguration = (AdsConfiguration) obj;
            return this.f7366zyhKqkFVOX.equals(adsConfiguration.f7366zyhKqkFVOX) && Util.m8380ixm(this.f7365EcrQTnpuWeUzy, adsConfiguration.f7365EcrQTnpuWeUzy);
        }

        public int hashCode() {
            int iHashCode = this.f7366zyhKqkFVOX.hashCode() * 31;
            Object obj = this.f7365EcrQTnpuWeUzy;
            return iHashCode + (obj != null ? obj.hashCode() : 0);
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Uri f7367EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public MediaMetadata f7368DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public ClippingConfiguration.Builder f7369RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Object f7370fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public AdsConfiguration f7371lCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public LiveConfiguration.Builder f7372qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public String f7373ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public TnpuWeUzyhK f7374puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public String f7375zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public long f7376YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public RequestMetadata f7377zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public List f7378jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public String f7379qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public DrmConfiguration.Builder f7380oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m7500EcrQTnpuWeUzy(String str) {
            this.f7379qkFVOXoBRSAaY = str;
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Builder m7501RSAaYb(LiveConfiguration liveConfiguration) {
            this.f7372qkFVOXoB = liveConfiguration.m7531zyhKqkFVOX();
            return this;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Builder m7502fZsNJMl(Uri uri) {
            this.f7367EcrQTnpuWeUzy = uri;
            return this;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Builder m7503lCixm(Object obj) {
            this.f7370fZsNJMl = obj;
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m7504ixm(DrmConfiguration drmConfiguration) {
            this.f7380oBRSAaY = drmConfiguration != null ? drmConfiguration.m7520EcrQTnpuWeUzy() : new DrmConfiguration.Builder();
            return this;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Builder m7505puWeUzyhK(List list) {
            this.f7374puWeUzyhK = TnpuWeUzyhK.m22163DjtfZsNJMl(list);
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public MediaItem m7506zyhKqkFVOX() {
            LocalConfiguration localConfiguration;
            Assertions.m8065qkFVOXoBRSAaY(this.f7380oBRSAaY.f7421EcrQTnpuWeUzy == null || this.f7380oBRSAaY.f7425zyhKqkFVOX != null);
            Uri uri = this.f7367EcrQTnpuWeUzy;
            if (uri != null) {
                localConfiguration = new LocalConfiguration(uri, this.f7373ixm, this.f7380oBRSAaY.f7425zyhKqkFVOX != null ? this.f7380oBRSAaY.m7530lCixm() : null, this.f7371lCixm, this.f7378jtfZsNJMlC, this.f7379qkFVOXoBRSAaY, this.f7374puWeUzyhK, this.f7370fZsNJMl, this.f7376YbLdHgwGPDjtfZsN);
            } else {
                localConfiguration = null;
            }
            String str = this.f7375zyhKqkFVOX;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            ClippingProperties clippingPropertiesM7518qkFVOXoBRSAaY = this.f7369RSAaYb.m7518qkFVOXoBRSAaY();
            LiveConfiguration liveConfigurationM7541jtfZsNJMlC = this.f7372qkFVOXoB.m7541jtfZsNJMlC();
            MediaMetadata mediaMetadata = this.f7368DjtfZs;
            if (mediaMetadata == null) {
                mediaMetadata = MediaMetadata.f7508XoBRSAaYbLdHgw;
            }
            return new MediaItem(str2, clippingPropertiesM7518qkFVOXoBRSAaY, localConfiguration, liveConfigurationM7541jtfZsNJMlC, mediaMetadata, this.f7377zyhKq);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public Builder m7507YbLdHgwGPDjtfZsN(String str) {
            return m7502fZsNJMl(str == null ? null : Uri.parse(str));
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Builder m7508jtfZsNJMlC(String str) {
            this.f7373ixm = str;
            return this;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Builder m7509qkFVOXoBRSAaY(List list) {
            this.f7378jtfZsNJMlC = (list == null || list.isEmpty()) ? Collections.EMPTY_LIST : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Builder m7510oBRSAaY(String str) {
            this.f7375zyhKqkFVOX = (String) Assertions.m8066oBRSAaY(str);
            return this;
        }

        public Builder() {
            this.f7369RSAaYb = new ClippingConfiguration.Builder();
            this.f7380oBRSAaY = new DrmConfiguration.Builder();
            this.f7378jtfZsNJMlC = Collections.EMPTY_LIST;
            this.f7374puWeUzyhK = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
            this.f7372qkFVOXoB = new LiveConfiguration.Builder();
            this.f7377zyhKq = RequestMetadata.f7463RSAaYb;
            this.f7376YbLdHgwGPDjtfZsN = -9223372036854775807L;
        }

        public Builder(MediaItem mediaItem) {
            DrmConfiguration.Builder builder;
            this();
            this.f7369RSAaYb = mediaItem.f7361jtfZsNJMlC.m7511zyhKqkFVOX();
            this.f7375zyhKqkFVOX = mediaItem.f7360zyhKqkFVOX;
            this.f7368DjtfZs = mediaItem.f7363oBRSAaY;
            this.f7372qkFVOXoB = mediaItem.f7357RSAaYb.m7531zyhKqkFVOX();
            this.f7377zyhKq = mediaItem.f7359puWeUzyhK;
            LocalConfiguration localConfiguration = mediaItem.f7356EcrQTnpuWeUzy;
            if (localConfiguration != null) {
                this.f7379qkFVOXoBRSAaY = localConfiguration.f7460jtfZsNJMlC;
                this.f7373ixm = localConfiguration.f7453EcrQTnpuWeUzy;
                this.f7367EcrQTnpuWeUzy = localConfiguration.f7459zyhKqkFVOX;
                this.f7378jtfZsNJMlC = localConfiguration.f7462oBRSAaY;
                this.f7374puWeUzyhK = localConfiguration.f7461qkFVOXoBRSAaY;
                this.f7370fZsNJMl = localConfiguration.f7456lCixm;
                DrmConfiguration drmConfiguration = localConfiguration.f7457ixm;
                if (drmConfiguration != null) {
                    builder = drmConfiguration.m7520EcrQTnpuWeUzy();
                } else {
                    builder = new DrmConfiguration.Builder();
                }
                this.f7380oBRSAaY = builder;
                this.f7371lCixm = localConfiguration.f7454RSAaYb;
                this.f7376YbLdHgwGPDjtfZsN = localConfiguration.f7455fZsNJMl;
            }
        }
    }

    public static class ClippingConfiguration {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f7389EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final long f7390RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f7391ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f7392zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final boolean f7393jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final boolean f7394qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final boolean f7395oBRSAaY;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static final ClippingConfiguration f7386puWeUzyhK = new Builder().m7517jtfZsNJMlC();

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static final String f7383lCixm = Util.m8424oBRSAaYbLdHgwGPD(0);

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static final String f7382fZsNJMl = Util.m8424oBRSAaYbLdHgwGPD(1);

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static final String f7387YbLdHgwGPDjtfZsN = Util.m8424oBRSAaYbLdHgwGPD(2);

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static final String f7381DjtfZs = Util.m8424oBRSAaYbLdHgwGPD(3);

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static final String f7385qkFVOXoB = Util.m8424oBRSAaYbLdHgwGPD(4);

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static final String f7388zyhKq = Util.m8424oBRSAaYbLdHgwGPD(5);

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public static final String f7384RSAaYbLdHgwGP = Util.m8424oBRSAaYbLdHgwGPD(6);

        public static final class Builder {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public long f7396EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public boolean f7397RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public boolean f7398ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public long f7399zyhKqkFVOX;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public boolean f7400oBRSAaY;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public ClippingConfiguration m7517jtfZsNJMlC() {
                return new ClippingConfiguration(this);
            }

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public ClippingProperties m7518qkFVOXoBRSAaY() {
                return new ClippingProperties(this);
            }

            public Builder() {
                this.f7396EcrQTnpuWeUzy = Long.MIN_VALUE;
            }

            public Builder(ClippingConfiguration clippingConfiguration) {
                this.f7399zyhKqkFVOX = clippingConfiguration.f7389EcrQTnpuWeUzy;
                this.f7396EcrQTnpuWeUzy = clippingConfiguration.f7390RSAaYb;
                this.f7398ixm = clippingConfiguration.f7395oBRSAaY;
                this.f7397RSAaYb = clippingConfiguration.f7393jtfZsNJMlC;
                this.f7400oBRSAaY = clippingConfiguration.f7394qkFVOXoBRSAaY;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ClippingConfiguration)) {
                return false;
            }
            ClippingConfiguration clippingConfiguration = (ClippingConfiguration) obj;
            return this.f7389EcrQTnpuWeUzy == clippingConfiguration.f7389EcrQTnpuWeUzy && this.f7390RSAaYb == clippingConfiguration.f7390RSAaYb && this.f7395oBRSAaY == clippingConfiguration.f7395oBRSAaY && this.f7393jtfZsNJMlC == clippingConfiguration.f7393jtfZsNJMlC && this.f7394qkFVOXoBRSAaY == clippingConfiguration.f7394qkFVOXoBRSAaY;
        }

        public int hashCode() {
            long j = this.f7389EcrQTnpuWeUzy;
            int i = ((int) (j ^ (j >>> 32))) * 31;
            long j2 = this.f7390RSAaYb;
            return ((((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.f7395oBRSAaY ? 1 : 0)) * 31) + (this.f7393jtfZsNJMlC ? 1 : 0)) * 31) + (this.f7394qkFVOXoBRSAaY ? 1 : 0);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Builder m7511zyhKqkFVOX() {
            return new Builder();
        }

        public ClippingConfiguration(Builder builder) {
            this.f7392zyhKqkFVOX = Util.m8357npuWeUzy(builder.f7399zyhKqkFVOX);
            this.f7391ixm = Util.m8357npuWeUzy(builder.f7396EcrQTnpuWeUzy);
            this.f7389EcrQTnpuWeUzy = builder.f7399zyhKqkFVOX;
            this.f7390RSAaYb = builder.f7396EcrQTnpuWeUzy;
            this.f7395oBRSAaY = builder.f7398ixm;
            this.f7393jtfZsNJMlC = builder.f7397RSAaYb;
            this.f7394qkFVOXoBRSAaY = builder.f7400oBRSAaY;
        }
    }

    @Deprecated
    public static final class ClippingProperties extends ClippingConfiguration {

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public static final ClippingProperties f7401EcrQTnpuWeU = new ClippingConfiguration.Builder().m7518qkFVOXoBRSAaY();

        public ClippingProperties(ClippingConfiguration.Builder builder) {
            super(builder);
        }
    }

    public static final class DrmConfiguration {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final UUID f7410EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final AbstractC1985TnpuWeUzyhK f7411RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final TnpuWeUzyhK f7412fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final TnpuWeUzyhK f7413lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Uri f7414ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final boolean f7415puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final UUID f7416zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final byte[] f7417YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final boolean f7418jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final boolean f7419qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final AbstractC1985TnpuWeUzyhK f7420oBRSAaY;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static final String f7402DjtfZs = Util.m8424oBRSAaYbLdHgwGPD(0);

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static final String f7406qkFVOXoB = Util.m8424oBRSAaYbLdHgwGPD(1);

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static final String f7407zyhKq = Util.m8424oBRSAaYbLdHgwGPD(2);

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public static final String f7405RSAaYbLdHgwGP = Util.m8424oBRSAaYbLdHgwGPD(3);

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public static final String f7403EcrQTnpuWeU = Util.m8424oBRSAaYbLdHgwGPD(4);

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public static final String f7409zyhKqkFVOX = Util.m8424oBRSAaYbLdHgwGPD(5);

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public static final String f7408OXoBRSAaYbL = Util.m8424oBRSAaYbLdHgwGPD(6);

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public static final String f7404DjtfZsNJMl = Util.m8424oBRSAaYbLdHgwGPD(7);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DrmConfiguration)) {
                return false;
            }
            DrmConfiguration drmConfiguration = (DrmConfiguration) obj;
            return this.f7416zyhKqkFVOX.equals(drmConfiguration.f7416zyhKqkFVOX) && Util.m8380ixm(this.f7414ixm, drmConfiguration.f7414ixm) && Util.m8380ixm(this.f7420oBRSAaY, drmConfiguration.f7420oBRSAaY) && this.f7418jtfZsNJMlC == drmConfiguration.f7418jtfZsNJMlC && this.f7415puWeUzyhK == drmConfiguration.f7415puWeUzyhK && this.f7419qkFVOXoBRSAaY == drmConfiguration.f7419qkFVOXoBRSAaY && this.f7412fZsNJMl.equals(drmConfiguration.f7412fZsNJMl) && Arrays.equals(this.f7417YbLdHgwGPDjtfZsN, drmConfiguration.f7417YbLdHgwGPDjtfZsN);
        }

        public int hashCode() {
            int iHashCode = this.f7416zyhKqkFVOX.hashCode() * 31;
            Uri uri = this.f7414ixm;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f7420oBRSAaY.hashCode()) * 31) + (this.f7418jtfZsNJMlC ? 1 : 0)) * 31) + (this.f7415puWeUzyhK ? 1 : 0)) * 31) + (this.f7419qkFVOXoBRSAaY ? 1 : 0)) * 31) + this.f7412fZsNJMl.hashCode()) * 31) + Arrays.hashCode(this.f7417YbLdHgwGPDjtfZsN);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m7520EcrQTnpuWeUzy() {
            return new Builder();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public byte[] m7521ixm() {
            byte[] bArr = this.f7417YbLdHgwGPDjtfZsN;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public static final class Builder {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public Uri f7421EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public boolean f7422RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public AbstractC1985TnpuWeUzyhK f7423ixm;

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public byte[] f7424puWeUzyhK;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public UUID f7425zyhKqkFVOX;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public boolean f7426jtfZsNJMlC;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public TnpuWeUzyhK f7427qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public boolean f7428oBRSAaY;

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public DrmConfiguration m7530lCixm() {
                return new DrmConfiguration(this);
            }

            @Deprecated
            private Builder() {
                this.f7423ixm = AbstractC1985TnpuWeUzyhK.m24367fZsNJMl();
                this.f7428oBRSAaY = true;
                this.f7427qkFVOXoBRSAaY = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
            }

            public Builder(DrmConfiguration drmConfiguration) {
                this.f7425zyhKqkFVOX = drmConfiguration.f7416zyhKqkFVOX;
                this.f7421EcrQTnpuWeUzy = drmConfiguration.f7414ixm;
                this.f7423ixm = drmConfiguration.f7420oBRSAaY;
                this.f7422RSAaYb = drmConfiguration.f7418jtfZsNJMlC;
                this.f7428oBRSAaY = drmConfiguration.f7419qkFVOXoBRSAaY;
                this.f7426jtfZsNJMlC = drmConfiguration.f7415puWeUzyhK;
                this.f7427qkFVOXoBRSAaY = drmConfiguration.f7412fZsNJMl;
                this.f7424puWeUzyhK = drmConfiguration.f7417YbLdHgwGPDjtfZsN;
            }
        }

        public DrmConfiguration(Builder builder) {
            Assertions.m8065qkFVOXoBRSAaY((builder.f7426jtfZsNJMlC && builder.f7421EcrQTnpuWeUzy == null) ? false : true);
            UUID uuid = (UUID) Assertions.m8066oBRSAaY(builder.f7425zyhKqkFVOX);
            this.f7416zyhKqkFVOX = uuid;
            this.f7410EcrQTnpuWeUzy = uuid;
            this.f7414ixm = builder.f7421EcrQTnpuWeUzy;
            this.f7411RSAaYb = builder.f7423ixm;
            this.f7420oBRSAaY = builder.f7423ixm;
            this.f7418jtfZsNJMlC = builder.f7422RSAaYb;
            this.f7415puWeUzyhK = builder.f7426jtfZsNJMlC;
            this.f7419qkFVOXoBRSAaY = builder.f7428oBRSAaY;
            this.f7413lCixm = builder.f7427qkFVOXoBRSAaY;
            this.f7412fZsNJMl = builder.f7427qkFVOXoBRSAaY;
            this.f7417YbLdHgwGPDjtfZsN = builder.f7424puWeUzyhK != null ? Arrays.copyOf(builder.f7424puWeUzyhK, builder.f7424puWeUzyhK.length) : null;
        }
    }

    public static final class LiveConfiguration {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f7435EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final float f7436RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long f7437ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f7438zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final float f7439oBRSAaY;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final LiveConfiguration f7433jtfZsNJMlC = new Builder().m7541jtfZsNJMlC();

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static final String f7434qkFVOXoBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(0);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static final String f7431puWeUzyhK = Util.m8424oBRSAaYbLdHgwGPD(1);

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static final String f7430lCixm = Util.m8424oBRSAaYbLdHgwGPD(2);

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static final String f7429fZsNJMl = Util.m8424oBRSAaYbLdHgwGPD(3);

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static final String f7432YbLdHgwGPDjtfZsN = Util.m8424oBRSAaYbLdHgwGPD(4);

        public static final class Builder {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public long f7440EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public float f7441RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public long f7442ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public long f7443zyhKqkFVOX;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public float f7444oBRSAaY;

            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
            public Builder m7537fZsNJMl(float f) {
                this.f7441RSAaYb = f;
                return this;
            }

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public Builder m7538lCixm(long j) {
                this.f7440EcrQTnpuWeUzy = j;
                return this;
            }

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public Builder m7539puWeUzyhK(float f) {
                this.f7444oBRSAaY = f;
                return this;
            }

            /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
            public Builder m7540YbLdHgwGPDjtfZsN(long j) {
                this.f7443zyhKqkFVOX = j;
                return this;
            }

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public LiveConfiguration m7541jtfZsNJMlC() {
                return new LiveConfiguration(this);
            }

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public Builder m7542qkFVOXoBRSAaY(long j) {
                this.f7442ixm = j;
                return this;
            }

            public Builder() {
                this.f7443zyhKqkFVOX = -9223372036854775807L;
                this.f7440EcrQTnpuWeUzy = -9223372036854775807L;
                this.f7442ixm = -9223372036854775807L;
                this.f7441RSAaYb = -3.4028235E38f;
                this.f7444oBRSAaY = -3.4028235E38f;
            }

            public Builder(LiveConfiguration liveConfiguration) {
                this.f7443zyhKqkFVOX = liveConfiguration.f7438zyhKqkFVOX;
                this.f7440EcrQTnpuWeUzy = liveConfiguration.f7435EcrQTnpuWeUzy;
                this.f7442ixm = liveConfiguration.f7437ixm;
                this.f7441RSAaYb = liveConfiguration.f7436RSAaYb;
                this.f7444oBRSAaY = liveConfiguration.f7439oBRSAaY;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveConfiguration)) {
                return false;
            }
            LiveConfiguration liveConfiguration = (LiveConfiguration) obj;
            return this.f7438zyhKqkFVOX == liveConfiguration.f7438zyhKqkFVOX && this.f7435EcrQTnpuWeUzy == liveConfiguration.f7435EcrQTnpuWeUzy && this.f7437ixm == liveConfiguration.f7437ixm && this.f7436RSAaYb == liveConfiguration.f7436RSAaYb && this.f7439oBRSAaY == liveConfiguration.f7439oBRSAaY;
        }

        public int hashCode() {
            long j = this.f7438zyhKqkFVOX;
            long j2 = this.f7435EcrQTnpuWeUzy;
            int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.f7437ixm;
            int i2 = (i + ((int) ((j3 >>> 32) ^ j3))) * 31;
            float f = this.f7436RSAaYb;
            int iFloatToIntBits = (i2 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
            float f2 = this.f7439oBRSAaY;
            return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Builder m7531zyhKqkFVOX() {
            return new Builder();
        }

        public LiveConfiguration(Builder builder) {
            this(builder.f7443zyhKqkFVOX, builder.f7440EcrQTnpuWeUzy, builder.f7442ixm, builder.f7441RSAaYb, builder.f7444oBRSAaY);
        }

        public LiveConfiguration(long j, long j2, long j3, float f, float f2) {
            this.f7438zyhKqkFVOX = j;
            this.f7435EcrQTnpuWeUzy = j2;
            this.f7437ixm = j3;
            this.f7436RSAaYb = f;
            this.f7439oBRSAaY = f2;
        }
    }

    public static final class LocalConfiguration {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String f7453EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final AdsConfiguration f7454RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final long f7455fZsNJMl;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final Object f7456lCixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final DrmConfiguration f7457ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final List f7458puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Uri f7459zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final String f7460jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final TnpuWeUzyhK f7461qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final List f7462oBRSAaY;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static final String f7449YbLdHgwGPDjtfZsN = Util.m8424oBRSAaYbLdHgwGPD(0);

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static final String f7445DjtfZs = Util.m8424oBRSAaYbLdHgwGPD(1);

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static final String f7448qkFVOXoB = Util.m8424oBRSAaYbLdHgwGPD(2);

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static final String f7450zyhKq = Util.m8424oBRSAaYbLdHgwGPD(3);

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public static final String f7447RSAaYbLdHgwGP = Util.m8424oBRSAaYbLdHgwGPD(4);

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public static final String f7446EcrQTnpuWeU = Util.m8424oBRSAaYbLdHgwGPD(5);

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public static final String f7452zyhKqkFVOX = Util.m8424oBRSAaYbLdHgwGPD(6);

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public static final String f7451OXoBRSAaYbL = Util.m8424oBRSAaYbLdHgwGPD(7);

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LocalConfiguration)) {
                return false;
            }
            LocalConfiguration localConfiguration = (LocalConfiguration) obj;
            return this.f7459zyhKqkFVOX.equals(localConfiguration.f7459zyhKqkFVOX) && Util.m8380ixm(this.f7453EcrQTnpuWeUzy, localConfiguration.f7453EcrQTnpuWeUzy) && Util.m8380ixm(this.f7457ixm, localConfiguration.f7457ixm) && Util.m8380ixm(this.f7454RSAaYb, localConfiguration.f7454RSAaYb) && this.f7462oBRSAaY.equals(localConfiguration.f7462oBRSAaY) && Util.m8380ixm(this.f7460jtfZsNJMlC, localConfiguration.f7460jtfZsNJMlC) && this.f7461qkFVOXoBRSAaY.equals(localConfiguration.f7461qkFVOXoBRSAaY) && Util.m8380ixm(this.f7456lCixm, localConfiguration.f7456lCixm) && Util.m8380ixm(Long.valueOf(this.f7455fZsNJMl), Long.valueOf(localConfiguration.f7455fZsNJMl));
        }

        public int hashCode() {
            int iHashCode = this.f7459zyhKqkFVOX.hashCode() * 31;
            String str = this.f7453EcrQTnpuWeUzy;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            DrmConfiguration drmConfiguration = this.f7457ixm;
            int iHashCode3 = (iHashCode2 + (drmConfiguration == null ? 0 : drmConfiguration.hashCode())) * 31;
            AdsConfiguration adsConfiguration = this.f7454RSAaYb;
            int iHashCode4 = (((iHashCode3 + (adsConfiguration == null ? 0 : adsConfiguration.hashCode())) * 31) + this.f7462oBRSAaY.hashCode()) * 31;
            String str2 = this.f7460jtfZsNJMlC;
            int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f7461qkFVOXoBRSAaY.hashCode()) * 31;
            Object obj = this.f7456lCixm;
            return (int) ((((long) (iHashCode5 + (obj != null ? obj.hashCode() : 0))) * 31) + this.f7455fZsNJMl);
        }

        public LocalConfiguration(Uri uri, String str, DrmConfiguration drmConfiguration, AdsConfiguration adsConfiguration, List list, String str2, TnpuWeUzyhK tnpuWeUzyhK, Object obj, long j) {
            this.f7459zyhKqkFVOX = uri;
            this.f7453EcrQTnpuWeUzy = MimeTypes.m7649RSAaYbLdHgwGP(str);
            this.f7457ixm = drmConfiguration;
            this.f7454RSAaYb = adsConfiguration;
            this.f7462oBRSAaY = list;
            this.f7460jtfZsNJMlC = str2;
            this.f7461qkFVOXoBRSAaY = tnpuWeUzyhK;
            TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvoxM22160EcrQTnpuWeU = TnpuWeUzyhK.m22160EcrQTnpuWeU();
            for (int i = 0; i < tnpuWeUzyhK.size(); i++) {
                zyhkqkfvoxM22160EcrQTnpuWeU.mo22182zyhKqkFVOX(((SubtitleConfiguration) tnpuWeUzyhK.get(i)).m7547zyhKqkFVOX().m7556lCixm());
            }
            this.f7458puWeUzyhK = zyhkqkfvoxM22160EcrQTnpuWeU.m22183YbLdHgwGPDjtfZsN();
            this.f7456lCixm = obj;
            this.f7455fZsNJMl = j;
        }
    }

    public static final class RequestMetadata {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String f7467EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Bundle f7468ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Uri f7469zyhKqkFVOX;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final RequestMetadata f7463RSAaYb = new Builder().m7546RSAaYb();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final String f7466oBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(0);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final String f7464jtfZsNJMlC = Util.m8424oBRSAaYbLdHgwGPD(1);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static final String f7465qkFVOXoBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(2);

        public static final class Builder {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public String f7470EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public Bundle f7471ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Uri f7472zyhKqkFVOX;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public RequestMetadata m7546RSAaYb() {
                return new RequestMetadata(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RequestMetadata)) {
                return false;
            }
            RequestMetadata requestMetadata = (RequestMetadata) obj;
            if (Util.m8380ixm(this.f7469zyhKqkFVOX, requestMetadata.f7469zyhKqkFVOX) && Util.m8380ixm(this.f7467EcrQTnpuWeUzy, requestMetadata.f7467EcrQTnpuWeUzy)) {
                if ((this.f7468ixm == null) == (requestMetadata.f7468ixm == null)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            Uri uri = this.f7469zyhKqkFVOX;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f7467EcrQTnpuWeUzy;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.f7468ixm != null ? 1 : 0);
        }

        public RequestMetadata(Builder builder) {
            this.f7469zyhKqkFVOX = builder.f7472zyhKqkFVOX;
            this.f7467EcrQTnpuWeUzy = builder.f7470EcrQTnpuWeUzy;
            this.f7468ixm = builder.f7471ixm;
        }
    }

    @Deprecated
    public static final class Subtitle extends SubtitleConfiguration {
        public Subtitle(SubtitleConfiguration.Builder builder) {
            super(builder);
        }
    }

    public static class SubtitleConfiguration {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String f7480EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f7481RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final String f7482ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Uri f7483zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final String f7484jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final String f7485qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f7486oBRSAaY;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static final String f7477puWeUzyhK = Util.m8424oBRSAaYbLdHgwGPD(0);

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public static final String f7475lCixm = Util.m8424oBRSAaYbLdHgwGPD(1);

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public static final String f7474fZsNJMl = Util.m8424oBRSAaYbLdHgwGPD(2);

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static final String f7478YbLdHgwGPDjtfZsN = Util.m8424oBRSAaYbLdHgwGPD(3);

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static final String f7473DjtfZs = Util.m8424oBRSAaYbLdHgwGPD(4);

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static final String f7476qkFVOXoB = Util.m8424oBRSAaYbLdHgwGPD(5);

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static final String f7479zyhKq = Util.m8424oBRSAaYbLdHgwGPD(6);

        public static final class Builder {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public String f7487EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public int f7488RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public String f7489ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Uri f7490zyhKqkFVOX;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public String f7491jtfZsNJMlC;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public String f7492qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public int f7493oBRSAaY;

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public final Subtitle m7556lCixm() {
                return new Subtitle(this);
            }

            public Builder(SubtitleConfiguration subtitleConfiguration) {
                this.f7490zyhKqkFVOX = subtitleConfiguration.f7483zyhKqkFVOX;
                this.f7487EcrQTnpuWeUzy = subtitleConfiguration.f7480EcrQTnpuWeUzy;
                this.f7489ixm = subtitleConfiguration.f7482ixm;
                this.f7488RSAaYb = subtitleConfiguration.f7481RSAaYb;
                this.f7493oBRSAaY = subtitleConfiguration.f7486oBRSAaY;
                this.f7491jtfZsNJMlC = subtitleConfiguration.f7484jtfZsNJMlC;
                this.f7492qkFVOXoBRSAaY = subtitleConfiguration.f7485qkFVOXoBRSAaY;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SubtitleConfiguration)) {
                return false;
            }
            SubtitleConfiguration subtitleConfiguration = (SubtitleConfiguration) obj;
            return this.f7483zyhKqkFVOX.equals(subtitleConfiguration.f7483zyhKqkFVOX) && Util.m8380ixm(this.f7480EcrQTnpuWeUzy, subtitleConfiguration.f7480EcrQTnpuWeUzy) && Util.m8380ixm(this.f7482ixm, subtitleConfiguration.f7482ixm) && this.f7481RSAaYb == subtitleConfiguration.f7481RSAaYb && this.f7486oBRSAaY == subtitleConfiguration.f7486oBRSAaY && Util.m8380ixm(this.f7484jtfZsNJMlC, subtitleConfiguration.f7484jtfZsNJMlC) && Util.m8380ixm(this.f7485qkFVOXoBRSAaY, subtitleConfiguration.f7485qkFVOXoBRSAaY);
        }

        public int hashCode() {
            int iHashCode = this.f7483zyhKqkFVOX.hashCode() * 31;
            String str = this.f7480EcrQTnpuWeUzy;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f7482ixm;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f7481RSAaYb) * 31) + this.f7486oBRSAaY) * 31;
            String str3 = this.f7484jtfZsNJMlC;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.f7485qkFVOXoBRSAaY;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Builder m7547zyhKqkFVOX() {
            return new Builder();
        }

        public SubtitleConfiguration(Builder builder) {
            this.f7483zyhKqkFVOX = builder.f7490zyhKqkFVOX;
            this.f7480EcrQTnpuWeUzy = builder.f7487EcrQTnpuWeUzy;
            this.f7482ixm = builder.f7489ixm;
            this.f7481RSAaYb = builder.f7488RSAaYb;
            this.f7486oBRSAaY = builder.f7493oBRSAaY;
            this.f7484jtfZsNJMlC = builder.f7491jtfZsNJMlC;
            this.f7485qkFVOXoBRSAaY = builder.f7492qkFVOXoBRSAaY;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static MediaItem m7498EcrQTnpuWeUzy(String str) {
        return new Builder().m7507YbLdHgwGPDjtfZsN(str).m7506zyhKqkFVOX();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaItem)) {
            return false;
        }
        MediaItem mediaItem = (MediaItem) obj;
        return Util.m8380ixm(this.f7360zyhKqkFVOX, mediaItem.f7360zyhKqkFVOX) && this.f7361jtfZsNJMlC.equals(mediaItem.f7361jtfZsNJMlC) && Util.m8380ixm(this.f7356EcrQTnpuWeUzy, mediaItem.f7356EcrQTnpuWeUzy) && Util.m8380ixm(this.f7357RSAaYb, mediaItem.f7357RSAaYb) && Util.m8380ixm(this.f7363oBRSAaY, mediaItem.f7363oBRSAaY) && Util.m8380ixm(this.f7359puWeUzyhK, mediaItem.f7359puWeUzyhK);
    }

    public int hashCode() {
        int iHashCode = this.f7360zyhKqkFVOX.hashCode() * 31;
        LocalConfiguration localConfiguration = this.f7356EcrQTnpuWeUzy;
        return ((((((((iHashCode + (localConfiguration != null ? localConfiguration.hashCode() : 0)) * 31) + this.f7357RSAaYb.hashCode()) * 31) + this.f7361jtfZsNJMlC.hashCode()) * 31) + this.f7363oBRSAaY.hashCode()) * 31) + this.f7359puWeUzyhK.hashCode();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Builder m7499zyhKqkFVOX() {
        return new Builder();
    }

    public MediaItem(String str, ClippingProperties clippingProperties, LocalConfiguration localConfiguration, LiveConfiguration liveConfiguration, MediaMetadata mediaMetadata, RequestMetadata requestMetadata) {
        this.f7360zyhKqkFVOX = str;
        this.f7356EcrQTnpuWeUzy = localConfiguration;
        this.f7358ixm = localConfiguration;
        this.f7357RSAaYb = liveConfiguration;
        this.f7363oBRSAaY = mediaMetadata;
        this.f7361jtfZsNJMlC = clippingProperties;
        this.f7362qkFVOXoBRSAaY = clippingProperties;
        this.f7359puWeUzyhK = requestMetadata;
    }
}
