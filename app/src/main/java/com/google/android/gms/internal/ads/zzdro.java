package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdro {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdux f36148EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ViewTreeObserver.OnScrollChangedListener f36149ixm = null;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzdwi f36150zyhKqkFVOX;

    public zzdro(zzdwi zzdwiVar, zzdux zzduxVar) {
        this.f36150zyhKqkFVOX = zzdwiVar;
        this.f36148EcrQTnpuWeUzy = zzduxVar;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final int m34151jtfZsNJMlC(Context context, String str, int i) {
        try {
            i = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
        }
        com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX();
        return com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(context, i);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m34152EcrQTnpuWeUzy(zzcku zzckuVar, Map map) {
        this.f36148EcrQTnpuWeUzy.m34271jtfZsNJMlC("sendMessageToNativeJs", map);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m34153RSAaYb(final View view, final WindowManager windowManager, zzcku zzckuVar, final Map map) {
        final zzcku zzckuVar2;
        zzckuVar.mo32722tfZsNJMlCixm().mo32787x9b5a29ab(new zzcmq() { // from class: com.google.android.gms.internal.ads.zzdrm
            @Override // com.google.android.gms.internal.ads.zzcmq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo26928zyhKqkFVOX(boolean z, int i, String str, String str2) {
                this.f36146hKqkFVOX.m34156oBRSAaY(map, z, i, str, str2);
            }
        });
        if (map == null) {
            return;
        }
        Context context = view.getContext();
        int iM34151jtfZsNJMlC = m34151jtfZsNJMlC(context, (String) map.get("validator_width"), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30138HgwGPDjt)).intValue());
        int iM34151jtfZsNJMlC2 = m34151jtfZsNJMlC(context, (String) map.get("validator_height"), ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29828TnpuWeUzyhKqkF)).intValue());
        int iM34151jtfZsNJMlC3 = m34151jtfZsNJMlC(context, (String) map.get("validator_x"), 0);
        int iM34151jtfZsNJMlC4 = m34151jtfZsNJMlC(context, (String) map.get("validator_y"), 0);
        zzckuVar.mo32682LdHgwGPDj(zzcne.m32850ixm(iM34151jtfZsNJMlC, iM34151jtfZsNJMlC2));
        try {
            zzckuVar.mo32702Cixm().getSettings().setUseWideViewPort(((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29846x50078864)).booleanValue());
            zzckuVar.mo32702Cixm().getSettings().setLoadWithOverviewMode(((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30078aYbLdHgw)).booleanValue());
        } catch (NullPointerException unused) {
        }
        final WindowManager.LayoutParams layoutParamsM27172YbLdHgwGPDjtfZsN = com.google.android.gms.ads.internal.util.zzbs.m27172YbLdHgwGPDjtfZsN();
        layoutParamsM27172YbLdHgwGPDjtfZsN.x = iM34151jtfZsNJMlC3;
        layoutParamsM27172YbLdHgwGPDjtfZsN.y = iM34151jtfZsNJMlC4;
        windowManager.updateViewLayout(zzckuVar.mo32711ixm(), layoutParamsM27172YbLdHgwGPDjtfZsN);
        final String str = (String) map.get("orientation");
        Rect rect = new Rect();
        if (view.getGlobalVisibleRect(rect)) {
            final int i = (("1".equals(str) || "2".equals(str)) ? rect.bottom : rect.top) - iM34151jtfZsNJMlC4;
            zzckuVar2 = zzckuVar;
            this.f36149ixm = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.gms.internal.ads.zzdrl
                @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                public final /* synthetic */ void onScrollChanged() {
                    Rect rect2 = new Rect();
                    if (view.getGlobalVisibleRect(rect2)) {
                        zzcku zzckuVar3 = zzckuVar2;
                        if (zzckuVar3.mo32711ixm().getWindowToken() == null) {
                            return;
                        }
                        int i2 = i;
                        WindowManager.LayoutParams layoutParams = layoutParamsM27172YbLdHgwGPDjtfZsN;
                        String str2 = str;
                        if ("1".equals(str2) || "2".equals(str2)) {
                            layoutParams.y = rect2.bottom - i2;
                        } else {
                            layoutParams.y = rect2.top - i2;
                        }
                        windowManager.updateViewLayout(zzckuVar3.mo32711ixm(), layoutParams);
                    }
                }
            };
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnScrollChangedListener(this.f36149ixm);
            }
        } else {
            zzckuVar2 = zzckuVar;
        }
        String str2 = (String) map.get("overlay_url");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        zzckuVar2.loadUrl(str2);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m34154ixm(WindowManager windowManager, View view, zzcku zzckuVar, Map map) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Hide native ad policy validator overlay.");
        zzckuVar.mo32711ixm().setVisibility(8);
        if (zzckuVar.mo32711ixm().getWindowToken() != null) {
            windowManager.removeView(zzckuVar.mo32711ixm());
        }
        zzckuVar.destroy();
        ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
        if (this.f36149ixm == null || viewTreeObserver == null || !viewTreeObserver.isAlive()) {
            return;
        }
        viewTreeObserver.removeOnScrollChangedListener(this.f36149ixm);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final View m34155zyhKqkFVOX(final View view, final WindowManager windowManager) throws zzclj {
        zzcku zzckuVarM34313zyhKqkFVOX = this.f36150zyhKqkFVOX.m34313zyhKqkFVOX(com.google.android.gms.ads.internal.client.zzr.m26888AaYbLdH(), null, null);
        zzckuVarM34313zyhKqkFVOX.mo32711ixm().setVisibility(4);
        zzckuVarM34313zyhKqkFVOX.mo32711ixm().setContentDescription("policy_validator");
        zzckuVarM34313zyhKqkFVOX.mo32714HgwGPDjtfZsNJMl("/sendMessageToSdk", new zzbpq() { // from class: com.google.android.gms.internal.ads.zzdrn
            @Override // com.google.android.gms.internal.ads.zzbpq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
                this.f36147zyhKqkFVOX.m34152EcrQTnpuWeUzy((zzcku) obj, map);
            }
        });
        zzckuVarM34313zyhKqkFVOX.mo32714HgwGPDjtfZsNJMl("/hideValidatorOverlay", new zzbpq() { // from class: com.google.android.gms.internal.ads.zzdri
            @Override // com.google.android.gms.internal.ads.zzbpq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
                this.f36134zyhKqkFVOX.m34154ixm(windowManager, view, (zzcku) obj, map);
            }
        });
        zzckuVarM34313zyhKqkFVOX.mo32714HgwGPDjtfZsNJMl("/open", new zzbqd(null, null, null, null, null, null));
        WeakReference weakReference = new WeakReference(zzckuVarM34313zyhKqkFVOX);
        zzbpq zzbpqVar = new zzbpq() { // from class: com.google.android.gms.internal.ads.zzdrj
            @Override // com.google.android.gms.internal.ads.zzbpq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
                this.f36137zyhKqkFVOX.m34153RSAaYb(view, windowManager, (zzcku) obj, map);
            }
        };
        zzdux zzduxVar = this.f36148EcrQTnpuWeUzy;
        zzduxVar.m34267puWeUzyhK(weakReference, "/loadNativeAdPolicyViolations", zzbpqVar);
        zzduxVar.m34267puWeUzyhK(new WeakReference(zzckuVarM34313zyhKqkFVOX), "/showValidatorOverlay", new zzbpq() { // from class: com.google.android.gms.internal.ads.zzdrk
            @Override // com.google.android.gms.internal.ads.zzbpq
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Show native ad policy validator overlay.");
                ((zzcku) obj).mo32711ixm().setVisibility(0);
            }
        });
        return zzckuVarM34313zyhKqkFVOX.mo32711ixm();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m34156oBRSAaY(Map map, boolean z, int i, String str, String str2) {
        HashMap map2 = new HashMap();
        map2.put("messageType", "validatorHtmlLoaded");
        map2.put("id", (String) map.get("id"));
        this.f36148EcrQTnpuWeUzy.m34271jtfZsNJMlC("sendMessageToNativeJs", map2);
    }
}
