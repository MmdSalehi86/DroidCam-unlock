package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
final class zaaa implements zaca {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Api.Client f25343lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Looper f25345VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zabi f25346RSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Lock f25349eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public Bundle f25350ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zabe f25353EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zabi f25354LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Map f25355jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f25356hKqkFVOX;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Set f25348zyhKqkFVO = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public ConnectionResult f25344EcrQTnpuWeU = null;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public ConnectionResult f25352Cixm = null;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f25347XoBRSAaYbLdHgw = false;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f25351OXoBRSAa = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public zaaa(Context context, zabe zabeVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map map, Map map2, ClientSettings clientSettings, Api.AbstractClientBuilder abstractClientBuilder, Api.Client client, ArrayList arrayList, ArrayList arrayList2, Map map3, Map map4) {
        this.f25356hKqkFVOX = context;
        this.f25353EcrQTnpuWeUz = zabeVar;
        this.f25349eUzyhK = lock;
        this.f25345VOXoBRSAa = looper;
        this.f25343lCixm = client;
        this.f25346RSAaY = new zabi(context, zabeVar, lock, looper, googleApiAvailabilityLight, map2, null, map4, null, arrayList2, new zax(this, null));
        this.f25354LdHgwGPDjtfZsNJM = new zabi(context, zabeVar, lock, looper, googleApiAvailabilityLight, map, clientSettings, map3, abstractClientBuilder, arrayList, new zaz(this, 0 == true ? 1 : 0));
        ArrayMap arrayMap = new ArrayMap();
        Iterator it = map2.keySet().iterator();
        while (it.hasNext()) {
            arrayMap.put((Api.AnyClientKey) it.next(), this.f25346RSAaY);
        }
        Iterator it2 = map.keySet().iterator();
        while (it2.hasNext()) {
            arrayMap.put((Api.AnyClientKey) it2.next(), this.f25354LdHgwGPDjtfZsNJM);
        }
        this.f25355jtfZsNJMlC = Collections.unmodifiableMap(arrayMap);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m28111lCixm(zaaa zaaaVar, Bundle bundle) {
        Bundle bundle2 = zaaaVar.f25350ZsNJMlCixm;
        if (bundle2 == null) {
            zaaaVar.f25350ZsNJMlCixm = bundle;
        } else if (bundle != null) {
            bundle2.putAll(bundle);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static zaaa m28115qkFVOXoB(Context context, zabe zabeVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map map, ClientSettings clientSettings, Map map2, Api.AbstractClientBuilder abstractClientBuilder, ArrayList arrayList) {
        ArrayMap arrayMap = new ArrayMap();
        ArrayMap arrayMap2 = new ArrayMap();
        Api.Client client = null;
        for (Map.Entry entry : map.entrySet()) {
            Api.Client client2 = (Api.Client) entry.getValue();
            if (true == client2.mo27891EcrQTnpuWeUzy()) {
                client = client2;
            }
            if (client2.mo27898ixm()) {
                arrayMap.put((Api.AnyClientKey) entry.getKey(), client2);
            } else {
                arrayMap2.put((Api.AnyClientKey) entry.getKey(), client2);
            }
        }
        Preconditions.m28492OXoBRSAaYbL(!arrayMap.isEmpty(), "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
        ArrayMap arrayMap3 = new ArrayMap();
        ArrayMap arrayMap4 = new ArrayMap();
        for (Api api : map2.keySet()) {
            Api.AnyClientKey anyClientKeyM27881EcrQTnpuWeUzy = api.m27881EcrQTnpuWeUzy();
            if (arrayMap.containsKey(anyClientKeyM27881EcrQTnpuWeUzy)) {
                arrayMap3.put(api, (Boolean) map2.get(api));
            } else {
                if (!arrayMap2.containsKey(anyClientKeyM27881EcrQTnpuWeUzy)) {
                    throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                }
                arrayMap4.put(api, (Boolean) map2.get(api));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zat zatVar = (zat) arrayList.get(i);
            if (arrayMap3.containsKey(zatVar.f25582hKqkFVOX)) {
                arrayList2.add(zatVar);
            } else {
                if (!arrayMap4.containsKey(zatVar.f25582hKqkFVOX)) {
                    throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                }
                arrayList3.add(zatVar);
            }
        }
        return new zaaa(context, zabeVar, lock, looper, googleApiAvailabilityLight, arrayMap, arrayMap2, clientSettings, abstractClientBuilder, client, arrayList2, arrayList3, arrayMap3, arrayMap4);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m28116ixm(zaaa zaaaVar, int i, boolean z) {
        zaaaVar.f25353EcrQTnpuWeUz.mo28198EcrQTnpuWeUzy(i, z);
        zaaaVar.f25352Cixm = null;
        zaaaVar.f25344EcrQTnpuWeU = null;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static boolean m28117YbLdHgwGPDjtfZsN(ConnectionResult connectionResult) {
        return connectionResult != null && connectionResult.m27824sNJMlC();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m28119xm(zaaa zaaaVar) {
        ConnectionResult connectionResult;
        if (!m28117YbLdHgwGPDjtfZsN(zaaaVar.f25344EcrQTnpuWeU)) {
            if (zaaaVar.f25344EcrQTnpuWeU != null && m28117YbLdHgwGPDjtfZsN(zaaaVar.f25352Cixm)) {
                zaaaVar.f25354LdHgwGPDjtfZsNJM.mo28132oBRSAaY();
                zaaaVar.m28131qkFVOXoBRSAaY((ConnectionResult) Preconditions.m28484qkFVOXoB(zaaaVar.f25344EcrQTnpuWeU));
                return;
            }
            ConnectionResult connectionResult2 = zaaaVar.f25344EcrQTnpuWeU;
            if (connectionResult2 == null || (connectionResult = zaaaVar.f25352Cixm) == null) {
                return;
            }
            if (zaaaVar.f25354LdHgwGPDjtfZsNJM.f25453eUzyhK < zaaaVar.f25346RSAaY.f25453eUzyhK) {
                connectionResult2 = connectionResult;
            }
            zaaaVar.m28131qkFVOXoBRSAaY(connectionResult2);
            return;
        }
        if (m28117YbLdHgwGPDjtfZsN(zaaaVar.f25352Cixm) || zaaaVar.m28125lCixm()) {
            int i = zaaaVar.f25351OXoBRSAa;
            if (i == 1) {
                zaaaVar.m28127puWeUzyhK();
            } else if (i != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
            } else {
                ((zabe) Preconditions.m28484qkFVOXoB(zaaaVar.f25353EcrQTnpuWeUz)).mo28201zyhKqkFVOX(zaaaVar.f25350ZsNJMlCixm);
                zaaaVar.m28127puWeUzyhK();
            }
            zaaaVar.f25351OXoBRSAa = 0;
            return;
        }
        ConnectionResult connectionResult3 = zaaaVar.f25352Cixm;
        if (connectionResult3 != null) {
            if (zaaaVar.f25351OXoBRSAa == 1) {
                zaaaVar.m28127puWeUzyhK();
            } else {
                zaaaVar.m28131qkFVOXoBRSAaY(connectionResult3);
                zaaaVar.f25346RSAaY.mo28132oBRSAaY();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean mo28122EcrQTnpuWeUzy() {
        this.f25349eUzyhK.lock();
        try {
            boolean z = false;
            if (this.f25346RSAaY.mo28122EcrQTnpuWeUzy() && (this.f25354LdHgwGPDjtfZsNJM.mo28122EcrQTnpuWeUzy() || m28125lCixm() || this.f25351OXoBRSAa == 1)) {
                z = true;
            }
            return z;
        } finally {
            this.f25349eUzyhK.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo28123RSAaYb() {
        this.f25346RSAaY.mo28123RSAaYb();
        this.f25354LdHgwGPDjtfZsNJM.mo28123RSAaYb();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m28124fZsNJMl(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        zabi zabiVar = (zabi) this.f25355jtfZsNJMlC.get(apiMethodImpl.m28004ixm());
        Preconditions.m28489zyhKq(zabiVar, "GoogleApiClient is not configured to use the API required for this call.");
        return zabiVar.equals(this.f25354LdHgwGPDjtfZsNJM);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean m28125lCixm() {
        ConnectionResult connectionResult = this.f25352Cixm;
        return connectionResult != null && connectionResult.m27821AaYbLdH() == 4;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final BaseImplementation.ApiMethodImpl mo28126ixm(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        if (!m28124fZsNJMl(apiMethodImpl)) {
            return this.f25346RSAaY.mo28126ixm(apiMethodImpl);
        }
        if (!m28125lCixm()) {
            return this.f25354LdHgwGPDjtfZsNJM.mo28126ixm(apiMethodImpl);
        }
        apiMethodImpl.m28006AaYbLdHgwGPDjtfZ(new Status(4, (String) null, m28129AaYbLdHgwGPDjtfZ()));
        return apiMethodImpl;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m28127puWeUzyhK() {
        Iterator it = this.f25348zyhKqkFVO.iterator();
        while (it.hasNext()) {
            ((SignInConnectionListener) it.next()).m28091zyhKqkFVOX();
        }
        this.f25348zyhKqkFVO.clear();
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo28128zyhKqkFVOX() {
        this.f25351OXoBRSAa = 2;
        this.f25347XoBRSAaYbLdHgw = false;
        this.f25352Cixm = null;
        this.f25344EcrQTnpuWeU = null;
        this.f25346RSAaY.mo28128zyhKqkFVOX();
        this.f25354LdHgwGPDjtfZsNJM.mo28128zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final PendingIntent m28129AaYbLdHgwGPDjtfZ() {
        Api.Client client = this.f25343lCixm;
        if (client == null) {
            return null;
        }
        return PendingIntent.getActivity(this.f25356hKqkFVOX, System.identityHashCode(this.f25353EcrQTnpuWeUz), client.mo27896DjtfZsNJMl(), com.google.android.gms.internal.base.zap.f45373zyhKqkFVOX | 134217728);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo28130jtfZsNJMlC(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.f25354LdHgwGPDjtfZsNJM.mo28130jtfZsNJMlC(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.f25346RSAaY.mo28130jtfZsNJMlC(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m28131qkFVOXoBRSAaY(ConnectionResult connectionResult) {
        int i = this.f25351OXoBRSAa;
        if (i == 1) {
            m28127puWeUzyhK();
        } else if (i != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.f25353EcrQTnpuWeUz.mo28200ixm(connectionResult);
            m28127puWeUzyhK();
        }
        this.f25351OXoBRSAa = 0;
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void mo28132oBRSAaY() {
        this.f25352Cixm = null;
        this.f25344EcrQTnpuWeU = null;
        this.f25351OXoBRSAa = 0;
        this.f25346RSAaY.mo28132oBRSAaY();
        this.f25354LdHgwGPDjtfZsNJM.mo28132oBRSAaY();
        m28127puWeUzyhK();
    }
}
