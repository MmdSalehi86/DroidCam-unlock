package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzzk implements zzxi, zzxh {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzxh f45282VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final long f45283EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzxi f45284hKqkFVOX;

    public zzzk(zzxi zzxiVar, long j) {
        this.f45284hKqkFVOX = zzxiVar;
        this.f45283EcrQTnpuWeUz = j;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    public final void zzc() {
        this.f45284hKqkFVOX.zzc();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzxi m41382EcrQTnpuWeUzy() {
        return this.f45284hKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo40279RSAaYb(zzxi zzxiVar) {
        zzxh zzxhVar = this.f45282VOXoBRSAa;
        zzxhVar.getClass();
        zzxhVar.mo40279RSAaYb(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo41206fZsNJMl(long j, boolean z) {
        this.f45284hKqkFVOX.mo41206fZsNJMl(j - this.f45283EcrQTnpuWeUz, false);
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final long mo41207lCixm() {
        long jMo41207lCixm = this.f45284hKqkFVOX.mo41207lCixm();
        if (jMo41207lCixm == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo41207lCixm + this.f45283EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public final long mo41210ixm(zzaba[] zzabaVarArr, boolean[] zArr, zzzc[] zzzcVarArr, boolean[] zArr2, long j) {
        zzzc[] zzzcVarArr2 = new zzzc[zzzcVarArr.length];
        int i = 0;
        while (true) {
            zzzc zzzcVarM41381RSAaYb = null;
            if (i >= zzzcVarArr.length) {
                break;
            }
            zzzj zzzjVar = (zzzj) zzzcVarArr[i];
            if (zzzjVar != null) {
                zzzcVarM41381RSAaYb = zzzjVar.m41381RSAaYb();
            }
            zzzcVarArr2[i] = zzzcVarM41381RSAaYb;
            i++;
        }
        zzxi zzxiVar = this.f45284hKqkFVOX;
        long j2 = this.f45283EcrQTnpuWeUz;
        long jMo41210ixm = zzxiVar.mo41210ixm(zzabaVarArr, zArr, zzzcVarArr2, zArr2, j - j2);
        for (int i2 = 0; i2 < zzzcVarArr.length; i2++) {
            zzzc zzzcVar = zzzcVarArr2[i2];
            if (zzzcVar == null) {
                zzzcVarArr[i2] = null;
            } else {
                zzzc zzzcVar2 = zzzcVarArr[i2];
                if (zzzcVar2 == null || ((zzzj) zzzcVar2).m41381RSAaYb() != zzzcVar) {
                    zzzcVarArr[i2] = new zzzj(zzzcVar, j2);
                }
            }
        }
        return jMo41210ixm + j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo41211ixm(long j) {
        this.f45284hKqkFVOX.mo41211ixm(j - this.f45283EcrQTnpuWeUz);
    }

    @Override // com.google.android.gms.internal.ads.zzzd
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final /* bridge */ /* synthetic */ void mo40315puWeUzyhK(zzze zzzeVar) {
        zzxh zzxhVar = this.f45282VOXoBRSAa;
        zzxhVar.getClass();
        zzxhVar.mo40315puWeUzyhK(this);
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo41212zyhKqkFVOX(zzma zzmaVar) {
        long j = zzmaVar.f44080zyhKqkFVOX;
        long j2 = this.f45283EcrQTnpuWeUz;
        zzlz zzlzVarM40348zyhKqkFVOX = zzmaVar.m40348zyhKqkFVOX();
        zzlzVarM40348zyhKqkFVOX.m40344zyhKqkFVOX(j - j2);
        return this.f45284hKqkFVOX.mo41212zyhKqkFVOX(zzlzVarM40348zyhKqkFVOX.m40342RSAaYb());
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final long mo41213YbLdHgwGPDjtfZsN() {
        long jMo41213YbLdHgwGPDjtfZsN = this.f45284hKqkFVOX.mo41213YbLdHgwGPDjtfZsN();
        if (jMo41213YbLdHgwGPDjtfZsN == Long.MIN_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMo41213YbLdHgwGPDjtfZsN + this.f45283EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.ads.zzxi, com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final boolean mo41214zyhKq() {
        return this.f45284hKqkFVOX.mo41214zyhKq();
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final long mo41215jtfZsNJMlC() {
        long jMo41215jtfZsNJMlC = this.f45284hKqkFVOX.mo41215jtfZsNJMlC();
        if (jMo41215jtfZsNJMlC == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return jMo41215jtfZsNJMlC + this.f45283EcrQTnpuWeUz;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final zzzn mo41216qkFVOXoBRSAaY() {
        return this.f45284hKqkFVOX.mo41216qkFVOXoBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
    public final long mo41217OXoBRSAaYbL(long j) {
        long j2 = this.f45283EcrQTnpuWeUz;
        return this.f45284hKqkFVOX.mo41217OXoBRSAaYbL(j - j2) + j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final long mo41218zyhKqkFVOX(long j, zzni zzniVar) {
        long j2 = this.f45283EcrQTnpuWeUz;
        return this.f45284hKqkFVOX.mo41218zyhKqkFVOX(j - j2, zzniVar) + j2;
    }

    @Override // com.google.android.gms.internal.ads.zzxi
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo41219oBRSAaY(zzxh zzxhVar, long j) {
        this.f45282VOXoBRSAa = zzxhVar;
        this.f45284hKqkFVOX.mo41219oBRSAaY(this, j - this.f45283EcrQTnpuWeUz);
    }
}
