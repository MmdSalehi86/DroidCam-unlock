package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class zzckj extends zzcgt {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f31966lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final zzcho f31967VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzckk f31968RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f31969zyhKqkFVO;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Uri f31970LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public zzcgs f31971jtfZsNJMlC;

    public zzckj(Context context, zzcho zzchoVar) {
        super(context);
        this.f31966lCixm = 1;
        this.f31969zyhKqkFVO = false;
        this.f31967VOXoBRSAa = zzchoVar;
        zzchoVar.m32507zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    private final boolean m32660lCixm() {
        int i = this.f31966lCixm;
        return (i == 1 || i == 2 || this.f31968RSAaY == null) ? false : true;
    }

    @Override // android.view.View
    public final String toString() {
        String name = zzckj.class.getName();
        String hexString = Integer.toHexString(hashCode());
        StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
        sb.append(name);
        sb.append("@");
        sb.append(hexString);
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzcgt, com.google.android.gms.internal.ads.zzchq
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo32342DjtfZs() {
        if (this.f31968RSAaY != null) {
            this.f31592EcrQTnpuWeUz.m32515ixm();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo32344fZsNJMl(String str) {
        if (str != null) {
            Uri uri = Uri.parse(str);
            this.f31970LdHgwGPDjtfZsNJM = uri;
            this.f31968RSAaY = new zzckk(uri.toString());
            m32662ZsNJMlCixm(3);
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcki
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f31965hKqkFVOX.m32663LdHgwGPDjtfZsNJM();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final int mo32345EcrQTnpuWeU() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo32346lCixm(zzcgs zzcgsVar) {
        this.f31971jtfZsNJMlC = zzcgsVar;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ void m32661zyhKqkFVO() {
        zzcgs zzcgsVar = this.f31971jtfZsNJMlC;
        if (zzcgsVar != null) {
            zzcgsVar.mo32376qkFVOXoBRSAaY();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
    public final long mo32350lCixm() {
        return 0L;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m32662ZsNJMlCixm(int i) {
        if (i == 4) {
            this.f31967VOXoBRSAa.m32509oBRSAaY();
            this.f31592EcrQTnpuWeUz.m32514RSAaYb();
        } else if (this.f31966lCixm == 4) {
            this.f31967VOXoBRSAa.m32508jtfZsNJMlC();
            this.f31592EcrQTnpuWeUz.m32518oBRSAaY();
        }
        this.f31966lCixm = i;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final long mo32353sNJMlCixm() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
    public final int mo32354DjtfZsNJMl() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final int mo32356RSAaYbLdHgwGP() {
        return m32660lCixm() ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo32357qkFVOXoB() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("AdImmersivePlayerView play");
        if (m32660lCixm()) {
            this.f31968RSAaY.m32665EcrQTnpuWeUzy();
            m32662ZsNJMlCixm(4);
            this.f31593hKqkFVOX.m32460zyhKqkFVOX();
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzckg
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f31963hKqkFVOX.m32664jtfZsNJMlC();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final int mo32358ixm() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final String mo32359puWeUzyhK() {
        return "ImmersivePlayer";
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final void mo32360YbLdHgwGPDjtfZsN() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("AdImmersivePlayerView stop");
        zzckk zzckkVar = this.f31968RSAaY;
        if (zzckkVar != null) {
            zzckkVar.m32666RSAaYb();
            this.f31968RSAaY = null;
            m32662ZsNJMlCixm(1);
        }
        this.f31967VOXoBRSAa.m32506ixm();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ void m32663LdHgwGPDjtfZsNJM() {
        zzcgs zzcgsVar = this.f31971jtfZsNJMlC;
        if (zzcgsVar != null) {
            zzcgsVar.mo32367EcrQTnpuWeUzy();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo32361zyhKq() {
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN("AdImmersivePlayerView pause");
        if (m32660lCixm() && this.f31968RSAaY.m32668zyhKqkFVOX()) {
            this.f31968RSAaY.m32667ixm();
            m32662ZsNJMlCixm(5);
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzckh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f31964hKqkFVOX.m32661zyhKqkFVO();
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public final int mo32362AaYbLdHgwGPDjtfZ() {
        return m32660lCixm() ? 0 : -1;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
    public final long mo32363xm() {
        return 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final void mo32364OXoBRSAaYbL(float f, float f2) {
    }

    @Override // com.google.android.gms.internal.ads.zzcgt
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo32365zyhKqkFVOX(int i) {
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
        sb.append("AdImmersivePlayerView seek ");
        sb.append(i);
        com.google.android.gms.ads.internal.util.zze.m27209YbLdHgwGPDjtfZsN(sb.toString());
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ void m32664jtfZsNJMlC() {
        zzcgs zzcgsVar = this.f31971jtfZsNJMlC;
        if (zzcgsVar != null) {
            if (!this.f31969zyhKqkFVO) {
                zzcgsVar.mo32369fZsNJMl();
                this.f31969zyhKqkFVO = true;
            }
            this.f31971jtfZsNJMlC.zzc();
        }
    }
}
