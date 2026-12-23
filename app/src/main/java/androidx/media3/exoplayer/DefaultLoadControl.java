package androidx.media3.exoplayer;

import androidx.media3.common.Timeline;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.upstream.Allocator;
import androidx.media3.exoplayer.upstream.DefaultAllocator;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class DefaultLoadControl implements LoadControl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f8764EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f8765RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final HashMap f8766fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean f8767lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f8768ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final long f8769puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DefaultAllocator f8770zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long f8771YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f8772jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f8773qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f8774oBRSAaY;

    public static final class Builder {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f8779zyhKqkFVOX = 50000;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f8775EcrQTnpuWeUzy = 50000;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f8777ixm = 2500;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f8776RSAaYb = Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f8782oBRSAaY = -1;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f8780jtfZsNJMlC = false;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f8781qkFVOXoBRSAaY = 0;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f8778puWeUzyhK = false;
    }

    public static class PlayerLoadingState {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f8783EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f8784zyhKqkFVOX;

        private PlayerLoadingState() {
        }
    }

    public DefaultLoadControl() {
        this(new DefaultAllocator(true, 65536), 50000, 50000, 2500, Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE, -1, false, 0, false);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static void m8914fZsNJMl(int i, int i2, String str, String str2) {
        Assertions.m8057EcrQTnpuWeUzy(i >= i2, str + " cannot be less than " + str2);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m8915qkFVOXoB(int i) {
        switch (i) {
            case -2:
                return 0;
            case -1:
            default:
                throw new IllegalArgumentException();
            case 0:
                return 144310272;
            case 1:
                return 13107200;
            case 2:
                return 131072000;
            case 3:
            case 4:
            case 5:
            case 6:
                return 131072;
        }
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo8916EcrQTnpuWeUzy(PlayerId playerId) {
        m8926zyhKq(playerId);
        if (this.f8766fZsNJMl.isEmpty()) {
            this.f8771YbLdHgwGPDjtfZsN = -1L;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int m8917DjtfZs() {
        Iterator it = this.f8766fZsNJMl.values().iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((PlayerLoadingState) it.next()).f8783EcrQTnpuWeUzy;
        }
        return i;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public void mo8918RSAaYb(PlayerId playerId) {
        m8926zyhKq(playerId);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m8919EcrQTnpuWeU() {
        if (this.f8766fZsNJMl.isEmpty()) {
            this.f8770zyhKqkFVOX.m11568qkFVOXoBRSAaY();
        } else {
            this.f8770zyhKqkFVOX.m11566puWeUzyhK(m8917DjtfZs());
        }
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Allocator mo8920lCixm() {
        return this.f8770zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m8921RSAaYbLdHgwGP(PlayerId playerId) {
        PlayerLoadingState playerLoadingState = (PlayerLoadingState) Assertions.m8066oBRSAaY((PlayerLoadingState) this.f8766fZsNJMl.get(playerId));
        int i = this.f8772jtfZsNJMlC;
        if (i == -1) {
            i = 13107200;
        }
        playerLoadingState.f8783EcrQTnpuWeUzy = i;
        playerLoadingState.f8784zyhKqkFVOX = false;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean mo8922ixm(LoadControl.Parameters parameters) {
        PlayerLoadingState playerLoadingState = (PlayerLoadingState) Assertions.m8066oBRSAaY((PlayerLoadingState) this.f8766fZsNJMl.get(parameters.f9020zyhKqkFVOX));
        boolean z = true;
        boolean z2 = this.f8770zyhKqkFVOX.m11567jtfZsNJMlC() >= m8917DjtfZs();
        long jMin = this.f8764EcrQTnpuWeUzy;
        float f = parameters.f9021jtfZsNJMlC;
        if (f > 1.0f) {
            jMin = Math.min(Util.m8372Cixm(jMin, f), this.f8768ixm);
        }
        long jMax = Math.max(jMin, 500000L);
        long j = parameters.f9023oBRSAaY;
        if (j < jMax) {
            if (!this.f8773qkFVOXoBRSAaY && z2) {
                z = false;
            }
            playerLoadingState.f8784zyhKqkFVOX = z;
            if (!z && j < 500000) {
                Log.m8166puWeUzyhK("DefaultLoadControl", "Target buffer size reached with less than 500ms of buffered media data.");
            }
        } else if (j >= this.f8768ixm || z2) {
            playerLoadingState.f8784zyhKqkFVOX = false;
        }
        return playerLoadingState.f8784zyhKqkFVOX;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long mo8923puWeUzyhK(PlayerId playerId) {
        return this.f8769puWeUzyhK;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean mo8924zyhKqkFVOX(LoadControl.Parameters parameters) {
        long jM8317RSAaYbLdHg = Util.m8317RSAaYbLdHg(parameters.f9023oBRSAaY, parameters.f9021jtfZsNJMlC);
        long jMin = parameters.f9019puWeUzyhK ? this.f8774oBRSAaY : this.f8765RSAaYb;
        long j = parameters.f9017lCixm;
        if (j != -9223372036854775807L) {
            jMin = Math.min(j / 2, jMin);
        }
        if (jMin <= 0 || jM8317RSAaYbLdHg >= jMin) {
            return true;
        }
        return !this.f8773qkFVOXoBRSAaY && this.f8770zyhKqkFVOX.m11567jtfZsNJMlC() >= m8917DjtfZs();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int m8925YbLdHgwGPDjtfZsN(Renderer[] rendererArr, ExoTrackSelection[] exoTrackSelectionArr) {
        int iM8915qkFVOXoB = 0;
        for (int i = 0; i < rendererArr.length; i++) {
            if (exoTrackSelectionArr[i] != null) {
                iM8915qkFVOXoB += m8915qkFVOXoB(rendererArr[i].mo8861lCixm());
            }
        }
        return Math.max(13107200, iM8915qkFVOXoB);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m8926zyhKq(PlayerId playerId) {
        if (this.f8766fZsNJMl.remove(playerId) != null) {
            m8919EcrQTnpuWeU();
        }
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void mo8927jtfZsNJMlC(PlayerId playerId) {
        long id = Thread.currentThread().getId();
        long j = this.f8771YbLdHgwGPDjtfZsN;
        Assertions.m8062puWeUzyhK(j == -1 || j == id, "Players that share the same LoadControl must share the same playback thread. See ExoPlayer.Builder.setPlaybackLooper(Looper).");
        this.f8771YbLdHgwGPDjtfZsN = id;
        if (!this.f8766fZsNJMl.containsKey(playerId)) {
            this.f8766fZsNJMl.put(playerId, new PlayerLoadingState());
        }
        m8921RSAaYbLdHgwGP(playerId);
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean mo8928qkFVOXoBRSAaY(PlayerId playerId) {
        return this.f8767lCixm;
    }

    @Override // androidx.media3.exoplayer.LoadControl
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void mo8929oBRSAaY(PlayerId playerId, Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, Renderer[] rendererArr, TrackGroupArray trackGroupArray, ExoTrackSelection[] exoTrackSelectionArr) {
        PlayerLoadingState playerLoadingState = (PlayerLoadingState) Assertions.m8066oBRSAaY((PlayerLoadingState) this.f8766fZsNJMl.get(playerId));
        int iM8925YbLdHgwGPDjtfZsN = this.f8772jtfZsNJMlC;
        if (iM8925YbLdHgwGPDjtfZsN == -1) {
            iM8925YbLdHgwGPDjtfZsN = m8925YbLdHgwGPDjtfZsN(rendererArr, exoTrackSelectionArr);
        }
        playerLoadingState.f8783EcrQTnpuWeUzy = iM8925YbLdHgwGPDjtfZsN;
        m8919EcrQTnpuWeU();
    }

    public DefaultLoadControl(DefaultAllocator defaultAllocator, int i, int i2, int i3, int i4, int i5, boolean z, int i6, boolean z2) {
        m8914fZsNJMl(i3, 0, "bufferForPlaybackMs", "0");
        m8914fZsNJMl(i4, 0, "bufferForPlaybackAfterRebufferMs", "0");
        m8914fZsNJMl(i, i3, "minBufferMs", "bufferForPlaybackMs");
        m8914fZsNJMl(i, i4, "minBufferMs", "bufferForPlaybackAfterRebufferMs");
        m8914fZsNJMl(i2, i, "maxBufferMs", "minBufferMs");
        m8914fZsNJMl(i6, 0, "backBufferDurationMs", "0");
        this.f8770zyhKqkFVOX = defaultAllocator;
        this.f8764EcrQTnpuWeUzy = Util.m8364zyhKq(i);
        this.f8768ixm = Util.m8364zyhKq(i2);
        this.f8765RSAaYb = Util.m8364zyhKq(i3);
        this.f8774oBRSAaY = Util.m8364zyhKq(i4);
        this.f8772jtfZsNJMlC = i5;
        this.f8773qkFVOXoBRSAaY = z;
        this.f8769puWeUzyhK = Util.m8364zyhKq(i6);
        this.f8767lCixm = z2;
        this.f8766fZsNJMl = new HashMap();
        this.f8771YbLdHgwGPDjtfZsN = -1L;
    }
}
