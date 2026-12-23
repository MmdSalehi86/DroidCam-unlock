package com.google.android.gms.internal.ads;

import android.net.Uri;
import androidx.media3.extractor.metadata.emsg.cHR.RUOsaeAVubb;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcjj extends zzcja implements zzchd {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public zzcis f31843lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public long f31844EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public zzche f31845RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f31846zyhKqkFVO;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public long f31847ZsNJMlCixm;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public String f31848LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f31849jtfZsNJMlC;

    public zzcjj(zzchn zzchnVar, zzchm zzchmVar) {
        super(zzchnVar);
        zzckc zzckcVar = new zzckc(zzchnVar.getContext(), zzchmVar, (zzchn) this.f31817VOXoBRSAa.get(), null);
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY("ExoPlayerAdapter initialized.");
        this.f31845RSAaY = zzckcVar;
        zzckcVar.mo32433xb13f1487(this);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static String m32591RSAaY(String str, Exception exc) {
        String canonicalName = exc.getClass().getCanonicalName();
        String message = exc.getMessage();
        int length = String.valueOf(canonicalName).length();
        StringBuilder sb = new StringBuilder(str.length() + 1 + length + 1 + String.valueOf(message).length());
        sb.append(str);
        sb.append("/");
        sb.append(canonicalName);
        sb.append(":");
        sb.append(message);
        return sb.toString();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final String m32592EcrQTnpuWeUz(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.m27010OXoBRSAaYbL(str)));
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo32422EcrQTnpuWeUzy(int i, int i2) {
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo32566EcrQTnpuWeU(int i) {
        this.f31845RSAaY.mo32451ixm(i);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m32593VOXoBRSAa(long j) {
        com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.postDelayed(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcjh
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f31839hKqkFVOX.m32595hKqkFVOX();
            }
        }, j);
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public final void mo32570RSAaYbLdHgwGP(int i) {
        this.f31845RSAaY.mo32443x6428a58a(i);
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo32571qkFVOXoB(int i) {
        this.f31845RSAaY.mo32452AaYbLdHgwGPDjtfZ(i);
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
    public final void mo32423Cixm() {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Precache onRenderedFirstFrame");
    }

    @Override // com.google.android.gms.internal.ads.zzcja, com.google.android.gms.common.api.Releasable
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo27935ixm() {
        zzche zzcheVar = this.f31845RSAaY;
        if (zzcheVar != null) {
            zzcheVar.mo32433xb13f1487(null);
            this.f31845RSAaY.mo32455VOXoBRSAaYb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo32424zyhKqkFVOX(String str, Exception exc) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Precache exception", exc);
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(exc, "VideoStreamExoPlayerCache.onException");
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â */
    public final void mo32425zyhK(int i) {
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final boolean mo32574YbLdHgwGPDjtfZsN(String str, String[] strArr, zzcis zzcisVar) {
        this.f31848LdHgwGPDjtfZsNJM = str;
        this.f31843lCixm = zzcisVar;
        String strM32592EcrQTnpuWeUz = m32592EcrQTnpuWeUz(str);
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            this.f31845RSAaY.mo32449YbLdHgw(uriArr, this.f31818EcrQTnpuWeUz);
            zzchn zzchnVar = (zzchn) this.f31817VOXoBRSAa.get();
            if (zzchnVar != null) {
                zzchnVar.mo32490DjtfZsNJMl(strM32592EcrQTnpuWeUz, this);
            }
            this.f31847ZsNJMlCixm = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX();
            this.f31844EcrQTnpuWeU = -1L;
            m32593VOXoBRSAa(0L);
            return true;
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
            sb.append("Failed to preload url ");
            sb.append(str);
            sb.append(" Exception: ");
            sb.append(message);
            String string = sb.toString();
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(e, "VideoStreamExoPlayerCache.preload");
            mo27935ixm();
            m32576xm(str, strM32592EcrQTnpuWeUz, "error", m32591RSAaY("error", e));
            return false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final void mo32575zyhKq(int i) {
        this.f31845RSAaY.mo32441sNJMlCixm(i);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final zzche m32594AaYbLdHgwGPDjtfZ() {
        synchronized (this) {
            this.f31846zyhKqkFVO = true;
            notify();
        }
        this.f31845RSAaY.mo32433xb13f1487(null);
        zzche zzcheVar = this.f31845RSAaY;
        this.f31845RSAaY = null;
        return zzcheVar;
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32426jtfZsNJMlC(final boolean z, final long j) {
        final zzchn zzchnVar = (zzchn) this.f31817VOXoBRSAa.get();
        if (zzchnVar != null) {
            zzcfr.f31542jtfZsNJMlC.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzcji
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzchnVar.mo32489xad4fce11(z, j);
                }
            });
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo32577qkFVOXoBRSAaY(String str) {
        return mo32573puWeUzyhK(str, new String[]{str});
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo32579zyhKqkFVOX() {
        synchronized (this) {
            this.f31849jtfZsNJMlC = true;
            notify();
            mo27935ixm();
        }
        String str = this.f31848LdHgwGPDjtfZsNJM;
        if (str != null) {
            m32576xm(this.f31848LdHgwGPDjtfZsNJM, m32592EcrQTnpuWeUz(str), "externalAbort", "Programmatic precache abort.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzchd
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo32427oBRSAaY(String str, Exception exc) {
        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("Precache error", exc);
        com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(exc, "VideoStreamExoPlayerCache.onError");
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ void m32595hKqkFVOX() {
        long j;
        long j2;
        long j3;
        String strM32592EcrQTnpuWeUz = m32592EcrQTnpuWeUz(this.f31848LdHgwGPDjtfZsNJM);
        try {
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29561hKqkFVOXoB)).longValue() * 1000;
            long jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29829sNJMlCixm)).intValue();
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29513x2c73e2ee)).booleanValue();
            synchronized (this) {
                if (com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP().mo28736zyhKqkFVOX() - this.f31847ZsNJMlCixm > jLongValue) {
                    StringBuilder sb = new StringBuilder(String.valueOf(jLongValue).length() + 27);
                    sb.append("Timeout reached. Limit: ");
                    sb.append(jLongValue);
                    sb.append(" ms");
                    throw new IOException(sb.toString());
                }
                if (this.f31849jtfZsNJMlC) {
                    throw new IOException("Abort requested before buffering finished. ");
                }
                if (!this.f31846zyhKqkFVO) {
                    if (!this.f31845RSAaY.mo32442DjtfZsNJMl()) {
                        throw new IOException("ExoPlayer was released during preloading.");
                    }
                    long jMo32458hKqkFVOX = this.f31845RSAaY.mo32458hKqkFVOX();
                    if (jMo32458hKqkFVOX > 0) {
                        long jMo32438zyhKqkFVO = this.f31845RSAaY.mo32438zyhKqkFVO();
                        if (jMo32438zyhKqkFVO != this.f31844EcrQTnpuWeU) {
                            boolean z = jMo32438zyhKqkFVO > 0;
                            j2 = jMo32458hKqkFVOX;
                            j3 = jMo32438zyhKqkFVO;
                            j = jIntValue;
                            m32578OXoBRSAaYbL(this.f31848LdHgwGPDjtfZsNJM, strM32592EcrQTnpuWeUz, j3, j2, z, zBooleanValue ? this.f31845RSAaY.mo32448EcrQTnpuWeUz() : -1L, zBooleanValue ? this.f31845RSAaY.mo32436VOXoBRSAa() : -1L, zBooleanValue ? this.f31845RSAaY.mo32437RSAaY() : -1L, zzche.m32430ZsNJMlCixm(), zzche.m32428EcrQTnpuWeU());
                            this.f31844EcrQTnpuWeU = j3;
                        } else {
                            j = jIntValue;
                            j2 = jMo32458hKqkFVOX;
                            j3 = jMo32438zyhKqkFVO;
                        }
                        if (j3 >= j2) {
                            m32567lCixm(this.f31848LdHgwGPDjtfZsNJM, strM32592EcrQTnpuWeUz, j2);
                        } else if (this.f31845RSAaY.mo32432lCixm() >= j && j3 > 0) {
                        }
                    }
                    m32593VOXoBRSAa(((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30337jtfZsNJMl)).longValue());
                    return;
                }
                com.google.android.gms.ads.internal.zzt.m27392EcrQTnpuWeUzy().m32563qkFVOXoBRSAaY(this.f31843lCixm);
            }
        } catch (Exception e) {
            String str = this.f31848LdHgwGPDjtfZsNJM;
            String message = e.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
            sb2.append("Failed to preload url ");
            sb2.append(str);
            sb2.append(" Exception: ");
            sb2.append(message);
            String string = sb2.toString();
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(e, "VideoStreamExoPlayerCache.preload");
            mo27935ixm();
            m32576xm(this.f31848LdHgwGPDjtfZsNJM, strM32592EcrQTnpuWeUz, "error", m32591RSAaY("error", e));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final boolean mo32573puWeUzyhK(String str, String[] strArr) {
        long j;
        long j2;
        long j3;
        long j4;
        this.f31848LdHgwGPDjtfZsNJM = str;
        String strM32592EcrQTnpuWeUz = m32592EcrQTnpuWeUz(str);
        String str2 = " ms";
        String str3 = "Timeout reached. Limit: ";
        try {
            Uri[] uriArr = new Uri[strArr.length];
            for (int i = 0; i < strArr.length; i++) {
                uriArr[i] = Uri.parse(strArr[i]);
            }
            this.f31845RSAaY.mo32449YbLdHgw(uriArr, this.f31818EcrQTnpuWeUz);
            zzchn zzchnVar = (zzchn) this.f31817VOXoBRSAa.get();
            if (zzchnVar != null) {
                zzchnVar.mo32490DjtfZsNJMl(strM32592EcrQTnpuWeUz, this);
            }
            Clock clockM27403RSAaYbLdHgwGP = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP();
            long jMo28736zyhKqkFVOX = clockM27403RSAaYbLdHgwGP.mo28736zyhKqkFVOX();
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30337jtfZsNJMl)).longValue();
            long jLongValue2 = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29561hKqkFVOXoB)).longValue() * 1000;
            long jIntValue = ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29829sNJMlCixm)).intValue();
            boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29513x2c73e2ee)).booleanValue();
            long j5 = -1;
            while (true) {
                synchronized (this) {
                    if (clockM27403RSAaYbLdHgwGP.mo28736zyhKqkFVOX() - jMo28736zyhKqkFVOX > jLongValue2) {
                        long j6 = jLongValue2;
                        StringBuilder sb = new StringBuilder(String.valueOf(j6).length() + 27);
                        sb.append(str3);
                        sb.append(j6);
                        sb.append(str2);
                        throw new IOException(sb.toString());
                    }
                    if (this.f31849jtfZsNJMlC) {
                        throw new IOException("Abort requested before buffering finished. ");
                    }
                    if (!this.f31846zyhKqkFVO) {
                        if (!this.f31845RSAaY.mo32442DjtfZsNJMl()) {
                            throw new IOException(RUOsaeAVubb.BFtYMlTPAosu);
                        }
                        long jMo32458hKqkFVOX = this.f31845RSAaY.mo32458hKqkFVOX();
                        if (jMo32458hKqkFVOX > 0) {
                            long jMo32438zyhKqkFVO = this.f31845RSAaY.mo32438zyhKqkFVO();
                            if (jMo32438zyhKqkFVO != j5) {
                                long j7 = jLongValue;
                                j3 = jMo32458hKqkFVOX;
                                j2 = j7;
                                j4 = jMo32438zyhKqkFVO;
                                m32578OXoBRSAaYbL(str, strM32592EcrQTnpuWeUz, j4, j3, jMo32438zyhKqkFVO > 0, zBooleanValue ? this.f31845RSAaY.mo32448EcrQTnpuWeUz() : -1L, zBooleanValue ? this.f31845RSAaY.mo32436VOXoBRSAa() : -1L, zBooleanValue ? this.f31845RSAaY.mo32437RSAaY() : -1L, zzche.m32430ZsNJMlCixm(), zzche.m32428EcrQTnpuWeU());
                                j5 = j4;
                            } else {
                                j2 = jLongValue;
                                j3 = jMo32458hKqkFVOX;
                                j4 = jMo32438zyhKqkFVO;
                            }
                            if (j4 >= j3) {
                                m32567lCixm(str, strM32592EcrQTnpuWeUz, j3);
                            } else if (this.f31845RSAaY.mo32432lCixm() < jIntValue || j4 <= 0) {
                                j = j2;
                            }
                        } else {
                            str2 = str2;
                            str3 = str3;
                            jLongValue2 = jLongValue2;
                            jIntValue = jIntValue;
                            j = jLongValue;
                        }
                        try {
                            wait(j);
                        } catch (InterruptedException unused) {
                            throw new IOException("Wait interrupted.");
                        }
                    }
                    return true;
                }
                return true;
                jLongValue = j;
                str2 = str2;
                jLongValue2 = jLongValue2;
                jIntValue = jIntValue;
                str3 = str3;
                clockM27403RSAaYbLdHgwGP = clockM27403RSAaYbLdHgwGP;
            }
        } catch (Exception e) {
            String message = e.getMessage();
            StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(message).length());
            sb2.append("Failed to preload url ");
            sb2.append(str);
            sb2.append(" Exception: ");
            sb2.append(message);
            String string = sb2.toString();
            int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string);
            com.google.android.gms.ads.internal.zzt.m27393DjtfZs().m32280YbLdHgwGPDjtfZsN(e, "VideoStreamExoPlayerCache.preload");
            mo27935ixm();
            m32576xm(str, strM32592EcrQTnpuWeUz, "error", m32591RSAaY("error", e));
            return false;
        }
    }
}
