package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.VG;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcjm implements zzly {

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f31874jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f31875qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzabr f31873zyhKqkFVOX = new zzabr(true, 65536);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f31870EcrQTnpuWeUzy = 15000000;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public long f31872ixm = 30000000;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f31871RSAaYb = 2500000;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f31876oBRSAaY = 5000000;

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long mo32601EcrQTnpuWeUzy(zzqf zzqfVar) {
        return 0L;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final synchronized void m32602DjtfZs(int i) {
        this.f31872ixm = ((long) i) * 1000;
    }

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo32603RSAaYb(zzlx zzlxVar, zzzn zzznVar, zzaba[] zzabaVarArr) {
        int i;
        this.f31874jtfZsNJMlC = 0;
        for (zzaba zzabaVar : zzabaVarArr) {
            if (zzabaVar != null) {
                int i2 = this.f31874jtfZsNJMlC;
                int i3 = zzabaVar.mo28950zyhKqkFVOX().f29291ixm;
                if (i3 == 0) {
                    i = 144310272;
                } else if (i3 == 1) {
                    i = 13107200;
                } else if (i3 != 2) {
                    i = 131072;
                    if (i3 != 3 && i3 != 5 && i3 != 6) {
                        throw new IllegalArgumentException();
                    }
                } else {
                    i = 131072000;
                }
                this.f31874jtfZsNJMlC = i2 + i;
            }
        }
        this.f31873zyhKqkFVOX.m28984oBRSAaY(this.f31874jtfZsNJMlC);
    }

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo32604fZsNJMl(zzqf zzqfVar) {
        m32606RSAaYbLdHgwGP(true);
    }

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo32605lCixm(zzqf zzqfVar) {
        m32606RSAaYbLdHgwGP(true);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m32606RSAaYbLdHgwGP(boolean z) {
        this.f31874jtfZsNJMlC = 0;
        this.f31875qkFVOXoBRSAaY = false;
        if (z) {
            this.f31873zyhKqkFVOX.m28981RSAaYb();
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final synchronized void m32607qkFVOXoB(int i) {
        this.f31871RSAaYb = ((long) i) * 1000;
    }

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzabl mo32608ixm(zzqf zzqfVar) {
        return this.f31873zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public /* synthetic */ boolean mo32609puWeUzyhK(zzqf zzqfVar, zzbf zzbfVar, zzxk zzxkVar, long j) {
        return VG.m19193zyhKqkFVOX(this, zzqfVar, zzbfVar, zzxkVar, j);
    }

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo32610zyhKqkFVOX(zzqf zzqfVar) {
        m32606RSAaYbLdHgwGP(false);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final synchronized void m32611YbLdHgwGPDjtfZsN(int i) {
        this.f31870EcrQTnpuWeUzy = ((long) i) * 1000;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final synchronized void m32612zyhKq(int i) {
        this.f31876oBRSAaY = ((long) i) * 1000;
    }

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean mo32613jtfZsNJMlC(zzlx zzlxVar) {
        long j = zzlxVar.f44072qkFVOXoBRSAaY ? this.f31876oBRSAaY : this.f31871RSAaYb;
        return j <= 0 || zzlxVar.f44073oBRSAaY >= j;
    }

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean mo32614qkFVOXoBRSAaY(zzqf zzqfVar) {
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzly
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean mo32615oBRSAaY(zzlx zzlxVar) {
        char c;
        long j = zzlxVar.f44073oBRSAaY;
        boolean z = true;
        if (j > this.f31872ixm) {
            c = 0;
        } else {
            c = j < this.f31870EcrQTnpuWeUzy ? (char) 2 : (char) 1;
        }
        int iM28983jtfZsNJMlC = this.f31873zyhKqkFVOX.m28983jtfZsNJMlC();
        int i = this.f31874jtfZsNJMlC;
        if (c != 2 && (c != 1 || !this.f31875qkFVOXoBRSAaY || iM28983jtfZsNJMlC >= i)) {
            z = false;
        }
        this.f31875qkFVOXoBRSAaY = z;
        return z;
    }
}
