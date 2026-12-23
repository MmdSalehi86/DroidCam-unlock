package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.browser.customtabs.CustomTabsClient;
import androidx.core.app.NotificationManagerCompat;
import androidx.emoji2.fD.IlwauBJaofeFM;
import androidx.media3.extractor.flv.ME.GTuSOo;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.iab.omid.library.inmobi.internal.RmA.IYMZFCeqcg;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbqd implements zzbpq {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzdzl f30777EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzbya f30778RSAaYb;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.zzb f30782zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzctj f30783jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzdbs f30784qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzekg f30785oBRSAaY;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.util.client.zzu f30780ixm = null;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.overlay.zzaa f30781puWeUzyhK = null;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzhcg f30779lCixm = zzcfr.f31540puWeUzyhK;

    public zzbqd(com.google.android.gms.ads.internal.zzb zzbVar, zzbya zzbyaVar, zzekg zzekgVar, zzdzl zzdzlVar, zzctj zzctjVar, zzdbs zzdbsVar) {
        this.f30782zyhKqkFVOX = zzbVar;
        this.f30778RSAaYb = zzbyaVar;
        this.f30785oBRSAaY = zzekgVar;
        this.f30777EcrQTnpuWeUzy = zzdzlVar;
        this.f30783jtfZsNJMlC = zzctjVar;
        this.f30784qkFVOXoBRSAaY = zzdbsVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m31654EcrQTnpuWeUzy(Map map) {
        return "1".equals(map.get("custom_close"));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Uri m31655RSAaYb(Context context, zzbap zzbapVar, Uri uri, View view, Activity activity, zzflc zzflcVar) {
        if (zzbapVar != null) {
            try {
                if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30362ixm)).booleanValue() || zzflcVar == null) {
                    if (zzbapVar.m30688oBRSAaY(uri)) {
                        return zzbapVar.m30684RSAaYb(uri, context, view, activity);
                    }
                } else if (zzbapVar.m30688oBRSAaY(uri)) {
                    return zzflcVar.m35726zyhKqkFVOX(uri, context, view, activity);
                }
            } catch (zzbaq unused) {
            } catch (Exception e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "OpenGmsgHandler.maybeAddClickSignalsToUri");
            }
        }
        return uri;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m31656ixm(Map map) {
        String str = (String) map.get("o");
        if (str == null) {
            return -1;
        }
        if ("p".equalsIgnoreCase(str)) {
            return 7;
        }
        if ("l".equalsIgnoreCase(str)) {
            return 6;
        }
        return "c".equalsIgnoreCase(str) ? 14 : -1;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static Uri m31657oBRSAaY(Uri uri) {
        try {
            if (uri.getQueryParameter("aclk_ms") == null) {
                return uri;
            }
            return uri.buildUpon().appendQueryParameter("aclk_upms", String.valueOf(SystemClock.uptimeMillis())).build();
        } catch (UnsupportedOperationException e) {
            String strValueOf = String.valueOf(uri.toString());
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error adding click uptime parameter to url: ".concat(strValueOf), e);
            return uri;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m31658DjtfZs(boolean z) {
        zzbya zzbyaVar = this.f30778RSAaYb;
        if (zzbyaVar != null) {
            zzbyaVar.m31973lCixm(z);
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m31659fZsNJMl(Context context, String str, String str2) {
        zzekg zzekgVar = this.f30785oBRSAaY;
        zzekgVar.m34874oBRSAaY(str);
        zzdzl zzdzlVar = this.f30777EcrQTnpuWeUzy;
        if (zzdzlVar != null) {
            zzekr.m34878XoBRSAaYbLdHgw(context, zzdzlVar, zzekgVar, str, "dialog_not_shown", zzgwp.m37573EcrQTnpuWeUzy("dialog_not_shown_reason", str2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x006e, code lost:
    
        if (((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(com.google.android.gms.internal.ads.zzbiq.f30291OXoBRSAaY)).booleanValue() != false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d8, code lost:
    
        if ((android.os.Build.VERSION.SDK_INT < 33 ? ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(com.google.android.gms.internal.ads.zzbiq.f29788jtfZsNJMlCix)).booleanValue() : ((java.lang.Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(com.google.android.gms.internal.ads.zzbiq.f29577hKqkFVOXoBRS)).booleanValue()) != false) goto L54;
     */
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m31660lCixm(com.google.android.gms.ads.internal.client.zza zzaVar, Context context, String str, String str2) {
        zzbzh zzbzhVar;
        com.google.android.gms.ads.internal.util.client.zzw zzwVar;
        zzdzl zzdzlVar = this.f30777EcrQTnpuWeUzy;
        if (zzdzlVar != null) {
            zzekr.m34877RSAaY(context, zzdzlVar, this.f30785oBRSAaY, str2, "offline_open");
        }
        if (com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32285xm(context)) {
            if (this.f30780ixm == null) {
                this.f30780ixm = new com.google.android.gms.ads.internal.util.client.zzu(context.getApplicationContext(), null);
            }
            this.f30785oBRSAaY.m34869RSAaYb(this.f30780ixm, str2);
            return false;
        }
        zzcku zzckuVar = (zzcku) zzaVar;
        zzfkf zzfkfVarMo32669eUzyhK = zzckuVar.mo32669eUzyhK();
        boolean z = (zzfkfVarMo32669eUzyhK == null || (zzwVar = zzfkfVarMo32669eUzyhK.f39286yhKqkFVOX) == null || zzwVar.mo27045ixm()) ? false : true;
        boolean z2 = (zzfkfVarMo32669eUzyhK == null || (zzbzhVar = zzfkfVarMo32669eUzyhK.f39346MlCixm) == null || !zzbzhVar.f31130zyhKqkFVOX || zzbzhVar.f31128EcrQTnpuWeUzy == null || !zzbzhVar.f31129ixm) ? false : true;
        if (!z) {
            if (z2) {
            }
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            com.google.android.gms.ads.internal.util.zzbo zzboVarM27295ixm = com.google.android.gms.ads.internal.util.zzs.m27295ixm(context);
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            boolean zM3914zyhKqkFVOX = NotificationManagerCompat.m3912EcrQTnpuWeUzy(context).m3914zyhKqkFVOX();
            boolean zMo27334qkFVOXoBRSAaY = com.google.android.gms.ads.internal.zzt.m27395fZsNJMl().mo27334qkFVOXoBRSAaY(context, "offline_notification_channel");
            boolean z3 = zzckuVar.mo32708YbLdHgw().m32857qkFVOXoBRSAaY() && zzckuVar.mo32494puWeUzyhK() == null;
            if (!zM3914zyhKqkFVOX) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                if (!NotificationManagerCompat.m3912EcrQTnpuWeUzy(context).m3914zyhKqkFVOX()) {
                }
                m31659fZsNJMl(context, str2, "notifications_disabled");
                return false;
            }
            if (zMo27334qkFVOXoBRSAaY) {
                m31659fZsNJMl(context, str2, "notification_channel_disabled");
                return false;
            }
            if (zzboVarM27295ixm == null) {
                m31659fZsNJMl(context, str2, "work_manager_unavailable");
                return false;
            }
            if (z3) {
                m31659fZsNJMl(context, str2, "ad_no_activity");
                return false;
            }
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29938)).booleanValue()) {
                m31659fZsNJMl(context, str2, "notification_flow_disabled");
                return false;
            }
            if (zzckuVar.mo32720Cixm() == null || zzckuVar.mo32494puWeUzyhK() == null) {
                ((zzcmk) zzaVar).mo32795JMlC(str2, str, 14);
            } else {
                zzeks zzeksVarM34894oBRSAaY = zzekt.m34894oBRSAaY();
                zzeksVarM34894oBRSAaY.mo34859zyhKqkFVOX(zzckuVar.mo32494puWeUzyhK());
                zzeksVarM34894oBRSAaY.mo34856EcrQTnpuWeUzy(null);
                zzeksVarM34894oBRSAaY.mo34858ixm(str2);
                zzeksVarM34894oBRSAaY.mo34857RSAaYb(str);
                try {
                    zzckuVar.mo32720Cixm().m26944QTnpuWeUzyhK(zzeksVarM34894oBRSAaY.mo34860oBRSAaY());
                } catch (Exception e) {
                    m31659fZsNJMl(context, str2, e.getMessage());
                    return false;
                }
            }
            zzaVar.mo26339zyhKq();
            return true;
        }
        zzdzl zzdzlVar2 = this.f30777EcrQTnpuWeUzy;
        if (zzdzlVar2 != null) {
            zzekr.m34877RSAaY(context, zzdzlVar2, this.f30785oBRSAaY, str2, "onfs");
        }
        return false;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m31665qkFVOXoBRSAaY(int i) {
        zzdzl zzdzlVar;
        String str;
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29514xa5e45888)).booleanValue() || (zzdzlVar = this.f30777EcrQTnpuWeUzy) == null) {
            return;
        }
        zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVar.m34439zyhKqkFVOX();
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "cct_action");
        switch (i) {
            case 2:
                str = "CONTEXT_NOT_AN_ACTIVITY";
                break;
            case 3:
                str = "CONTEXT_NULL";
                break;
            case 4:
                str = "CCT_NOT_SUPPORTED";
                break;
            case 5:
                str = "CCT_READY_TO_OPEN";
                break;
            case 6:
                str = "ACTIVITY_NOT_FOUND";
                break;
            case 7:
                str = "EMPTY_URL";
                break;
            case 8:
                str = "UNKNOWN";
                break;
            case 9:
                str = "WRONG_EXP_SETUP";
                break;
            default:
                str = "OPT_OUT";
                break;
        }
        zzdzkVarM34439zyhKqkFVOX.m34430ixm("cct_open_status", str);
        zzdzkVarM34439zyhKqkFVOX.m34427RSAaYb();
    }

    @Override // com.google.android.gms.internal.ads.zzbpq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* bridge */ /* synthetic */ void mo31636zyhKqkFVOX(Object obj, Map map) {
        zzctj zzctjVar;
        com.google.android.gms.ads.internal.client.zza zzaVar = (com.google.android.gms.ads.internal.client.zza) obj;
        String str = (String) map.get("u");
        Map map2 = new HashMap();
        zzcku zzckuVar = (zzcku) zzaVar;
        if (zzckuVar.mo32669eUzyhK() != null) {
            map2 = zzckuVar.mo32669eUzyhK().f39288yhKqkFVOXoB;
        }
        String strM32222zyhKqkFVOX = zzceb.m32222zyhKqkFVOX(str, zzckuVar.getContext(), true, map2);
        String str2 = (String) map.get("a");
        if (str2 == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Action missing from an open GMSG.");
            return;
        }
        com.google.android.gms.ads.internal.zzb zzbVar = this.f30782zyhKqkFVOX;
        if (zzbVar == null || zzbVar.m27341EcrQTnpuWeUzy()) {
            zzhbw.m37812OXoBRSAaYbL((((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29546kFVOXoB)).booleanValue() && (zzctjVar = this.f30783jtfZsNJMlC) != null && zzctj.m33200ixm(strM32222zyhKqkFVOX)) ? zzctjVar.m33201EcrQTnpuWeUzy(strM32222zyhKqkFVOX, com.google.android.gms.ads.internal.client.zzay.m26559puWeUzyhK()) : zzhbw.m37807zyhKqkFVOX(strM32222zyhKqkFVOX), new zzbpz(this, map, zzaVar, str2), this.f30779lCixm);
        } else {
            zzbVar.m27343ixm(strM32222zyhKqkFVOX);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0152  */
    /* JADX WARN: Code duplicated, block: B:9:0x0089  */
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m31663YbLdHgwGPDjtfZsN(com.google.android.gms.ads.internal.client.zza zzaVar, Map map, boolean z, String str, boolean z2, boolean z3) {
        boolean z4;
        Uri uriBuild;
        zzcku zzckuVar;
        Intent intentM31651RSAaYb;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        ResolveInfo resolveInfoM31650EcrQTnpuWeUzy;
        m31658DjtfZs(true);
        zzcku zzckuVar2 = (zzcku) zzaVar;
        Context context = zzckuVar2.getContext();
        zzbap zzbapVarMo32696sNJMlCixm = zzckuVar2.mo32696sNJMlCixm();
        View viewMo32711ixm = zzckuVar2.mo32711ixm();
        zzflc zzflcVarMo32710MlCixm = zzckuVar2.mo32710MlCixm();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        String str2 = (String) map.get("u");
        if (TextUtils.isEmpty(str2)) {
            zzckuVar = zzckuVar2;
            intentM31651RSAaYb = null;
        } else {
            Uri uriM31657oBRSAaY = m31657oBRSAaY(m31655RSAaYb(context, zzbapVarMo32696sNJMlCixm, Uri.parse(str2), viewMo32711ixm, null, zzflcVarMo32710MlCixm));
            boolean z5 = Boolean.parseBoolean((String) map.get("use_first_package"));
            boolean z6 = Boolean.parseBoolean((String) map.get("use_running_process"));
            if (Boolean.parseBoolean((String) map.get("use_custom_tabs"))) {
                z4 = true;
            } else if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29680zyhKq)).booleanValue()) {
                z4 = true;
            } else {
                z4 = false;
            }
            if ("http".equalsIgnoreCase(uriM31657oBRSAaY.getScheme())) {
                uriBuild = uriM31657oBRSAaY.buildUpon().scheme("https").build();
            } else {
                uriBuild = "https".equalsIgnoreCase(uriM31657oBRSAaY.getScheme()) ? uriM31657oBRSAaY.buildUpon().scheme("http").build() : null;
            }
            ArrayList arrayList = new ArrayList();
            Intent intentM31653zyhKqkFVOX = zzbqc.m31653zyhKqkFVOX(uriM31657oBRSAaY, context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm);
            Intent intentM31653zyhKqkFVOX2 = zzbqc.m31653zyhKqkFVOX(uriBuild, context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm);
            if (z4) {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                com.google.android.gms.ads.internal.util.zzs.m27271(context, intentM31653zyhKqkFVOX);
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                com.google.android.gms.ads.internal.util.zzs.m27271(context, intentM31653zyhKqkFVOX2);
            }
            ResolveInfo resolveInfoM31652ixm = zzbqc.m31652ixm(intentM31653zyhKqkFVOX, arrayList, context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm);
            if (resolveInfoM31652ixm != null) {
                intentM31651RSAaYb = zzbqc.m31651RSAaYb(intentM31653zyhKqkFVOX, resolveInfoM31652ixm, context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm);
            } else {
                if (intentM31653zyhKqkFVOX2 != null && (resolveInfoM31650EcrQTnpuWeUzy = zzbqc.m31650EcrQTnpuWeUzy(intentM31653zyhKqkFVOX2, context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm)) != null) {
                    intentM31651RSAaYb = zzbqc.m31651RSAaYb(intentM31653zyhKqkFVOX, resolveInfoM31650EcrQTnpuWeUzy, context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm);
                    if (zzbqc.m31650EcrQTnpuWeUzy(intentM31651RSAaYb, context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm) == null) {
                    }
                }
                if (arrayList.isEmpty()) {
                    zzckuVar = zzckuVar2;
                } else if (!z6 || activityManager == null || (runningAppProcesses = activityManager.getRunningAppProcesses()) == null) {
                    zzckuVar = zzckuVar2;
                    if (z5) {
                        intentM31651RSAaYb = zzbqc.m31651RSAaYb(intentM31653zyhKqkFVOX, (ResolveInfo) arrayList.get(0), context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm);
                    }
                } else {
                    int size = arrayList.size();
                    int i = 0;
                    while (true) {
                        if (i < size) {
                            ResolveInfo resolveInfo = (ResolveInfo) arrayList.get(i);
                            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                            while (true) {
                                int i2 = i + 1;
                                if (it.hasNext()) {
                                    zzckuVar = zzckuVar2;
                                    if (it.next().processName.equals(resolveInfo.activityInfo.packageName)) {
                                        intentM31651RSAaYb = zzbqc.m31651RSAaYb(intentM31653zyhKqkFVOX, resolveInfo, context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm);
                                    } else {
                                        zzckuVar2 = zzckuVar;
                                    }
                                } else {
                                    i = i2;
                                }
                            }
                        } else {
                            zzckuVar = zzckuVar2;
                            if (z5) {
                                intentM31651RSAaYb = zzbqc.m31651RSAaYb(intentM31653zyhKqkFVOX, (ResolveInfo) arrayList.get(0), context, zzbapVarMo32696sNJMlCixm, viewMo32711ixm, zzflcVarMo32710MlCixm);
                            }
                        }
                    }
                }
                intentM31651RSAaYb = intentM31653zyhKqkFVOX;
            }
            zzckuVar = zzckuVar2;
        }
        if (!z || this.f30785oBRSAaY == null || intentM31651RSAaYb == null || !m31660lCixm(zzaVar, zzckuVar.getContext(), intentM31651RSAaYb.getData().toString(), str)) {
            try {
                ((zzcmk) zzaVar).mo32793EcrQTnpuW(new com.google.android.gms.ads.internal.overlay.zzc(intentM31651RSAaYb, this.f30781puWeUzyhK), z2, z3, str);
            } catch (ActivityNotFoundException e) {
                String message = e.getMessage();
                int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(message);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:132:0x036d  */
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m31664jtfZsNJMlC(String str, com.google.android.gms.ads.internal.client.zza zzaVar, Map map, String str2) {
        String str3;
        boolean zM35605EcrQTnpuWeUzy;
        zzdbs zzdbsVar;
        zzcku zzckuVar = (zzcku) zzaVar;
        zzfkf zzfkfVarMo32669eUzyhK = zzckuVar.mo32669eUzyhK();
        zzfki zzfkiVarMo32698YbLdHgwGPDjtfZsN = zzckuVar.mo32698YbLdHgwGPDjtfZsN();
        boolean zM31429zyhKqkFVOX = false;
        if (zzfkfVarMo32669eUzyhK == null || zzfkiVarMo32698YbLdHgwGPDjtfZsN == null) {
            str3 = "";
            zM35605EcrQTnpuWeUzy = false;
        } else {
            str3 = zzfkiVarMo32698YbLdHgwGPDjtfZsN.f39375EcrQTnpuWeUzy;
            zM35605EcrQTnpuWeUzy = zzfkfVarMo32669eUzyhK.m35605EcrQTnpuWeUzy();
        }
        boolean z = (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29523xde4978b9)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("0")) ? false : true;
        boolean z2 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30116zyhKqkFVOX)).booleanValue() && map.containsKey("ig_cl") && ((String) map.get("ig_cl")).equals("true");
        if (GTuSOo.dMOB.equalsIgnoreCase(str2)) {
            if (zzckuVar.mo32694ZsNJMlCixm()) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Cannot expand WebView that is already expanded.");
                return;
            } else {
                m31658DjtfZs(false);
                ((zzcmk) zzaVar).mo32798qkFVOXoBRSAaY(m31654EcrQTnpuWeUzy(map), m31656ixm(map), z);
                return;
            }
        }
        if ("webapp".equalsIgnoreCase(str2)) {
            m31658DjtfZs(false);
            boolean z3 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29817QTnpuWeUzyhKq)).booleanValue() && Objects.equals(map.get("is_allowed_for_lock_screen"), "1");
            if (str != null) {
                ((zzcmk) zzaVar).mo32797EcrQTnpuWeUzy(m31654EcrQTnpuWeUzy(map), m31656ixm(map), str, z, z3);
                return;
            } else {
                ((zzcmk) zzaVar).mo32794RSAaYb(m31654EcrQTnpuWeUzy(map), m31656ixm(map), (String) map.get("html"), (String) map.get("baseurl"), z);
                return;
            }
        }
        Intent uri = null;
        if ("chrome_custom_tab".equalsIgnoreCase(str2)) {
            Context context = zzckuVar.getContext();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30161OXoBRSAaYbLd)).booleanValue()) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("User opt out chrome custom tab.");
                m31665qkFVOXoBRSAaY(10);
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29711gwGPDjtf)).booleanValue()) {
                    String strM1680ixm = CustomTabsClient.m1680ixm(context, null);
                    if (strM1680ixm != null && !context.getPackageName().equals(strM1680ixm)) {
                        zM31429zyhKqkFVOX = true;
                    }
                } else {
                    zM31429zyhKqkFVOX = zzbjr.m31429zyhKqkFVOX(context);
                }
                if (zM31429zyhKqkFVOX) {
                    boolean z4 = z2;
                    boolean z5 = z;
                    String str4 = str3;
                    m31658DjtfZs(true);
                    if (TextUtils.isEmpty(str)) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Cannot open browser with null or empty url");
                        m31665qkFVOXoBRSAaY(7);
                        return;
                    }
                    Uri uriM31657oBRSAaY = m31657oBRSAaY(m31655RSAaYb(zzckuVar.getContext(), zzckuVar.mo32696sNJMlCixm(), Uri.parse(str), zzckuVar.mo32711ixm(), zzckuVar.mo32494puWeUzyhK(), zzckuVar.mo32710MlCixm()));
                    if (zM35605EcrQTnpuWeUzy && this.f30785oBRSAaY != null && m31660lCixm(zzaVar, zzckuVar.getContext(), uriM31657oBRSAaY.toString(), str4)) {
                        return;
                    }
                    this.f30781puWeUzyhK = new zzbqa(this);
                    zzcmk zzcmkVar = (zzcmk) zzaVar;
                    String string = uriM31657oBRSAaY.toString();
                    com.google.android.gms.ads.internal.overlay.zzaa zzaaVar = this.f30781puWeUzyhK;
                    Bundle bundle = new Bundle();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30232RSAaYbLdHgwGPDjt)).booleanValue()) {
                        if (map.containsKey("cct_init_h")) {
                            try {
                                bundle.putInt("h", Integer.parseInt((String) map.get("cct_init_h")));
                            } catch (NumberFormatException e) {
                                com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Invalid cct initial height parameter.", e);
                                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "OpenGmsgHandler.getChromeCustomTabConfigBundle");
                            }
                        }
                        if (map.containsKey("cct_bp")) {
                            try {
                                bundle.putInt("cbp", Integer.parseInt((String) map.get("cct_bp")));
                            } catch (NumberFormatException e2) {
                                com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Invalid cct close button position parameter.", e2);
                                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e2, "OpenGmsgHandler.getChromeCustomTabConfigBundle");
                            }
                        }
                    }
                    zzcmkVar.mo32793EcrQTnpuW(new com.google.android.gms.ads.internal.overlay.zzc(null, string, null, null, null, null, null, null, ObjectWrapper.m28858xa7fb02d5(zzaaVar).asBinder(), true, bundle), z5, z4, str4);
                    return;
                }
                m31665qkFVOXoBRSAaY(4);
            }
            map.put("use_first_package", "true");
            map.put("use_running_process", "true");
            m31663YbLdHgwGPDjtfZsN(zzaVar, map, zM35605EcrQTnpuWeUzy, str3, z, z2);
            return;
        }
        boolean z6 = z2;
        boolean z7 = z;
        String str5 = str3;
        if ("app".equalsIgnoreCase(str2) && "true".equalsIgnoreCase((String) map.get(IlwauBJaofeFM.BOlfT))) {
            m31663YbLdHgwGPDjtfZsN(zzaVar, map, zM35605EcrQTnpuWeUzy, str5, z7, z6);
            return;
        }
        boolean z8 = zM35605EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.client.zza zzaVar2 = zzaVar;
        Map map2 = map;
        if (IYMZFCeqcg.CpvQXPRcazhQGEL.equalsIgnoreCase(str2)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30292EcrQTnpuWeUz)).booleanValue()) {
                m31658DjtfZs(true);
                String str6 = (String) map2.get("p");
                if (str6 == null) {
                    int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Package name missing from open app action.");
                    return;
                }
                if (z8 && this.f30785oBRSAaY != null && m31660lCixm(zzaVar2, zzckuVar.getContext(), str6, str5)) {
                    return;
                }
                PackageManager packageManager = zzckuVar.getContext().getPackageManager();
                if (packageManager == null) {
                    int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Cannot get package manager from open app action.");
                    return;
                } else {
                    Intent launchIntentForPackage = packageManager.getLaunchIntentForPackage(str6);
                    if (launchIntentForPackage != null) {
                        ((zzcmk) zzaVar2).mo32793EcrQTnpuW(new com.google.android.gms.ads.internal.overlay.zzc(launchIntentForPackage, this.f30781puWeUzyhK), z7, z6, str5);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        m31658DjtfZs(true);
        String str7 = (String) map2.get("intent_url");
        if (!TextUtils.isEmpty(str7)) {
            try {
                uri = Intent.parseUri(str7, 0);
            } catch (URISyntaxException e3) {
                String strValueOf = String.valueOf(str7);
                int i5 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27052RSAaYb("Error parsing the url: ".concat(strValueOf), e3);
            }
        }
        if (uri != null && uri.getData() != null) {
            Uri data = uri.getData();
            if (!Uri.EMPTY.equals(data)) {
                Uri uriM31657oBRSAaY2 = m31657oBRSAaY(m31655RSAaYb(zzckuVar.getContext(), zzckuVar.mo32696sNJMlCixm(), data, zzckuVar.mo32711ixm(), zzckuVar.mo32494puWeUzyhK(), zzckuVar.mo32710MlCixm()));
                if (TextUtils.isEmpty(uri.getType())) {
                    uri.setData(uriM31657oBRSAaY2);
                } else if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30047AaYbLdHgwGPDj)).booleanValue()) {
                    uri.setDataAndType(uriM31657oBRSAaY2, uri.getType());
                } else {
                    uri.setData(uriM31657oBRSAaY2);
                }
            }
        }
        boolean z9 = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29770UzyhKqkFVOX)).booleanValue() && "intent_async".equalsIgnoreCase(str2) && map2.containsKey("event_id");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29714hKqkFVOX)).booleanValue() && (zzdbsVar = this.f30784qkFVOXoBRSAaY) != null) {
            zzdbsVar.m33545zyhKqkFVOX();
        }
        HashMap map3 = new HashMap();
        if (z9) {
            zzbqb zzbqbVar = new zzbqb(this, z7, zzaVar2, map3, map2);
            zzaVar2 = zzaVar2;
            map2 = map2;
            this.f30781puWeUzyhK = zzbqbVar;
        } else {
            zM31429zyhKqkFVOX = z7;
        }
        if (uri != null) {
            if (!z8 || this.f30785oBRSAaY == null || !m31660lCixm(zzaVar2, zzckuVar.getContext(), uri.getData().toString(), str5)) {
                ((zzcmk) zzaVar2).mo32793EcrQTnpuW(new com.google.android.gms.ads.internal.overlay.zzc(uri, this.f30781puWeUzyhK), zM31429zyhKqkFVOX, z6, str5);
                return;
            } else {
                if (z9) {
                    map3.put((String) map2.get("event_id"), Boolean.TRUE);
                    ((zzbsm) zzaVar2).mo31706XoBRSAaYbLdH("openIntentAsync", map3);
                    return;
                }
                return;
            }
        }
        String string2 = !TextUtils.isEmpty(str) ? m31657oBRSAaY(m31655RSAaYb(zzckuVar.getContext(), zzckuVar.mo32696sNJMlCixm(), Uri.parse(str), zzckuVar.mo32711ixm(), zzckuVar.mo32494puWeUzyhK(), zzckuVar.mo32710MlCixm())).toString() : str;
        if (!z8 || this.f30785oBRSAaY == null || !m31660lCixm(zzaVar2, zzckuVar.getContext(), string2, str5)) {
            ((zzcmk) zzaVar2).mo32793EcrQTnpuW(new com.google.android.gms.ads.internal.overlay.zzc((String) map2.get("i"), string2, (String) map2.get("m"), (String) map2.get("p"), (String) map2.get("c"), (String) map2.get("f"), (String) map2.get("e"), this.f30781puWeUzyhK), zM31429zyhKqkFVOX, z6, str5);
        } else if (z9) {
            map3.put((String) map2.get("event_id"), Boolean.TRUE);
            ((zzbsm) zzaVar2).mo31706XoBRSAaYbLdH("openIntentAsync", map3);
        }
    }
}
