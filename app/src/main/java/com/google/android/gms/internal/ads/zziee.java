package com.google.android.gms.internal.ads;

import com.applovin.shadow.okio.internal.Buffer;
import com.google.android.gms.internal.ads.zzidy;
import com.google.android.gms.internal.ads.zziee;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zziee<MessageType extends zziee<MessageType, BuilderType>, BuilderType extends zzidy<MessageType, BuilderType>> extends zzicj<MessageType, BuilderType> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static final Map<Class<?>, zziee<?, ?>> zzd = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzc = -1;
    protected zzigu zzt = zzigu.m39832zyhKqkFVOX();

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static final boolean m39595vIEcrQTnpuWeU(zziee zzieeVar, boolean z) {
        byte bByteValue = ((Byte) zzieeVar.mo30285YbLdHgwG(zzied.GET_MEMOIZED_IS_INITIALIZED, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zMo39728puWeUzyhK = zzifz.m39740zyhKqkFVOX().m39741EcrQTnpuWeUzy(zzieeVar.getClass()).mo39728puWeUzyhK(zzieeVar);
        if (z) {
            zzieeVar.mo30285YbLdHgwG(zzied.SET_MEMOIZED_IS_INITIALIZED, true != zMo39728puWeUzyhK ? null : zzieeVar, null);
        }
        return zMo39728puWeUzyhK;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static zziee m39596lCixm(zziee zzieeVar, InputStream inputStream) throws zziet {
        zzide zzideVarM39405oBRSAaY = zzide.m39405oBRSAaY(inputStream, Buffer.SEGMENTING_THRESHOLD);
        zzido zzidoVar = zzido.f43381EcrQTnpuWeUzy;
        int i = zzicn.f43314zyhKqkFVOX;
        zziee zzieeVarM39598VOXoBRSAa = m39598VOXoBRSAa(zzieeVar, zzideVarM39405oBRSAaY, zzido.f43382ixm);
        m39606Cixm(zzieeVarM39598VOXoBRSAa);
        return zzieeVarM39598VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static zziee m39597(zziee zzieeVar, byte[] bArr, int i, int i2, zzido zzidoVar) throws zziet {
        if (i2 == 0) {
            return zzieeVar;
        }
        zziee zzieeVarM39631YbLdHgw = zzieeVar.m39631YbLdHgw();
        try {
            zzigh zzighVarM39741EcrQTnpuWeUzy = zzifz.m39740zyhKqkFVOX().m39741EcrQTnpuWeUzy(zzieeVarM39631YbLdHgw.getClass());
            zzighVarM39741EcrQTnpuWeUzy.mo39721qkFVOXoB(zzieeVarM39631YbLdHgw, bArr, i, i + i2, new zzico(zzidoVar));
            zzighVarM39741EcrQTnpuWeUzy.mo39735oBRSAaY(zzieeVarM39631YbLdHgw);
            return zzieeVarM39631YbLdHgw;
        } catch (zziet e) {
            if (e.m39650EcrQTnpuWeUzy()) {
                throw new zziet(e);
            }
            throw e;
        } catch (zzigs e2) {
            throw e2.m39818zyhKqkFVOX();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zziet) {
                throw ((zziet) e3.getCause());
            }
            throw new zziet(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static zziee m39598VOXoBRSAa(zziee zzieeVar, zzide zzideVar, zzido zzidoVar) throws zziet {
        zziee zzieeVarM39631YbLdHgw = zzieeVar.m39631YbLdHgw();
        try {
            zzigh zzighVarM39741EcrQTnpuWeUzy = zzifz.m39740zyhKqkFVOX().m39741EcrQTnpuWeUzy(zzieeVarM39631YbLdHgw.getClass());
            zzighVarM39741EcrQTnpuWeUzy.mo39730YbLdHgwGPDjtfZsN(zzieeVarM39631YbLdHgw, zzidf.m39410ixm(zzideVar), zzidoVar);
            zzighVarM39741EcrQTnpuWeUzy.mo39735oBRSAaY(zzieeVarM39631YbLdHgw);
            return zzieeVarM39631YbLdHgw;
        } catch (zziet e) {
            if (e.m39650EcrQTnpuWeUzy()) {
                throw new zziet(e);
            }
            throw e;
        } catch (zzigs e2) {
            throw e2.m39818zyhKqkFVOX();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zziet) {
                throw ((zziet) e3.getCause());
            }
            throw new zziet(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zziet) {
                throw ((zziet) e4.getCause());
            }
            throw e4;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static zziee m39600RSAaY(zziee zzieeVar, zzida zzidaVar) throws zziet {
        zzido zzidoVar = zzido.f43381EcrQTnpuWeUzy;
        int i = zzicn.f43314zyhKqkFVOX;
        zziee zzieeVarM39609LdHgwGPDjtfZsNJM = m39609LdHgwGPDjtfZsNJM(zzieeVar, zzidaVar, zzido.f43382ixm);
        m39606Cixm(zzieeVarM39609LdHgwGPDjtfZsNJM);
        return zzieeVarM39609LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static zziee m39601zyhKqkFVO(zziee zzieeVar, byte[] bArr, zzido zzidoVar) throws zziet {
        zziee zzieeVarM39597 = m39597(zzieeVar, bArr, 0, bArr.length, zzidoVar);
        m39606Cixm(zzieeVarM39597);
        return zzieeVarM39597;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static zziem m39602lCixm() {
        return zzief.m39638RSAaYb();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static zziee m39603ZsNJMlCixm(zziee zzieeVar, InputStream inputStream, zzido zzidoVar) throws zziet {
        zziee zzieeVarM39598VOXoBRSAa = m39598VOXoBRSAa(zzieeVar, zzide.m39405oBRSAaY(inputStream, Buffer.SEGMENTING_THRESHOLD), zzidoVar);
        m39606Cixm(zzieeVarM39598VOXoBRSAa);
        return zzieeVarM39598VOXoBRSAa;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static zziep m39604sNJMlCixm() {
        return zzifd.m39666jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static zziee m39605x6428a58a(Class cls) {
        Map<Class<?>, zziee<?, ?>> map = zzd;
        zziee<?, ?> zzieeVar = map.get(cls);
        if (zzieeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzieeVar = map.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzieeVar != null) {
            return zzieeVar;
        }
        zziee zzieeVarMo39618RSAaYb = ((zziee) zziha.m39870puWeUzyhK(cls)).mo39618RSAaYb();
        if (zzieeVarMo39618RSAaYb == null) {
            throw new IllegalStateException();
        }
        map.put(cls, zzieeVarMo39618RSAaYb);
        return zzieeVarMo39618RSAaYb;
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public static zziee m39606Cixm(zziee zzieeVar) throws zziet {
        if (zzieeVar == null || zzieeVar.mo39586ixm()) {
            return zzieeVar;
        }
        throw zzieeVar.m39287zyhKq().m39818zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static Object m39607ixm(Method method, Object obj, Object... objArr) {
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

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static zzieq m39608EcrQTnpuWeUz(zzieq zzieqVar) {
        int size = zzieqVar.size();
        return zzieqVar.mo39315YbLdHgw(size + size);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static zziee m39609LdHgwGPDjtfZsNJM(zziee zzieeVar, zzida zzidaVar, zzido zzidoVar) throws zziet {
        zziee zzieeVarM39610MlCixm = m39610MlCixm(zzieeVar, zzidaVar, zzidoVar);
        m39606Cixm(zzieeVarM39610MlCixm);
        return zzieeVarM39610MlCixm;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static zziee m39610MlCixm(zziee zzieeVar, zzida zzidaVar, zzido zzidoVar) throws zziet {
        zzide zzideVarMo39331xm = zzidaVar.mo39331xm();
        zziee zzieeVarM39598VOXoBRSAa = m39598VOXoBRSAa(zzieeVar, zzideVarMo39331xm, zzidoVar);
        zzideVarMo39331xm.mo39374qkFVOXoB(0);
        return zzieeVarM39598VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static void m39611ixm(Class cls, zziee zzieeVar) {
        zzieeVar.m39632OXoBRSAaYbL();
        zzd.put(cls, zzieeVar);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static zziep m39612AaYbLdHgwGPDjtfZ(zziep zziepVar) {
        int size = zziepVar.size();
        return zziepVar.mo39315YbLdHgw(size + size);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static zziem m39613xm(zziem zziemVar) {
        int size = zziemVar.size();
        return zziemVar.mo39315YbLdHgw(size + size);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static zziee m39614jtfZsNJMlC(zziee zzieeVar, byte[] bArr) throws zziet {
        int length = bArr.length;
        zzido zzidoVar = zzido.f43381EcrQTnpuWeUzy;
        int i = zzicn.f43314zyhKqkFVOX;
        zziee zzieeVarM39597 = m39597(zzieeVar, bArr, 0, length, zzido.f43382ixm);
        m39606Cixm(zzieeVarM39597);
        return zzieeVarM39597;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static Object m39615Cixm(zzifp zzifpVar, String str, Object[] objArr) {
        return new zzigb(zzifpVar, str, objArr);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static zzieq m39616hKqkFVOX() {
        return zziga.m39743RSAaYb();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzifz.m39740zyhKqkFVOX().m39741EcrQTnpuWeUzy(getClass()).mo39707fZsNJMl(this, (zziee) obj);
    }

    public int hashCode() {
        if (m39633zyhKqkFVOX()) {
            return m39620OXoBRS();
        }
        if (m39624XoBRSAaYbLdHgw()) {
            m39623EcrQTnpuWeU(m39620OXoBRS());
        }
        return m39626DjtfZsNJMl();
    }

    public String toString() {
        return zzifr.m39692zyhKqkFVOX(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzifp
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int mo39617EcrQTnpuWeUzy() {
        return mo39284qkFVOXoB(null);
    }

    @Override // com.google.android.gms.internal.ads.zzicj
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public void mo39281DjtfZs(int i) {
        if (i >= 0) {
            this.zzc = i | (this.zzc & Integer.MIN_VALUE);
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 42);
        sb.append("serialized size must be non-negative, was ");
        sb.append(i);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m39619xb13f1487() {
        zzifz.m39740zyhKqkFVOX().m39741EcrQTnpuWeUzy(getClass()).mo39735oBRSAaY(this);
        m39632OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final int m39620OXoBRS() {
        return zzifz.m39740zyhKqkFVOX().m39741EcrQTnpuWeUzy(getClass()).mo39710lCixm(this);
    }

    @Override // com.google.android.gms.internal.ads.zzifp
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzifx mo39621lCixm() {
        return (zzifx) mo30285YbLdHgwG(zzied.GET_PARSER, null, null);
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final zzidy m39622zyhKq() {
        zzidy zzidyVar = (zzidy) mo30285YbLdHgwG(zzied.NEW_BUILDER, null, null);
        zzidyVar.m39590jtfZsNJMlC(this);
        return zzidyVar;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m39623EcrQTnpuWeU(int i) {
        this.zzq = i;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean m39624XoBRSAaYbLdHgw() {
        return m39626DjtfZsNJMl() == 0;
    }

    @Override // com.google.android.gms.internal.ads.zzifq
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zziee mo39618RSAaYb() {
        return (zziee) mo30285YbLdHgwG(zzied.GET_DEFAULT_INSTANCE, null, null);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final int m39626DjtfZsNJMl() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzifp
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final zzidy mo39289puWeUzyhK() {
        return (zzidy) mo30285YbLdHgwG(zzied.NEW_BUILDER, null, null);
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m39628YbLdHgwGPDjtfZsN() {
        mo39281DjtfZs(Integer.MAX_VALUE);
    }

    @Override // com.google.android.gms.internal.ads.zzicj
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public int mo39284qkFVOXoB(zzigh zzighVar) {
        if (!m39633zyhKqkFVOX()) {
            if (mo39286YbLdHgwGPDjtfZsN() != Integer.MAX_VALUE) {
                return mo39286YbLdHgwGPDjtfZsN();
            }
            int iM39636tfZsNJMlCixm = m39636tfZsNJMlCixm(zzighVar);
            mo39281DjtfZs(iM39636tfZsNJMlCixm);
            return iM39636tfZsNJMlCixm;
        }
        int iM39636tfZsNJMlCixm2 = m39636tfZsNJMlCixm(zzighVar);
        if (iM39636tfZsNJMlCixm2 >= 0) {
            return iM39636tfZsNJMlCixm2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iM39636tfZsNJMlCixm2).length() + 42);
        sb.append("serialized size must be non-negative, was ");
        sb.append(iM39636tfZsNJMlCixm2);
        throw new IllegalStateException(sb.toString());
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final zzidy m39629sNJMlCixm(zziee zzieeVar) {
        zzidy zzidyVarM39634VOXoBRSAaYb = m39634VOXoBRSAaYb();
        zzidyVarM39634VOXoBRSAaYb.m39590jtfZsNJMlC(zzieeVar);
        return zzidyVarM39634VOXoBRSAaYb;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m39630Cixm() {
        this.zzq = 0;
    }

    @Override // com.google.android.gms.internal.ads.zzifq
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo39586ixm() {
        return m39595vIEcrQTnpuWeU(this, true);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public abstract Object mo30285YbLdHgwG(zzied zziedVar, Object obj, Object obj2);

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final zziee m39631YbLdHgw() {
        return (zziee) mo30285YbLdHgwG(zzied.NEW_MUTABLE_INSTANCE, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzicj
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final int mo39286YbLdHgwGPDjtfZsN() {
        return this.zzc & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzifp
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public void mo39290jtfZsNJMlC(zzidj zzidjVar) {
        zzifz.m39740zyhKqkFVOX().m39741EcrQTnpuWeUzy(getClass()).mo39706DjtfZs(this, zzidk.m39496YbLdHgwGPDjtfZsN(zzidjVar));
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m39632OXoBRSAaYbL() {
        this.zzc &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final boolean m39633zyhKqkFVOX() {
        return (this.zzc & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final zzidy m39634VOXoBRSAaYb() {
        return (zzidy) mo30285YbLdHgwG(zzied.NEW_BUILDER, null, null);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final Object m39635Cixm() {
        return mo30285YbLdHgwG(zzied.BUILD_MESSAGE_INFO, null, null);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final int m39636tfZsNJMlCixm(zzigh zzighVar) {
        if (zzighVar != null) {
            return zzighVar.mo39732jtfZsNJMlC(this);
        }
        return zzifz.m39740zyhKqkFVOX().m39741EcrQTnpuWeUzy(getClass()).mo39732jtfZsNJMlC(this);
    }
}
