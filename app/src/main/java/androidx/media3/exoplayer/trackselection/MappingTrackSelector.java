package androidx.media3.exoplayer.trackselection;

import android.util.Pair;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.RendererCapabilities;
import androidx.media3.exoplayer.RendererConfiguration;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.TrackGroupArray;
import com.dev47apps.obsdroidcam.AbstractC0845kf;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public abstract class MappingTrackSelector extends TrackSelector {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public MappedTrackInfo f11098ixm;

    public static final class MappedTrackInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final String[] f11099EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final TrackGroupArray[] f11100RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int[] f11101ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f11102zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int[][][] f11103jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final TrackGroupArray f11104qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int[] f11105oBRSAaY;

        @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface RendererSupport {
        }

        public MappedTrackInfo(String[] strArr, int[] iArr, TrackGroupArray[] trackGroupArrayArr, int[] iArr2, int[][][] iArr3, TrackGroupArray trackGroupArray) {
            this.f11099EcrQTnpuWeUzy = strArr;
            this.f11101ixm = iArr;
            this.f11100RSAaYb = trackGroupArrayArr;
            this.f11103jtfZsNJMlC = iArr3;
            this.f11105oBRSAaY = iArr2;
            this.f11104qkFVOXoBRSAaY = trackGroupArray;
            this.f11102zyhKqkFVOX = iArr.length;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m11530EcrQTnpuWeUzy(int i, int i2, int[] iArr) {
            int i3 = 0;
            int iMin = 16;
            String str = null;
            boolean z = false;
            int i4 = 0;
            while (i3 < iArr.length) {
                String str2 = this.f11100RSAaYb[i].m11154EcrQTnpuWeUzy(i2).m7881zyhKqkFVOX(iArr[i3]).f7273zyhKq;
                int i5 = i4 + 1;
                if (i4 == 0) {
                    str = str2;
                } else {
                    z |= !Util.m8380ixm(str, str2);
                }
                iMin = Math.min(iMin, AbstractC0845kf.m20636puWeUzyhK(this.f11103jtfZsNJMlC[i][i2][i3]));
                i3++;
                i4 = i5;
            }
            return z ? Math.min(iMin, this.f11105oBRSAaY[i]) : iMin;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m11531RSAaYb() {
            return this.f11102zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m11532ixm(int i, int i2, int i3) {
            return this.f11103jtfZsNJMlC[i][i2][i3];
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public TrackGroupArray m11533puWeUzyhK() {
            return this.f11104qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m11534zyhKqkFVOX(int i, int i2, boolean z) {
            int i3 = this.f11100RSAaYb[i].m11154EcrQTnpuWeUzy(i2).f7842zyhKqkFVOX;
            int[] iArr = new int[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                int iM11536qkFVOXoBRSAaY = m11536qkFVOXoBRSAaY(i, i2, i5);
                if (iM11536qkFVOXoBRSAaY == 4 || (z && iM11536qkFVOXoBRSAaY == 3)) {
                    iArr[i4] = i5;
                    i4++;
                }
            }
            return m11530EcrQTnpuWeUzy(i, i2, Arrays.copyOf(iArr, i4));
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public TrackGroupArray m11535jtfZsNJMlC(int i) {
            return this.f11100RSAaYb[i];
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int m11536qkFVOXoBRSAaY(int i, int i2, int i3) {
            return AbstractC0845kf.m20638YbLdHgwGPDjtfZsN(m11532ixm(i, i2, i3));
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int m11537oBRSAaY(int i) {
            return this.f11101ixm[i];
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static int m11525DjtfZs(RendererCapabilities[] rendererCapabilitiesArr, TrackGroup trackGroup, int[] iArr, boolean z) {
        int length = rendererCapabilitiesArr.length;
        int i = 0;
        boolean z2 = true;
        for (int i2 = 0; i2 < rendererCapabilitiesArr.length; i2++) {
            RendererCapabilities rendererCapabilities = rendererCapabilitiesArr[i2];
            int iMax = 0;
            for (int i3 = 0; i3 < trackGroup.f7842zyhKqkFVOX; i3++) {
                iMax = Math.max(iMax, AbstractC0845kf.m20638YbLdHgwGPDjtfZsN(rendererCapabilities.mo9423zyhKqkFVOX(trackGroup.m7881zyhKqkFVOX(i3))));
            }
            boolean z3 = iArr[i2] == 0;
            if (iMax > i || (iMax == i && z && !z2 && z3)) {
                length = i2;
                z2 = z3;
                i = iMax;
            }
        }
        return length;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int[] m11526qkFVOXoB(RendererCapabilities rendererCapabilities, TrackGroup trackGroup) {
        int[] iArr = new int[trackGroup.f7842zyhKqkFVOX];
        for (int i = 0; i < trackGroup.f7842zyhKqkFVOX; i++) {
            iArr[i] = rendererCapabilities.mo9423zyhKqkFVOX(trackGroup.m7881zyhKqkFVOX(i));
        }
        return iArr;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int[] m11527zyhKq(RendererCapabilities[] rendererCapabilitiesArr) {
        int length = rendererCapabilitiesArr.length;
        int[] iArr = new int[length];
        for (int i = 0; i < length; i++) {
            iArr[i] = rendererCapabilitiesArr[i].mo8892AaYbLdHgwGPDjtfZ();
        }
        return iArr;
    }

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final TrackSelectorResult mo11528fZsNJMl(RendererCapabilities[] rendererCapabilitiesArr, TrackGroupArray trackGroupArray, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline) {
        int[] iArr = new int[rendererCapabilitiesArr.length + 1];
        int length = rendererCapabilitiesArr.length + 1;
        TrackGroup[][] trackGroupArr = new TrackGroup[length][];
        int[][][] iArr2 = new int[rendererCapabilitiesArr.length + 1][][];
        for (int i = 0; i < length; i++) {
            int i2 = trackGroupArray.f10650zyhKqkFVOX;
            trackGroupArr[i] = new TrackGroup[i2];
            iArr2[i] = new int[i2][];
        }
        int[] iArrM11527zyhKq = m11527zyhKq(rendererCapabilitiesArr);
        for (int i3 = 0; i3 < trackGroupArray.f10650zyhKqkFVOX; i3++) {
            TrackGroup trackGroupM11154EcrQTnpuWeUzy = trackGroupArray.m11154EcrQTnpuWeUzy(i3);
            int iM11525DjtfZs = m11525DjtfZs(rendererCapabilitiesArr, trackGroupM11154EcrQTnpuWeUzy, iArr, trackGroupM11154EcrQTnpuWeUzy.f7841ixm == 5);
            int[] iArrM11526qkFVOXoB = iM11525DjtfZs == rendererCapabilitiesArr.length ? new int[trackGroupM11154EcrQTnpuWeUzy.f7842zyhKqkFVOX] : m11526qkFVOXoB(rendererCapabilitiesArr[iM11525DjtfZs], trackGroupM11154EcrQTnpuWeUzy);
            int i4 = iArr[iM11525DjtfZs];
            trackGroupArr[iM11525DjtfZs][i4] = trackGroupM11154EcrQTnpuWeUzy;
            iArr2[iM11525DjtfZs][i4] = iArrM11526qkFVOXoB;
            iArr[iM11525DjtfZs] = i4 + 1;
        }
        TrackGroupArray[] trackGroupArrayArr = new TrackGroupArray[rendererCapabilitiesArr.length];
        String[] strArr = new String[rendererCapabilitiesArr.length];
        int[] iArr3 = new int[rendererCapabilitiesArr.length];
        for (int i5 = 0; i5 < rendererCapabilitiesArr.length; i5++) {
            int i6 = iArr[i5];
            trackGroupArrayArr[i5] = new TrackGroupArray((TrackGroup[]) Util.m8329lCixm(trackGroupArr[i5], i6));
            iArr2[i5] = (int[][]) Util.m8329lCixm(iArr2[i5], i6);
            strArr[i5] = rendererCapabilitiesArr[i5].getName();
            iArr3[i5] = rendererCapabilitiesArr[i5].mo8861lCixm();
        }
        MappedTrackInfo mappedTrackInfo = new MappedTrackInfo(strArr, iArr3, trackGroupArrayArr, iArrM11527zyhKq, iArr2, new TrackGroupArray((TrackGroup[]) Util.m8329lCixm(trackGroupArr[rendererCapabilitiesArr.length], iArr[rendererCapabilitiesArr.length])));
        Pair pairMo11445RSAaYbLdHgwGP = mo11445RSAaYbLdHgwGP(mappedTrackInfo, iArr2, iArrM11527zyhKq, mediaPeriodId, timeline);
        return new TrackSelectorResult((RendererConfiguration[]) pairMo11445RSAaYbLdHgwGP.first, (ExoTrackSelection[]) pairMo11445RSAaYbLdHgwGP.second, TrackSelectionUtil.m11541zyhKqkFVOX(mappedTrackInfo, (TrackSelection[]) pairMo11445RSAaYbLdHgwGP.second), mappedTrackInfo);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public abstract Pair mo11445RSAaYbLdHgwGP(MappedTrackInfo mappedTrackInfo, int[][][] iArr, int[] iArr2, MediaSource.MediaPeriodId mediaPeriodId, Timeline timeline);

    @Override // androidx.media3.exoplayer.trackselection.TrackSelector
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo11529puWeUzyhK(Object obj) {
        this.f11098ixm = (MappedTrackInfo) obj;
    }
}
