package com.google.android.gms.internal.measurement;

import androidx.coordinatorlayout.vvWU.tyUi;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.google.android.gms.internal.measurement.zzma;
import com.google.android.gms.internal.measurement.zzme;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzme<MessageType extends zzme<MessageType, BuilderType>, BuilderType extends zzma<MessageType, BuilderType>> extends zzkr<MessageType, BuilderType> {
    private static final Map zzd = new ConcurrentHashMap();
    private int zzb = -1;
    protected zzoi zzc = zzoi.m43579zyhKqkFVOX();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static zzmn m43399VOXoBRSAa(zzmn zzmnVar) {
        int size = zzmnVar.size();
        return zzmnVar.mo43254fZsNJMlCixm(size + size);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static Object m43400lCixm(zznl zznlVar, String str, Object[] objArr) {
        return new zznv(zznlVar, str, objArr);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static zzml m43401sNJMlCixm() {
        return zzmf.m43421RSAaYb();
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static zzme m43402DjtfZsNJMl(Class cls) {
        Map map = zzd;
        zzme zzmeVar = (zzme) map.get(cls);
        if (zzmeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzmeVar = (zzme) map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzmeVar != null) {
            return zzmeVar;
        }
        zzme zzmeVar2 = (zzme) ((zzme) zzoo.m43614puWeUzyhK(cls)).mo42404zyhKqkFVO(6, null, null);
        if (zzmeVar2 == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzmeVar2);
        return zzmeVar2;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static void m43403ixm(Class cls, zzme zzmeVar) {
        zzmeVar.m43410DjtfZs();
        zzd.put(cls, zzmeVar);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static zzmn m43404EcrQTnpuWeUz() {
        return zznu.m43517RSAaYb();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static zzmm m43406AaYbLdHgwGPDjtfZ() {
        return zzmz.m43445RSAaYb();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static Object m43407xm(Method method, Object obj, Object... objArr) {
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

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final boolean m43408jtfZsNJMlC(zzme zzmeVar, boolean z) {
        byte bByteValue = ((Byte) zzmeVar.mo42404zyhKqkFVO(1, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo43511oBRSAaY = zznt.m43515zyhKqkFVOX().m43516EcrQTnpuWeUzy(zzmeVar.getClass()).mo43511oBRSAaY(zzmeVar);
        if (z) {
            zzmeVar.mo42404zyhKqkFVO(2, true != zMo43511oBRSAaY ? null : zzmeVar, null);
        }
        return zMo43511oBRSAaY;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static zzmm m43409hKqkFVOX(zzmm zzmmVar) {
        int size = zzmmVar.size();
        return zzmmVar.mo43254fZsNJMlCixm(size + size);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zznt.m43515zyhKqkFVOX().m43516EcrQTnpuWeUzy(getClass()).mo43488fZsNJMl(this, (zzme) obj);
    }

    public final int hashCode() {
        if (m43416YbLdHgwGPDjtfZsN()) {
            return m43417zyhKq();
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iM43417zyhKq = m43417zyhKq();
        this.zza = iM43417zyhKq;
        return iM43417zyhKq;
    }

    public final String toString() {
        return zznn.m43470zyhKqkFVOX(this, super.toString());
    }

    @Override // com.google.android.gms.internal.measurement.zznl
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final /* synthetic */ zznk mo43229EcrQTnpuWeUzy() {
        return (zzma) mo42404zyhKqkFVO(5, null, null);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m43410DjtfZs() {
        this.zzb &= Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.measurement.zznm
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final boolean mo43390RSAaYb() {
        return m43408jtfZsNJMlC(this, true);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int m43411fZsNJMl(zznw zznwVar) {
        return zznt.m43515zyhKqkFVOX().m43516EcrQTnpuWeUzy(getClass()).mo43506jtfZsNJMlC(this);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final zzma m43412EcrQTnpuWeU() {
        return (zzma) mo42404zyhKqkFVO(5, null, null);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ */
    public abstract Object mo42404zyhKqkFVO(int i, Object obj, Object obj2);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m43413RSAaYbLdHgwGP() {
        zznt.m43515zyhKqkFVOX().m43516EcrQTnpuWeUzy(getClass()).mo43485EcrQTnpuWeUzy(this);
        m43410DjtfZs();
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzme m43414qkFVOXoB() {
        return (zzme) mo42404zyhKqkFVO(4, null, null);
    }

    @Override // com.google.android.gms.internal.measurement.zznl
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo43230ixm(zzll zzllVar) {
        zznt.m43515zyhKqkFVOX().m43516EcrQTnpuWeUzy(getClass()).mo43504ixm(this, zzlm.m43308YbLdHgw(zzllVar));
    }

    @Override // com.google.android.gms.internal.measurement.zznl
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int mo43415zyhKqkFVOX() {
        if (m43416YbLdHgwGPDjtfZsN()) {
            int iM43411fZsNJMl = m43411fZsNJMl(null);
            if (iM43411fZsNJMl >= 0) {
                return iM43411fZsNJMl;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(iM43411fZsNJMl).length() + 42);
            sb.append("serialized size must be non-negative, was ");
            sb.append(iM43411fZsNJMl);
            throw new IllegalStateException(sb.toString());
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iM43411fZsNJMl2 = m43411fZsNJMl(null);
        if (iM43411fZsNJMl2 >= 0) {
            this.zzb = (this.zzb & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) | iM43411fZsNJMl2;
            return iM43411fZsNJMl2;
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(iM43411fZsNJMl2).length() + 42);
        sb2.append("serialized size must be non-negative, was ");
        sb2.append(iM43411fZsNJMl2);
        throw new IllegalStateException(sb2.toString());
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean m43416YbLdHgwGPDjtfZsN() {
        return (this.zzb & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m43417zyhKq() {
        return zznt.m43515zyhKqkFVOX().m43516EcrQTnpuWeUzy(getClass()).mo43491lCixm(this);
    }

    @Override // com.google.android.gms.internal.measurement.zznm
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ zznl mo43418qkFVOXoBRSAaY() {
        return (zzme) mo42404zyhKqkFVO(6, null, null);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m43419OXoBRSAaYbL(int i) {
        this.zzb = (this.zzb & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) | Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final zzma m43420zyhKqkFVOX() {
        zzma zzmaVar = (zzma) mo42404zyhKqkFVO(5, null, null);
        zzmaVar.m43393lCixm(this);
        return zzmaVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final int mo43226puWeUzyhK(zznw zznwVar) {
        boolean zM43416YbLdHgwGPDjtfZsN = m43416YbLdHgwGPDjtfZsN();
        String str = tyUi.XmOTcaSQYycg;
        if (zM43416YbLdHgwGPDjtfZsN) {
            int iMo43506jtfZsNJMlC = zznwVar.mo43506jtfZsNJMlC(this);
            if (iMo43506jtfZsNJMlC >= 0) {
                return iMo43506jtfZsNJMlC;
            }
            StringBuilder sb = new StringBuilder(String.valueOf(iMo43506jtfZsNJMlC).length() + 42);
            sb.append(str);
            sb.append(iMo43506jtfZsNJMlC);
            throw new IllegalStateException(sb.toString());
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i == Integer.MAX_VALUE) {
            int iMo43506jtfZsNJMlC2 = zznwVar.mo43506jtfZsNJMlC(this);
            if (iMo43506jtfZsNJMlC2 >= 0) {
                this.zzb = (this.zzb & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) | iMo43506jtfZsNJMlC2;
                return iMo43506jtfZsNJMlC2;
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(iMo43506jtfZsNJMlC2).length() + 42);
            sb2.append(str);
            sb2.append(iMo43506jtfZsNJMlC2);
            throw new IllegalStateException(sb2.toString());
        }
        return i;
    }
}
