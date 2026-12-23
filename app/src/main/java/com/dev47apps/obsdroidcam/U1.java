package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes3.dex */
public final class U1 {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final T1 f17841EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final V1 f17842zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zyhKqkFVOX f17840ixm = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final U1 f17839RSAaYb = new U1(null, null);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.U1$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public /* synthetic */ class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f17843zyhKqkFVOX;

        static {
            int[] iArr = new int[V1.values().length];
            try {
                iArr[V1.INVARIANT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[V1.IN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[V1.OUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17843zyhKqkFVOX = iArr;
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.U1$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final U1 m18928zyhKqkFVOX(T1 t1) {
            N.m18278jtfZsNJMlC(t1, "type");
            return new U1(V1.INVARIANT, t1);
        }

        public zyhKqkFVOX() {
        }
    }

    public U1(V1 v1, T1 t1) {
        String str;
        this.f17842zyhKqkFVOX = v1;
        this.f17841EcrQTnpuWeUzy = t1;
        if ((v1 == null) == (t1 == null)) {
            return;
        }
        if (v1 == null) {
            str = "Star projection must have no type specified.";
        } else {
            str = "The projection variance " + v1 + " requires type to be specified.";
        }
        throw new IllegalArgumentException(str.toString());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U1)) {
            return false;
        }
        U1 u1 = (U1) obj;
        return this.f17842zyhKqkFVOX == u1.f17842zyhKqkFVOX && N.m18265EcrQTnpuWeUzy(this.f17841EcrQTnpuWeUzy, u1.f17841EcrQTnpuWeUzy);
    }

    public int hashCode() {
        V1 v1 = this.f17842zyhKqkFVOX;
        int iHashCode = (v1 == null ? 0 : v1.hashCode()) * 31;
        T1 t1 = this.f17841EcrQTnpuWeUzy;
        return iHashCode + (t1 != null ? t1.hashCode() : 0);
    }

    public String toString() {
        V1 v1 = this.f17842zyhKqkFVOX;
        int i = v1 == null ? -1 : EcrQTnpuWeUzy.f17843zyhKqkFVOX[v1.ordinal()];
        if (i == -1) {
            return "*";
        }
        if (i == 1) {
            return String.valueOf(this.f17841EcrQTnpuWeUzy);
        }
        if (i == 2) {
            return "in " + this.f17841EcrQTnpuWeUzy;
        }
        if (i != 3) {
            throw new C0572ea();
        }
        return "out " + this.f17841EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final V1 m18926EcrQTnpuWeUzy() {
        return this.f17842zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final T1 m18927zyhKqkFVOX() {
        return this.f17841EcrQTnpuWeUzy;
    }
}
