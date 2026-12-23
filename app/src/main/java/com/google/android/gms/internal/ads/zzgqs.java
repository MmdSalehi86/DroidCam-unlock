package com.google.android.gms.internal.ads;

import android.os.IBinder;

/* JADX INFO: loaded from: classes2.dex */
final class zzgqs extends zzgrt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f41622EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float f41623RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f41624ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final IBinder f41625zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final String f41626jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f41627oBRSAaY;

    public /* synthetic */ zzgqs(IBinder iBinder, String str, int i, float f, int i2, int i3, String str2, int i4, String str3, String str4, String str5, byte[] bArr) {
        this.f41625zyhKqkFVOX = iBinder;
        this.f41622EcrQTnpuWeUzy = str;
        this.f41624ixm = i;
        this.f41623RSAaYb = f;
        this.f41627oBRSAaY = i4;
        this.f41626jtfZsNJMlC = str4;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgrt) {
            zzgrt zzgrtVar = (zzgrt) obj;
            if (this.f41625zyhKqkFVOX.equals(zzgrtVar.mo37288zyhKqkFVOX()) && ((str = this.f41622EcrQTnpuWeUzy) != null ? str.equals(zzgrtVar.mo37282EcrQTnpuWeUzy()) : zzgrtVar.mo37282EcrQTnpuWeUzy() == null) && this.f41624ixm == zzgrtVar.mo37286ixm() && Float.floatToIntBits(this.f41623RSAaYb) == Float.floatToIntBits(zzgrtVar.mo37283RSAaYb())) {
                zzgrtVar.mo37292oBRSAaY();
                zzgrtVar.mo37290jtfZsNJMlC();
                zzgrtVar.mo37291qkFVOXoBRSAaY();
                if (this.f41627oBRSAaY == zzgrtVar.mo37287puWeUzyhK()) {
                    zzgrtVar.mo37285lCixm();
                    String str2 = this.f41626jtfZsNJMlC;
                    if (str2 != null ? str2.equals(zzgrtVar.mo37284fZsNJMl()) : zzgrtVar.mo37284fZsNJMl() == null) {
                        zzgrtVar.mo37289YbLdHgwGPDjtfZsN();
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f41625zyhKqkFVOX.hashCode() ^ 1000003;
        String str = this.f41622EcrQTnpuWeUzy;
        int iHashCode2 = (((((iHashCode * 1000003) ^ (str == null ? 0 : str.hashCode())) * 1000003) ^ this.f41624ixm) * 1000003) ^ Float.floatToIntBits(this.f41623RSAaYb);
        int i = this.f41627oBRSAaY;
        String str2 = this.f41626jtfZsNJMlC;
        return ((((iHashCode2 * 1525764945) ^ i) * (-721379959)) ^ (str2 != null ? str2.hashCode() : 0)) * 1000003;
    }

    public final String toString() {
        String string = this.f41625zyhKqkFVOX.toString();
        int length = string.length();
        String str = this.f41622EcrQTnpuWeUzy;
        int length2 = String.valueOf(str).length();
        int i = this.f41624ixm;
        int length3 = String.valueOf(i).length();
        float f = this.f41623RSAaYb;
        int length4 = String.valueOf(f).length();
        int i2 = this.f41627oBRSAaY;
        int length5 = String.valueOf(i2).length();
        String str2 = this.f41626jtfZsNJMlC;
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 16 + length3 + 23 + length4 + 65 + length5 + 33 + String.valueOf(str2).length() + 30);
        sb.append("OverlayDisplayShowRequest{windowToken=");
        sb.append(string);
        sb.append(", appId=");
        sb.append(str);
        sb.append(", layoutGravity=");
        sb.append(i);
        sb.append(", layoutVerticalMargin=");
        sb.append(f);
        sb.append(", displayMode=0, triggerMode=0, sessionToken=null, windowWidthPx=");
        sb.append(i2);
        sb.append(", deeplinkUrl=null, adFieldEnifd=");
        sb.append(str2);
        sb.append(", thirdPartyAuthCallerId=null}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String mo37282EcrQTnpuWeUzy() {
        return this.f41622EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float mo37283RSAaYb() {
        return this.f41623RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final String mo37284fZsNJMl() {
        return this.f41626jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final String mo37285lCixm() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int mo37286ixm() {
        return this.f41624ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int mo37287puWeUzyhK() {
        return this.f41627oBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final IBinder mo37288zyhKqkFVOX() {
        return this.f41625zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final String mo37289YbLdHgwGPDjtfZsN() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int mo37290jtfZsNJMlC() {
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final String mo37291qkFVOXoBRSAaY() {
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzgrt
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int mo37292oBRSAaY() {
        return 0;
    }
}
