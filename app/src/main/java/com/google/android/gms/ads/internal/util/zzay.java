package com.google.android.gms.ads.internal.util;

import android.content.Context;
import com.google.android.gms.internal.ads.zzata;
import com.google.android.gms.internal.ads.zzate;
import com.google.android.gms.internal.ads.zzath;
import com.google.android.gms.internal.ads.zzatn;
import com.google.android.gms.internal.ads.zzats;
import com.google.android.gms.internal.ads.zzatt;
import com.google.android.gms.internal.ads.zzaua;
import com.google.android.gms.internal.ads.zzauf;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbro;
import com.google.android.gms.internal.ads.zzfzk;
import java.io.File;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class zzay extends zzatt {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f24447ixm;

    public zzay(Context context, zzats zzatsVar) {
        super(zzatsVar);
        this.f24447ixm = context;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzath m27121EcrQTnpuWeUzy(Context context) {
        zzath zzathVar = new zzath(new zzaua(new File(zzfzk.m36617zyhKqkFVOX().mo36618zyhKqkFVOX(context.getCacheDir(), "admob_volley")), 20971520), new zzay(context, new zzauf(null, null)), 4);
        zzathVar.m30156zyhKqkFVOX();
        return zzathVar;
    }

    @Override // com.google.android.gms.internal.ads.zzatt, com.google.android.gms.internal.ads.zzasx
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzata mo27122zyhKqkFVOX(zzate zzateVar) throws zzatn {
        if (zzateVar.m30143zyhKqkFVOX() == 0) {
            if (Pattern.matches((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30113LdHgwGPDjtfZsNJMl), zzateVar.m30130DjtfZs())) {
                Context context = this.f24447ixm;
                com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
                if (com.google.android.gms.ads.internal.util.client.zzf.m27000ZsNJMlCixm(context, 13400000)) {
                    zzata zzataVarMo27122zyhKqkFVOX = new zzbro(context).mo27122zyhKqkFVOX(zzateVar);
                    if (zzataVarMo27122zyhKqkFVOX != null) {
                        zze.m27209YbLdHgwGPDjtfZsN("Got gmscore asset response: ".concat(String.valueOf(zzateVar.m30130DjtfZs())));
                        return zzataVarMo27122zyhKqkFVOX;
                    }
                    zze.m27209YbLdHgwGPDjtfZsN("Failed to get gmscore asset response: ".concat(String.valueOf(zzateVar.m30130DjtfZs())));
                }
            }
        }
        return super.mo27122zyhKqkFVOX(zzateVar);
    }
}
