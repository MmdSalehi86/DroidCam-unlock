package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class zzgwg extends zzgwh {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f41857EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f41858ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Object[] f41859zyhKqkFVOX;

    public zzgwg(int i) {
        zzgvi.m37466EcrQTnpuWeUzy(i, "initialCapacity");
        this.f41859zyhKqkFVOX = new Object[i];
        this.f41857EcrQTnpuWeUzy = 0;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m37534RSAaYb(Object[] objArr, int i) {
        zzgyf.m37627zyhKqkFVOX(objArr, 2);
        m37537jtfZsNJMlC(2);
        System.arraycopy(objArr, 0, this.f41859zyhKqkFVOX, this.f41857EcrQTnpuWeUzy, 2);
        this.f41857EcrQTnpuWeUzy += 2;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgwg m37535ixm(Object obj) {
        obj.getClass();
        m37537jtfZsNJMlC(1);
        Object[] objArr = this.f41859zyhKqkFVOX;
        int i = this.f41857EcrQTnpuWeUzy;
        this.f41857EcrQTnpuWeUzy = i + 1;
        objArr[i] = obj;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgwh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ zzgwh mo37536zyhKqkFVOX(Object obj) {
        throw null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m37537jtfZsNJMlC(int i) {
        int length = this.f41859zyhKqkFVOX.length;
        int iM37539EcrQTnpuWeUzy = zzgwh.m37539EcrQTnpuWeUzy(length, this.f41857EcrQTnpuWeUzy + i);
        if (iM37539EcrQTnpuWeUzy > length || this.f41858ixm) {
            this.f41859zyhKqkFVOX = Arrays.copyOf(this.f41859zyhKqkFVOX, iM37539EcrQTnpuWeUzy);
            this.f41858ixm = false;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzgwh m37538oBRSAaY(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            m37537jtfZsNJMlC(collection.size());
            if (collection instanceof zzgwi) {
                this.f41857EcrQTnpuWeUzy = ((zzgwi) collection).mo37544zyhKq(this.f41859zyhKqkFVOX, this.f41857EcrQTnpuWeUzy);
                return this;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            mo37536zyhKqkFVOX(it.next());
        }
        return this;
    }
}
