package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzamw extends zzamz {

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f27526zyhKq;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final byte[] f27525RSAaYbLdHgwGP = {79, 112, 117, 115, 72, 101, 97, 100};

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static final byte[] f27524EcrQTnpuWeU = {79, 112, 117, 115, 84, 97, 103, 115};

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m29755fZsNJMl(zzet zzetVar) {
        return m29756YbLdHgwGPDjtfZsN(zzetVar, f27525RSAaYbLdHgwGP);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m29756YbLdHgwGPDjtfZsN(zzet zzetVar, byte[] bArr) {
        if (zzetVar.m35173LdHgwGPDjtfZsNJM() < 8) {
            return false;
        }
        int iM35140lCixm = zzetVar.m35140lCixm();
        byte[] bArr2 = new byte[8];
        zzetVar.m35160OXoBRSAa(bArr2, 0, 8);
        zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final long mo29742EcrQTnpuWeUzy(zzet zzetVar) {
        return m29759puWeUzyhK(zzgv.m37440RSAaYb(zzetVar.m35148EcrQTnpuWeU()));
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo29743ixm(zzet zzetVar, long j, zzamx zzamxVar) {
        if (m29756YbLdHgwGPDjtfZsN(zzetVar, f27525RSAaYbLdHgwGP)) {
            byte[] bArrCopyOf = Arrays.copyOf(zzetVar.m35148EcrQTnpuWeU(), zzetVar.m35183jtfZsNJMlC());
            int i = bArrCopyOf[9] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            List listM37444zyhKqkFVOX = zzgv.m37444zyhKqkFVOX(bArrCopyOf);
            if (zzamxVar.f27528zyhKqkFVOX != null) {
                return true;
            }
            zzt zztVar = new zzt();
            zztVar.m40897oBRSAaYb("audio/ogg");
            zztVar.m40864xm("audio/opus");
            zztVar.m40884qkFVOXoBRSAaY(i);
            zztVar.m40871puWeUzyhK(48000);
            zztVar.m40875sNJMlC(listM37444zyhKqkFVOX);
            zzamxVar.f27528zyhKqkFVOX = zztVar.m40858RSAaYbLdHgwGP();
            return true;
        }
        if (!m29756YbLdHgwGPDjtfZsN(zzetVar, f27524EcrQTnpuWeU)) {
            zzamxVar.f27528zyhKqkFVOX.getClass();
            return false;
        }
        zzamxVar.f27528zyhKqkFVOX.getClass();
        if (this.f27526zyhKq) {
            return true;
        }
        this.f27526zyhKq = true;
        zzetVar.m35152XoBRSAaYbLdHgw(8);
        zzap zzapVarM29461EcrQTnpuWeUzy = zzahm.m29461EcrQTnpuWeUzy(zzgwm.m37564hKqkFVOX(zzhe.m37901EcrQTnpuWeUzy(zzetVar, false, false).f42057zyhKqkFVOX));
        if (zzapVarM29461EcrQTnpuWeUzy == null) {
            return true;
        }
        zzt zztVarM41078zyhKqkFVOX = zzamxVar.f27528zyhKqkFVOX.m41078zyhKqkFVOX();
        zztVarM41078zyhKqkFVOX.m40832x30d4d93a(zzapVarM29461EcrQTnpuWeUzy.m29918jtfZsNJMlC(zzamxVar.f27528zyhKqkFVOX.f44833DjtfZs));
        zzamxVar.f27528zyhKqkFVOX = zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzamz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29744zyhKqkFVOX(boolean z) {
        super.mo29744zyhKqkFVOX(z);
        if (z) {
            this.f27526zyhKq = false;
        }
    }
}
