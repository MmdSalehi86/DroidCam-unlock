package com.google.android.gms.internal.ads;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.mediation.AppLovinUtils;
import com.google.android.gms.ads.nonagon.devicetier.DeviceTierManager;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdzg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzcfi f36789EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f36790RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Context f36791lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzfky f36792ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Bundle f36793puWeUzyhK = new Bundle();

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ConcurrentHashMap f36794zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzbap f36795jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final DeviceTierManager f36796qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final String f36797oBRSAaY;

    public zzdzg(Context context, zzdzq zzdzqVar, zzcfi zzcfiVar, zzfky zzfkyVar, String str, String str2, zzbap zzbapVar, DeviceTierManager deviceTierManager) {
        ActivityManager.MemoryInfo memoryInfoM26995EcrQTnpuWeU;
        ConcurrentHashMap concurrentHashMapM34449RSAaYb = zzdzqVar.m34449RSAaYb();
        this.f36794zyhKqkFVOX = concurrentHashMapM34449RSAaYb;
        this.f36789EcrQTnpuWeUzy = zzcfiVar;
        this.f36792ixm = zzfkyVar;
        this.f36790RSAaYb = str;
        this.f36797oBRSAaY = str2;
        this.f36795jtfZsNJMlC = zzbapVar;
        this.f36796qkFVOXoBRSAaY = deviceTierManager;
        this.f36791lCixm = context;
        concurrentHashMapM34449RSAaYb.put("ad_format", str2.toUpperCase(Locale.ROOT));
        m34418lCixm();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30350ixm)).booleanValue()) {
            Runtime runtime = Runtime.getRuntime();
            m34417RSAaYb("rt_f", String.valueOf(runtime.freeMemory()));
            m34417RSAaYb("rt_m", String.valueOf(runtime.maxMemory()));
            m34417RSAaYb("rt_t", String.valueOf(runtime.totalMemory()));
            m34417RSAaYb("wv_c", String.valueOf(com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32273RSAaYbLdHgwGP()));
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29719x1ca0eae6)).booleanValue() && (memoryInfoM26995EcrQTnpuWeU = com.google.android.gms.ads.internal.util.client.zzf.m26995EcrQTnpuWeU(context)) != null) {
                m34417RSAaYb("mem_avl", String.valueOf(memoryInfoM26995EcrQTnpuWeU.availMem));
                m34417RSAaYb("mem_tt", String.valueOf(memoryInfoM26995EcrQTnpuWeU.totalMem));
                m34417RSAaYb("low_m", true != memoryInfoM26995EcrQTnpuWeU.lowMemory ? "0" : "1");
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29544uWeUzyhKqkFV)).booleanValue()) {
            m34417RSAaYb(AppLovinUtils.ServerParameterKeys.AD_UNIT_ID, zzfkyVar.f39459qkFVOXoBRSAaY);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30338tfZsNJMl)).booleanValue()) {
            m34417RSAaYb("mem_tier", deviceTierManager.m27602zyhKqkFVOX().name());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29511yhKqkFVOXoB)).booleanValue()) {
            m34417RSAaYb("proc_tier", deviceTierManager.m27599EcrQTnpuWeUzy().name());
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30205wGPDjtfZ)).booleanValue()) {
            int iM27733qkFVOXoBRSAaY = com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27733qkFVOXoBRSAaY(zzfkyVar) - 1;
            if (iM27733qkFVOXoBRSAaY == 0) {
                concurrentHashMapM34449RSAaYb.put("request_id", str);
                concurrentHashMapM34449RSAaYb.put("scar", "false");
                return;
            }
            if (iM27733qkFVOXoBRSAaY == 1) {
                concurrentHashMapM34449RSAaYb.put("request_id", str);
                concurrentHashMapM34449RSAaYb.put("se", "query_g");
            } else if (iM27733qkFVOXoBRSAaY == 2) {
                concurrentHashMapM34449RSAaYb.put("se", "r_adinfo");
            } else if (iM27733qkFVOXoBRSAaY != 3) {
                concurrentHashMapM34449RSAaYb.put("se", "r_both");
            } else {
                concurrentHashMapM34449RSAaYb.put("se", "r_adstring");
            }
            concurrentHashMapM34449RSAaYb.put("scar", "true");
            m34417RSAaYb("ragent", zzfkyVar.f39441RSAaYb.f24149OXoBRS);
            m34417RSAaYb("rtype", com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27727EcrQTnpuWeUzy(com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27729ixm(zzfkyVar.f39441RSAaYb)));
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34416EcrQTnpuWeUzy(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.containsKey("cnt")) {
            m34417RSAaYb("network_coarse", Integer.toString(bundle.getInt("cnt")));
        }
        if (bundle.containsKey("gnt")) {
            m34417RSAaYb("network_fine", Integer.toString(bundle.getInt("gnt")));
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34417RSAaYb(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        this.f36794zyhKqkFVOX.put(str, str2);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m34418lCixm() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29783vIEcrQTnp)).booleanValue()) {
            zzbak zzbakVarM30683EcrQTnpuWeUzy = this.f36795jtfZsNJMlC.m30683EcrQTnpuWeUzy();
            if (zzbakVarM30683EcrQTnpuWeUzy instanceof com.google.android.gms.ads.internal.zzk) {
                this.f36794zyhKqkFVOX.put("asv", ((com.google.android.gms.ads.internal.zzk) zzbakVarM30683EcrQTnpuWeUzy).m27368ixm());
            } else if (zzbakVarM30683EcrQTnpuWeUzy instanceof zzcni) {
                this.f36794zyhKqkFVOX.put("asv", ((zzcni) zzbakVarM30683EcrQTnpuWeUzy).m32865zyhKqkFVOX());
            } else {
                this.f36794zyhKqkFVOX.put("asv", "NA");
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map m34419ixm() {
        return this.f36794zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34421zyhKqkFVOX(zzfkq zzfkqVar) {
        zzfkp zzfkpVar = zzfkqVar.f39408EcrQTnpuWeUzy;
        List list = zzfkpVar.f39407zyhKqkFVOX;
        if (!list.isEmpty()) {
            int i = ((zzfkf) list.get(0)).f39284EcrQTnpuWeUzy;
            m34417RSAaYb("ad_format", zzfkf.m35603zyhKqkFVOX(i));
            if (i == 6) {
                this.f36794zyhKqkFVOX.put("as", true != this.f36789EcrQTnpuWeUzy.m32312YbLdHgwGPDjtfZsN() ? "0" : "1");
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29862x1804d471)).booleanValue()) {
            m34417RSAaYb("mwl", Integer.toString(list.size()));
        }
        m34417RSAaYb("gqi", zzfkpVar.f39404EcrQTnpuWeUzy.f39375EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final synchronized void m34422jtfZsNJMlC(String str, long j) {
        this.f36793puWeUzyhK.putLong(str, j);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final synchronized void m34423qkFVOXoBRSAaY(Bundle bundle) {
        this.f36793puWeUzyhK.putAll(bundle);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final synchronized Bundle m34424oBRSAaY() {
        return this.f36793puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m34420puWeUzyhK() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29888Cixm)).booleanValue()) {
            m34417RSAaYb("brr", true != this.f36792ixm.f39461zyhKqkFVOX ? UnvuQm.BFWI : "1");
        }
    }
}
