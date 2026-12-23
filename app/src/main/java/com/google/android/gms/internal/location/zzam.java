package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IInterface;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SleepSegmentRequest;

/* JADX INFO: loaded from: classes2.dex */
public interface zzam extends IInterface {
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
    void mo42161GPDjtfZsNJMl(boolean z);

    /* JADX INFO: renamed from: ቫQ㖪ø㗽TᅽnⳇÌၜpᰙu㭥Wᡠõ㤥eᬘUㄻÈ㗠ÉዣÚᲯzいûᑹy㞃ÅẈÃ㯆ÄⴁïᦚÝᐣh㱗ôḱK㠡ÏᱤÂᑢq㛱Íㆋk㑁F */
    void mo42162QTnpuWeUzyhKqkF(PendingIntent pendingIntent);

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ */
    void mo42163lCixm(LocationSettingsRequest locationSettingsRequest, zzao zzaoVar, String str);

    /* JADX INFO: renamed from: ᗤL㠯dᝏH㐐ìዷg㘱wᛟá㥽GㅏP㷳DᄻjⴥÇኤt㓗â㰓ÛᔔfᘟÁᙄà㼪Z㢚è㙘Ù */
    void mo42164LdHgwGPDjtfZ(Location location);

    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À */
    void mo42165gwGPDjtfZsNJ(PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    /* JADX INFO: renamed from: ᢌlᚈþ㬀ùመò㰏ÿ㢺Cᑧµ㻪ñጛåểiᴰxⳤm㘺Ë㿖ë */
    void mo42166lCixm(PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest, IStatusCallback iStatusCallback);

    /* JADX INFO: renamed from: ᲢãふæᶂYᖪÐ㼆b㽩Ó㯲Lⴠd㷠Hᡂì㞒gᗯwᶳá㑒G㭿P㜼D㿻jᨴÇ〳tጢâợÛ㚲f㥝Á */
    void mo42167YbLdHgwGPDjtf(zzl zzlVar);

    /* JADX INFO: renamed from: Ძµဨñẫå㪺iᡪx㡶mዒË㭩ë㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾጻ㲔ⶾᕜ㨕ᇦ㪤えḊ */
    void mo42168ixm(com.google.android.gms.location.zzbq zzbqVar, zzak zzakVar);

    /* JADX INFO: renamed from: ẝVⵛçᗵO㴺Õ㔇Ø䀀XᆍÞ㦠öᵕÒ㠑äᩋo㓬Bアíკü㺹Î㨑Ôᇖý㥺RဪS㔘AᛓÑ */
    void mo42169VOXoBRSA(String[] strArr, zzak zzakVar, String str);

    /* JADX INFO: renamed from: ỉç㒿O㻟Õ㱣Ø㼛X㐗Þዏö㓥Òᢲäᄔo㚳B㧑í㪯üᓁÎ㥮Ôᇚý㙾RⵔSᖤA㙬Ñᕪa㤦êᑝãᯘæ */
    void mo42170OXoBRSAa(zzai zzaiVar);

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    Location mo42171qkFVOXoB();

    /* JADX INFO: renamed from: べÉᎪÚⲬz㖤ûὝyᾍÅⴣÃ㶑Ä㺐ïᾠÝᆩh㤰ôᚌKᇣÏᗒÂᬞq */
    void mo42172zyhKq(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent, IStatusCallback iStatusCallback);

    /* JADX INFO: renamed from: もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO */
    LocationAvailability mo42173puWeUzyhKqkFVO(String str);

    /* JADX INFO: renamed from: 㒍eኪU㚏È㶾ÉᗪÚ㓭zᄢûᮿy㒝ÅᡔÃ㭄ÄᲷïዀÝቮh㿜ôቖK㐫Ï㠂Â㗟q㯺ÍᦦkᢞFⰕV㭊ç㪚OᗙÕᰏØ㭶X㘫Þ㡌öᾉÒ */
    void mo42174eUzyhKqkFVOX(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, zzak zzakVar);

    /* JADX INFO: renamed from: 㛈þὤù㩁òⱁÿ㣳C㙼µ㾵ñ㽥åᨥiᝆx㺅m㫒Ëትë㕻ᨨ㢇ᨄᐐℲᴱᶡᖺᤞ㺇㒃 */
    void mo42175Cixm(long j, boolean z, PendingIntent pendingIntent);

    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D */
    void mo42176bLdHgwGPD(zzbc zzbcVar);

    /* JADX INFO: renamed from: 㡛ÿℜC㪹µᣧñᓎå㐹i㡧xỉm㒿Ë㻟ë㱣㼛㐗ዏ㓥ᢲᄔ㚳㧑㪯ᓁ㥮ᇚ㙾ⵔᖤ㙬ᕪ㤦ᑝᯘቍⰝ */
    void mo42177Cixm(PendingIntent pendingIntent, zzak zzakVar, String str);

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC */
    Location mo42178JMlC(String str);

    /* JADX INFO: renamed from: 㸚ì㗗g㴩wᇋá㣑GᠵP㯅D㿌j㴊Ç㠌tᓉâᗚÛᕛfᴠÁ㟎à㬚Z㔿èᇒÙᏑsឰNᨧJᨀÀ㑹ðᤙMᓽéᘪúხl */
    void mo42179gwGPDjtfZsNJMl(PendingIntent pendingIntent, IStatusCallback iStatusCallback);
}
