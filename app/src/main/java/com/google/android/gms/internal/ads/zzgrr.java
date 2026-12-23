package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzgrr {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f41664EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgsi f41665zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzgsj f41663ixm = new zzgsj("OverlayDisplayService");

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final Intent f41662RSAaYb = new Intent("com.google.android.play.core.lmd.BIND_OVERLAY_DISPLAY_SERVICE").setPackage("com.android.vending");

    public zzgrr(Context context) {
        if (zzgsl.m37346zyhKqkFVOX(context)) {
            this.f41665zyhKqkFVOX = new zzgsi(context.getApplicationContext(), f41663ixm, "OverlayDisplayService", f41662RSAaYb, new zzgrz() { // from class: com.google.android.gms.internal.ads.zzgrc
            });
        } else {
            this.f41665zyhKqkFVOX = null;
        }
        this.f41664EcrQTnpuWeUzy = context.getPackageName();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static boolean m37312fZsNJMl(zzgrw zzgrwVar, String str, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!m37314puWeUzyhK((String) it.next())) {
                return true;
            }
        }
        f41663ixm.m37343ixm(str, new Object[0]);
        zzgru zzgruVarM37323RSAaYb = zzgrv.m37323RSAaYb();
        zzgruVarM37323RSAaYb.mo37295ixm(0);
        zzgruVarM37323RSAaYb.mo37296zyhKqkFVOX(8160);
        zzgrwVar.mo26975zyhKqkFVOX(zzgruVarM37323RSAaYb.mo37294RSAaYb());
        return false;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m37313lCixm(String str, zzgrq zzgrqVar) {
        if (m37314puWeUzyhK(str)) {
            return;
        }
        str.getClass();
        zzgrqVar.mo37311EcrQTnpuWeUzy(str.trim());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m37314puWeUzyhK(String str) {
        return zzgua.m37411zyhKqkFVOX(str).trim().isEmpty();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m37315EcrQTnpuWeUzy(final zzgqy zzgqyVar, final zzgrw zzgrwVar) {
        zzgsi zzgsiVar = this.f41665zyhKqkFVOX;
        if (zzgsiVar == null) {
            f41663ixm.m37343ixm("error: %s", "Play Store not found.");
        } else if (m37312fZsNJMl(zzgrwVar, "Failed to apply OverlayDisplayDismissRequest: missing appId and sessionToken.", Arrays.asList(zzgqyVar.mo37272zyhKqkFVOX(), zzgqyVar.mo37271EcrQTnpuWeUzy()))) {
            zzgsiVar.m37334zyhKqkFVOX(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgrd
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f41643hKqkFVOX.m37319jtfZsNJMlC(zzgqyVar, zzgrwVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m37316RSAaYb() {
        zzgsi zzgsiVar = this.f41665zyhKqkFVOX;
        if (zzgsiVar == null) {
            return;
        }
        f41663ixm.m37344zyhKqkFVOX("unbind LMD display overlay service", new Object[0]);
        zzgsiVar.m37325EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m37317ixm(final zzgry zzgryVar, final zzgrw zzgrwVar, final int i) {
        zzgsi zzgsiVar = this.f41665zyhKqkFVOX;
        if (zzgsiVar == null) {
            f41663ixm.m37343ixm("error: %s", "Play Store not found.");
        } else if (m37312fZsNJMl(zzgrwVar, "Failed to apply OverlayDisplayUpdateRequest: missing appId and sessionToken.", Arrays.asList(zzgryVar.mo37304zyhKqkFVOX(), zzgryVar.mo37303EcrQTnpuWeUzy()))) {
            zzgsiVar.m37334zyhKqkFVOX(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgrf
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f41648hKqkFVOX.m37320qkFVOXoBRSAaY(zzgryVar, i, zzgrwVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m37318zyhKqkFVOX(final zzgrt zzgrtVar, final zzgrw zzgrwVar) {
        zzgsi zzgsiVar = this.f41665zyhKqkFVOX;
        if (zzgsiVar == null) {
            f41663ixm.m37343ixm("error: %s", "Play Store not found.");
        } else if (m37312fZsNJMl(zzgrwVar, "Failed to apply OverlayDisplayShowRequest: missing appId and sessionToken.", Arrays.asList(null, zzgrtVar.mo37282EcrQTnpuWeUzy()))) {
            zzgsiVar.m37334zyhKqkFVOX(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgro
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f41659hKqkFVOX.m37321oBRSAaY(zzgrtVar, zzgrwVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m37319jtfZsNJMlC(zzgqy zzgqyVar, zzgrw zzgrwVar) {
        try {
            zzgsi zzgsiVar = this.f41665zyhKqkFVOX;
            if (zzgsiVar == null) {
                throw null;
            }
            zzgqm zzgqmVar = (zzgqm) zzgsiVar.m37332ixm();
            if (zzgqmVar == null) {
                return;
            }
            String str = this.f41664EcrQTnpuWeUzy;
            final Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            m37313lCixm(zzgqyVar.mo37272zyhKqkFVOX(), new zzgrq() { // from class: com.google.android.gms.internal.ads.zzgrl
                @Override // com.google.android.gms.internal.ads.zzgrq
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public final /* synthetic */ void mo37311EcrQTnpuWeUzy(String str2) {
                    zzgsj zzgsjVar = zzgrr.f41663ixm;
                    bundle.putString("sessionToken", str2);
                }
            });
            m37313lCixm(zzgqyVar.mo37271EcrQTnpuWeUzy(), new zzgrq() { // from class: com.google.android.gms.internal.ads.zzgrm
                @Override // com.google.android.gms.internal.ads.zzgrq
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public final /* synthetic */ void mo37311EcrQTnpuWeUzy(String str2) {
                    zzgsj zzgsjVar = zzgrr.f41663ixm;
                    bundle.putString("appId", str2);
                }
            });
            zzgqmVar.mo37265fZsNJMl(bundle, new zzgrp(this, zzgrwVar));
        } catch (RemoteException e) {
            f41663ixm.m37342RSAaYb(e, "dismiss overlay display from: %s", this.f41664EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m37320qkFVOXoBRSAaY(zzgry zzgryVar, int i, zzgrw zzgrwVar) {
        try {
            zzgsi zzgsiVar = this.f41665zyhKqkFVOX;
            if (zzgsiVar == null) {
                throw null;
            }
            zzgqm zzgqmVar = (zzgqm) zzgsiVar.m37332ixm();
            if (zzgqmVar == null) {
                return;
            }
            String str = this.f41664EcrQTnpuWeUzy;
            final Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            bundle.putInt("displayMode", i);
            m37313lCixm(zzgryVar.mo37304zyhKqkFVOX(), new zzgrq() { // from class: com.google.android.gms.internal.ads.zzgrn
                @Override // com.google.android.gms.internal.ads.zzgrq
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public final /* synthetic */ void mo37311EcrQTnpuWeUzy(String str2) {
                    zzgsj zzgsjVar = zzgrr.f41663ixm;
                    bundle.putString("sessionToken", str2);
                }
            });
            m37313lCixm(zzgryVar.mo37303EcrQTnpuWeUzy(), new zzgrq() { // from class: com.google.android.gms.internal.ads.zzgre
                @Override // com.google.android.gms.internal.ads.zzgrq
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
                public final /* synthetic */ void mo37311EcrQTnpuWeUzy(String str2) {
                    zzgsj zzgsjVar = zzgrr.f41663ixm;
                    bundle.putString("appId", str2);
                }
            });
            zzgqmVar.mo37264Cixm(bundle, new zzgrp(this, zzgrwVar));
        } catch (RemoteException e) {
            f41663ixm.m37342RSAaYb(e, "switchDisplayMode overlay display to %d from: %s", Integer.valueOf(i), this.f41664EcrQTnpuWeUzy);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m37321oBRSAaY(zzgrt zzgrtVar, zzgrw zzgrwVar) {
        try {
            zzgsi zzgsiVar = this.f41665zyhKqkFVOX;
            if (zzgsiVar == null) {
                throw null;
            }
            zzgqm zzgqmVar = (zzgqm) zzgsiVar.m37332ixm();
            if (zzgqmVar == null) {
                return;
            }
            String str = this.f41664EcrQTnpuWeUzy;
            final Bundle bundle = new Bundle();
            bundle.putString("callerPackage", str);
            bundle.putBinder("windowToken", zzgrtVar.mo37288zyhKqkFVOX());
            m37313lCixm(zzgrtVar.mo37284fZsNJMl(), new zzgrq() { // from class: com.google.android.gms.internal.ads.zzgrg
                @Override // com.google.android.gms.internal.ads.zzgrq
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public final /* synthetic */ void mo37311EcrQTnpuWeUzy(String str2) {
                    zzgsj zzgsjVar = zzgrr.f41663ixm;
                    bundle.putString("adFieldEnifd", str2);
                }
            });
            bundle.putInt("layoutGravity", zzgrtVar.mo37286ixm());
            bundle.putFloat("layoutVerticalMargin", zzgrtVar.mo37283RSAaYb());
            bundle.putInt("displayMode", 0);
            bundle.putInt("triggerMode", 0);
            bundle.putInt("windowWidthPx", zzgrtVar.mo37287puWeUzyhK());
            m37313lCixm(null, new zzgrq() { // from class: com.google.android.gms.internal.ads.zzgrh
                @Override // com.google.android.gms.internal.ads.zzgrq
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public final /* synthetic */ void mo37311EcrQTnpuWeUzy(String str2) {
                    zzgsj zzgsjVar = zzgrr.f41663ixm;
                    bundle.putString("deeplinkUrl", str2);
                }
            });
            m37313lCixm(null, new zzgrq() { // from class: com.google.android.gms.internal.ads.zzgri
                @Override // com.google.android.gms.internal.ads.zzgrq
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public final /* synthetic */ void mo37311EcrQTnpuWeUzy(String str2) {
                    zzgsj zzgsjVar = zzgrr.f41663ixm;
                    bundle.putString("sessionToken", str2);
                }
            });
            m37313lCixm(zzgrtVar.mo37282EcrQTnpuWeUzy(), new zzgrq() { // from class: com.google.android.gms.internal.ads.zzgrj
                @Override // com.google.android.gms.internal.ads.zzgrq
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public final /* synthetic */ void mo37311EcrQTnpuWeUzy(String str2) {
                    zzgsj zzgsjVar = zzgrr.f41663ixm;
                    bundle.putString("appId", str2);
                }
            });
            m37313lCixm(null, new zzgrq() { // from class: com.google.android.gms.internal.ads.zzgrk
                @Override // com.google.android.gms.internal.ads.zzgrq
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public final /* synthetic */ void mo37311EcrQTnpuWeUzy(String str2) {
                    zzgsj zzgsjVar = zzgrr.f41663ixm;
                    bundle.putString("thirdPartyAuthCallerId", str2);
                }
            });
            bundle.putBoolean("stableSessionToken", true);
            zzgqmVar.mo37263oBRSAaYbL(str, bundle, new zzgrp(this, zzgrwVar));
        } catch (RemoteException e) {
            f41663ixm.m37342RSAaYb(e, "show overlay display from: %s", this.f41664EcrQTnpuWeUzy);
        }
    }
}
