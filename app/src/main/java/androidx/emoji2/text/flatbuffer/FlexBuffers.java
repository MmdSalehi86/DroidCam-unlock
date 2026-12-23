package androidx.emoji2.text.flatbuffer;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public class FlexBuffers {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final ReadBuf f6145zyhKqkFVOX = new ArrayReadWriteBuf(new byte[]{0}, 1);

    public static class Blob extends Sized {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final Blob f6146oBRSAaY = new Blob(FlexBuffers.f6145zyhKqkFVOX, 1, 1);

        public Blob(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Blob m6219ixm() {
            return f6146oBRSAaY;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            return this.f6152zyhKqkFVOX.mo6204zyhKqkFVOX(this.f6150EcrQTnpuWeUzy, mo6220EcrQTnpuWeUzy());
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public /* bridge */ /* synthetic */ int mo6220EcrQTnpuWeUzy() {
            return super.mo6220EcrQTnpuWeUzy();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public StringBuilder mo6221zyhKqkFVOX(StringBuilder sb) {
            sb.append('\"');
            sb.append(this.f6152zyhKqkFVOX.mo6204zyhKqkFVOX(this.f6150EcrQTnpuWeUzy, mo6220EcrQTnpuWeUzy()));
            sb.append('\"');
            return sb;
        }
    }

    public static class FlexBufferException extends RuntimeException {
        public FlexBufferException(String str) {
            super(str);
        }
    }

    public static class Key extends Object {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final Key f6147RSAaYb = new Key(FlexBuffers.f6145zyhKqkFVOX, 0, 0);

        public Key(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Key m6223ixm() {
            return f6147RSAaYb;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return key.f6150EcrQTnpuWeUzy == this.f6150EcrQTnpuWeUzy && key.f6151ixm == this.f6151ixm;
        }

        public int hashCode() {
            return this.f6150EcrQTnpuWeUzy ^ this.f6151ixm;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            int i = this.f6150EcrQTnpuWeUzy;
            while (this.f6152zyhKqkFVOX.get(i) != 0) {
                i++;
            }
            int i2 = this.f6150EcrQTnpuWeUzy;
            return this.f6152zyhKqkFVOX.mo6204zyhKqkFVOX(i2, i - i2);
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public StringBuilder mo6221zyhKqkFVOX(StringBuilder sb) {
            sb.append(toString());
            return sb;
        }
    }

    public static class KeyVector {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TypedVector f6148zyhKqkFVOX;

        public KeyVector(TypedVector typedVector) {
            this.f6148zyhKqkFVOX = typedVector;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i = 0; i < this.f6148zyhKqkFVOX.mo6220EcrQTnpuWeUzy(); i++) {
                this.f6148zyhKqkFVOX.mo6246RSAaYb(i).m6244zyhKqkFVOX(sb);
                if (i != this.f6148zyhKqkFVOX.mo6220EcrQTnpuWeUzy() - 1) {
                    sb.append(", ");
                }
            }
            sb.append("]");
            return sb.toString();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m6224EcrQTnpuWeUzy() {
            return this.f6148zyhKqkFVOX.mo6220EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Key m6225zyhKqkFVOX(int i) {
            if (i >= m6224EcrQTnpuWeUzy()) {
                return Key.f6147RSAaYb;
            }
            TypedVector typedVector = this.f6148zyhKqkFVOX;
            int i2 = typedVector.f6150EcrQTnpuWeUzy + (i * typedVector.f6151ixm);
            TypedVector typedVector2 = this.f6148zyhKqkFVOX;
            ReadBuf readBuf = typedVector2.f6152zyhKqkFVOX;
            return new Key(readBuf, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf, i2, typedVector2.f6151ixm), 1);
        }
    }

    public static class Map extends Vector {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final Map f6149jtfZsNJMlC = new Map(FlexBuffers.f6145zyhKqkFVOX, 1, 1);

        public Map(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static Map m6226oBRSAaY() {
            return f6149jtfZsNJMlC;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector, androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public StringBuilder mo6221zyhKqkFVOX(StringBuilder sb) {
            sb.append("{ ");
            KeyVector keyVectorM6227jtfZsNJMlC = m6227jtfZsNJMlC();
            int iMo6220EcrQTnpuWeUzy = mo6220EcrQTnpuWeUzy();
            Vector vectorM6228qkFVOXoBRSAaY = m6228qkFVOXoBRSAaY();
            for (int i = 0; i < iMo6220EcrQTnpuWeUzy; i++) {
                sb.append('\"');
                sb.append(keyVectorM6227jtfZsNJMlC.m6225zyhKqkFVOX(i).toString());
                sb.append("\" : ");
                sb.append(vectorM6228qkFVOXoBRSAaY.mo6246RSAaYb(i).toString());
                if (i != iMo6220EcrQTnpuWeUzy - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" }");
            return sb;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public KeyVector m6227jtfZsNJMlC() {
            int i = this.f6150EcrQTnpuWeUzy - (this.f6151ixm * 3);
            ReadBuf readBuf = this.f6152zyhKqkFVOX;
            int iM6217qkFVOXoBRSAaY = FlexBuffers.m6217qkFVOXoBRSAaY(readBuf, i, this.f6151ixm);
            ReadBuf readBuf2 = this.f6152zyhKqkFVOX;
            int i2 = this.f6151ixm;
            return new KeyVector(new TypedVector(readBuf, iM6217qkFVOXoBRSAaY, FlexBuffers.m6209fZsNJMl(readBuf2, i + i2, i2), 4));
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Vector m6228qkFVOXoBRSAaY() {
            return new Vector(this.f6152zyhKqkFVOX, this.f6150EcrQTnpuWeUzy, this.f6151ixm);
        }
    }

    public static abstract class Object {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f6150EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f6151ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ReadBuf f6152zyhKqkFVOX;

        public Object(ReadBuf readBuf, int i, int i2) {
            this.f6152zyhKqkFVOX = readBuf;
            this.f6150EcrQTnpuWeUzy = i;
            this.f6151ixm = i2;
        }

        public String toString() {
            return mo6221zyhKqkFVOX(new StringBuilder(128)).toString();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public abstract StringBuilder mo6221zyhKqkFVOX(StringBuilder sb);
    }

    public static class Reference {

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final Reference f6153jtfZsNJMlC = new Reference(FlexBuffers.f6145zyhKqkFVOX, 0, 1, 0);

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f6154EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f6155RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f6156ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ReadBuf f6157zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f6158oBRSAaY;

        public Reference(ReadBuf readBuf, int i, int i2, int i3) {
            this(readBuf, i, i2, 1 << (i3 & 3), i3 >> 2);
        }

        public String toString() {
            return m6244zyhKqkFVOX(new StringBuilder(128)).toString();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Blob m6230EcrQTnpuWeUzy() {
            if (!m6240YbLdHgwGPDjtfZsN() && !m6236RSAaYbLdHgwGP()) {
                return Blob.m6219ixm();
            }
            ReadBuf readBuf = this.f6157zyhKqkFVOX;
            return new Blob(readBuf, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean m6231DjtfZs() {
            return this.f6158oBRSAaY == 26;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public double m6232RSAaYb() {
            int i = this.f6158oBRSAaY;
            if (i == 3) {
                return FlexBuffers.m6210lCixm(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
            }
            if (i == 1) {
                return FlexBuffers.m6209fZsNJMl(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
            }
            if (i != 2) {
                if (i == 5) {
                    return Double.parseDouble(m6239puWeUzyhK());
                }
                if (i == 6) {
                    ReadBuf readBuf = this.f6157zyhKqkFVOX;
                    return FlexBuffers.m6209fZsNJMl(readBuf, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
                }
                if (i == 7) {
                    ReadBuf readBuf2 = this.f6157zyhKqkFVOX;
                    return FlexBuffers.m6207DjtfZs(readBuf2, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf2, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
                }
                if (i == 8) {
                    ReadBuf readBuf3 = this.f6157zyhKqkFVOX;
                    return FlexBuffers.m6210lCixm(readBuf3, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf3, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
                }
                if (i == 10) {
                    return m6233fZsNJMl().mo6220EcrQTnpuWeUzy();
                }
                if (i != 26) {
                    return 0.0d;
                }
            }
            return FlexBuffers.m6207DjtfZs(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Vector m6233fZsNJMl() {
            if (m6234EcrQTnpuWeU()) {
                ReadBuf readBuf = this.f6157zyhKqkFVOX;
                return new Vector(readBuf, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
            }
            int i = this.f6158oBRSAaY;
            if (i == 15) {
                ReadBuf readBuf2 = this.f6157zyhKqkFVOX;
                return new TypedVector(readBuf2, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf2, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb, 4);
            }
            if (!FlexBuffers.m6213puWeUzyhK(i)) {
                return Vector.m6250ixm();
            }
            ReadBuf readBuf3 = this.f6157zyhKqkFVOX;
            return new TypedVector(readBuf3, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf3, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb, FlexBuffers.m6211qkFVOXoB(this.f6158oBRSAaY));
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public boolean m6234EcrQTnpuWeU() {
            int i = this.f6158oBRSAaY;
            return i == 10 || i == 9;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public long m6235lCixm() {
            int i = this.f6158oBRSAaY;
            if (i == 2) {
                return FlexBuffers.m6207DjtfZs(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
            }
            if (i == 1) {
                return FlexBuffers.m6215YbLdHgwGPDjtfZsN(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
            }
            if (i == 3) {
                return (long) FlexBuffers.m6210lCixm(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
            }
            if (i == 10) {
                return m6233fZsNJMl().mo6220EcrQTnpuWeUzy();
            }
            if (i == 26) {
                return FlexBuffers.m6209fZsNJMl(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
            }
            if (i == 5) {
                return Long.parseLong(m6239puWeUzyhK());
            }
            if (i == 6) {
                ReadBuf readBuf = this.f6157zyhKqkFVOX;
                return FlexBuffers.m6215YbLdHgwGPDjtfZsN(readBuf, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
            }
            if (i == 7) {
                ReadBuf readBuf2 = this.f6157zyhKqkFVOX;
                return FlexBuffers.m6207DjtfZs(readBuf2, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf2, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
            }
            if (i != 8) {
                return 0L;
            }
            ReadBuf readBuf3 = this.f6157zyhKqkFVOX;
            return (long) FlexBuffers.m6210lCixm(readBuf3, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf3, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6156ixm);
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public boolean m6236RSAaYbLdHgwGP() {
            return this.f6158oBRSAaY == 5;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public boolean m6237qkFVOXoB() {
            return this.f6158oBRSAaY == 4;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m6238ixm() {
            if (m6231DjtfZs()) {
                return this.f6157zyhKqkFVOX.get(this.f6154EcrQTnpuWeUzy) != 0;
            }
            return m6235lCixm() != 0;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public String m6239puWeUzyhK() {
            if (m6236RSAaYbLdHgwGP()) {
                int iM6217qkFVOXoBRSAaY = FlexBuffers.m6217qkFVOXoBRSAaY(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
                ReadBuf readBuf = this.f6157zyhKqkFVOX;
                int i = this.f6155RSAaYb;
                return this.f6157zyhKqkFVOX.mo6204zyhKqkFVOX(iM6217qkFVOXoBRSAaY, (int) FlexBuffers.m6207DjtfZs(readBuf, iM6217qkFVOXoBRSAaY - i, i));
            }
            if (!m6237qkFVOXoB()) {
                return "";
            }
            int iM6217qkFVOXoBRSAaY2 = FlexBuffers.m6217qkFVOXoBRSAaY(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6155RSAaYb);
            int i2 = iM6217qkFVOXoBRSAaY2;
            while (this.f6157zyhKqkFVOX.get(i2) != 0) {
                i2++;
            }
            return this.f6157zyhKqkFVOX.mo6204zyhKqkFVOX(iM6217qkFVOXoBRSAaY2, i2 - iM6217qkFVOXoBRSAaY2);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean m6240YbLdHgwGPDjtfZsN() {
            return this.f6158oBRSAaY == 25;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public boolean m6241zyhKq() {
            return this.f6158oBRSAaY == 9;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public long m6242jtfZsNJMlC() {
            int i = this.f6158oBRSAaY;
            if (i == 1) {
                return FlexBuffers.m6215YbLdHgwGPDjtfZsN(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
            }
            if (i == 2) {
                return FlexBuffers.m6207DjtfZs(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
            }
            if (i == 3) {
                return (long) FlexBuffers.m6210lCixm(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
            }
            if (i == 5) {
                try {
                    return Long.parseLong(m6239puWeUzyhK());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            if (i == 6) {
                ReadBuf readBuf = this.f6157zyhKqkFVOX;
                return FlexBuffers.m6215YbLdHgwGPDjtfZsN(readBuf, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
            }
            if (i == 7) {
                ReadBuf readBuf2 = this.f6157zyhKqkFVOX;
                return FlexBuffers.m6207DjtfZs(readBuf2, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf2, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6156ixm);
            }
            if (i == 8) {
                ReadBuf readBuf3 = this.f6157zyhKqkFVOX;
                return (long) FlexBuffers.m6210lCixm(readBuf3, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf3, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
            }
            if (i == 10) {
                return m6233fZsNJMl().mo6220EcrQTnpuWeUzy();
            }
            if (i != 26) {
                return 0L;
            }
            return FlexBuffers.m6209fZsNJMl(this.f6157zyhKqkFVOX, this.f6154EcrQTnpuWeUzy, this.f6156ixm);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Map m6243qkFVOXoBRSAaY() {
            if (!m6241zyhKq()) {
                return Map.m6226oBRSAaY();
            }
            ReadBuf readBuf = this.f6157zyhKqkFVOX;
            return new Map(readBuf, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public StringBuilder m6244zyhKqkFVOX(StringBuilder sb) {
            int i = this.f6158oBRSAaY;
            if (i != 36) {
                switch (i) {
                    case 0:
                        sb.append("null");
                        return sb;
                    case 1:
                    case 6:
                        sb.append(m6242jtfZsNJMlC());
                        return sb;
                    case 2:
                    case 7:
                        sb.append(m6235lCixm());
                        return sb;
                    case 3:
                    case 8:
                        sb.append(m6232RSAaYb());
                        return sb;
                    case 4:
                        Key keyM6245oBRSAaY = m6245oBRSAaY();
                        sb.append('\"');
                        StringBuilder sbMo6221zyhKqkFVOX = keyM6245oBRSAaY.mo6221zyhKqkFVOX(sb);
                        sbMo6221zyhKqkFVOX.append('\"');
                        return sbMo6221zyhKqkFVOX;
                    case 5:
                        sb.append('\"');
                        sb.append(m6239puWeUzyhK());
                        sb.append('\"');
                        return sb;
                    case 9:
                        return m6243qkFVOXoBRSAaY().mo6221zyhKqkFVOX(sb);
                    case 10:
                        return m6233fZsNJMl().mo6221zyhKqkFVOX(sb);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new FlexBufferException("not_implemented:" + this.f6158oBRSAaY);
                    case 25:
                        return m6230EcrQTnpuWeUzy().mo6221zyhKqkFVOX(sb);
                    case 26:
                        sb.append(m6238ixm());
                        return sb;
                    default:
                        return sb;
                }
            }
            sb.append(m6233fZsNJMl());
            return sb;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Key m6245oBRSAaY() {
            if (!m6237qkFVOXoB()) {
                return Key.m6223ixm();
            }
            ReadBuf readBuf = this.f6157zyhKqkFVOX;
            return new Key(readBuf, FlexBuffers.m6217qkFVOXoBRSAaY(readBuf, this.f6154EcrQTnpuWeUzy, this.f6156ixm), this.f6155RSAaYb);
        }

        public Reference(ReadBuf readBuf, int i, int i2, int i3, int i4) {
            this.f6157zyhKqkFVOX = readBuf;
            this.f6154EcrQTnpuWeUzy = i;
            this.f6156ixm = i2;
            this.f6155RSAaYb = i3;
            this.f6158oBRSAaY = i4;
        }
    }

    public static abstract class Sized extends Object {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f6159RSAaYb;

        public Sized(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
            this.f6159RSAaYb = FlexBuffers.m6209fZsNJMl(this.f6152zyhKqkFVOX, i - i2, i2);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo6220EcrQTnpuWeUzy() {
            return this.f6159RSAaYb;
        }
    }

    public static class TypedVector extends Vector {

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static final TypedVector f6160qkFVOXoBRSAaY = new TypedVector(FlexBuffers.f6145zyhKqkFVOX, 1, 1, 1);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final int f6161jtfZsNJMlC;

        public TypedVector(ReadBuf readBuf, int i, int i2, int i3) {
            super(readBuf, i, i2);
            this.f6161jtfZsNJMlC = i3;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Reference mo6246RSAaYb(int i) {
            if (i >= mo6220EcrQTnpuWeUzy()) {
                return Reference.f6153jtfZsNJMlC;
            }
            return new Reference(this.f6152zyhKqkFVOX, this.f6150EcrQTnpuWeUzy + (i * this.f6151ixm), this.f6151ixm, 1, this.f6161jtfZsNJMlC);
        }
    }

    public static class Unsigned {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static long m6247EcrQTnpuWeUzy(int i) {
            return ((long) i) & 4294967295L;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static int m6248ixm(short s) {
            return s & 65535;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static int m6249zyhKqkFVOX(byte b) {
            return b & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
    }

    public static class Vector extends Sized {

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final Vector f6162oBRSAaY = new Vector(FlexBuffers.f6145zyhKqkFVOX, 1, 1);

        public Vector(ReadBuf readBuf, int i, int i2) {
            super(readBuf, i, i2);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static Vector m6250ixm() {
            return f6162oBRSAaY;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public /* bridge */ /* synthetic */ int mo6220EcrQTnpuWeUzy() {
            return super.mo6220EcrQTnpuWeUzy();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public Reference mo6246RSAaYb(int i) {
            long jMo6220EcrQTnpuWeUzy = mo6220EcrQTnpuWeUzy();
            long j = i;
            if (j >= jMo6220EcrQTnpuWeUzy) {
                return Reference.f6153jtfZsNJMlC;
            }
            return new Reference(this.f6152zyhKqkFVOX, this.f6150EcrQTnpuWeUzy + (i * this.f6151ixm), this.f6151ixm, Unsigned.m6249zyhKqkFVOX(this.f6152zyhKqkFVOX.get((int) (((long) this.f6150EcrQTnpuWeUzy) + (jMo6220EcrQTnpuWeUzy * ((long) this.f6151ixm)) + j))));
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public StringBuilder mo6221zyhKqkFVOX(StringBuilder sb) {
            sb.append("[ ");
            int iMo6220EcrQTnpuWeUzy = mo6220EcrQTnpuWeUzy();
            for (int i = 0; i < iMo6220EcrQTnpuWeUzy; i++) {
                mo6246RSAaYb(i).m6244zyhKqkFVOX(sb);
                if (i != iMo6220EcrQTnpuWeUzy - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" ]");
            return sb;
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static long m6207DjtfZs(ReadBuf readBuf, int i, int i2) {
        if (i2 == 1) {
            return Unsigned.m6249zyhKqkFVOX(readBuf.get(i));
        }
        if (i2 == 2) {
            return Unsigned.m6248ixm(readBuf.getShort(i));
        }
        if (i2 == 4) {
            return Unsigned.m6247EcrQTnpuWeUzy(readBuf.getInt(i));
        }
        if (i2 != 8) {
            return -1L;
        }
        return readBuf.getLong(i);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m6209fZsNJMl(ReadBuf readBuf, int i, int i2) {
        return (int) m6215YbLdHgwGPDjtfZsN(readBuf, i, i2);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static double m6210lCixm(ReadBuf readBuf, int i, int i2) {
        if (i2 == 4) {
            return readBuf.getFloat(i);
        }
        if (i2 != 8) {
            return -1.0d;
        }
        return readBuf.getDouble(i);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static int m6211qkFVOXoB(int i) {
        return i - 10;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m6213puWeUzyhK(int i) {
        return (i >= 11 && i <= 15) || i == 36;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static long m6215YbLdHgwGPDjtfZsN(ReadBuf readBuf, int i, int i2) {
        int i3;
        if (i2 == 1) {
            i3 = readBuf.get(i);
        } else if (i2 == 2) {
            i3 = readBuf.getShort(i);
        } else {
            if (i2 != 4) {
                if (i2 != 8) {
                    return -1L;
                }
                return readBuf.getLong(i);
            }
            i3 = readBuf.getInt(i);
        }
        return i3;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static int m6217qkFVOXoBRSAaY(ReadBuf readBuf, int i, int i2) {
        return (int) (((long) i) - m6207DjtfZs(readBuf, i, i2));
    }
}
