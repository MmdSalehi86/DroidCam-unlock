package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcug implements zzbeq, zzddm, com.google.android.gms.ads.internal.overlay.zzr, zzddl {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzbuu f34886RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzcuc f34889EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Executor f34890LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Clock f34891jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzcub f34892hKqkFVOX;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Set f34885VOXoBRSAa = new HashSet();

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final AtomicBoolean f34887zyhKqkFVO = new AtomicBoolean(false);

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzcuf f34883lCixm = new zzcuf();

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f34888ZsNJMlCixm = false;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public WeakReference f34884EcrQTnpuWeU = new WeakReference(this);

    public zzcug(zzbur zzburVar, zzcuc zzcucVar, Executor executor, zzcub zzcubVar, Clock clock) {
        this.f34892hKqkFVOX = zzcubVar;
        zzbuc zzbucVar = zzbuf.f30922zyhKqkFVOX;
        this.f34886RSAaY = zzburVar.m31765zyhKqkFVOX("google.afma.activeView.handleUpdate", zzbucVar, zzbucVar);
        this.f34889EcrQTnpuWeUz = zzcucVar;
        this.f34890LdHgwGPDjtfZsNJM = executor;
        this.f34891jtfZsNJMlC = clock;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    private final void m33254oBRSAaY() {
        Iterator it = this.f34885VOXoBRSAa.iterator();
        while (it.hasNext()) {
            this.f34892hKqkFVOX.m33247ixm((zzcku) it.next());
        }
        this.f34892hKqkFVOX.m33246RSAaYb();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final synchronized void m33255EcrQTnpuWeUzy() {
        m33254oBRSAaY();
        this.f34888ZsNJMlCixm = true;
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ጜV㼼çⳙOᘹÕᘦØめX㓱ÞᓟöᦛÒ㮾ä㱃o㽰BდíᗹüኗÎᏀÔ㛮ý㚪RᮅS㸳A㗂Ñ㱳aᢘê */
    public final void mo26960VOXoBRSAa() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᏂmⶀËㆭëガ㪎㢬ᚳⶮ㶻ᙨ㮁㖒 */
    public final void mo26961m() {
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m33256RSAaYb(Object obj) {
        this.f34884EcrQTnpuWeU = new WeakReference(obj);
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᕯZⵎè㓦ÙႭs㴘N㲏J㵗ÀᘇðኌMᚮéဓúᆎlሴþ㩢ùᕏò */
    public final synchronized void mo26962ZsNJMl() {
        this.f34883lCixm.f34877EcrQTnpuWeUzy = true;
        m33258zyhKqkFVOX();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᘩù㶤òḛÿኴCᬱµጰñ㚗åᮺiㄭx㷞mᜡË㷋ë㹲ᆕᛸ㹛㾓㗕ᦸቫ㖪㗽 */
    public final synchronized void mo26963Cixm() {
        this.f34883lCixm.f34877EcrQTnpuWeUzy = false;
        m33258zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzddm
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final synchronized void mo33181lCixm(Context context) {
        this.f34883lCixm.f34877EcrQTnpuWeUzy = false;
        m33258zyhKqkFVOX();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᠪæさYᛝÐ㭴bῂÓ㗐Lᕝd〺Hᣵìㄨg㡄w㼞á㡟G㹈P㥤DァjᅛÇ㵉tᒝâᵩÛ㺫fᢸÁ㗏àᗩZ㺪èᄈÙ */
    public final void mo26964YbLdHgwGPDjtfZ() {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: ᵱÉ㿢Úᶲz㳆û㾕y㝭ÅᠯÃክÄặïဤÝᑋhᓹôềK㢼ÏㅗÂⶠqṉÍ㖘kびFἵV */
    public final void mo26965zyhKqkFV() {
    }

    @Override // com.google.android.gms.internal.ads.zzddm
    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ */
    public final synchronized void mo33182Cixm(Context context) {
        this.f34883lCixm.f34877EcrQTnpuWeUzy = true;
        m33258zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final synchronized void m33257ixm(zzcku zzckuVar) {
        this.f34885VOXoBRSAa.add(zzckuVar);
        this.f34892hKqkFVOX.m33245EcrQTnpuWeUzy(zzckuVar);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final synchronized void m33258zyhKqkFVOX() {
        try {
            if (this.f34884EcrQTnpuWeU.get() == null) {
                m33255EcrQTnpuWeUzy();
                return;
            }
            if (this.f34888ZsNJMlCixm || !this.f34887zyhKqkFVO.get()) {
                return;
            }
            try {
                zzcuf zzcufVar = this.f34883lCixm;
                zzcufVar.f34878RSAaYb = this.f34891jtfZsNJMlC.mo28735EcrQTnpuWeUzy();
                final JSONObject jSONObjectM33252zyhKqkFVOX = this.f34889EcrQTnpuWeUz.mo31756EcrQTnpuWeUzy(zzcufVar);
                for (final zzcku zzckuVar : this.f34885VOXoBRSAa) {
                    this.f34890LdHgwGPDjtfZsNJM.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcue
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            JSONObject jSONObject = jSONObjectM33252zyhKqkFVOX;
                            String string = jSONObject.toString();
                            StringBuilder sb = new StringBuilder(string.length() + 31);
                            sb.append("Calling AFMA_updateActiveView(");
                            sb.append(string);
                            sb.append(")");
                            String string2 = sb.toString();
                            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27057zyhKqkFVOX(string2);
                            zzckuVar.mo31725ixm("AFMA_updateActiveView", jSONObject);
                        }
                    });
                }
                zzcfu.m32319EcrQTnpuWeUzy(this.f34886RSAaY.m31766EcrQTnpuWeUzy(jSONObjectM33252zyhKqkFVOX), "ActiveViewListener.callActiveViewJs");
            } catch (Exception e) {
                com.google.android.gms.ads.internal.util.zze.m27207DjtfZs("Failed to call ActiveViewJS", e);
            }
        } catch (Throwable th) {
            throw th;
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

    @Override // com.google.android.gms.internal.ads.zzddm
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final synchronized void mo33183qkFVOXoBRSAaY(Context context) {
        this.f34883lCixm.f34882oBRSAaY = "u";
        m33258zyhKqkFVOX();
        m33254oBRSAaY();
        this.f34888ZsNJMlCixm = true;
    }

    @Override // com.google.android.gms.internal.ads.zzddl
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final synchronized void mo33236OXoBRSAaYbL() {
        if (this.f34887zyhKqkFVO.compareAndSet(false, true)) {
            this.f34892hKqkFVOX.m33248zyhKqkFVOX(this);
            m33258zyhKqkFVOX();
        }
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð */
    public final void mo26968DjtfZsNJ() {
    }

    @Override // com.google.android.gms.internal.ads.zzbeq
    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
    public final synchronized void mo30929fZsNJMl(zzbep zzbepVar) {
        zzcuf zzcufVar = this.f34883lCixm;
        zzcufVar.f34880zyhKqkFVOX = zzbepVar.f29171fZsNJMl;
        zzcufVar.f34881jtfZsNJMlC = zzbepVar;
        m33258zyhKqkFVOX();
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: 㻂ÕኹØᆋXᇄÞᏏöᙊÒ㥇ä㲲oㄯB㮢í㞫üᆗÎ */
    public final void mo26969XoB(int i) {
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i */
    public final void mo26970ZsNJMlCi() {
    }
}
