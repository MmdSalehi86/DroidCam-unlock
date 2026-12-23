package com.google.android.gms.internal.ads;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzazj extends zzazh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f28674EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f28675RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f28676ixm;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String f28677jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public String f28678oBRSAaY;

    public zzazj() {
        this.f28674EcrQTnpuWeUzy = "E";
        this.f28676ixm = -1L;
        this.f28675RSAaYb = "E";
        this.f28678oBRSAaY = "E";
        this.f28677jtfZsNJMlC = "E";
    }

    @Override // com.google.android.gms.internal.ads.zzazh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final HashMap mo30635zyhKqkFVOX() {
        HashMap map = new HashMap();
        map.put(0, this.f28674EcrQTnpuWeUzy);
        map.put(4, this.f28677jtfZsNJMlC);
        map.put(3, this.f28678oBRSAaY);
        map.put(2, this.f28675RSAaYb);
        map.put(1, Long.valueOf(this.f28676ixm));
        return map;
    }

    public zzazj(String str) {
        this.f28674EcrQTnpuWeUzy = "E";
        this.f28676ixm = -1L;
        this.f28675RSAaYb = "E";
        this.f28678oBRSAaY = "E";
        this.f28677jtfZsNJMlC = "E";
        HashMap mapM30634EcrQTnpuWeUzy = zzazh.m30634EcrQTnpuWeUzy(str);
        if (mapM30634EcrQTnpuWeUzy != null) {
            this.f28674EcrQTnpuWeUzy = mapM30634EcrQTnpuWeUzy.get(0) == null ? "E" : (String) mapM30634EcrQTnpuWeUzy.get(0);
            this.f28676ixm = mapM30634EcrQTnpuWeUzy.get(1) != null ? ((Long) mapM30634EcrQTnpuWeUzy.get(1)).longValue() : -1L;
            this.f28675RSAaYb = mapM30634EcrQTnpuWeUzy.get(2) == null ? "E" : (String) mapM30634EcrQTnpuWeUzy.get(2);
            this.f28678oBRSAaY = mapM30634EcrQTnpuWeUzy.get(3) == null ? "E" : (String) mapM30634EcrQTnpuWeUzy.get(3);
            this.f28677jtfZsNJMlC = mapM30634EcrQTnpuWeUzy.get(4) != null ? (String) mapM30634EcrQTnpuWeUzy.get(4) : "E";
        }
    }
}
