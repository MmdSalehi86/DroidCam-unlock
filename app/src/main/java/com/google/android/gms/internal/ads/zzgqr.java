package com.google.android.gms.internal.ads;

import android.os.IBinder;

/* JADX INFO: loaded from: classes2.dex */
final class zzgqr extends zzgrs {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public String f41615EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float f41616RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f41617ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public IBinder f41618zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String f41619jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public byte f41620qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f41621oBRSAaY;

    @Override // com.google.android.gms.internal.ads.zzgrs
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzgrs mo37273EcrQTnpuWeUzy(String str) {
        this.f41615EcrQTnpuWeUzy = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgrs
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgrs mo37274RSAaYb(float f) {
        this.f41616RSAaYb = f;
        this.f41620qkFVOXoBRSAaY = (byte) (this.f41620qkFVOXoBRSAaY | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgrs
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final zzgrt mo37275lCixm() {
        IBinder iBinder;
        if (this.f41620qkFVOXoBRSAaY == 31 && (iBinder = this.f41618zyhKqkFVOX) != null) {
            return new zzgqs(iBinder, this.f41615EcrQTnpuWeUzy, this.f41617ixm, this.f41616RSAaYb, 0, 0, null, this.f41621oBRSAaY, null, this.f41619jtfZsNJMlC, null, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.f41618zyhKqkFVOX == null) {
            sb.append(" windowToken");
        }
        if ((this.f41620qkFVOXoBRSAaY & 1) == 0) {
            sb.append(" layoutGravity");
        }
        if ((this.f41620qkFVOXoBRSAaY & 2) == 0) {
            sb.append(" layoutVerticalMargin");
        }
        if ((this.f41620qkFVOXoBRSAaY & 4) == 0) {
            sb.append(" displayMode");
        }
        if ((this.f41620qkFVOXoBRSAaY & 8) == 0) {
            sb.append(" triggerMode");
        }
        if ((this.f41620qkFVOXoBRSAaY & 16) == 0) {
            sb.append(" windowWidthPx");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.gms.internal.ads.zzgrs
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgrs mo37276ixm(int i) {
        this.f41617ixm = i;
        this.f41620qkFVOXoBRSAaY = (byte) (this.f41620qkFVOXoBRSAaY | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgrs
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzgrs mo37277puWeUzyhK(String str) {
        this.f41619jtfZsNJMlC = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgrs
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgrs mo37278zyhKqkFVOX(IBinder iBinder) {
        if (iBinder == null) {
            throw new NullPointerException("Null windowToken");
        }
        this.f41618zyhKqkFVOX = iBinder;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgrs
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzgrs mo37279jtfZsNJMlC(int i) {
        this.f41620qkFVOXoBRSAaY = (byte) (this.f41620qkFVOXoBRSAaY | 8);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgrs
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzgrs mo37280qkFVOXoBRSAaY(int i) {
        this.f41621oBRSAaY = i;
        this.f41620qkFVOXoBRSAaY = (byte) (this.f41620qkFVOXoBRSAaY | 16);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgrs
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzgrs mo37281oBRSAaY(int i) {
        this.f41620qkFVOXoBRSAaY = (byte) (this.f41620qkFVOXoBRSAaY | 4);
        return this;
    }
}
