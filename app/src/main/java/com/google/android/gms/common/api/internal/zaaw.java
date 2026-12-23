package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
public final class zaaw implements zabf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Lock f25388EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f25389DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final GoogleApiAvailabilityLight f25390RSAaYb;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f25392EcrQTnpuWeU;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Map f25395DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public IAccountAccessor f25396RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f25397qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Api.AbstractClientBuilder f25398ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Context f25399ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f25400puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zabi f25401zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public com.google.android.gms.signin.zae f25402YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean f25403zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f25404jtfZsNJMlC;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final ClientSettings f25406OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f25407zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ConnectionResult f25408oBRSAaY;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f25405qkFVOXoBRSAaY = 0;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Bundle f25393lCixm = new Bundle();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Set f25391fZsNJMl = new HashSet();

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final ArrayList f25394lCixm = new ArrayList();

    public zaaw(zabi zabiVar, ClientSettings clientSettings, Map map, GoogleApiAvailabilityLight googleApiAvailabilityLight, Api.AbstractClientBuilder abstractClientBuilder, Lock lock, Context context) {
        this.f25401zyhKqkFVOX = zabiVar;
        this.f25406OXoBRSAaYbL = clientSettings;
        this.f25395DjtfZsNJMl = map;
        this.f25390RSAaYb = googleApiAvailabilityLight;
        this.f25398ixm = abstractClientBuilder;
        this.f25388EcrQTnpuWeUzy = lock;
        this.f25399ixm = context;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m28164VOXoBRSAa(zaaw zaawVar, com.google.android.gms.signin.internal.zak zakVar) {
        if (zaawVar.m28189zyhKq(0)) {
            ConnectionResult connectionResultM45680x30d4d93a = zakVar.m45680x30d4d93a();
            if (!connectionResultM45680x30d4d93a.m27824sNJMlC()) {
                if (!zaawVar.m28182EcrQTnpuWeU(connectionResultM45680x30d4d93a)) {
                    zaawVar.m28188YbLdHgwGPDjtfZsN(connectionResultM45680x30d4d93a);
                    return;
                } else {
                    zaawVar.m28187puWeUzyhK();
                    zaawVar.m28185qkFVOXoB();
                    return;
                }
            }
            com.google.android.gms.common.internal.zav zavVar = (com.google.android.gms.common.internal.zav) Preconditions.m28484qkFVOXoB(zakVar.m45681AaYbLdH());
            ConnectionResult connectionResultM28613x30d4d93a = zavVar.m28613x30d4d93a();
            if (!connectionResultM28613x30d4d93a.m27824sNJMlC()) {
                String strValueOf = String.valueOf(connectionResultM28613x30d4d93a);
                Log.wtf("GACConnecting", "Sign-in succeeded with resolve account failure: ".concat(strValueOf), new Exception());
                zaawVar.m28188YbLdHgwGPDjtfZsN(connectionResultM28613x30d4d93a);
                return;
            }
            zaawVar.f25403zyhKq = true;
            zaawVar.f25396RSAaYbLdHgwGP = (IAccountAccessor) Preconditions.m28484qkFVOXoB(zavVar.m28614AaYbLdH());
            zaawVar.f25392EcrQTnpuWeU = zavVar.m28616oBRSAaYb();
            zaawVar.f25407zyhKqkFVOX = zavVar.m28615xm();
            zaawVar.m28185qkFVOXoB();
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ Set m28174AaYbLdHgwGPDjtfZ(zaaw zaawVar) {
        ClientSettings clientSettings = zaawVar.f25406OXoBRSAaYbL;
        if (clientSettings == null) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(clientSettings.m28442jtfZsNJMlC());
        Map mapM28437fZsNJMl = zaawVar.f25406OXoBRSAaYbL.m28437fZsNJMl();
        for (Api api : mapM28437fZsNJMl.keySet()) {
            zabi zabiVar = zaawVar.f25401zyhKqkFVOX;
            if (!zabiVar.f25452zyhKqkFVO.containsKey(api.m27881EcrQTnpuWeUzy())) {
                hashSet.addAll(((com.google.android.gms.common.internal.zab) mapM28437fZsNJMl.get(api)).f25795zyhKqkFVOX);
            }
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static final String m28177zyhKqkFVOX(int i) {
        return i != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo28150EcrQTnpuWeUzy() {
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m28180DjtfZs(ConnectionResult connectionResult, Api api, boolean z) {
        int iM27889EcrQTnpuWeUzy = api.m27883ixm().m27889EcrQTnpuWeUzy();
        if ((!z || connectionResult.m27823qkFVOXoB() || this.f25390RSAaYb.m27852ixm(connectionResult.m27821AaYbLdH()) != null) && (this.f25408oBRSAaY == null || iM27889EcrQTnpuWeUzy < this.f25404jtfZsNJMlC)) {
            this.f25408oBRSAaY = connectionResult;
            this.f25404jtfZsNJMlC = iM27889EcrQTnpuWeUzy;
        }
        zabi zabiVar = this.f25401zyhKqkFVOX;
        zabiVar.f25452zyhKqkFVO.put(api.m27881EcrQTnpuWeUzy(), connectionResult);
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo28151RSAaYb(int i) {
        m28188YbLdHgwGPDjtfZsN(new ConnectionResult(8, null));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m28181fZsNJMl() {
        this.f25401zyhKqkFVOX.m28212lCixm();
        zabj.m28216zyhKqkFVOX().execute(new zaak(this));
        com.google.android.gms.signin.zae zaeVar = this.f25402YbLdHgwGPDjtfZsN;
        if (zaeVar != null) {
            if (this.f25392EcrQTnpuWeU) {
                zaeVar.mo45673EcrQTnpuWeU((IAccountAccessor) Preconditions.m28484qkFVOXoB(this.f25396RSAaYbLdHgwGP), this.f25407zyhKqkFVOX);
            }
            m28183lCixm(false);
        }
        Iterator it = this.f25401zyhKqkFVOX.f25452zyhKqkFVO.keySet().iterator();
        while (it.hasNext()) {
            ((Api.Client) Preconditions.m28484qkFVOXoB((Api.Client) this.f25401zyhKqkFVOX.f25460jtfZsNJMlC.get((Api.AnyClientKey) it.next()))).mo27895lCixm();
        }
        this.f25401zyhKqkFVOX.f25458YbLdHgw.mo28201zyhKqkFVOX(this.f25393lCixm.isEmpty() ? null : this.f25393lCixm);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m28182EcrQTnpuWeU(ConnectionResult connectionResult) {
        return this.f25389DjtfZs && !connectionResult.m27823qkFVOXoB();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m28183lCixm(boolean z) {
        com.google.android.gms.signin.zae zaeVar = this.f25402YbLdHgwGPDjtfZsN;
        if (zaeVar != null) {
            if (zaeVar.mo27901zyhKqkFVOX() && z) {
                zaeVar.mo45676zyhKqkFVOX();
            }
            zaeVar.mo27895lCixm();
            this.f25396RSAaYbLdHgwGP = null;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m28184RSAaYbLdHgwGP() {
        int i = this.f25400puWeUzyhK - 1;
        this.f25400puWeUzyhK = i;
        if (i > 0) {
            return false;
        }
        if (i < 0) {
            Log.w("GACConnecting", this.f25401zyhKqkFVOX.f25455OXoBRSAa.m28205zyhKqkFVOX());
            Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
            m28188YbLdHgwGPDjtfZsN(new ConnectionResult(8, null));
            return false;
        }
        ConnectionResult connectionResult = this.f25408oBRSAaY;
        if (connectionResult == null) {
            return true;
        }
        this.f25401zyhKqkFVOX.f25453eUzyhK = this.f25404jtfZsNJMlC;
        m28188YbLdHgwGPDjtfZsN(connectionResult);
        return false;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m28185qkFVOXoB() {
        if (this.f25400puWeUzyhK != 0) {
            return;
        }
        if (!this.f25397qkFVOXoB || this.f25403zyhKq) {
            ArrayList arrayList = new ArrayList();
            this.f25405qkFVOXoBRSAaY = 1;
            this.f25400puWeUzyhK = this.f25401zyhKqkFVOX.f25460jtfZsNJMlC.size();
            for (Api.AnyClientKey anyClientKey : this.f25401zyhKqkFVOX.f25460jtfZsNJMlC.keySet()) {
                if (!this.f25401zyhKqkFVOX.f25452zyhKqkFVO.containsKey(anyClientKey)) {
                    arrayList.add((Api.Client) this.f25401zyhKqkFVOX.f25460jtfZsNJMlC.get(anyClientKey));
                } else if (m28184RSAaYbLdHgwGP()) {
                    m28181fZsNJMl();
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f25394lCixm.add(zabj.m28216zyhKqkFVOX().submit(new zaap(this, arrayList)));
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m28186Cixm() {
        ArrayList arrayList = this.f25394lCixm;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        this.f25394lCixm.clear();
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo28153ixm(ConnectionResult connectionResult, Api api, boolean z) {
        if (m28189zyhKq(1)) {
            m28180DjtfZs(connectionResult, api, z);
            if (m28184RSAaYbLdHgwGP()) {
                m28181fZsNJMl();
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m28187puWeUzyhK() {
        this.f25397qkFVOXoB = false;
        this.f25401zyhKqkFVOX.f25455OXoBRSAa.f25425EcrQTnpuWeU = Collections.EMPTY_SET;
        for (Api.AnyClientKey anyClientKey : this.f25391fZsNJMl) {
            if (!this.f25401zyhKqkFVOX.f25452zyhKqkFVO.containsKey(anyClientKey)) {
                zabi zabiVar = this.f25401zyhKqkFVOX;
                zabiVar.f25452zyhKqkFVO.put(anyClientKey, new ConnectionResult(17, null));
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo28154zyhKqkFVOX(Bundle bundle) {
        if (m28189zyhKq(1)) {
            if (bundle != null) {
                this.f25393lCixm.putAll(bundle);
            }
            if (m28184RSAaYbLdHgwGP()) {
                m28181fZsNJMl();
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m28188YbLdHgwGPDjtfZsN(ConnectionResult connectionResult) {
        m28186Cixm();
        m28183lCixm(!connectionResult.m27823qkFVOXoB());
        this.f25401zyhKqkFVOX.m28215YbLdHgwGPDjtfZsN(connectionResult);
        this.f25401zyhKqkFVOX.f25458YbLdHgw.mo28200ixm(connectionResult);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m28189zyhKq(int i) {
        if (this.f25405qkFVOXoBRSAaY == i) {
            return true;
        }
        Log.w("GACConnecting", this.f25401zyhKqkFVOX.f25455OXoBRSAa.m28205zyhKqkFVOX());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        Log.w("GACConnecting", "mRemainingConnections=" + this.f25400puWeUzyhK);
        Log.e("GACConnecting", "GoogleApiClient connecting is in step " + m28177zyhKqkFVOX(this.f25405qkFVOXoBRSAaY) + " but received callback for step " + m28177zyhKqkFVOX(i), new Exception());
        m28188YbLdHgwGPDjtfZsN(new ConnectionResult(8, null));
        return false;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final boolean mo28155jtfZsNJMlC() {
        m28186Cixm();
        m28183lCixm(true);
        this.f25401zyhKqkFVOX.m28215YbLdHgwGPDjtfZsN(null);
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final BaseImplementation.ApiMethodImpl mo28156qkFVOXoBRSAaY(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [com.google.android.gms.common.api.Api$Client, com.google.android.gms.signin.zae] */
    @Override // com.google.android.gms.common.api.internal.zabf
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo28157oBRSAaY() {
        this.f25401zyhKqkFVOX.f25452zyhKqkFVO.clear();
        this.f25397qkFVOXoB = false;
        zaas zaasVar = null;
        this.f25408oBRSAaY = null;
        this.f25405qkFVOXoBRSAaY = 0;
        this.f25389DjtfZs = true;
        this.f25403zyhKq = false;
        this.f25392EcrQTnpuWeU = false;
        HashMap map = new HashMap();
        boolean z = false;
        for (Api api : this.f25395DjtfZsNJMl.keySet()) {
            Api.Client client = (Api.Client) Preconditions.m28484qkFVOXoB((Api.Client) this.f25401zyhKqkFVOX.f25460jtfZsNJMlC.get(api.m27881EcrQTnpuWeUzy()));
            z |= api.m27883ixm().m27889EcrQTnpuWeUzy() == 1;
            boolean zBooleanValue = ((Boolean) this.f25395DjtfZsNJMl.get(api)).booleanValue();
            if (client.mo27898ixm()) {
                this.f25397qkFVOXoB = true;
                if (zBooleanValue) {
                    this.f25391fZsNJMl.add(api.m27881EcrQTnpuWeUzy());
                } else {
                    this.f25389DjtfZs = false;
                }
            }
            map.put(client, new zaal(this, api, zBooleanValue));
        }
        if (z) {
            this.f25397qkFVOXoB = false;
        }
        if (this.f25397qkFVOXoB) {
            Preconditions.m28484qkFVOXoB(this.f25406OXoBRSAaYbL);
            Preconditions.m28484qkFVOXoB(this.f25398ixm);
            this.f25406OXoBRSAaYbL.m28441YbLdHgwGPDjtfZsN(Integer.valueOf(System.identityHashCode(this.f25401zyhKqkFVOX.f25455OXoBRSAa)));
            zaat zaatVar = new zaat(this, zaasVar);
            Api.AbstractClientBuilder abstractClientBuilder = this.f25398ixm;
            Context context = this.f25399ixm;
            zabi zabiVar = this.f25401zyhKqkFVOX;
            ClientSettings clientSettings = this.f25406OXoBRSAaYbL;
            this.f25402YbLdHgwGPDjtfZsN = abstractClientBuilder.mo27886ixm(context, zabiVar.f25455OXoBRSAa.mo27961puWeUzyhK(), clientSettings, clientSettings.m28443qkFVOXoBRSAaY(), zaatVar, zaatVar);
        }
        this.f25400puWeUzyhK = this.f25401zyhKqkFVOX.f25460jtfZsNJMlC.size();
        this.f25394lCixm.add(zabj.m28216zyhKqkFVOX().submit(new zaao(this, map)));
    }
}
