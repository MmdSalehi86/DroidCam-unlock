package androidx.media3.extractor.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
final class TtmlNode {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f12904EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final HashMap f12905DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f12906RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final TtmlNode f12907fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String f12908lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public List f12909qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f12910ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final String f12911puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f12912zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final HashMap f12913YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final TtmlStyle f12914jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String[] f12915qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f12916oBRSAaY;

    public TtmlNode(String str, String str2, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str3, String str4, TtmlNode ttmlNode) {
        this.f12912zyhKqkFVOX = str;
        this.f12904EcrQTnpuWeUzy = str2;
        this.f12908lCixm = str4;
        this.f12914jtfZsNJMlC = ttmlStyle;
        this.f12915qkFVOXoBRSAaY = strArr;
        this.f12910ixm = str2 != null;
        this.f12906RSAaYb = j;
        this.f12916oBRSAaY = j2;
        this.f12911puWeUzyhK = (String) Assertions.m8066oBRSAaY(str3);
        this.f12907fZsNJMl = ttmlNode;
        this.f12913YbLdHgwGPDjtfZsN = new HashMap();
        this.f12905DjtfZs = new HashMap();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static TtmlNode m12960RSAaYb(String str) {
        return new TtmlNode(null, TtmlRenderUtil.m12991EcrQTnpuWeUzy(str), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static TtmlNode m12961ixm(String str, long j, long j2, TtmlStyle ttmlStyle, String[] strArr, String str2, String str3, TtmlNode ttmlNode) {
        return new TtmlNode(str, null, j, j2, ttmlStyle, strArr, str2, str3, ttmlNode);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static SpannableStringBuilder m12962YbLdHgwGPDjtfZsN(String str, Map map) {
        if (!map.containsKey(str)) {
            Cue.Builder builder = new Cue.Builder();
            builder.m8035RSAaYbLdHgwGP(new SpannableStringBuilder());
            map.put(str, builder);
        }
        return (SpannableStringBuilder) Assertions.m8066oBRSAaY(((Cue.Builder) map.get(str)).m8046oBRSAaY());
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m12963oBRSAaY(SpannableStringBuilder spannableStringBuilder) {
        for (DeleteTextSpan deleteTextSpan : (DeleteTextSpan[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), DeleteTextSpan.class)) {
            spannableStringBuilder.replace(spannableStringBuilder.getSpanStart(deleteTextSpan), spannableStringBuilder.getSpanEnd(deleteTextSpan), "");
        }
        for (int i = 0; i < spannableStringBuilder.length(); i++) {
            if (spannableStringBuilder.charAt(i) == ' ') {
                int i2 = i + 1;
                int i3 = i2;
                while (i3 < spannableStringBuilder.length() && spannableStringBuilder.charAt(i3) == ' ') {
                    i3++;
                }
                int i4 = i3 - i2;
                if (i4 > 0) {
                    spannableStringBuilder.delete(i, i4 + i);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(0) == ' ') {
            spannableStringBuilder.delete(0, 1);
        }
        for (int i5 = 0; i5 < spannableStringBuilder.length() - 1; i5++) {
            if (spannableStringBuilder.charAt(i5) == '\n') {
                int i6 = i5 + 1;
                if (spannableStringBuilder.charAt(i6) == ' ') {
                    spannableStringBuilder.delete(i6, i5 + 2);
                }
            }
        }
        if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) == ' ') {
            spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
        }
        for (int i7 = 0; i7 < spannableStringBuilder.length() - 1; i7++) {
            if (spannableStringBuilder.charAt(i7) == ' ') {
                int i8 = i7 + 1;
                if (spannableStringBuilder.charAt(i8) == '\n') {
                    spannableStringBuilder.delete(i7, i8);
                }
            }
        }
        if (spannableStringBuilder.length() <= 0 || spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
            return;
        }
        spannableStringBuilder.delete(spannableStringBuilder.length() - 1, spannableStringBuilder.length());
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m12964EcrQTnpuWeUzy(Map map, Cue.Builder builder, int i, int i2, int i3) {
        TtmlStyle ttmlStyleM12995jtfZsNJMlC = TtmlRenderUtil.m12995jtfZsNJMlC(this.f12914jtfZsNJMlC, this.f12915qkFVOXoBRSAaY, map);
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) builder.m8046oBRSAaY();
        if (spannableStringBuilder == null) {
            spannableStringBuilder = new SpannableStringBuilder();
            builder.m8035RSAaYbLdHgwGP(spannableStringBuilder);
        }
        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
        if (ttmlStyleM12995jtfZsNJMlC != null) {
            TtmlRenderUtil.m12994zyhKqkFVOX(spannableStringBuilder2, i, i2, ttmlStyleM12995jtfZsNJMlC, this.f12907fZsNJMl, map, i3);
            if ("p".equals(this.f12912zyhKqkFVOX)) {
                if (ttmlStyleM12995jtfZsNJMlC.m13022YbLdHgwGPDjtfZsN() != Float.MAX_VALUE) {
                    builder.m8036qkFVOXoB((ttmlStyleM12995jtfZsNJMlC.m13022YbLdHgwGPDjtfZsN() * (-90.0f)) / 100.0f);
                }
                if (ttmlStyleM12995jtfZsNJMlC.m13015qkFVOXoB() != null) {
                    builder.m8032EcrQTnpuWeU(ttmlStyleM12995jtfZsNJMlC.m13015qkFVOXoB());
                }
                if (ttmlStyleM12995jtfZsNJMlC.m13020puWeUzyhK() != null) {
                    builder.m8031fZsNJMl(ttmlStyleM12995jtfZsNJMlC.m13020puWeUzyhK());
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public String[] m12965DjtfZs() {
        return this.f12915qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long[] m12966fZsNJMl() {
        TreeSet treeSet = new TreeSet();
        int i = 0;
        m12968lCixm(treeSet, false);
        long[] jArr = new long[treeSet.size()];
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            jArr[i] = ((Long) it.next()).longValue();
            i++;
        }
        return jArr;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m12967EcrQTnpuWeU(long j, boolean z, String str, Map map) {
        this.f12913YbLdHgwGPDjtfZsN.clear();
        this.f12905DjtfZs.clear();
        if ("metadata".equals(this.f12912zyhKqkFVOX)) {
            return;
        }
        if (!"".equals(this.f12911puWeUzyhK)) {
            str = this.f12911puWeUzyhK;
        }
        String str2 = str;
        if (this.f12910ixm && z) {
            m12962YbLdHgwGPDjtfZsN(str2, map).append((CharSequence) Assertions.m8066oBRSAaY(this.f12904EcrQTnpuWeUzy));
            return;
        }
        if ("br".equals(this.f12912zyhKqkFVOX) && z) {
            m12962YbLdHgwGPDjtfZsN(str2, map).append('\n');
            return;
        }
        if (m12970qkFVOXoB(j)) {
            for (Map.Entry entry : map.entrySet()) {
                this.f12913YbLdHgwGPDjtfZsN.put((String) entry.getKey(), Integer.valueOf(((CharSequence) Assertions.m8066oBRSAaY(((Cue.Builder) entry.getValue()).m8046oBRSAaY())).length()));
            }
            boolean zEquals = "p".equals(this.f12912zyhKqkFVOX);
            int i = 0;
            while (i < m12975qkFVOXoBRSAaY()) {
                m12974jtfZsNJMlC(i).m12967EcrQTnpuWeU(j, z || zEquals, str2, map);
                i++;
                j = j;
                map = map;
            }
            Map map2 = map;
            if (zEquals) {
                TtmlRenderUtil.m12993ixm(m12962YbLdHgwGPDjtfZsN(str2, map2));
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                this.f12905DjtfZs.put((String) entry2.getKey(), Integer.valueOf(((CharSequence) Assertions.m8066oBRSAaY(((Cue.Builder) entry2.getValue()).m8046oBRSAaY())).length()));
            }
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m12968lCixm(TreeSet treeSet, boolean z) {
        boolean zEquals = "p".equals(this.f12912zyhKqkFVOX);
        boolean zEquals2 = "div".equals(this.f12912zyhKqkFVOX);
        if (z || zEquals || (zEquals2 && this.f12908lCixm != null)) {
            long j = this.f12906RSAaYb;
            if (j != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j));
            }
            long j2 = this.f12916oBRSAaY;
            if (j2 != -9223372036854775807L) {
                treeSet.add(Long.valueOf(j2));
            }
        }
        if (this.f12909qkFVOXoB == null) {
            return;
        }
        for (int i = 0; i < this.f12909qkFVOXoB.size(); i++) {
            ((TtmlNode) this.f12909qkFVOXoB.get(i)).m12968lCixm(treeSet, z || zEquals);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m12969RSAaYbLdHgwGP(long j, Map map, Map map2, String str, Map map3) {
        if (m12970qkFVOXoB(j)) {
            String str2 = "".equals(this.f12911puWeUzyhK) ? str : this.f12911puWeUzyhK;
            Iterator it = this.f12905DjtfZs.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                String str3 = (String) entry.getKey();
                int iIntValue = this.f12913YbLdHgwGPDjtfZsN.containsKey(str3) ? ((Integer) this.f12913YbLdHgwGPDjtfZsN.get(str3)).intValue() : 0;
                int iIntValue2 = ((Integer) entry.getValue()).intValue();
                if (iIntValue != iIntValue2) {
                    m12964EcrQTnpuWeUzy(map, (Cue.Builder) Assertions.m8066oBRSAaY((Cue.Builder) map3.get(str3)), iIntValue, iIntValue2, ((TtmlRegion) Assertions.m8066oBRSAaY((TtmlRegion) map2.get(str2))).f12933fZsNJMl);
                }
            }
            for (int i = 0; i < m12975qkFVOXoBRSAaY(); i++) {
                m12974jtfZsNJMlC(i).m12969RSAaYbLdHgwGP(j, map, map2, str2, map3);
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m12970qkFVOXoB(long j) {
        long j2 = this.f12906RSAaYb;
        if (j2 == -9223372036854775807L && this.f12916oBRSAaY == -9223372036854775807L) {
            return true;
        }
        if (j2 <= j && this.f12916oBRSAaY == -9223372036854775807L) {
            return true;
        }
        if (j2 != -9223372036854775807L || j >= this.f12916oBRSAaY) {
            return j2 <= j && j < this.f12916oBRSAaY;
        }
        return true;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public List m12971puWeUzyhK(long j, Map map, Map map2, Map map3) {
        ArrayList arrayList = new ArrayList();
        m12973zyhKq(j, this.f12911puWeUzyhK, arrayList);
        TreeMap treeMap = new TreeMap();
        m12967EcrQTnpuWeU(j, false, this.f12911puWeUzyhK, treeMap);
        m12969RSAaYbLdHgwGP(j, map, map2, this.f12911puWeUzyhK, treeMap);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair = (Pair) obj;
            String str = (String) map3.get(pair.second);
            if (str != null) {
                byte[] bArrDecode = Base64.decode(str, 0);
                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
                TtmlRegion ttmlRegion = (TtmlRegion) Assertions.m8066oBRSAaY((TtmlRegion) map2.get(pair.first));
                arrayList2.add(new Cue.Builder().m8042jtfZsNJMlC(bitmapDecodeByteArray).m8040YbLdHgwGPDjtfZsN(ttmlRegion.f12931EcrQTnpuWeUzy).m8029DjtfZs(0).m8038puWeUzyhK(ttmlRegion.f12935ixm, 0).m8033lCixm(ttmlRegion.f12940oBRSAaY).m8041zyhKq(ttmlRegion.f12938jtfZsNJMlC).m8043qkFVOXoBRSAaY(ttmlRegion.f12939qkFVOXoBRSAaY).m8044OXoBRSAaYbL(ttmlRegion.f12933fZsNJMl).m8039zyhKqkFVOX());
            }
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            TtmlRegion ttmlRegion2 = (TtmlRegion) Assertions.m8066oBRSAaY((TtmlRegion) map2.get(entry.getKey()));
            Cue.Builder builder = (Cue.Builder) entry.getValue();
            m12963oBRSAaY((SpannableStringBuilder) Assertions.m8066oBRSAaY(builder.m8046oBRSAaY()));
            builder.m8038puWeUzyhK(ttmlRegion2.f12935ixm, ttmlRegion2.f12932RSAaYb);
            builder.m8033lCixm(ttmlRegion2.f12940oBRSAaY);
            builder.m8040YbLdHgwGPDjtfZsN(ttmlRegion2.f12931EcrQTnpuWeUzy);
            builder.m8041zyhKq(ttmlRegion2.f12938jtfZsNJMlC);
            builder.m8045zyhKqkFVOX(ttmlRegion2.f12934lCixm, ttmlRegion2.f12936puWeUzyhK);
            builder.m8044OXoBRSAaYbL(ttmlRegion2.f12933fZsNJMl);
            arrayList2.add(builder.m8039zyhKqkFVOX());
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m12972zyhKqkFVOX(TtmlNode ttmlNode) {
        if (this.f12909qkFVOXoB == null) {
            this.f12909qkFVOXoB = new ArrayList();
        }
        this.f12909qkFVOXoB.add(ttmlNode);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m12973zyhKq(long j, String str, List list) {
        if (!"".equals(this.f12911puWeUzyhK)) {
            str = this.f12911puWeUzyhK;
        }
        if (m12970qkFVOXoB(j) && "div".equals(this.f12912zyhKqkFVOX) && this.f12908lCixm != null) {
            list.add(new Pair(str, this.f12908lCixm));
            return;
        }
        for (int i = 0; i < m12975qkFVOXoBRSAaY(); i++) {
            m12974jtfZsNJMlC(i).m12973zyhKq(j, str, list);
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public TtmlNode m12974jtfZsNJMlC(int i) {
        List list = this.f12909qkFVOXoB;
        if (list != null) {
            return (TtmlNode) list.get(i);
        }
        throw new IndexOutOfBoundsException();
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int m12975qkFVOXoBRSAaY() {
        List list = this.f12909qkFVOXoB;
        if (list == null) {
            return 0;
        }
        return list.size();
    }
}
