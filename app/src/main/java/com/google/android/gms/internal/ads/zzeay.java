package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzeay {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbqq f36885zyhKqkFVOX;

    public zzeay(zzbqq zzbqqVar) {
        this.f36885zyhKqkFVOX = zzbqqVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m34507EcrQTnpuWeUzy(long j) {
        zzeax zzeaxVar = new zzeax("creation", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("nativeObjectCreated");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m34508DjtfZs(long j, int i) {
        zzeax zzeaxVar = new zzeax("rewarded", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onRewardedAdFailedToLoad");
        zzeaxVar.m34502RSAaYb(Integer.valueOf(i));
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m34509RSAaYb(long j) {
        zzeax zzeaxVar = new zzeax("interstitial", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onNativeAdObjectNotAvailable");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m34510fZsNJMl(long j) {
        zzeax zzeaxVar = new zzeax("rewarded", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onNativeAdObjectNotAvailable");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m34511EcrQTnpuWeU(long j, zzccf zzccfVar) {
        zzeax zzeaxVar = new zzeax("rewarded", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onUserEarnedReward");
        zzeaxVar.m34506oBRSAaY(zzccfVar.mo32131ixm());
        zzeaxVar.m34505jtfZsNJMlC(Integer.valueOf(zzccfVar.mo32130RSAaYb()));
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m34512lCixm(long j) {
        zzeax zzeaxVar = new zzeax("interstitial", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onAdClosed");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m34513DjtfZsNJMl(zzeax zzeaxVar) {
        String strM34504zyhKqkFVOX = zzeaxVar.m34504zyhKqkFVOX();
        String strConcat = "Dispatching AFMA event on publisher webview: ".concat(strM34504zyhKqkFVOX);
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(strConcat);
        this.f36885zyhKqkFVOX.mo31675xm(strM34504zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m34514RSAaYbLdHgwGP(long j) {
        zzeax zzeaxVar = new zzeax("rewarded", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onRewardedAdClosed");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m34515qkFVOXoB(long j) {
        zzeax zzeaxVar = new zzeax("rewarded", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onRewardedAdOpened");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m34516ixm(long j) {
        zzeax zzeaxVar = new zzeax("creation", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("nativeObjectNotCreated");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m34517puWeUzyhK(long j) {
        zzeax zzeaxVar = new zzeax("interstitial", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onAdClicked");
        this.f36885zyhKqkFVOX.mo31675xm(zzeaxVar.m34504zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m34518zyhKqkFVOX() {
        m34513DjtfZsNJMl(new zzeax("initialize", null));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m34519YbLdHgwGPDjtfZsN(long j) {
        zzeax zzeaxVar = new zzeax("rewarded", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onRewardedAdLoaded");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m34520zyhKq(long j, int i) {
        zzeax zzeaxVar = new zzeax("rewarded", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onRewardedAdFailedToShow");
        zzeaxVar.m34502RSAaYb(Integer.valueOf(i));
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m34521jtfZsNJMlC(long j, int i) {
        zzeax zzeaxVar = new zzeax("interstitial", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onAdFailedToLoad");
        zzeaxVar.m34502RSAaYb(Integer.valueOf(i));
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m34522qkFVOXoBRSAaY(long j) {
        zzeax zzeaxVar = new zzeax("interstitial", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onAdOpened");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m34523OXoBRSAaYbL(long j) {
        zzeax zzeaxVar = new zzeax("rewarded", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onAdClicked");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m34524zyhKqkFVOX(long j) {
        zzeax zzeaxVar = new zzeax("rewarded", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onAdImpression");
        m34513DjtfZsNJMl(zzeaxVar);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m34525oBRSAaY(long j) {
        zzeax zzeaxVar = new zzeax("interstitial", null);
        zzeaxVar.m34501EcrQTnpuWeUzy(Long.valueOf(j));
        zzeaxVar.m34503ixm("onAdLoaded");
        m34513DjtfZsNJMl(zzeaxVar);
    }
}
