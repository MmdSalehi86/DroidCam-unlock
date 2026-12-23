package com.google.android.gms.internal.ads;

import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhk extends zzhh {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f42468fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f42469lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f42470puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public Uri f42471jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public byte[] f42472qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhj f42473oBRSAaY;

    public zzhk(final byte[] bArr) {
        zzhj zzhjVar = new zzhj() { // from class: com.google.android.gms.internal.ads.zzhi
            @Override // com.google.android.gms.internal.ads.zzhj
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final /* synthetic */ byte[] mo38059zyhKqkFVOX(Uri uri) {
                return bArr;
            }
        };
        super(false);
        this.f42473oBRSAaY = zzhjVar;
        zzgtj.m37387zyhKqkFVOX(bArr.length > 0);
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        return this.f42471jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzhq {
        m38025ixm(zzhtVar);
        Uri uri = zzhtVar.f42773zyhKqkFVOX;
        this.f42471jtfZsNJMlC = uri;
        byte[] bArrMo38059zyhKqkFVOX = this.f42473oBRSAaY.mo38059zyhKqkFVOX(uri);
        this.f42472qkFVOXoBRSAaY = bArrMo38059zyhKqkFVOX;
        long j = zzhtVar.f42776oBRSAaY;
        int length = bArrMo38059zyhKqkFVOX.length;
        if (j > length) {
            throw new zzhq(2008);
        }
        int i = (int) j;
        this.f42470puWeUzyhK = i;
        int i2 = length - i;
        this.f42469lCixm = i2;
        long j2 = zzhtVar.f42774jtfZsNJMlC;
        if (j2 != -1) {
            this.f42469lCixm = (int) Math.min(i2, j2);
        }
        this.f42468fZsNJMl = true;
        m38024RSAaYb(zzhtVar);
        return j2 != -1 ? j2 : this.f42469lCixm;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        if (this.f42468fZsNJMl) {
            this.f42468fZsNJMl = false;
            m38026jtfZsNJMlC();
        }
        this.f42471jtfZsNJMlC = null;
        this.f42472qkFVOXoBRSAaY = null;
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f42469lCixm;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.f42472qkFVOXoBRSAaY;
        bArr2.getClass();
        System.arraycopy(bArr2, this.f42470puWeUzyhK, bArr, i, iMin);
        this.f42470puWeUzyhK += iMin;
        this.f42469lCixm -= iMin;
        m38027oBRSAaY(iMin);
        return iMin;
    }
}
