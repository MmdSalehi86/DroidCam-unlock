package com.dev47apps.obsdroidcam;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㚹aᾴêᔉãᲅæᜪYᚷÐ㔡bᰡÓㆂLᘭdᣡH㱙ìⶒgᲭw, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2183aYbLdHgw extends AbstractC1873x50078864 {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㚹aᾴêᔉãᲅæᜪYᚷÐ㔡bᰡÓㆂLᘭdᣡH㱙ìⶒgᲭw$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX implements InterfaceC1342vh {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ Iterable f22811zyhKqkFVOX;

        public zyhKqkFVOX(Iterable iterable) {
            this.f22811zyhKqkFVOX = iterable;
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC1342vh
        public Iterator iterator() {
            return this.f22811zyhKqkFVOX.iterator();
        }
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static Object m25141vIEcrQTnpuWeU(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        if (iterable instanceof List) {
            return m25146((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object next = it.next();
        if (it.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return next;
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static final Collection m25142RSAaYbLdHg(Iterable iterable, Collection collection) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        N.m18278jtfZsNJMlC(collection, "destination");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
        return collection;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public static final List m25143hKqkFVOXoB(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        return iterable instanceof Collection ? m25178jtfZsNJMl((Collection) iterable) : (List) m25142RSAaYbLdHg(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static boolean m25144lCixm(Iterable iterable, Object obj) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        if (iterable instanceof Collection) {
            return ((Collection) iterable).contains(obj);
        }
        return m25173VOXoBRSAaYb(iterable, obj) >= 0;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static List m25145EcrQTnpuW(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24802EcrQTnpuWeU(m25143hKqkFVOXoB(iterable));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        if (size != 1) {
            return m25178jtfZsNJMl(collection);
        }
        return AbstractC1959MlCi.m24248RSAaYb(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static final Object m25146(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        int size = list.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        }
        if (size == 1) {
            return list.get(0);
        }
        throw new IllegalArgumentException("List has more than one element.");
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static Set m25147x30d4d93a(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        return iterable instanceof Collection ? new LinkedHashSet((Collection) iterable) : (Set) m25142RSAaYbLdHg(iterable, new LinkedHashSet());
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static Object m25148xb13f1487(List list, int i) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static boolean[] m25149Cixm(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "<this>");
        boolean[] zArr = new boolean[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            zArr[i] = ((Boolean) it.next()).booleanValue();
            i++;
        }
        return zArr;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static Object m25150OXoBRS(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static Set m25151AaYbLdH(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        if (!(iterable instanceof Collection)) {
            return AbstractC0670gi.m20366ixm((Set) m25142RSAaYbLdHg(iterable, new LinkedHashSet()));
        }
        Collection collection = (Collection) iterable;
        int size = collection.size();
        if (size == 0) {
            return AbstractC0670gi.m20364EcrQTnpuWeUzy();
        }
        if (size != 1) {
            return (Set) m25142RSAaYbLdHg(iterable, new LinkedHashSet(U4.m18932EcrQTnpuWeUzy(collection.size())));
        }
        return AbstractC0625fi.m20303zyhKqkFVOX(iterable instanceof List ? ((List) iterable).get(0) : collection.iterator().next());
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static final Appendable m25152zyhKq(Iterable iterable, Appendable appendable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1907DjtfZs interfaceC1907DjtfZs) throws IOException {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        N.m18278jtfZsNJMlC(appendable, "buffer");
        N.m18278jtfZsNJMlC(charSequence, "separator");
        N.m18278jtfZsNJMlC(charSequence2, "prefix");
        N.m18278jtfZsNJMlC(charSequence3, "postfix");
        N.m18278jtfZsNJMlC(charSequence4, "truncated");
        appendable.append(charSequence2);
        int i2 = 0;
        for (Object obj : iterable) {
            i2++;
            if (i2 > 1) {
                appendable.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            Ck.m17203zyhKqkFVOX(appendable, obj, interfaceC1907DjtfZs);
        }
        if (i >= 0 && i2 > i) {
            appendable.append(charSequence4);
        }
        appendable.append(charSequence3);
        return appendable;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static List m25153EcrQTnpuWeU(List list, int i) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (i >= 0) {
            return m25159SAaYbLdH(list, AbstractC0218Fe.m17451EcrQTnpuWeUzy(list.size() - i, 0));
        }
        throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static Comparable m25154LdHgwGPDjtfZ(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        Iterator it = iterable.iterator();
        if (!it.hasNext()) {
            return null;
        }
        Comparable comparable = (Comparable) it.next();
        while (it.hasNext()) {
            Comparable comparable2 = (Comparable) it.next();
            if (comparable.compareTo(comparable2) > 0) {
                comparable = comparable2;
            }
        }
        return comparable;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final Collection m25155XoBRSAaYbLdHgw(Iterable iterable, Collection collection) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        N.m18278jtfZsNJMlC(collection, "destination");
        for (Object obj : iterable) {
            if (obj != null) {
                collection.add(obj);
            }
        }
        return collection;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static InterfaceC1342vh m25156zyhKqkFVO(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        return new zyhKqkFVOX(iterable);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static HashSet m25157kFVOXoBRSAaY(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        return (HashSet) m25142RSAaYbLdHg(iterable, new HashSet(U4.m18932EcrQTnpuWeUzy(RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable, 12))));
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final Object m25158eUzyhK(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        if (iterable instanceof List) {
            return m25162OXoBRSAa((List) iterable);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static List m25159SAaYbLdH(Iterable iterable, int i) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        if (iterable instanceof Collection) {
            if (i >= ((Collection) iterable).size()) {
                return m25145EcrQTnpuW(iterable);
            }
            if (i == 1) {
                return AbstractC1959MlCi.m24248RSAaYb(m25158eUzyhK(iterable));
            }
        }
        ArrayList arrayList = new ArrayList(i);
        Iterator it = iterable.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            arrayList.add(it.next());
            i2++;
            if (i2 == i) {
                break;
            }
        }
        return AbstractC2104HgwGPDjtfZsNJMl.m24802EcrQTnpuWeU(arrayList);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static List m25160ZsNJMlCixm(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        return m25145EcrQTnpuW(m25147x30d4d93a(iterable));
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static /* synthetic */ String m25161x6428a58a(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1907DjtfZs interfaceC1907DjtfZs, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        if ((i2 & 2) != 0) {
            charSequence2 = "";
        }
        if ((i2 & 4) != 0) {
            charSequence3 = "";
        }
        if ((i2 & 8) != 0) {
            i = -1;
        }
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        if ((i2 & 32) != 0) {
            interfaceC1907DjtfZs = null;
        }
        CharSequence charSequence5 = charSequence4;
        InterfaceC1907DjtfZs interfaceC1907DjtfZs2 = interfaceC1907DjtfZs;
        return m25174Cixm(iterable, charSequence, charSequence2, charSequence3, i, charSequence5, interfaceC1907DjtfZs2);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static Object m25162OXoBRSAa(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(0);
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public static Object m25164Cixm(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (list.size() == 1) {
            return list.get(0);
        }
        return null;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static int m25165sNJMlCixm(List list, Object obj) {
        N.m18278jtfZsNJMlC(list, "<this>");
        return list.indexOf(obj);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static List m25166Cixm(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        return (List) m25155XoBRSAaYbLdHgw(iterable, new ArrayList());
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static List m25167YbLdHgwG(Collection collection, Object obj) {
        N.m18278jtfZsNJMlC(collection, "<this>");
        ArrayList arrayList = new ArrayList(collection.size() + 1);
        arrayList.addAll(collection);
        arrayList.add(obj);
        return arrayList;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static Object m25168YbLdHgw(Iterable iterable) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        if (iterable instanceof List) {
            List list = (List) iterable;
            if (list.isEmpty()) {
                return null;
            }
            return list.get(0);
        }
        Iterator it = iterable.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static List m25169zyhK(List list, int i) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (i < 0) {
            throw new IllegalArgumentException(("Requested element count " + i + " is less than zero.").toString());
        }
        if (i == 0) {
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        int size = list.size();
        if (i >= size) {
            return m25145EcrQTnpuW(list);
        }
        if (i == 1) {
            return AbstractC1959MlCi.m24248RSAaYb(m25171ixm(list));
        }
        ArrayList arrayList = new ArrayList(i);
        if (list instanceof RandomAccess) {
            for (int i2 = size - i; i2 < size; i2++) {
                arrayList.add(list.get(i2));
            }
        } else {
            ListIterator listIterator = list.listIterator(size - i);
            while (listIterator.hasNext()) {
                arrayList.add(listIterator.next());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static List m25170MlCixm(Iterable iterable, Comparator comparator) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        N.m18278jtfZsNJMlC(comparator, "comparator");
        if (!(iterable instanceof Collection)) {
            List listM25143hKqkFVOXoB = m25143hKqkFVOXoB(iterable);
            AbstractC1738EcrQTnpuWeUzy.m23274sNJMlCixm(listM25143hKqkFVOXoB, comparator);
            return listM25143hKqkFVOXoB;
        }
        Collection collection = (Collection) iterable;
        if (collection.size() <= 1) {
            return m25145EcrQTnpuW(iterable);
        }
        Object[] array = collection.toArray(new Object[0]);
        AbstractC2188Cixm.m25233ixm(array, comparator);
        return AbstractC2188Cixm.m25234ixm(array);
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static Object m25171ixm(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list.get(AbstractC2104HgwGPDjtfZsNJMl.m24800DjtfZs(list));
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static int[] m25172JMlC(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "<this>");
        int[] iArr = new int[collection.size()];
        Iterator it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Number) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static final int m25173VOXoBRSAaYb(Iterable iterable, Object obj) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        if (iterable instanceof List) {
            return ((List) iterable).indexOf(obj);
        }
        int i = 0;
        for (Object obj2 : iterable) {
            if (i < 0) {
                AbstractC2104HgwGPDjtfZsNJMl.m24804DjtfZsNJMl();
            }
            if (N.m18265EcrQTnpuWeUzy(obj, obj2)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static final String m25174Cixm(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        N.m18278jtfZsNJMlC(charSequence, "separator");
        N.m18278jtfZsNJMlC(charSequence2, "prefix");
        N.m18278jtfZsNJMlC(charSequence3, "postfix");
        N.m18278jtfZsNJMlC(charSequence4, "truncated");
        return ((StringBuilder) m25152zyhKq(iterable, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, interfaceC1907DjtfZs)).toString();
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static Object m25175Cixm(List list) {
        N.m18278jtfZsNJMlC(list, "<this>");
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static List m25176tfZsNJMlCixm(Collection collection, Iterable iterable) {
        N.m18278jtfZsNJMlC(collection, "<this>");
        N.m18278jtfZsNJMlC(iterable, "elements");
        if (!(iterable instanceof Collection)) {
            ArrayList arrayList = new ArrayList(collection);
            AbstractC2273HgwGPDjt.m25433AaYbLdHgwGPDjtfZ(arrayList, iterable);
            return arrayList;
        }
        Collection collection2 = (Collection) iterable;
        ArrayList arrayList2 = new ArrayList(collection.size() + collection2.size());
        arrayList2.addAll(collection);
        arrayList2.addAll(collection2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static List m25177oBRSAaYb(Iterable iterable, Iterable iterable2) {
        N.m18278jtfZsNJMlC(iterable, "<this>");
        N.m18278jtfZsNJMlC(iterable2, "other");
        Iterator it = iterable.iterator();
        Iterator it2 = iterable2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable, 10), RSAaYbLdHgwGPDjtfZ.m24611ixm(iterable2, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList.add(AbstractC1393wn.m21734zyhKqkFVOX(it.next(), it2.next()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static List m25178jtfZsNJMl(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "<this>");
        return new ArrayList(collection);
    }
}
