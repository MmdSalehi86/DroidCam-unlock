package com.google.android.gms.internal.ads;

import android.util.Base64;
import com.google.android.gms.common.util.Clock;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public final class zzdbs implements com.google.android.gms.ads.internal.overlay.zzr {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzfkf f35358VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Clock f35359RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzfkq f35362EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzdzl f35363LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final ScheduledExecutorService f35364jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f35365hKqkFVOX = new Object();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzfrc f35360zyhKqkFVO = zzfrd.m36099SAaYbLdH();

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f35357lCixm = false;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f35361ZsNJMlCixm = false;

    public zzdbs(zzfkq zzfkqVar, zzfkf zzfkfVar, Clock clock, zzdzl zzdzlVar, ScheduledExecutorService scheduledExecutorService) {
        this.f35362EcrQTnpuWeUz = zzfkqVar;
        this.f35358VOXoBRSAa = zzfkfVar;
        this.f35359RSAaY = clock;
        this.f35363LdHgwGPDjtfZsNJM = zzdzlVar;
        this.f35364jtfZsNJMlC = scheduledExecutorService;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    private final void m33542RSAaYb(int i) {
        synchronized (this.f35365hKqkFVOX) {
            try {
                if (!this.f35361ZsNJMlCixm && this.f35357lCixm) {
                    zzfrc zzfrcVar = this.f35360zyhKqkFVO;
                    zzfpu zzfpuVarM35918SAaYbLdH = zzfpv.m35918SAaYbLdH();
                    zzfpuVarM35918SAaYbLdH.m35915XoBRSAaYbLdHgw(i);
                    zzfpuVarM35918SAaYbLdH.m35916Cixm(this.f35359RSAaY.mo28736zyhKqkFVOX());
                    zzfrcVar.m36097Cixm((zzfpv) zzfpuVarM35918SAaYbLdH.m39587LdHgwGPDjtfZsNJM());
                    if (i == 10) {
                        m33543ixm();
                        this.f35361ZsNJMlCixm = true;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    private final void m33543ixm() {
        synchronized (this.f35365hKqkFVOX) {
            try {
                zzdzl zzdzlVar = this.f35363LdHgwGPDjtfZsNJM;
                String str = this.f35362EcrQTnpuWeUz.f39408EcrQTnpuWeUzy.f39404EcrQTnpuWeUzy.f39375EcrQTnpuWeUzy;
                String strEncodeToString = Base64.encodeToString(((zzfrd) this.f35360zyhKqkFVO.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl(), 1);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30252EcrQTnpuWeUzyhK)).booleanValue()) {
                    zzdzk zzdzkVarM34439zyhKqkFVOX = zzdzlVar.m34439zyhKqkFVOX();
                    zzdzkVarM34439zyhKqkFVOX.m34430ixm("action", "pclma");
                    zzdzkVarM34439zyhKqkFVOX.m34430ixm("pclmd", strEncodeToString);
                    zzdzkVarM34439zyhKqkFVOX.m34430ixm("gqi", str);
                    zzdzkVarM34439zyhKqkFVOX.m34433jtfZsNJMlC();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m33544EcrQTnpuWeUzy() {
        synchronized (this.f35365hKqkFVOX) {
            try {
                if (this.f35361ZsNJMlCixm) {
                    return;
                }
                this.f35361ZsNJMlCixm = true;
                m33543ixm();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê */
    public final void mo26960VOXoBRSAa() {
        m33542RSAaYb(10);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᏂmⶀËㆭëガ㪎㢬ᚳⶮ㶻ᙨ㮁㖒 */
    public final void mo26961m() {
        m33542RSAaYb(5);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᕯZⵎè㓦ÙႭs㴘N㲏J㵗ÀᘇðኌMᚮéဓúᆎlሴþ㩢ùᕏò */
    public final void mo26962ZsNJMl() {
        m33542RSAaYb(8);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᘩù㶤òḛÿኴCᬱµጰñ㚗åᮺiㄭx㷞mᜡË㷋ë㹲ᆕᛸ㹛㾓㗕ᦸቫ㖪㗽 */
    public final void mo26963Cixm() {
        m33542RSAaYb(6);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᠪæさYᛝÐ㭴bῂÓ㗐Lᕝd〺Hᣵìㄨg㡄w㼞á㡟G㹈P㥤DァjᅛÇ㵉tᒝâᵩÛ㺫fᢸÁ㗏àᗩZ㺪èᄈÙ */
    public final void mo26964YbLdHgwGPDjtfZ() {
        m33542RSAaYb(7);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᵱÉ㿢Úᶲz㳆û㾕y㝭ÅᠯÃክÄặïဤÝᑋhᓹôềK㢼ÏㅗÂⶠqṉÍ㖘kびFἵV */
    public final void mo26965zyhKqkFV() {
        m33542RSAaYb(3);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m33545zyhKqkFVOX() {
        synchronized (this.f35365hKqkFVOX) {
            int i = this.f35358VOXoBRSAa.f39308fZsNJMlCix;
            if (i > 0 && !this.f35357lCixm) {
                this.f35360zyhKqkFVO.m36096XoBRSAaYbLdHgw(this.f35359RSAaY.mo28736zyhKqkFVOX());
                this.f35357lCixm = true;
                this.f35364jtfZsNJMlC.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdbr
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f35356hKqkFVOX.m33544EcrQTnpuWeUzy();
                    }
                }, i, TimeUnit.MILLISECONDS);
            }
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: 㗧DヷjᮚÇ㚴tᎭâ㥟ÛῲfῢÁ㨖à㚙Z㮋è㫾Ù㛠s */
    public final void mo26966DjtfZs() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo26967jtfZsNJMlC() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð */
    public final void mo26968DjtfZsNJ() {
        m33542RSAaYb(4);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ */
    public final void mo26969XoB(int i) {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i */
    public final void mo26970ZsNJMlCi() {
        m33542RSAaYb(9);
    }
}
