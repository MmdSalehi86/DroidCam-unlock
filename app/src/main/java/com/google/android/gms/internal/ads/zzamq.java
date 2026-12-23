package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zzamq extends zzamz {

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public zzamp f27507RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public zzagl f27508zyhKq;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m29741fZsNJMl(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long mo29742EcrQTnpuWeUzy(zzet zzetVar) {
        if (!m29741fZsNJMl(zzetVar.m35148EcrQTnpuWeU())) {
            return -1L;
        }
        int i = (zzetVar.m35148EcrQTnpuWeU()[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4;
        if (i == 6) {
            zzetVar.m35152XoBRSAaYbLdHgw(4);
            zzetVar.m35162RSAaYbLdHgwGP();
        } else if (i == 7) {
            i = 7;
            zzetVar.m35152XoBRSAaYbLdHgw(4);
            zzetVar.m35162RSAaYbLdHgwGP();
        }
        int iM29421ixm = zzagg.m29421ixm(zzetVar, i);
        zzetVar.m35156ZsNJMlCixm(0);
        return iM29421ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean mo29743ixm(zzet zzetVar, long j, zzamx zzamxVar) {
        byte[] bArrM35148EcrQTnpuWeU = zzetVar.m35148EcrQTnpuWeU();
        zzagl zzaglVar = this.f27508zyhKq;
        if (zzaglVar == null) {
            zzagl zzaglVar2 = new zzagl(bArrM35148EcrQTnpuWeU, 17);
            this.f27508zyhKq = zzaglVar2;
            zzt zztVarM41078zyhKqkFVOX = zzaglVar2.m29431ixm(Arrays.copyOfRange(bArrM35148EcrQTnpuWeU, 9, zzetVar.m35183jtfZsNJMlC()), null).m41078zyhKqkFVOX();
            zztVarM41078zyhKqkFVOX.m40897oBRSAaYb("audio/ogg");
            zzamxVar.f27528zyhKqkFVOX = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
            return true;
        }
        if ((bArrM35148EcrQTnpuWeU[0] & 127) == 3) {
            zzagk zzagkVarM29424ixm = zzagi.m29424ixm(zzetVar);
            zzagl zzaglVarM29433oBRSAaY = zzaglVar.m29433oBRSAaY(zzagkVarM29424ixm);
            this.f27508zyhKq = zzaglVarM29433oBRSAaY;
            this.f27507RSAaYbLdHgwGP = new zzamp(zzaglVarM29433oBRSAaY, zzagkVarM29424ixm);
            return true;
        }
        if (!m29741fZsNJMl(bArrM35148EcrQTnpuWeU)) {
            return true;
        }
        zzamp zzampVar = this.f27507RSAaYbLdHgwGP;
        if (zzampVar != null) {
            zzampVar.m29740zyhKqkFVOX(j);
            zzamxVar.f27527EcrQTnpuWeUzy = this.f27507RSAaYbLdHgwGP;
        }
        zzamxVar.f27528zyhKqkFVOX.getClass();
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo29744zyhKqkFVOX(boolean z) {
        super.mo29744zyhKqkFVOX(z);
        if (z) {
            this.f27508zyhKq = null;
            this.f27507RSAaYbLdHgwGP = null;
        }
    }
}
