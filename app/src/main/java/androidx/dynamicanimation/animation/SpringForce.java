package androidx.dynamicanimation.animation;

/* JADX INFO: loaded from: classes.dex */
public final class SpringForce implements Force {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public double f6009EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public double f6010RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final DynamicAnimation.MassState f6011fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public double f6012lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f6013ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public double f6014puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public double f6015zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public double f6016jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public double f6017qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public double f6018oBRSAaY;

    public SpringForce() {
        this.f6015zyhKqkFVOX = Math.sqrt(1500.0d);
        this.f6009EcrQTnpuWeUzy = 0.5d;
        this.f6013ixm = false;
        this.f6012lCixm = Double.MAX_VALUE;
        this.f6011fZsNJMl = new DynamicAnimation.MassState();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float m6037EcrQTnpuWeUzy() {
        return (float) this.f6012lCixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m6038RSAaYb() {
        if (this.f6013ixm) {
            return;
        }
        if (this.f6012lCixm == Double.MAX_VALUE) {
            throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
        }
        double d = this.f6009EcrQTnpuWeUzy;
        if (d > 1.0d) {
            double d2 = this.f6015zyhKqkFVOX;
            this.f6016jtfZsNJMlC = ((-d) * d2) + (d2 * Math.sqrt((d * d) - 1.0d));
            double d3 = this.f6009EcrQTnpuWeUzy;
            double d4 = this.f6015zyhKqkFVOX;
            this.f6017qkFVOXoBRSAaY = ((-d3) * d4) - (d4 * Math.sqrt((d3 * d3) - 1.0d));
        } else if (d >= 0.0d && d < 1.0d) {
            this.f6014puWeUzyhK = this.f6015zyhKqkFVOX * Math.sqrt(1.0d - (d * d));
        }
        this.f6013ixm = true;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public DynamicAnimation.MassState m6039fZsNJMl(double d, double d2, long j) {
        double dPow;
        double dCos;
        m6038RSAaYb();
        double d3 = j / 1000.0d;
        double d4 = d - this.f6012lCixm;
        double d5 = this.f6009EcrQTnpuWeUzy;
        if (d5 > 1.0d) {
            double d6 = this.f6017qkFVOXoBRSAaY;
            double d7 = this.f6016jtfZsNJMlC;
            double d8 = d4 - (((d6 * d4) - d2) / (d6 - d7));
            double d9 = ((d4 * d6) - d2) / (d6 - d7);
            dPow = (Math.pow(2.718281828459045d, d6 * d3) * d8) + (Math.pow(2.718281828459045d, this.f6016jtfZsNJMlC * d3) * d9);
            double d10 = this.f6017qkFVOXoBRSAaY;
            double dPow2 = d8 * d10 * Math.pow(2.718281828459045d, d10 * d3);
            double d11 = this.f6016jtfZsNJMlC;
            dCos = dPow2 + (d9 * d11 * Math.pow(2.718281828459045d, d11 * d3));
        } else if (d5 == 1.0d) {
            double d12 = this.f6015zyhKqkFVOX;
            double d13 = d2 + (d12 * d4);
            double d14 = d4 + (d13 * d3);
            dPow = Math.pow(2.718281828459045d, (-d12) * d3) * d14;
            double dPow3 = d14 * Math.pow(2.718281828459045d, (-this.f6015zyhKqkFVOX) * d3);
            double d15 = this.f6015zyhKqkFVOX;
            dCos = (d13 * Math.pow(2.718281828459045d, (-d15) * d3)) + (dPow3 * (-d15));
        } else {
            double d16 = 1.0d / this.f6014puWeUzyhK;
            double d17 = this.f6015zyhKqkFVOX;
            double d18 = d16 * ((d5 * d17 * d4) + d2);
            dPow = Math.pow(2.718281828459045d, (-d5) * d17 * d3) * ((Math.cos(this.f6014puWeUzyhK * d3) * d4) + (Math.sin(this.f6014puWeUzyhK * d3) * d18));
            double d19 = this.f6015zyhKqkFVOX;
            double d20 = this.f6009EcrQTnpuWeUzy;
            double dPow4 = Math.pow(2.718281828459045d, (-d20) * d19 * d3);
            double d21 = this.f6014puWeUzyhK;
            double dSin = (-d21) * d4 * Math.sin(d21 * d3);
            double d22 = this.f6014puWeUzyhK;
            dCos = ((-d19) * dPow * d20) + (dPow4 * (dSin + (d18 * d22 * Math.cos(d22 * d3))));
        }
        DynamicAnimation.MassState massState = this.f6011fZsNJMl;
        massState.f5998zyhKqkFVOX = (float) (dPow + this.f6012lCixm);
        massState.f5997EcrQTnpuWeUzy = (float) dCos;
        return massState;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m6040lCixm(double d) {
        double dAbs = Math.abs(d);
        this.f6010RSAaYb = dAbs;
        this.f6018oBRSAaY = dAbs * 62.5d;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public float m6041ixm() {
        double d = this.f6015zyhKqkFVOX;
        return (float) (d * d);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public SpringForce m6042puWeUzyhK(float f) {
        if (f <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        this.f6015zyhKqkFVOX = Math.sqrt(f);
        this.f6013ixm = false;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public float m6043zyhKqkFVOX() {
        return (float) this.f6009EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public SpringForce m6044jtfZsNJMlC(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        this.f6009EcrQTnpuWeUzy = f;
        this.f6013ixm = false;
        return this;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public SpringForce m6045qkFVOXoBRSAaY(float f) {
        this.f6012lCixm = f;
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m6046oBRSAaY(float f, float f2) {
        return ((double) Math.abs(f2)) < this.f6018oBRSAaY && ((double) Math.abs(f - m6037EcrQTnpuWeUzy())) < this.f6010RSAaYb;
    }

    public SpringForce(float f) {
        this.f6015zyhKqkFVOX = Math.sqrt(1500.0d);
        this.f6009EcrQTnpuWeUzy = 0.5d;
        this.f6013ixm = false;
        this.f6012lCixm = Double.MAX_VALUE;
        this.f6011fZsNJMl = new DynamicAnimation.MassState();
        this.f6012lCixm = f;
    }
}
