package androidx.core.app;

import android.os.Bundle;
import android.os.PersistableBundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class Person {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public IconCompat f4751EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f4752RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public String f4753ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public CharSequence f4754zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f4755jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f4756oBRSAaY;

    public static class Api22Impl {
        private Api22Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static PersistableBundle m3957EcrQTnpuWeUzy(Person person) {
            PersistableBundle persistableBundle = new PersistableBundle();
            CharSequence charSequence = person.f4754zyhKqkFVOX;
            persistableBundle.putString("name", charSequence != null ? charSequence.toString() : null);
            persistableBundle.putString("uri", person.f4753ixm);
            persistableBundle.putString("key", person.f4752RSAaYb);
            persistableBundle.putBoolean("isBot", person.f4756oBRSAaY);
            persistableBundle.putBoolean("isImportant", person.f4755jtfZsNJMlC);
            return persistableBundle;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Person m3958zyhKqkFVOX(PersistableBundle persistableBundle) {
            return new Builder().m3965jtfZsNJMlC(persistableBundle.getString("name")).m3966qkFVOXoBRSAaY(persistableBundle.getString("uri")).m3967oBRSAaY(persistableBundle.getString("key")).m3961EcrQTnpuWeUzy(persistableBundle.getBoolean("isBot")).m3962RSAaYb(persistableBundle.getBoolean("isImportant")).m3964zyhKqkFVOX();
        }
    }

    public static class Api28Impl {
        private Api28Impl() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static android.app.Person m3959EcrQTnpuWeUzy(Person person) {
            return new android.app.Person.Builder().setName(person.m3951ixm()).setIcon(person.m3953zyhKqkFVOX() != null ? person.m3953zyhKqkFVOX().m4374sNJMlCixm() : null).setUri(person.m3949RSAaYb()).setKey(person.m3948EcrQTnpuWeUzy()).setBot(person.m3956oBRSAaY()).setImportant(person.m3954jtfZsNJMlC()).build();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static Person m3960zyhKqkFVOX(android.app.Person person) {
            return new Builder().m3965jtfZsNJMlC(person.getName()).m3963ixm(person.getIcon() != null ? IconCompat.m4359EcrQTnpuWeUzy(person.getIcon()) : null).m3966qkFVOXoBRSAaY(person.getUri()).m3967oBRSAaY(person.getKey()).m3961EcrQTnpuWeUzy(person.isBot()).m3962RSAaYb(person.isImportant()).m3964zyhKqkFVOX();
        }
    }

    public static class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public IconCompat f4757EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public String f4758RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public String f4759ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public CharSequence f4760zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f4761jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f4762oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public Builder m3961EcrQTnpuWeUzy(boolean z) {
            this.f4762oBRSAaY = z;
            return this;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public Builder m3962RSAaYb(boolean z) {
            this.f4761jtfZsNJMlC = z;
            return this;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Builder m3963ixm(IconCompat iconCompat) {
            this.f4757EcrQTnpuWeUzy = iconCompat;
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Person m3964zyhKqkFVOX() {
            return new Person(this);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public Builder m3965jtfZsNJMlC(CharSequence charSequence) {
            this.f4760zyhKqkFVOX = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Builder m3966qkFVOXoBRSAaY(String str) {
            this.f4759ixm = str;
            return this;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Builder m3967oBRSAaY(String str) {
            this.f4758RSAaYb = str;
            return this;
        }
    }

    public Person(Builder builder) {
        this.f4754zyhKqkFVOX = builder.f4760zyhKqkFVOX;
        this.f4751EcrQTnpuWeUzy = builder.f4757EcrQTnpuWeUzy;
        this.f4753ixm = builder.f4759ixm;
        this.f4752RSAaYb = builder.f4758RSAaYb;
        this.f4756oBRSAaY = builder.f4762oBRSAaY;
        this.f4755jtfZsNJMlC = builder.f4761jtfZsNJMlC;
    }

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof Person)) {
            return false;
        }
        Person person = (Person) obj;
        String strM3948EcrQTnpuWeUzy = m3948EcrQTnpuWeUzy();
        String strM3948EcrQTnpuWeUzy2 = person.m3948EcrQTnpuWeUzy();
        if (strM3948EcrQTnpuWeUzy == null && strM3948EcrQTnpuWeUzy2 == null) {
            return Objects.equals(Objects.toString(m3951ixm()), Objects.toString(person.m3951ixm())) && Objects.equals(m3949RSAaYb(), person.m3949RSAaYb()) && Boolean.valueOf(m3956oBRSAaY()).equals(Boolean.valueOf(person.m3956oBRSAaY())) && Boolean.valueOf(m3954jtfZsNJMlC()).equals(Boolean.valueOf(person.m3954jtfZsNJMlC()));
        }
        return Objects.equals(strM3948EcrQTnpuWeUzy, strM3948EcrQTnpuWeUzy2);
    }

    public int hashCode() {
        String strM3948EcrQTnpuWeUzy = m3948EcrQTnpuWeUzy();
        return strM3948EcrQTnpuWeUzy != null ? strM3948EcrQTnpuWeUzy.hashCode() : Objects.hash(m3951ixm(), m3949RSAaYb(), Boolean.valueOf(m3956oBRSAaY()), Boolean.valueOf(m3954jtfZsNJMlC()));
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String m3948EcrQTnpuWeUzy() {
        return this.f4752RSAaYb;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String m3949RSAaYb() {
        return this.f4753ixm;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Bundle m3950lCixm() {
        Bundle bundle = new Bundle();
        bundle.putCharSequence("name", this.f4754zyhKqkFVOX);
        IconCompat iconCompat = this.f4751EcrQTnpuWeUzy;
        bundle.putBundle("icon", iconCompat != null ? iconCompat.m4381xm() : null);
        bundle.putString("uri", this.f4753ixm);
        bundle.putString("key", this.f4752RSAaYb);
        bundle.putBoolean("isBot", this.f4756oBRSAaY);
        bundle.putBoolean("isImportant", this.f4755jtfZsNJMlC);
        return bundle;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public CharSequence m3951ixm() {
        return this.f4754zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public android.app.Person m3952puWeUzyhK() {
        return Api28Impl.m3959EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public IconCompat m3953zyhKqkFVOX() {
        return this.f4751EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m3954jtfZsNJMlC() {
        return this.f4755jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public String m3955qkFVOXoBRSAaY() {
        String str = this.f4753ixm;
        if (str != null) {
            return str;
        }
        if (this.f4754zyhKqkFVOX == null) {
            return "";
        }
        return "name:" + ((Object) this.f4754zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m3956oBRSAaY() {
        return this.f4756oBRSAaY;
    }
}
