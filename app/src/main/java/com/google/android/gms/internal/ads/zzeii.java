package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.Bundle;
import android.os.RemoteException;
import com.dev47apps.obsdroidcam.AbstractC1288uG;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeii extends zzcap {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzeiq f37370VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzcrq f37371RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzcbl f37372zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzhcg f37373EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final ArrayDeque f37374LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzfqj f37375jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f37376hKqkFVOX;

    public zzeii(Context context, zzhcg zzhcgVar, zzcbl zzcblVar, zzcrq zzcrqVar, zzeiq zzeiqVar, ArrayDeque arrayDeque, zzein zzeinVar, zzfqj zzfqjVar) {
        zzbiq.m31383zyhKqkFVOX(context);
        this.f37376hKqkFVOX = context;
        this.f37373EcrQTnpuWeUz = zzhcgVar;
        this.f37372zyhKqkFVO = zzcblVar;
        this.f37370VOXoBRSAa = zzeiqVar;
        this.f37371RSAaY = zzcrqVar;
        this.f37374LdHgwGPDjtfZsNJM = arrayDeque;
        this.f37375jtfZsNJMlC = zzfqjVar;
    }

    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m34787EcrQTnpuWeUzy(final zzcbd zzcbdVar, zzfpk zzfpkVar, final zzfdm zzfdmVar) {
        zzhbe zzhbeVar = new zzhbe() { // from class: com.google.android.gms.internal.ads.zzehw
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return zzfdmVar.mo32985zyhKqkFVOX().m35398zyhKqkFVOX(com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27024hKqkFVOX((Bundle) obj), zzcbdVar.f31250eUzyhK);
            }
        };
        return zzfpkVar.m35900zyhKqkFVOX(zzfpe.GMS_SIGNALS, zzhbw.m37807zyhKqkFVOX(zzcbdVar.f31256hKqkFVOX)).m35891ixm(zzhbeVar).m35887EcrQTnpuWeUzy(new zzfok() { // from class: com.google.android.gms.internal.ads.zzehx
            @Override // com.google.android.gms.internal.ads.zzfok
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ Object mo33448RSAaYb(Object obj) {
                JSONObject jSONObject = (JSONObject) obj;
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Ad request signals:");
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(jSONObject.toString(2));
                return jSONObject;
            }
        }).m35890lCixm();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    private final synchronized void m34788OXoBRSAaYbL() {
        int iIntValue = ((Long) zzbkx.f30590EcrQTnpuWeUzy.m31482oBRSAaY()).intValue();
        while (true) {
            ArrayDeque arrayDeque = this.f37374LdHgwGPDjtfZsNJM;
            if (arrayDeque.size() >= iIntValue) {
                arrayDeque.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: 㭃wᰈáᴄG㼾PᙡD㥉j㧨Çጺtዤâ㚕Û㴇f㿡ÁṪàᄳZ, reason: contains not printable characters */
    public static InterfaceFutureC0647g3 m34789wGPDjtfZ(InterfaceFutureC0647g3 interfaceFutureC0647g3, zzfpk zzfpkVar, zzbui zzbuiVar, zzfqg zzfqgVar, zzfpw zzfpwVar) {
        zzbty zzbtyVarM31759zyhKqkFVOX = zzbuiVar.m31759zyhKqkFVOX("AFMA_getAdDictionary", zzbuf.f30922zyhKqkFVOX, new zzbua() { // from class: com.google.android.gms.internal.ads.zzeic
            @Override // com.google.android.gms.internal.ads.zzbua
            /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
            public final /* synthetic */ Object mo31755sNJMlCixm(JSONObject jSONObject) {
                return new zzcbf(jSONObject);
            }
        });
        zzfqf.m35981EcrQTnpuWeUzy(interfaceFutureC0647g3, zzfpwVar);
        zzfor zzforVarM35890lCixm = zzfpkVar.m35900zyhKqkFVOX(zzfpe.BUILD_URL, interfaceFutureC0647g3).m35891ixm(zzbtyVarM31759zyhKqkFVOX).m35890lCixm();
        zzfqf.m35986jtfZsNJMlC(zzforVarM35890lCixm, zzfqgVar, zzfpwVar);
        return zzforVarM35890lCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcaq
    /* JADX INFO: renamed from: ᐩÞ㦦ö㐏Ò㱸äᄽo㛻BᨡíỞü㑿Î㴟Ôᄦý㰗RᅝS㡴AᄙÑ㘝aⳝê㼷ã㿂æ㱖YヺÐᙧb㫞Ó㽤Lⁱd㠮Hⴝìᩔg㔃w㝟á㭉GឨPᩈDフj㽧Ç */
    public final void mo32044x1c29ad96(zzcbd zzcbdVar, zzcau zzcauVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30350ixm)).booleanValue() && (bundle = zzcbdVar.f31250eUzyhK) != null) {
            bundle.putLong(zzdyu.SERVICE_CONNECTED.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        m34796WeUzyhKqkFVO(m34794XoBRSAaYbLdHgw(zzcbdVar, Binder.getCallingUid()), zzcauVar, zzcbdVar);
    }

    /* JADX INFO: renamed from: ᾬÚ㶳z㢅ûᵴy㽱Å㥀ÃⳘÄ㥕ïᴣÝ㹕hᾮôḷKℍÏ㭰Â㨔q㝅Íℹk㰬F㰕V㰿çᱭO㐌Õ㝚ØᵤXቯÞᛡöₕÒ㹖äṱoヨB㢍íኺüᆧÎ, reason: contains not printable characters */
    public final synchronized zzeid m34790xd324ba0f(String str) {
        Iterator it = this.f37374LdHgwGPDjtfZsNJM.iterator();
        while (it.hasNext()) {
            zzeid zzeidVar = (zzeid) it.next();
            if (zzeidVar.f37362ixm.equals(str)) {
                it.remove();
                return zzeidVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34791RSAaY(String str) {
        if (((Boolean) zzbkx.f30591zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            return m34790xd324ba0f(str) == null ? zzhbw.m37805ixm(new Exception("URL to be removed not found for cache key: ".concat(String.valueOf(str)))) : zzhbw.m37807zyhKqkFVOX(new zzehs(this));
        }
        return zzhbw.m37805ixm(new Exception("Split request is disabled."));
    }

    @Override // com.google.android.gms.internal.ads.zzcaq
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final void mo32045YbLdHgwG(String str) {
        int callingUid = Binder.getCallingUid();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30008qkFVOXoB)).booleanValue()) {
            String str2 = (String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29798IEcrQTn);
            if (str2.isEmpty()) {
                return;
            }
            Iterable<String> iterableM37401RSAaYb = zzgty.m37400zyhKqkFVOX(zzgsx.m37364EcrQTnpuWeUzy(',')).m37401RSAaYb(str2);
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("AdRequestServiceImpl: Preconnecting");
            for (String str3 : iterableM37401RSAaYb) {
                Context context = this.f37376hKqkFVOX;
                zzeim zzeimVar = new zzeim(context, str, this.f37372zyhKqkFVO, callingUid, "HEAD");
                HashMap map = new HashMap();
                map.put("User-Agent", com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY().m27323VOXoBRSAaYb(context, str));
                try {
                    zzeil zzeilVarM34800zyhKqkFVOX = zzeimVar.mo33448RSAaYb(new zzeik(str3, 30000, map, new byte[0], "", false));
                    if (zzeilVarM34800zyhKqkFVOX.f37390zyhKqkFVOX != 200) {
                        int i = zzeilVarM34800zyhKqkFVOX.f37390zyhKqkFVOX;
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 32);
                        sb.append("Unexpected preconnect response: ");
                        sb.append(i);
                        throw new RemoteException(sb.toString());
                    }
                } catch (Exception e) {
                    throw new RemoteException(e.getMessage());
                }
            }
        }
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34792hKqkFVOXoBRS(final zzcbd zzcbdVar, int i) {
        zzeid zzeidVarM34790xd324ba0f;
        zzfor zzforVarM35890lCixm;
        zzbtz zzbtzVarM27415xm = com.google.android.gms.ads.internal.zzt.m27415xm();
        Context context = this.f37376hKqkFVOX;
        zzbui zzbuiVarM31754zyhKqkFVOX = zzbtzVarM27415xm.m31754zyhKqkFVOX(context, VersionInfoParcel.m26990x30d4d93a(), this.f37375jtfZsNJMlC);
        zzfdm zzfdmVarMo32887zyhKqkFVOX = this.f37371RSAaY.mo32887zyhKqkFVOX(zzcbdVar, i);
        zzbty zzbtyVarM31759zyhKqkFVOX = zzbuiVarM31754zyhKqkFVOX.m31759zyhKqkFVOX("google.afma.response.normalize", zzeif.f37364RSAaYb, zzbuf.f30921EcrQTnpuWeUzy);
        if (((Boolean) zzbkx.f30591zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            zzeidVarM34790xd324ba0f = m34790xd324ba0f(zzcbdVar.f31244lCixm);
            if (zzeidVarM34790xd324ba0f == null) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Request contained a PoolKey but no matching parameters were found.");
            }
        } else {
            String str = zzcbdVar.f31245EcrQTnpuWeU;
            zzeidVarM34790xd324ba0f = null;
            if (str != null && !str.isEmpty()) {
                com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Request contained a PoolKey but split request is disabled.");
            }
        }
        zzeid zzeidVar = zzeidVarM34790xd324ba0f;
        zzfpw zzfpwVarM21584zyhKqkFVOX = zzeidVar == null ? AbstractC1288uG.m21584zyhKqkFVOX(context, 9) : zzeidVar.f37361RSAaYb;
        zzfqg zzfqgVarMo32983RSAaYb = zzfdmVarMo32887zyhKqkFVOX.mo32983RSAaYb();
        zzfqgVarMo32983RSAaYb.m35989EcrQTnpuWeUzy(zzcbdVar.f31256hKqkFVOX.getStringArrayList("ad_types"));
        zzeip zzeipVar = new zzeip(zzcbdVar.f31249zyhKqkFVO, zzfqgVarMo32983RSAaYb, zzfpwVarM21584zyhKqkFVOX);
        zzeim zzeimVar = new zzeim(context, zzcbdVar.f31253EcrQTnpuWeUz.f24340hKqkFVOX, this.f37372zyhKqkFVO, i, null);
        zzfpk zzfpkVarMo32984ixm = zzfdmVarMo32887zyhKqkFVOX.mo32984ixm();
        zzfpw zzfpwVarM21584zyhKqkFVOX2 = AbstractC1288uG.m21584zyhKqkFVOX(context, 11);
        if (zzeidVar == null) {
            final InterfaceFutureC0647g3 interfaceFutureC0647g3M34787EcrQTnpuWeUzy = m34787EcrQTnpuWeUzy(zzcbdVar, zzfpkVarMo32984ixm, zzfdmVarMo32887zyhKqkFVOX);
            final InterfaceFutureC0647g3 interfaceFutureC0647g3M34789wGPDjtfZ = m34789wGPDjtfZ(interfaceFutureC0647g3M34787EcrQTnpuWeUzy, zzfpkVarMo32984ixm, zzbuiVarM31754zyhKqkFVOX, zzfqgVarMo32983RSAaYb, zzfpwVarM21584zyhKqkFVOX);
            zzfpw zzfpwVarM21584zyhKqkFVOX3 = AbstractC1288uG.m21584zyhKqkFVOX(context, 10);
            final zzfor zzforVarM35890lCixm2 = zzfpkVarMo32984ixm.m35898EcrQTnpuWeUzy(zzfpe.HTTP, interfaceFutureC0647g3M34789wGPDjtfZ, interfaceFutureC0647g3M34787EcrQTnpuWeUzy).m35882zyhKqkFVOX(new Callable() { // from class: com.google.android.gms.internal.ads.zzeib
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    zzcbf zzcbfVar = (zzcbf) interfaceFutureC0647g3M34789wGPDjtfZ.get();
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30350ixm)).booleanValue() && (bundle = zzcbdVar.f31250eUzyhK) != null) {
                        bundle.putLong(zzdyu.GET_AD_DICTIONARY_SDKCORE_START.m34390RSAaYb(), zzcbfVar.m32066fZsNJMl());
                        bundle.putLong(zzdyu.GET_AD_DICTIONARY_SDKCORE_END.m34390RSAaYb(), zzcbfVar.m32072YbLdHgwGPDjtfZsN());
                    }
                    return new zzeio((JSONObject) interfaceFutureC0647g3M34787EcrQTnpuWeUzy.get(), zzcbfVar);
                }
            }).m35887EcrQTnpuWeUzy(zzeipVar).m35887EcrQTnpuWeUzy(zzfqf.m35983ixm(zzfpwVarM21584zyhKqkFVOX3)).m35887EcrQTnpuWeUzy(zzeimVar).m35890lCixm();
            zzfqf.m35982RSAaYb(zzforVarM35890lCixm2, zzfqgVarMo32983RSAaYb, zzfpwVarM21584zyhKqkFVOX3);
            zzfqf.m35981EcrQTnpuWeUzy(zzforVarM35890lCixm2, zzfpwVarM21584zyhKqkFVOX2);
            zzforVarM35890lCixm = zzfpkVarMo32984ixm.m35898EcrQTnpuWeUzy(zzfpe.PRE_PROCESS, interfaceFutureC0647g3M34787EcrQTnpuWeUzy, interfaceFutureC0647g3M34789wGPDjtfZ, zzforVarM35890lCixm2).m35882zyhKqkFVOX(new Callable() { // from class: com.google.android.gms.internal.ads.zzehu
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    Bundle bundle;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30350ixm)).booleanValue() && (bundle = zzcbdVar.f31250eUzyhK) != null) {
                        bundle.putLong(zzdyu.HTTP_RESPONSE_READY.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
                    }
                    return new zzeif((zzeil) zzforVarM35890lCixm2.get(), (JSONObject) interfaceFutureC0647g3M34787EcrQTnpuWeUzy.get(), (zzcbf) interfaceFutureC0647g3M34789wGPDjtfZ.get());
                }
            }).m35891ixm(zzbtyVarM31759zyhKqkFVOX).m35890lCixm();
        } else {
            zzeio zzeioVar = new zzeio(zzeidVar.f37360EcrQTnpuWeUzy, zzeidVar.f37363zyhKqkFVOX);
            zzfpw zzfpwVarM21584zyhKqkFVOX4 = AbstractC1288uG.m21584zyhKqkFVOX(context, 10);
            final zzfor zzforVarM35890lCixm3 = zzfpkVarMo32984ixm.m35900zyhKqkFVOX(zzfpe.HTTP, zzhbw.m37807zyhKqkFVOX(zzeioVar)).m35887EcrQTnpuWeUzy(zzeipVar).m35887EcrQTnpuWeUzy(zzfqf.m35983ixm(zzfpwVarM21584zyhKqkFVOX4)).m35887EcrQTnpuWeUzy(zzeimVar).m35890lCixm();
            zzfqf.m35982RSAaYb(zzforVarM35890lCixm3, zzfqgVarMo32983RSAaYb, zzfpwVarM21584zyhKqkFVOX4);
            final InterfaceFutureC0647g3 interfaceFutureC0647g3M37807zyhKqkFVOX = zzhbw.m37807zyhKqkFVOX(zzeidVar);
            zzfqf.m35981EcrQTnpuWeUzy(zzforVarM35890lCixm3, zzfpwVarM21584zyhKqkFVOX2);
            zzforVarM35890lCixm = zzfpkVarMo32984ixm.m35898EcrQTnpuWeUzy(zzfpe.PRE_PROCESS, zzforVarM35890lCixm3, interfaceFutureC0647g3M37807zyhKqkFVOX).m35882zyhKqkFVOX(new Callable() { // from class: com.google.android.gms.internal.ads.zzehv
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    zzeil zzeilVar = (zzeil) zzforVarM35890lCixm3.get();
                    InterfaceFutureC0647g3 interfaceFutureC0647g3 = interfaceFutureC0647g3M37807zyhKqkFVOX;
                    return new zzeif(zzeilVar, ((zzeid) interfaceFutureC0647g3.get()).f37360EcrQTnpuWeUzy, ((zzeid) interfaceFutureC0647g3.get()).f37363zyhKqkFVOX);
                }
            }).m35891ixm(zzbtyVarM31759zyhKqkFVOX).m35890lCixm();
        }
        zzfqf.m35982RSAaYb(zzforVarM35890lCixm, zzfqgVarMo32983RSAaYb, zzfpwVarM21584zyhKqkFVOX2);
        return zzforVarM35890lCixm;
    }

    /* JADX INFO: renamed from: ㅐÑᘕa㼋êᣎã㓶æᛉY㚈Ð㜍b㶷ÓሞLᢽdḬHየì㠼g㖈wἾáᘊGጮPⲖD㞙jᾄÇ㧶t㫅âⱠÛ㗑f㹩Áㄚà㹳ZユèᲝÙ㶀s㪨N㑭J, reason: contains not printable characters */
    public final synchronized void m34793xdf894851(zzeid zzeidVar) {
        m34788OXoBRSAaYbL();
        this.f37374LdHgwGPDjtfZsNJM.addLast(zzeidVar);
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34794XoBRSAaYbLdHgw(final zzcbd zzcbdVar, int i) {
        zzbtz zzbtzVarM27415xm = com.google.android.gms.ads.internal.zzt.m27415xm();
        Context context = this.f37376hKqkFVOX;
        zzbui zzbuiVarM31754zyhKqkFVOX = zzbtzVarM27415xm.m31754zyhKqkFVOX(context, VersionInfoParcel.m26990x30d4d93a(), this.f37375jtfZsNJMlC);
        if (!((Boolean) zzbld.f30637zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            return zzhbw.m37805ixm(new Exception("Signal collection disabled."));
        }
        zzfdm zzfdmVarMo32887zyhKqkFVOX = this.f37371RSAaY.mo32887zyhKqkFVOX(zzcbdVar, i);
        final zzfcn zzfcnVarMo32982EcrQTnpuWeUzy = zzfdmVarMo32887zyhKqkFVOX.mo32982EcrQTnpuWeUzy();
        zzbty zzbtyVarM31759zyhKqkFVOX = zzbuiVarM31754zyhKqkFVOX.m31759zyhKqkFVOX("google.afma.request.getSignals", zzbuf.f30922zyhKqkFVOX, zzbuf.f30921EcrQTnpuWeUzy);
        zzfpw zzfpwVarM21584zyhKqkFVOX = AbstractC1288uG.m21584zyhKqkFVOX(context, 22);
        zzfpk zzfpkVarMo32984ixm = zzfdmVarMo32887zyhKqkFVOX.mo32984ixm();
        zzfpe zzfpeVar = zzfpe.GET_SIGNALS;
        Bundle bundle = zzcbdVar.f31256hKqkFVOX;
        zzfor zzforVarM35890lCixm = zzfpkVarMo32984ixm.m35900zyhKqkFVOX(zzfpeVar, zzhbw.m37807zyhKqkFVOX(bundle)).m35887EcrQTnpuWeUzy(zzfqf.m35983ixm(zzfpwVarM21584zyhKqkFVOX)).m35891ixm(new zzhbe() { // from class: com.google.android.gms.internal.ads.zzehz
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) throws JSONException {
                return zzfcnVarMo32982EcrQTnpuWeUzy.m35398zyhKqkFVOX(com.google.android.gms.ads.internal.client.zzay.m26560zyhKqkFVOX().m27024hKqkFVOX((Bundle) obj), zzcbdVar.f31250eUzyhK);
            }
        }).m35889fZsNJMl(zzfpe.JS_SIGNALS).m35891ixm(zzbtyVarM31759zyhKqkFVOX).m35890lCixm();
        zzfqg zzfqgVarMo32983RSAaYb = zzfdmVarMo32887zyhKqkFVOX.mo32983RSAaYb();
        zzfqgVarMo32983RSAaYb.m35989EcrQTnpuWeUzy(bundle.getStringArrayList("ad_types"));
        zzfqgVarMo32983RSAaYb.m35990RSAaYb(bundle.getBundle("extras"));
        zzfqf.m35988oBRSAaY(zzforVarM35890lCixm, zzfqgVarMo32983RSAaYb, zzfpwVarM21584zyhKqkFVOX);
        if (((Boolean) zzbkq.f30555fZsNJMl.m31482oBRSAaY()).booleanValue()) {
            final zzeiq zzeiqVar = this.f37370VOXoBRSAa;
            Objects.requireNonNull(zzeiqVar);
            zzforVarM35890lCixm.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeig
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzeiqVar.m34803zyhKqkFVOX();
                }
            }, this.f37373EcrQTnpuWeUz);
        }
        return zzforVarM35890lCixm;
    }

    /* JADX INFO: renamed from: 㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: contains not printable characters */
    public final /* synthetic */ InputStream m34795QTnpuWeUzyhK(InterfaceFutureC0647g3 interfaceFutureC0647g3, InterfaceFutureC0647g3 interfaceFutureC0647g4, zzcbd zzcbdVar, zzfpw zzfpwVar) {
        String strM32067lCixm = ((zzcbf) interfaceFutureC0647g3.get()).m32067lCixm();
        m34793xdf894851(new zzeid((zzcbf) interfaceFutureC0647g3.get(), (JSONObject) interfaceFutureC0647g4.get(), zzcbdVar.f31244lCixm, strM32067lCixm, zzfpwVar));
        return new ByteArrayInputStream(strM32067lCixm.getBytes(StandardCharsets.UTF_8));
    }

    @Override // com.google.android.gms.internal.ads.zzcaq
    /* JADX INFO: renamed from: 㲝wᎋáẶG㵚PㅊDចj㑑ÇⅫtርâゅÛᣌf㦉Á㜧àពZᭇè㢊Ù㴅sẝNⵛJᗵÀ㴺ð㔇M䀀éᆍú㦠lᵕþ㠑ùᩋò㓬ÿ */
    public final void mo32046wGPDjtfZsNJMl(zzcbd zzcbdVar, zzcau zzcauVar) {
        m34796WeUzyhKqkFVO(m34797gwGPDjtfZsNJMl(zzcbdVar, Binder.getCallingUid()), zzcauVar, zzcbdVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcaq
    /* JADX INFO: renamed from: 㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi */
    public final void mo32049ZsNJMlCi(zzcam zzcamVar, zzcav zzcavVar) {
        if (((Boolean) zzblf.f30640zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            this.f37371RSAaY.mo32898jtfZsNJMlC();
            String str = zzcamVar.f31228hKqkFVOX;
            zzhbw.m37812OXoBRSAaYbL(zzhbw.m37807zyhKqkFVOX(null), new zzehr(this, zzcavVar, zzcamVar), zzcfr.f31540puWeUzyhK);
        } else {
            try {
                zzcavVar.m32054ZsNJMlCi("", zzcamVar);
            } catch (RemoteException e) {
                com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Service can't call client", e);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcaq
    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ */
    public final void mo32047VOXoBRSAa(String str, zzcau zzcauVar) {
        m34796WeUzyhKqkFVO(m34791RSAaY(str), zzcauVar, null);
    }

    @Override // com.google.android.gms.internal.ads.zzcaq
    /* JADX INFO: renamed from: 㹁øᨺT㢝nᘾÌ㐸pᶅuᘿW㪓õႴeᾚUᚍÈዼÉᗾÚᔈzぎûნy㗔Å㾅Ã㗜ÄㄱïჿÝႣh㾞ôᄸKⲥÏ */
    public final void mo32048TnpuWeUzyhK(zzcbd zzcbdVar, zzcau zzcauVar) {
        Bundle bundle;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30350ixm)).booleanValue() && (bundle = zzcbdVar.f31250eUzyhK) != null) {
            bundle.putLong(zzdyu.SERVICE_CONNECTED.m34390RSAaYb(), com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX());
        }
        InterfaceFutureC0647g3 interfaceFutureC0647g3M34792hKqkFVOXoBRS = m34792hKqkFVOXoBRS(zzcbdVar, Binder.getCallingUid());
        m34796WeUzyhKqkFVO(interfaceFutureC0647g3M34792hKqkFVOXoBRS, zzcauVar, zzcbdVar);
        if (((Boolean) zzbkq.f30557lCixm.m31482oBRSAaY()).booleanValue()) {
            final zzeiq zzeiqVar = this.f37370VOXoBRSAa;
            Objects.requireNonNull(zzeiqVar);
            interfaceFutureC0647g3M34792hKqkFVOXoBRS.mo2251qkFVOXoB(new Runnable() { // from class: com.google.android.gms.internal.ads.zzeih
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzeiqVar.m34803zyhKqkFVOX();
                }
            }, this.f37373EcrQTnpuWeUz);
        }
    }

    /* JADX INFO: renamed from: 㾼Wⷈõᬐe㓙U㯡ÈᯑÉ㲒Úーzᴃûᥟy㫩Å㳧Ã㦔Ä㮴ïΐÝ㟩h㸆ô〡K㩛ÏずÂ㩺qᏱÍ㢛k㩽FⲕV㯷ç㭅O㥙Õ, reason: contains not printable characters */
    public final void m34796WeUzyhKqkFVO(InterfaceFutureC0647g3 interfaceFutureC0647g3, zzcau zzcauVar, zzcbd zzcbdVar) {
        zzhbw.m37812OXoBRSAaYbL(zzhbw.m37798fZsNJMl(interfaceFutureC0647g3, new zzhbe(this) { // from class: com.google.android.gms.internal.ads.zzeia
            @Override // com.google.android.gms.internal.ads.zzhbe
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public final /* synthetic */ InterfaceFutureC0647g3 mo27345RSAaYb(Object obj) {
                return zzhbw.m37807zyhKqkFVOX(zzflz.m35793zyhKqkFVOX((InputStream) obj));
            }
        }, zzcfr.f31541zyhKqkFVOX), new zzeht(this, zzcbdVar, zzcauVar), zzcfr.f31540puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final InterfaceFutureC0647g3 m34797gwGPDjtfZsNJMl(final zzcbd zzcbdVar, int i) {
        if (!((Boolean) zzbkx.f30591zyhKqkFVOX.m31482oBRSAaY()).booleanValue()) {
            return zzhbw.m37805ixm(new Exception("Split request is disabled."));
        }
        zzfmu zzfmuVar = zzcbdVar.f31251ZsNJMlCixm;
        if (zzfmuVar == null) {
            return zzhbw.m37805ixm(new Exception("Pool configuration missing from request."));
        }
        if (zzfmuVar.f39557LdHgwGPDjtfZsNJM == 0 || zzfmuVar.f39558jtfZsNJMlC == 0) {
            return zzhbw.m37805ixm(new Exception("Caching is disabled."));
        }
        Context context = this.f37376hKqkFVOX;
        zzbui zzbuiVarM31754zyhKqkFVOX = com.google.android.gms.ads.internal.zzt.m27415xm().m31754zyhKqkFVOX(context, VersionInfoParcel.m26990x30d4d93a(), this.f37375jtfZsNJMlC);
        zzfdm zzfdmVarMo32887zyhKqkFVOX = this.f37371RSAaY.mo32887zyhKqkFVOX(zzcbdVar, i);
        zzfpk zzfpkVarMo32984ixm = zzfdmVarMo32887zyhKqkFVOX.mo32984ixm();
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34787EcrQTnpuWeUzy = m34787EcrQTnpuWeUzy(zzcbdVar, zzfpkVarMo32984ixm, zzfdmVarMo32887zyhKqkFVOX);
        zzfqg zzfqgVarMo32983RSAaYb = zzfdmVarMo32887zyhKqkFVOX.mo32983RSAaYb();
        final zzfpw zzfpwVarM21584zyhKqkFVOX = AbstractC1288uG.m21584zyhKqkFVOX(context, 9);
        final InterfaceFutureC0647g3 interfaceFutureC0647g3M34789wGPDjtfZ = m34789wGPDjtfZ(interfaceFutureC0647g3M34787EcrQTnpuWeUzy, zzfpkVarMo32984ixm, zzbuiVarM31754zyhKqkFVOX, zzfqgVarMo32983RSAaYb, zzfpwVarM21584zyhKqkFVOX);
        return zzfpkVarMo32984ixm.m35898EcrQTnpuWeUzy(zzfpe.GET_URL_AND_CACHE_KEY, interfaceFutureC0647g3M34787EcrQTnpuWeUzy, interfaceFutureC0647g3M34789wGPDjtfZ).m35882zyhKqkFVOX(new Callable() { // from class: com.google.android.gms.internal.ads.zzehy
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f37347zyhKqkFVOX.m34795QTnpuWeUzyhK(interfaceFutureC0647g3M34789wGPDjtfZ, interfaceFutureC0647g3M34787EcrQTnpuWeUzy, zzcbdVar, zzfpwVarM21584zyhKqkFVOX);
            }
        }).m35890lCixm();
    }
}
