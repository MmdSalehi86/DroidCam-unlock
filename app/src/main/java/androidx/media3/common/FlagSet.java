package androidx.media3.common;

import android.util.SparseBooleanArray;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes.dex */
public final class FlagSet {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SparseBooleanArray f7208zyhKqkFVOX;

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f7209EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final SparseBooleanArray f7210zyhKqkFVOX = new SparseBooleanArray();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m7391EcrQTnpuWeUzy(FlagSet flagSet) {
            for (int i = 0; i < flagSet.m7389ixm(); i++) {
                m7394zyhKqkFVOX(flagSet.m7388EcrQTnpuWeUzy(i));
            }
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Builder m7392RSAaYb(int i, boolean z) {
            return z ? m7394zyhKqkFVOX(i) : this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m7393ixm(int... iArr) {
            for (int i : iArr) {
                m7394zyhKqkFVOX(i);
            }
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Builder m7394zyhKqkFVOX(int i) {
            Assertions.m8065qkFVOXoBRSAaY(!this.f7209EcrQTnpuWeUzy);
            this.f7210zyhKqkFVOX.append(i, true);
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public FlagSet m7395oBRSAaY() {
            Assertions.m8065qkFVOXoBRSAaY(!this.f7209EcrQTnpuWeUzy);
            this.f7209EcrQTnpuWeUzy = true;
            return new FlagSet(this.f7210zyhKqkFVOX);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlagSet)) {
            return false;
        }
        FlagSet flagSet = (FlagSet) obj;
        if (Util.f8239zyhKqkFVOX >= 24) {
            return this.f7208zyhKqkFVOX.equals(flagSet.f7208zyhKqkFVOX);
        }
        if (m7389ixm() != flagSet.m7389ixm()) {
            return false;
        }
        for (int i = 0; i < m7389ixm(); i++) {
            if (m7388EcrQTnpuWeUzy(i) != flagSet.m7388EcrQTnpuWeUzy(i)) {
                return false;
            }
        }
        return true;
    }

    public int hashCode() {
        if (Util.f8239zyhKqkFVOX >= 24) {
            return this.f7208zyhKqkFVOX.hashCode();
        }
        int iM7389ixm = m7389ixm();
        for (int i = 0; i < m7389ixm(); i++) {
            iM7389ixm = (iM7389ixm * 31) + m7388EcrQTnpuWeUzy(i);
        }
        return iM7389ixm;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m7388EcrQTnpuWeUzy(int i) {
        Assertions.m8061ixm(i, 0, m7389ixm());
        return this.f7208zyhKqkFVOX.keyAt(i);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m7389ixm() {
        return this.f7208zyhKqkFVOX.size();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean m7390zyhKqkFVOX(int i) {
        return this.f7208zyhKqkFVOX.get(i);
    }

    public FlagSet(SparseBooleanArray sparseBooleanArray) {
        this.f7208zyhKqkFVOX = sparseBooleanArray;
    }
}
