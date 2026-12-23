package com.dev47apps.obsdroidcam;

import android.content.Context;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzjg;

/* JADX INFO: loaded from: classes.dex */
public final class XF {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public InterfaceC0496cn f18157EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f18158zyhKqkFVOX;

    public XF(Context context) {
        try {
            C0853kn.m20659jtfZsNJMlC(context);
            this.f18157EcrQTnpuWeUzy = C0853kn.m20658ixm().m20661qkFVOXoBRSAaY(qkFVOXoBRSAaYbL.f20806qkFVOXoBRSAaY).mo20308zyhKqkFVOX("PLAY_BILLING_LIBRARY", zzjg.class, C1944fZsNJMlCixm.m24205EcrQTnpuWeUzy("proto"), new Xm() { // from class: com.dev47apps.obsdroidcam.WF
                @Override // com.dev47apps.obsdroidcam.Xm
                public final Object apply(Object obj) {
                    return ((zzjg) obj).m44066EcrQTnpuWeUzy();
                }
            });
        } catch (Throwable unused) {
            this.f18158zyhKqkFVOX = true;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m19339zyhKqkFVOX(zzjg zzjgVar) {
        if (this.f18158zyhKqkFVOX) {
            zzc.m43995qkFVOXoB("BillingLogger", "Skipping logging since initialization failed.");
            return;
        }
        try {
            this.f18157EcrQTnpuWeUzy.mo19772zyhKqkFVOX(AbstractC2489Cixm.m25872RSAaYb(zzjgVar));
        } catch (Throwable unused) {
            zzc.m43995qkFVOXoB("BillingLogger", "logging failed.");
        }
    }
}
