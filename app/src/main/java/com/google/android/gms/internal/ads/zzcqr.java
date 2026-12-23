package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcqr extends com.google.android.gms.ads.internal.client.zzcx {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzdxh f34646lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final zzblk f34649EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzdxc f34650VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzelu f34651RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final zzflu f34652XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzcdz f34653zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final zzdae f34654eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final zzecr f34655ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final zzdzl f34656OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final zzfqj f34657Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final VersionInfoParcel f34658EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final zzedy f34659YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzerw f34660LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzebw f34661jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f34662hKqkFVOX;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f34648OXoBRS = false;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final Long f34647xb13f1487 = Long.valueOf(com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28735EcrQTnpuWeUzy());

    public zzcqr(Context context, VersionInfoParcel versionInfoParcel, zzdxc zzdxcVar, zzelu zzeluVar, zzerw zzerwVar, zzebw zzebwVar, zzcdz zzcdzVar, zzdxh zzdxhVar, zzecr zzecrVar, zzblk zzblkVar, zzfqj zzfqjVar, zzflu zzfluVar, zzdae zzdaeVar, zzdzl zzdzlVar, zzedy zzedyVar) {
        this.f34662hKqkFVOX = context;
        this.f34658EcrQTnpuWeUz = versionInfoParcel;
        this.f34650VOXoBRSAa = zzdxcVar;
        this.f34651RSAaY = zzeluVar;
        this.f34660LdHgwGPDjtfZsNJM = zzerwVar;
        this.f34661jtfZsNJMlC = zzebwVar;
        this.f34653zyhKqkFVO = zzcdzVar;
        this.f34646lCixm = zzdxhVar;
        this.f34655ZsNJMlCixm = zzecrVar;
        this.f34649EcrQTnpuWeU = zzblkVar;
        this.f34657Cixm = zzfqjVar;
        this.f34652XoBRSAaYbLdHgw = zzfluVar;
        this.f34654eUzyhK = zzdaeVar;
        this.f34656OXoBRSAa = zzdzlVar;
        this.f34659YbLdHgw = zzedyVar;
    }

    public final /* synthetic */ void zzc() {
        zzfmd.m35800zyhKqkFVOX(this.f34662hKqkFVOX, true);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m33139EcrQTnpuWeUzy() {
        if (com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27229x6428a58a()) {
            String strMo27251Cixm = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27251Cixm();
            if (com.google.android.gms.ads.internal.zzt.m27402DjtfZsNJMl().m27120oBRSAaY(this.f34662hKqkFVOX, strMo27251Cixm, this.f34658EcrQTnpuWeUz.f24340hKqkFVOX)) {
                return;
            }
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27219LdHgwGPDj(false);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27247("");
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü */
    public final void mo26685yhKqkFVOXoB(boolean z) throws RemoteException {
        try {
            zzgch.m36755zyhKqkFVOX(this.f34662hKqkFVOX).m36756EcrQTnpuWeUzy(z);
        } catch (IOException e) {
            throw new RemoteException(e.getMessage());
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final List mo26677DjtfZs() {
        return this.f34661jtfZsNJMlC.m34539RSAaYb();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public final synchronized void mo26686hKqkFVOXoB(boolean z) {
        com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27077ixm(z);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS */
    public final synchronized void mo26687x30d4d93a(String str) {
        Context context = this.f34662hKqkFVOX;
        zzbiq.m31383zyhKqkFVOX(context);
        if (!TextUtils.isEmpty(str)) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29741ZsNJMlCix)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27396EcrQTnpuWeU().m27351zyhKqkFVOX(context, this.f34658EcrQTnpuWeUz, str, null, this.f34657Cixm, null, null, this.f34655ZsNJMlCixm.m34598ixm());
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final synchronized float mo26688fZsNJMl() {
        return com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27075EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᔴf㓳Á㽴àᩑZⴳè㩌Ùⳅs㷕NᾝJ㘌ÀἃðᢅMᜌéⲦúᗣlᄷþ㣘ù㿯ò㵜ÿῄCጄµứñ㛐åᥙi㺌x㺽m㓍ËᐘëᰚᑪᕑḴᲃᆔⲌ */
    public final void mo26678fZsNJMlCixm(zzbrw zzbrwVar) {
        this.f34661jtfZsNJMlC.m34537EcrQTnpuWeUzy(zzbrwVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ */
    public final void mo26679Cixm(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29674KqkFVOX)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32271sNJMlCixm(str);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final synchronized boolean mo26689lCixm() {
        return com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27076RSAaYb();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᛈßᤂv㵪IᐡóᶖÊᛞÜ㷔Æㆎªⱌº㮭E㮙c㶥r㰔î㰲Q㘞øᔸT㕃nᲙÌ㴌pኟuⲘW㡢õ㴯eᾹUẪÈᨐÉャÚᲚzᗏûㆊy㤇ÅⰯÃㅰÄ〸ïᲁÝ */
    public final void mo26680x7af84746(zzbvc zzbvcVar) {
        this.f34652XoBRSAaYbLdHgw.m35754ixm(zzbvcVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public final synchronized void mo26681zyhKqkFVO() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29903qkFVOX)).booleanValue()) {
            com.google.android.gms.ads.internal.zzt.m27415xm().m31753ixm();
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30029eUzyhKqk)).booleanValue()) {
                com.google.android.gms.ads.internal.client.zzay.m26557RSAaYb();
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ᬣmᑽËᅡë㿣Ḛⅵᐰ㭑㩆㾧㥴ⷂ㽚Ⴙᒀṅᾣ㑔㿒 */
    public final void mo26682m(com.google.android.gms.ads.internal.client.zzfr zzfrVar) {
        this.f34653zyhKqkFVO.m32192EcrQTnpuWeUzy(this.f34662hKqkFVOX, zzfrVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo26690RSAaYbLdHgwGP() {
        this.f34661jtfZsNJMlC.m34550zyhKqkFVOX();
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final String mo26691qkFVOXoB() {
        return this.f34658EcrQTnpuWeUz.f24340hKqkFVOX;
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final synchronized void mo26683ixm() {
        if (this.f34648OXoBRS) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Mobile ads is initialized already.");
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30029eUzyhKqk)).booleanValue()) {
            com.google.android.gms.ads.internal.client.zzay.m26558ixm();
        }
        Context context = this.f34662hKqkFVOX;
        zzbiq.m31383zyhKqkFVOX(context);
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32278puWeUzyhK(context, this.f34658EcrQTnpuWeUz, this.f34656OXoBRSAa);
        this.f34654eUzyhK.m33503EcrQTnpuWeUzy();
        com.google.android.gms.ads.internal.zzt.m27412zyhKq().m31043zyhKqkFVOX(context);
        this.f34648OXoBRS = true;
        this.f34661jtfZsNJMlC.m34548ixm();
        this.f34660LdHgwGPDjtfZsNJM.m35099zyhKqkFVOX();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29692x7af84746)).booleanValue()) {
            this.f34646lCixm.m34352zyhKqkFVOX();
        }
        this.f34655ZsNJMlCixm.m34586EcrQTnpuWeUzy();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30038hKqkFVOX)).booleanValue()) {
            zzcfr.f31541zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcqq
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f34645hKqkFVOX.m33139EcrQTnpuWeUzy();
                }
            });
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29643EcrQTnpuWeUzy)).booleanValue()) {
            zzcfr.f31541zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcqn
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f34640hKqkFVOX.m33140hKqkFVOXoBRS();
                }
            });
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29787ixm)).booleanValue()) {
            zzcfr.f31541zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcql
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f34638hKqkFVOX.zzc();
                }
            });
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29711gwGPDjtf)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30102fZsNJMl)).booleanValue()) {
                zzcfr.f31541zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcqm
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f34639hKqkFVOX.m33141qkFVOXoBRSAaY();
                    }
                });
            }
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29559kFVOXoB)).booleanValue()) {
            final zzedy zzedyVar = this.f34659YbLdHgw;
            zzhcg zzhcgVar = zzcfr.f31542jtfZsNJMlC;
            Objects.requireNonNull(zzedyVar);
            zzhcgVar.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcqk
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzedyVar.m34671zyhKqkFVOX();
                }
            });
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: ⳃñᾼå㼦iᡞx㙍mᶯËᬛë㦥㜘Ễ㔪ᡜ㟅ኜᗐᰄῪ㖆㜨ដ㷰 */
    public final void mo26692ixm(com.google.android.gms.ads.internal.client.zzdk zzdkVar) {
        this.f34655ZsNJMlCixm.m34590EcrQTnpuWeU(zzdkVar, zzecq.API);
    }

    /* JADX INFO: renamed from: 々hờô㷂KṣÏ㭳Â㕯qⲨÍㅝk㯦F㷚V㟂ç㳟O㗵Õ㞱Ø㑋X㱈ÞⳠö㠰Òᥘäᾒo㢓BᕂíㅐüᘕÎ㼋Ôᣎý㓶RᛉS, reason: contains not printable characters */
    public final /* synthetic */ void m33140hKqkFVOXoBRS() {
        this.f34649EcrQTnpuWeU.m31488zyhKqkFVOX(new zzcac());
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: 㗉Õ㡷ØᲸX㓟Þ㣰ö㾷Òㅛä㦄o㑊B㼰íᴼüᓀÎၷÔ㣨ý */
    public final void mo26693XoB(IObjectWrapper iObjectWrapper, String str) {
        if (iObjectWrapper == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Wrapped context is null. Failed to open debug menu.");
            return;
        }
        Context context = (Context) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
        if (context == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Context is null. Failed to open debug menu.");
        } else {
            com.google.android.gms.ads.internal.util.zzat zzatVar = new com.google.android.gms.ads.internal.util.zzat(context);
            zzatVar.m27095ixm(str);
            zzatVar.m27087RSAaYb(this.f34658EcrQTnpuWeUz.f24340hKqkFVOX);
            zzatVar.m27085EcrQTnpuWeUzy();
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ */
    public final synchronized void mo26694Cixm(float f) {
        com.google.android.gms.ads.internal.zzt.m27404qkFVOXoB().m27078zyhKqkFVOX(f);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: 㤐âㇵÛ㽏fᅎÁ㛼à㫳Zᰣè㐊Ù㗴sᎏNᗥJ㙷ÀỪðⰣM㥹é㑻úᑗl㣿þ */
    public final void mo26684fZsNJMl(String str, IObjectWrapper iObjectWrapper) {
        String strM27291Cixm;
        Runnable runnable;
        Context context = this.f34662hKqkFVOX;
        zzbiq.m31383zyhKqkFVOX(context);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29541NJMlCixm)).booleanValue()) {
            try {
                com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
                strM27291Cixm = com.google.android.gms.ads.internal.util.zzs.m27291Cixm(context);
            } catch (RemoteException | RuntimeException e) {
                com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "NonagonMobileAdsSettingManager_AppId");
                strM27291Cixm = "";
            }
        } else {
            strM27291Cixm = "";
        }
        boolean z = true;
        String str2 = true == TextUtils.isEmpty(strM27291Cixm) ? str : strM27291Cixm;
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29741ZsNJMlCix)).booleanValue();
        zzbih zzbihVar = zzbiq.f30342gwGPDjtfZ;
        boolean zBooleanValue2 = zBooleanValue | ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).booleanValue()) {
            final Runnable runnable2 = (Runnable) ObjectWrapper.m28859DjtfZsNJ(iObjectWrapper);
            runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzcqo
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzhcg zzhcgVar = zzcfr.f31542jtfZsNJMlC;
                    final zzcqr zzcqrVar = this.f34642hKqkFVOX;
                    final Runnable runnable3 = runnable2;
                    zzhcgVar.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcqp
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            zzcqrVar.m33142gwGPDjtfZsNJMl(runnable3);
                        }
                    });
                }
            };
        } else {
            runnable = null;
            z = zBooleanValue2;
        }
        Runnable runnable3 = runnable;
        if (z) {
            com.google.android.gms.ads.internal.zzt.m27396EcrQTnpuWeU().m27351zyhKqkFVOX(this.f34662hKqkFVOX, this.f34658EcrQTnpuWeUz, str2, runnable3, this.f34657Cixm, this.f34656OXoBRSAa, this.f34647xb13f1487, this.f34655ZsNJMlCixm.m34598ixm());
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m33141qkFVOXoBRSAaY() {
        com.google.android.gms.ads.internal.zzt.m27417OXoBRSAaYbL().m31426zyhKqkFVOX(this.f34662hKqkFVOX, this.f34656OXoBRSAa);
    }

    @Override // com.google.android.gms.ads.internal.client.zzcy
    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC */
    public final void mo26695JMlC(String str) {
        this.f34660LdHgwGPDjtfZsNJM.m35104oBRSAaY(str);
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final /* synthetic */ void m33142gwGPDjtfZsNJMl(Runnable runnable) {
        Preconditions.m28490jtfZsNJMlC("Adapters must be initialized on the main thread.");
        Map mapM32258jtfZsNJMlC = com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32287OXoBRSAaYbL().mo27244YbLdHgwGPDjtfZsN().m32258jtfZsNJMlC();
        if (mapM32258jtfZsNJMlC.isEmpty()) {
            return;
        }
        if (runnable != null) {
            try {
                runnable.run();
            } catch (Throwable th) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Could not initialize rewarded ads.", th);
                return;
            }
        }
        if (this.f34650VOXoBRSAa.m34345ixm()) {
            HashMap map = new HashMap();
            Iterator it = mapM32258jtfZsNJMlC.values().iterator();
            while (it.hasNext()) {
                for (zzbuv zzbuvVar : ((zzbuw) it.next()).f30955zyhKqkFVOX) {
                    String str = zzbuvVar.f30952EcrQTnpuWeUzy;
                    for (String str2 : zzbuvVar.f30954zyhKqkFVOX) {
                        if (!map.containsKey(str2)) {
                            map.put(str2, new ArrayList());
                        }
                        if (str != null) {
                            ((List) map.get(str2)).add(str);
                        }
                    }
                }
            }
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                try {
                    zzelv zzelvVarMo34932zyhKqkFVOX = this.f34651RSAaY.mo34932zyhKqkFVOX(str3, jSONObject);
                    if (zzelvVarMo34932zyhKqkFVOX != null) {
                        zzflw zzflwVar = (zzflw) zzelvVarMo34932zyhKqkFVOX.f37588EcrQTnpuWeUzy;
                        if (!zzflwVar.m35770DjtfZsNJMl() && zzflwVar.m35783xm()) {
                            zzflwVar.m35769sNJMlCixm(this.f34662hKqkFVOX, (zzeni) zzelvVarMo34932zyhKqkFVOX.f37589ixm, (List) entry.getValue());
                            StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 45);
                            sb.append("Initialized rewarded video mediation adapter ");
                            sb.append(str3);
                            String string = sb.toString();
                            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string);
                        }
                    }
                } catch (zzflf e) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 56);
                    sb2.append("Failed to initialize rewarded video mediation adapter \"");
                    sb2.append(str3);
                    sb2.append("\"");
                    String string2 = sb2.toString();
                    int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY(string2, e);
                }
            }
        }
    }
}
