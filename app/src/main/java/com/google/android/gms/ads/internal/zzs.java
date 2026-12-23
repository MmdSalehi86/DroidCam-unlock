package com.google.android.gms.ads.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzbe;
import com.google.android.gms.ads.internal.client.zzbh;
import com.google.android.gms.ads.internal.client.zzbk;
import com.google.android.gms.ads.internal.client.zzbt;
import com.google.android.gms.ads.internal.client.zzby;
import com.google.android.gms.ads.internal.client.zzcl;
import com.google.android.gms.ads.internal.client.zzcp;
import com.google.android.gms.ads.internal.client.zzcs;
import com.google.android.gms.ads.internal.client.zzdq;
import com.google.android.gms.ads.internal.client.zzdx;
import com.google.android.gms.ads.internal.client.zzea;
import com.google.android.gms.ads.internal.client.zzee;
import com.google.android.gms.ads.internal.client.zzfw;
import com.google.android.gms.ads.internal.client.zzx;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbgm;
import com.google.android.gms.internal.ads.zzbjl;
import com.google.android.gms.internal.ads.zzbkc;
import com.google.android.gms.internal.ads.zzbzk;
import com.google.android.gms.internal.ads.zzbzn;
import com.google.android.gms.internal.ads.zzcbv;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzs extends zzbt {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Context f24634VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzr f24635RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public AsyncTask f24636zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzr f24637EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public WebView f24638LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzbh f24639jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final VersionInfoParcel f24640hKqkFVOX;

    public zzs(Context context, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, VersionInfoParcel versionInfoParcel) {
        this.f24634VOXoBRSAa = context;
        this.f24640hKqkFVOX = versionInfoParcel;
        this.f24637EcrQTnpuWeUz = zzrVar;
        this.f24638LdHgwGPDjtfZsNJM = new WebView(context);
        this.f24635RSAaY = new zzr(context, str);
        m27386RSAaY(0);
        this.f24638LdHgwGPDjtfZsNJM.setVerticalScrollBarEnabled(false);
        this.f24638LdHgwGPDjtfZsNJM.getSettings().setJavaScriptEnabled(true);
        this.f24638LdHgwGPDjtfZsNJM.setWebViewClient(new zzo(this));
        this.f24638LdHgwGPDjtfZsNJM.setOnTouchListener(new zzp(this));
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final void zzc() {
        Preconditions.m28490jtfZsNJMlC("destroy must be called on the main UI thread.");
        this.f24636zyhKqkFVO.cancel(true);
        this.f24638LdHgwGPDjtfZsNJM.destroy();
        this.f24638LdHgwGPDjtfZsNJM = null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final IObjectWrapper mo26605EcrQTnpuWeUzy() {
        Preconditions.m28490jtfZsNJMlC("getAdFrame must be called on the main UI thread.");
        return ObjectWrapper.m28858xa7fb02d5(this.f24638LdHgwGPDjtfZsNJM);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N */
    public final void mo26606GPDjtfZsN(com.google.android.gms.ads.internal.client.zzm zzmVar, zzbk zzbkVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð */
    public final void mo26607GPDjtfZsNJ(zzcl zzclVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ቼkᒭFㅶV㟄çᯒO㫠Õ㕷Ø㰯XᆌÞⲶö㜞Ò㣔äℕo㧵Bᥲí㖇ü㓵ÎႼÔ㟪ýឈRᣟSጠAᵙÑヶa㨫ê㧈ã㞅æ㦸Y㮳Ðထb㵏ÓⶲL */
    public final void mo26608kFVOXoBRSAaYbL(zzfw zzfwVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ዿâⰇÛὮfᐪÁ㡫àᐷZ㛤è㼃ÙⅦs㨤NᶴJ㖿ÀἱðὟM㪸éⅱúⱪlクþ㯯ù */
    public final void mo26609fZsNJMl(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        throw new IllegalStateException("AdSize must be set before initialization");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo26610RSAaYb() {
        Preconditions.m28490jtfZsNJMlC("pause must be called on the main UI thread.");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᏽï㒌ÝዳhᐬôᆦK㶌Ï㞚ÂᢼqᏧÍ㴋k㤔F㺤V㤍ç */
    public final void mo26630hKqkFV(zzx zzxVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final Bundle mo26631fZsNJMl() {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᓉQᗚøᕛTᴠn㟎Ì㬚p㔿uᇒWᏑõឰeᨧUᨀÈ㑹ÉᤙÚᓽzᘪûხyᧇÅ㯠ÃᢰÄ㖑ïちÝአh㣫ôᮯK㟴ÏሆÂかq */
    public final void mo26611QTnpuWeUzyhKq(zzdq zzdqVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final long mo26612xb13f1487() {
        return 0L;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo26632lCixm() {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᙴGᙅPᯞD㟹jᬯÇᬚt㰰âᘙÛწfᅚÁᨁàⱈZ㪿èᎇÙ㡳sᘞN〇JひÀᣉðᗮMᬣéᑽúᅡl㿣þḚùⅵòᐰÿ㭑C */
    public final void mo26633GPDjtfZsNJMlC(String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final zzcl mo26614VOXoBRSAa() {
        throw new IllegalStateException("getIAppEventListener not implemented");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh */
    public final boolean mo26615puWeUzyh(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        Preconditions.m28489zyhKq(this.f24638LdHgwGPDjtfZsNJM, "This Search Ad has already been torn down");
        this.f24635RSAaY.m27383jtfZsNJMlC(zzmVar, this.f24640hKqkFVOX);
        this.f24636zyhKqkFVO = new zzq(this, null).execute(new Void[0]);
        return true;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final boolean mo26634XoBRSAaYbLdHgw() {
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public final zzbh mo26616zyhKqkFVO() {
        throw new IllegalStateException("getIAdListener not implemented");
    }

    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    public final /* synthetic */ void m27385EcrQTnpuWeUzy(String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        this.f24634VOXoBRSAa.startActivity(intent);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final String mo26635lCixm() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ */
    public final void mo26617Cixm(long j) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë */
    public final void mo26636Cixm(zzbjl zzbjlVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final String mo26618DjtfZsNJMl() {
        throw new IllegalStateException("getAdUnitId not implemented");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m */
    public final void mo26637sNJMlCixm(zzby zzbyVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final String mo26638RSAaYbLdHgwGP() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo26639qkFVOXoB() {
        throw new IllegalStateException("Unused method");
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final void m27386RSAaY(int i) {
        if (this.f24638LdHgwGPDjtfZsNJM == null) {
            return;
        }
        this.f24638LdHgwGPDjtfZsNJM.setLayoutParams(new ViewGroup.LayoutParams(-1, i));
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: Ⰼzᓞû㰇yᏨÅᶱÃ㛃Ä㕈ï㠥Ý㕣h㿙ôᎯKᒺÏᣪÂ㿬qᓝÍᅞkᣈFἒVၓç㩶O㓋ÕᨼØ㪛XṋÞ㔛ö㧎ÒᨭäᏭo㛊Bᓫíቂü㤕ÎፃÔᄬý */
    public final void mo26619x7a870a43(zzbh zzbhVar) {
        this.f24639jtfZsNJMlC = zzbhVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ⲞÒⴌäⱘo㯎B㮟í㠊ü㠢ÎㅻÔ㟡ýᎾRᮃS㡙A㚷Ñ㟉aᦍêㆢãṬæ㯈YጤÐㄌb㾔ÓᄣL㽦d㲮H㙹ì */
    public final void mo26620oBRSAaYbLdH(zzcs zzcsVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ㆆS㩙AᑃÑ㞴a㐂êⳋãᲑæ㴤Y㐻Ð㪂bㅠÓᄮLぼdⱅHᛏìጷgảwႎá㧺GⲧPᔞD㦈j㗘Ç㚦tᏊâ㬄Ûừf㦃ÁᠱàᾑZ */
    public final void mo26640SAaYbLdHgwGPDjtfZ(String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㒜ñᕉå㷇i㤳xㄪmⴆË㪣ëᄐ㒨Ṏ㳊㺍㸐㫎㷆㵱ឤ㿊㑠Ⰳᓣ */
    public final void mo26641ixm(zzcp zzcpVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㓆îጘQⰡøဒTᑕnቷÌᱪpᚣu㟮W㼣õᄎeፙU㼸ÈᴝÉⱴÚᒽzㄲû㷁y㺳ÅⱛÃᰢÄぷï */
    public final void mo26642QTnpuWeUzy(zzee zzeeVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㔦UᔙÈ㙂ÉᚕÚọzⅩûᘢyẐÅ㞹Ã㸊Ä㳎ïፁÝ㶸hḒôሏK㩮ÏᣖÂ㥖qⱺÍ㵎k㫑FჰV㳲çᣓOቊÕ㓁Ø㫓XᖦÞᕎö㢉Ò㥥ä㻸o */
    public final void mo26621UzyhKqkFVOXo(IObjectWrapper iObjectWrapper) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final boolean mo26643LdHgwGPDjtfZsNJM() {
        return false;
    }

    /* JADX INFO: renamed from: 㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: contains not printable characters */
    public final String m27388QTnpuWeUzyhK() {
        String strM27382zyhKqkFVOX = this.f24635RSAaY.m27382zyhKqkFVOX();
        if (true == TextUtils.isEmpty(strM27382zyhKqkFVOX)) {
            strM27382zyhKqkFVOX = "www.google.com";
        }
        String str = (String) zzbkc.f30469RSAaYb.m31482oBRSAaY();
        StringBuilder sb = new StringBuilder(String.valueOf(strM27382zyhKqkFVOX).length() + 8 + String.valueOf(str).length());
        sb.append("https://");
        sb.append(strM27382zyhKqkFVOX);
        sb.append(str);
        return sb.toString();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㞩Cᒇµↆñ㓝åᢃiᕞxᘧm㔯Ëᝑëᗜᡣㄆ㔾ᦆᢡᾤᗖぞそ㞐ḫ */
    public final void mo26622Cixm(boolean z) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final com.google.android.gms.ads.internal.client.zzr mo26623zyhKq() {
        return this.f24637EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㤭æტY㯳Ðፅb㯸Ó㻝LဖdᲪH㓐ì㕆gⵑwᛩáⲣGᔶPヒD㜇j㠏Çᱵtῦâ */
    public final void mo26624YbLdHgwGPDjt(zzbe zzbeVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㦓ò㺆ÿ㧠Cლµ㣺ñᖍåᆵiⱃx㐦mᨒËᘫë㼥ℓ㷱ᜊᖯ㕕㮲㛍㵞ⳗ */
    public final void mo26644Cixm(zzbzk zzbzkVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo26645qkFVOXoBRSAaY() {
        return false;
    }

    /* JADX INFO: renamed from: 㭃wᰈáᴄG㼾PᙡD㥉j㧨Çጺtዤâ㚕Û㴇f㿡ÁṪàᄳZ, reason: contains not printable characters */
    public final /* synthetic */ WebView m27389wGPDjtfZ() {
        return this.f24638LdHgwGPDjtfZsNJM;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final zzdx mo26625zyhKqkFVOX() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo26626oBRSAaY() {
        Preconditions.m28490jtfZsNJMlC("resume must be called on the main UI thread.");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㲷ùῳòῠÿᆈCⷜµ㩕ñᝐåṏiឦx㿁m㲖Ë㕖ëᦊ〩㱵 */
    public final void mo26646Cixm(zzbzn zzbznVar, String str) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public final zzea mo26627jtfZsNJMlC() {
        return null;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ */
    public final void mo26628xm(zzbgm zzbgmVar) {
        throw new IllegalStateException("Unused method");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㼔wጏá㼴G㕐P㖯D㧢jⳏÇ㛶t㴫â㠹ÛㄺfᠢÁ㵰àペZቾè */
    public final void mo26647wGPDjtfZ(zzcbv zzcbvVar) {
        throw new IllegalStateException("Unused method");
    }

    /* JADX INFO: renamed from: 㾼Wⷈõᬐe㓙U㯡ÈᯑÉ㲒Úーzᴃûᥟy㫩Å㳧Ã㦔Ä㮴ïΐÝ㟩h㸆ô〡K㩛ÏずÂ㩺qᏱÍ㢛k㩽FⲕV㯷ç㭅O㥙Õ, reason: contains not printable characters */
    public final /* synthetic */ zzbh m27390WeUzyhKqkFVO() {
        return this.f24639jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final int m27391gwGPDjtfZsNJMl(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("height");
        if (TextUtils.isEmpty(queryParameter)) {
            return 0;
        }
        try {
            zzay.m26560zyhKqkFVOX();
            return com.google.android.gms.ads.internal.util.client.zzf.m27012oBRSAaY(this.f24634VOXoBRSAa, Integer.parseInt(queryParameter));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ */
    public final void mo26613LdHgwGPDj(boolean z) {
        throw new IllegalStateException(heJnkK.rll);
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final String m27387XoBRSAaYbLdHgw() {
        Uri.Builder builder = new Uri.Builder();
        builder.scheme("https://").appendEncodedPath((String) zzbkc.f30469RSAaYb.m31482oBRSAaY());
        zzr zzrVar = this.f24635RSAaY;
        if (zzrVar.m27379EcrQTnpuWeUzy() != null) {
            builder.appendQueryParameter(AppLovinEventParameters.SEARCH_QUERY, zzrVar.m27379EcrQTnpuWeUzy());
        }
        builder.appendQueryParameter("pubId", zzrVar.m27381ixm());
        builder.appendQueryParameter(JmghxPSwNM.mcXgDevdsgIn, zzrVar.m27380RSAaYb());
        Map mapM27384oBRSAaY = zzrVar.m27384oBRSAaY();
        for (String str : mapM27384oBRSAaY.keySet()) {
            builder.appendQueryParameter(str, (String) mapM27384oBRSAaY.get(str));
        }
        Uri uriBuild = builder.build();
        String strM27388QTnpuWeUzyhK = m27388QTnpuWeUzyhK();
        String encodedQuery = uriBuild.getEncodedQuery();
        StringBuilder sb = new StringBuilder(strM27388QTnpuWeUzyhK.length() + 1 + String.valueOf(encodedQuery).length());
        sb.append(strM27388QTnpuWeUzyhK);
        sb.append("#");
        sb.append(encodedQuery);
        return sb.toString();
    }
}
