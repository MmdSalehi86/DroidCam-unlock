package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgwo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f41869EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzgwn f41870ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Object[] f41871zyhKqkFVOX;

    public zzgwo() {
        this(4);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgwo m37567EcrQTnpuWeUzy(Iterable iterable) {
        if (iterable instanceof Collection) {
            m37572oBRSAaY(this.f41869EcrQTnpuWeUzy + ((Collection) iterable).size());
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            m37570zyhKqkFVOX(entry.getKey(), entry.getValue());
        }
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgwp m37568RSAaYb() {
        return m37571jtfZsNJMlC(false);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgwp m37569ixm() {
        return m37571jtfZsNJMlC(true);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgwo m37570zyhKqkFVOX(Object obj, Object obj2) {
        m37572oBRSAaY(this.f41869EcrQTnpuWeUzy + 1);
        zzgvi.m37467zyhKqkFVOX(obj, obj2);
        Object[] objArr = this.f41871zyhKqkFVOX;
        int i = this.f41869EcrQTnpuWeUzy;
        int i2 = i + i;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        this.f41869EcrQTnpuWeUzy = i + 1;
        return this;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgwp m37571jtfZsNJMlC(boolean z) {
        zzgwn zzgwnVar;
        zzgwn zzgwnVar2;
        if (z && (zzgwnVar2 = this.f41870ixm) != null) {
            throw zzgwnVar2.m37566zyhKqkFVOX();
        }
        zzgym zzgymVarM37633YbLdHgwGPDjtfZsN = zzgym.m37633YbLdHgwGPDjtfZsN(this.f41869EcrQTnpuWeUzy, this.f41871zyhKqkFVOX, this);
        if (!z || (zzgwnVar = this.f41870ixm) == null) {
            return zzgymVarM37633YbLdHgwGPDjtfZsN;
        }
        throw zzgwnVar.m37566zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m37572oBRSAaY(int i) {
        Object[] objArr = this.f41871zyhKqkFVOX;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.f41871zyhKqkFVOX = Arrays.copyOf(objArr, zzgwh.m37539EcrQTnpuWeUzy(length, i2));
        }
    }

    public zzgwo(int i) {
        this.f41871zyhKqkFVOX = new Object[i + i];
        this.f41869EcrQTnpuWeUzy = 0;
    }
}
