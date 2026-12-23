package com.google.android.gms.ads.internal.overlay;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbog;
import com.google.android.gms.internal.ads.zzboi;
import com.google.android.gms.internal.ads.zzbyu;
import com.google.android.gms.internal.ads.zzcfr;
import com.google.android.gms.internal.ads.zzcku;
import com.google.android.gms.internal.ads.zzdde;
import com.google.android.gms.internal.ads.zzdky;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
public final class AdOverlayInfoParcel extends AbstractSafeParcelable implements ReflectedParcelable {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final String f24228lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final String f24229xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final zzbog f24230OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final zzdde f24231zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final int f24232EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzr f24233VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzcku f24234RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final String f24235XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean f24236zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final VersionInfoParcel f24237eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final zzad f24238ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final boolean f24239x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final String f24240OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final zzdky f24241YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final String f24242sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final int f24243Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zza f24244EcrQTnpuWeUz;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.zzl f24245YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzboi f24246LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final long f24247ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final String f24248VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final zzbyu f24249Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final String f24250jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzc f24251hKqkFVOX;
    public static final Parcelable.Creator<AdOverlayInfoParcel> CREATOR = new zzo();

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static final AtomicLong f24227Cixm = new AtomicLong(0);

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static final ConcurrentHashMap f24226LdHgwGPDjtfZ = new ConcurrentHashMap();

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzbog zzbogVar, zzboi zzboiVar, zzad zzadVar, zzcku zzckuVar, boolean z, int i, String str, VersionInfoParcel versionInfoParcel, zzdky zzdkyVar, zzbyu zzbyuVar, boolean z2) {
        this.f24251hKqkFVOX = null;
        this.f24244EcrQTnpuWeUz = zzaVar;
        this.f24233VOXoBRSAa = zzrVar;
        this.f24234RSAaY = zzckuVar;
        this.f24230OXoBRS = zzbogVar;
        this.f24246LdHgwGPDjtfZsNJM = zzboiVar;
        this.f24250jtfZsNJMlC = null;
        this.f24236zyhKqkFVO = z;
        this.f24228lCixm = null;
        this.f24238ZsNJMlCixm = zzadVar;
        this.f24232EcrQTnpuWeU = i;
        this.f24243Cixm = 3;
        this.f24235XoBRSAaYbLdHgw = str;
        this.f24237eUzyhK = versionInfoParcel;
        this.f24240OXoBRSAa = null;
        this.f24245YbLdHgw = null;
        this.f24229xb13f1487 = null;
        this.f24248VOXoBRSAaYb = null;
        this.f24242sNJMlCixm = null;
        this.f24231zyhKq = null;
        this.f24241YbLdHgwGPDjtfZsN = zzdkyVar;
        this.f24249Cixm = zzbyuVar;
        this.f24239x6428a58a = z2;
        this.f24247ixm = f24227Cixm.getAndIncrement();
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static AdOverlayInfoParcel m26901x30d4d93a(Intent intent) {
        try {
            Bundle bundleExtra = intent.getBundleExtra("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
            bundleExtra.setClassLoader(AdOverlayInfoParcel.class.getClassLoader());
            return (AdOverlayInfoParcel) bundleExtra.getParcelable("com.google.android.gms.ads.inernal.overlay.AdOverlayInfo");
        } catch (Exception e) {
            if (!((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29630FVOXoBRSAa)).booleanValue()) {
                return null;
            }
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32265fZsNJMl(e, "AdOverlayInfoParcel.getFromIntent");
            return null;
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static final IBinder m26903oBRSAaYb(Object obj) {
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29630FVOXoBRSAa)).booleanValue()) {
            return null;
        }
        return ObjectWrapper.m28858xa7fb02d5(obj).asBinder();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM28571zyhKqkFVOX = SafeParcelWriter.m28571zyhKqkFVOX(parcel);
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 2, this.f24251hKqkFVOX, i, false);
        com.google.android.gms.ads.internal.client.zza zzaVar = this.f24244EcrQTnpuWeUz;
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 3, m26903oBRSAaYb(zzaVar), false);
        zzr zzrVar = this.f24233VOXoBRSAa;
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 4, m26903oBRSAaYb(zzrVar), false);
        zzcku zzckuVar = this.f24234RSAaY;
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 5, m26903oBRSAaYb(zzckuVar), false);
        zzboi zzboiVar = this.f24246LdHgwGPDjtfZsNJM;
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 6, m26903oBRSAaYb(zzboiVar), false);
        SafeParcelWriter.m28562lCixm(parcel, 7, this.f24250jtfZsNJMlC, false);
        SafeParcelWriter.m28568ixm(parcel, 8, this.f24236zyhKqkFVO);
        SafeParcelWriter.m28562lCixm(parcel, 9, this.f24228lCixm, false);
        zzad zzadVar = this.f24238ZsNJMlCixm;
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 10, m26903oBRSAaYb(zzadVar), false);
        SafeParcelWriter.m28555DjtfZs(parcel, 11, this.f24232EcrQTnpuWeU);
        SafeParcelWriter.m28555DjtfZs(parcel, 12, this.f24243Cixm);
        SafeParcelWriter.m28562lCixm(parcel, 13, this.f24235XoBRSAaYbLdHgw, false);
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 14, this.f24237eUzyhK, i, false);
        SafeParcelWriter.m28562lCixm(parcel, 16, this.f24240OXoBRSAa, false);
        SafeParcelWriter.m28564DjtfZsNJMl(parcel, 17, this.f24245YbLdHgw, i, false);
        zzbog zzbogVar = this.f24230OXoBRS;
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 18, m26903oBRSAaYb(zzbogVar), false);
        SafeParcelWriter.m28562lCixm(parcel, 19, this.f24229xb13f1487, false);
        SafeParcelWriter.m28562lCixm(parcel, 24, this.f24248VOXoBRSAaYb, false);
        SafeParcelWriter.m28562lCixm(parcel, 25, this.f24242sNJMlCixm, false);
        zzdde zzddeVar = this.f24231zyhKq;
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 26, m26903oBRSAaYb(zzddeVar), false);
        zzdky zzdkyVar = this.f24241YbLdHgwGPDjtfZsN;
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 27, m26903oBRSAaYb(zzdkyVar), false);
        zzbyu zzbyuVar = this.f24249Cixm;
        SafeParcelWriter.m28572YbLdHgwGPDjtfZsN(parcel, 28, m26903oBRSAaYb(zzbyuVar), false);
        SafeParcelWriter.m28568ixm(parcel, 29, this.f24239x6428a58a);
        long j = this.f24247ixm;
        SafeParcelWriter.m28558EcrQTnpuWeU(parcel, 30, j);
        SafeParcelWriter.m28554EcrQTnpuWeUzy(parcel, iM28571zyhKqkFVOX);
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29630FVOXoBRSAa)).booleanValue()) {
            f24226LdHgwGPDjtfZ.put(Long.valueOf(j), new zzp(zzaVar, zzrVar, zzckuVar, zzbogVar, zzboiVar, zzadVar, zzddeVar, zzdkyVar, zzbyuVar, zzcfr.f31538RSAaYb.schedule(new zzq(j), ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29644lCixm)).intValue(), TimeUnit.SECONDS)));
        }
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzbog zzbogVar, zzboi zzboiVar, zzad zzadVar, zzcku zzckuVar, boolean z, int i, String str, String str2, VersionInfoParcel versionInfoParcel, zzdky zzdkyVar, zzbyu zzbyuVar) {
        this.f24251hKqkFVOX = null;
        this.f24244EcrQTnpuWeUz = zzaVar;
        this.f24233VOXoBRSAa = zzrVar;
        this.f24234RSAaY = zzckuVar;
        this.f24230OXoBRS = zzbogVar;
        this.f24246LdHgwGPDjtfZsNJM = zzboiVar;
        this.f24250jtfZsNJMlC = str2;
        this.f24236zyhKqkFVO = z;
        this.f24228lCixm = str;
        this.f24238ZsNJMlCixm = zzadVar;
        this.f24232EcrQTnpuWeU = i;
        this.f24243Cixm = 3;
        this.f24235XoBRSAaYbLdHgw = null;
        this.f24237eUzyhK = versionInfoParcel;
        this.f24240OXoBRSAa = null;
        this.f24245YbLdHgw = null;
        this.f24229xb13f1487 = null;
        this.f24248VOXoBRSAaYb = null;
        this.f24242sNJMlCixm = null;
        this.f24231zyhKq = null;
        this.f24241YbLdHgwGPDjtfZsN = zzdkyVar;
        this.f24249Cixm = zzbyuVar;
        this.f24239x6428a58a = false;
        this.f24247ixm = f24227Cixm.getAndIncrement();
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzad zzadVar, zzcku zzckuVar, int i, VersionInfoParcel versionInfoParcel, String str, com.google.android.gms.ads.internal.zzl zzlVar, String str2, String str3, String str4, zzdde zzddeVar, zzbyu zzbyuVar, String str5) {
        this.f24251hKqkFVOX = null;
        this.f24244EcrQTnpuWeUz = null;
        this.f24233VOXoBRSAa = zzrVar;
        this.f24234RSAaY = zzckuVar;
        this.f24230OXoBRS = null;
        this.f24246LdHgwGPDjtfZsNJM = null;
        this.f24236zyhKqkFVO = false;
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30107Cixm)).booleanValue()) {
            this.f24250jtfZsNJMlC = null;
            this.f24228lCixm = null;
        } else {
            this.f24250jtfZsNJMlC = str2;
            this.f24228lCixm = str3;
        }
        this.f24238ZsNJMlCixm = null;
        this.f24232EcrQTnpuWeU = i;
        this.f24243Cixm = 1;
        this.f24235XoBRSAaYbLdHgw = null;
        this.f24237eUzyhK = versionInfoParcel;
        this.f24240OXoBRSAa = str;
        this.f24245YbLdHgw = zzlVar;
        this.f24229xb13f1487 = str5;
        this.f24248VOXoBRSAaYb = null;
        this.f24242sNJMlCixm = str4;
        this.f24231zyhKq = zzddeVar;
        this.f24241YbLdHgwGPDjtfZsN = null;
        this.f24249Cixm = zzbyuVar;
        this.f24239x6428a58a = false;
        this.f24247ixm = f24227Cixm.getAndIncrement();
    }

    public AdOverlayInfoParcel(com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzad zzadVar, zzcku zzckuVar, boolean z, int i, VersionInfoParcel versionInfoParcel, zzdky zzdkyVar, zzbyu zzbyuVar) {
        this.f24251hKqkFVOX = null;
        this.f24244EcrQTnpuWeUz = zzaVar;
        this.f24233VOXoBRSAa = zzrVar;
        this.f24234RSAaY = zzckuVar;
        this.f24230OXoBRS = null;
        this.f24246LdHgwGPDjtfZsNJM = null;
        this.f24250jtfZsNJMlC = null;
        this.f24236zyhKqkFVO = z;
        this.f24228lCixm = null;
        this.f24238ZsNJMlCixm = zzadVar;
        this.f24232EcrQTnpuWeU = i;
        this.f24243Cixm = 2;
        this.f24235XoBRSAaYbLdHgw = null;
        this.f24237eUzyhK = versionInfoParcel;
        this.f24240OXoBRSAa = null;
        this.f24245YbLdHgw = null;
        this.f24229xb13f1487 = null;
        this.f24248VOXoBRSAaYb = null;
        this.f24242sNJMlCixm = null;
        this.f24231zyhKq = null;
        this.f24241YbLdHgwGPDjtfZsN = zzdkyVar;
        this.f24249Cixm = zzbyuVar;
        this.f24239x6428a58a = false;
        this.f24247ixm = f24227Cixm.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzc zzcVar, IBinder iBinder, IBinder iBinder2, IBinder iBinder3, IBinder iBinder4, String str, boolean z, String str2, IBinder iBinder5, int i, int i2, String str3, VersionInfoParcel versionInfoParcel, String str4, com.google.android.gms.ads.internal.zzl zzlVar, IBinder iBinder6, String str5, String str6, String str7, IBinder iBinder7, IBinder iBinder8, IBinder iBinder9, boolean z2, long j) {
        this.f24251hKqkFVOX = zzcVar;
        this.f24250jtfZsNJMlC = str;
        this.f24236zyhKqkFVO = z;
        this.f24228lCixm = str2;
        this.f24232EcrQTnpuWeU = i;
        this.f24243Cixm = i2;
        this.f24235XoBRSAaYbLdHgw = str3;
        this.f24237eUzyhK = versionInfoParcel;
        this.f24240OXoBRSAa = str4;
        this.f24245YbLdHgw = zzlVar;
        this.f24229xb13f1487 = str5;
        this.f24248VOXoBRSAaYb = str6;
        this.f24242sNJMlCixm = str7;
        this.f24239x6428a58a = z2;
        this.f24247ixm = j;
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29630FVOXoBRSAa)).booleanValue()) {
            zzp zzpVar = (zzp) f24226LdHgwGPDjtfZ.remove(Long.valueOf(j));
            if (zzpVar != null) {
                this.f24244EcrQTnpuWeUz = zzpVar.m26956zyhKqkFVOX();
                this.f24233VOXoBRSAa = zzpVar.m26950EcrQTnpuWeUzy();
                this.f24234RSAaY = zzpVar.m26954ixm();
                this.f24230OXoBRS = zzpVar.m26951RSAaYb();
                this.f24246LdHgwGPDjtfZsNJM = zzpVar.m26959oBRSAaY();
                this.f24231zyhKq = zzpVar.m26958qkFVOXoBRSAaY();
                this.f24241YbLdHgwGPDjtfZsN = zzpVar.m26955puWeUzyhK();
                this.f24249Cixm = zzpVar.m26953lCixm();
                this.f24238ZsNJMlCixm = zzpVar.m26957jtfZsNJMlC();
                zzpVar.m26952fZsNJMl().cancel(false);
                return;
            }
            throw new NullPointerException("AdOverlayObjects is null");
        }
        this.f24244EcrQTnpuWeUz = (com.google.android.gms.ads.internal.client.zza) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder));
        this.f24233VOXoBRSAa = (zzr) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder2));
        this.f24234RSAaY = (zzcku) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder3));
        this.f24230OXoBRS = (zzbog) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder6));
        this.f24246LdHgwGPDjtfZsNJM = (zzboi) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder4));
        this.f24238ZsNJMlCixm = (zzad) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder5));
        this.f24231zyhKq = (zzdde) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder7));
        this.f24241YbLdHgwGPDjtfZsN = (zzdky) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder8));
        this.f24249Cixm = (zzbyu) ObjectWrapper.m28859DjtfZsNJ(IObjectWrapper.Stub.m28857AaYbLdH(iBinder9));
    }

    public AdOverlayInfoParcel(zzc zzcVar, com.google.android.gms.ads.internal.client.zza zzaVar, zzr zzrVar, zzad zzadVar, VersionInfoParcel versionInfoParcel, zzcku zzckuVar, zzdky zzdkyVar, String str) {
        this.f24251hKqkFVOX = zzcVar;
        this.f24244EcrQTnpuWeUz = zzaVar;
        this.f24233VOXoBRSAa = zzrVar;
        this.f24234RSAaY = zzckuVar;
        this.f24230OXoBRS = null;
        this.f24246LdHgwGPDjtfZsNJM = null;
        this.f24250jtfZsNJMlC = null;
        this.f24236zyhKqkFVO = false;
        this.f24228lCixm = null;
        this.f24238ZsNJMlCixm = zzadVar;
        this.f24232EcrQTnpuWeU = -1;
        this.f24243Cixm = 4;
        this.f24235XoBRSAaYbLdHgw = null;
        this.f24237eUzyhK = versionInfoParcel;
        this.f24240OXoBRSAa = null;
        this.f24245YbLdHgw = null;
        this.f24229xb13f1487 = str;
        this.f24248VOXoBRSAaYb = null;
        this.f24242sNJMlCixm = null;
        this.f24231zyhKq = null;
        this.f24241YbLdHgwGPDjtfZsN = zzdkyVar;
        this.f24249Cixm = null;
        this.f24239x6428a58a = false;
        this.f24247ixm = f24227Cixm.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzr zzrVar, zzcku zzckuVar, int i, VersionInfoParcel versionInfoParcel) {
        this.f24233VOXoBRSAa = zzrVar;
        this.f24234RSAaY = zzckuVar;
        this.f24232EcrQTnpuWeU = 1;
        this.f24237eUzyhK = versionInfoParcel;
        this.f24251hKqkFVOX = null;
        this.f24244EcrQTnpuWeUz = null;
        this.f24230OXoBRS = null;
        this.f24246LdHgwGPDjtfZsNJM = null;
        this.f24250jtfZsNJMlC = null;
        this.f24236zyhKqkFVO = false;
        this.f24228lCixm = null;
        this.f24238ZsNJMlCixm = null;
        this.f24243Cixm = 1;
        this.f24235XoBRSAaYbLdHgw = null;
        this.f24240OXoBRSAa = null;
        this.f24245YbLdHgw = null;
        this.f24229xb13f1487 = null;
        this.f24248VOXoBRSAaYb = null;
        this.f24242sNJMlCixm = null;
        this.f24231zyhKq = null;
        this.f24241YbLdHgwGPDjtfZsN = null;
        this.f24249Cixm = null;
        this.f24239x6428a58a = false;
        this.f24247ixm = f24227Cixm.getAndIncrement();
    }

    public AdOverlayInfoParcel(zzcku zzckuVar, VersionInfoParcel versionInfoParcel, String str, String str2, int i, zzbyu zzbyuVar) {
        this.f24251hKqkFVOX = null;
        this.f24244EcrQTnpuWeUz = null;
        this.f24233VOXoBRSAa = null;
        this.f24234RSAaY = zzckuVar;
        this.f24230OXoBRS = null;
        this.f24246LdHgwGPDjtfZsNJM = null;
        this.f24250jtfZsNJMlC = null;
        this.f24236zyhKqkFVO = false;
        this.f24228lCixm = null;
        this.f24238ZsNJMlCixm = null;
        this.f24232EcrQTnpuWeU = 14;
        this.f24243Cixm = 5;
        this.f24235XoBRSAaYbLdHgw = null;
        this.f24237eUzyhK = versionInfoParcel;
        this.f24240OXoBRSAa = null;
        this.f24245YbLdHgw = null;
        this.f24229xb13f1487 = str;
        this.f24248VOXoBRSAaYb = str2;
        this.f24242sNJMlCixm = null;
        this.f24231zyhKq = null;
        this.f24241YbLdHgwGPDjtfZsN = null;
        this.f24249Cixm = zzbyuVar;
        this.f24239x6428a58a = false;
        this.f24247ixm = f24227Cixm.getAndIncrement();
    }
}
