package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaot implements zzanl {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzet f27803zyhKqkFVOX = new zzet();

    @Override // com.google.android.gms.internal.ads.zzanl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29772zyhKqkFVOX(byte[] bArr, int i, int i2, zzank zzankVar, zzdt zzdtVar) {
        zzcx zzcxVarM33343OXoBRSAaYbL;
        zzet zzetVar = this.f27803zyhKqkFVOX;
        zzetVar.m35149VOXoBRSAa(bArr, i2 + i);
        zzetVar.m35156ZsNJMlCixm(i);
        ArrayList arrayList = new ArrayList();
        while (zzetVar.m35173LdHgwGPDjtfZsNJM() > 0) {
            zzgtj.m37377EcrQTnpuWeUzy(zzetVar.m35173LdHgwGPDjtfZsNJM() >= 8, "Incomplete Mp4Webvtt Top Level box header found.");
            int iM35138EcrQTnpuWeUzy = zzetVar.m35138EcrQTnpuWeUzy() - 8;
            if (zzetVar.m35138EcrQTnpuWeUzy() == 1987343459) {
                CharSequence charSequenceM29924ixm = null;
                zzcw zzcwVarM29922EcrQTnpuWeUzy = null;
                while (iM35138EcrQTnpuWeUzy > 0) {
                    zzgtj.m37377EcrQTnpuWeUzy(iM35138EcrQTnpuWeUzy >= 8, "Incomplete vtt cue box header found.");
                    int iM35138EcrQTnpuWeUzy2 = zzetVar.m35138EcrQTnpuWeUzy();
                    int iM35138EcrQTnpuWeUzy3 = zzetVar.m35138EcrQTnpuWeUzy();
                    int i3 = iM35138EcrQTnpuWeUzy - 8;
                    int i4 = iM35138EcrQTnpuWeUzy2 - 8;
                    String strM35684XoBRSAaYbLdHgw = zzfl.m35684XoBRSAaYbLdHgw(zzetVar.m35148EcrQTnpuWeU(), zzetVar.m35140lCixm(), i4);
                    zzetVar.m35152XoBRSAaYbLdHgw(i4);
                    if (iM35138EcrQTnpuWeUzy3 == 1937011815) {
                        zzcwVarM29922EcrQTnpuWeUzy = zzapc.m29922EcrQTnpuWeUzy(strM35684XoBRSAaYbLdHgw);
                    } else if (iM35138EcrQTnpuWeUzy3 == 1885436268) {
                        charSequenceM29924ixm = zzapc.m29924ixm(null, strM35684XoBRSAaYbLdHgw.trim(), Collections.EMPTY_LIST);
                    }
                    iM35138EcrQTnpuWeUzy = i3 - i4;
                }
                if (charSequenceM29924ixm == null) {
                    charSequenceM29924ixm = "";
                }
                if (zzcwVarM29922EcrQTnpuWeUzy != null) {
                    zzcwVarM29922EcrQTnpuWeUzy.m33338zyhKqkFVOX(charSequenceM29924ixm);
                    zzcxVarM33343OXoBRSAaYbL = zzcwVarM29922EcrQTnpuWeUzy.m33343OXoBRSAaYbL();
                } else {
                    Pattern pattern = zzapc.f27852zyhKqkFVOX;
                    zzapb zzapbVar = new zzapb();
                    zzapbVar.f27842ixm = charSequenceM29924ixm;
                    zzcxVarM33343OXoBRSAaYbL = zzapbVar.m29921zyhKqkFVOX().m33343OXoBRSAaYbL();
                }
                arrayList.add(zzcxVarM33343OXoBRSAaYbL);
            } else {
                zzetVar.m35152XoBRSAaYbLdHgw(iM35138EcrQTnpuWeUzy);
            }
        }
        zzdtVar.mo29002RSAaYb(new zzand(arrayList, -9223372036854775807L, -9223372036854775807L));
    }
}
