package androidx.constraintlayout.core;

/* JADX INFO: loaded from: classes.dex */
final class Pools {

    public interface Pool<T> {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        boolean mo2347EcrQTnpuWeUzy(Object obj);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        void mo2348ixm(Object[] objArr, int i);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        Object mo2349zyhKqkFVOX();
    }

    public static class SimplePool<T> implements Pool<T> {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f2523EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Object[] f2524zyhKqkFVOX;

        public SimplePool(int i) {
            if (i <= 0) {
                throw new IllegalArgumentException("The max pool size must be > 0");
            }
            this.f2524zyhKqkFVOX = new Object[i];
        }

        @Override // androidx.constraintlayout.core.Pools.Pool
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public boolean mo2347EcrQTnpuWeUzy(Object obj) {
            int i = this.f2523EcrQTnpuWeUzy;
            Object[] objArr = this.f2524zyhKqkFVOX;
            if (i >= objArr.length) {
                return false;
            }
            objArr[i] = obj;
            this.f2523EcrQTnpuWeUzy = i + 1;
            return true;
        }

        @Override // androidx.constraintlayout.core.Pools.Pool
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo2348ixm(Object[] objArr, int i) {
            if (i > objArr.length) {
                i = objArr.length;
            }
            for (int i2 = 0; i2 < i; i2++) {
                Object obj = objArr[i2];
                int i3 = this.f2523EcrQTnpuWeUzy;
                Object[] objArr2 = this.f2524zyhKqkFVOX;
                if (i3 < objArr2.length) {
                    objArr2[i3] = obj;
                    this.f2523EcrQTnpuWeUzy = i3 + 1;
                }
            }
        }

        @Override // androidx.constraintlayout.core.Pools.Pool
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public Object mo2349zyhKqkFVOX() {
            int i = this.f2523EcrQTnpuWeUzy;
            if (i <= 0) {
                return null;
            }
            int i2 = i - 1;
            Object[] objArr = this.f2524zyhKqkFVOX;
            Object obj = objArr[i2];
            objArr[i2] = null;
            this.f2523EcrQTnpuWeUzy = i - 1;
            return obj;
        }
    }

    private Pools() {
    }
}
