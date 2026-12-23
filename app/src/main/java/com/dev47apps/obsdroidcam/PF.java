package com.dev47apps.obsdroidcam;

import com.android.billingclient.api.ixm;
import com.google.android.gms.internal.play_billing.zzbi;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzht;
import com.google.android.gms.internal.play_billing.zzhv;
import com.google.android.gms.internal.play_billing.zzhx;
import com.google.android.gms.internal.play_billing.zzhz;
import com.google.android.gms.internal.play_billing.zzia;
import com.google.android.gms.internal.play_billing.zzic;
import com.google.android.gms.internal.play_billing.zzie;
import com.google.android.gms.internal.play_billing.zzij;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class PF {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final /* synthetic */ int f17491zyhKqkFVOX = 0;

    static {
        int i = QF.f17589zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhv m18429EcrQTnpuWeUzy(zzic zzicVar, int i, ixm ixmVar, String str, zzij zzijVar) {
        try {
            zzia zziaVarM44494ZsNJMlCixm = zzie.m44494ZsNJMlCixm();
            zziaVarM44494ZsNJMlCixm.m44485xm(ixmVar.m16222ixm());
            zziaVarM44494ZsNJMlCixm.m44486OXoBRSAaYbL(ixmVar.m16223zyhKqkFVOX());
            if (ixmVar.m16221EcrQTnpuWeUzy() != 0) {
                zziaVarM44494ZsNJMlCixm.m44484ixm(ixmVar.m16221EcrQTnpuWeUzy());
            }
            if (zzicVar != null) {
                zziaVarM44494ZsNJMlCixm.m44483lCixm(zzicVar);
            }
            if (str != null) {
                zziaVarM44494ZsNJMlCixm.m44487zyhKqkFVOX(str);
            }
            zzht zzhtVarM44468Cixm = zzhv.m44468Cixm();
            zzhtVarM44468Cixm.m44460OXoBRSAaYbL(zziaVarM44494ZsNJMlCixm);
            zzhtVarM44468Cixm.m44459xm(i);
            if (!zzijVar.equals(zzij.BROADCAST_ACTION_UNSPECIFIED)) {
                zzhtVarM44468Cixm.m44461zyhKqkFVOX(zzijVar);
            }
            return (zzhv) zzhtVarM44468Cixm.m44219DjtfZs();
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to create logging payload", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzhz m18430ixm(int i, zzij zzijVar) {
        try {
            zzhx zzhxVarM44476EcrQTnpuWeU = zzhz.m44476EcrQTnpuWeU();
            zzhxVarM44476EcrQTnpuWeU.m44471lCixm(i);
            if (!zzijVar.equals(zzij.BROADCAST_ACTION_UNSPECIFIED)) {
                zzhxVarM44476EcrQTnpuWeU.m44474zyhKqkFVOX(zzijVar);
            }
            return (zzhz) zzhxVarM44476EcrQTnpuWeU.m44219DjtfZs();
        } catch (Exception e) {
            zzc.m44000zyhKq("BillingLogger", "Unable to create logging payload", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m18431zyhKqkFVOX(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            String str = exc.getClass().getSimpleName() + ":" + zzbi.m43956ixm(exc.getMessage());
            int i = zzc.f46978zyhKqkFVOX;
            return str.length() > 40 ? str.substring(0, 40) : str;
        } catch (Throwable th) {
            zzc.m44000zyhKq("BillingLogger", "Unable to get truncated exception info", th);
            return null;
        }
    }
}
