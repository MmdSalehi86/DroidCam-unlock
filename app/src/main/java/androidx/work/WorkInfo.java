package androidx.work;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class WorkInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public State f15661EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Set f15662RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Data f15663ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public UUID f15664zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f15665jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Data f15666oBRSAaY;

    public enum State {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m15695RSAaYb() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    public WorkInfo(UUID uuid, State state, Data data, List list, Data data2, int i) {
        this.f15664zyhKqkFVOX = uuid;
        this.f15661EcrQTnpuWeUzy = state;
        this.f15663ixm = data;
        this.f15662RSAaYb = new HashSet(list);
        this.f15666oBRSAaY = data2;
        this.f15665jtfZsNJMlC = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || WorkInfo.class != obj.getClass()) {
            return false;
        }
        WorkInfo workInfo = (WorkInfo) obj;
        if (this.f15665jtfZsNJMlC == workInfo.f15665jtfZsNJMlC && this.f15664zyhKqkFVOX.equals(workInfo.f15664zyhKqkFVOX) && this.f15661EcrQTnpuWeUzy == workInfo.f15661EcrQTnpuWeUzy && this.f15663ixm.equals(workInfo.f15663ixm) && this.f15662RSAaYb.equals(workInfo.f15662RSAaYb)) {
            return this.f15666oBRSAaY.equals(workInfo.f15666oBRSAaY);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((this.f15664zyhKqkFVOX.hashCode() * 31) + this.f15661EcrQTnpuWeUzy.hashCode()) * 31) + this.f15663ixm.hashCode()) * 31) + this.f15662RSAaYb.hashCode()) * 31) + this.f15666oBRSAaY.hashCode()) * 31) + this.f15665jtfZsNJMlC;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.f15664zyhKqkFVOX + "', mState=" + this.f15661EcrQTnpuWeUzy + ", mOutputData=" + this.f15663ixm + ", mTags=" + this.f15662RSAaYb + ", mProgress=" + this.f15666oBRSAaY + '}';
    }
}
