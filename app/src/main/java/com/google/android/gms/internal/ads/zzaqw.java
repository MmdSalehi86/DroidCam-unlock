package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaqw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f28181EcrQTnpuWeUzy = "video/mp2t";

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgz f28182RSAaYb = new zzgz(new zzgy() { // from class: com.google.android.gms.internal.ads.zzaqv
        @Override // com.google.android.gms.internal.ads.zzgy
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final /* synthetic */ void mo29637zyhKqkFVOX(long j, zzet zzetVar) {
            this.f28180zyhKqkFVOX.m30015jtfZsNJMlC(j, zzetVar);
        }
    });

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzahk[] f28183ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f28184zyhKqkFVOX;

    public zzaqw(List list, String str) {
        this.f28184zyhKqkFVOX = list;
        this.f28183ixm = new zzahk[list.size()];
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m30011EcrQTnpuWeUzy(int i) {
        this.f28182RSAaYb.m37647zyhKqkFVOX(i);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m30012RSAaYb() {
        this.f28182RSAaYb.m37649oBRSAaY();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m30013ixm(long j, zzet zzetVar) {
        this.f28182RSAaYb.m37646ixm(j, zzetVar);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30014zyhKqkFVOX(zzagb zzagbVar, zzarh zzarhVar) {
        int i = 0;
        while (true) {
            zzahk[] zzahkVarArr = this.f28183ixm;
            if (i >= zzahkVarArr.length) {
                return;
            }
            zzarhVar.m30037zyhKqkFVOX();
            zzahk zzahkVarMo29410EcrQTnpuWeUzy = zzagbVar.mo29410EcrQTnpuWeUzy(zzarhVar.m30034EcrQTnpuWeUzy(), 3);
            zzv zzvVar = (zzv) this.f28184zyhKqkFVOX.get(i);
            String str = zzvVar.f44838EcrQTnpuWeU;
            boolean z = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                z = false;
            }
            zzgtj.m37390jtfZsNJMlC(z, "Invalid closed caption MIME type provided: %s", str);
            String strM30036ixm = zzvVar.f44860zyhKqkFVOX;
            if (strM30036ixm == null) {
                strM30036ixm = zzarhVar.m30036ixm();
            }
            zzt zztVar = new zzt();
            zztVar.m40843VOXoBRSAa(strM30036ixm);
            zztVar.m40897oBRSAaYb(this.f28181EcrQTnpuWeUzy);
            zztVar.m40864xm(str);
            zztVar.m40823RSAaYbLdHg(zzvVar.f44870oBRSAaY);
            zztVar.m40837Cixm(zzvVar.f44835RSAaYb);
            zztVar.m40825DjtfZs(zzvVar.f44858YbLdHgw);
            zztVar.m40875sNJMlC(zzvVar.f44850DjtfZsNJMl);
            zzahkVarMo29410EcrQTnpuWeUzy.mo29390puWeUzyhK(zztVar.m40858RSAaYbLdHgwGP());
            zzahkVarArr[i] = zzahkVarMo29410EcrQTnpuWeUzy;
            i++;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m30015jtfZsNJMlC(long j, zzet zzetVar) {
        zzafl.m29355zyhKqkFVOX(j, zzetVar, this.f28183ixm);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m30016oBRSAaY() {
        this.f28182RSAaYb.m37649oBRSAaY();
    }
}
