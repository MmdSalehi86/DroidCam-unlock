package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzfbq implements zzfck {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final zzfbr f38766fZsNJMl = new zzfbr(new JSONArray().toString(), new Bundle(), "");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ScheduledExecutorService f38767EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Context f38768RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String f38769lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzerw f38770ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzeby f38771puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhcg f38772zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzerr f38773jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzdxc f38774qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzfky f38775oBRSAaY;

    public zzfbq(zzhcg zzhcgVar, ScheduledExecutorService scheduledExecutorService, String str, zzerw zzerwVar, Context context, zzfky zzfkyVar, zzerr zzerrVar, zzdxc zzdxcVar, zzeby zzebyVar) {
        this.f38772zyhKqkFVOX = zzhcgVar;
        this.f38767EcrQTnpuWeUzy = scheduledExecutorService;
        this.f38769lCixm = str;
        this.f38770ixm = zzerwVar;
        this.f38768RSAaYb = context;
        this.f38775oBRSAaY = zzfkyVar;
        this.f38773jtfZsNJMlC = zzerrVar;
        this.f38774qkFVOXoBRSAaY = zzdxcVar;
        this.f38771puWeUzyhK = zzebyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final int mo35223EcrQTnpuWeUzy() {
        return 32;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0025 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m35373RSAaYb(String str, final List list, final Bundle bundle, boolean z, boolean z2) {
        final zzbxb zzbxbVar;
        zzbxb zzbxbVarM34343EcrQTnpuWeUzy;
        final zzcfw zzcfwVar = new zzcfw();
        if (z2) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30080ixm)).booleanValue()) {
                try {
                    zzbxbVarM34343EcrQTnpuWeUzy = this.f38774qkFVOXoBRSAaY.m34343EcrQTnpuWeUzy(str);
                } catch (RemoteException e) {
                    com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Couldn't create RTB adapter : ", e);
                    zzbxbVar = null;
                }
            } else {
                zzerr zzerrVar = this.f38773jtfZsNJMlC;
                zzerrVar.m35087zyhKqkFVOX(str);
                zzbxbVarM34343EcrQTnpuWeUzy = zzerrVar.m35086EcrQTnpuWeUzy(str);
            }
            zzbxbVar = zzbxbVarM34343EcrQTnpuWeUzy;
        } else {
            zzbxbVarM34343EcrQTnpuWeUzy = this.f38774qkFVOXoBRSAaY.m34343EcrQTnpuWeUzy(str);
            zzbxbVar = zzbxbVarM34343EcrQTnpuWeUzy;
        }
        if (zzbxbVar == null) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29656tfZsNJM)).booleanValue()) {
                throw null;
            }
            zzerz.m35106hKqkFVOXoBRS(str, zzcfwVar);
            return zzcfwVar;
        }
        final zzerz zzerzVar = new zzerz(str, zzbxbVar, zzcfwVar, com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30333Cixm)).booleanValue()) {
            this.f38767EcrQTnpuWeUzy.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfbp
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzerzVar.zzc();
                }
            }, ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29956puWeUzyhKqkFVO)).longValue(), TimeUnit.MILLISECONDS);
        }
        if (!z) {
            zzerzVar.m35107EcrQTnpuWeUzy();
            return zzcfwVar;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29548xm)).booleanValue()) {
            this.f38772zyhKqkFVOX.mo37762JMlC(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfbn
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f38763hKqkFVOX.m35379oBRSAaY(zzbxbVar, bundle, list, zzerzVar, zzcfwVar);
                }
            });
            return zzcfwVar;
        }
        m35374lCixm(zzbxbVar, bundle, list, zzerzVar);
        return zzcfwVar;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m35374lCixm(zzbxb zzbxbVar, Bundle bundle, List list, zzerz zzerzVar) {
        zzbxbVar.mo31941oBRSAa(ObjectWrapper.m28858xa7fb02d5(this.f38768RSAaYb), this.f38769lCixm, bundle, (Bundle) list.get(0), this.f38775oBRSAaY.f39457jtfZsNJMlC, zzerzVar);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ InterfaceFutureC0647g3 m35375ixm() {
        final String str;
        zzfbq zzfbqVar;
        String lowerCase = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30270bLdHgwGPDjtf)).booleanValue() ? this.f38775oBRSAaY.f39459qkFVOXoBRSAaY.toLowerCase(Locale.ROOT) : this.f38775oBRSAaY.f39459qkFVOXoBRSAaY;
        final Bundle bundleM34560zyhKqkFVOX = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29791QTnpuWeUzyhK)).booleanValue() ? this.f38771puWeUzyhK.m34560zyhKqkFVOX() : new Bundle();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29977qkFVOXoBR)).booleanValue()) {
            int iM32257YbLdHgwGPDjtfZsN = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32257YbLdHgwGPDjtfZsN();
            str = iM32257YbLdHgwGPDjtfZsN != 1 ? iM32257YbLdHgwGPDjtfZsN != 2 ? "EMPTY" : "INVALID" : "VALID";
        } else {
            str = "";
        }
        final ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = this.f38775oBRSAaY.f39446sNJMlCixm;
        if (jSONArray != null) {
            HashMap map = new HashMap();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("rtb_adapters");
                    String string = (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) ? "" : jSONArrayOptJSONArray.getString(0);
                    if (!TextUtils.isEmpty(string)) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
                        Bundle bundle = new Bundle();
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                bundle.putString(next, jSONObjectOptJSONObject.optString(next, ""));
                            }
                        }
                        map.put(string, new zzesa(string, true, true, false, bundle));
                    }
                } catch (JSONException e) {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(new JSONException("Malformed RTB adapter config."), "RecursiveRtbAdapterMap.parseAdapters");
                    com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Malformed RTB adapter config.", e);
                }
            }
            m35377jtfZsNJMlC(arrayList, map);
            zzfbqVar = this;
        } else if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30037XoB)).booleanValue()) {
            zzfbqVar = this;
            m35377jtfZsNJMlC(arrayList, zzfbqVar.f38770ixm.m35092RSAaYb(zzfbqVar.f38769lCixm, lowerCase));
        } else {
            zzerw zzerwVar = this.f38770ixm;
            for (Map.Entry entry : zzerwVar.m35097ixm(this.f38769lCixm, lowerCase).entrySet()) {
                String str2 = (String) entry.getKey();
                arrayList.add(m35376puWeUzyhK(str2, (List) entry.getValue(), m35378qkFVOXoBRSAaY(str2), true, true));
            }
            zzfbqVar = this;
            m35377jtfZsNJMlC(arrayList, zzerwVar.m35090EcrQTnpuWeUzy());
        }
        return zzhbw.m37799EcrQTnpuWeU(arrayList).m37794zyhKqkFVOX(new Callable() { // from class: com.google.android.gms.internal.ads.zzfbk
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                zzfbr zzfbrVar = zzfbq.f38766fZsNJMl;
                JSONArray jSONArray2 = new JSONArray();
                for (InterfaceFutureC0647g3 interfaceFutureC0647g3 : arrayList) {
                    if (((JSONObject) interfaceFutureC0647g3.get()) != null) {
                        jSONArray2.put(interfaceFutureC0647g3.get());
                    }
                }
                String str3 = str;
                Bundle bundle2 = bundleM34560zyhKqkFVOX;
                if (jSONArray2.length() != 0) {
                    return new zzfbr(jSONArray2.toString(), bundle2, str3);
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29977qkFVOXoBR)).booleanValue()) {
                    return new zzfbr(new JSONArray().toString(), bundle2, str3);
                }
                return null;
            }
        }, zzfbqVar.f38772zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzhbo m35376puWeUzyhK(final String str, final List list, final Bundle bundle, final boolean z, final boolean z2) {
        zzhbd zzhbdVar = new zzhbd() { // from class: com.google.android.gms.internal.ads.zzfbl
            @Override // com.google.android.gms.internal.ads.zzhbd
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27620zyhKqkFVOX() {
                return this.f38754zyhKqkFVOX.m35373RSAaYb(str, list, bundle, z, z2);
            }
        };
        zzhcg zzhcgVar = this.f38772zyhKqkFVOX;
        zzhbo zzhboVarM37791LdHgwGPDjtfZsNJM = zzhbo.m37791LdHgwGPDjtfZsNJM(zzhbw.m37810jtfZsNJMlC(zzhbdVar, zzhcgVar));
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30333Cixm)).booleanValue()) {
            zzhboVarM37791LdHgwGPDjtfZsNJM = (zzhbo) zzhbw.m37800lCixm(zzhboVarM37791LdHgwGPDjtfZsNJM, ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29956puWeUzyhKqkFVO)).longValue(), TimeUnit.MILLISECONDS, this.f38767EcrQTnpuWeUzy);
        }
        return (zzhbo) zzhbw.m37811qkFVOXoBRSAaY(zzhboVarM37791LdHgwGPDjtfZsNJM, Throwable.class, new zzgta() { // from class: com.google.android.gms.internal.ads.zzfbm
            @Override // com.google.android.gms.internal.ads.zzgta
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                zzfbr zzfbrVar = zzfbq.f38766fZsNJMl;
                String str2 = str;
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Error calling adapter: ".concat(String.valueOf(str2)));
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29571tfZsNJMl)).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                    return null;
                }
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(th, "rtbSignal.fetchRtbJsonInfo-".concat(String.valueOf(str2)));
                return null;
            }
        }, zzhcgVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfck
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final InterfaceFutureC0647g3 mo35224zyhKqkFVOX() {
        zzfky zzfkyVar = this.f38775oBRSAaY;
        if (zzfkyVar.f39447DjtfZsNJMl) {
            if (!Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29595ZsNJMl)).split(",")).contains(com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27727EcrQTnpuWeUzy(com.google.android.gms.ads.nonagon.signalgeneration.zzv.m27729ixm(zzfkyVar.f39441RSAaYb)))) {
                return zzhbw.m37807zyhKqkFVOX(f38766fZsNJMl);
            }
        }
        return zzhbw.m37810jtfZsNJMlC(new zzhbd() { // from class: com.google.android.gms.internal.ads.zzfbo
            @Override // com.google.android.gms.internal.ads.zzhbd
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27620zyhKqkFVOX() {
                return this.f38764zyhKqkFVOX.m35375ixm();
            }
        }, this.f38772zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m35377jtfZsNJMlC(List list, Map map) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            zzesa zzesaVar = (zzesa) ((Map.Entry) it.next()).getValue();
            String str = zzesaVar.f38183zyhKqkFVOX;
            list.add(m35376puWeUzyhK(str, Collections.singletonList(zzesaVar.f38184oBRSAaY), m35378qkFVOXoBRSAaY(str), zzesaVar.f38180EcrQTnpuWeUzy, zzesaVar.f38182ixm));
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Bundle m35378qkFVOXoBRSAaY(String str) {
        Bundle bundle = this.f38775oBRSAaY.f39441RSAaYb.f24157eUzyhK;
        if (bundle != null) {
            return bundle.getBundle(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m35379oBRSAaY(zzbxb zzbxbVar, Bundle bundle, List list, zzerz zzerzVar, zzcfw zzcfwVar) {
        try {
            m35374lCixm(zzbxbVar, bundle, list, zzerzVar);
        } catch (RemoteException e) {
            zzcfwVar.m32325ixm(e);
        }
    }
}
