package androidx.constraintlayout.widget;

import android.util.SparseArray;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class StateSet {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f4435EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public SparseArray f4436ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f4437zyhKqkFVOX;

    public static class State {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f4438EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ArrayList f4439zyhKqkFVOX;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m3403zyhKqkFVOX(float f, float f2) {
            for (int i = 0; i < this.f4439zyhKqkFVOX.size(); i++) {
                if (((Variant) this.f4439zyhKqkFVOX.get(i)).m3404zyhKqkFVOX(f, f2)) {
                    return i;
                }
            }
            return -1;
        }
    }

    public static class Variant {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public float f4440EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f4441RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f4442ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public float f4443zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f4444oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m3404zyhKqkFVOX(float f, float f2) {
            if (!Float.isNaN(this.f4443zyhKqkFVOX) && f < this.f4443zyhKqkFVOX) {
                return false;
            }
            if (!Float.isNaN(this.f4440EcrQTnpuWeUzy) && f2 < this.f4440EcrQTnpuWeUzy) {
                return false;
            }
            if (Float.isNaN(this.f4442ixm) || f <= this.f4442ixm) {
                return Float.isNaN(this.f4441RSAaYb) || f2 <= this.f4441RSAaYb;
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m3400EcrQTnpuWeUzy(int i, int i2, int i3) {
        return m3401ixm(-1, i, i2, i3);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m3401ixm(int i, int i2, float f, float f2) {
        int iM3403zyhKqkFVOX;
        if (i != i2) {
            State state = (State) this.f4436ixm.get(i2);
            if (state == null) {
                return -1;
            }
            int iM3403zyhKqkFVOX2 = state.m3403zyhKqkFVOX(f, f2);
            return iM3403zyhKqkFVOX2 == -1 ? state.f4438EcrQTnpuWeUzy : ((Variant) state.f4439zyhKqkFVOX.get(iM3403zyhKqkFVOX2)).f4444oBRSAaY;
        }
        State state2 = i2 == -1 ? (State) this.f4436ixm.valueAt(0) : (State) this.f4436ixm.get(this.f4437zyhKqkFVOX);
        if (state2 == null) {
            return -1;
        }
        if ((this.f4435EcrQTnpuWeUzy == -1 || !((Variant) state2.f4439zyhKqkFVOX.get(i)).m3404zyhKqkFVOX(f, f2)) && i != (iM3403zyhKqkFVOX = state2.m3403zyhKqkFVOX(f, f2))) {
            return iM3403zyhKqkFVOX == -1 ? state2.f4438EcrQTnpuWeUzy : ((Variant) state2.f4439zyhKqkFVOX.get(iM3403zyhKqkFVOX)).f4444oBRSAaY;
        }
        return i;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int m3402zyhKqkFVOX(int i, int i2, float f, float f2) {
        State state = (State) this.f4436ixm.get(i2);
        if (state == null) {
            return i2;
        }
        int i3 = 0;
        if (f != -1.0f && f2 != -1.0f) {
            ArrayList arrayList = state.f4439zyhKqkFVOX;
            int size = arrayList.size();
            Variant variant = null;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                Variant variant2 = (Variant) obj;
                if (variant2.m3404zyhKqkFVOX(f, f2)) {
                    if (i != variant2.f4444oBRSAaY) {
                        variant = variant2;
                    }
                }
            }
            return variant != null ? variant.f4444oBRSAaY : state.f4438EcrQTnpuWeUzy;
        }
        if (state.f4438EcrQTnpuWeUzy != i) {
            ArrayList arrayList2 = state.f4439zyhKqkFVOX;
            int size2 = arrayList2.size();
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                if (i == ((Variant) obj2).f4444oBRSAaY) {
                }
            }
            return state.f4438EcrQTnpuWeUzy;
        }
        return i;
    }
}
