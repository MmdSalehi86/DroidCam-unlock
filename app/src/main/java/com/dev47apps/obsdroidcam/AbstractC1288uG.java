package com.dev47apps.obsdroidcam;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzm;
import com.google.android.gms.ads.nonagon.signalgeneration.zzv;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbkj;
import com.google.android.gms.internal.ads.zzfpw;
import com.google.android.gms.internal.ads.zzfpy;
import com.google.android.gms.internal.ads.zzfqf;
import com.google.android.gms.internal.ads.zzfqj;
import com.google.android.gms.internal.ads.zzfqz;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.uG, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract /* synthetic */ class AbstractC1288uG {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzfpw m21583EcrQTnpuWeUzy(Context context, int i, int i2, zzm zzmVar) {
        zzfpw zzfpwVarM21584zyhKqkFVOX = m21584zyhKqkFVOX(context, i);
        if (zzfpwVarM21584zyhKqkFVOX instanceof zzfpy) {
            zzfpwVarM21584zyhKqkFVOX.mo35929zyhKqkFVOX();
            zzfpwVarM21584zyhKqkFVOX.mo35932qkFVOXoBRSAaY(i2);
            zzfpwVarM21584zyhKqkFVOX.mo35931jtfZsNJMlC(zzv.m27728RSAaYb(zzmVar.f24157eUzyhK));
            String str = zzmVar.f24149OXoBRS;
            if (zzfqf.m35985zyhKqkFVOX(str)) {
                zzfpwVarM21584zyhKqkFVOX.mo35925sNJMlCixm(str);
            }
        }
        return zzfpwVarM21584zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzfpw m21584zyhKqkFVOX(Context context, int i) {
        boolean zBooleanValue;
        if (zzfqj.m35999zyhKqkFVOX()) {
            int i2 = i - 2;
            if (i2 == 20 || i2 == 21) {
                zBooleanValue = ((Boolean) zzbkj.f30504oBRSAaY.m31482oBRSAaY()).booleanValue();
            } else if (i2 != 110) {
                switch (i2) {
                    case 2:
                    case 3:
                    case 6:
                    case 7:
                    case 8:
                        zBooleanValue = ((Boolean) zzbkj.f30502ixm.m31482oBRSAaY()).booleanValue();
                        break;
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                        zBooleanValue = ((Boolean) zzbkj.f30501RSAaYb.m31482oBRSAaY()).booleanValue();
                        break;
                    case 5:
                        zBooleanValue = ((Boolean) zzbkj.f30500EcrQTnpuWeUzy.m31482oBRSAaY()).booleanValue();
                        break;
                }
            } else {
                zBooleanValue = ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29738RSAaYbLdHg)).booleanValue();
            }
            if (zBooleanValue) {
                return new zzfpy(context, i);
            }
        }
        return new zzfqz();
    }
}
