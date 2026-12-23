package com.google.android.gms.internal.consent_sdk;

import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.google.android.gms.internal.consent_sdk.zzqj;
import com.google.android.gms.internal.consent_sdk.zzqm;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzqm<MessageType extends zzqm<MessageType, BuilderType>, BuilderType extends zzqj<MessageType, BuilderType>> extends zzpa<MessageType, BuilderType> {
    private static final Map zzb = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzsq zzc = zzsq.m42085ixm();

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static Object m41934lCixm(Method method, Object obj, Object... objArr) {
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

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static zzqm m41935RSAaYbLdHgwGP(Class cls) {
        Map map = zzb;
        zzqm zzqmVar = (zzqm) map.get(cls);
        if (zzqmVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzqmVar = (zzqm) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzqmVar != null) {
            return zzqmVar;
        }
        zzqm zzqmVar2 = (zzqm) ((zzqm) zzsw.m42103fZsNJMl(cls)).mo41637puWeUzyhK(6, null, null);
        if (zzqmVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzqmVar2);
        return zzqmVar2;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static zzqr m41936ixm() {
        return zzry.m42027RSAaYb();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final boolean m41937YbLdHgwGPDjtfZsN(zzqm zzqmVar, boolean z) {
        byte bByteValue = ((Byte) zzqmVar.mo41637puWeUzyhK(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo42007lCixm = zzrx.m42025zyhKqkFVOX().m42026EcrQTnpuWeUzy(zzqmVar.getClass()).mo42007lCixm(zzqmVar);
        if (z) {
            zzqmVar.mo41637puWeUzyhK(2, true != zMo42007lCixm ? null : zzqmVar, null);
        }
        return zMo42007lCixm;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static Object m41938xm(zzrq zzrqVar, String str, Object[] objArr) {
        return new zzrz(zzrqVar, str, objArr);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static zzqq m41939OXoBRSAaYbL() {
        return zzqn.m41954jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static void m41941hKqkFVOX(Class cls, zzqm zzqmVar) {
        zzqmVar.m41950AaYbLdHgwGPDjtfZ();
        zzb.put(cls, zzqmVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzrx.m42025zyhKqkFVOX().m42026EcrQTnpuWeUzy(getClass()).mo42017jtfZsNJMlC(this, (zzqm) obj);
    }

    public final int hashCode() {
        if (m41951jtfZsNJMlC()) {
            return m41942DjtfZs();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iM41942DjtfZs = m41942DjtfZs();
        this.zza = iM41942DjtfZs;
        return iM41942DjtfZs;
    }

    public final String toString() {
        return zzrs.m41992zyhKqkFVOX(this, super.toString());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int m41942DjtfZs() {
        return zzrx.m42025zyhKqkFVOX().m42026EcrQTnpuWeUzy(getClass()).mo42004EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m41943RSAaYb(int i) {
        this.zzd = (this.zzd & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) | Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrr
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final boolean mo41929EcrQTnpuWeU() {
        return m41937YbLdHgwGPDjtfZsN(this, true);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrr
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ zzrq mo41944lCixm() {
        return (zzqm) mo41637puWeUzyhK(6, null, null);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m41945sNJMlCixm() {
        zzrx.m42025zyhKqkFVOX().m42026EcrQTnpuWeUzy(getClass()).mo42019qkFVOXoBRSAaY(this);
        m41950AaYbLdHgwGPDjtfZ();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final /* synthetic */ zzrp mo41946DjtfZsNJMl() {
        return (zzqj) mo41637puWeUzyhK(5, null, null);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzqj m41947qkFVOXoB() {
        return (zzqj) mo41637puWeUzyhK(5, null, null);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpa
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final int mo41797ixm(zzsa zzsaVar) {
        if (m41951jtfZsNJMlC()) {
            int iMo42005RSAaYb = zzsaVar.mo42005RSAaYb(this);
            if (iMo42005RSAaYb >= 0) {
                return iMo42005RSAaYb;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iMo42005RSAaYb);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iMo42005RSAaYb2 = zzsaVar.mo42005RSAaYb(this);
        if (iMo42005RSAaYb2 >= 0) {
            this.zzd = (this.zzd & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) | iMo42005RSAaYb2;
            return iMo42005RSAaYb2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iMo42005RSAaYb2);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public abstract Object mo41637puWeUzyhK(int i, Object obj, Object obj2);

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo41948zyhKqkFVOX(zzpv zzpvVar) {
        zzrx.m42025zyhKqkFVOX().m42026EcrQTnpuWeUzy(getClass()).mo42013puWeUzyhK(this, zzpw.m41855ixm(zzpvVar));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int mo41949zyhKq() {
        if (m41951jtfZsNJMlC()) {
            int iM41952qkFVOXoBRSAaY = m41952qkFVOXoBRSAaY(null);
            if (iM41952qkFVOXoBRSAaY >= 0) {
                return iM41952qkFVOXoBRSAaY;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iM41952qkFVOXoBRSAaY);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iM41952qkFVOXoBRSAaY2 = m41952qkFVOXoBRSAaY(null);
        if (iM41952qkFVOXoBRSAaY2 >= 0) {
            this.zzd = (this.zzd & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) | iM41952qkFVOXoBRSAaY2;
            return iM41952qkFVOXoBRSAaY2;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + iM41952qkFVOXoBRSAaY2);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m41950AaYbLdHgwGPDjtfZ() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m41951jtfZsNJMlC() {
        return (this.zzd & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m41952qkFVOXoBRSAaY(zzsa zzsaVar) {
        return zzrx.m42025zyhKqkFVOX().m42026EcrQTnpuWeUzy(getClass()).mo42005RSAaYb(this);
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzqm m41953zyhKqkFVOX() {
        return (zzqm) mo41637puWeUzyhK(4, null, null);
    }
}
