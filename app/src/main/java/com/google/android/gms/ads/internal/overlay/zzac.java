package com.google.android.gms.ads.internal.overlay;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzbfk;
import com.google.android.gms.internal.ads.zzbiq;
import com.google.android.gms.internal.ads.zzbza;
import com.google.android.gms.internal.ads.zzdky;
import com.inmobi.ads.core.JI.hMPwF;

/* JADX INFO: loaded from: classes2.dex */
public final class zzac extends zzbza implements zzbfk {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Activity f24257EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean f24259jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final AdOverlayInfoParcel f24260hKqkFVOX;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f24254VOXoBRSAa = false;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public boolean f24255RSAaY = false;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f24258LdHgwGPDjtfZsNJM = false;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f24256zyhKqkFVO = false;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f24253lCixm = false;

    /* JADX WARN: Code duplicated, block: B:10:0x004c  */
    /* JADX WARN: Code duplicated, block: B:14:0x0064  */
    /* JADX WARN: Code duplicated, block: B:16:0x0078  */
    /* JADX WARN: Code duplicated, block: B:8:0x0048  */
    public zzac(Activity activity, AdOverlayInfoParcel adOverlayInfoParcel) {
        zzc zzcVar;
        boolean z = false;
        this.f24260hKqkFVOX = adOverlayInfoParcel;
        this.f24257EcrQTnpuWeUz = activity;
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29769m)).booleanValue()) {
            zzcVar = adOverlayInfoParcel.f24251hKqkFVOX;
            if (zzcVar != null) {
                if (Build.MANUFACTURER.matches((String) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29720YbLdHgwGPDjtfZ))) {
                    if (Build.MODEL.matches((String) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30041xf6a01a9e))) {
                        z = true;
                    }
                }
            }
        } else {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30023x1b24b20c)).booleanValue()) {
                zzcVar = adOverlayInfoParcel.f24251hKqkFVOX;
                if (zzcVar != null) {
                    if (Build.MANUFACTURER.matches((String) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29720YbLdHgwGPDjtfZ))) {
                        if (Build.MODEL.matches((String) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30041xf6a01a9e))) {
                            z = true;
                        }
                    }
                }
            } else {
                if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29958qkFVOXoB)).booleanValue()) {
                    zzcVar = adOverlayInfoParcel.f24251hKqkFVOX;
                    if (zzcVar != null && zzcVar.f24262EcrQTnpuWeU) {
                        if (Build.MANUFACTURER.matches((String) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29720YbLdHgwGPDjtfZ))) {
                            if (Build.MODEL.matches((String) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30041xf6a01a9e))) {
                                z = true;
                            }
                        }
                    }
                }
            }
        }
        this.f24259jtfZsNJMlC = z;
    }

    private final synchronized void zzc() {
        try {
            if (!this.f24255RSAaY) {
                zzr zzrVar = this.f24260hKqkFVOX.f24233VOXoBRSAa;
                if (zzrVar != null) {
                    zzrVar.mo26969XoB(4);
                }
                this.f24255RSAaY = true;
                if (this.f24259jtfZsNJMlC) {
                    if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29958qkFVOXoB)).booleanValue()) {
                        com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30986ixm(this);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m26909EcrQTnpuWeUzy() {
        if (this.f24256zyhKqkFVO) {
            this.f24257EcrQTnpuWeUz.finish();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ႽÿᝌCᰒµⳲñ㤗åヴiቇxᅗmငË㤢ë㭠ᗷዶတ㩭ᇹᓶ㫵㚝㦭㶵ỏ㛬ㆫ㸫ᰀᨾ㶩ᒮ, reason: contains not printable characters */
    public final void mo26910Cixm(int i, int i2, Intent intent) {
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo26911DjtfZs() {
        if (this.f24257EcrQTnpuWeUz.isFinishing()) {
            zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᅰiᕭxᅌmᣮËᦱë㮗ᜠ㱿㘈㺒㮖ᙕ㵷, reason: contains not printable characters */
    public final void mo26912ixm(Bundle bundle) {
        zzr zzrVar;
        if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29705)).booleanValue() && !this.f24258LdHgwGPDjtfZsNJM) {
            this.f24257EcrQTnpuWeUz.requestWindowFeature(1);
        }
        boolean z = false;
        if (bundle != null && bundle.getBoolean("com.google.android.gms.ads.internal.overlay.hasResumed", false)) {
            z = true;
        }
        AdOverlayInfoParcel adOverlayInfoParcel = this.f24260hKqkFVOX;
        if (adOverlayInfoParcel == null) {
            this.f24257EcrQTnpuWeUz.finish();
            return;
        }
        if (z) {
            this.f24257EcrQTnpuWeUz.finish();
            return;
        }
        if (bundle == null) {
            com.google.android.gms.ads.internal.client.zza zzaVar = adOverlayInfoParcel.f24244EcrQTnpuWeUz;
            if (zzaVar != null) {
                zzaVar.mo26339zyhKq();
            }
            zzdky zzdkyVar = adOverlayInfoParcel.f24241YbLdHgwGPDjtfZsN;
            if (zzdkyVar != null) {
                zzdkyVar.mo32737lCixm();
            }
            Activity activity = this.f24257EcrQTnpuWeUz;
            if (activity.getIntent() != null && activity.getIntent().getBooleanExtra("shouldCallOnOverlayOpened", true) && (zzrVar = adOverlayInfoParcel.f24233VOXoBRSAa) != null) {
                zzrVar.mo26967jtfZsNJMlC();
            }
        }
        if (this.f24259jtfZsNJMlC) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29958qkFVOXoB)).booleanValue()) {
                com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30984EcrQTnpuWeUzy(this);
            }
        }
        Activity activity2 = this.f24257EcrQTnpuWeUz;
        zzc zzcVar = adOverlayInfoParcel.f24251hKqkFVOX;
        zzad zzadVar = adOverlayInfoParcel.f24238ZsNJMlCixm;
        com.google.android.gms.ads.internal.zzt.m27419oBRSAaY();
        if (zza.m26904EcrQTnpuWeUzy(activity2, zzcVar, zzadVar, zzcVar.f24266ZsNJMlCixm, null, "")) {
            return;
        }
        activity2.finish();
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo26913RSAaYb() {
        zzr zzrVar = this.f24260hKqkFVOX.f24233VOXoBRSAa;
        if (zzrVar != null) {
            zzrVar.mo26964YbLdHgwGPDjtfZ();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo26914fZsNJMl() {
        if (this.f24254VOXoBRSAa) {
            com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("LauncherOverlay finishing activity");
            this.f24257EcrQTnpuWeUz.finish();
            return;
        }
        this.f24254VOXoBRSAa = true;
        this.f24256zyhKqkFVO = true;
        zzr zzrVar = this.f24260hKqkFVOX.f24233VOXoBRSAa;
        if (zzrVar != null) {
            zzrVar.mo26963Cixm();
        }
        if (this.f24259jtfZsNJMlC) {
            if (((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29769m)).booleanValue()) {
                com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.postDelayed(new Runnable() { // from class: com.google.android.gms.ads.internal.overlay.zzab
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f24252hKqkFVOX.m26909EcrQTnpuWeUzy();
                    }
                }, ((Integer) zzba.m26568ixm().m31377RSAaYb(zzbiq.f29679GPDjtfZsNJMlC)).intValue());
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo26915lCixm() {
        this.f24256zyhKqkFVO = false;
        zzr zzrVar = this.f24260hKqkFVOX.f24233VOXoBRSAa;
        if (zzrVar != null) {
            zzrVar.mo26962ZsNJMl();
        }
        if (this.f24257EcrQTnpuWeUz.isFinishing()) {
            zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbfk
    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final void mo26916AaYbLdH(boolean z) {
        if (!z) {
            this.f24253lCixm = true;
        } else if (this.f24253lCixm) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX("Foregrounded: finishing activity from LauncherOverlay");
            this.f24257EcrQTnpuWeUz.finish();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final void mo26917SAaYbLdH(IObjectWrapper iObjectWrapper) {
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void mo26918RSAaYbLdHgwGP() {
        this.f24258LdHgwGPDjtfZsNJM = true;
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void mo26920ixm() {
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo26921puWeUzyhK() {
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo26922YbLdHgwGPDjtfZsN() {
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo26923OXoBRSAaYbL() {
        if (this.f24257EcrQTnpuWeUz.isFinishing()) {
            zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean mo26924oBRSAaY() {
        return ((Boolean) zzba.m26568ixm().m31377RSAaYb(zzbiq.f30023x1b24b20c)).booleanValue() && this.f24259jtfZsNJMlC && this.f24256zyhKqkFVO;
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: 㼬B㣜íႦüទÎュÔ㵺ý㿸RㆀS㝢AⴱÑ㢹a㻙êᐏã㶖æ㳈Y㖐Ð㫜bῩÓᖿLᖔdᬪHℵìᚎgἭw㘣áⳍG㹣P㺩Dᓳj㥳Ç㺃tᶘâⱾÛㅴfώÁ, reason: contains not printable characters */
    public final void mo26925x6fab2f24(int i, String[] strArr, int[] iArr) {
    }

    @Override // com.google.android.gms.internal.ads.zzbzb
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void mo26919Cixm(Bundle bundle) {
        bundle.putBoolean(hMPwF.NsIdeDYKpBGypF, this.f24254VOXoBRSAa);
    }
}
