package androidx.media3.exoplayer.trackselection;

import androidx.media3.common.TrackGroup;
import androidx.media3.common.Tracks;
import androidx.media3.exoplayer.source.TrackGroupArray;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class TrackSelectionUtil {

    public interface AdaptiveTrackSelectionFactory {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        ExoTrackSelection mo11542zyhKqkFVOX(ExoTrackSelection.Definition definition);
    }

    private TrackSelectionUtil() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static Tracks m11539EcrQTnpuWeUzy(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, List[] listArr) {
        boolean z;
        TnpuWeUzyhK.zyhKqkFVOX zyhkqkfvox = new TnpuWeUzyhK.zyhKqkFVOX();
        for (int i = 0; i < mappedTrackInfo.m11531RSAaYb(); i++) {
            TrackGroupArray trackGroupArrayM11535jtfZsNJMlC = mappedTrackInfo.m11535jtfZsNJMlC(i);
            List list = listArr[i];
            for (int i2 = 0; i2 < trackGroupArrayM11535jtfZsNJMlC.f10650zyhKqkFVOX; i2++) {
                TrackGroup trackGroupM11154EcrQTnpuWeUzy = trackGroupArrayM11535jtfZsNJMlC.m11154EcrQTnpuWeUzy(i2);
                boolean z2 = mappedTrackInfo.m11534zyhKqkFVOX(i, i2, false) != 0;
                int i3 = trackGroupM11154EcrQTnpuWeUzy.f7842zyhKqkFVOX;
                int[] iArr = new int[i3];
                boolean[] zArr = new boolean[i3];
                for (int i4 = 0; i4 < trackGroupM11154EcrQTnpuWeUzy.f7842zyhKqkFVOX; i4++) {
                    iArr[i4] = mappedTrackInfo.m11536qkFVOXoBRSAaY(i, i2, i4);
                    int i5 = 0;
                    while (true) {
                        if (i5 >= list.size()) {
                            z = false;
                            break;
                        }
                        TrackSelection trackSelection = (TrackSelection) list.get(i5);
                        if (trackSelection.mo10972zyhKqkFVOX().equals(trackGroupM11154EcrQTnpuWeUzy) && trackSelection.mo10969qkFVOXoB(i4) != -1) {
                            z = true;
                            break;
                        }
                        i5++;
                    }
                    zArr[i4] = z;
                }
                zyhkqkfvox.mo22182zyhKqkFVOX(new Tracks.Group(trackGroupM11154EcrQTnpuWeUzy, z2, iArr, zArr));
            }
        }
        TrackGroupArray trackGroupArrayM11533puWeUzyhK = mappedTrackInfo.m11533puWeUzyhK();
        for (int i6 = 0; i6 < trackGroupArrayM11533puWeUzyhK.f10650zyhKqkFVOX; i6++) {
            TrackGroup trackGroupM11154EcrQTnpuWeUzy2 = trackGroupArrayM11533puWeUzyhK.m11154EcrQTnpuWeUzy(i6);
            int[] iArr2 = new int[trackGroupM11154EcrQTnpuWeUzy2.f7842zyhKqkFVOX];
            Arrays.fill(iArr2, 0);
            zyhkqkfvox.mo22182zyhKqkFVOX(new Tracks.Group(trackGroupM11154EcrQTnpuWeUzy2, false, iArr2, new boolean[trackGroupM11154EcrQTnpuWeUzy2.f7842zyhKqkFVOX]));
        }
        return new Tracks(zyhkqkfvox.m22183YbLdHgwGPDjtfZsN());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static ExoTrackSelection[] m11540ixm(ExoTrackSelection.Definition[] definitionArr, AdaptiveTrackSelectionFactory adaptiveTrackSelectionFactory) {
        ExoTrackSelection[] exoTrackSelectionArr = new ExoTrackSelection[definitionArr.length];
        boolean z = false;
        for (int i = 0; i < definitionArr.length; i++) {
            ExoTrackSelection.Definition definition = definitionArr[i];
            if (definition != null) {
                int[] iArr = definition.f11093EcrQTnpuWeUzy;
                if (iArr.length <= 1 || z) {
                    exoTrackSelectionArr[i] = new FixedTrackSelection(definition.f11095zyhKqkFVOX, iArr[0], definition.f11094ixm);
                } else {
                    exoTrackSelectionArr[i] = adaptiveTrackSelectionFactory.mo11542zyhKqkFVOX(definition);
                    z = true;
                }
            }
        }
        return exoTrackSelectionArr;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Tracks m11541zyhKqkFVOX(MappingTrackSelector.MappedTrackInfo mappedTrackInfo, TrackSelection[] trackSelectionArr) {
        List[] listArr = new List[trackSelectionArr.length];
        for (int i = 0; i < trackSelectionArr.length; i++) {
            TrackSelection trackSelection = trackSelectionArr[i];
            listArr[i] = trackSelection != null ? TnpuWeUzyhK.m22172hKqkFVOX(trackSelection) : TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
        }
        return m11539EcrQTnpuWeUzy(mappedTrackInfo, listArr);
    }
}
