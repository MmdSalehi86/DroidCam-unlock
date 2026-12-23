package androidx.work.impl.constraints;

import com.applovin.shadow.okio.internal.Buffer;

/* JADX INFO: loaded from: classes.dex */
public class NetworkState {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f15882EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f15883RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f15884ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f15885zyhKqkFVOX;

    public NetworkState(boolean z, boolean z2, boolean z3, boolean z4) {
        this.f15885zyhKqkFVOX = z;
        this.f15882EcrQTnpuWeUzy = z2;
        this.f15884ixm = z3;
        this.f15883RSAaYb = z4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetworkState)) {
            return false;
        }
        NetworkState networkState = (NetworkState) obj;
        return this.f15885zyhKqkFVOX == networkState.f15885zyhKqkFVOX && this.f15882EcrQTnpuWeUzy == networkState.f15882EcrQTnpuWeUzy && this.f15884ixm == networkState.f15884ixm && this.f15883RSAaYb == networkState.f15883RSAaYb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public int hashCode() {
        ?? r0 = this.f15885zyhKqkFVOX;
        int i = r0;
        if (this.f15882EcrQTnpuWeUzy) {
            i = r0 + 16;
        }
        int i2 = i;
        if (this.f15884ixm) {
            i2 = i + 256;
        }
        return this.f15883RSAaYb ? i2 + Buffer.SEGMENTING_THRESHOLD : i2;
    }

    public String toString() {
        return String.format("[ Connected=%b Validated=%b Metered=%b NotRoaming=%b ]", Boolean.valueOf(this.f15885zyhKqkFVOX), Boolean.valueOf(this.f15882EcrQTnpuWeUzy), Boolean.valueOf(this.f15884ixm), Boolean.valueOf(this.f15883RSAaYb));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m15889EcrQTnpuWeUzy() {
        return this.f15884ixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m15890RSAaYb() {
        return this.f15882EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m15891ixm() {
        return this.f15883RSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m15892zyhKqkFVOX() {
        return this.f15885zyhKqkFVOX;
    }
}
