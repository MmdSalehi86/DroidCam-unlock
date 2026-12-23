package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public final class zabq implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zau {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zact f25470lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final ApiKey f25472VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zaad f25473RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int f25475zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final /* synthetic */ GoogleApiManager f25476eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f25477ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Api.Client f25479EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Queue f25482hKqkFVOX = new LinkedList();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Set f25480LdHgwGPDjtfZsNJM = new HashSet();

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Map f25481jtfZsNJMlC = new HashMap();

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final List f25471EcrQTnpuWeU = new ArrayList();

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public ConnectionResult f25478Cixm = null;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int f25474XoBRSAaYbLdHgw = 0;

    public zabq(GoogleApiManager googleApiManager, GoogleApi googleApi) {
        this.f25476eUzyhK = googleApiManager;
        Api.Client clientM27947zyhKq = googleApi.m27947zyhKq(googleApiManager.f25292OXoBRSAa.getLooper(), this);
        this.f25479EcrQTnpuWeUz = clientM27947zyhKq;
        this.f25472VOXoBRSAa = googleApi.m27939fZsNJMl();
        this.f25473RSAaY = new zaad();
        this.f25475zyhKqkFVO = googleApi.m27943qkFVOXoB();
        if (clientM27947zyhKq.mo27898ixm()) {
            this.f25470lCixm = googleApi.m27942RSAaYbLdHgwGP(googleApiManager.f25296LdHgwGPDjtfZsNJM, googleApiManager.f25292OXoBRSAa);
        } else {
            this.f25470lCixm = null;
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m28218VOXoBRSAa(zabq zabqVar, zabs zabsVar) {
        Feature[] featureArrMo28271qkFVOXoBRSAaY;
        if (zabqVar.f25471EcrQTnpuWeU.remove(zabsVar)) {
            zabqVar.f25476eUzyhK.f25292OXoBRSAa.removeMessages(15, zabsVar);
            zabqVar.f25476eUzyhK.f25292OXoBRSAa.removeMessages(16, zabsVar);
            Feature feature = zabsVar.f25483EcrQTnpuWeUzy;
            ArrayList arrayList = new ArrayList(zabqVar.f25482hKqkFVOX.size());
            for (zai zaiVar : zabqVar.f25482hKqkFVOX) {
                if ((zaiVar instanceof zac) && (featureArrMo28271qkFVOXoBRSAaY = ((zac) zaiVar).mo28271qkFVOXoBRSAaY(zabqVar)) != null && ArrayUtils.m28722EcrQTnpuWeUzy(featureArrMo28271qkFVOXoBRSAaY, feature)) {
                    arrayList.add(zaiVar);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                zai zaiVar2 = (zai) arrayList.get(i);
                zabqVar.f25482hKqkFVOX.remove(zaiVar2);
                zaiVar2.mo28280EcrQTnpuWeUzy(new UnsupportedApiCallException(feature));
            }
        }
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static /* bridge */ /* synthetic */ void m28223EcrQTnpuWeUz(zabq zabqVar, zabs zabsVar) {
        if (zabqVar.f25471EcrQTnpuWeU.contains(zabsVar) && !zabqVar.f25477ZsNJMlCixm) {
            if (zabqVar.f25479EcrQTnpuWeUz.mo27901zyhKqkFVOX()) {
                zabqVar.m28253qkFVOXoBRSAaY();
            } else {
                zabqVar.m28249LdHgwGPDjtfZsNJM();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        if (Looper.myLooper() == this.f25476eUzyhK.f25292OXoBRSAa.getLooper()) {
            m28246puWeUzyhK();
        } else {
            this.f25476eUzyhK.f25292OXoBRSAa.post(new zabm(this));
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        if (Looper.myLooper() == this.f25476eUzyhK.f25292OXoBRSAa.getLooper()) {
            m28234lCixm(i);
        } else {
            this.f25476eUzyhK.f25292OXoBRSAa.post(new zabn(this, i));
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m28227EcrQTnpuWeUzy() {
        return m28241RSAaYbLdHgwGP(true);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m28228DjtfZs() {
        if (this.f25477ZsNJMlCixm) {
            GoogleApiManager googleApiManager = this.f25476eUzyhK;
            googleApiManager.f25292OXoBRSAa.removeMessages(11, this.f25472VOXoBRSAa);
            GoogleApiManager googleApiManager2 = this.f25476eUzyhK;
            googleApiManager2.f25292OXoBRSAa.removeMessages(9, this.f25472VOXoBRSAa);
            this.f25477ZsNJMlCixm = false;
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m28229lCixm(ConnectionResult connectionResult, Exception exc) {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        zact zactVar = this.f25470lCixm;
        if (zactVar != null) {
            zactVar.m28279XoB();
        }
        m28236RSAaY();
        this.f25476eUzyhK.f25289zyhKqkFVO.m28610ixm();
        m28230RSAaYb(connectionResult);
        if ((this.f25479EcrQTnpuWeUz instanceof com.google.android.gms.common.internal.service.zap) && connectionResult.m27821AaYbLdH() != 24) {
            this.f25476eUzyhK.f25294EcrQTnpuWeUz = true;
            GoogleApiManager googleApiManager = this.f25476eUzyhK;
            googleApiManager.f25292OXoBRSAa.sendMessageDelayed(googleApiManager.f25292OXoBRSAa.obtainMessage(19), 300000L);
        }
        if (connectionResult.m27821AaYbLdH() == 4) {
            m28256oBRSAaY(GoogleApiManager.f25280xb13f1487);
            return;
        }
        if (this.f25482hKqkFVOX.isEmpty()) {
            this.f25478Cixm = connectionResult;
            return;
        }
        if (exc != null) {
            Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
            m28251jtfZsNJMlC(null, exc, false);
            return;
        }
        if (!this.f25476eUzyhK.f25295YbLdHgw) {
            m28256oBRSAaY(GoogleApiManager.m28035jtfZsNJMlC(this.f25472VOXoBRSAa, connectionResult));
            return;
        }
        m28251jtfZsNJMlC(GoogleApiManager.m28035jtfZsNJMlC(this.f25472VOXoBRSAa, connectionResult), null, true);
        if (this.f25482hKqkFVOX.isEmpty() || m28250zyhKq(connectionResult) || this.f25476eUzyhK.m28055oBRSAaY(connectionResult, this.f25475zyhKqkFVO)) {
            return;
        }
        if (connectionResult.m27821AaYbLdH() == 18) {
            this.f25477ZsNJMlCixm = true;
        }
        if (!this.f25477ZsNJMlCixm) {
            m28256oBRSAaY(GoogleApiManager.m28035jtfZsNJMlC(this.f25472VOXoBRSAa, connectionResult));
            return;
        }
        GoogleApiManager googleApiManager2 = this.f25476eUzyhK;
        googleApiManager2.f25292OXoBRSAa.sendMessageDelayed(Message.obtain(googleApiManager2.f25292OXoBRSAa, 9, this.f25472VOXoBRSAa), 5000L);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m28230RSAaYb(ConnectionResult connectionResult) {
        Iterator it = this.f25480LdHgwGPDjtfZsNJM.iterator();
        while (it.hasNext()) {
            ((zal) it.next()).m28306EcrQTnpuWeUzy(this.f25472VOXoBRSAa, connectionResult, Objects.m28473zyhKqkFVOX(connectionResult, ConnectionResult.f25123jtfZsNJMlC) ? this.f25479EcrQTnpuWeUz.mo27905qkFVOXoBRSAaY() : null);
        }
        this.f25480LdHgwGPDjtfZsNJM.clear();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m28231fZsNJMl() {
        this.f25476eUzyhK.f25292OXoBRSAa.removeMessages(12, this.f25472VOXoBRSAa);
        ApiKey apiKey = this.f25472VOXoBRSAa;
        GoogleApiManager googleApiManager = this.f25476eUzyhK;
        googleApiManager.f25292OXoBRSAa.sendMessageDelayed(googleApiManager.f25292OXoBRSAa.obtainMessage(12, apiKey), this.f25476eUzyhK.f25298hKqkFVOX);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int m28232EcrQTnpuWeU() {
        return this.f25475zyhKqkFVO;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final boolean m28233OXoBRS() {
        return this.f25479EcrQTnpuWeUz.mo27901zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m28234lCixm(int i) {
        m28236RSAaY();
        this.f25477ZsNJMlCixm = true;
        this.f25473RSAaY.m28140oBRSAaY(i, this.f25479EcrQTnpuWeUz.mo27906OXoBRSAaYbL());
        ApiKey apiKey = this.f25472VOXoBRSAa;
        GoogleApiManager googleApiManager = this.f25476eUzyhK;
        googleApiManager.f25292OXoBRSAa.sendMessageDelayed(Message.obtain(googleApiManager.f25292OXoBRSAa, 9, apiKey), 5000L);
        ApiKey apiKey2 = this.f25472VOXoBRSAa;
        GoogleApiManager googleApiManager2 = this.f25476eUzyhK;
        googleApiManager2.f25292OXoBRSAa.sendMessageDelayed(Message.obtain(googleApiManager2.f25292OXoBRSAa, 11, apiKey2), 120000L);
        this.f25476eUzyhK.f25289zyhKqkFVO.m28610ixm();
        Iterator it = this.f25481jtfZsNJMlC.values().iterator();
        while (it.hasNext()) {
            ((zaci) it.next()).f25515ixm.run();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zau
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H */
    public final void mo28213AaYbLdH(ConnectionResult connectionResult, Api api, boolean z) {
        throw null;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m28235EcrQTnpuWeU(zal zalVar) {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        this.f25480LdHgwGPDjtfZsNJM.add(zalVar);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m28236RSAaY() {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        this.f25478Cixm = null;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m28237XoBRSAaYbLdHgw() {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        m28256oBRSAaY(GoogleApiManager.f25281OXoBRS);
        this.f25473RSAaY.m28138jtfZsNJMlC();
        for (ListenerHolder.ListenerKey listenerKey : (ListenerHolder.ListenerKey[]) this.f25481jtfZsNJMlC.keySet().toArray(new ListenerHolder.ListenerKey[0])) {
            m28257jtfZsNJMlC(new zah(listenerKey, new TaskCompletionSource()));
        }
        m28230RSAaYb(new ConnectionResult(4));
        if (this.f25479EcrQTnpuWeUz.mo27901zyhKqkFVOX()) {
            this.f25479EcrQTnpuWeUz.mo27894fZsNJMl(new zabp(this));
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m28238zyhKqkFVO() {
        this.f25474XoBRSAaYbLdHgw++;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void m28239eUzyhK() {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        if (this.f25477ZsNJMlCixm) {
            m28228DjtfZs();
            GoogleApiManager googleApiManager = this.f25476eUzyhK;
            m28256oBRSAaY(googleApiManager.f25297jtfZsNJMlC.mo27834lCixm(googleApiManager.f25296LdHgwGPDjtfZsNJM) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f25479EcrQTnpuWeUz.mo27907oBRSAaY("Timing out connection while resuming.");
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m28240ZsNJMlCixm(ConnectionResult connectionResult) {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        Api.Client client = this.f25479EcrQTnpuWeUz;
        client.mo27907oBRSAaY("onSignInFailed for " + client.getClass().getName() + " with " + String.valueOf(connectionResult));
        m28229lCixm(connectionResult, null);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final boolean m28241RSAaYbLdHgwGP(boolean z) {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        if (!this.f25479EcrQTnpuWeUz.mo27901zyhKqkFVOX() || !this.f25481jtfZsNJMlC.isEmpty()) {
            return false;
        }
        if (!this.f25473RSAaY.m28139qkFVOXoBRSAaY()) {
            this.f25479EcrQTnpuWeUz.mo27907oBRSAaY("Timing out service connection.");
            return true;
        }
        if (!z) {
            return false;
        }
        m28231fZsNJMl();
        return false;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final boolean m28242qkFVOXoB(zai zaiVar) {
        if (!(zaiVar instanceof zac)) {
            m28248YbLdHgwGPDjtfZsN(zaiVar);
            return true;
        }
        zac zacVar = (zac) zaiVar;
        Feature featureM28245ixm = m28245ixm(zacVar.mo28271qkFVOXoBRSAaY(this));
        if (featureM28245ixm == null) {
            m28248YbLdHgwGPDjtfZsN(zaiVar);
            return true;
        }
        Log.w("GoogleApiManager", this.f25479EcrQTnpuWeUz.getClass().getName() + " could not execute call because it requires feature (" + featureM28245ixm.m27828AaYbLdH() + ", " + featureM28245ixm.m27829oBRSAaYb() + ").");
        if (!this.f25476eUzyhK.f25295YbLdHgw || !zacVar.mo28270jtfZsNJMlC(this)) {
            zacVar.mo28280EcrQTnpuWeUzy(new UnsupportedApiCallException(featureM28245ixm));
            return true;
        }
        zabs zabsVar = new zabs(this.f25472VOXoBRSAa, featureM28245ixm, null);
        int iIndexOf = this.f25471EcrQTnpuWeU.indexOf(zabsVar);
        if (iIndexOf >= 0) {
            zabs zabsVar2 = (zabs) this.f25471EcrQTnpuWeU.get(iIndexOf);
            this.f25476eUzyhK.f25292OXoBRSAa.removeMessages(15, zabsVar2);
            GoogleApiManager googleApiManager = this.f25476eUzyhK;
            googleApiManager.f25292OXoBRSAa.sendMessageDelayed(Message.obtain(googleApiManager.f25292OXoBRSAa, 15, zabsVar2), 5000L);
            return false;
        }
        this.f25471EcrQTnpuWeU.add(zabsVar);
        GoogleApiManager googleApiManager2 = this.f25476eUzyhK;
        googleApiManager2.f25292OXoBRSAa.sendMessageDelayed(Message.obtain(googleApiManager2.f25292OXoBRSAa, 15, zabsVar), 5000L);
        GoogleApiManager googleApiManager3 = this.f25476eUzyhK;
        googleApiManager3.f25292OXoBRSAa.sendMessageDelayed(Message.obtain(googleApiManager3.f25292OXoBRSAa, 16, zabsVar), 120000L);
        ConnectionResult connectionResult = new ConnectionResult(2, null);
        if (m28250zyhKq(connectionResult)) {
            return false;
        }
        this.f25476eUzyhK.m28055oBRSAaY(connectionResult, this.f25475zyhKqkFVO);
        return false;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m28243Cixm() {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        if (this.f25477ZsNJMlCixm) {
            m28249LdHgwGPDjtfZsNJM();
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Api.Client m28244ixm() {
        return this.f25479EcrQTnpuWeUz;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Feature m28245ixm(Feature[] featureArr) {
        if (featureArr != null && featureArr.length != 0) {
            Feature[] featureArrMo27897RSAaYbLdHgwGP = this.f25479EcrQTnpuWeUz.mo27897RSAaYbLdHgwGP();
            if (featureArrMo27897RSAaYbLdHgwGP == null) {
                featureArrMo27897RSAaYbLdHgwGP = new Feature[0];
            }
            ArrayMap arrayMap = new ArrayMap(featureArrMo27897RSAaYbLdHgwGP.length);
            for (Feature feature : featureArrMo27897RSAaYbLdHgwGP) {
                arrayMap.put(feature.m27828AaYbLdH(), Long.valueOf(feature.m27829oBRSAaYb()));
            }
            for (Feature feature2 : featureArr) {
                Long l = (Long) arrayMap.get(feature2.m27828AaYbLdH());
                if (l == null || l.longValue() < feature2.m27829oBRSAaYb()) {
                    return feature2;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m28246puWeUzyhK() {
        m28236RSAaY();
        m28230RSAaYb(ConnectionResult.f25123jtfZsNJMlC);
        m28228DjtfZs();
        Iterator it = this.f25481jtfZsNJMlC.values().iterator();
        while (it.hasNext()) {
            zaci zaciVar = (zaci) it.next();
            if (m28245ixm(zaciVar.f25516zyhKqkFVOX.m28079ixm()) != null) {
                it.remove();
            } else {
                try {
                    zaciVar.f25516zyhKqkFVOX.mo28078RSAaYb(this.f25479EcrQTnpuWeUz, new TaskCompletionSource());
                } catch (DeadObjectException unused) {
                    onConnectionSuspended(3);
                    this.f25479EcrQTnpuWeUz.mo27907oBRSAaY("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        m28253qkFVOXoBRSAaY();
        m28231fZsNJMl();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean m28247zyhKqkFVOX() {
        return this.f25479EcrQTnpuWeUz.mo27898ixm();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m28248YbLdHgwGPDjtfZsN(zai zaiVar) {
        zaiVar.mo28281RSAaYb(this.f25473RSAaY, m28247zyhKqkFVOX());
        try {
            zaiVar.mo28282ixm(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.f25479EcrQTnpuWeUz.mo27907oBRSAaY("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m28249LdHgwGPDjtfZsNJM() {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        if (this.f25479EcrQTnpuWeUz.mo27901zyhKqkFVOX() || this.f25479EcrQTnpuWeUz.mo27904jtfZsNJMlC()) {
            return;
        }
        try {
            GoogleApiManager googleApiManager = this.f25476eUzyhK;
            int iM28609EcrQTnpuWeUzy = googleApiManager.f25289zyhKqkFVO.m28609EcrQTnpuWeUzy(googleApiManager.f25296LdHgwGPDjtfZsNJM, this.f25479EcrQTnpuWeUz);
            if (iM28609EcrQTnpuWeUzy == 0) {
                GoogleApiManager googleApiManager2 = this.f25476eUzyhK;
                Api.Client client = this.f25479EcrQTnpuWeUz;
                zabu zabuVar = new zabu(googleApiManager2, client, this.f25472VOXoBRSAa);
                if (client.mo27898ixm()) {
                    ((zact) Preconditions.m28484qkFVOXoB(this.f25470lCixm)).m28278Cixm(zabuVar);
                }
                try {
                    this.f25479EcrQTnpuWeUz.mo27900puWeUzyhK(zabuVar);
                    return;
                } catch (SecurityException e) {
                    m28229lCixm(new ConnectionResult(10), e);
                    return;
                }
            }
            ConnectionResult connectionResult = new ConnectionResult(iM28609EcrQTnpuWeUzy, null);
            Log.w("GoogleApiManager", "The service for " + this.f25479EcrQTnpuWeUz.getClass().getName() + " is not available: " + connectionResult.toString());
            m28229lCixm(connectionResult, null);
        } catch (IllegalStateException e2) {
            m28229lCixm(new ConnectionResult(10), e2);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final boolean m28250zyhKq(ConnectionResult connectionResult) {
        synchronized (GoogleApiManager.f25283VOXoBRSAaYb) {
            try {
                GoogleApiManager googleApiManager = this.f25476eUzyhK;
                if (googleApiManager.f25293Cixm == null || !googleApiManager.f25288XoBRSAaYbLdHgw.contains(this.f25472VOXoBRSAa)) {
                    return false;
                }
                this.f25476eUzyhK.f25293Cixm.m28314puWeUzyhK(connectionResult, this.f25475zyhKqkFVO);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m28251jtfZsNJMlC(Status status, Exception exc, boolean z) {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator it = this.f25482hKqkFVOX.iterator();
        while (it.hasNext()) {
            zai zaiVar = (zai) it.next();
            if (!z || zaiVar.f25558zyhKqkFVOX == 2) {
                if (status != null) {
                    zaiVar.mo28284zyhKqkFVOX(status);
                } else {
                    zaiVar.mo28280EcrQTnpuWeUzy(exc);
                }
                it.remove();
            }
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final Map m28252xm() {
        return this.f25481jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m28253qkFVOXoBRSAaY() {
        ArrayList arrayList = new ArrayList(this.f25482hKqkFVOX);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zai zaiVar = (zai) arrayList.get(i);
            if (!this.f25479EcrQTnpuWeUz.mo27901zyhKqkFVOX()) {
                return;
            }
            if (m28242qkFVOXoB(zaiVar)) {
                this.f25482hKqkFVOX.remove(zaiVar);
            }
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final ConnectionResult m28254OXoBRSAaYbL() {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        return this.f25478Cixm;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final int m28255zyhKqkFVOX() {
        return this.f25474XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m28256oBRSAaY(Status status) {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        m28251jtfZsNJMlC(status, null, false);
    }

    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final void mo20407Cixm(ConnectionResult connectionResult) {
        m28229lCixm(connectionResult, null);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m28257jtfZsNJMlC(zai zaiVar) {
        Preconditions.m28478RSAaYb(this.f25476eUzyhK.f25292OXoBRSAa);
        if (this.f25479EcrQTnpuWeUz.mo27901zyhKqkFVOX()) {
            if (m28242qkFVOXoB(zaiVar)) {
                m28231fZsNJMl();
                return;
            } else {
                this.f25482hKqkFVOX.add(zaiVar);
                return;
            }
        }
        this.f25482hKqkFVOX.add(zaiVar);
        ConnectionResult connectionResult = this.f25478Cixm;
        if (connectionResult == null || !connectionResult.m27823qkFVOXoB()) {
            m28249LdHgwGPDjtfZsNJM();
        } else {
            m28229lCixm(this.f25478Cixm, null);
        }
    }
}
