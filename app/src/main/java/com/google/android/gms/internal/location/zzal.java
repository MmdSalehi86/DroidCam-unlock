package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.common.api.internal.IStatusCallback;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.GeofencingRequest;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.SleepSegmentRequest;

/* JADX INFO: loaded from: classes2.dex */
public final class zzal extends zza implements zzam {
    public zzal(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService");
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public final void mo42161GPDjtfZsNJMl(boolean z) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42251zyhKqkFVOX(parcelM42155Cixm, z);
        m42154DjtfZsNJ(12, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: ቫQ㖪ø㗽TᅽnⳇÌၜpᰙu㭥Wᡠõ㤥eᬘUㄻÈ㗠ÉዣÚᲯzいûᑹy㞃ÅẈÃ㯆ÄⴁïᦚÝᐣh㱗ôḱK㠡ÏᱤÂᑢq㛱Íㆋk㑁F, reason: contains not printable characters */
    public final void mo42162QTnpuWeUzyhKqkF(PendingIntent pendingIntent) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, pendingIntent);
        m42154DjtfZsNJ(6, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final void mo42163lCixm(LocationSettingsRequest locationSettingsRequest, zzao zzaoVar, String str) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, locationSettingsRequest);
        zzc.m42249RSAaYb(parcelM42155Cixm, zzaoVar);
        parcelM42155Cixm.writeString(null);
        m42154DjtfZsNJ(63, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: ᗤL㠯dᝏH㐐ìዷg㘱wᛟá㥽GㅏP㷳DᄻjⴥÇኤt㓗â㰓ÛᔔfᘟÁᙄà㼪Z㢚è㙘Ù, reason: contains not printable characters */
    public final void mo42164LdHgwGPDjtfZ(Location location) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, location);
        m42154DjtfZsNJ(13, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
    public final void mo42165gwGPDjtfZsNJ(PendingIntent pendingIntent, IStatusCallback iStatusCallback) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, pendingIntent);
        zzc.m42249RSAaYb(parcelM42155Cixm, iStatusCallback);
        m42154DjtfZsNJ(73, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: ᢌlᚈþ㬀ùመò㰏ÿ㢺Cᑧµ㻪ñጛåểiᴰxⳤm㘺Ë㿖ë, reason: contains not printable characters */
    public final void mo42166lCixm(PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest, IStatusCallback iStatusCallback) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, pendingIntent);
        zzc.m42250ixm(parcelM42155Cixm, sleepSegmentRequest);
        zzc.m42249RSAaYb(parcelM42155Cixm, iStatusCallback);
        m42154DjtfZsNJ(79, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: ᲢãふæᶂYᖪÐ㼆b㽩Ó㯲Lⴠd㷠Hᡂì㞒gᗯwᶳá㑒G㭿P㜼D㿻jᨴÇ〳tጢâợÛ㚲f㥝Á, reason: contains not printable characters */
    public final void mo42167YbLdHgwGPDjtf(zzl zzlVar) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, zzlVar);
        m42154DjtfZsNJ(75, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: Ძµဨñẫå㪺iᡪx㡶mዒË㭩ë㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾጻ㲔ⶾᕜ㨕ᇦ㪤えḊ, reason: contains not printable characters */
    public final void mo42168ixm(com.google.android.gms.location.zzbq zzbqVar, zzak zzakVar) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, zzbqVar);
        zzc.m42249RSAaYb(parcelM42155Cixm, zzakVar);
        m42154DjtfZsNJ(74, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: ẝVⵛçᗵO㴺Õ㔇Ø䀀XᆍÞ㦠öᵕÒ㠑äᩋo㓬Bアíკü㺹Î㨑Ôᇖý㥺RဪS㔘AᛓÑ, reason: contains not printable characters */
    public final void mo42169VOXoBRSA(String[] strArr, zzak zzakVar, String str) {
        Parcel parcelM42155Cixm = m42155Cixm();
        parcelM42155Cixm.writeStringArray(strArr);
        zzc.m42249RSAaYb(parcelM42155Cixm, zzakVar);
        parcelM42155Cixm.writeString(str);
        m42154DjtfZsNJ(3, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: ỉç㒿O㻟Õ㱣Ø㼛X㐗Þዏö㓥Òᢲäᄔo㚳B㧑í㪯üᓁÎ㥮Ôᇚý㙾RⵔSᖤA㙬Ñᕪa㤦êᑝãᯘæ, reason: contains not printable characters */
    public final void mo42170OXoBRSAa(zzai zzaiVar) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42249RSAaYb(parcelM42155Cixm, zzaiVar);
        m42154DjtfZsNJ(67, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Location mo42171qkFVOXoB() {
        Parcel parcelM42153AaYbLdH = m42153AaYbLdH(7, m42155Cixm());
        Location location = (Location) zzc.m42248EcrQTnpuWeUzy(parcelM42153AaYbLdH, Location.CREATOR);
        parcelM42153AaYbLdH.recycle();
        return location;
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: べÉᎪÚⲬz㖤ûὝyᾍÅⴣÃ㶑Ä㺐ïᾠÝᆩh㤰ôᚌKᇣÏᗒÂᬞq, reason: contains not printable characters */
    public final void mo42172zyhKq(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent, IStatusCallback iStatusCallback) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, activityTransitionRequest);
        zzc.m42250ixm(parcelM42155Cixm, pendingIntent);
        zzc.m42249RSAaYb(parcelM42155Cixm, iStatusCallback);
        m42154DjtfZsNJ(72, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: もÌ㙎pᲢuふWᶂõᖪe㼆U㽩È㯲ÉⴠÚ㷠zᡂû㞒yᗯÅᶳÃ㑒Ä㭿ï㜼Ý㿻hᨴô〳KጢÏợÂ㚲q㥝Íをk㖂F㻂VኹçᆋO, reason: contains not printable characters */
    public final LocationAvailability mo42173puWeUzyhKqkFVO(String str) {
        Parcel parcelM42155Cixm = m42155Cixm();
        parcelM42155Cixm.writeString(str);
        Parcel parcelM42153AaYbLdH = m42153AaYbLdH(34, parcelM42155Cixm);
        LocationAvailability locationAvailability = (LocationAvailability) zzc.m42248EcrQTnpuWeUzy(parcelM42153AaYbLdH, LocationAvailability.CREATOR);
        parcelM42153AaYbLdH.recycle();
        return locationAvailability;
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: 㒍eኪU㚏È㶾ÉᗪÚ㓭zᄢûᮿy㒝ÅᡔÃ㭄ÄᲷïዀÝቮh㿜ôቖK㐫Ï㠂Â㗟q㯺ÍᦦkᢞFⰕV㭊ç㪚OᗙÕᰏØ㭶X㘫Þ㡌öᾉÒ, reason: contains not printable characters */
    public final void mo42174eUzyhKqkFVOX(GeofencingRequest geofencingRequest, PendingIntent pendingIntent, zzak zzakVar) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, geofencingRequest);
        zzc.m42250ixm(parcelM42155Cixm, pendingIntent);
        zzc.m42249RSAaYb(parcelM42155Cixm, zzakVar);
        m42154DjtfZsNJ(57, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: 㛈þὤù㩁òⱁÿ㣳C㙼µ㾵ñ㽥åᨥiᝆx㺅m㫒Ëትë㕻ᨨ㢇ᨄᐐℲᴱᶡᖺᤞ㺇㒃, reason: contains not printable characters */
    public final void mo42175Cixm(long j, boolean z, PendingIntent pendingIntent) {
        Parcel parcelM42155Cixm = m42155Cixm();
        parcelM42155Cixm.writeLong(j);
        zzc.m42251zyhKqkFVOX(parcelM42155Cixm, true);
        zzc.m42250ixm(parcelM42155Cixm, pendingIntent);
        m42154DjtfZsNJ(5, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
    public final void mo42176bLdHgwGPD(zzbc zzbcVar) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, zzbcVar);
        m42154DjtfZsNJ(59, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: 㡛ÿℜC㪹µᣧñᓎå㐹i㡧xỉm㒿Ë㻟ë㱣㼛㐗ዏ㓥ᢲᄔ㚳㧑㪯ᓁ㥮ᇚ㙾ⵔᖤ㙬ᕪ㤦ᑝᯘቍⰝ, reason: contains not printable characters */
    public final void mo42177Cixm(PendingIntent pendingIntent, zzak zzakVar, String str) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, pendingIntent);
        zzc.m42249RSAaYb(parcelM42155Cixm, zzakVar);
        parcelM42155Cixm.writeString(str);
        m42154DjtfZsNJ(2, parcelM42155Cixm);
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final Location mo42178JMlC(String str) {
        Parcel parcelM42155Cixm = m42155Cixm();
        parcelM42155Cixm.writeString(str);
        Parcel parcelM42153AaYbLdH = m42153AaYbLdH(80, parcelM42155Cixm);
        Location location = (Location) zzc.m42248EcrQTnpuWeUzy(parcelM42153AaYbLdH, Location.CREATOR);
        parcelM42153AaYbLdH.recycle();
        return location;
    }

    @Override // com.google.android.gms.internal.location.zzam
    /* JADX INFO: renamed from: 㸚ì㗗g㴩wᇋá㣑GᠵP㯅D㿌j㴊Ç㠌tᓉâᗚÛᕛfᴠÁ㟎à㬚Z㔿èᇒÙᏑsឰNᨧJᨀÀ㑹ðᤙMᓽéᘪúხl, reason: contains not printable characters */
    public final void mo42179gwGPDjtfZsNJMl(PendingIntent pendingIntent, IStatusCallback iStatusCallback) {
        Parcel parcelM42155Cixm = m42155Cixm();
        zzc.m42250ixm(parcelM42155Cixm, pendingIntent);
        zzc.m42249RSAaYb(parcelM42155Cixm, iStatusCallback);
        m42154DjtfZsNJ(69, parcelM42155Cixm);
    }
}
