package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzji implements zzmb {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public zzna f43826VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzmb f43827RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzjh f43828EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f43829LdHgwGPDjtfZsNJM = true;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f43830jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zznl f43831hKqkFVOX;

    public zzji(zzjh zzjhVar, zzdo zzdoVar) {
        this.f43828EcrQTnpuWeUz = zzjhVar;
        this.f43831hKqkFVOX = new zznl(zzdoVar);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m40171EcrQTnpuWeUzy() {
        this.f43830jtfZsNJMlC = false;
        this.f43831hKqkFVOX.m40525EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m40172RSAaYb(zzna zznaVar) throws zzjk {
        zzmb zzmbVar;
        zzmb zzmbVarMo40130qkFVOXoBRSAaY = zznaVar.mo40130qkFVOXoBRSAaY();
        if (zzmbVarMo40130qkFVOXoBRSAaY == null || zzmbVarMo40130qkFVOXoBRSAaY == (zzmbVar = this.f43827RSAaY)) {
            return;
        }
        if (zzmbVar != null) {
            throw zzjk.m40182ixm(new IllegalStateException("Multiple renderer media clocks enabled."), 1000);
        }
        this.f43827RSAaY = zzmbVarMo40130qkFVOXoBRSAaY;
        this.f43826VOXoBRSAa = zznaVar;
        zzmbVarMo40130qkFVOXoBRSAaY.mo40177YbLdHgwGPDjtfZsN(this.f43831hKqkFVOX.mo40175puWeUzyhK());
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long m40173lCixm(boolean z) {
        zznl zznlVar;
        zzav zzavVarMo40175puWeUzyhK;
        zzna zznaVar = this.f43826VOXoBRSAa;
        if (zznaVar == null || zznaVar.mo29141ixm() || ((z && this.f43826VOXoBRSAa.mo40121ixm() != 2) || (!this.f43826VOXoBRSAa.mo29152AaYbLdHgwGPDjtfZ() && (z || this.f43826VOXoBRSAa.mo40110XoBRSAaYbLdHgw())))) {
            this.f43829LdHgwGPDjtfZsNJM = true;
            if (this.f43830jtfZsNJMlC) {
                this.f43831hKqkFVOX.m40527zyhKqkFVOX();
            }
        } else {
            zzmb zzmbVar = this.f43827RSAaY;
            zzmbVar.getClass();
            long jMo40180oBRSAaY = zzmbVar.mo40180oBRSAaY();
            if (this.f43829LdHgwGPDjtfZsNJM) {
                zznl zznlVar2 = this.f43831hKqkFVOX;
                if (jMo40180oBRSAaY < zznlVar2.mo40180oBRSAaY()) {
                    zznlVar2.m40525EcrQTnpuWeUzy();
                } else {
                    this.f43829LdHgwGPDjtfZsNJM = false;
                    if (this.f43830jtfZsNJMlC) {
                        zznlVar2.m40527zyhKqkFVOX();
                    }
                    zznlVar = this.f43831hKqkFVOX;
                    zznlVar.m40526ixm(jMo40180oBRSAaY);
                    zzavVarMo40175puWeUzyhK = zzmbVar.mo40175puWeUzyhK();
                    if (!zzavVarMo40175puWeUzyhK.equals(zznlVar.mo40175puWeUzyhK())) {
                        zznlVar.mo40177YbLdHgwGPDjtfZsN(zzavVarMo40175puWeUzyhK);
                        this.f43828EcrQTnpuWeUz.mo40170ixm(zzavVarMo40175puWeUzyhK);
                    }
                }
            } else {
                zznlVar = this.f43831hKqkFVOX;
                zznlVar.m40526ixm(jMo40180oBRSAaY);
                zzavVarMo40175puWeUzyhK = zzmbVar.mo40175puWeUzyhK();
                if (!zzavVarMo40175puWeUzyhK.equals(zznlVar.mo40175puWeUzyhK())) {
                    zznlVar.mo40177YbLdHgwGPDjtfZsN(zzavVarMo40175puWeUzyhK);
                    this.f43828EcrQTnpuWeUz.mo40170ixm(zzavVarMo40175puWeUzyhK);
                }
            }
        }
        return mo40180oBRSAaY();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m40174ixm(long j) {
        this.f43831hKqkFVOX.m40526ixm(j);
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzav mo40175puWeUzyhK() {
        zzmb zzmbVar = this.f43827RSAaY;
        return zzmbVar != null ? zzmbVar.mo40175puWeUzyhK() : this.f43831hKqkFVOX.mo40175puWeUzyhK();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m40176zyhKqkFVOX() {
        this.f43830jtfZsNJMlC = true;
        this.f43831hKqkFVOX.m40527zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void mo40177YbLdHgwGPDjtfZsN(zzav zzavVar) {
        zzmb zzmbVar = this.f43827RSAaY;
        if (zzmbVar != null) {
            zzmbVar.mo40177YbLdHgwGPDjtfZsN(zzavVar);
            zzavVar = this.f43827RSAaY.mo40175puWeUzyhK();
        }
        this.f43831hKqkFVOX.mo40177YbLdHgwGPDjtfZsN(zzavVar);
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean mo40178jtfZsNJMlC() {
        if (this.f43829LdHgwGPDjtfZsNJM) {
            return false;
        }
        zzmb zzmbVar = this.f43827RSAaY;
        zzmbVar.getClass();
        return zzmbVar.mo40178jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m40179qkFVOXoBRSAaY(zzna zznaVar) {
        if (zznaVar == this.f43826VOXoBRSAa) {
            this.f43827RSAaY = null;
            this.f43826VOXoBRSAa = null;
            this.f43829LdHgwGPDjtfZsNJM = true;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzmb
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long mo40180oBRSAaY() {
        if (this.f43829LdHgwGPDjtfZsNJM) {
            return this.f43831hKqkFVOX.mo40180oBRSAaY();
        }
        zzmb zzmbVar = this.f43827RSAaY;
        zzmbVar.getClass();
        return zzmbVar.mo40180oBRSAaY();
    }
}
