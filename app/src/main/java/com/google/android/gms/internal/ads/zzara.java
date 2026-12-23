package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzara implements zzaqt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ zzard f28197EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzes f28198zyhKqkFVOX;

    public zzara(zzard zzardVar) {
        Objects.requireNonNull(zzardVar);
        this.f28197EcrQTnpuWeUzy = zzardVar;
        this.f28198zyhKqkFVOX = new zzes(new byte[4], 4);
    }

    @Override // com.google.android.gms.internal.ads.zzaqt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo29993EcrQTnpuWeUzy(zzet zzetVar) {
        if (zzetVar.m35147zyhKq() == 0 && (zzetVar.m35147zyhKq() & 128) != 0) {
            zzetVar.m35152XoBRSAaYbLdHgw(6);
            int iM35173LdHgwGPDjtfZsNJM = zzetVar.m35173LdHgwGPDjtfZsNJM() / 4;
            for (int i = 0; i < iM35173LdHgwGPDjtfZsNJM; i++) {
                zzes zzesVar = this.f28198zyhKqkFVOX;
                zzetVar.m35155eUzyhK(zzesVar, 4);
                int iM35112fZsNJMl = zzesVar.m35112fZsNJMl(16);
                zzesVar.m35118puWeUzyhK(3);
                if (iM35112fZsNJMl == 0) {
                    zzesVar.m35118puWeUzyhK(13);
                } else {
                    int iM35112fZsNJMl2 = zzesVar.m35112fZsNJMl(13);
                    zzard zzardVar = this.f28197EcrQTnpuWeUzy;
                    if (zzardVar.m30024fZsNJMl().get(iM35112fZsNJMl2) == null) {
                        zzardVar.m30024fZsNJMl().put(iM35112fZsNJMl2, new zzaqu(new zzarb(zzardVar, iM35112fZsNJMl2)));
                        zzardVar.m30026RSAaYbLdHgwGP(zzardVar.m30031zyhKq() + 1);
                    }
                }
            }
            this.f28197EcrQTnpuWeUzy.m30024fZsNJMl().remove(0);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaqt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29994zyhKqkFVOX(zzfi zzfiVar, zzagb zzagbVar, zzarh zzarhVar) {
    }
}
