package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

/* JADX INFO: loaded from: classes2.dex */
public final class zabi implements zaca, zau {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final ClientSettings f25447lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Api.AbstractClientBuilder f25448EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Context f25449VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final GoogleApiAvailabilityLight f25450RSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f25453eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Map f25454ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final zabe f25455OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public volatile zabf f25456Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Condition f25457EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final zabz f25458YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zabh f25459LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Map f25460jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Lock f25461hKqkFVOX;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final Map f25452zyhKqkFVO = new HashMap();

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public ConnectionResult f25451XoBRSAaYbLdHgw = null;

    public zabi(Context context, zabe zabeVar, Lock lock, Looper looper, GoogleApiAvailabilityLight googleApiAvailabilityLight, Map map, ClientSettings clientSettings, Map map2, Api.AbstractClientBuilder abstractClientBuilder, ArrayList arrayList, zabz zabzVar) {
        this.f25449VOXoBRSAa = context;
        this.f25461hKqkFVOX = lock;
        this.f25450RSAaY = googleApiAvailabilityLight;
        this.f25460jtfZsNJMlC = map;
        this.f25447lCixm = clientSettings;
        this.f25454ZsNJMlCixm = map2;
        this.f25448EcrQTnpuWeU = abstractClientBuilder;
        this.f25455OXoBRSAa = zabeVar;
        this.f25458YbLdHgw = zabzVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((zat) arrayList.get(i)).m28317zyhKqkFVOX(this);
        }
        this.f25459LdHgwGPDjtfZsNJM = new zabh(this, looper);
        this.f25457EcrQTnpuWeUz = lock.newCondition();
        this.f25456Cixm = new zaax(this);
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        this.f25461hKqkFVOX.lock();
        try {
            this.f25456Cixm.mo28154zyhKqkFVOX(bundle);
        } finally {
            this.f25461hKqkFVOX.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.ConnectionCallbacks
    public final void onConnectionSuspended(int i) {
        this.f25461hKqkFVOX.lock();
        try {
            this.f25456Cixm.mo28151RSAaYb(i);
        } finally {
            this.f25461hKqkFVOX.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo28122EcrQTnpuWeUzy() {
        return this.f25456Cixm instanceof zaaj;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m28210DjtfZs(zabg zabgVar) {
        zabh zabhVar = this.f25459LdHgwGPDjtfZsNJM;
        zabhVar.sendMessage(zabhVar.obtainMessage(1, zabgVar));
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo28123RSAaYb() {
        if (this.f25456Cixm instanceof zaaj) {
            ((zaaj) this.f25456Cixm).m28152lCixm();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m28211fZsNJMl() throws Throwable {
        zabi zabiVar;
        this.f25461hKqkFVOX.lock();
        try {
            zabiVar = this;
            try {
                zabiVar.f25456Cixm = new zaaw(zabiVar, this.f25447lCixm, this.f25454ZsNJMlCixm, this.f25450RSAaY, this.f25448EcrQTnpuWeU, this.f25461hKqkFVOX, this.f25449VOXoBRSAa);
                zabiVar.f25456Cixm.mo28157oBRSAaY();
                zabiVar.f25457EcrQTnpuWeUz.signalAll();
                zabiVar.f25461hKqkFVOX.unlock();
            } catch (Throwable th) {
                th = th;
                zabiVar.f25461hKqkFVOX.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            zabiVar = this;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m28212lCixm() {
        this.f25461hKqkFVOX.lock();
        try {
            this.f25455OXoBRSAa.m28204xm();
            this.f25456Cixm = new zaaj(this);
            this.f25456Cixm.mo28157oBRSAaY();
            this.f25457EcrQTnpuWeUz.signalAll();
        } finally {
            this.f25461hKqkFVOX.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zau
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void mo28213AaYbLdH(ConnectionResult connectionResult, Api api, boolean z) {
        this.f25461hKqkFVOX.lock();
        try {
            this.f25456Cixm.mo28153ixm(connectionResult, api, z);
        } finally {
            this.f25461hKqkFVOX.unlock();
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m28214qkFVOXoB(RuntimeException runtimeException) {
        zabh zabhVar = this.f25459LdHgwGPDjtfZsNJM;
        zabhVar.sendMessage(zabhVar.obtainMessage(2, runtimeException));
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final BaseImplementation.ApiMethodImpl mo28126ixm(BaseImplementation.ApiMethodImpl apiMethodImpl) {
        apiMethodImpl.m28017zyhKq();
        return this.f25456Cixm.mo28156qkFVOXoBRSAaY(apiMethodImpl);
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo28128zyhKqkFVOX() {
        this.f25456Cixm.mo28150EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m28215YbLdHgwGPDjtfZsN(ConnectionResult connectionResult) {
        this.f25461hKqkFVOX.lock();
        try {
            this.f25451XoBRSAaYbLdHgw = connectionResult;
            this.f25456Cixm = new zaax(this);
            this.f25456Cixm.mo28157oBRSAaY();
            this.f25457EcrQTnpuWeUz.signalAll();
        } finally {
            this.f25461hKqkFVOX.unlock();
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo28130jtfZsNJMlC(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.f25456Cixm);
        for (Api api : this.f25454ZsNJMlCixm.keySet()) {
            String strValueOf = String.valueOf(str);
            printWriter.append((CharSequence) str).append((CharSequence) api.m27882RSAaYb()).println(":");
            ((Api.Client) Preconditions.m28484qkFVOXoB((Api.Client) this.f25460jtfZsNJMlC.get(api.m27881EcrQTnpuWeUzy()))).mo27902YbLdHgwGPDjtfZsN(strValueOf.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // com.google.android.gms.common.api.internal.zaca
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo28132oBRSAaY() {
        if (this.f25456Cixm.mo28155jtfZsNJMlC()) {
            this.f25452zyhKqkFVO.clear();
        }
    }
}
