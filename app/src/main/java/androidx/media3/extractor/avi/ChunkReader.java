package androidx.media3.extractor.avi;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.TrackOutput;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class ChunkReader {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f11972EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int[] f11973DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f11974RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f11975fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f11976lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f11977ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f11978puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final TrackOutput f11979zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public long[] f11980YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f11981jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f11982qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f11983oBRSAaY;

    public ChunkReader(int i, int i2, long j, int i3, TrackOutput trackOutput) {
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        Assertions.m8063zyhKqkFVOX(z);
        this.f11974RSAaYb = j;
        this.f11983oBRSAaY = i3;
        this.f11979zyhKqkFVOX = trackOutput;
        this.f11972EcrQTnpuWeUzy = m12251RSAaYb(i, i2 == 2 ? 1667497984 : 1651965952);
        this.f11977ixm = i2 == 2 ? m12251RSAaYb(i, 1650720768) : -1;
        this.f11980YbLdHgwGPDjtfZsN = new long[512];
        this.f11973DjtfZs = new int[512];
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static int m12251RSAaYb(int i, int i2) {
        return (((i % 10) + 48) << 8) | ((i / 10) + 48) | i2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m12252EcrQTnpuWeUzy(long j) {
        if (this.f11975fZsNJMl == this.f11973DjtfZs.length) {
            long[] jArr = this.f11980YbLdHgwGPDjtfZsN;
            this.f11980YbLdHgwGPDjtfZsN = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
            int[] iArr = this.f11973DjtfZs;
            this.f11973DjtfZs = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
        }
        long[] jArr2 = this.f11980YbLdHgwGPDjtfZsN;
        int i = this.f11975fZsNJMl;
        jArr2[i] = j;
        this.f11973DjtfZs[i] = this.f11976lCixm;
        this.f11975fZsNJMl = i + 1;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean m12253DjtfZs() {
        return Arrays.binarySearch(this.f11973DjtfZs, this.f11978puWeUzyhK) >= 0;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean m12254fZsNJMl(int i) {
        return this.f11972EcrQTnpuWeUzy == i || this.f11977ixm == i;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public SeekMap.SeekPoints m12255lCixm(long j) {
        int iM12264qkFVOXoBRSAaY = (int) (j / m12264qkFVOXoBRSAaY());
        int iM8408qkFVOXoBRSAaY = Util.m8408qkFVOXoBRSAaY(this.f11973DjtfZs, iM12264qkFVOXoBRSAaY, true, true);
        if (this.f11973DjtfZs[iM8408qkFVOXoBRSAaY] == iM12264qkFVOXoBRSAaY) {
            return new SeekMap.SeekPoints(m12259puWeUzyhK(iM8408qkFVOXoBRSAaY));
        }
        SeekPoint seekPointM12259puWeUzyhK = m12259puWeUzyhK(iM8408qkFVOXoBRSAaY);
        int i = iM8408qkFVOXoBRSAaY + 1;
        return i < this.f11980YbLdHgwGPDjtfZsN.length ? new SeekMap.SeekPoints(seekPointM12259puWeUzyhK, m12259puWeUzyhK(i)) : new SeekMap.SeekPoints(seekPointM12259puWeUzyhK);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m12256RSAaYbLdHgwGP(long j) {
        if (this.f11975fZsNJMl == 0) {
            this.f11978puWeUzyhK = 0;
        } else {
            this.f11978puWeUzyhK = this.f11973DjtfZs[Util.m8388puWeUzyhK(this.f11980YbLdHgwGPDjtfZsN, j, true, true)];
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean m12257qkFVOXoB(ExtractorInput extractorInput) {
        int i = this.f11982qkFVOXoBRSAaY;
        int iMo11067EcrQTnpuWeUzy = i - this.f11979zyhKqkFVOX.mo11067EcrQTnpuWeUzy(extractorInput, i, false);
        this.f11982qkFVOXoBRSAaY = iMo11067EcrQTnpuWeUzy;
        boolean z = iMo11067EcrQTnpuWeUzy == 0;
        if (z) {
            if (this.f11981jtfZsNJMlC > 0) {
                this.f11979zyhKqkFVOX.mo9274jtfZsNJMlC(m12263jtfZsNJMlC(), m12253DjtfZs() ? 1 : 0, this.f11981jtfZsNJMlC, 0, null);
            }
            m12260zyhKqkFVOX();
        }
        return z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m12258ixm() {
        this.f11980YbLdHgwGPDjtfZsN = Arrays.copyOf(this.f11980YbLdHgwGPDjtfZsN, this.f11975fZsNJMl);
        this.f11973DjtfZs = Arrays.copyOf(this.f11973DjtfZs, this.f11975fZsNJMl);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final SeekPoint m12259puWeUzyhK(int i) {
        return new SeekPoint(((long) this.f11973DjtfZs[i]) * m12264qkFVOXoBRSAaY(), this.f11980YbLdHgwGPDjtfZsN[i]);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m12260zyhKqkFVOX() {
        this.f11978puWeUzyhK++;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m12261YbLdHgwGPDjtfZsN() {
        this.f11976lCixm++;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m12262zyhKq(int i) {
        this.f11981jtfZsNJMlC = i;
        this.f11982qkFVOXoBRSAaY = i;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long m12263jtfZsNJMlC() {
        return m12265oBRSAaY(this.f11978puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long m12264qkFVOXoBRSAaY() {
        return m12265oBRSAaY(1);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long m12265oBRSAaY(int i) {
        return (this.f11974RSAaYb * ((long) i)) / ((long) this.f11983oBRSAaY);
    }
}
