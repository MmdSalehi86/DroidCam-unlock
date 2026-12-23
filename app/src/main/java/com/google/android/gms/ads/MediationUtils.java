package com.google.android.gms.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.internal.ads.zzbiq;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class MediationUtils {
    /* JADX WARN: Code duplicated, block: B:37:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e5 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static AdSize m26419zyhKqkFVOX(Context context, AdSize adSize, List list) {
        AdSize adSize2 = null;
        if (list != null && adSize != null) {
            if (!adSize.m26391lCixm() && !adSize.m26393qkFVOXoB()) {
                float f = context.getResources().getDisplayMetrics().density;
                adSize = new AdSize(Math.round(adSize.m26400oBRSAaY(context) / f), Math.round(adSize.m26386EcrQTnpuWeUzy(context) / f));
            }
            float fFloatValue = ((Float) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30079dHgwGPDjtfZsNJ)).floatValue();
            float fFloatValue2 = ((Float) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29525RSAaYbLdHgwGP)).floatValue();
            int iIntValue = ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29560xdb0aabe6)).intValue();
            int iIntValue2 = ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30340oBRSAaYbLdHgwGPD)).intValue();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdSize adSize3 = (AdSize) it.next();
                if (adSize3 != null) {
                    int iM26388RSAaYb = adSize.m26388RSAaYb();
                    int iM26388RSAaYb2 = adSize3.m26388RSAaYb();
                    int iM26395zyhKqkFVOX = adSize.m26395zyhKqkFVOX();
                    int iM26395zyhKqkFVOX2 = adSize3.m26395zyhKqkFVOX();
                    if ((iM26388RSAaYb * fFloatValue) - iM26388RSAaYb2 <= 1.0E-6f && iM26388RSAaYb >= iM26388RSAaYb2) {
                        if (adSize.m26393qkFVOXoB()) {
                            int iM26392RSAaYbLdHgwGP = adSize.m26392RSAaYbLdHgwGP();
                            if (iIntValue <= iM26388RSAaYb2 && iIntValue2 <= iM26395zyhKqkFVOX2 && iM26392RSAaYbLdHgwGP >= iM26395zyhKqkFVOX2) {
                                if (adSize2 != null || adSize2.m26388RSAaYb() * adSize2.m26395zyhKqkFVOX() <= adSize3.m26388RSAaYb() * adSize3.m26395zyhKqkFVOX()) {
                                    adSize2 = adSize3;
                                }
                            }
                        } else if (adSize.m26391lCixm()) {
                            if (adSize.m26387DjtfZs() >= iM26395zyhKqkFVOX2) {
                                if (adSize2 != null) {
                                }
                                adSize2 = adSize3;
                            }
                        } else if ((iM26395zyhKqkFVOX * fFloatValue2) - iM26395zyhKqkFVOX2 <= 1.0E-6f && iM26395zyhKqkFVOX >= iM26395zyhKqkFVOX2) {
                            if (adSize2 != null) {
                            }
                            adSize2 = adSize3;
                        }
                    }
                }
            }
        }
        return adSize2;
    }
}
