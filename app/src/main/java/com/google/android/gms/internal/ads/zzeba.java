package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.JsonReader;
import com.google.android.gms.ads.RequestConfiguration;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeba extends zzbqs {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Map f36887VOXoBRSAa = new HashMap();

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzeay f36888EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzebd f36889hKqkFVOX;

    public zzeba(zzebd zzebdVar, zzeay zzeayVar) {
        this.f36889hKqkFVOX = zzebdVar;
        this.f36888EcrQTnpuWeUz = zzeayVar;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public static com.google.android.gms.ads.internal.client.zzm m34530gwGPDjtfZsNJMl(Map map) {
        com.google.android.gms.ads.internal.client.zzn zznVar = new com.google.android.gms.ads.internal.client.zzn();
        String str = (String) map.get("ad_request");
        if (str == null) {
            return zznVar.m26882zyhKqkFVOX();
        }
        JsonReader jsonReader = new JsonReader(new StringReader(Uri.decode(str)));
        try {
            jsonReader.beginObject();
            while (jsonReader.hasNext()) {
                String strNextName = jsonReader.nextName();
                switch (strNextName.hashCode()) {
                    case -1289032093:
                        if (!strNextName.equals("extras")) {
                            jsonReader.skipValue();
                        } else {
                            jsonReader.beginObject();
                            Bundle bundle = new Bundle();
                            while (jsonReader.hasNext()) {
                                bundle.putString(jsonReader.nextName(), jsonReader.nextString());
                            }
                            jsonReader.endObject();
                            zznVar.m26877EcrQTnpuWeUzy(bundle);
                        }
                        break;
                    case -839117230:
                        if (!strNextName.equals("isTestDevice")) {
                            jsonReader.skipValue();
                        } else {
                            zznVar.m26878RSAaYb(jsonReader.nextBoolean());
                        }
                        break;
                    case -733436947:
                        if (!strNextName.equals("tagForUnderAgeOfConsent")) {
                            jsonReader.skipValue();
                        } else if (!jsonReader.nextBoolean()) {
                            zznVar.m26883jtfZsNJMlC(0);
                        } else {
                            zznVar.m26883jtfZsNJMlC(1);
                        }
                        break;
                    case -99890337:
                        if (!strNextName.equals("httpTimeoutMillis")) {
                            jsonReader.skipValue();
                        } else {
                            zznVar.m26881puWeUzyhK(jsonReader.nextInt());
                        }
                        break;
                    case 523149226:
                        if (!strNextName.equals("keywords")) {
                            jsonReader.skipValue();
                        } else {
                            jsonReader.beginArray();
                            ArrayList arrayList = new ArrayList();
                            while (jsonReader.hasNext()) {
                                arrayList.add(jsonReader.nextString());
                            }
                            jsonReader.endArray();
                            zznVar.m26880ixm(arrayList);
                        }
                        break;
                    case 597632527:
                        if (!strNextName.equals("maxAdContentRating")) {
                            jsonReader.skipValue();
                        } else {
                            String strNextString = jsonReader.nextString();
                            if (RequestConfiguration.f23889jtfZsNJMlC.contains(strNextString)) {
                                zznVar.m26884qkFVOXoBRSAaY(strNextString);
                            }
                        }
                        break;
                    case 1411582723:
                        if (!strNextName.equals("tagForChildDirectedTreatment")) {
                            jsonReader.skipValue();
                        } else if (!jsonReader.nextBoolean()) {
                            zznVar.m26885oBRSAaY(0);
                        } else {
                            zznVar.m26885oBRSAaY(1);
                        }
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            }
            jsonReader.endObject();
        } catch (IOException unused) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Ad Request json was malformed, parsing ended early.");
        }
        com.google.android.gms.ads.internal.client.zzm zzmVarM26882zyhKqkFVOX = zznVar.m26882zyhKqkFVOX();
        Bundle bundle2 = zzmVarM26882zyhKqkFVOX.f24157eUzyhK;
        Bundle bundle3 = bundle2.getBundle("com.google.ads.mediation.admob.AdMobAdapter");
        if (bundle3 == null) {
            bundle3 = zzmVarM26882zyhKqkFVOX.f24152VOXoBRSAa;
            bundle2.putBundle("com.google.ads.mediation.admob.AdMobAdapter", bundle3);
        }
        return new com.google.android.gms.ads.internal.client.zzm(zzmVarM26882zyhKqkFVOX.f24174hKqkFVOX, zzmVarM26882zyhKqkFVOX.f24164EcrQTnpuWeUz, bundle3, zzmVarM26882zyhKqkFVOX.f24154RSAaY, zzmVarM26882zyhKqkFVOX.f24167LdHgwGPDjtfZsNJM, zzmVarM26882zyhKqkFVOX.f24171jtfZsNJMlC, zzmVarM26882zyhKqkFVOX.f24156zyhKqkFVO, zzmVarM26882zyhKqkFVOX.f24147lCixm, zzmVarM26882zyhKqkFVOX.f24158ZsNJMlCixm, zzmVarM26882zyhKqkFVOX.f24151EcrQTnpuWeU, zzmVarM26882zyhKqkFVOX.f24163Cixm, zzmVarM26882zyhKqkFVOX.f24155XoBRSAaYbLdHgw, bundle2, zzmVarM26882zyhKqkFVOX.f24160OXoBRSAa, zzmVarM26882zyhKqkFVOX.f24166YbLdHgw, zzmVarM26882zyhKqkFVOX.f24149OXoBRS, zzmVarM26882zyhKqkFVOX.f24148xb13f1487, zzmVarM26882zyhKqkFVOX.f24169VOXoBRSAaYb, zzmVarM26882zyhKqkFVOX.f24162sNJMlCixm, zzmVarM26882zyhKqkFVOX.f24150zyhKq, zzmVarM26882zyhKqkFVOX.f24161YbLdHgwGPDjtfZsN, zzmVarM26882zyhKqkFVOX.f24170Cixm, zzmVarM26882zyhKqkFVOX.f24159x6428a58a, zzmVarM26882zyhKqkFVOX.f24168ixm, zzmVarM26882zyhKqkFVOX.f24172Cixm, zzmVarM26882zyhKqkFVOX.f24153LdHgwGPDjtfZ, zzmVarM26882zyhKqkFVOX.f24173tfZsNJMlCixm);
    }

    @Override // com.google.android.gms.internal.ads.zzbqt
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo31679RSAaYb() {
        this.f36887VOXoBRSAa.clear();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzbqt
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final void mo31677sNJMlCixm(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29776xc99abca7)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("Received H5 gmsg: ".concat(String.valueOf(str)));
            Uri uri = Uri.parse(str);
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            Map mapM27294ixm = com.google.android.gms.ads.internal.util.zzs.m27294ixm(uri);
            String str2 = (String) mapM27294ixm.get("action");
            if (TextUtils.isEmpty(str2)) {
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("H5 gmsg did not contain an action");
                return;
            }
            int iHashCode = str2.hashCode();
            if (iHashCode != 579053441) {
                if (iHashCode == 871091088 && str2.equals("initialize")) {
                    this.f36887VOXoBRSAa.clear();
                    this.f36888EcrQTnpuWeUz.m34518zyhKqkFVOX();
                    return;
                }
            } else if (str2.equals("dispose_all")) {
                Map map = this.f36887VOXoBRSAa;
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    ((zzeau) it.next()).zzc();
                }
                map.clear();
                return;
            }
            String str3 = (String) mapM27294ixm.get("obj_id");
            try {
                Objects.requireNonNull(str3);
                long j = Long.parseLong(str3);
                switch (str2.hashCode()) {
                    case -1790951212:
                        if (str2.equals("show_interstitial_ad")) {
                            zzeau zzeauVar = (zzeau) this.f36887VOXoBRSAa.get(Long.valueOf(j));
                            if (zzeauVar != null) {
                                zzeauVar.mo34499EcrQTnpuWeUzy();
                                return;
                            } else {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Could not show H5 ad, object ID does not exist");
                                this.f36888EcrQTnpuWeUz.m34509RSAaYb(j);
                                return;
                            }
                        }
                        break;
                    case -1266374734:
                        if (str2.equals("show_rewarded_ad")) {
                            zzeau zzeauVar2 = (zzeau) this.f36887VOXoBRSAa.get(Long.valueOf(j));
                            if (zzeauVar2 != null) {
                                zzeauVar2.mo34499EcrQTnpuWeUzy();
                                return;
                            } else {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Could not show H5 ad, object ID does not exist");
                                this.f36888EcrQTnpuWeUz.m34510fZsNJMl(j);
                                return;
                            }
                        }
                        break;
                    case -257098725:
                        if (str2.equals("load_rewarded_ad")) {
                            zzeau zzeauVar3 = (zzeau) this.f36887VOXoBRSAa.get(Long.valueOf(j));
                            if (zzeauVar3 != null) {
                                zzeauVar3.mo34500zyhKqkFVOX(m34530gwGPDjtfZsNJMl(mapM27294ixm));
                                return;
                            } else {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Could not load H5 ad, object ID does not exist");
                                this.f36888EcrQTnpuWeUz.m34510fZsNJMl(j);
                                return;
                            }
                        }
                        break;
                    case 393881811:
                        if (str2.equals("create_interstitial_ad")) {
                            Map map2 = this.f36887VOXoBRSAa;
                            if (map2.size() >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29830x8309bcc5)).intValue()) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not create H5 ad, too many existing objects");
                                this.f36888EcrQTnpuWeUz.m34516ixm(j);
                                return;
                            }
                            Long lValueOf = Long.valueOf(j);
                            if (map2.containsKey(lValueOf)) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Could not create H5 ad, object ID already exists");
                                this.f36888EcrQTnpuWeUz.m34516ixm(j);
                                return;
                            }
                            String str4 = (String) mapM27294ixm.get("ad_unit");
                            if (TextUtils.isEmpty(str4)) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not create H5 ad, missing ad unit id");
                                this.f36888EcrQTnpuWeUz.m34516ixm(j);
                                return;
                            }
                            zzeav zzeavVarZzc = this.f36889hKqkFVOX.zzc();
                            zzeavVarZzc.mo33053ixm(j);
                            zzeavVarZzc.mo33055xm(str4);
                            map2.put(lValueOf, zzeavVarZzc.mo33054zyhKqkFVOX().mo33057zyhKqkFVOX());
                            this.f36888EcrQTnpuWeUz.m34507EcrQTnpuWeUzy(j);
                            StringBuilder sb = new StringBuilder(String.valueOf(j).length() + 39 + String.valueOf(str4).length());
                            sb.append("Created H5 interstitial #");
                            sb.append(j);
                            sb.append(" with ad unit ");
                            sb.append(str4);
                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
                            return;
                        }
                        break;
                    case 585513149:
                        if (str2.equals("load_interstitial_ad")) {
                            zzeau zzeauVar4 = (zzeau) this.f36887VOXoBRSAa.get(Long.valueOf(j));
                            if (zzeauVar4 != null) {
                                zzeauVar4.mo34500zyhKqkFVOX(m34530gwGPDjtfZsNJMl(mapM27294ixm));
                                return;
                            } else {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Could not load H5 ad, object ID does not exist");
                                this.f36888EcrQTnpuWeUz.m34509RSAaYb(j);
                                return;
                            }
                        }
                        break;
                    case 1671767583:
                        if (str2.equals("dispose")) {
                            Map map3 = this.f36887VOXoBRSAa;
                            Long lValueOf2 = Long.valueOf(j);
                            zzeau zzeauVar5 = (zzeau) map3.get(lValueOf2);
                            if (zzeauVar5 == null) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Could not dispose H5 ad, object ID does not exist");
                                return;
                            }
                            zzeauVar5.zzc();
                            map3.remove(lValueOf2);
                            StringBuilder sb2 = new StringBuilder(String.valueOf(j).length() + 16);
                            sb2.append("Disposed H5 ad #");
                            sb2.append(j);
                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb2.toString());
                            return;
                        }
                        break;
                    case 2109237041:
                        if (str2.equals("create_rewarded_ad")) {
                            Map map4 = this.f36887VOXoBRSAa;
                            if (map4.size() >= ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29830x8309bcc5)).intValue()) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not create H5 ad, too many existing objects");
                                this.f36888EcrQTnpuWeUz.m34516ixm(j);
                                return;
                            }
                            Long lValueOf3 = Long.valueOf(j);
                            if (map4.containsKey(lValueOf3)) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Could not create H5 ad, object ID already exists");
                                this.f36888EcrQTnpuWeUz.m34516ixm(j);
                                return;
                            }
                            String str5 = (String) mapM27294ixm.get("ad_unit");
                            if (TextUtils.isEmpty(str5)) {
                                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Could not create H5 ad, missing ad unit id");
                                this.f36888EcrQTnpuWeUz.m34516ixm(j);
                                return;
                            }
                            zzeav zzeavVarZzc2 = this.f36889hKqkFVOX.zzc();
                            zzeavVarZzc2.mo33053ixm(j);
                            zzeavVarZzc2.mo33055xm(str5);
                            map4.put(lValueOf3, zzeavVarZzc2.mo33054zyhKqkFVOX().mo33056EcrQTnpuWeUzy());
                            this.f36888EcrQTnpuWeUz.m34507EcrQTnpuWeUzy(j);
                            StringBuilder sb3 = new StringBuilder(String.valueOf(j).length() + 35 + String.valueOf(str5).length());
                            sb3.append("Created H5 rewarded #");
                            sb3.append(j);
                            sb3.append(" with ad unit ");
                            sb3.append(str5);
                            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb3.toString());
                            return;
                        }
                        break;
                }
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("H5 gmsg contained invalid action: ".concat(str2));
            } catch (NullPointerException | NumberFormatException unused) {
                com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("H5 gmsg did not contain a valid object id: ".concat(String.valueOf(str3)));
            }
        }
    }
}
