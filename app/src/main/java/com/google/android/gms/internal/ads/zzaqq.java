package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzaqq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzfi f28157EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean f28158RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzes f28159ixm = new zzes(new byte[64], 64);

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzapt f28160zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f28161jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f28162oBRSAaY;

    public zzaqq(zzapt zzaptVar, zzfi zzfiVar) {
        this.f28160zyhKqkFVOX = zzaptVar;
        this.f28157EcrQTnpuWeUzy = zzfiVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m30009EcrQTnpuWeUzy(zzet zzetVar) {
        long jM35556oBRSAaY;
        char c;
        zzes zzesVar = this.f28159ixm;
        zzetVar.m35160OXoBRSAa(zzesVar.f38179zyhKqkFVOX, 0, 3);
        zzesVar.m35122jtfZsNJMlC(0);
        zzesVar.m35118puWeUzyhK(8);
        this.f28158RSAaYb = zzesVar.m35114lCixm();
        this.f28162oBRSAaY = zzesVar.m35114lCixm();
        zzesVar.m35118puWeUzyhK(6);
        zzetVar.m35160OXoBRSAa(zzesVar.f38179zyhKqkFVOX, 0, zzesVar.m35112fZsNJMl(8));
        zzesVar.m35122jtfZsNJMlC(0);
        if (this.f28158RSAaYb) {
            zzesVar.m35118puWeUzyhK(4);
            long jM35112fZsNJMl = zzesVar.m35112fZsNJMl(3);
            zzesVar.m35118puWeUzyhK(1);
            int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(15) << 15;
            zzesVar.m35118puWeUzyhK(1);
            long jM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(15);
            zzesVar.m35118puWeUzyhK(1);
            if (this.f28161jtfZsNJMlC || !this.f28162oBRSAaY) {
                c = 30;
            } else {
                zzesVar.m35118puWeUzyhK(4);
                long jM35112fZsNJMl3 = ((long) zzesVar.m35112fZsNJMl(3)) << 30;
                zzesVar.m35118puWeUzyhK(1);
                int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(15) << 15;
                zzesVar.m35118puWeUzyhK(1);
                c = 30;
                long jM35112fZsNJMl4 = zzesVar.m35112fZsNJMl(15);
                zzesVar.m35118puWeUzyhK(1);
                this.f28157EcrQTnpuWeUzy.m35556oBRSAaY(jM35112fZsNJMl3 | ((long) iM35112fZsNJMl2) | jM35112fZsNJMl4);
                this.f28161jtfZsNJMlC = true;
            }
            jM35556oBRSAaY = this.f28157EcrQTnpuWeUzy.m35556oBRSAaY((jM35112fZsNJMl << c) | ((long) iM35112fZsNJMl) | jM35112fZsNJMl2);
        } else {
            jM35556oBRSAaY = 0;
        }
        zzapt zzaptVar = this.f28160zyhKqkFVOX;
        zzaptVar.mo29933puWeUzyh(jM35556oBRSAaY, 4);
        zzaptVar.mo29932fZsNJMlCix(zzetVar);
        zzaptVar.mo29936HgwGPDjtfZsNJMl(false);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30010zyhKqkFVOX() {
        this.f28161jtfZsNJMlC = false;
        this.f28160zyhKqkFVOX.mo29934zyhKqkFVOX();
    }
}
