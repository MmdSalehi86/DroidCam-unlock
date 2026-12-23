package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdrv implements zzdqb, zzdht {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final VersionInfoParcel f36162lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzdfk f36164VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzdcp f36165RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzfkf f36167zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final zzbvn f36168eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final zzfky f36169ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final zzbvo f36170OXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzddj f36172EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzdkw f36173LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Context f36174jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzbvr f36175hKqkFVOX;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f36163EcrQTnpuWeU = false;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f36171Cixm = false;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f36166XoBRSAaYbLdHgw = true;

    public zzdrv(zzbvn zzbvnVar, zzbvo zzbvoVar, zzbvr zzbvrVar, zzddj zzddjVar, zzdfk zzdfkVar, zzdcp zzdcpVar, zzdkw zzdkwVar, Context context, zzfkf zzfkfVar, VersionInfoParcel versionInfoParcel, zzfky zzfkyVar) {
        this.f36168eUzyhK = zzbvnVar;
        this.f36170OXoBRSAa = zzbvoVar;
        this.f36175hKqkFVOX = zzbvrVar;
        this.f36172EcrQTnpuWeUz = zzddjVar;
        this.f36164VOXoBRSAa = zzdfkVar;
        this.f36165RSAaY = zzdcpVar;
        this.f36173LdHgwGPDjtfZsNJM = zzdkwVar;
        this.f36174jtfZsNJMlC = context;
        this.f36167zyhKqkFVO = zzfkfVar;
        this.f36162lCixm = versionInfoParcel;
        this.f36169ZsNJMlCixm = zzfkyVar;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final HashMap m34162xm(Map map) {
        HashMap map2 = new HashMap();
        if (map == null) {
            return map2;
        }
        synchronized (map) {
            try {
                for (Map.Entry entry : map.entrySet()) {
                    View view = (View) ((WeakReference) entry.getValue()).get();
                    if (view != null) {
                        map2.put((String) entry.getKey(), view);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return map2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00cc A[Catch: RemoteException -> 0x002b, JSONException -> 0x0047, TRY_LEAVE, TryCatch #0 {JSONException -> 0x0047, blocks: (B:49:0x00b4, B:51:0x00cc), top: B:70:0x00b4 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00ca A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo33877EcrQTnpuWeUzy(View view, Map map, Map map2, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        Object obj;
        ArrayList arrayList;
        ClassLoader classLoader;
        int size;
        int i;
        Object obj2;
        IObjectWrapper iObjectWrapperMo31879DjtfZs;
        try {
            IObjectWrapper iObjectWrapperM28858xa7fb02d5 = ObjectWrapper.m28858xa7fb02d5(view);
            JSONObject jSONObject = this.f36167zyhKqkFVO.f39356JMlC;
            boolean z = true;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29489TnpuWeUzyh)).booleanValue() && jSONObject.length() != 0) {
                Map map3 = map == null ? new HashMap() : map;
                Map map4 = map2 == null ? new HashMap() : map2;
                HashMap map5 = new HashMap();
                map5.putAll(map3);
                map5.putAll(map4);
                Iterator<String> itKeys = jSONObject.keys();
                loop0: while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        WeakReference weakReference = (WeakReference) map5.get(next);
                        if (weakReference != null && (obj = weakReference.get()) != null) {
                            Class<?> cls = obj.getClass();
                            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29975oBRS)).booleanValue() && next.equals("3010")) {
                                zzbvr zzbvrVar = this.f36175hKqkFVOX;
                                Object objM28859DjtfZsNJ = null;
                                if (zzbvrVar != null) {
                                    try {
                                        iObjectWrapperMo31879DjtfZs = zzbvrVar.mo31879DjtfZs();
                                    } catch (RemoteException | IllegalArgumentException unused) {
                                    }
                                } else {
                                    zzbvn zzbvnVar = this.f36168eUzyhK;
                                    if (zzbvnVar != null) {
                                        iObjectWrapperMo31879DjtfZs = zzbvnVar.m31839kFVOXoBRSAa();
                                    } else {
                                        zzbvo zzbvoVar = this.f36170OXoBRSAa;
                                        iObjectWrapperMo31879DjtfZs = zzbvoVar != null ? zzbvoVar.m31868DjtfZsNJMl() : null;
                                    }
                                }
                                if (iObjectWrapperMo31879DjtfZs != null) {
                                    objM28859DjtfZsNJ = ObjectWrapper.m28859DjtfZsNJ(iObjectWrapperMo31879DjtfZs);
                                }
                                if (objM28859DjtfZsNJ != null) {
                                    cls = objM28859DjtfZsNJ.getClass();
                                    arrayList = new ArrayList();
                                    com.google.android.gms.ads.internal.util.zzbp.m27154zyhKqkFVOX(jSONArrayOptJSONArray, arrayList);
                                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                    classLoader = this.f36174jtfZsNJMlC.getClassLoader();
                                    size = arrayList.size();
                                    i = 0;
                                    while (true) {
                                        if (i < size) {
                                            obj2 = arrayList.get(i);
                                            i++;
                                            if (Class.forName((String) obj2, false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                }
                            } else {
                                try {
                                    arrayList = new ArrayList();
                                    com.google.android.gms.ads.internal.util.zzbp.m27154zyhKqkFVOX(jSONArrayOptJSONArray, arrayList);
                                    com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                                    classLoader = this.f36174jtfZsNJMlC.getClassLoader();
                                    size = arrayList.size();
                                    i = 0;
                                    while (true) {
                                        if (i < size) {
                                            obj2 = arrayList.get(i);
                                            i++;
                                            if (Class.forName((String) obj2, false, classLoader).isAssignableFrom(cls)) {
                                            }
                                        }
                                    }
                                } catch (JSONException unused2) {
                                    continue;
                                }
                            }
                        }
                        z = false;
                        break;
                    }
                }
            }
            this.f36166XoBRSAaYbLdHgw = z;
            HashMap mapM34162xm = m34162xm(map);
            HashMap mapM34162xm2 = m34162xm(map2);
            zzbvr zzbvrVar2 = this.f36175hKqkFVOX;
            if (zzbvrVar2 != null) {
                zzbvrVar2.mo31886zyhKqkFVO(iObjectWrapperM28858xa7fb02d5, ObjectWrapper.m28858xa7fb02d5(mapM34162xm), ObjectWrapper.m28858xa7fb02d5(mapM34162xm2));
                return;
            }
            zzbvn zzbvnVar2 = this.f36168eUzyhK;
            if (zzbvnVar2 != null) {
                zzbvnVar2.m31845Cixm(iObjectWrapperM28858xa7fb02d5, ObjectWrapper.m28858xa7fb02d5(mapM34162xm), ObjectWrapper.m28858xa7fb02d5(mapM34162xm2));
                zzbvnVar2.m31857hKqkFVOX(iObjectWrapperM28858xa7fb02d5);
                return;
            }
            zzbvo zzbvoVar2 = this.f36170OXoBRSAa;
            if (zzbvoVar2 != null) {
                zzbvoVar2.m31867zyhKqkFV(iObjectWrapperM28858xa7fb02d5, ObjectWrapper.m28858xa7fb02d5(mapM34162xm), ObjectWrapper.m28858xa7fb02d5(mapM34162xm2));
                zzbvoVar2.m31878ZsNJMlCi(iObjectWrapperM28858xa7fb02d5);
            }
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to call trackView", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg */
    public final void mo33878RSAaYbLdHg(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo33879DjtfZs() {
    }

    @Override // com.google.android.gms.internal.ads.zzdht
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ */
    public final void mo33384lCixm() {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ */
    public final void mo33880EcrQTnpuW(String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo33881RSAaYb(View view) {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo33882fZsNJMl(View view, View view2, Map map, Map map2, boolean z, ImageView.ScaleType scaleType) {
        if (this.f36171Cixm && this.f36167zyhKqkFVO.f39324OXoBRSAa) {
            return;
        }
        m34163sNJMlCixm(view);
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo33883EcrQTnpuWeU(Bundle bundle) {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo33884lCixm(com.google.android.gms.ads.internal.client.zzdc zzdcVar) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ */
    public final void mo33885EcrQTnpuWeU() {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final boolean mo33886VOXoBRSAa() {
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final boolean mo33890lCixm(Bundle bundle) {
        return false;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m34163sNJMlCixm(View view) {
        try {
            zzbvr zzbvrVar = this.f36175hKqkFVOX;
            if (zzbvrVar != null && !zzbvrVar.mo31889DjtfZsNJMl()) {
                zzbvrVar.mo31899Cixm(ObjectWrapper.m28858xa7fb02d5(view));
                this.f36165RSAaY.mo26339zyhKq();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30056eUzyhKqkFVOX)).booleanValue()) {
                    this.f36173LdHgwGPDjtfZsNJM.mo32737lCixm();
                    return;
                }
                return;
            }
            zzbvn zzbvnVar = this.f36168eUzyhK;
            if (zzbvnVar != null && !zzbvnVar.m31840DjtfZs()) {
                zzbvnVar.m31847SAaYbLdH(ObjectWrapper.m28858xa7fb02d5(view));
                this.f36165RSAaY.mo26339zyhKq();
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30056eUzyhKqkFVOX)).booleanValue()) {
                    this.f36173LdHgwGPDjtfZsNJM.mo32737lCixm();
                    return;
                }
                return;
            }
            zzbvo zzbvoVar = this.f36170OXoBRSAa;
            if (zzbvoVar == null || zzbvoVar.m31863EcrQTnpuWeU()) {
                return;
            }
            zzbvoVar.m31865kFVOXoB(ObjectWrapper.m28858xa7fb02d5(view));
            this.f36165RSAaY.mo26339zyhKq();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30056eUzyhKqkFVOX)).booleanValue()) {
                this.f36173LdHgwGPDjtfZsNJM.mo32737lCixm();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to call handleClick", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final int mo33893DjtfZsNJMl() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo33894RSAaYbLdHgwGP(View view, View view2, Map map, Map map2, boolean z, ImageView.ScaleType scaleType, int i) {
        if (!this.f36171Cixm) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Custom click reporting for 3p ads failed. enableCustomClickGesture is not set.");
        } else if (this.f36167zyhKqkFVO.f39324OXoBRSAa) {
            m34163sNJMlCixm(view2);
        } else {
            int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Custom click reporting for 3p ads failed. Ad unit id not in allow list.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final JSONObject mo33895qkFVOXoB(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final void mo33897ixm(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        try {
            if (!this.f36163EcrQTnpuWeU) {
                this.f36163EcrQTnpuWeU = com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27119qkFVOXoBRSAaY(this.f36174jtfZsNJMlC, this.f36162lCixm.f24340hKqkFVOX, this.f36167zyhKqkFVO.f39345LdHgwGPDjtfZsNJM.toString(), this.f36169ZsNJMlCixm.f39459qkFVOXoBRSAaY);
            }
            if (this.f36166XoBRSAaYbLdHgw) {
                zzbvr zzbvrVar = this.f36175hKqkFVOX;
                if (zzbvrVar == null) {
                    zzbvn zzbvnVar = this.f36168eUzyhK;
                    if (zzbvnVar != null && !zzbvnVar.m31854OXoBRSAaYbL()) {
                        zzbvnVar.m31850qkFVOXoB();
                        this.f36172EcrQTnpuWeUz.m33614zyhKqkFVOX();
                        return;
                    }
                    zzbvo zzbvoVar = this.f36170OXoBRSAa;
                    if (zzbvoVar == null || zzbvoVar.m31872zyhKq()) {
                        return;
                    }
                    zzbvoVar.m31862fZsNJMl();
                    this.f36172EcrQTnpuWeUz.m33614zyhKqkFVOX();
                    return;
                }
                zzfkf zzfkfVar = this.f36167zyhKqkFVO;
                if (zzfkfVar.f39310puWeUzyh) {
                    if (zzbvrVar.mo31900zyhKqkFVOX()) {
                        return;
                    }
                    zzbvrVar.mo31884VOXoBRSAa();
                    this.f36172EcrQTnpuWeUz.m33614zyhKqkFVOX();
                    return;
                }
                if (zzbvrVar.mo31900zyhKqkFVOX() && zzfkfVar.f39360oBRSAaY == 4) {
                    this.f36164VOXoBRSAa.m33648zyhKqkFVOX();
                } else {
                    zzbvrVar.mo31884VOXoBRSAa();
                    this.f36172EcrQTnpuWeUz.m33614zyhKqkFVOX();
                }
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to call recordImpression", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo33898ixm(View view, Map map) {
        try {
            IObjectWrapper iObjectWrapperM28858xa7fb02d5 = ObjectWrapper.m28858xa7fb02d5(view);
            zzbvr zzbvrVar = this.f36175hKqkFVOX;
            if (zzbvrVar != null) {
                zzbvrVar.mo31902tfZsNJMl(iObjectWrapperM28858xa7fb02d5);
                return;
            }
            zzbvn zzbvnVar = this.f36168eUzyhK;
            if (zzbvnVar != null) {
                zzbvnVar.m31841VOXoBRSAa(iObjectWrapperM28858xa7fb02d5);
                return;
            }
            zzbvo zzbvoVar = this.f36170OXoBRSAa;
            if (zzbvoVar != null) {
                zzbvoVar.m31876hKqkFV(iObjectWrapperM28858xa7fb02d5);
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to call untrackView", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final JSONObject mo33900puWeUzyhK(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo33901zyhKqkFVOX(View view, MotionEvent motionEvent, View view2) {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo33902YbLdHgwGPDjtfZsN(zzbns zzbnsVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final void mo33903LdHgwGPDjtfZsNJM() {
        try {
            zzbvr zzbvrVar = this.f36175hKqkFVOX;
            if (zzbvrVar != null) {
                zzbvrVar.mo31888eUzyhK();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to call destroy", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo33904zyhKq() {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo33906jtfZsNJMlC() {
        return this.f36167zyhKqkFVO.f39324OXoBRSAa;
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo33908qkFVOXoBRSAaY(com.google.android.gms.ads.internal.client.zzdg zzdgVar) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo33909OXoBRSAaYbL(View view, Map map, Map map2, ImageView.ScaleType scaleType) {
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo33910zyhKqkFVOX() {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Mute This Ad is not supported for 3rd party ads");
    }

    @Override // com.google.android.gms.internal.ads.zzdqb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo33911oBRSAaY() {
        this.f36171Cixm = true;
    }

    @Override // com.google.android.gms.internal.ads.zzdht
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public final void mo33385hKqkFVOX() {
        try {
            zzbvr zzbvrVar = this.f36175hKqkFVOX;
            if (zzbvrVar == null || !zzbvrVar.mo31900zyhKqkFVOX()) {
                return;
            }
            zzfkf zzfkfVar = this.f36167zyhKqkFVO;
            if (zzfkfVar.f39360oBRSAaY != 4 && !zzfkfVar.f39310puWeUzyh) {
                return;
            }
            zzbvrVar.mo31884VOXoBRSAa();
            this.f36172EcrQTnpuWeUz.m33614zyhKqkFVOX();
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Failed to report impression from an adapter", e);
        }
    }
}
