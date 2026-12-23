package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import java.util.Collections;

/* JADX INFO: loaded from: classes2.dex */
public final class zzesg extends com.google.android.gms.ads.internal.client.zzbt implements zzdfn {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzdzl f38203lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final String f38204VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzetc f38205RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final VersionInfoParcel f38206zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public zzcvl f38207ZsNJMlCixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzfgs f38208EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zzr f38209LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzfkx f38210jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Context f38211hKqkFVOX;

    public zzesg(Context context, com.google.android.gms.ads.internal.client.zzr zzrVar, String str, zzfgs zzfgsVar, zzetc zzetcVar, VersionInfoParcel versionInfoParcel, zzdzl zzdzlVar) {
        this.f38211hKqkFVOX = context;
        this.f38208EcrQTnpuWeUz = zzfgsVar;
        this.f38209LdHgwGPDjtfZsNJM = zzrVar;
        this.f38204VOXoBRSAa = str;
        this.f38205RSAaY = zzetcVar;
        this.f38210jtfZsNJMlC = zzfgsVar.m35506qkFVOXoBRSAaY();
        this.f38206zyhKqkFVO = versionInfoParcel;
        this.f38203lCixm = zzdzlVar;
        zzfgsVar.m35496lCixm(this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX INFO: renamed from: ᣯEᅨc㧙r㶴î㨺Qẖø㵦TᑈnᥚÌ㳔pぅuᠪWさõᛝe㭴UῂÈ㗐ÉᕝÚ〺zᣵûㄨy, reason: contains not printable characters */
    private final boolean m35129EcrQTnpuWeUzy() {
        boolean z;
        if (((Boolean) zzbko.f30540jtfZsNJMlC.m31482oBRSAaY()).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29712XoBRSAaYbLdH)).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return this.f38206zyhKqkFVO.f24336VOXoBRSAa < ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29855fZsNJMlCixm)).intValue() || !z;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003f, B:15:0x0043, B:12:0x003a), top: B:22:0x0001 }] */
    @Override // com.google.android.gms.ads.internal.client.zzbu
    public final synchronized void zzc() {
        try {
            if (((Boolean) zzbko.f30542oBRSAaY.m31482oBRSAaY()).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30066YbLdHgwGPDjtfZ)).booleanValue()) {
                    if (this.f38206zyhKqkFVO.f24336VOXoBRSAa < ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29982RSAaYbLdHg)).intValue()) {
                        Preconditions.m28490jtfZsNJMlC("destroy must be called on the main UI thread.");
                    }
                } else {
                    Preconditions.m28490jtfZsNJMlC("destroy must be called on the main UI thread.");
                }
            } else {
                Preconditions.m28490jtfZsNJMlC("destroy must be called on the main UI thread.");
            }
            zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
            if (zzcvlVar != null) {
                zzcvlVar.mo33285zyhKqkFVOX();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final IObjectWrapper mo26605EcrQTnpuWeUzy() {
        if (m35129EcrQTnpuWeUzy()) {
            Preconditions.m28490jtfZsNJMlC("getAdFrame must be called on the main UI thread.");
        }
        return ObjectWrapper.m28858xa7fb02d5(this.f38208EcrQTnpuWeUz.m35493RSAaYb());
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N */
    public final void mo26606GPDjtfZsN(com.google.android.gms.ads.internal.client.zzm zzmVar, com.google.android.gms.ads.internal.client.zzbk zzbkVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð */
    public final void mo26607GPDjtfZsNJ(com.google.android.gms.ads.internal.client.zzcl zzclVar) {
        if (m35129EcrQTnpuWeUzy()) {
            Preconditions.m28490jtfZsNJMlC("setAppEventListener must be called on the main UI thread.");
        }
        this.f38205RSAaY.m35194hKqkFVOX(zzclVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ቼkᒭFㅶV㟄çᯒO㫠Õ㕷Ø㰯XᆌÞⲶö㜞Ò㣔äℕo㧵Bᥲí㖇ü㓵ÎႼÔ㟪ýឈRᣟSጠAᵙÑヶa㨫ê㧈ã㞅æ㦸Y㮳Ðထb㵏ÓⶲL */
    public final synchronized void mo26608kFVOXoBRSAaYbL(com.google.android.gms.ads.internal.client.zzfw zzfwVar) {
        try {
            if (m35129EcrQTnpuWeUzy()) {
                Preconditions.m28490jtfZsNJMlC("setVideoOptions must be called on the main UI thread.");
            }
            this.f38210jtfZsNJMlC.m35638OXoBRSAa(zzfwVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ዿâⰇÛὮfᐪÁ㡫àᐷZ㛤è㼃ÙⅦs㨤NᶴJ㖿ÀἱðὟM㪸éⅱúⱪlクþ㯯ù */
    public final synchronized void mo26609fZsNJMl(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        Preconditions.m28490jtfZsNJMlC("setAdSize must be called on the main UI thread.");
        this.f38210jtfZsNJMlC.m35617lCixm(zzrVar);
        this.f38209LdHgwGPDjtfZsNJM = zzrVar;
        zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
        if (zzcvlVar != null) {
            zzcvlVar.mo33295DjtfZs(this.f38208EcrQTnpuWeUz.m35493RSAaYb(), zzrVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003f, B:15:0x0043, B:12:0x003a), top: B:22:0x0001 }] */
    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final synchronized void mo26610RSAaYb() {
        try {
            if (((Boolean) zzbko.f30541qkFVOXoBRSAaY.m31482oBRSAaY()).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29992kFVOXoBRSAaY)).booleanValue()) {
                    if (this.f38206zyhKqkFVO.f24336VOXoBRSAa < ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29982RSAaYbLdHg)).intValue()) {
                        Preconditions.m28490jtfZsNJMlC("pause must be called on the main UI thread.");
                    }
                } else {
                    Preconditions.m28490jtfZsNJMlC("pause must be called on the main UI thread.");
                }
            } else {
                Preconditions.m28490jtfZsNJMlC("pause must be called on the main UI thread.");
            }
            zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
            if (zzcvlVar != null) {
                zzcvlVar.m33414ixm().m33616GPDjtfZsNJ(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᏽï㒌ÝዳhᐬôᆦK㶌Ï㞚ÂᢼqᏧÍ㴋k㤔F㺤V㤍ç */
    public final void mo26630hKqkFV(com.google.android.gms.ads.internal.client.zzx zzxVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final Bundle mo26631fZsNJMl() {
        Preconditions.m28490jtfZsNJMlC("getAdMetadata must be called on the main UI thread.");
        return new Bundle();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᓉQᗚøᕛTᴠn㟎Ì㬚p㔿uᇒWᏑõឰeᨧUᨀÈ㑹ÉᤙÚᓽzᘪûხyᧇÅ㯠ÃᢰÄ㖑ïちÝአh㣫ôᮯK㟴ÏሆÂかq */
    public final void mo26611QTnpuWeUzyhKq(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        if (m35129EcrQTnpuWeUzy()) {
            Preconditions.m28490jtfZsNJMlC("setPaidEventListener must be called on the main UI thread.");
        }
        try {
            if (!zzdqVar.mo26706RSAaYb()) {
                this.f38203lCixm.m34436EcrQTnpuWeUzy();
            }
        } catch (RemoteException e) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27051EcrQTnpuWeUzy("Error in making CSI ping for reporting paid event callback", e);
        }
        this.f38205RSAaY.m35187lCixm(zzdqVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ */
    public final synchronized long mo26612xb13f1487() {
        zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
        if (zzcvlVar == null || zzcvlVar.m33418oBRSAaY() == null) {
            return this.f38210jtfZsNJMlC.m35648YbLdHgwG();
        }
        return zzcvlVar.m33418oBRSAaY().m33539zyhKqkFVOX();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ */
    public final void mo26613LdHgwGPDj(boolean z) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo26632lCixm() {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᙴGᙅPᯞD㟹jᬯÇᬚt㰰âᘙÛწfᅚÁᨁàⱈZ㪿èᎇÙ㡳sᘞN〇JひÀᣉðᗮMᬣéᑽúᅡl㿣þḚùⅵòᐰÿ㭑C */
    public final void mo26633GPDjtfZsNJMlC(String str) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public final com.google.android.gms.ads.internal.client.zzcl mo26614VOXoBRSAa() {
        return this.f38205RSAaY.m35189lCixm();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh */
    public final synchronized boolean mo26615puWeUzyh(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        m35131XoBRSAaYbLdHgw(this.f38209LdHgwGPDjtfZsNJM);
        return m35132QTnpuWeUzyhK(zzmVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
    public final synchronized boolean mo26634XoBRSAaYbLdHgw() {
        return this.f38208EcrQTnpuWeUz.mo35214EcrQTnpuWeUzy();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public final com.google.android.gms.ads.internal.client.zzbh mo26616zyhKqkFVO() {
        return this.f38205RSAaY.m35193qkFVOXoBRSAaY();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final synchronized String mo26635lCixm() {
        zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
        if (zzcvlVar == null || zzcvlVar.m33410RSAaYb() == null) {
            return null;
        }
        return zzcvlVar.m33410RSAaYb().mo26711ixm();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᯓÿ㧱C㪰µᆏñ㐼å㒎i㸉xቓmᾥË㣃ë㝨Ⴄ㮼Ⱒ㛯ጥⲃ㸏ⱖᵳḰጓᒯ㲂ᇍ */
    public final synchronized void mo26617Cixm(long j) {
        this.f38210jtfZsNJMlC.m35615vIEcrQTnpuWeU(j);
        zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
        if (zzcvlVar == null || zzcvlVar.m33418oBRSAaY() == null) {
            return;
        }
        zzcvlVar.m33418oBRSAaY().m33538EcrQTnpuWeUzy(j);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë */
    public final synchronized void mo26636Cixm(zzbjl zzbjlVar) {
        Preconditions.m28490jtfZsNJMlC("setOnCustomRenderedAdLoadedListener must be called on the main UI thread.");
        this.f38208EcrQTnpuWeUz.m35509oBRSAaY(zzbjlVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final synchronized String mo26618DjtfZsNJMl() {
        return this.f38204VOXoBRSAa;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m */
    public final void mo26637sNJMlCixm(com.google.android.gms.ads.internal.client.zzby zzbyVar) {
        Preconditions.m28490jtfZsNJMlC("setAdMetadataListener must be called on the main UI thread.");
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final synchronized String mo26638RSAaYbLdHgwGP() {
        zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
        if (zzcvlVar == null || zzcvlVar.m33410RSAaYb() == null) {
            return null;
        }
        return zzcvlVar.m33410RSAaYb().mo26711ixm();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final synchronized void mo26639qkFVOXoB() {
        Preconditions.m28490jtfZsNJMlC("recordManualImpression must be called on the main UI thread.");
        zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
        if (zzcvlVar != null) {
            zzcvlVar.mo33297DjtfZsNJMl();
        }
    }

    /* JADX INFO: renamed from: ⅹÔ㟕ýᛑRᾷSᛰA㵨Ñ㖃aᘯê㤩ãᇛæᜂY㵄Ð, reason: contains not printable characters */
    public final /* synthetic */ void m35130RSAaY(zzcvl zzcvlVar) {
        this.f38207ZsNJMlCixm = zzcvlVar;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: Ⰼzᓞû㰇yᏨÅᶱÃ㛃Ä㕈ï㠥Ý㕣h㿙ôᎯKᒺÏᣪÂ㿬qᓝÍᅞkᣈFἒVၓç㩶O㓋ÕᨼØ㪛XṋÞ㔛ö㧎ÒᨭäᏭo㛊Bᓫíቂü㤕ÎፃÔᄬý */
    public final void mo26619x7a870a43(com.google.android.gms.ads.internal.client.zzbh zzbhVar) {
        if (m35129EcrQTnpuWeUzy()) {
            Preconditions.m28490jtfZsNJMlC("setAdListener must be called on the main UI thread.");
        }
        this.f38205RSAaY.m35192YbLdHgwGPDjtfZsN(zzbhVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ⲞÒⴌäⱘo㯎B㮟í㠊ü㠢ÎㅻÔ㟡ýᎾRᮃS㡙A㚷Ñ㟉aᦍêㆢãṬæ㯈YጤÐㄌb㾔ÓᄣL㽦d㲮H㙹ì */
    public final void mo26620oBRSAaYbLdH(com.google.android.gms.ads.internal.client.zzcs zzcsVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: ㆆS㩙AᑃÑ㞴a㐂êⳋãᲑæ㴤Y㐻Ð㪂bㅠÓᄮLぼdⱅHᛏìጷgảwႎá㧺GⲧPᔞD㦈j㗘Ç㚦tᏊâ㬄Ûừf㦃ÁᠱàᾑZ */
    public final void mo26640SAaYbLdHgwGPDjtfZ(String str) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㒜ñᕉå㷇i㤳xㄪmⴆË㪣ëᄐ㒨Ṏ㳊㺍㸐㫎㷆㵱ឤ㿊㑠Ⰳᓣ */
    public final synchronized void mo26641ixm(com.google.android.gms.ads.internal.client.zzcp zzcpVar) {
        Preconditions.m28490jtfZsNJMlC("setCorrelationIdProvider must be called on the main UI thread");
        this.f38210jtfZsNJMlC.m35653LdHgwGPDjtfZsNJM(zzcpVar);
    }

    /* JADX INFO: renamed from: 㒿Ø㻟X㱣Þ㼛ö㐗Òዏä㓥oᢲBᄔí㚳ü㧑Î㪯Ôᓁý㥮RᇚS㙾AⵔÑᖤa㙬êᕪã㤦æᑝYᯘÐቍbⰝÓᆭLスdᒘHῧìℏgㄠwⳂá, reason: contains not printable characters */
    public final synchronized void m35131XoBRSAaYbLdHgw(com.google.android.gms.ads.internal.client.zzr zzrVar) {
        zzfkx zzfkxVar = this.f38210jtfZsNJMlC;
        zzfkxVar.m35617lCixm(zzrVar);
        zzfkxVar.m35626EcrQTnpuWeU(this.f38209LdHgwGPDjtfZsNJM.f24199OXoBRSAa);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㓆îጘQⰡøဒTᑕnቷÌᱪpᚣu㟮W㼣õᄎeፙU㼸ÈᴝÉⱴÚᒽzㄲû㷁y㺳ÅⱛÃᰢÄぷï */
    public final void mo26642QTnpuWeUzy(com.google.android.gms.ads.internal.client.zzee zzeeVar) {
    }

    @Override // com.google.android.gms.internal.ads.zzdfn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final synchronized void mo33650zyhKqkFVOX() {
        try {
            if (!this.f38208EcrQTnpuWeUz.m35502puWeUzyhK()) {
                this.f38208EcrQTnpuWeUz.m35494fZsNJMl();
                return;
            }
            zzfkx zzfkxVar = this.f38210jtfZsNJMlC;
            com.google.android.gms.ads.internal.client.zzr zzrVarM35644Cixm = zzfkxVar.m35644Cixm();
            if (this.f38207ZsNJMlCixm != null && zzfkxVar.m35618RSAaYb()) {
                zzrVarM35644Cixm = zzfle.m35729zyhKqkFVOX(this.f38211hKqkFVOX, Collections.singletonList(this.f38207ZsNJMlCixm.mo33296EcrQTnpuWeU()));
            }
            m35131XoBRSAaYbLdHgw(zzrVarM35644Cixm);
            zzfkxVar.m35634ZsNJMlCixm(true);
            try {
                m35132QTnpuWeUzyhK(zzfkxVar.m35631zyhKqkFVO());
            } catch (RemoteException unused) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to refresh the banner ad.");
            }
            this.f38210jtfZsNJMlC.m35634ZsNJMlCixm(false);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㔦UᔙÈ㙂ÉᚕÚọzⅩûᘢyẐÅ㞹Ã㸊Ä㳎ïፁÝ㶸hḒôሏK㩮ÏᣖÂ㥖qⱺÍ㵎k㫑FჰV㳲çᣓOቊÕ㓁Ø㫓XᖦÞᕎö㢉Ò㥥ä㻸o */
    public final void mo26621UzyhKqkFVOXo(IObjectWrapper iObjectWrapper) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public final synchronized boolean mo26643LdHgwGPDjtfZsNJM() {
        zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
        return zzcvlVar != null && zzcvlVar.m33412lCixm();
    }

    /* JADX INFO: renamed from: 㝳îᐴQỀøὰTᙠnᱱÌኡp㗄uጒWⶽõግeጝUጧÈ㚜ÉⴞÚᰞzᛱû㼨yምÅ㦤ÃᑉÄ㑅ï㦜Ý㓜h〆ô㝲K㫕ÏぬÂ, reason: contains not printable characters */
    public final synchronized boolean m35132QTnpuWeUzyhK(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        try {
            if (m35129EcrQTnpuWeUzy()) {
                Preconditions.m28490jtfZsNJMlC("loadAd must be called on the main UI thread.");
            }
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            Context context = this.f38211hKqkFVOX;
            if (!com.google.android.gms.ads.internal.util.zzs.m27301YbLdHgwGPDjtfZsN(context) || zzmVar.f24162sNJMlCixm != null) {
                zzflv.m35757EcrQTnpuWeUzy(context, zzmVar.f24171jtfZsNJMlC);
                return this.f38208EcrQTnpuWeUz.mo35215zyhKqkFVOX(zzmVar, this.f38204VOXoBRSAa, null, new zzesf(this));
            }
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27055ixm("Failed to load the ad because app ID is missing.");
            zzetc zzetcVar = this.f38205RSAaY;
            if (zzetcVar != null) {
                zzetcVar.mo33219EcrQTnpuWeU(zzfma.m35795RSAaYb(4, null, null));
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㞩Cᒇµↆñ㓝åᢃiᕞxᘧm㔯Ëᝑëᗜᡣㄆ㔾ᦆᢡᾤᗖぞそ㞐ḫ */
    public final synchronized void mo26622Cixm(boolean z) {
        try {
            if (m35129EcrQTnpuWeUzy()) {
                Preconditions.m28490jtfZsNJMlC("setManualImpressionsEnabled must be called from the main thread.");
            }
            this.f38210jtfZsNJMlC.m35623OXoBRS(z);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final synchronized com.google.android.gms.ads.internal.client.zzr mo26623zyhKq() {
        Preconditions.m28490jtfZsNJMlC("getAdSize must be called on the main UI thread.");
        zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
        if (zzcvlVar != null) {
            return zzfle.m35729zyhKqkFVOX(this.f38211hKqkFVOX, Collections.singletonList(zzcvlVar.mo33298RSAaYbLdHgwGP()));
        }
        return this.f38210jtfZsNJMlC.m35644Cixm();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㤭æტY㯳Ðፅb㯸Ó㻝LဖdᲪH㓐ì㕆gⵑwᛩáⲣGᔶPヒD㜇j㠏Çᱵtῦâ */
    public final void mo26624YbLdHgwGPDjt(com.google.android.gms.ads.internal.client.zzbe zzbeVar) {
        if (m35129EcrQTnpuWeUzy()) {
            Preconditions.m28490jtfZsNJMlC("setAdListener must be called on the main UI thread.");
        }
        this.f38208EcrQTnpuWeUz.m35505jtfZsNJMlC(zzbeVar);
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㦓ò㺆ÿ㧠Cლµ㣺ñᖍåᆵiⱃx㐦mᨒËᘫë㼥ℓ㷱ᜊᖯ㕕㮲㛍㵞ⳗ */
    public final void mo26644Cixm(zzbzk zzbzkVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo26645qkFVOXoBRSAaY() {
        return false;
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final synchronized com.google.android.gms.ads.internal.client.zzdx mo26625zyhKqkFVOX() {
        zzcvl zzcvlVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29930aYbLdHgw)).booleanValue() && (zzcvlVar = this.f38207ZsNJMlCixm) != null) {
            return zzcvlVar.m33410RSAaYb();
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003a A[Catch: all -> 0x0038, TryCatch #0 {all -> 0x0038, blocks: (B:3:0x0001, B:5:0x000f, B:7:0x0021, B:13:0x003f, B:15:0x0043, B:12:0x003a), top: B:22:0x0001 }] */
    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final synchronized void mo26626oBRSAaY() {
        try {
            if (((Boolean) zzbko.f30537puWeUzyhK.m31482oBRSAaY()).booleanValue()) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29825bLdHgwGPDjtfZsNJMl)).booleanValue()) {
                    if (this.f38206zyhKqkFVO.f24336VOXoBRSAa < ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29982RSAaYbLdHg)).intValue()) {
                        Preconditions.m28490jtfZsNJMlC("resume must be called on the main UI thread.");
                    }
                } else {
                    Preconditions.m28490jtfZsNJMlC("resume must be called on the main UI thread.");
                }
            } else {
                Preconditions.m28490jtfZsNJMlC("resume must be called on the main UI thread.");
            }
            zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
            if (zzcvlVar != null) {
                zzcvlVar.m33414ixm().m33618hKqkFVOX(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㲷ùῳòῠÿᆈCⷜµ㩕ñᝐåṏiឦx㿁m㲖Ë㕖ëᦊ〩㱵 */
    public final void mo26646Cixm(zzbzn zzbznVar, String str) {
    }

    @Override // com.google.android.gms.internal.ads.zzdfn
    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
    public final synchronized void mo33651Cixm() {
        zzfgs zzfgsVar = this.f38208EcrQTnpuWeUz;
        if (zzfgsVar.m35502puWeUzyhK()) {
            zzfgsVar.m35501ixm();
        } else {
            zzfgsVar.m35503YbLdHgwGPDjtfZsN();
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public final synchronized com.google.android.gms.ads.internal.client.zzea mo26627jtfZsNJMlC() {
        Preconditions.m28490jtfZsNJMlC("getVideoController must be called from the main thread.");
        zzcvl zzcvlVar = this.f38207ZsNJMlCixm;
        if (zzcvlVar == null) {
            return null;
        }
        return zzcvlVar.mo33300zyhKq();
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㶔x㓆mጘËⰡëဒᑕቷᱪᚣ㟮㼣ᄎፙ㼸ᴝⱴᒽㄲ㷁㺳ⱛᰢぷᶽᢦ */
    public final void mo26628xm(zzbgm zzbgmVar) {
    }

    @Override // com.google.android.gms.ads.internal.client.zzbu
    /* JADX INFO: renamed from: 㼔wጏá㼴G㕐P㖯D㧢jⳏÇ㛶t㴫â㠹ÛㄺfᠢÁ㵰àペZቾè */
    public final void mo26647wGPDjtfZ(zzcbv zzcbvVar) {
    }

    /* JADX INFO: renamed from: 㿭g㒺wᇨá㟛GჭP㧪DᣴjᤔÇウt㴳â㲶ÛᨩfᎥÁᰜà㐁Zᖝè㓓Ù㸱sይNẤJḾÀㆮð㦴Mṗéᩀúᔩlⵢþ, reason: contains not printable characters */
    public final /* synthetic */ zzcvl m35133gwGPDjtfZsNJMl() {
        return this.f38207ZsNJMlCixm;
    }
}
