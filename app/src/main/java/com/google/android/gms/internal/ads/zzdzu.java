package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.google.android.gms.ads.nonagon.util.logging.csi.CsiUrlBuilder;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public class zzdzu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f36831EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.client.zzu f36832RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final AtomicReference f36833lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Executor f36834ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final AtomicBoolean f36835puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Map f36836zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final CsiUrlBuilder f36837jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f36838qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f36839oBRSAaY;

    public zzdzu(Executor executor, com.google.android.gms.ads.internal.util.client.zzu zzuVar, CsiUrlBuilder csiUrlBuilder, Context context) {
        this.f36836zyhKqkFVOX = new HashMap();
        this.f36835puWeUzyhK = new AtomicBoolean();
        this.f36833lCixm = new AtomicReference(new Bundle());
        this.f36834ixm = executor;
        this.f36832RSAaYb = zzuVar;
        this.f36839oBRSAaY = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29808zyhKqkFV)).booleanValue();
        this.f36837jtfZsNJMlC = csiUrlBuilder;
        this.f36838qkFVOXoBRSAaY = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30357WeUzyhKqkFVO)).booleanValue();
        this.f36831EcrQTnpuWeUzy = context;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34448EcrQTnpuWeUzy(Map map) {
        if (map.isEmpty()) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Empty paramMap.");
            return;
        }
        m34451zyhKqkFVOX(map);
        final String strM27744zyhKqkFVOX = this.f36837jtfZsNJMlC.m27744zyhKqkFVOX(map);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(strM27744zyhKqkFVOX);
        boolean z = Boolean.parseBoolean((String) map.get("scar"));
        if (this.f36839oBRSAaY) {
            if (!z || this.f36838qkFVOXoBRSAaY) {
                this.f36834ixm.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdzt
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f36830hKqkFVOX.f36832RSAaYb.m27066ixm(strM27744zyhKqkFVOX, null);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ConcurrentHashMap m34449RSAaYb() {
        return new ConcurrentHashMap(this.f36836zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m34450ixm(Map map) {
        return this.f36837jtfZsNJMlC.m27744zyhKqkFVOX(map);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34451zyhKqkFVOX(Map map) {
        if (map == null || map.isEmpty()) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Empty or null paramMap.");
            return;
        }
        if (!this.f36835puWeUzyhK.getAndSet(true)) {
            final String str = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29839WeUzyhKqkFV);
            this.f36833lCixm.set(com.google.android.gms.ads.internal.util.zzac.m27082ixm(this.f36831EcrQTnpuWeUzy, str, new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.google.android.gms.internal.ads.zzdzs
                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                public final /* synthetic */ void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str2) {
                    this.f36828hKqkFVOX.m34453qkFVOXoBRSAaY(str, sharedPreferences, str2);
                }
            }));
        }
        Bundle bundle = (Bundle) this.f36833lCixm.get();
        for (String str2 : bundle.keySet()) {
            map.put(str2, String.valueOf(bundle.get(str2)));
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m34452jtfZsNJMlC(Map map) {
        if (map.isEmpty()) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Empty paramMap.");
            return;
        }
        m34451zyhKqkFVOX(map);
        final String strM27744zyhKqkFVOX = this.f36837jtfZsNJMlC.m27744zyhKqkFVOX(map);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(strM27744zyhKqkFVOX);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29764lCixm)).booleanValue() || this.f36839oBRSAaY) {
            this.f36834ixm.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdzr
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f36826hKqkFVOX.f36832RSAaYb.m27066ixm(strM27744zyhKqkFVOX, null);
                }
            });
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m34453qkFVOXoBRSAaY(String str, SharedPreferences sharedPreferences, String str2) {
        this.f36833lCixm.set(com.google.android.gms.ads.internal.util.zzac.m27081EcrQTnpuWeUzy(this.f36831EcrQTnpuWeUzy, str));
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.util.client.zzt m34454oBRSAaY(Map map) {
        if (map.isEmpty()) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Empty paramMap.");
            return com.google.android.gms.ads.internal.util.client.zzt.SUCCESS;
        }
        String strM27744zyhKqkFVOX = this.f36837jtfZsNJMlC.m27744zyhKqkFVOX(map);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(strM27744zyhKqkFVOX);
        return this.f36832RSAaYb.m27066ixm(strM27744zyhKqkFVOX, null);
    }
}
