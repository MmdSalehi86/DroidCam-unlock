package com.google.android.gms.internal.ads;

import android.net.Uri;
import com.applovin.shadow.okio.Segment;
import com.google.android.gms.common.util.Clock;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcjg extends zzcja implements zzin {

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final AtomicInteger f31827YbLdHgw = new AtomicInteger(0);

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzcij f31828lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f31829EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public String f31830RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final String f31831XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzcjf f31832zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final int f31833eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ByteBuffer f31834ZsNJMlCixm;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f31835OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final Object f31836Cixm;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzchm f31837LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f31838jtfZsNJMlC;

    public zzcjg(zzchn zzchnVar, zzchm zzchmVar) {
        super(zzchnVar);
        this.f31837LdHgwGPDjtfZsNJM = zzchmVar;
        this.f31832zyhKqkFVO = new zzcjf();
        this.f31828lCixm = new zzcij();
        this.f31836Cixm = new Object();
        this.f31831XoBRSAaYbLdHgw = (String) zzgth.m37374RSAaYb(zzchnVar != null ? zzchnVar.mo32497zyhKq() : null).mo37354zyhKqkFVOX("");
        this.f31833eUzyhK = zzchnVar != null ? zzchnVar.mo32500OXoBRSAaYbL() : 0;
        f31827YbLdHgw.incrementAndGet();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final String m32585RSAaY(String str) {
        return "cache:".concat(String.valueOf(com.google.android.gms.ads.internal.util.client.zzf.m27010OXoBRSAaYbL(str)));
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static int m32586AaYbLdHgwGPDjtfZ() {
        return f31827YbLdHgw.get();
    }

    @Override // com.google.android.gms.internal.ads.zzin
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo28990DjtfZs(zzhp zzhpVar, zzht zzhtVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzin
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo28991RSAaYb(zzhp zzhpVar, zzht zzhtVar, boolean z) {
    }

    @Override // com.google.android.gms.internal.ads.zzin
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo28992fZsNJMl(zzhp zzhpVar, zzht zzhtVar, boolean z) {
        if (zzhpVar instanceof zzia) {
            this.f31832zyhKqkFVO.m32583EcrQTnpuWeUzy((zzia) zzhpVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzin
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo28993lCixm(zzhp zzhpVar, zzht zzhtVar, boolean z, int i) {
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final ByteBuffer m32587VOXoBRSAa() {
        synchronized (this.f31836Cixm) {
            try {
                ByteBuffer byteBuffer = this.f31834ZsNJMlCixm;
                if (byteBuffer != null && !this.f31829EcrQTnpuWeU) {
                    byteBuffer.flip();
                    this.f31829EcrQTnpuWeU = true;
                }
                this.f31838jtfZsNJMlC = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return this.f31834ZsNJMlCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzcja, com.google.android.gms.common.api.Releasable
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo27935ixm() {
        f31827YbLdHgw.decrementAndGet();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean m32588EcrQTnpuWeUz() {
        return this.f31835OXoBRSAa;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m32589LdHgwGPDjtfZsNJM() {
        int iM32584zyhKqkFVOX = (int) this.f31832zyhKqkFVO.m32584zyhKqkFVOX();
        int iM32554zyhKqkFVOX = (int) this.f31828lCixm.m32554zyhKqkFVOX(this.f31834ZsNJMlCixm);
        int iPosition = this.f31834ZsNJMlCixm.position();
        int iRound = Math.round(iM32554zyhKqkFVOX * (iPosition / iM32584zyhKqkFVOX));
        int iM32430ZsNJMlCixm = zzche.m32430ZsNJMlCixm();
        int iM32428EcrQTnpuWeU = zzche.m32428EcrQTnpuWeU();
        String str = this.f31830RSAaY;
        m32569DjtfZsNJMl(str, m32585RSAaY(str), iPosition, iM32584zyhKqkFVOX, iRound, iM32554zyhKqkFVOX, iRound > 0, iM32430ZsNJMlCixm, iM32428EcrQTnpuWeU);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v2 */
    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo32577qkFVOXoBRSAaY(String str) {
        String str2;
        String str3;
        Clock clock;
        this.f31830RSAaY = str;
        String str4 = "error";
        String strM32585RSAaY = m32585RSAaY(str);
        try {
            zzhw zzhwVar = new zzhw();
            zzhwVar.m38976EcrQTnpuWeUzy(this.f31818EcrQTnpuWeUz);
            zzchm zzchmVar = this.f31837LdHgwGPDjtfZsNJM;
            zzhwVar.m38978ixm(zzchmVar.f31675RSAaYb);
            zzhwVar.m38977RSAaYb(zzchmVar.f31686oBRSAaY);
            zzhwVar.m38981oBRSAaY(true);
            zzhwVar.m38979jtfZsNJMlC(this);
            zzhp zzhpVarMo32625zyhKqkFVOX = zzhwVar.mo32625zyhKqkFVOX();
            if (zzchmVar.f31677lCixm) {
                zzhpVarMo32625zyhKqkFVOX = new zzcih(this.f31819hKqkFVOX, zzhpVarMo32625zyhKqkFVOX, this.f31831XoBRSAaYbLdHgw, this.f31833eUzyhK, null, null);
            }
            zzhpVarMo32625zyhKqkFVOX.mo32548zyhKqkFVOX(new zzht(Uri.parse(str), 0L, -1L, null));
            zzchn zzchnVar = (zzchn) this.f31817VOXoBRSAa.get();
            if (zzchnVar != null) {
                zzchnVar.mo32490DjtfZsNJMl(strM32585RSAaY, this);
            }
            Clock clockM27403RSAaYbLdHgwGP = com.google.android.gms.ads.internal.zzt.m27403RSAaYbLdHgwGP();
            long jMo28736zyhKqkFVOX = clockM27403RSAaYbLdHgwGP.mo28736zyhKqkFVOX();
            long jLongValue = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30337jtfZsNJMl)).longValue();
            long jLongValue2 = ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29561hKqkFVOXoB)).longValue();
            this.f31834ZsNJMlCixm = ByteBuffer.allocate(zzchmVar.f31679ixm);
            byte[] bArr = new byte[Segment.SIZE];
            long j = jMo28736zyhKqkFVOX;
            while (true) {
                str2 = str4;
                try {
                    int iMo29380VOXoBRSAaYb = zzhpVarMo32625zyhKqkFVOX.mo29380VOXoBRSAaYb(bArr, 0, Math.min(this.f31834ZsNJMlCixm.remaining(), Segment.SIZE));
                    if (iMo29380VOXoBRSAaYb == -1) {
                        this.f31835OXoBRSAa = true;
                        m32567lCixm(str, strM32585RSAaY, (int) this.f31828lCixm.m32554zyhKqkFVOX(this.f31834ZsNJMlCixm));
                        break;
                    }
                    synchronized (this.f31836Cixm) {
                        clock = clockM27403RSAaYbLdHgwGP;
                        try {
                            if (!this.f31838jtfZsNJMlC) {
                                this.f31834ZsNJMlCixm.put(bArr, 0, iMo29380VOXoBRSAaYb);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    if (this.f31834ZsNJMlCixm.remaining() <= 0) {
                        m32589LdHgwGPDjtfZsNJM();
                        break;
                    }
                    str3 = this.f31838jtfZsNJMlC;
                    try {
                        if (str3 != 0) {
                            int iLimit = this.f31834ZsNJMlCixm.limit();
                            StringBuilder sb = new StringBuilder(String.valueOf(iLimit).length() + 24);
                            sb.append("Precache abort at ");
                            sb.append(iLimit);
                            sb.append(" bytes");
                            throw new IOException(sb.toString());
                        }
                        long jMo28736zyhKqkFVOX2 = clock.mo28736zyhKqkFVOX();
                        if (jMo28736zyhKqkFVOX2 - j >= jLongValue) {
                            m32589LdHgwGPDjtfZsNJM();
                            j = jMo28736zyhKqkFVOX2;
                        }
                        if (jMo28736zyhKqkFVOX2 - jMo28736zyhKqkFVOX > 1000 * jLongValue2) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(jLongValue2).length() + 29);
                            sb2.append("Timeout exceeded. Limit: ");
                            sb2.append(jLongValue2);
                            sb2.append(" sec");
                            throw new IOException(sb2.toString());
                        }
                        str4 = str2;
                        clockM27403RSAaYbLdHgwGP = clock;
                        jMo28736zyhKqkFVOX = jMo28736zyhKqkFVOX;
                    } catch (Exception e) {
                        e = e;
                        String canonicalName = e.getClass().getCanonicalName();
                        String message = e.getMessage();
                        StringBuilder sb3 = new StringBuilder(String.valueOf(canonicalName).length() + 1 + String.valueOf(message).length());
                        sb3.append(canonicalName);
                        sb3.append(":");
                        sb3.append(message);
                        String string = sb3.toString();
                        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 34 + string.length());
                        sb4.append("Failed to preload url ");
                        sb4.append(str);
                        sb4.append(" Exception: ");
                        sb4.append(string);
                        String string2 = sb4.toString();
                        int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string2);
                        m32576xm(str, strM32585RSAaY, str3, string);
                        return false;
                    }
                } catch (Exception e2) {
                    e = e2;
                    str3 = str2;
                    String canonicalName2 = e.getClass().getCanonicalName();
                    String message2 = e.getMessage();
                    StringBuilder sb5 = new StringBuilder(String.valueOf(canonicalName2).length() + 1 + String.valueOf(message2).length());
                    sb5.append(canonicalName2);
                    sb5.append(":");
                    sb5.append(message2);
                    String string3 = sb5.toString();
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 34 + string3.length());
                    sb6.append("Failed to preload url ");
                    sb6.append(str);
                    sb6.append(" Exception: ");
                    sb6.append(string3);
                    String string4 = sb6.toString();
                    int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC(string4);
                    m32576xm(str, strM32585RSAaY, str3, string3);
                    return false;
                }
            }
            return true;
        } catch (Exception e3) {
            e = e3;
            str2 = str4;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcja
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo32579zyhKqkFVOX() {
        this.f31838jtfZsNJMlC = true;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final String m32590hKqkFVOX() {
        return this.f31830RSAaY;
    }
}
