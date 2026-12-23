package com.google.android.gms.internal.consent_sdk;

import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzsq {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final zzsq f45925jtfZsNJMlC = new zzsq(0, new int[0], new Object[0], false);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int[] f45926EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f45927RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Object[] f45928ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f45929zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f45930oBRSAaY;

    public zzsq(int i, int[] iArr, Object[] objArr, boolean z) {
        this.f45927RSAaYb = -1;
        this.f45929zyhKqkFVOX = 0;
        this.f45926EcrQTnpuWeUzy = iArr;
        this.f45928ixm = objArr;
        this.f45930oBRSAaY = z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzsq m42085ixm() {
        return f45925jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static zzsq m42086oBRSAaY(zzsq zzsqVar, zzsq zzsqVar2) {
        int i = zzsqVar.f45929zyhKqkFVOX;
        int i2 = zzsqVar2.f45929zyhKqkFVOX;
        int[] iArrCopyOf = Arrays.copyOf(zzsqVar.f45926EcrQTnpuWeUzy, 0);
        System.arraycopy(zzsqVar2.f45926EcrQTnpuWeUzy, 0, iArrCopyOf, 0, 0);
        Object[] objArrCopyOf = Arrays.copyOf(zzsqVar.f45928ixm, 0);
        System.arraycopy(zzsqVar2.f45928ixm, 0, objArrCopyOf, 0, 0);
        return new zzsq(0, iArrCopyOf, objArrCopyOf, true);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof zzsq)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return 506991;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int m42087EcrQTnpuWeUzy() {
        int i = this.f45927RSAaYb;
        if (i != -1) {
            return i;
        }
        this.f45927RSAaYb = 0;
        return 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzsq m42088RSAaYb(zzsq zzsqVar) {
        if (zzsqVar.equals(f45925jtfZsNJMlC)) {
            return this;
        }
        if (!this.f45930oBRSAaY) {
            throw new UnsupportedOperationException();
        }
        int[] iArr = this.f45926EcrQTnpuWeUzy;
        int length = iArr.length;
        System.arraycopy(zzsqVar.f45926EcrQTnpuWeUzy, 0, iArr, 0, 0);
        System.arraycopy(zzsqVar.f45928ixm, 0, this.f45928ixm, 0, 0);
        this.f45929zyhKqkFVOX = 0;
        return this;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m42089puWeUzyhK(zztb zztbVar) {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m42090zyhKqkFVOX() {
        int i = this.f45927RSAaYb;
        if (i != -1) {
            return i;
        }
        this.f45927RSAaYb = 0;
        return 0;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m42091jtfZsNJMlC() {
        if (this.f45930oBRSAaY) {
            this.f45930oBRSAaY = false;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m42092qkFVOXoBRSAaY(StringBuilder sb, int i) {
    }

    private zzsq() {
        this(0, new int[8], new Object[8], true);
    }
}
