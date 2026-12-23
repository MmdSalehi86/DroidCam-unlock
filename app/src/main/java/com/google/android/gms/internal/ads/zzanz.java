package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes2.dex */
public final class zzanz implements zzanl {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Inflater f27661RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzet f27663zyhKqkFVOX = new zzet();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzet f27660EcrQTnpuWeUzy = new zzet();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzany f27662ixm = new zzany();

    @Override // com.google.android.gms.internal.ads.zzanl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29772zyhKqkFVOX(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        zzet zzetVar = this.f27663zyhKqkFVOX;
        zzetVar.m35149VOXoBRSAa(bArr, i2 + i);
        zzetVar.m35156ZsNJMlCixm(i);
        if (this.f27661RSAaYb == null) {
            this.f27661RSAaYb = new Inflater();
        }
        zzet zzetVar2 = this.f27660EcrQTnpuWeUzy;
        if (zzfl.m35694RSAaYbLdHgwGP(zzetVar, zzetVar2, this.f27661RSAaYb)) {
            zzetVar.m35149VOXoBRSAa(zzetVar2.m35148EcrQTnpuWeU(), zzetVar2.m35183jtfZsNJMlC());
        }
        zzany zzanyVar = this.f27662ixm;
        zzanyVar.m29784EcrQTnpuWeUzy();
        ArrayList arrayList = new ArrayList();
        while (zzetVar.m35173LdHgwGPDjtfZsNJM() >= 3) {
            int iM35183jtfZsNJMlC = zzetVar.m35183jtfZsNJMlC();
            int iM35147zyhKq = zzetVar.m35147zyhKq();
            int iM35161YbLdHgwGPDjtfZsN = zzetVar.m35161YbLdHgwGPDjtfZsN();
            int iM35140lCixm = zzetVar.m35140lCixm() + iM35161YbLdHgwGPDjtfZsN;
            zzcx zzcxVarM29787zyhKqkFVOX = null;
            if (iM35140lCixm > iM35183jtfZsNJMlC) {
                zzetVar.m35156ZsNJMlCixm(iM35183jtfZsNJMlC);
            } else {
                if (iM35147zyhKq != 128) {
                    switch (iM35147zyhKq) {
                        case 20:
                            zzanyVar.m29786ixm(zzetVar, iM35161YbLdHgwGPDjtfZsN);
                            break;
                        case 21:
                            zzanyVar.m29785RSAaYb(zzetVar, iM35161YbLdHgwGPDjtfZsN);
                            break;
                        case 22:
                            zzanyVar.m29788oBRSAaY(zzetVar, iM35161YbLdHgwGPDjtfZsN);
                            break;
                    }
                } else {
                    zzcxVarM29787zyhKqkFVOX = zzanyVar.m29787zyhKqkFVOX();
                    zzanyVar.m29784EcrQTnpuWeUzy();
                }
                zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
            }
            if (zzcxVarM29787zyhKqkFVOX != null) {
                arrayList.add(zzcxVarM29787zyhKqkFVOX);
            }
        }
        zzdtVar.mo29002RSAaYb(new zzand(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
