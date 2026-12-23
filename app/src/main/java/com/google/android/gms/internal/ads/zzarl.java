package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzarl {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f28235EcrQTnpuWeUzy = "video/mp2t";

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgz f28236RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzahk[] f28237ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f28238zyhKqkFVOX;

    public zzarl(List list, String str) {
        this.f28238zyhKqkFVOX = list;
        this.f28237ixm = new zzahk[list.size()];
        zzgz zzgzVar = new zzgz(new zzgy() { // from class: com.google.android.gms.internal.ads.zzark
            @Override // com.google.android.gms.internal.ads.zzgy
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo29637zyhKqkFVOX(long j, zzet zzetVar) {
                this.f28234zyhKqkFVOX.m30041ixm(j, zzetVar);
            }
        });
        this.f28236RSAaYb = zzgzVar;
        zzgzVar.m37647zyhKqkFVOX(3);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m30040EcrQTnpuWeUzy(long j, zzet zzetVar) {
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() < 9) {
            return;
        }
        int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy();
        int iM35138EcrQTnpuWeUzy2 = zzetVar.m35138EcrQTnpuWeUzy();
        int iM35147zyhKq = zzetVar.m35147zyhKq();
        if (iM35138EcrQTnpuWeUzy == 434 && iM35138EcrQTnpuWeUzy2 == 1195456820 && iM35147zyhKq == 3) {
            this.f28236RSAaYb.m37646ixm(j, zzetVar);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m30041ixm(long j, zzet zzetVar) {
        zzafl.m29353EcrQTnpuWeUzy(j, zzetVar, this.f28237ixm);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m30042zyhKqkFVOX(zzagb zzagbVar, zzarh zzarhVar) {
        int i = 0;
        while (true) {
            zzahk[] zzahkVarArr = this.f28237ixm;
            if (i >= zzahkVarArr.length) {
                return;
            }
            zzarhVar.m30037zyhKqkFVOX();
            zzahk zzahkVarMo29410EcrQTnpuWeUzy = zzagbVar.mo29410EcrQTnpuWeUzy(zzarhVar.m30034EcrQTnpuWeUzy(), 3);
            zzv zzvVar = (zzv) this.f28238zyhKqkFVOX.get(i);
            String str = zzvVar.f44838EcrQTnpuWeU;
            boolean z = true;
            if (!"application/cea-608".equals(str) && !"application/cea-708".equals(str)) {
                z = false;
            }
            zzgtj.m37390jtfZsNJMlC(z, "Invalid closed caption MIME type provided: %s", str);
            zzt zztVar = new zzt();
            zztVar.m40843VOXoBRSAa(zzarhVar.m30036ixm());
            zztVar.m40897oBRSAaYb(this.f28235EcrQTnpuWeUzy);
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
}
