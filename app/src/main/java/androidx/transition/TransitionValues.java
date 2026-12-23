package androidx.transition;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TransitionValues {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public View f15023EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f15025zyhKqkFVOX = new HashMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ArrayList f15024ixm = new ArrayList();

    @Deprecated
    public TransitionValues() {
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof TransitionValues)) {
            return false;
        }
        TransitionValues transitionValues = (TransitionValues) obj;
        return this.f15023EcrQTnpuWeUzy == transitionValues.f15023EcrQTnpuWeUzy && this.f15025zyhKqkFVOX.equals(transitionValues.f15025zyhKqkFVOX);
    }

    public int hashCode() {
        return (this.f15023EcrQTnpuWeUzy.hashCode() * 31) + this.f15025zyhKqkFVOX.hashCode();
    }

    public String toString() {
        String str = (("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f15023EcrQTnpuWeUzy + "\n") + "    values:";
        for (String str2 : this.f15025zyhKqkFVOX.keySet()) {
            str = str + "    " + str2 + ": " + this.f15025zyhKqkFVOX.get(str2) + "\n";
        }
        return str;
    }

    public TransitionValues(View view) {
        this.f15023EcrQTnpuWeUzy = view;
    }
}
