package androidx.media3.exoplayer;

import android.os.SystemClock;
import androidx.media3.common.MediaItem;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.V3;

/* JADX INFO: loaded from: classes.dex */
public final class DefaultLivePlaybackSpeedControl implements LivePlaybackSpeedControl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final float f8738EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public long f8739DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float f8740RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f8741fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public float f8742EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f8743lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public long f8744DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public float f8745RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f8746qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f8747ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f8748puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float f8749zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f8750YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public float f8751zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f8752jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final float f8753qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public long f8754OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public long f8755zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f8756oBRSAaY;

    public static final class Builder {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public float f8760zyhKqkFVOX = 0.97f;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f8757EcrQTnpuWeUzy = 1.03f;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long f8759ixm = 1000;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f8758RSAaYb = 1.0E-7f;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public long f8763oBRSAaY = Util.m8364zyhKq(20);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public long f8761jtfZsNJMlC = Util.m8364zyhKq(500);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public float f8762qkFVOXoBRSAaY = 0.999f;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public DefaultLivePlaybackSpeedControl m8913zyhKqkFVOX() {
            return new DefaultLivePlaybackSpeedControl(this.f8760zyhKqkFVOX, this.f8757EcrQTnpuWeUzy, this.f8759ixm, this.f8758RSAaYb, this.f8763oBRSAaY, this.f8761jtfZsNJMlC, this.f8762qkFVOXoBRSAaY);
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static long m8904puWeUzyhK(long j, long j2, float f) {
        return (long) ((j * f) + ((1.0f - f) * j2));
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float mo8905EcrQTnpuWeUzy(long j, long j2) {
        if (this.f8748puWeUzyhK == -9223372036854775807L) {
            return 1.0f;
        }
        m8907lCixm(j, j2);
        if (this.f8755zyhKqkFVOX != -9223372036854775807L && SystemClock.elapsedRealtime() - this.f8755zyhKqkFVOX < this.f8747ixm) {
            return this.f8742EcrQTnpuWeU;
        }
        this.f8755zyhKqkFVOX = SystemClock.elapsedRealtime();
        m8910jtfZsNJMlC(j);
        long j3 = j - this.f8746qkFVOXoB;
        if (Math.abs(j3) < this.f8756oBRSAaY) {
            this.f8742EcrQTnpuWeU = 1.0f;
        } else {
            this.f8742EcrQTnpuWeU = Util.m8371RSAaYbLdHgwGP((this.f8740RSAaYb * j3) + 1.0f, this.f8745RSAaYbLdHgwGP, this.f8751zyhKq);
        }
        return this.f8742EcrQTnpuWeU;
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo8906RSAaYb() {
        long j = this.f8746qkFVOXoB;
        if (j == -9223372036854775807L) {
            return;
        }
        long j2 = j + this.f8752jtfZsNJMlC;
        this.f8746qkFVOXoB = j2;
        long j3 = this.f8739DjtfZs;
        if (j3 != -9223372036854775807L && j2 > j3) {
            this.f8746qkFVOXoB = j3;
        }
        this.f8755zyhKqkFVOX = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m8907lCixm(long j, long j2) {
        long j3 = j - j2;
        long j4 = this.f8754OXoBRSAaYbL;
        if (j4 == -9223372036854775807L) {
            this.f8754OXoBRSAaYbL = j3;
            this.f8744DjtfZsNJMl = 0L;
        } else {
            long jMax = Math.max(j3, m8904puWeUzyhK(j4, j3, this.f8753qkFVOXoBRSAaY));
            this.f8754OXoBRSAaYbL = jMax;
            this.f8744DjtfZsNJMl = m8904puWeUzyhK(this.f8744DjtfZsNJMl, Math.abs(j3 - jMax), this.f8753qkFVOXoBRSAaY);
        }
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long mo8908ixm() {
        return this.f8746qkFVOXoB;
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo8909zyhKqkFVOX(MediaItem.LiveConfiguration liveConfiguration) {
        this.f8748puWeUzyhK = Util.m8364zyhKq(liveConfiguration.f7438zyhKqkFVOX);
        this.f8750YbLdHgwGPDjtfZsN = Util.m8364zyhKq(liveConfiguration.f7435EcrQTnpuWeUzy);
        this.f8739DjtfZs = Util.m8364zyhKq(liveConfiguration.f7437ixm);
        float f = liveConfiguration.f7436RSAaYb;
        if (f == -3.4028235E38f) {
            f = this.f8749zyhKqkFVOX;
        }
        this.f8745RSAaYbLdHgwGP = f;
        float f2 = liveConfiguration.f7439oBRSAaY;
        if (f2 == -3.4028235E38f) {
            f2 = this.f8738EcrQTnpuWeUzy;
        }
        this.f8751zyhKq = f2;
        if (f == 1.0f && f2 == 1.0f) {
            this.f8748puWeUzyhK = -9223372036854775807L;
        }
        m8911qkFVOXoBRSAaY();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m8910jtfZsNJMlC(long j) {
        long j2 = this.f8754OXoBRSAaYbL + (this.f8744DjtfZsNJMl * 3);
        if (this.f8746qkFVOXoB > j2) {
            float fM8364zyhKq = Util.m8364zyhKq(this.f8747ixm);
            this.f8746qkFVOXoB = V3.m19171ixm(j2, this.f8741fZsNJMl, this.f8746qkFVOXoB - (((long) ((this.f8742EcrQTnpuWeU - 1.0f) * fM8364zyhKq)) + ((long) ((this.f8751zyhKq - 1.0f) * fM8364zyhKq))));
            return;
        }
        long jM8414zyhKqkFVOX = Util.m8414zyhKqkFVOX(j - ((long) (Math.max(0.0f, this.f8742EcrQTnpuWeU - 1.0f) / this.f8740RSAaYb)), this.f8746qkFVOXoB, j2);
        this.f8746qkFVOXoB = jM8414zyhKqkFVOX;
        long j3 = this.f8739DjtfZs;
        if (j3 == -9223372036854775807L || jM8414zyhKqkFVOX <= j3) {
            return;
        }
        this.f8746qkFVOXoB = j3;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m8911qkFVOXoBRSAaY() {
        long j;
        long j2 = this.f8748puWeUzyhK;
        if (j2 != -9223372036854775807L) {
            j = this.f8743lCixm;
            if (j == -9223372036854775807L) {
                long j3 = this.f8750YbLdHgwGPDjtfZsN;
                if (j3 != -9223372036854775807L && j2 < j3) {
                    j2 = j3;
                }
                j = this.f8739DjtfZs;
                if (j == -9223372036854775807L || j2 <= j) {
                    j = j2;
                }
            }
        } else {
            j = -9223372036854775807L;
        }
        if (this.f8741fZsNJMl == j) {
            return;
        }
        this.f8741fZsNJMl = j;
        this.f8746qkFVOXoB = j;
        this.f8754OXoBRSAaYbL = -9223372036854775807L;
        this.f8744DjtfZsNJMl = -9223372036854775807L;
        this.f8755zyhKqkFVOX = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.LivePlaybackSpeedControl
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo8912oBRSAaY(long j) {
        this.f8743lCixm = j;
        m8911qkFVOXoBRSAaY();
    }

    public DefaultLivePlaybackSpeedControl(float f, float f2, long j, float f3, long j2, long j3, float f4) {
        this.f8749zyhKqkFVOX = f;
        this.f8738EcrQTnpuWeUzy = f2;
        this.f8747ixm = j;
        this.f8740RSAaYb = f3;
        this.f8756oBRSAaY = j2;
        this.f8752jtfZsNJMlC = j3;
        this.f8753qkFVOXoBRSAaY = f4;
        this.f8748puWeUzyhK = -9223372036854775807L;
        this.f8743lCixm = -9223372036854775807L;
        this.f8750YbLdHgwGPDjtfZsN = -9223372036854775807L;
        this.f8739DjtfZs = -9223372036854775807L;
        this.f8745RSAaYbLdHgwGP = f;
        this.f8751zyhKq = f2;
        this.f8742EcrQTnpuWeU = 1.0f;
        this.f8755zyhKqkFVOX = -9223372036854775807L;
        this.f8741fZsNJMl = -9223372036854775807L;
        this.f8746qkFVOXoB = -9223372036854775807L;
        this.f8754OXoBRSAaYbL = -9223372036854775807L;
        this.f8744DjtfZsNJMl = -9223372036854775807L;
    }
}
