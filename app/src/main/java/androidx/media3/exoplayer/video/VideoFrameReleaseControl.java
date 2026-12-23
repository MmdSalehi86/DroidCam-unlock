package androidx.media3.exoplayer.video;

import android.content.Context;
import android.view.Surface;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes.dex */
public final class VideoFrameReleaseControl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final VideoFrameReleaseHelper f11465EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f11467RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f11468fZsNJMl;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f11470ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final FrameTimingEvaluator f11472zyhKqkFVOX;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f11475qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f11476oBRSAaY = 0;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f11474jtfZsNJMlC = -9223372036854775807L;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f11471puWeUzyhK = -9223372036854775807L;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f11469lCixm = -9223372036854775807L;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public float f11473YbLdHgwGPDjtfZsN = 1.0f;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Clock f11466DjtfZs = Clock.f8126zyhKqkFVOX;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FrameReleaseAction {
    }

    public static class FrameReleaseInfo {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f11478zyhKqkFVOX = -9223372036854775807L;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public long f11477EcrQTnpuWeUzy = -9223372036854775807L;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m11900puWeUzyhK() {
            this.f11478zyhKqkFVOX = -9223372036854775807L;
            this.f11477EcrQTnpuWeUzy = -9223372036854775807L;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public long m11901jtfZsNJMlC() {
            return this.f11478zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public long m11902qkFVOXoBRSAaY() {
            return this.f11477EcrQTnpuWeUzy;
        }
    }

    public interface FrameTimingEvaluator {
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        boolean mo11832fZsNJMl(long j, long j2, long j3, boolean z, boolean z2);

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
        boolean mo11850xm(long j, long j2, boolean z);

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
        boolean mo11855jtfZsNJMlC(long j, long j2);
    }

    public VideoFrameReleaseControl(Context context, FrameTimingEvaluator frameTimingEvaluator, long j) {
        this.f11472zyhKqkFVOX = frameTimingEvaluator;
        this.f11470ixm = j;
        this.f11465EcrQTnpuWeUzy = new VideoFrameReleaseHelper(context);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long m11876EcrQTnpuWeUzy(long j, long j2, long j3) {
        long j4 = (long) ((j3 - j) / ((double) this.f11473YbLdHgwGPDjtfZsN));
        return this.f11467RSAaYb ? j4 - (Util.m8364zyhKq(this.f11466DjtfZs.mo8075EcrQTnpuWeUzy()) - j2) : j4;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m11877DjtfZs() {
        this.f11467RSAaYb = false;
        this.f11469lCixm = -9223372036854775807L;
        this.f11465EcrQTnpuWeUzy.m11907DjtfZs();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m11878RSAaYb(boolean z) {
        if (z && this.f11476oBRSAaY == 3) {
            this.f11469lCixm = -9223372036854775807L;
            return true;
        }
        if (this.f11469lCixm == -9223372036854775807L) {
            return false;
        }
        if (this.f11466DjtfZs.mo8075EcrQTnpuWeUzy() < this.f11469lCixm) {
            return true;
        }
        this.f11469lCixm = -9223372036854775807L;
        return false;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m11879fZsNJMl() {
        m11890jtfZsNJMlC(2);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public void m11880EcrQTnpuWeU(float f) {
        this.f11465EcrQTnpuWeUzy.m11918qkFVOXoBRSAaY(f);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean m11881lCixm() {
        boolean z = this.f11476oBRSAaY != 3;
        this.f11476oBRSAaY = 3;
        this.f11475qkFVOXoBRSAaY = Util.m8364zyhKq(this.f11466DjtfZs.mo8075EcrQTnpuWeUzy());
        return z;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m11882DjtfZsNJMl(long j, long j2, long j3) {
        if (this.f11469lCixm != -9223372036854775807L && !this.f11468fZsNJMl) {
            return false;
        }
        int i = this.f11476oBRSAaY;
        if (i == 0) {
            return this.f11467RSAaYb;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return j >= j3;
        }
        if (i == 3) {
            return this.f11467RSAaYb && this.f11472zyhKqkFVOX.mo11855jtfZsNJMlC(j2, Util.m8364zyhKq(this.f11466DjtfZs.mo8075EcrQTnpuWeUzy()) - this.f11475qkFVOXoBRSAaY);
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m11883RSAaYbLdHgwGP(Clock clock) {
        this.f11466DjtfZs = clock;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m11884qkFVOXoB() {
        this.f11465EcrQTnpuWeUzy.m11909fZsNJMl();
        this.f11471puWeUzyhK = -9223372036854775807L;
        this.f11474jtfZsNJMlC = -9223372036854775807L;
        m11890jtfZsNJMlC(1);
        this.f11469lCixm = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m11885ixm(long j, long j2, long j3, long j4, boolean z, FrameReleaseInfo frameReleaseInfo) {
        frameReleaseInfo.m11900puWeUzyhK();
        if (this.f11474jtfZsNJMlC == -9223372036854775807L) {
            this.f11474jtfZsNJMlC = j2;
        }
        if (this.f11471puWeUzyhK != j) {
            this.f11465EcrQTnpuWeUzy.m11914puWeUzyhK(j);
            this.f11471puWeUzyhK = j;
        }
        frameReleaseInfo.f11478zyhKqkFVOX = m11876EcrQTnpuWeUzy(j2, j3, j);
        if (m11882DjtfZsNJMl(j2, frameReleaseInfo.f11478zyhKqkFVOX, j4)) {
            return 0;
        }
        if (!this.f11467RSAaYb || j2 == this.f11474jtfZsNJMlC) {
            return 5;
        }
        long jNanoTime = this.f11466DjtfZs.nanoTime();
        frameReleaseInfo.f11477EcrQTnpuWeUzy = this.f11465EcrQTnpuWeUzy.m11906EcrQTnpuWeUzy((frameReleaseInfo.f11478zyhKqkFVOX * 1000) + jNanoTime);
        frameReleaseInfo.f11478zyhKqkFVOX = (frameReleaseInfo.f11477EcrQTnpuWeUzy - jNanoTime) / 1000;
        boolean z2 = (this.f11469lCixm == -9223372036854775807L || this.f11468fZsNJMl) ? false : true;
        if (this.f11472zyhKqkFVOX.mo11832fZsNJMl(frameReleaseInfo.f11478zyhKqkFVOX, j2, j3, z, z2)) {
            return 4;
        }
        if (this.f11472zyhKqkFVOX.mo11850xm(frameReleaseInfo.f11478zyhKqkFVOX, j3, z)) {
            return z2 ? 3 : 2;
        }
        return frameReleaseInfo.f11478zyhKqkFVOX > 50000 ? 5 : 1;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m11886puWeUzyhK(boolean z) {
        this.f11476oBRSAaY = z ? 1 : 0;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m11887zyhKqkFVOX() {
        if (this.f11476oBRSAaY == 0) {
            this.f11476oBRSAaY = 1;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m11888YbLdHgwGPDjtfZsN() {
        this.f11467RSAaYb = true;
        this.f11475qkFVOXoBRSAaY = Util.m8364zyhKq(this.f11466DjtfZs.mo8075EcrQTnpuWeUzy());
        this.f11465EcrQTnpuWeUzy.m11915YbLdHgwGPDjtfZsN();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m11889zyhKq(int i) {
        this.f11465EcrQTnpuWeUzy.m11912RSAaYbLdHgwGP(i);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m11890jtfZsNJMlC(int i) {
        this.f11476oBRSAaY = Math.min(this.f11476oBRSAaY, i);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m11891qkFVOXoBRSAaY() {
        m11890jtfZsNJMlC(0);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m11892OXoBRSAaYbL(float f) {
        if (f == this.f11473YbLdHgwGPDjtfZsN) {
            return;
        }
        this.f11473YbLdHgwGPDjtfZsN = f;
        this.f11465EcrQTnpuWeUzy.m11911lCixm(f);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public void m11893zyhKqkFVOX(Surface surface) {
        this.f11465EcrQTnpuWeUzy.m11913qkFVOXoB(surface);
        m11890jtfZsNJMlC(1);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m11894oBRSAaY(boolean z) {
        this.f11468fZsNJMl = z;
        this.f11469lCixm = this.f11470ixm > 0 ? this.f11466DjtfZs.mo8075EcrQTnpuWeUzy() + this.f11470ixm : -9223372036854775807L;
    }
}
