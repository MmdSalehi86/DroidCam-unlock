package androidx.media3.common;

import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.Player;
import androidx.media3.common.SimpleBasePlayer;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1434xj;
import com.dev47apps.obsdroidcam.InterfaceC0494cl;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.Yi;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class SimpleBasePlayer extends BasePlayer {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ListenerSet f7655EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final HandlerWrapper f7656RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Looper f7657ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f7658puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Timeline.Period f7659jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public State f7660qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final HashSet f7661oBRSAaY;

    public static final class MediaItemData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Tracks f7662EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final long f7663DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final MediaMetadata f7664RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final boolean f7665fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final TnpuWeUzyhK f7666EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final long f7667lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final boolean f7668RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final long f7669qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final MediaItem f7670ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final long f7671puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Object f7672zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final boolean f7673YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final long f7674zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final MediaItem.LiveConfiguration f7675jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final long f7676qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final MediaMetadata f7677OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final long[] f7678zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Object f7679oBRSAaY;

        public static final class Builder {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaItemData)) {
                return false;
            }
            MediaItemData mediaItemData = (MediaItemData) obj;
            return this.f7672zyhKqkFVOX.equals(mediaItemData.f7672zyhKqkFVOX) && this.f7662EcrQTnpuWeUzy.equals(mediaItemData.f7662EcrQTnpuWeUzy) && this.f7670ixm.equals(mediaItemData.f7670ixm) && Util.m8380ixm(this.f7664RSAaYb, mediaItemData.f7664RSAaYb) && Util.m8380ixm(this.f7679oBRSAaY, mediaItemData.f7679oBRSAaY) && Util.m8380ixm(this.f7675jtfZsNJMlC, mediaItemData.f7675jtfZsNJMlC) && this.f7676qkFVOXoBRSAaY == mediaItemData.f7676qkFVOXoBRSAaY && this.f7671puWeUzyhK == mediaItemData.f7671puWeUzyhK && this.f7667lCixm == mediaItemData.f7667lCixm && this.f7665fZsNJMl == mediaItemData.f7665fZsNJMl && this.f7673YbLdHgwGPDjtfZsN == mediaItemData.f7673YbLdHgwGPDjtfZsN && this.f7663DjtfZs == mediaItemData.f7663DjtfZs && this.f7669qkFVOXoB == mediaItemData.f7669qkFVOXoB && this.f7674zyhKq == mediaItemData.f7674zyhKq && this.f7668RSAaYbLdHgwGP == mediaItemData.f7668RSAaYbLdHgwGP && this.f7666EcrQTnpuWeU.equals(mediaItemData.f7666EcrQTnpuWeU);
        }

        public int hashCode() {
            int iHashCode = (((((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f7672zyhKqkFVOX.hashCode()) * 31) + this.f7662EcrQTnpuWeUzy.hashCode()) * 31) + this.f7670ixm.hashCode()) * 31;
            MediaMetadata mediaMetadata = this.f7664RSAaYb;
            int iHashCode2 = (iHashCode + (mediaMetadata == null ? 0 : mediaMetadata.hashCode())) * 31;
            Object obj = this.f7679oBRSAaY;
            int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
            MediaItem.LiveConfiguration liveConfiguration = this.f7675jtfZsNJMlC;
            int iHashCode4 = (iHashCode3 + (liveConfiguration != null ? liveConfiguration.hashCode() : 0)) * 31;
            long j = this.f7676qkFVOXoBRSAaY;
            int i = (iHashCode4 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f7671puWeUzyhK;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.f7667lCixm;
            int i3 = (((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f7665fZsNJMl ? 1 : 0)) * 31) + (this.f7673YbLdHgwGPDjtfZsN ? 1 : 0)) * 31;
            long j4 = this.f7663DjtfZs;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f7669qkFVOXoB;
            int i5 = (i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
            long j6 = this.f7674zyhKq;
            return ((((i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.f7668RSAaYbLdHgwGP ? 1 : 0)) * 31) + this.f7666EcrQTnpuWeU.hashCode();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final Object m7768jtfZsNJMlC(int i) {
            if (this.f7666EcrQTnpuWeU.isEmpty()) {
                return this.f7672zyhKqkFVOX;
            }
            return Pair.create(this.f7672zyhKqkFVOX, ((PeriodData) this.f7666EcrQTnpuWeU.get(i)).f7683zyhKqkFVOX);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final Timeline.Window m7769qkFVOXoBRSAaY(int i, Timeline.Window window) {
            int size;
            boolean z;
            if (this.f7666EcrQTnpuWeU.isEmpty()) {
                size = 1;
                z = true;
            } else {
                size = this.f7666EcrQTnpuWeU.size();
                z = true;
            }
            window.m7875qkFVOXoBRSAaY(this.f7672zyhKqkFVOX, this.f7670ixm, this.f7679oBRSAaY, this.f7676qkFVOXoBRSAaY, this.f7671puWeUzyhK, this.f7667lCixm, this.f7665fZsNJMl, this.f7673YbLdHgwGPDjtfZsN, this.f7675jtfZsNJMlC, this.f7663DjtfZs, this.f7669qkFVOXoB, i, (i + size) - 1, this.f7674zyhKq);
            window.f7832YbLdHgwGPDjtfZsN = this.f7668RSAaYbLdHgwGP;
            return window;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final Timeline.Period m7770oBRSAaY(int i, int i2, Timeline.Period period) {
            if (this.f7666EcrQTnpuWeU.isEmpty()) {
                Object obj = this.f7672zyhKqkFVOX;
                period.m7865xm(obj, obj, i, this.f7674zyhKq + this.f7669qkFVOXoB, 0L, AdPlaybackState.f7111qkFVOXoBRSAaY, this.f7668RSAaYbLdHgwGP);
                return period;
            }
            PeriodData periodData = (PeriodData) this.f7666EcrQTnpuWeU.get(i2);
            Object obj2 = periodData.f7683zyhKqkFVOX;
            period.m7865xm(obj2, Pair.create(this.f7672zyhKqkFVOX, obj2), i, periodData.f7680EcrQTnpuWeUzy, this.f7678zyhKqkFVOX[i2], periodData.f7682ixm, periodData.f7681RSAaYb);
            return period;
        }
    }

    public static final class PeriodData {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final long f7680EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final boolean f7681RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final AdPlaybackState f7682ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Object f7683zyhKqkFVOX;

        public static final class Builder {
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PeriodData)) {
                return false;
            }
            PeriodData periodData = (PeriodData) obj;
            return this.f7683zyhKqkFVOX.equals(periodData.f7683zyhKqkFVOX) && this.f7680EcrQTnpuWeUzy == periodData.f7680EcrQTnpuWeUzy && this.f7682ixm.equals(periodData.f7682ixm) && this.f7681RSAaYb == periodData.f7681RSAaYb;
        }

        public int hashCode() {
            int iHashCode = (Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f7683zyhKqkFVOX.hashCode()) * 31;
            long j = this.f7680EcrQTnpuWeUzy;
            return ((((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + this.f7682ixm.hashCode()) * 31) + (this.f7681RSAaYb ? 1 : 0);
        }
    }

    public static final class PlaceholderUid {
        private PlaceholderUid() {
        }
    }

    public static final class PlaylistTimeline extends Timeline {

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final HashMap f7684puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int[] f7685jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int[] f7686qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final TnpuWeUzyhK f7687oBRSAaY;

        public PlaylistTimeline(TnpuWeUzyhK tnpuWeUzyhK) {
            int size = tnpuWeUzyhK.size();
            this.f7687oBRSAaY = tnpuWeUzyhK;
            this.f7685jtfZsNJMlC = new int[size];
            int iM7771DjtfZsNJMl = 0;
            for (int i = 0; i < size; i++) {
                MediaItemData mediaItemData = (MediaItemData) tnpuWeUzyhK.get(i);
                this.f7685jtfZsNJMlC[i] = iM7771DjtfZsNJMl;
                iM7771DjtfZsNJMl += m7771DjtfZsNJMl(mediaItemData);
            }
            this.f7686qkFVOXoBRSAaY = new int[iM7771DjtfZsNJMl];
            this.f7684puWeUzyhK = new HashMap();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                MediaItemData mediaItemData2 = (MediaItemData) tnpuWeUzyhK.get(i3);
                for (int i4 = 0; i4 < m7771DjtfZsNJMl(mediaItemData2); i4++) {
                    this.f7684puWeUzyhK.put(mediaItemData2.m7768jtfZsNJMlC(i4), Integer.valueOf(i2));
                    this.f7686qkFVOXoBRSAaY[i2] = i3;
                    i2++;
                }
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public static int m7771DjtfZsNJMl(MediaItemData mediaItemData) {
            if (mediaItemData.f7666EcrQTnpuWeU.isEmpty()) {
                return 1;
            }
            return mediaItemData.f7666EcrQTnpuWeU.size();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int mo7772EcrQTnpuWeUzy(Object obj) {
            Integer num = (Integer) this.f7684puWeUzyhK.get(obj);
            if (num == null) {
                return -1;
            }
            return num.intValue();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int mo7773DjtfZs(int i, int i2, boolean z) {
            return super.mo7773DjtfZs(i, i2, z);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int mo7774EcrQTnpuWeU() {
            return this.f7687oBRSAaY.size();
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int mo7775lCixm() {
            return this.f7686qkFVOXoBRSAaY.length;
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public Timeline.Window mo7776RSAaYbLdHgwGP(int i, Timeline.Window window, long j) {
            return ((MediaItemData) this.f7687oBRSAaY.get(i)).m7769qkFVOXoBRSAaY(this.f7685jtfZsNJMlC[i], window);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public Object mo7777qkFVOXoB(int i) {
            int i2 = this.f7686qkFVOXoBRSAaY[i];
            return ((MediaItemData) this.f7687oBRSAaY.get(i2)).m7768jtfZsNJMlC(i - this.f7685jtfZsNJMlC[i2]);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int mo7778ixm(boolean z) {
            return super.mo7778ixm(z);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Timeline.Period mo7779puWeUzyhK(Object obj, Timeline.Period period) {
            return mo7781qkFVOXoBRSAaY(((Integer) Assertions.m8066oBRSAaY((Integer) this.f7684puWeUzyhK.get(obj))).intValue(), period, true);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int mo7780zyhKqkFVOX(boolean z) {
            return super.mo7780zyhKqkFVOX(z);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Timeline.Period mo7781qkFVOXoBRSAaY(int i, Timeline.Period period, boolean z) {
            int i2 = this.f7686qkFVOXoBRSAaY[i];
            return ((MediaItemData) this.f7687oBRSAaY.get(i2)).m7770oBRSAaY(i2, i - this.f7685jtfZsNJMlC[i2], period);
        }

        @Override // androidx.media3.common.Timeline
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int mo7782oBRSAaY(int i, int i2, boolean z) {
            return super.mo7782oBRSAaY(i, i2, z);
        }
    }

    public interface PositionSupplier {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final PositionSupplier f7688zyhKqkFVOX = AbstractC1434xj.m21889zyhKqkFVOX(0);

        long get();
    }

    public static final class State {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f7689EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final long f7690DjtfZs;

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public final PositionSupplier f7691lCixm;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f7692RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final long f7693fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final float f7694EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final boolean f7695lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final PositionSupplier f7696EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final MediaMetadata f7697VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final int f7698RSAaY;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public final boolean f7699XoBRSAaYbLdHgw;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public final PositionSupplier f7700zyhKqkFVO;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public final boolean f7701lCixm;

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public final int f7702eUzyhK;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public final PositionSupplier f7703ZsNJMlCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public final boolean f7704sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final DeviceInfo f7705DjtfZsNJMl;

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public final long f7706OXoBRSAa;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final AudioAttributes f7707RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final PlaybackParameters f7708qkFVOXoB;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final PositionSupplier f7709Cixm;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final int f7710ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f7711ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final Timeline f7712EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final boolean f7713puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Player.Commands f7714zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final long f7715YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final int f7716LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final TrackSelectionParameters f7717zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public final Metadata f7718AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final PlaybackException f7719jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public final Size f7720xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final int f7721qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final CueGroup f7722OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final VideoSize f7723zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int f7724oBRSAaY;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final int f7725jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final TnpuWeUzyhK f7726hKqkFVOX;

        public static final class Builder {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public boolean f7727EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
            public long f7728DjtfZs;

            /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
            public PositionSupplier f7729lCixm;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public int f7730RSAaYb;

            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
            public long f7731fZsNJMl;

            /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
            public float f7732EcrQTnpuWeU;

            /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
            public long f7733OXoBRS;

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public boolean f7734lCixm;

            /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
            public PositionSupplier f7735EcrQTnpuWeU;

            /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
            public MediaMetadata f7736VOXoBRSAa;

            /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
            public int f7737RSAaY;

            /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
            public PositionSupplier f7738XoBRSAaYbLdHgw;

            /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
            public Long f7739zyhKqkFVO;

            /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
            public boolean f7740lCixm;

            /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
            public PositionSupplier f7741eUzyhK;

            /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
            public Long f7742ZsNJMlCixm;

            /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
            public boolean f7743sNJMlCixm;

            /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
            public DeviceInfo f7744DjtfZsNJMl;

            /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
            public boolean f7745OXoBRSAa;

            /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
            public AudioAttributes f7746RSAaYbLdHgwGP;

            /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
            public PlaybackParameters f7747qkFVOXoB;

            /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
            public PositionSupplier f7748Cixm;

            /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
            public int f7749ixm;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public int f7750ixm;

            /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
            public Timeline f7751EcrQTnpuWeUz;

            /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
            public int f7752YbLdHgw;

            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
            public boolean f7753puWeUzyhK;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public Player.Commands f7754zyhKqkFVOX;

            /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
            public long f7755YbLdHgwGPDjtfZsN;

            /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
            public int f7756LdHgwGPDjtfZsNJM;

            /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
            public TrackSelectionParameters f7757zyhKq;

            /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
            public Metadata f7758AaYbLdHgwGPDjtfZ;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public PlaybackException f7759jtfZsNJMlC;

            /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
            public Size f7760xm;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public int f7761qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
            public CueGroup f7762OXoBRSAaYbL;

            /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
            public VideoSize f7763zyhKqkFVOX;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public int f7764oBRSAaY;

            /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
            public int f7765jtfZsNJMlC;

            /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
            public TnpuWeUzyhK f7766hKqkFVOX;

            /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
            public Builder m7824vIEcrQTnpuWeU(PositionSupplier positionSupplier) {
                this.f7741eUzyhK = positionSupplier;
                return this;
            }

            /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
            public Builder m7825(float f) {
                Assertions.m8063zyhKqkFVOX(f >= 0.0f && f <= 1.0f);
                this.f7732EcrQTnpuWeU = f;
                return this;
            }

            /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
            public State m7826xb13f1487() {
                return new State(this);
            }

            /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
            public Builder m7827zyhKq(long j) {
                this.f7739zyhKqkFVO = Long.valueOf(j);
                return this;
            }

            /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
            public Builder m7828LdHgwGPDjtfZ(int i) {
                this.f7730RSAaYb = i;
                return this;
            }

            /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
            public Builder m7829x6428a58a(boolean z) {
                this.f7734lCixm = z;
                return this;
            }

            /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
            public Builder m7830YbLdHgwGPDjtfZsN(int i, int i2) {
                Assertions.m8063zyhKqkFVOX((i == -1) == (i2 == -1));
                this.f7756LdHgwGPDjtfZsNJM = i;
                this.f7765jtfZsNJMlC = i2;
                return this;
            }

            /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
            public Builder m7831sNJMlCixm(PositionSupplier positionSupplier) {
                this.f7748Cixm = positionSupplier;
                return this;
            }

            /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
            public Builder m7832YbLdHgwG(Size size) {
                this.f7760xm = size;
                return this;
            }

            /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
            public Builder m7833ixm(boolean z) {
                this.f7743sNJMlCixm = z;
                return this;
            }

            /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
            public Builder m7834VOXoBRSAaYb() {
                this.f7745OXoBRSAa = false;
                return this;
            }

            /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
            public Builder m7835Cixm(int i) {
                this.f7737RSAaY = i;
                return this;
            }

            /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
            public Builder m7836Cixm(boolean z, int i) {
                this.f7727EcrQTnpuWeUzy = z;
                this.f7750ixm = i;
                return this;
            }

            /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
            public Builder m7837tfZsNJMlCixm(List list) {
                HashSet hashSet = new HashSet();
                for (int i = 0; i < list.size(); i++) {
                    Assertions.m8057EcrQTnpuWeUzy(hashSet.add(((MediaItemData) list.get(i)).f7672zyhKqkFVOX), "Duplicate MediaItemData UID in playlist");
                }
                this.f7766hKqkFVOX = TnpuWeUzyhK.m22163DjtfZsNJMl(list);
                this.f7751EcrQTnpuWeUz = new PlaylistTimeline(this.f7766hKqkFVOX);
                return this;
            }

            public Builder() {
                this.f7754zyhKqkFVOX = Player.Commands.f7628EcrQTnpuWeUzy;
                this.f7727EcrQTnpuWeUzy = false;
                this.f7750ixm = 1;
                this.f7730RSAaYb = 1;
                this.f7764oBRSAaY = 0;
                this.f7759jtfZsNJMlC = null;
                this.f7761qkFVOXoBRSAaY = 0;
                this.f7753puWeUzyhK = false;
                this.f7734lCixm = false;
                this.f7731fZsNJMl = 5000L;
                this.f7755YbLdHgwGPDjtfZsN = 15000L;
                this.f7728DjtfZs = 3000L;
                this.f7747qkFVOXoB = PlaybackParameters.f7622RSAaYb;
                this.f7757zyhKq = TrackSelectionParameters.f7873LdHgwGPDjtfZsNJM;
                this.f7746RSAaYbLdHgwGP = AudioAttributes.f7141qkFVOXoBRSAaY;
                this.f7732EcrQTnpuWeU = 1.0f;
                this.f7763zyhKqkFVOX = VideoSize.f7964oBRSAaY;
                this.f7762OXoBRSAaYbL = CueGroup.f8103ixm;
                this.f7744DjtfZsNJMl = DeviceInfo.f7190oBRSAaY;
                this.f7749ixm = 0;
                this.f7740lCixm = false;
                this.f7760xm = Size.f8214ixm;
                this.f7743sNJMlCixm = false;
                this.f7758AaYbLdHgwGPDjtfZ = new Metadata(-9223372036854775807L, new Metadata.Entry[0]);
                this.f7766hKqkFVOX = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
                this.f7751EcrQTnpuWeUz = Timeline.f7788zyhKqkFVOX;
                this.f7736VOXoBRSAa = MediaMetadata.f7508XoBRSAaYbLdHgw;
                this.f7737RSAaY = -1;
                this.f7756LdHgwGPDjtfZsNJM = -1;
                this.f7765jtfZsNJMlC = -1;
                this.f7739zyhKqkFVO = null;
                this.f7729lCixm = AbstractC1434xj.m21889zyhKqkFVOX(-9223372036854775807L);
                this.f7742ZsNJMlCixm = null;
                PositionSupplier positionSupplier = PositionSupplier.f7688zyhKqkFVOX;
                this.f7735EcrQTnpuWeU = positionSupplier;
                this.f7748Cixm = AbstractC1434xj.m21889zyhKqkFVOX(-9223372036854775807L);
                this.f7738XoBRSAaYbLdHgw = positionSupplier;
                this.f7741eUzyhK = positionSupplier;
                this.f7745OXoBRSAa = false;
                this.f7752YbLdHgw = 5;
                this.f7733OXoBRS = 0L;
            }

            public Builder(State state) {
                this.f7754zyhKqkFVOX = state.f7714zyhKqkFVOX;
                this.f7727EcrQTnpuWeUzy = state.f7689EcrQTnpuWeUzy;
                this.f7750ixm = state.f7711ixm;
                this.f7730RSAaYb = state.f7692RSAaYb;
                this.f7764oBRSAaY = state.f7724oBRSAaY;
                this.f7759jtfZsNJMlC = state.f7719jtfZsNJMlC;
                this.f7761qkFVOXoBRSAaY = state.f7721qkFVOXoBRSAaY;
                this.f7753puWeUzyhK = state.f7713puWeUzyhK;
                this.f7734lCixm = state.f7695lCixm;
                this.f7731fZsNJMl = state.f7693fZsNJMl;
                this.f7755YbLdHgwGPDjtfZsN = state.f7715YbLdHgwGPDjtfZsN;
                this.f7728DjtfZs = state.f7690DjtfZs;
                this.f7747qkFVOXoB = state.f7708qkFVOXoB;
                this.f7757zyhKq = state.f7717zyhKq;
                this.f7746RSAaYbLdHgwGP = state.f7707RSAaYbLdHgwGP;
                this.f7732EcrQTnpuWeU = state.f7694EcrQTnpuWeU;
                this.f7763zyhKqkFVOX = state.f7723zyhKqkFVOX;
                this.f7762OXoBRSAaYbL = state.f7722OXoBRSAaYbL;
                this.f7744DjtfZsNJMl = state.f7705DjtfZsNJMl;
                this.f7749ixm = state.f7710ixm;
                this.f7740lCixm = state.f7701lCixm;
                this.f7760xm = state.f7720xm;
                this.f7743sNJMlCixm = state.f7704sNJMlCixm;
                this.f7758AaYbLdHgwGPDjtfZ = state.f7718AaYbLdHgwGPDjtfZ;
                this.f7766hKqkFVOX = state.f7726hKqkFVOX;
                this.f7751EcrQTnpuWeUz = state.f7712EcrQTnpuWeUz;
                this.f7736VOXoBRSAa = state.f7697VOXoBRSAa;
                this.f7737RSAaY = state.f7698RSAaY;
                this.f7756LdHgwGPDjtfZsNJM = state.f7716LdHgwGPDjtfZsNJM;
                this.f7765jtfZsNJMlC = state.f7725jtfZsNJMlC;
                this.f7739zyhKqkFVO = null;
                this.f7729lCixm = state.f7700zyhKqkFVO;
                this.f7742ZsNJMlCixm = null;
                this.f7735EcrQTnpuWeU = state.f7691lCixm;
                this.f7748Cixm = state.f7703ZsNJMlCixm;
                this.f7738XoBRSAaYbLdHgw = state.f7696EcrQTnpuWeU;
                this.f7741eUzyhK = state.f7709Cixm;
                this.f7745OXoBRSAa = state.f7699XoBRSAaYbLdHgw;
                this.f7752YbLdHgw = state.f7702eUzyhK;
                this.f7733OXoBRS = state.f7706OXoBRSAa;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof State)) {
                return false;
            }
            State state = (State) obj;
            return this.f7689EcrQTnpuWeUzy == state.f7689EcrQTnpuWeUzy && this.f7711ixm == state.f7711ixm && this.f7714zyhKqkFVOX.equals(state.f7714zyhKqkFVOX) && this.f7692RSAaYb == state.f7692RSAaYb && this.f7724oBRSAaY == state.f7724oBRSAaY && Util.m8380ixm(this.f7719jtfZsNJMlC, state.f7719jtfZsNJMlC) && this.f7721qkFVOXoBRSAaY == state.f7721qkFVOXoBRSAaY && this.f7713puWeUzyhK == state.f7713puWeUzyhK && this.f7695lCixm == state.f7695lCixm && this.f7693fZsNJMl == state.f7693fZsNJMl && this.f7715YbLdHgwGPDjtfZsN == state.f7715YbLdHgwGPDjtfZsN && this.f7690DjtfZs == state.f7690DjtfZs && this.f7708qkFVOXoB.equals(state.f7708qkFVOXoB) && this.f7717zyhKq.equals(state.f7717zyhKq) && this.f7707RSAaYbLdHgwGP.equals(state.f7707RSAaYbLdHgwGP) && this.f7694EcrQTnpuWeU == state.f7694EcrQTnpuWeU && this.f7723zyhKqkFVOX.equals(state.f7723zyhKqkFVOX) && this.f7722OXoBRSAaYbL.equals(state.f7722OXoBRSAaYbL) && this.f7705DjtfZsNJMl.equals(state.f7705DjtfZsNJMl) && this.f7710ixm == state.f7710ixm && this.f7701lCixm == state.f7701lCixm && this.f7720xm.equals(state.f7720xm) && this.f7704sNJMlCixm == state.f7704sNJMlCixm && this.f7718AaYbLdHgwGPDjtfZ.equals(state.f7718AaYbLdHgwGPDjtfZ) && this.f7726hKqkFVOX.equals(state.f7726hKqkFVOX) && this.f7697VOXoBRSAa.equals(state.f7697VOXoBRSAa) && this.f7698RSAaY == state.f7698RSAaY && this.f7716LdHgwGPDjtfZsNJM == state.f7716LdHgwGPDjtfZsNJM && this.f7725jtfZsNJMlC == state.f7725jtfZsNJMlC && this.f7700zyhKqkFVO.equals(state.f7700zyhKqkFVO) && this.f7691lCixm.equals(state.f7691lCixm) && this.f7703ZsNJMlCixm.equals(state.f7703ZsNJMlCixm) && this.f7696EcrQTnpuWeU.equals(state.f7696EcrQTnpuWeU) && this.f7709Cixm.equals(state.f7709Cixm) && this.f7699XoBRSAaYbLdHgw == state.f7699XoBRSAaYbLdHgw && this.f7702eUzyhK == state.f7702eUzyhK && this.f7706OXoBRSAa == state.f7706OXoBRSAa;
        }

        public int hashCode() {
            int iHashCode = (((((((((Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE + this.f7714zyhKqkFVOX.hashCode()) * 31) + (this.f7689EcrQTnpuWeUzy ? 1 : 0)) * 31) + this.f7711ixm) * 31) + this.f7692RSAaYb) * 31) + this.f7724oBRSAaY) * 31;
            PlaybackException playbackException = this.f7719jtfZsNJMlC;
            int iHashCode2 = (((((((iHashCode + (playbackException == null ? 0 : playbackException.hashCode())) * 31) + this.f7721qkFVOXoBRSAaY) * 31) + (this.f7713puWeUzyhK ? 1 : 0)) * 31) + (this.f7695lCixm ? 1 : 0)) * 31;
            long j = this.f7693fZsNJMl;
            int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.f7715YbLdHgwGPDjtfZsN;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.f7690DjtfZs;
            int iHashCode3 = (((((((((((((((((((((((((((((((((((((((((((((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f7708qkFVOXoB.hashCode()) * 31) + this.f7717zyhKq.hashCode()) * 31) + this.f7707RSAaYbLdHgwGP.hashCode()) * 31) + Float.floatToRawIntBits(this.f7694EcrQTnpuWeU)) * 31) + this.f7723zyhKqkFVOX.hashCode()) * 31) + this.f7722OXoBRSAaYbL.hashCode()) * 31) + this.f7705DjtfZsNJMl.hashCode()) * 31) + this.f7710ixm) * 31) + (this.f7701lCixm ? 1 : 0)) * 31) + this.f7720xm.hashCode()) * 31) + (this.f7704sNJMlCixm ? 1 : 0)) * 31) + this.f7718AaYbLdHgwGPDjtfZ.hashCode()) * 31) + this.f7726hKqkFVOX.hashCode()) * 31) + this.f7697VOXoBRSAa.hashCode()) * 31) + this.f7698RSAaY) * 31) + this.f7716LdHgwGPDjtfZsNJM) * 31) + this.f7725jtfZsNJMlC) * 31) + this.f7700zyhKqkFVO.hashCode()) * 31) + this.f7691lCixm.hashCode()) * 31) + this.f7703ZsNJMlCixm.hashCode()) * 31) + this.f7696EcrQTnpuWeU.hashCode()) * 31) + this.f7709Cixm.hashCode()) * 31) + (this.f7699XoBRSAaYbLdHgw ? 1 : 0)) * 31) + this.f7702eUzyhK) * 31;
            long j4 = this.f7706OXoBRSAa;
            return iHashCode3 + ((int) (j4 ^ (j4 >>> 32)));
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Builder m7783zyhKqkFVOX() {
            return new Builder();
        }

        public State(Builder builder) {
            int i;
            if (builder.f7751EcrQTnpuWeUz.m7847zyhKqkFVOX()) {
                Assertions.m8057EcrQTnpuWeUzy(builder.f7730RSAaYb == 1 || builder.f7730RSAaYb == 4, "Empty playlist only allowed in STATE_IDLE or STATE_ENDED");
                Assertions.m8057EcrQTnpuWeUzy(builder.f7756LdHgwGPDjtfZsNJM == -1 && builder.f7765jtfZsNJMlC == -1, "Ads not allowed if playlist is empty");
            } else {
                int i2 = builder.f7737RSAaY;
                if (i2 == -1) {
                    i = 0;
                } else {
                    Assertions.m8057EcrQTnpuWeUzy(builder.f7737RSAaY < builder.f7751EcrQTnpuWeUz.mo7774EcrQTnpuWeU(), "currentMediaItemIndex must be less than playlist.size()");
                    i = i2;
                }
                if (builder.f7756LdHgwGPDjtfZsNJM != -1) {
                    Timeline.Period period = new Timeline.Period();
                    builder.f7751EcrQTnpuWeUz.m7845jtfZsNJMlC(SimpleBasePlayer.m7717RSAaYbLdHgwGPDjt(builder.f7751EcrQTnpuWeUz, i, builder.f7739zyhKqkFVO != null ? builder.f7739zyhKqkFVO.longValue() : builder.f7729lCixm.get(), new Timeline.Window(), period), period);
                    Assertions.m8057EcrQTnpuWeUzy(builder.f7756LdHgwGPDjtfZsNJM < period.m7851RSAaYb(), "PeriodData has less ad groups than adGroupIndex");
                    int iM7849EcrQTnpuWeUzy = period.m7849EcrQTnpuWeUzy(builder.f7756LdHgwGPDjtfZsNJM);
                    if (iM7849EcrQTnpuWeUzy != -1) {
                        Assertions.m8057EcrQTnpuWeUzy(builder.f7765jtfZsNJMlC < iM7849EcrQTnpuWeUzy, "Ad group has less ads than adIndexInGroupIndex");
                    }
                }
            }
            if (builder.f7759jtfZsNJMlC != null) {
                Assertions.m8057EcrQTnpuWeUzy(builder.f7730RSAaYb == 1, "Player error only allowed in STATE_IDLE");
            }
            if (builder.f7730RSAaYb == 1 || builder.f7730RSAaYb == 4) {
                Assertions.m8057EcrQTnpuWeUzy(!builder.f7734lCixm, "isLoading only allowed when not in STATE_IDLE or STATE_ENDED");
            }
            PositionSupplier positionSupplierM21886EcrQTnpuWeUzy = builder.f7739zyhKqkFVO != null ? (builder.f7756LdHgwGPDjtfZsNJM == -1 && builder.f7727EcrQTnpuWeUzy && builder.f7730RSAaYb == 3 && builder.f7764oBRSAaY == 0 && builder.f7739zyhKqkFVO.longValue() != -9223372036854775807L) ? AbstractC1434xj.m21886EcrQTnpuWeUzy(builder.f7739zyhKqkFVO.longValue(), builder.f7747qkFVOXoB.f7627zyhKqkFVOX) : AbstractC1434xj.m21889zyhKqkFVOX(builder.f7739zyhKqkFVO.longValue()) : builder.f7729lCixm;
            PositionSupplier positionSupplierM21886EcrQTnpuWeUzy2 = builder.f7742ZsNJMlCixm != null ? (builder.f7756LdHgwGPDjtfZsNJM != -1 && builder.f7727EcrQTnpuWeUzy && builder.f7730RSAaYb == 3 && builder.f7764oBRSAaY == 0) ? AbstractC1434xj.m21886EcrQTnpuWeUzy(builder.f7742ZsNJMlCixm.longValue(), 1.0f) : AbstractC1434xj.m21889zyhKqkFVOX(builder.f7742ZsNJMlCixm.longValue()) : builder.f7735EcrQTnpuWeU;
            this.f7714zyhKqkFVOX = builder.f7754zyhKqkFVOX;
            this.f7689EcrQTnpuWeUzy = builder.f7727EcrQTnpuWeUzy;
            this.f7711ixm = builder.f7750ixm;
            this.f7692RSAaYb = builder.f7730RSAaYb;
            this.f7724oBRSAaY = builder.f7764oBRSAaY;
            this.f7719jtfZsNJMlC = builder.f7759jtfZsNJMlC;
            this.f7721qkFVOXoBRSAaY = builder.f7761qkFVOXoBRSAaY;
            this.f7713puWeUzyhK = builder.f7753puWeUzyhK;
            this.f7695lCixm = builder.f7734lCixm;
            this.f7693fZsNJMl = builder.f7731fZsNJMl;
            this.f7715YbLdHgwGPDjtfZsN = builder.f7755YbLdHgwGPDjtfZsN;
            this.f7690DjtfZs = builder.f7728DjtfZs;
            this.f7708qkFVOXoB = builder.f7747qkFVOXoB;
            this.f7717zyhKq = builder.f7757zyhKq;
            this.f7707RSAaYbLdHgwGP = builder.f7746RSAaYbLdHgwGP;
            this.f7694EcrQTnpuWeU = builder.f7732EcrQTnpuWeU;
            this.f7723zyhKqkFVOX = builder.f7763zyhKqkFVOX;
            this.f7722OXoBRSAaYbL = builder.f7762OXoBRSAaYbL;
            this.f7705DjtfZsNJMl = builder.f7744DjtfZsNJMl;
            this.f7710ixm = builder.f7749ixm;
            this.f7701lCixm = builder.f7740lCixm;
            this.f7720xm = builder.f7760xm;
            this.f7704sNJMlCixm = builder.f7743sNJMlCixm;
            this.f7718AaYbLdHgwGPDjtfZ = builder.f7758AaYbLdHgwGPDjtfZ;
            this.f7726hKqkFVOX = builder.f7766hKqkFVOX;
            this.f7712EcrQTnpuWeUz = builder.f7751EcrQTnpuWeUz;
            this.f7697VOXoBRSAa = builder.f7736VOXoBRSAa;
            this.f7698RSAaY = builder.f7737RSAaY;
            this.f7716LdHgwGPDjtfZsNJM = builder.f7756LdHgwGPDjtfZsNJM;
            this.f7725jtfZsNJMlC = builder.f7765jtfZsNJMlC;
            this.f7700zyhKqkFVO = positionSupplierM21886EcrQTnpuWeUzy;
            this.f7691lCixm = positionSupplierM21886EcrQTnpuWeUzy2;
            this.f7703ZsNJMlCixm = builder.f7748Cixm;
            this.f7696EcrQTnpuWeU = builder.f7738XoBRSAaYbLdHgw;
            this.f7709Cixm = builder.f7741eUzyhK;
            this.f7699XoBRSAaYbLdHgw = builder.f7745OXoBRSAa;
            this.f7702eUzyhK = builder.f7752YbLdHgw;
            this.f7706OXoBRSAa = builder.f7733OXoBRS;
        }
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public static int m7693sNJMl(State state, State state2, boolean z, Timeline.Window window, Timeline.Period period) {
        if (state2.f7699XoBRSAaYbLdHgw) {
            return state2.f7702eUzyhK;
        }
        if (z) {
            return 1;
        }
        if (state.f7726hKqkFVOX.isEmpty()) {
            return -1;
        }
        if (state2.f7726hKqkFVOX.isEmpty()) {
            return 4;
        }
        Object objMo7777qkFVOXoB = state.f7712EcrQTnpuWeUz.mo7777qkFVOXoB(m7726EcrQTnpuWeUzy(state, window, period));
        Object objMo7777qkFVOXoB2 = state2.f7712EcrQTnpuWeUz.mo7777qkFVOXoB(m7726EcrQTnpuWeUzy(state2, window, period));
        if ((objMo7777qkFVOXoB instanceof PlaceholderUid) && !(objMo7777qkFVOXoB2 instanceof PlaceholderUid)) {
            return -1;
        }
        if (objMo7777qkFVOXoB2.equals(objMo7777qkFVOXoB) && state.f7716LdHgwGPDjtfZsNJM == state2.f7716LdHgwGPDjtfZsNJM && state.f7725jtfZsNJMlC == state2.f7725jtfZsNJMlC) {
            long jM7703kFVOXoB = m7703kFVOXoB(state, objMo7777qkFVOXoB, period);
            if (Math.abs(jM7703kFVOXoB - m7703kFVOXoB(state2, objMo7777qkFVOXoB2, period)) < 1000) {
                return -1;
            }
            long jM7732 = m7732(state, objMo7777qkFVOXoB, period);
            return (jM7732 == -9223372036854775807L || jM7703kFVOXoB < jM7732) ? 5 : 0;
        }
        if (state2.f7712EcrQTnpuWeUz.mo7772EcrQTnpuWeUzy(objMo7777qkFVOXoB) == -1) {
            return 4;
        }
        long jM7703kFVOXoB2 = m7703kFVOXoB(state, objMo7777qkFVOXoB, period);
        long jM7733 = m7732(state, objMo7777qkFVOXoB, period);
        return (jM7733 == -9223372036854775807L || jM7703kFVOXoB2 < jM7733) ? 3 : 0;
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public static int m7695lCixm(List list, List list2) {
        if (list.size() != list2.size()) {
            return 0;
        }
        int i = 0;
        while (true) {
            if (i >= list.size()) {
                return 1;
            }
            Object obj = ((MediaItemData) list.get(i)).f7672zyhKqkFVOX;
            Object obj2 = ((MediaItemData) list2.get(i)).f7672zyhKqkFVOX;
            boolean z = (obj instanceof PlaceholderUid) && !(obj2 instanceof PlaceholderUid);
            if (!obj.equals(obj2) && !z) {
                return 0;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static /* synthetic */ void m7699x30d4d93a(int i, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(i);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, i);
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public static long m7700lCixm(State state) {
        return m7734sNJMlCixm(state.f7700zyhKqkFVO.get(), state);
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public static long m7703kFVOXoB(State state, Object obj, Timeline.Period period) {
        return state.f7716LdHgwGPDjtfZsNJM != -1 ? state.f7691lCixm.get() : m7700lCixm(state) - state.f7712EcrQTnpuWeUz.mo7779puWeUzyhK(obj, period).m7857RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public static Player.PositionInfo m7708NJMlC(State state, boolean z, Timeline.Window window, Timeline.Period period) {
        MediaItem mediaItem;
        Object obj;
        int i;
        int i2;
        Object obj2;
        long jM7700lCixm;
        long j;
        int iM7741fZsNJMl = m7741fZsNJMl(state);
        if (state.f7712EcrQTnpuWeUz.m7847zyhKqkFVOX()) {
            mediaItem = null;
            obj = null;
            i = -1;
            i2 = -1;
            obj2 = null;
        } else {
            int iM7726EcrQTnpuWeUzy = m7726EcrQTnpuWeUzy(state, window, period);
            Object obj3 = state.f7712EcrQTnpuWeUz.mo7781qkFVOXoBRSAaY(iM7726EcrQTnpuWeUzy, period, true).f7794EcrQTnpuWeUzy;
            Object obj4 = state.f7712EcrQTnpuWeUz.m7844zyhKq(iM7741fZsNJMl, window).f7831zyhKqkFVOX;
            mediaItem = window.f7829ixm;
            i = -1;
            obj2 = obj4;
            obj = obj3;
            i2 = iM7726EcrQTnpuWeUzy;
        }
        if (z) {
            j = state.f7706OXoBRSAa;
            jM7700lCixm = state.f7716LdHgwGPDjtfZsNJM == i ? j : m7700lCixm(state);
        } else {
            long jM7700lCixm2 = m7700lCixm(state);
            jM7700lCixm = jM7700lCixm2;
            j = state.f7716LdHgwGPDjtfZsNJM != i ? state.f7691lCixm.get() : jM7700lCixm2;
        }
        return new Player.PositionInfo(obj2, iM7741fZsNJMl, mediaItem, obj, i2, j, jM7700lCixm, state.f7716LdHgwGPDjtfZsNJM, state.f7725jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public static long m7709tfZsNJ(State state) {
        return m7734sNJMlCixm(state.f7703ZsNJMlCixm.get(), state);
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static /* synthetic */ void m7711SAaYbLdH(SimpleBasePlayer simpleBasePlayer, InterfaceFutureC0647g3 interfaceFutureC0647g3) {
        Util.m8338lCixm(simpleBasePlayer.f7660qkFVOXoBRSAaY);
        simpleBasePlayer.f7661oBRSAaY.remove(interfaceFutureC0647g3);
        if (!simpleBasePlayer.f7661oBRSAaY.isEmpty() || simpleBasePlayer.f7658puWeUzyhK) {
            return;
        }
        simpleBasePlayer.m7763ixm(simpleBasePlayer.m7760DjtfZsNJ(), false, false);
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public static boolean m7712npuWeUzy(State state) {
        return state.f7689EcrQTnpuWeUzy && state.f7692RSAaYb == 3 && state.f7724oBRSAaY == 0;
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public static Tracks m7713TnpuWeUzyhK(State state) {
        return state.f7726hKqkFVOX.isEmpty() ? Tracks.f7947EcrQTnpuWeUzy : ((MediaItemData) state.f7726hKqkFVOX.get(m7741fZsNJMl(state))).f7662EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public static int m7715XoBRSAaYbLdH(State state, State state2, int i, boolean z, Timeline.Window window) {
        Timeline timeline = state.f7712EcrQTnpuWeUz;
        Timeline timeline2 = state2.f7712EcrQTnpuWeUz;
        if (timeline2.m7847zyhKqkFVOX() && timeline.m7847zyhKqkFVOX()) {
            return -1;
        }
        if (timeline2.m7847zyhKqkFVOX() != timeline.m7847zyhKqkFVOX()) {
            return 3;
        }
        Object obj = state.f7712EcrQTnpuWeUz.m7844zyhKq(m7741fZsNJMl(state), window).f7831zyhKqkFVOX;
        Object obj2 = state2.f7712EcrQTnpuWeUz.m7844zyhKq(m7741fZsNJMl(state2), window).f7831zyhKqkFVOX;
        if ((obj instanceof PlaceholderUid) && !(obj2 instanceof PlaceholderUid)) {
            return -1;
        }
        if (!obj.equals(obj2)) {
            if (i == 0) {
                return 1;
            }
            return i == 1 ? 2 : 3;
        }
        if (i != 0 || m7700lCixm(state) <= m7700lCixm(state2)) {
            return (i == 1 && z) ? 2 : -1;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public static State m7716zyhKq(State.Builder builder, State state, long j, List list, int i, long j2, boolean z) {
        long jM7734sNJMlCixm = m7734sNJMlCixm(j, state);
        boolean z2 = false;
        if (!list.isEmpty() && (i == -1 || i >= list.size())) {
            j2 = -9223372036854775807L;
            i = 0;
        }
        if (!list.isEmpty() && j2 == -9223372036854775807L) {
            j2 = Util.m8357npuWeUzy(((MediaItemData) list.get(i)).f7663DjtfZs);
        }
        boolean z3 = state.f7726hKqkFVOX.isEmpty() || list.isEmpty();
        if (!z3 && !((MediaItemData) state.f7726hKqkFVOX.get(m7741fZsNJMl(state))).f7672zyhKqkFVOX.equals(((MediaItemData) list.get(i)).f7672zyhKqkFVOX)) {
            z2 = true;
        }
        if (z3 || z2 || j2 < jM7734sNJMlCixm) {
            builder.m7835Cixm(i).m7830YbLdHgwGPDjtfZsN(-1, -1).m7827zyhKq(j2).m7831sNJMlCixm(AbstractC1434xj.m21889zyhKqkFVOX(j2)).m7824vIEcrQTnpuWeU(PositionSupplier.f7688zyhKqkFVOX);
        } else if (j2 == jM7734sNJMlCixm) {
            builder.m7835Cixm(i);
            if (state.f7716LdHgwGPDjtfZsNJM == -1 || !z) {
                builder.m7830YbLdHgwGPDjtfZsN(-1, -1).m7824vIEcrQTnpuWeU(AbstractC1434xj.m21889zyhKqkFVOX(m7709tfZsNJ(state) - jM7734sNJMlCixm));
            } else {
                builder.m7824vIEcrQTnpuWeU(AbstractC1434xj.m21889zyhKqkFVOX(state.f7696EcrQTnpuWeU.get() - state.f7691lCixm.get()));
            }
        } else {
            builder.m7835Cixm(i).m7830YbLdHgwGPDjtfZsN(-1, -1).m7827zyhKq(j2).m7831sNJMlCixm(AbstractC1434xj.m21889zyhKqkFVOX(Math.max(m7709tfZsNJ(state), j2))).m7824vIEcrQTnpuWeU(AbstractC1434xj.m21889zyhKqkFVOX(Math.max(0L, state.f7709Cixm.get() - (j2 - jM7734sNJMlCixm))));
        }
        return builder.m7826xb13f1487();
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public static int m7717RSAaYbLdHgwGPDjt(Timeline timeline, int i, long j, Timeline.Window window, Timeline.Period period) {
        return timeline.mo7772EcrQTnpuWeUzy(timeline.m7842fZsNJMl(window, period, i, Util.m8364zyhKq(j)).first);
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public static MediaMetadata m7721qkFVOXoBRSAaY(State state) {
        return state.f7726hKqkFVOX.isEmpty() ? MediaMetadata.f7508XoBRSAaYbLdHgw : ((MediaItemData) state.f7726hKqkFVOX.get(m7741fZsNJMl(state))).f7677OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public static /* synthetic */ State m7723qkFVOXoB(boolean z, State state, int i, long j) {
        return z ? state : m7742OXoBRSAaYbLdHg(state, state.f7726hKqkFVOX, i, j);
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public static int m7726EcrQTnpuWeUzy(State state, Timeline.Window window, Timeline.Period period) {
        int iM7741fZsNJMl = m7741fZsNJMl(state);
        return state.f7712EcrQTnpuWeUz.m7847zyhKqkFVOX() ? iM7741fZsNJMl : m7717RSAaYbLdHgwGPDjt(state.f7712EcrQTnpuWeUz, iM7741fZsNJMl, m7700lCixm(state), window, period);
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public static int m7727npuWeUzy(List list, Timeline timeline, int i, Timeline.Period period) {
        if (list.isEmpty()) {
            if (i < timeline.mo7774EcrQTnpuWeU()) {
                return i;
            }
            return -1;
        }
        Object objM7768jtfZsNJMlC = ((MediaItemData) list.get(i)).m7768jtfZsNJMlC(0);
        if (timeline.mo7772EcrQTnpuWeUzy(objM7768jtfZsNJMlC) == -1) {
            return -1;
        }
        return timeline.mo7779puWeUzyhK(objM7768jtfZsNJMlC, period).f7796ixm;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public static long m7732(State state, Object obj, Timeline.Period period) {
        state.f7712EcrQTnpuWeUz.mo7779puWeUzyhK(obj, period);
        int i = state.f7716LdHgwGPDjtfZsNJM;
        return Util.m8357npuWeUzy(i == -1 ? period.f7795RSAaYb : period.m7860ixm(i, state.f7725jtfZsNJMlC));
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public static long m7734sNJMlCixm(long j, State state) {
        if (j != -9223372036854775807L) {
            return j;
        }
        if (state.f7726hKqkFVOX.isEmpty()) {
            return 0L;
        }
        return Util.m8357npuWeUzy(((MediaItemData) state.f7726hKqkFVOX.get(m7741fZsNJMl(state))).f7663DjtfZs);
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public static State m7735sNJMlCi(State state, List list, Timeline.Period period) {
        State.Builder builderM7783zyhKqkFVOX = state.m7783zyhKqkFVOX();
        builderM7783zyhKqkFVOX.m7837tfZsNJMlCixm(list);
        Timeline timeline = builderM7783zyhKqkFVOX.f7751EcrQTnpuWeUz;
        long j = state.f7700zyhKqkFVO.get();
        int iM7741fZsNJMl = m7741fZsNJMl(state);
        int iM7727npuWeUzy = m7727npuWeUzy(state.f7726hKqkFVOX, timeline, iM7741fZsNJMl, period);
        long j2 = iM7727npuWeUzy == -1 ? -9223372036854775807L : j;
        for (int i = iM7741fZsNJMl + 1; iM7727npuWeUzy == -1 && i < state.f7726hKqkFVOX.size(); i++) {
            iM7727npuWeUzy = m7727npuWeUzy(state.f7726hKqkFVOX, timeline, i, period);
        }
        if (state.f7692RSAaYb != 1 && iM7727npuWeUzy == -1) {
            builderM7783zyhKqkFVOX.m7828LdHgwGPDjtfZ(4).m7829x6428a58a(false);
        }
        return m7716zyhKq(builderM7783zyhKqkFVOX, state, j, list, iM7727npuWeUzy, j2, true);
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static /* synthetic */ void m7736JMlC(State state, Player.Listener listener) {
        listener.onLoadingChanged(state.f7695lCixm);
        listener.onIsLoadingChanged(state.f7695lCixm);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static /* synthetic */ State m7739Cixm(SimpleBasePlayer simpleBasePlayer, State state, int i, int i2) {
        simpleBasePlayer.getClass();
        ArrayList arrayList = new ArrayList(state.f7726hKqkFVOX);
        Util.m8358TnpuWeUzyhK(arrayList, i, i2);
        return m7735sNJMlCi(state, arrayList, simpleBasePlayer.f7659jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public static int m7741fZsNJMl(State state) {
        int i = state.f7698RSAaY;
        if (i != -1) {
            return i;
        }
        return 0;
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public static State m7742OXoBRSAaYbLdHg(State state, List list, int i, long j) {
        State.Builder builderM7783zyhKqkFVOX = state.m7783zyhKqkFVOX();
        builderM7783zyhKqkFVOX.m7837tfZsNJMlCixm(list);
        if (state.f7692RSAaYb != 1) {
            if (list.isEmpty() || (i != -1 && i >= list.size())) {
                builderM7783zyhKqkFVOX.m7828LdHgwGPDjtfZ(4).m7829x6428a58a(false);
            } else {
                builderM7783zyhKqkFVOX.m7828LdHgwGPDjtfZ(2);
            }
        }
        return m7716zyhKq(builderM7783zyhKqkFVOX, state, state.f7700zyhKqkFVO.get(), list, i, j, false);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public static /* synthetic */ void m7743oBRSAaYbLdHgwGPD(State state, Player.Listener listener) {
        listener.onCues(state.f7722OXoBRSAaYbL.f8106zyhKqkFVOX);
        listener.onCues(state.f7722OXoBRSAaYbL);
    }

    @Override // androidx.media3.common.Player
    public final long getCurrentPosition() {
        m7748GPDjtfZsNJ();
        return mo7481lCixm() ? this.f7660qkFVOXoBRSAaY.f7691lCixm.get() : mo7486sNJMlCixm();
    }

    @Override // androidx.media3.common.Player
    public final long getDuration() {
        m7748GPDjtfZsNJ();
        if (!mo7481lCixm()) {
            return m7342VOXoBRSAaYb();
        }
        this.f7660qkFVOXoBRSAaY.f7712EcrQTnpuWeUz.m7845jtfZsNJMlC(mo7493zyhKq(), this.f7659jtfZsNJMlC);
        Timeline.Period period = this.f7659jtfZsNJMlC;
        State state = this.f7660qkFVOXoBRSAaY;
        return Util.m8357npuWeUzy(period.m7860ixm(state.f7716LdHgwGPDjtfZsNJM, state.f7725jtfZsNJMlC));
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public State m7747GPDjtfZsNJMl(State state) {
        return state;
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public final void m7748GPDjtfZsNJ() {
        m7753fZsNJMlCixm();
        if (this.f7660qkFVOXoBRSAaY == null) {
            this.f7660qkFVOXoBRSAaY = m7760DjtfZsNJ();
        }
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final int mo7478lCixm() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7716LdHgwGPDjtfZsNJM;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final PlaybackParameters mo7479RSAaYb() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7708qkFVOXoB;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final long mo7480fZsNJMl() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7709Cixm.get();
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public InterfaceFutureC0647g3 m7749xb6ca75cb(Object obj) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public final void m7750xa7fb02d5(final InterfaceFutureC0647g3 interfaceFutureC0647g3, InterfaceC0494cl interfaceC0494cl, boolean z, boolean z2) {
        if (interfaceFutureC0647g3.isDone() && this.f7661oBRSAaY.isEmpty()) {
            m7763ixm(m7760DjtfZsNJ(), z, z2);
            return;
        }
        this.f7661oBRSAaY.add(interfaceFutureC0647g3);
        m7763ixm(m7747GPDjtfZsNJMl((State) interfaceC0494cl.get()), z, z2);
        interfaceFutureC0647g3.mo2251qkFVOXoB(new Runnable() { // from class: com.dev47apps.obsdroidcam.rj
            @Override // java.lang.Runnable
            public final void run() {
                SimpleBasePlayer.m7711SAaYbLdH(this.f19953hKqkFVOX, interfaceFutureC0647g3);
            }
        }, new Executor() { // from class: com.dev47apps.obsdroidcam.sj
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.f19998hKqkFVOX.m7757ZsNJMlCixm(runnable);
            }
        });
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final boolean mo7481lCixm() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7716LdHgwGPDjtfZsNJM != -1;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final int mo7482VOXoBRSAa() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7692RSAaYb;
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public final void m7751JMlC(Object obj) {
        m7748GPDjtfZsNJ();
        final State state = this.f7660qkFVOXoBRSAaY;
        if (m7762VOXoBRSAa(27)) {
            m7759oBRSAaYbLdHgwGPDj(m7754xad4fce11(obj), new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.oj
                @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                public final Object get() {
                    return state.m7783zyhKqkFVOX().m7832YbLdHgwG(Size.f8213RSAaYb).m7826xb13f1487();
                }
            });
        }
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final int mo7483XoBRSAaYbLdHgw() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7724oBRSAaY;
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public InterfaceFutureC0647g3 m7752vIEcrQTnpuWeUz(int i, long j, int i2) {
        throw new IllegalStateException("Missing implementation to handle one of the COMMAND_SEEK_*");
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final PlaybackException mo7484lCixm() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7719jtfZsNJMlC;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
    public final int mo7668eUzyhK() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7721qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public final void m7753fZsNJMlCixm() {
        if (Thread.currentThread() != this.f7657ixm.getThread()) {
            throw new IllegalStateException(Util.m8341EcrQTnpuWeU("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\n", Thread.currentThread().getName(), this.f7657ixm.getThread().getName()));
        }
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ */
    public final int mo7485ZsNJMlCixm() {
        m7748GPDjtfZsNJ();
        return m7741fZsNJMl(this.f7660qkFVOXoBRSAaY);
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public InterfaceFutureC0647g3 m7754xad4fce11(Object obj) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VIDEO_SURFACE");
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final long mo7486sNJMlCixm() {
        m7748GPDjtfZsNJ();
        return m7700lCixm(this.f7660qkFVOXoBRSAaY);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final void mo7669DjtfZsNJMl(final int i, int i2) {
        final int iMin;
        m7748GPDjtfZsNJ();
        Assertions.m8063zyhKqkFVOX(i >= 0 && i2 >= i);
        final State state = this.f7660qkFVOXoBRSAaY;
        int size = state.f7726hKqkFVOX.size();
        if (!m7762VOXoBRSAa(20) || size == 0 || i >= size || i == (iMin = Math.min(i2, size))) {
            return;
        }
        m7759oBRSAaYbLdHgwGPDj(m7755xb182ba07(i, iMin), new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.qj
            @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
            public final Object get() {
                return SimpleBasePlayer.m7739Cixm(this.f19909hKqkFVOX, state, i, iMin);
            }
        });
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public InterfaceFutureC0647g3 m7755xb182ba07(int i, int i2) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_CHANGE_MEDIA_ITEMS");
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
    public final Timeline mo7487OXoBRSAa() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7712EcrQTnpuWeUz;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final VideoSize mo7488RSAaYbLdHgwGP() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7723zyhKqkFVOX;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo7489ixm() {
        m7751JMlC(null);
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public InterfaceFutureC0647g3 m7756hKqkFVOXoB(boolean z) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_PLAY_PAUSE");
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public final void m7757ZsNJMlCixm(Runnable runnable) {
        if (this.f7656RSAaYb.mo8137qkFVOXoB() == Looper.myLooper()) {
            runnable.run();
        } else {
            this.f7656RSAaYb.mo8134RSAaYb(runnable);
        }
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public final boolean mo7671YbLdHgw() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7713puWeUzyhK;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo7490puWeUzyhK(Surface surface) {
        m7748GPDjtfZsNJ();
        final State state = this.f7660qkFVOXoBRSAaY;
        if (m7762VOXoBRSAa(27)) {
            if (surface == null) {
                mo7489ixm();
            } else {
                m7759oBRSAaYbLdHgwGPDj(m7749xb6ca75cb(surface), new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.Ti
                    @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                    public final Object get() {
                        return state.m7783zyhKqkFVOX().m7832YbLdHgwG(Size.f8214ixm).m7826xb13f1487();
                    }
                });
            }
        }
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final boolean mo7491YbLdHgwGPDjtfZsN() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7689EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public final long m7758qkFVOXoBRSAaY() {
        m7748GPDjtfZsNJ();
        return Math.max(m7709tfZsNJ(this.f7660qkFVOXoBRSAaY), m7700lCixm(this.f7660qkFVOXoBRSAaY));
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final Tracks mo7492LdHgwGPDjtfZsNJM() {
        m7748GPDjtfZsNJ();
        return m7713TnpuWeUzyhK(this.f7660qkFVOXoBRSAaY);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final int mo7493zyhKq() {
        m7748GPDjtfZsNJ();
        return m7726EcrQTnpuWeUzy(this.f7660qkFVOXoBRSAaY, this.f7156zyhKqkFVOX, this.f7659jtfZsNJMlC);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final long mo7672AaYbLdHgwGPDjtfZ() {
        m7748GPDjtfZsNJ();
        return mo7481lCixm() ? Math.max(this.f7660qkFVOXoBRSAaY.f7696EcrQTnpuWeU.get(), this.f7660qkFVOXoBRSAaY.f7691lCixm.get()) : m7758qkFVOXoBRSAaY();
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo7494jtfZsNJMlC(final float f) {
        m7748GPDjtfZsNJ();
        final State state = this.f7660qkFVOXoBRSAaY;
        if (m7762VOXoBRSAa(24)) {
            m7759oBRSAaYbLdHgwGPDj(m7761bLdHgwGPDjt(f), new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.ej
                @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                public final Object get() {
                    return state.m7783zyhKqkFVOX().m7825(f).m7826xb13f1487();
                }
            });
        }
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final void mo7673xm(final boolean z) {
        m7748GPDjtfZsNJ();
        final State state = this.f7660qkFVOXoBRSAaY;
        if (m7762VOXoBRSAa(1)) {
            m7759oBRSAaYbLdHgwGPDj(m7756hKqkFVOXoB(z), new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.Ii
                @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                public final Object get() {
                    return state.m7783zyhKqkFVOX().m7836Cixm(z, 1).m7826xb13f1487();
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public final void m7759oBRSAaYbLdHgwGPDj(InterfaceFutureC0647g3 interfaceFutureC0647g3, InterfaceC0494cl interfaceC0494cl) {
        m7750xa7fb02d5(interfaceFutureC0647g3, interfaceC0494cl, false, false);
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public abstract State m7760DjtfZsNJ();

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final int mo7495zyhKqkFVOX() {
        m7748GPDjtfZsNJ();
        return this.f7660qkFVOXoBRSAaY.f7725jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public InterfaceFutureC0647g3 m7761bLdHgwGPDjt(float f) {
        throw new IllegalStateException("Missing implementation to handle COMMAND_SET_VOLUME");
    }

    @Override // androidx.media3.common.BasePlayer
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo7343Cixm(final int i, final long j, int i2, boolean z) {
        m7748GPDjtfZsNJ();
        Assertions.m8063zyhKqkFVOX(i == -1 || i >= 0);
        final State state = this.f7660qkFVOXoBRSAaY;
        if (m7762VOXoBRSAa(i2)) {
            final boolean z2 = i == -1 || mo7481lCixm() || (!state.f7726hKqkFVOX.isEmpty() && i >= state.f7726hKqkFVOX.size());
            m7750xa7fb02d5(m7752vIEcrQTnpuWeUz(i, j, i2), new InterfaceC0494cl() { // from class: com.dev47apps.obsdroidcam.pj
                @Override // com.dev47apps.obsdroidcam.InterfaceC0494cl
                public final Object get() {
                    return SimpleBasePlayer.m7723qkFVOXoB(z2, state, i, j);
                }
            }, !z2, z);
        }
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public final boolean m7762VOXoBRSAa(int i) {
        return !this.f7658puWeUzyhK && this.f7660qkFVOXoBRSAaY.f7714zyhKqkFVOX.m7676EcrQTnpuWeUzy(i);
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public final void m7763ixm(final State state, boolean z, boolean z2) {
        State state2 = this.f7660qkFVOXoBRSAaY;
        this.f7660qkFVOXoBRSAaY = state;
        if (state.f7699XoBRSAaYbLdHgw || state.f7704sNJMlCixm) {
            this.f7660qkFVOXoBRSAaY = state.m7783zyhKqkFVOX().m7834VOXoBRSAaYb().m7833ixm(false).m7826xb13f1487();
        }
        boolean z3 = state2.f7689EcrQTnpuWeUzy != state.f7689EcrQTnpuWeUzy;
        boolean z4 = state2.f7692RSAaYb != state.f7692RSAaYb;
        Tracks tracksM7713TnpuWeUzyhK = m7713TnpuWeUzyhK(state2);
        final Tracks tracksM7713TnpuWeUzyhK2 = m7713TnpuWeUzyhK(state);
        MediaMetadata mediaMetadataM7721qkFVOXoBRSAaY = m7721qkFVOXoBRSAaY(state2);
        final MediaMetadata mediaMetadataM7721qkFVOXoBRSAaY2 = m7721qkFVOXoBRSAaY(state);
        final int iM7693sNJMl = m7693sNJMl(state2, state, z, this.f7156zyhKqkFVOX, this.f7659jtfZsNJMlC);
        boolean zEquals = state2.f7712EcrQTnpuWeUz.equals(state.f7712EcrQTnpuWeUz);
        final int iM7715XoBRSAaYbLdH = m7715XoBRSAaYbLdH(state2, state, iM7693sNJMl, z2, this.f7156zyhKqkFVOX);
        if (!zEquals) {
            final int iM7695lCixm = m7695lCixm(state2.f7726hKqkFVOX, state.f7726hKqkFVOX);
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(0, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.tj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    Player.Listener listener = (Player.Listener) obj;
                    listener.onTimelineChanged(state.f7712EcrQTnpuWeUz, iM7695lCixm);
                }
            });
        }
        if (iM7693sNJMl != -1) {
            final Player.PositionInfo positionInfoM7708NJMlC = m7708NJMlC(state2, false, this.f7156zyhKqkFVOX, this.f7659jtfZsNJMlC);
            final Player.PositionInfo positionInfoM7708NJMlC2 = m7708NJMlC(state, state.f7699XoBRSAaYbLdHgw, this.f7156zyhKqkFVOX, this.f7659jtfZsNJMlC);
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(11, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Si
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m7699x30d4d93a(iM7693sNJMl, positionInfoM7708NJMlC, positionInfoM7708NJMlC2, (Player.Listener) obj);
                }
            });
        }
        if (iM7715XoBRSAaYbLdH != -1) {
            final MediaItem mediaItem = state.f7712EcrQTnpuWeUz.m7847zyhKqkFVOX() ? null : ((MediaItemData) state.f7726hKqkFVOX.get(m7741fZsNJMl(state))).f7670ixm;
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(1, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.fj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaItemTransition(mediaItem, iM7715XoBRSAaYbLdH);
                }
            });
        }
        if (!Util.m8380ixm(state2.f7719jtfZsNJMlC, state.f7719jtfZsNJMlC)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(10, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.hj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlayerErrorChanged(state.f7719jtfZsNJMlC);
                }
            });
            if (state.f7719jtfZsNJMlC != null) {
                this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(10, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.ij
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ((Player.Listener) obj).onPlayerError((PlaybackException) Util.m8338lCixm(state.f7719jtfZsNJMlC));
                    }
                });
            }
        }
        if (!state2.f7717zyhKq.equals(state.f7717zyhKq)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(19, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.jj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onTrackSelectionParametersChanged(state.f7717zyhKq);
                }
            });
        }
        if (!tracksM7713TnpuWeUzyhK.equals(tracksM7713TnpuWeUzyhK2)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(2, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.kj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onTracksChanged(tracksM7713TnpuWeUzyhK2);
                }
            });
        }
        if (!mediaMetadataM7721qkFVOXoBRSAaY.equals(mediaMetadataM7721qkFVOXoBRSAaY2)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(14, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.lj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaMetadataChanged(mediaMetadataM7721qkFVOXoBRSAaY2);
                }
            });
        }
        if (state2.f7695lCixm != state.f7695lCixm) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(3, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.mj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m7736JMlC(state, (Player.Listener) obj);
                }
            });
        }
        if (z3 || z4) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(-1, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.nj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.State state3 = state;
                    ((Player.Listener) obj).onPlayerStateChanged(state3.f7689EcrQTnpuWeUzy, state3.f7692RSAaYb);
                }
            });
        }
        if (z4) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(4, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.uj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlaybackStateChanged(state.f7692RSAaYb);
                }
            });
        }
        if (z3 || state2.f7711ixm != state.f7711ixm) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(5, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Ji
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.State state3 = state;
                    ((Player.Listener) obj).onPlayWhenReadyChanged(state3.f7689EcrQTnpuWeUzy, state3.f7711ixm);
                }
            });
        }
        if (state2.f7724oBRSAaY != state.f7724oBRSAaY) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(6, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Ki
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlaybackSuppressionReasonChanged(state.f7724oBRSAaY);
                }
            });
        }
        if (m7712npuWeUzy(state2) != m7712npuWeUzy(state)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(7, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Li
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onIsPlayingChanged(SimpleBasePlayer.m7712npuWeUzy(state));
                }
            });
        }
        if (!state2.f7708qkFVOXoB.equals(state.f7708qkFVOXoB)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(12, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Mi
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlaybackParametersChanged(state.f7708qkFVOXoB);
                }
            });
        }
        if (state2.f7721qkFVOXoBRSAaY != state.f7721qkFVOXoBRSAaY) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(8, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Ni
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onRepeatModeChanged(state.f7721qkFVOXoBRSAaY);
                }
            });
        }
        if (state2.f7713puWeUzyhK != state.f7713puWeUzyhK) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(9, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Oi
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onShuffleModeEnabledChanged(state.f7713puWeUzyhK);
                }
            });
        }
        if (state2.f7693fZsNJMl != state.f7693fZsNJMl) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(16, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Pi
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onSeekBackIncrementChanged(state.f7693fZsNJMl);
                }
            });
        }
        if (state2.f7715YbLdHgwGPDjtfZsN != state.f7715YbLdHgwGPDjtfZsN) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(17, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Qi
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onSeekForwardIncrementChanged(state.f7715YbLdHgwGPDjtfZsN);
                }
            });
        }
        if (state2.f7690DjtfZs != state.f7690DjtfZs) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(18, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Ri
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMaxSeekToPreviousPositionChanged(state.f7690DjtfZs);
                }
            });
        }
        if (!state2.f7707RSAaYbLdHgwGP.equals(state.f7707RSAaYbLdHgwGP)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(20, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Ui
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onAudioAttributesChanged(state.f7707RSAaYbLdHgwGP);
                }
            });
        }
        if (!state2.f7723zyhKqkFVOX.equals(state.f7723zyhKqkFVOX)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(25, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Vi
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onVideoSizeChanged(state.f7723zyhKqkFVOX);
                }
            });
        }
        if (!state2.f7705DjtfZsNJMl.equals(state.f7705DjtfZsNJMl)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(29, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Wi
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onDeviceInfoChanged(state.f7705DjtfZsNJMl);
                }
            });
        }
        if (!state2.f7697VOXoBRSAa.equals(state.f7697VOXoBRSAa)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(15, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Xi
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onPlaylistMetadataChanged(state.f7697VOXoBRSAa);
                }
            });
        }
        if (state.f7704sNJMlCixm) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(26, new Yi());
        }
        if (!state2.f7720xm.equals(state.f7720xm)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(24, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.Zi
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.State state3 = state;
                    ((Player.Listener) obj).onSurfaceSizeChanged(state3.f7720xm.m8280EcrQTnpuWeUzy(), state3.f7720xm.m8281zyhKqkFVOX());
                }
            });
        }
        if (state2.f7694EcrQTnpuWeU != state.f7694EcrQTnpuWeU) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(22, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.aj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onVolumeChanged(state.f7694EcrQTnpuWeU);
                }
            });
        }
        if (state2.f7710ixm != state.f7710ixm || state2.f7701lCixm != state.f7701lCixm) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(30, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.bj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.State state3 = state;
                    ((Player.Listener) obj).onDeviceVolumeChanged(state3.f7710ixm, state3.f7701lCixm);
                }
            });
        }
        if (!state2.f7722OXoBRSAaYbL.equals(state.f7722OXoBRSAaYbL)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(27, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.cj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    SimpleBasePlayer.m7743oBRSAaYbLdHgwGPD(state, (Player.Listener) obj);
                }
            });
        }
        if (!state2.f7718AaYbLdHgwGPDjtfZ.equals(state.f7718AaYbLdHgwGPDjtfZ) && state.f7718AaYbLdHgwGPDjtfZ.f7600EcrQTnpuWeUz != -9223372036854775807L) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(28, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.dj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMetadata(state.f7718AaYbLdHgwGPDjtfZ);
                }
            });
        }
        if (!state2.f7714zyhKqkFVOX.equals(state.f7714zyhKqkFVOX)) {
            this.f7655EcrQTnpuWeUzy.m8153puWeUzyhK(13, new ListenerSet.Event() { // from class: com.dev47apps.obsdroidcam.gj
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onAvailableCommandsChanged(state.f7714zyhKqkFVOX);
                }
            });
        }
        this.f7655EcrQTnpuWeUzy.m8155jtfZsNJMlC();
    }
}
