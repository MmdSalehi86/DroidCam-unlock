package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class BidiFormatter {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final TextDirectionHeuristicCompat f5190RSAaYb;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final BidiFormatter f5191puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String f5192jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static final BidiFormatter f5193qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final String f5194oBRSAaY;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f5195EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final TextDirectionHeuristicCompat f5196ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final boolean f5197zyhKqkFVOX;

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f5198EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public TextDirectionHeuristicCompat f5199ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f5200zyhKqkFVOX;

        public Builder() {
            m4672ixm(BidiFormatter.m4663oBRSAaY(Locale.getDefault()));
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static BidiFormatter m4671EcrQTnpuWeUzy(boolean z) {
            return z ? BidiFormatter.f5191puWeUzyhK : BidiFormatter.f5193qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m4672ixm(boolean z) {
            this.f5200zyhKqkFVOX = z;
            this.f5199ixm = BidiFormatter.f5190RSAaYb;
            this.f5198EcrQTnpuWeUzy = 2;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public BidiFormatter m4673zyhKqkFVOX() {
            return (this.f5198EcrQTnpuWeUzy == 2 && this.f5199ixm == BidiFormatter.f5190RSAaYb) ? m4671EcrQTnpuWeUzy(this.f5200zyhKqkFVOX) : new BidiFormatter(this.f5200zyhKqkFVOX, this.f5198EcrQTnpuWeUzy, this.f5199ixm);
        }
    }

    public static class DirectionalityEstimator {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final byte[] f5201jtfZsNJMlC = new byte[1792];

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f5202EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f5203RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f5204ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final CharSequence f5205zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public char f5206oBRSAaY;

        static {
            for (int i = 0; i < 1792; i++) {
                f5201jtfZsNJMlC[i] = Character.getDirectionality(i);
            }
        }

        public DirectionalityEstimator(CharSequence charSequence, boolean z) {
            this.f5205zyhKqkFVOX = charSequence;
            this.f5202EcrQTnpuWeUzy = z;
            this.f5204ixm = charSequence.length();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static byte m4674ixm(char c) {
            return c < 1792 ? f5201jtfZsNJMlC[c] : Character.getDirectionality(c);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public byte m4675EcrQTnpuWeUzy() {
            char cCharAt = this.f5205zyhKqkFVOX.charAt(this.f5203RSAaYb);
            this.f5206oBRSAaY = cCharAt;
            if (Character.isHighSurrogate(cCharAt)) {
                int iCodePointAt = Character.codePointAt(this.f5205zyhKqkFVOX, this.f5203RSAaYb);
                this.f5203RSAaYb += Character.charCount(iCodePointAt);
                return Character.getDirectionality(iCodePointAt);
            }
            this.f5203RSAaYb++;
            byte bM4674ixm = m4674ixm(this.f5206oBRSAaY);
            if (!this.f5202EcrQTnpuWeUzy) {
                return bM4674ixm;
            }
            char c = this.f5206oBRSAaY;
            if (c == '<') {
                return m4677lCixm();
            }
            return c == '&' ? m4681qkFVOXoBRSAaY() : bM4674ixm;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m4676RSAaYb() {
            this.f5203RSAaYb = 0;
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            while (this.f5203RSAaYb < this.f5204ixm && i == 0) {
                byte bM4675EcrQTnpuWeUzy = m4675EcrQTnpuWeUzy();
                if (bM4675EcrQTnpuWeUzy != 0) {
                    if (bM4675EcrQTnpuWeUzy == 1 || bM4675EcrQTnpuWeUzy == 2) {
                        if (i3 == 0) {
                            return 1;
                        }
                    } else if (bM4675EcrQTnpuWeUzy != 9) {
                        switch (bM4675EcrQTnpuWeUzy) {
                            case 14:
                            case 15:
                                i3++;
                                i2 = -1;
                                continue;
                            case 16:
                            case 17:
                                i3++;
                                i2 = 1;
                                continue;
                            case 18:
                                i3--;
                                i2 = 0;
                                continue;
                        }
                    }
                } else if (i3 == 0) {
                    return -1;
                }
                i = i3;
            }
            if (i == 0) {
                return 0;
            }
            if (i2 != 0) {
                return i2;
            }
            while (this.f5203RSAaYb > 0) {
                switch (m4679zyhKqkFVOX()) {
                    case 14:
                    case 15:
                        if (i == i3) {
                            return -1;
                        }
                        break;
                    case 16:
                    case 17:
                        if (i == i3) {
                            return 1;
                        }
                        break;
                    case 18:
                        i3++;
                        continue;
                    default:
                        continue;
                }
                i3--;
            }
            return 0;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final byte m4677lCixm() {
            char cCharAt;
            int i = this.f5203RSAaYb;
            while (true) {
                int i2 = this.f5203RSAaYb;
                if (i2 >= this.f5204ixm) {
                    this.f5203RSAaYb = i;
                    this.f5206oBRSAaY = '<';
                    return (byte) 13;
                }
                CharSequence charSequence = this.f5205zyhKqkFVOX;
                this.f5203RSAaYb = i2 + 1;
                char cCharAt2 = charSequence.charAt(i2);
                this.f5206oBRSAaY = cCharAt2;
                if (cCharAt2 == '>') {
                    return (byte) 12;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i3 = this.f5203RSAaYb;
                        if (i3 >= this.f5204ixm) {
                            break;
                        }
                        CharSequence charSequence2 = this.f5205zyhKqkFVOX;
                        this.f5203RSAaYb = i3 + 1;
                        cCharAt = charSequence2.charAt(i3);
                        this.f5206oBRSAaY = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final byte m4678puWeUzyhK() {
            char cCharAt;
            int i = this.f5203RSAaYb;
            while (true) {
                int i2 = this.f5203RSAaYb;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5205zyhKqkFVOX;
                int i3 = i2 - 1;
                this.f5203RSAaYb = i3;
                char cCharAt2 = charSequence.charAt(i3);
                this.f5206oBRSAaY = cCharAt2;
                if (cCharAt2 == '<') {
                    return (byte) 12;
                }
                if (cCharAt2 == '>') {
                    break;
                }
                if (cCharAt2 == '\"' || cCharAt2 == '\'') {
                    do {
                        int i4 = this.f5203RSAaYb;
                        if (i4 <= 0) {
                            break;
                        }
                        CharSequence charSequence2 = this.f5205zyhKqkFVOX;
                        int i5 = i4 - 1;
                        this.f5203RSAaYb = i5;
                        cCharAt = charSequence2.charAt(i5);
                        this.f5206oBRSAaY = cCharAt;
                    } while (cCharAt != cCharAt2);
                }
            }
            this.f5203RSAaYb = i;
            this.f5206oBRSAaY = '>';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public byte m4679zyhKqkFVOX() {
            char cCharAt = this.f5205zyhKqkFVOX.charAt(this.f5203RSAaYb - 1);
            this.f5206oBRSAaY = cCharAt;
            if (Character.isLowSurrogate(cCharAt)) {
                int iCodePointBefore = Character.codePointBefore(this.f5205zyhKqkFVOX, this.f5203RSAaYb);
                this.f5203RSAaYb -= Character.charCount(iCodePointBefore);
                return Character.getDirectionality(iCodePointBefore);
            }
            this.f5203RSAaYb--;
            byte bM4674ixm = m4674ixm(this.f5206oBRSAaY);
            if (!this.f5202EcrQTnpuWeUzy) {
                return bM4674ixm;
            }
            char c = this.f5206oBRSAaY;
            if (c == '>') {
                return m4678puWeUzyhK();
            }
            return c == ';' ? m4680jtfZsNJMlC() : bM4674ixm;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final byte m4680jtfZsNJMlC() {
            char cCharAt;
            int i = this.f5203RSAaYb;
            do {
                int i2 = this.f5203RSAaYb;
                if (i2 <= 0) {
                    break;
                }
                CharSequence charSequence = this.f5205zyhKqkFVOX;
                int i3 = i2 - 1;
                this.f5203RSAaYb = i3;
                cCharAt = charSequence.charAt(i3);
                this.f5206oBRSAaY = cCharAt;
                if (cCharAt == '&') {
                    return (byte) 12;
                }
            } while (cCharAt != ';');
            this.f5203RSAaYb = i;
            this.f5206oBRSAaY = ';';
            return (byte) 13;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final byte m4681qkFVOXoBRSAaY() {
            char cCharAt;
            do {
                int i = this.f5203RSAaYb;
                if (i >= this.f5204ixm) {
                    return (byte) 12;
                }
                CharSequence charSequence = this.f5205zyhKqkFVOX;
                this.f5203RSAaYb = i + 1;
                cCharAt = charSequence.charAt(i);
                this.f5206oBRSAaY = cCharAt;
            } while (cCharAt != ';');
            return (byte) 12;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int m4682oBRSAaY() {
            this.f5203RSAaYb = this.f5204ixm;
            int i = 0;
            while (true) {
                int i2 = i;
                while (this.f5203RSAaYb > 0) {
                    byte bM4679zyhKqkFVOX = m4679zyhKqkFVOX();
                    if (bM4679zyhKqkFVOX == 0) {
                        if (i == 0) {
                            return -1;
                        }
                        if (i2 == 0) {
                        }
                    } else if (bM4679zyhKqkFVOX == 1 || bM4679zyhKqkFVOX == 2) {
                        if (i == 0) {
                            return 1;
                        }
                        if (i2 == 0) {
                        }
                    } else if (bM4679zyhKqkFVOX != 9) {
                        switch (bM4679zyhKqkFVOX) {
                            case 14:
                            case 15:
                                if (i2 == i) {
                                    return -1;
                                }
                                i--;
                                break;
                            case 16:
                            case 17:
                                if (i2 == i) {
                                    return 1;
                                }
                                i--;
                                break;
                            case 18:
                                i++;
                                break;
                            default:
                                if (i2 != 0) {
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                }
                return 0;
            }
        }
    }

    static {
        TextDirectionHeuristicCompat textDirectionHeuristicCompat = TextDirectionHeuristicsCompat.f5226ixm;
        f5190RSAaYb = textDirectionHeuristicCompat;
        f5194oBRSAaY = Character.toString((char) 8206);
        f5192jtfZsNJMlC = Character.toString((char) 8207);
        f5193qkFVOXoBRSAaY = new BidiFormatter(false, 2, textDirectionHeuristicCompat);
        f5191puWeUzyhK = new BidiFormatter(true, 2, textDirectionHeuristicCompat);
    }

    public BidiFormatter(boolean z, int i, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        this.f5197zyhKqkFVOX = z;
        this.f5195EcrQTnpuWeUzy = i;
        this.f5196ixm = textDirectionHeuristicCompat;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m4660EcrQTnpuWeUzy(CharSequence charSequence) {
        return new DirectionalityEstimator(charSequence, false).m4682oBRSAaY();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static BidiFormatter m4661ixm() {
        return new Builder().m4673zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m4662zyhKqkFVOX(CharSequence charSequence) {
        return new DirectionalityEstimator(charSequence, false).m4676RSAaYb();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m4663oBRSAaY(Locale locale) {
        return TextUtilsCompat.m4710zyhKqkFVOX(locale) == 1;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public boolean m4664RSAaYb() {
        return (this.f5195EcrQTnpuWeUzy & 2) != 0;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public String m4665fZsNJMl(String str) {
        return m4668YbLdHgwGPDjtfZsN(str, this.f5196ixm, true);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public CharSequence m4666lCixm(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean z) {
        if (charSequence == null) {
            return null;
        }
        boolean zIsRtl = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (m4664RSAaYb() && z) {
            spannableStringBuilder.append((CharSequence) m4670qkFVOXoBRSAaY(charSequence, zIsRtl ? TextDirectionHeuristicsCompat.f5224EcrQTnpuWeUzy : TextDirectionHeuristicsCompat.f5227zyhKqkFVOX));
        }
        if (zIsRtl != this.f5197zyhKqkFVOX) {
            spannableStringBuilder.append(zIsRtl ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        if (z) {
            spannableStringBuilder.append((CharSequence) m4669jtfZsNJMlC(charSequence, zIsRtl ? TextDirectionHeuristicsCompat.f5224EcrQTnpuWeUzy : TextDirectionHeuristicsCompat.f5227zyhKqkFVOX));
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public CharSequence m4667puWeUzyhK(CharSequence charSequence) {
        return m4666lCixm(charSequence, this.f5196ixm, true);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public String m4668YbLdHgwGPDjtfZsN(String str, TextDirectionHeuristicCompat textDirectionHeuristicCompat, boolean z) {
        if (str == null) {
            return null;
        }
        return m4666lCixm(str, textDirectionHeuristicCompat, z).toString();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String m4669jtfZsNJMlC(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean zIsRtl = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        if (!this.f5197zyhKqkFVOX && (zIsRtl || m4660EcrQTnpuWeUzy(charSequence) == 1)) {
            return f5194oBRSAaY;
        }
        if (this.f5197zyhKqkFVOX) {
            return (!zIsRtl || m4660EcrQTnpuWeUzy(charSequence) == -1) ? f5192jtfZsNJMlC : "";
        }
        return "";
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String m4670qkFVOXoBRSAaY(CharSequence charSequence, TextDirectionHeuristicCompat textDirectionHeuristicCompat) {
        boolean zIsRtl = textDirectionHeuristicCompat.isRtl(charSequence, 0, charSequence.length());
        if (!this.f5197zyhKqkFVOX && (zIsRtl || m4662zyhKqkFVOX(charSequence) == 1)) {
            return f5194oBRSAaY;
        }
        if (this.f5197zyhKqkFVOX) {
            return (!zIsRtl || m4662zyhKqkFVOX(charSequence) == -1) ? f5192jtfZsNJMlC : "";
        }
        return "";
    }
}
