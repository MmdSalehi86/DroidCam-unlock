package androidx.media3.extractor.text.ssa;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Consumer;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import androidx.media3.extractor.text.CuesWithTiming;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleParser;
import com.dev47apps.obsdroidcam.AbstractC2286hKqkFVOXoB;
import com.dev47apps.obsdroidcam.AbstractC2498yhKqkFVOX;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.Yk;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class SsaParser implements SubtitleParser {

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final Pattern f12857qkFVOXoBRSAaY = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SsaDialogueFormat f12858EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Map f12859RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f12860ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f12861zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public float f12862jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public float f12863oBRSAaY;

    public SsaParser() {
        this(null);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static Map m12926DjtfZs(ParsableByteArray parsableByteArray, Charset charset) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        SsaStyle.Format formatM12948zyhKqkFVOX = null;
        while (true) {
            String strM8253ixm = parsableByteArray.m8253ixm(charset);
            if (strM8253ixm == null || (parsableByteArray.m8258zyhKqkFVOX() != 0 && parsableByteArray.m8257puWeUzyhK(charset) == '[')) {
                break;
            }
            if (strM8253ixm.startsWith("Format:")) {
                formatM12948zyhKqkFVOX = SsaStyle.Format.m12948zyhKqkFVOX(strM8253ixm);
            } else if (strM8253ixm.startsWith("Style:")) {
                if (formatM12948zyhKqkFVOX == null) {
                    Log.m8166puWeUzyhK("SsaParser", "Skipping 'Style:' line before 'Format:' line: " + strM8253ixm);
                } else {
                    SsaStyle ssaStyleM12939EcrQTnpuWeUzy = SsaStyle.m12939EcrQTnpuWeUzy(strM8253ixm, formatM12948zyhKqkFVOX);
                    if (ssaStyleM12939EcrQTnpuWeUzy != null) {
                        linkedHashMap.put(ssaStyleM12939EcrQTnpuWeUzy.f12870zyhKqkFVOX, ssaStyleM12939EcrQTnpuWeUzy);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m12927RSAaYb(long j, List list, List list2) {
        int i;
        int size = list.size() - 1;
        while (true) {
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
            size--;
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i - 1)));
        return i;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static Layout.Alignment m12928EcrQTnpuWeU(int i) {
        switch (i) {
            case -1:
                return null;
            case 0:
            default:
                Log.m8166puWeUzyhK("SsaParser", "Unknown alignment: " + i);
                return null;
            case 1:
            case 4:
            case 7:
                return Layout.Alignment.ALIGN_NORMAL;
            case 2:
            case 5:
            case 8:
                return Layout.Alignment.ALIGN_CENTER;
            case 3:
            case 6:
            case 9:
                return Layout.Alignment.ALIGN_OPPOSITE;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static int m12929RSAaYbLdHgwGP(int i) {
        switch (i) {
            case -1:
                return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            case 0:
            default:
                Log.m8166puWeUzyhK("SsaParser", "Unknown alignment: " + i);
                return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            case 1:
            case 4:
            case 7:
                return 0;
            case 2:
            case 5:
            case 8:
                return 1;
            case 3:
            case 6:
            case 9:
                return 2;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static long m12930qkFVOXoB(String str) {
        Matcher matcher = f12857qkFVOXoBRSAaY.matcher(str.trim());
        if (matcher.matches()) {
            return (Long.parseLong((String) Util.m8338lCixm(matcher.group(1))) * 3600000000L) + (Long.parseLong((String) Util.m8338lCixm(matcher.group(2))) * 60000000) + (Long.parseLong((String) Util.m8338lCixm(matcher.group(3))) * 1000000) + (Long.parseLong((String) Util.m8338lCixm(matcher.group(4))) * 10000);
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static int m12931zyhKq(int i) {
        switch (i) {
            case -1:
                return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            case 0:
            default:
                Log.m8166puWeUzyhK("SsaParser", "Unknown alignment: " + i);
                return BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            case 1:
            case 2:
            case 3:
                return 2;
            case 4:
            case 5:
            case 6:
                return 1;
            case 7:
            case 8:
            case 9:
                return 0;
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static Cue m12932jtfZsNJMlC(String str, SsaStyle ssaStyle, SsaStyle.Overrides overrides, float f, float f2) {
        SpannableString spannableString = new SpannableString(str);
        Cue.Builder builderM8035RSAaYbLdHgwGP = new Cue.Builder().m8035RSAaYbLdHgwGP(spannableString);
        if (ssaStyle != null) {
            if (ssaStyle.f12868ixm != null) {
                spannableString.setSpan(new ForegroundColorSpan(ssaStyle.f12868ixm.intValue()), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f12866fZsNJMl == 3 && ssaStyle.f12865RSAaYb != null) {
                spannableString.setSpan(new BackgroundColorSpan(ssaStyle.f12865RSAaYb.intValue()), 0, spannableString.length(), 33);
            }
            float f3 = ssaStyle.f12873oBRSAaY;
            if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                builderM8035RSAaYbLdHgwGP.m8045zyhKqkFVOX(f3 / f2, 1);
            }
            boolean z = ssaStyle.f12871jtfZsNJMlC;
            if (z && ssaStyle.f12872qkFVOXoBRSAaY) {
                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
            } else if (z) {
                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
            } else if (ssaStyle.f12872qkFVOXoBRSAaY) {
                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f12869puWeUzyhK) {
                spannableString.setSpan(new UnderlineSpan(), 0, spannableString.length(), 33);
            }
            if (ssaStyle.f12867lCixm) {
                spannableString.setSpan(new StrikethroughSpan(), 0, spannableString.length(), 33);
            }
        }
        int i = overrides.f12890zyhKqkFVOX;
        if (i == -1) {
            i = ssaStyle != null ? ssaStyle.f12864EcrQTnpuWeUzy : -1;
        }
        builderM8035RSAaYbLdHgwGP.m8032EcrQTnpuWeU(m12928EcrQTnpuWeU(i)).m8029DjtfZs(m12929RSAaYbLdHgwGP(i)).m8033lCixm(m12931zyhKq(i));
        PointF pointF = overrides.f12889EcrQTnpuWeUzy;
        if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
            builderM8035RSAaYbLdHgwGP.m8040YbLdHgwGPDjtfZsN(m12933oBRSAaY(builderM8035RSAaYbLdHgwGP.m8030RSAaYb()));
            builderM8035RSAaYbLdHgwGP.m8038puWeUzyhK(m12933oBRSAaY(builderM8035RSAaYbLdHgwGP.m8037ixm()), 0);
        } else {
            builderM8035RSAaYbLdHgwGP.m8040YbLdHgwGPDjtfZsN(pointF.x / f);
            builderM8035RSAaYbLdHgwGP.m8038puWeUzyhK(overrides.f12889EcrQTnpuWeUzy.y / f2, 0);
        }
        return builderM8035RSAaYbLdHgwGP.m8039zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static float m12933oBRSAaY(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    public /* synthetic */ void reset() {
        Yk.m19416EcrQTnpuWeUzy(this);
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Subtitle mo12792EcrQTnpuWeUzy(byte[] bArr, int i, int i2) {
        return Yk.m19417zyhKqkFVOX(this, bArr, i, i2);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m12935lCixm(ParsableByteArray parsableByteArray, List list, List list2, Charset charset) {
        SsaDialogueFormat ssaDialogueFormatM12925zyhKqkFVOX = this.f12861zyhKqkFVOX ? this.f12858EcrQTnpuWeUzy : null;
        while (true) {
            String strM8253ixm = parsableByteArray.m8253ixm(charset);
            if (strM8253ixm == null) {
                return;
            }
            if (strM8253ixm.startsWith("Format:")) {
                ssaDialogueFormatM12925zyhKqkFVOX = SsaDialogueFormat.m12925zyhKqkFVOX(strM8253ixm);
            } else if (strM8253ixm.startsWith("Dialogue:")) {
                if (ssaDialogueFormatM12925zyhKqkFVOX == null) {
                    Log.m8166puWeUzyhK("SsaParser", "Skipping dialogue line before complete format: " + strM8253ixm);
                } else {
                    m12936puWeUzyhK(strM8253ixm, ssaDialogueFormatM12925zyhKqkFVOX, list, list2);
                }
            }
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public int mo12793ixm() {
        return 1;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m12936puWeUzyhK(String str, SsaDialogueFormat ssaDialogueFormat, List list, List list2) {
        int i;
        Assertions.m8063zyhKqkFVOX(str.startsWith("Dialogue:"));
        String[] strArrSplit = str.substring(9).split(",", ssaDialogueFormat.f12856oBRSAaY);
        if (strArrSplit.length != ssaDialogueFormat.f12856oBRSAaY) {
            Log.m8166puWeUzyhK("SsaParser", "Skipping dialogue line with fewer columns than format: " + str);
            return;
        }
        long jM12930qkFVOXoB = m12930qkFVOXoB(strArrSplit[ssaDialogueFormat.f12855zyhKqkFVOX]);
        if (jM12930qkFVOXoB == -9223372036854775807L) {
            Log.m8166puWeUzyhK("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        long jM12930qkFVOXoB2 = m12930qkFVOXoB(strArrSplit[ssaDialogueFormat.f12852EcrQTnpuWeUzy]);
        if (jM12930qkFVOXoB2 == -9223372036854775807L) {
            Log.m8166puWeUzyhK("SsaParser", "Skipping invalid timing: " + str);
            return;
        }
        Map map = this.f12859RSAaYb;
        SsaStyle ssaStyle = (map == null || (i = ssaDialogueFormat.f12854ixm) == -1) ? null : (SsaStyle) map.get(strArrSplit[i].trim());
        String str2 = strArrSplit[ssaDialogueFormat.f12853RSAaYb];
        Cue cueM12932jtfZsNJMlC = m12932jtfZsNJMlC(SsaStyle.Overrides.m12950RSAaYb(str2).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "), ssaStyle, SsaStyle.Overrides.m12949EcrQTnpuWeUzy(str2), this.f12863oBRSAaY, this.f12862jtfZsNJMlC);
        int iM12927RSAaYb = m12927RSAaYb(jM12930qkFVOXoB2, list2, list);
        for (int iM12927RSAaYb2 = m12927RSAaYb(jM12930qkFVOXoB, list2, list); iM12927RSAaYb2 < iM12927RSAaYb; iM12927RSAaYb2++) {
            ((List) list.get(iM12927RSAaYb2)).add(cueM12932jtfZsNJMlC);
        }
    }

    @Override // androidx.media3.extractor.text.SubtitleParser
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo12794zyhKqkFVOX(byte[] bArr, int i, int i2, SubtitleParser.OutputOptions outputOptions, Consumer consumer) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        this.f12860ixm.m8248YbLdHgwGPDjtfZsN(bArr, i + i2);
        this.f12860ixm.m8246x6428a58a(i);
        Charset charsetM12938qkFVOXoBRSAaY = m12938qkFVOXoBRSAaY(this.f12860ixm);
        if (!this.f12861zyhKqkFVOX) {
            m12934fZsNJMl(this.f12860ixm, charsetM12938qkFVOXoBRSAaY);
        }
        m12935lCixm(this.f12860ixm, arrayList, arrayList2, charsetM12938qkFVOXoBRSAaY);
        ArrayList arrayList3 = (outputOptions.f12669zyhKqkFVOX == -9223372036854775807L || !outputOptions.f12668EcrQTnpuWeUzy) ? null : new ArrayList();
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            List list = (List) arrayList.get(i4);
            if (!list.isEmpty() || i4 == 0) {
                if (i4 == arrayList.size() - 1) {
                    throw new IllegalStateException();
                }
                long jLongValue = ((Long) arrayList2.get(i4)).longValue();
                long jLongValue2 = ((Long) arrayList2.get(i4 + 1)).longValue() - ((Long) arrayList2.get(i4)).longValue();
                long j = outputOptions.f12669zyhKqkFVOX;
                if (j == -9223372036854775807L || jLongValue >= j) {
                    consumer.accept(new CuesWithTiming(list, jLongValue, jLongValue2));
                } else if (arrayList3 != null) {
                    arrayList3.add(new CuesWithTiming(list, jLongValue, jLongValue2));
                }
            }
        }
        if (arrayList3 != null) {
            int size = arrayList3.size();
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                consumer.accept((CuesWithTiming) obj);
            }
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m12937YbLdHgwGPDjtfZsN(ParsableByteArray parsableByteArray, Charset charset) {
        while (true) {
            String strM8253ixm = parsableByteArray.m8253ixm(charset);
            if (strM8253ixm == null) {
                return;
            }
            if (parsableByteArray.m8258zyhKqkFVOX() != 0 && parsableByteArray.m8257puWeUzyhK(charset) == '[') {
                return;
            }
            String[] strArrSplit = strM8253ixm.split(":");
            if (strArrSplit.length == 2) {
                String strM25456oBRSAaY = AbstractC2286hKqkFVOXoB.m25456oBRSAaY(strArrSplit[0].trim());
                strM25456oBRSAaY.getClass();
                if (strM25456oBRSAaY.equals("playresx")) {
                    this.f12863oBRSAaY = Float.parseFloat(strArrSplit[1].trim());
                } else if (strM25456oBRSAaY.equals("playresy")) {
                    try {
                        this.f12862jtfZsNJMlC = Float.parseFloat(strArrSplit[1].trim());
                    } catch (NumberFormatException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Charset m12938qkFVOXoBRSAaY(ParsableByteArray parsableByteArray) {
        Charset charsetM8270VOXoBRSAaYb = parsableByteArray.m8270VOXoBRSAaYb();
        return charsetM8270VOXoBRSAaYb != null ? charsetM8270VOXoBRSAaYb : AbstractC2498yhKqkFVOX.f23469ixm;
    }

    public SsaParser(List list) {
        this.f12863oBRSAaY = -3.4028235E38f;
        this.f12862jtfZsNJMlC = -3.4028235E38f;
        this.f12860ixm = new ParsableByteArray();
        if (list == null || list.isEmpty()) {
            this.f12861zyhKqkFVOX = false;
            this.f12858EcrQTnpuWeUzy = null;
            return;
        }
        this.f12861zyhKqkFVOX = true;
        String strM8376Cixm = Util.m8376Cixm((byte[]) list.get(0));
        Assertions.m8063zyhKqkFVOX(strM8376Cixm.startsWith("Format:"));
        this.f12858EcrQTnpuWeUzy = (SsaDialogueFormat) Assertions.m8066oBRSAaY(SsaDialogueFormat.m12925zyhKqkFVOX(strM8376Cixm));
        m12934fZsNJMl(new ParsableByteArray((byte[]) list.get(1)), AbstractC2498yhKqkFVOX.f23469ixm);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m12934fZsNJMl(ParsableByteArray parsableByteArray, Charset charset) {
        while (true) {
            String strM8253ixm = parsableByteArray.m8253ixm(charset);
            if (strM8253ixm != null) {
                if ("[Script Info]".equalsIgnoreCase(strM8253ixm)) {
                    m12937YbLdHgwGPDjtfZsN(parsableByteArray, charset);
                } else if (xcsxTCsNzokgj.sdVbLDAndLlNWo.equalsIgnoreCase(strM8253ixm)) {
                    this.f12859RSAaYb = m12926DjtfZs(parsableByteArray, charset);
                } else if ("[V4 Styles]".equalsIgnoreCase(strM8253ixm)) {
                    Log.m8168jtfZsNJMlC("SsaParser", "[V4 Styles] are not supported");
                } else if ("[Events]".equalsIgnoreCase(strM8253ixm)) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
