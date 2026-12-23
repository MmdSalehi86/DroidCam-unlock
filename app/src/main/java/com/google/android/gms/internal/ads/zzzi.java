package com.google.android.gms.internal.ads;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
final class zzzi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SparseArray f45277EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzdt f45278ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f45279zyhKqkFVOX;

    public zzzi() {
        this(new zzdt() { // from class: com.google.android.gms.internal.ads.zzzh
            @Override // com.google.android.gms.internal.ads.zzdt
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ void mo29002RSAaYb(Object obj) {
            }
        });
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m41375EcrQTnpuWeUzy(int i, Object obj) {
        if (this.f45279zyhKqkFVOX == -1) {
            zzgtj.m37382lCixm(this.f45277EcrQTnpuWeUzy.size() == 0);
            this.f45279zyhKqkFVOX = 0;
        }
        SparseArray sparseArray = this.f45277EcrQTnpuWeUzy;
        if (sparseArray.size() > 0) {
            int iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
            zzgtj.m37387zyhKqkFVOX(i >= iKeyAt);
            if (iKeyAt == i) {
                this.f45278ixm.mo29002RSAaYb(sparseArray.valueAt(sparseArray.size() - 1));
            }
        }
        sparseArray.append(i, obj);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m41376RSAaYb(int i) {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.f45277EcrQTnpuWeUzy;
            if (i2 >= sparseArray.size() - 1) {
                return;
            }
            int i3 = i2 + 1;
            if (i < sparseArray.keyAt(i3)) {
                return;
            }
            this.f45278ixm.mo29002RSAaYb(sparseArray.valueAt(i2));
            sparseArray.removeAt(i2);
            int i4 = this.f45279zyhKqkFVOX;
            if (i4 > 0) {
                this.f45279zyhKqkFVOX = i4 - 1;
            }
            i2 = i3;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Object m41377ixm() {
        SparseArray sparseArray = this.f45277EcrQTnpuWeUzy;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Object m41378zyhKqkFVOX(int i) {
        SparseArray sparseArray;
        if (this.f45279zyhKqkFVOX == -1) {
            this.f45279zyhKqkFVOX = 0;
        }
        while (true) {
            int i2 = this.f45279zyhKqkFVOX;
            if (i2 <= 0 || i >= this.f45277EcrQTnpuWeUzy.keyAt(i2)) {
                break;
            }
            this.f45279zyhKqkFVOX--;
        }
        while (true) {
            int i3 = this.f45279zyhKqkFVOX;
            sparseArray = this.f45277EcrQTnpuWeUzy;
            if (i3 >= sparseArray.size() - 1 || i < sparseArray.keyAt(this.f45279zyhKqkFVOX + 1)) {
                break;
            }
            this.f45279zyhKqkFVOX++;
        }
        return sparseArray.valueAt(this.f45279zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m41379jtfZsNJMlC() {
        return this.f45277EcrQTnpuWeUzy.size() == 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m41380oBRSAaY() {
        int i = 0;
        while (true) {
            SparseArray sparseArray = this.f45277EcrQTnpuWeUzy;
            if (i >= sparseArray.size()) {
                this.f45279zyhKqkFVOX = -1;
                sparseArray.clear();
                return;
            } else {
                this.f45278ixm.mo29002RSAaYb(sparseArray.valueAt(i));
                i++;
            }
        }
    }

    public zzzi(zzdt zzdtVar) {
        this.f45277EcrQTnpuWeUzy = new SparseArray();
        this.f45278ixm = zzdtVar;
        this.f45279zyhKqkFVOX = -1;
    }
}
