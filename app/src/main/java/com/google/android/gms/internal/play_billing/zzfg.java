package com.google.android.gms.internal.play_billing;

import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.google.android.gms.internal.play_billing.zzfc;
import com.google.android.gms.internal.play_billing.zzfg;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfg<MessageType extends zzfg<MessageType, BuilderType>, BuilderType extends zzfc<MessageType, BuilderType>> extends zzdr<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzhg zzc = zzhg.m44396ixm();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static Object m44227VOXoBRSAa(zzgj zzgjVar, String str, Object[] objArr) {
        return new zzgs(zzgjVar, str, objArr);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static zzfg m44228lCixm(Class cls) {
        Map map = zzb;
        zzfg zzfgVar = (zzfg) map.get(cls);
        if (zzfgVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzfgVar = (zzfg) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzfgVar != null) {
            return zzfgVar;
        }
        zzfg zzfgVar2 = (zzfg) ((zzfg) zzhm.m44419fZsNJMl(cls)).mo44056EcrQTnpuWeU(6, null, null);
        if (zzfgVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzfgVar2);
        return zzfgVar2;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static zzfg m44229sNJMlCixm(zzfg zzfgVar, byte[] bArr, zzes zzesVar) throws zzfo {
        zzfg zzfgVarM44232zyhKq = m44232zyhKq(zzfgVar, bArr, 0, bArr.length, zzesVar);
        if (zzfgVarM44232zyhKq == null || m44230RSAaYbLdHgwGP(zzfgVarM44232zyhKq, true)) {
            return zzfgVarM44232zyhKq;
        }
        throw new zzhe(zzfgVarM44232zyhKq).m44393zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static final boolean m44230RSAaYbLdHgwGP(zzfg zzfgVar, boolean z) {
        byte bByteValue = ((Byte) zzfgVar.mo44056EcrQTnpuWeU(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo44329oBRSAaY = zzgq.m44333zyhKqkFVOX().m44334EcrQTnpuWeUzy(zzfgVar.getClass()).mo44329oBRSAaY(zzfgVar);
        if (z) {
            zzfgVar.mo44056EcrQTnpuWeU(2, true != zMo44329oBRSAaY ? null : zzfgVar, null);
        }
        return zMo44329oBRSAaY;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static Object m44231EcrQTnpuWeUz(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static zzfg m44232zyhKq(zzfg zzfgVar, byte[] bArr, int i, int i2, zzes zzesVar) throws zzfo {
        if (i2 == 0) {
            return zzfgVar;
        }
        zzfg zzfgVarM44246xm = zzfgVar.m44246xm();
        try {
            zzgt zzgtVarM44334EcrQTnpuWeUzy = zzgq.m44333zyhKqkFVOX().m44334EcrQTnpuWeUzy(zzfgVarM44246xm.getClass());
            zzgtVarM44334EcrQTnpuWeUzy.mo44326qkFVOXoBRSAaY(zzfgVarM44246xm, bArr, 0, i2, new zzdu(zzesVar));
            zzgtVarM44334EcrQTnpuWeUzy.mo44321zyhKqkFVOX(zzfgVarM44246xm);
            return zzfgVarM44246xm;
        } catch (zzfo e) {
            throw e;
        } catch (zzhe e2) {
            throw e2.m44393zyhKqkFVOX();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzfo) {
                throw ((zzfo) e3.getCause());
            }
            throw new zzfo(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzfo("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static zzfk m44233AaYbLdHgwGPDjtfZ() {
        return zzfh.m44251jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static void m44235jtfZsNJMlC(Class cls, zzfg zzfgVar) {
        zzfgVar.m44245LdHgwGPDjtfZsNJM();
        zzb.put(cls, zzfgVar);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static zzfl m44236hKqkFVOX() {
        return zzgr.m44336RSAaYb();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzgq.m44333zyhKqkFVOX().m44334EcrQTnpuWeUzy(getClass()).mo44309lCixm(this, (zzfg) obj);
    }

    public final int hashCode() {
        if (m44238fZsNJMl()) {
            return m44248zyhKqkFVOX();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iM44248zyhKqkFVOX = m44248zyhKqkFVOX();
        this.zza = iM44248zyhKqkFVOX;
        return iM44248zyhKqkFVOX;
    }

    public final String toString() {
        return zzgl.m44289zyhKqkFVOX(this, super.toString());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int m44237DjtfZs(zzgt zzgtVar) {
        return zzgq.m44333zyhKqkFVOX().m44334EcrQTnpuWeUzy(getClass()).mo44306RSAaYb(this);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final boolean m44238fZsNJMl() {
        return (this.zzd & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public abstract Object mo44056EcrQTnpuWeU(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.play_billing.zzgj
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int mo44239lCixm() {
        if (m44238fZsNJMl()) {
            int iM44237DjtfZs = m44237DjtfZs(null);
            if (iM44237DjtfZs >= 0) {
                return iM44237DjtfZs;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iM44237DjtfZs);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iM44237DjtfZs2 = m44237DjtfZs(null);
        if (iM44237DjtfZs2 >= 0) {
            this.zzd = (this.zzd & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) | iM44237DjtfZs2;
            return iM44237DjtfZs2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM44237DjtfZs2);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m44240RSAaY() {
        zzgq.m44333zyhKqkFVOX().m44334EcrQTnpuWeUzy(getClass()).mo44321zyhKqkFVOX(this);
        m44245LdHgwGPDjtfZsNJM();
    }

    @Override // com.google.android.gms.internal.play_billing.zzgj
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final /* synthetic */ zzgi mo44241DjtfZsNJMl() {
        return (zzfc) mo44056EcrQTnpuWeU(5, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgk
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final boolean mo44223qkFVOXoB() {
        return m44230RSAaYbLdHgwGP(this, true);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final zzfc m44242ixm() {
        zzfc zzfcVar = (zzfc) mo44056EcrQTnpuWeU(5, null, null);
        zzfcVar.m44226qkFVOXoBRSAaY(this);
        return zzfcVar;
    }

    @Override // com.google.android.gms.internal.play_billing.zzdr
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final int mo44067ixm(zzgt zzgtVar) {
        if (m44238fZsNJMl()) {
            int iMo44306RSAaYb = zzgtVar.mo44306RSAaYb(this);
            if (iMo44306RSAaYb >= 0) {
                return iMo44306RSAaYb;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iMo44306RSAaYb);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iMo44306RSAaYb2 = zzgtVar.mo44306RSAaYb(this);
        if (iMo44306RSAaYb2 >= 0) {
            this.zzd = (this.zzd & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) | iMo44306RSAaYb2;
            return iMo44306RSAaYb2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iMo44306RSAaYb2);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgk
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ zzgj mo44243puWeUzyhK() {
        return (zzfg) mo44056EcrQTnpuWeU(6, null, null);
    }

    @Override // com.google.android.gms.internal.play_billing.zzgj
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo44244zyhKqkFVOX(zzen zzenVar) {
        zzgq.m44333zyhKqkFVOX().m44334EcrQTnpuWeUzy(getClass()).mo44320puWeUzyhK(this, zzeo.m44141eUzyhK(zzenVar));
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m44245LdHgwGPDjtfZsNJM() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final zzfg m44246xm() {
        return (zzfg) mo44056EcrQTnpuWeU(4, null, null);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final zzfc m44247OXoBRSAaYbL() {
        return (zzfc) mo44056EcrQTnpuWeU(5, null, null);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final int m44248zyhKqkFVOX() {
        return zzgq.m44333zyhKqkFVOX().m44334EcrQTnpuWeUzy(getClass()).mo44303EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m44249oBRSAaY(int i) {
        this.zzd = (this.zzd & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) | Integer.MAX_VALUE;
    }
}
