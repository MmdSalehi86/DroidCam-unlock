package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaqu implements zzari {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f28174EcrQTnpuWeUzy = new zzet(32);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f28175RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f28176ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzaqt f28177zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f28178jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f28179oBRSAaY;

    public zzaqu(zzaqt zzaqtVar) {
        this.f28177zyhKqkFVOX = zzaqtVar;
    }

    @Override // com.google.android.gms.internal.ads.zzari
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo29995EcrQTnpuWeUzy() {
        this.f28178jtfZsNJMlC = true;
    }

    @Override // com.google.android.gms.internal.ads.zzari
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo29997ixm(zzet zzetVar, int i) {
        int iM35140lCixm;
        int i2 = i & 1;
        if (i2 != 0) {
            iM35140lCixm = zzetVar.m35140lCixm() + zzetVar.m35147zyhKq();
        } else {
            iM35140lCixm = -1;
        }
        if (this.f28178jtfZsNJMlC) {
            if (i2 == 0) {
                return;
            }
            this.f28178jtfZsNJMlC = false;
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            this.f28175RSAaYb = 0;
        }
        while (zzetVar.m35173LdHgwGPDjtfZsNJM() > 0) {
            int i3 = this.f28175RSAaYb;
            if (i3 < 3) {
                if (i3 == 0) {
                    int iM35147zyhKq = zzetVar.m35147zyhKq();
                    zzetVar.m35156ZsNJMlCixm(zzetVar.m35140lCixm() - 1);
                    if (iM35147zyhKq == 255) {
                        this.f28178jtfZsNJMlC = true;
                        return;
                    }
                }
                int iMin = Math.min(zzetVar.m35173LdHgwGPDjtfZsNJM(), 3 - this.f28175RSAaYb);
                zzet zzetVar2 = this.f28174EcrQTnpuWeUzy;
                zzetVar.m35160OXoBRSAa(zzetVar2.m35148EcrQTnpuWeU(), this.f28175RSAaYb, iMin);
                int i4 = this.f28175RSAaYb + iMin;
                this.f28175RSAaYb = i4;
                if (i4 == 3) {
                    zzetVar2.m35156ZsNJMlCixm(0);
                    zzetVar2.m35153zyhKqkFVO(3);
                    zzetVar2.m35152XoBRSAaYbLdHgw(1);
                    int iM35147zyhKq2 = zzetVar2.m35147zyhKq();
                    boolean z = (iM35147zyhKq2 & 128) != 0;
                    int iM35147zyhKq3 = zzetVar2.m35147zyhKq();
                    this.f28179oBRSAaY = z;
                    this.f28176ixm = (((iM35147zyhKq2 & 15) << 8) | iM35147zyhKq3) + 3;
                    int iM35165Cixm = zzetVar2.m35165Cixm();
                    int i5 = this.f28176ixm;
                    if (iM35165Cixm < i5) {
                        int iM35165Cixm2 = zzetVar2.m35165Cixm();
                        zzetVar2.m35151RSAaY(Math.min(4098, Math.max(i5, iM35165Cixm2 + iM35165Cixm2)));
                    }
                }
            } else {
                int iMin2 = Math.min(zzetVar.m35173LdHgwGPDjtfZsNJM(), this.f28176ixm - this.f28175RSAaYb);
                zzet zzetVar3 = this.f28174EcrQTnpuWeUzy;
                zzetVar.m35160OXoBRSAa(zzetVar3.m35148EcrQTnpuWeU(), this.f28175RSAaYb, iMin2);
                int i6 = this.f28175RSAaYb + iMin2;
                this.f28175RSAaYb = i6;
                int i7 = this.f28176ixm;
                if (i6 != i7) {
                    continue;
                } else {
                    if (!this.f28179oBRSAaY) {
                        zzetVar3.m35153zyhKqkFVO(i7);
                    } else {
                        if (zzfl.m35674fZsNJMl(zzetVar3.m35148EcrQTnpuWeU(), 0, i7, -1) != 0) {
                            this.f28178jtfZsNJMlC = true;
                            return;
                        }
                        zzetVar3.m35153zyhKqkFVO(this.f28176ixm - 4);
                    }
                    zzetVar3.m35156ZsNJMlCixm(0);
                    this.f28177zyhKqkFVOX.mo29993EcrQTnpuWeUzy(zzetVar3);
                    this.f28175RSAaYb = 0;
                }
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzari
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29998zyhKqkFVOX(zzfi zzfiVar, zzagb zzagbVar, zzarh zzarhVar) {
        this.f28177zyhKqkFVOX.mo29994zyhKqkFVOX(zzfiVar, zzagbVar, zzarhVar);
        this.f28178jtfZsNJMlC = true;
    }
}
