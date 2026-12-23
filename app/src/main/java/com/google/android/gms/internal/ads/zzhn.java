package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.util.Base64;
import androidx.emoji2.fD.IlwauBJaofeFM;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhn extends zzhh {

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f42601puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public byte[] f42602jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f42603qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzht f42604oBRSAaY;

    public zzhn() {
        super(false);
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        zzht zzhtVar = this.f42604oBRSAaY;
        if (zzhtVar != null) {
            return zzhtVar.f42773zyhKqkFVOX;
        }
        return null;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        if (this.f42602jtfZsNJMlC != null) {
            this.f42602jtfZsNJMlC = null;
            m38026jtfZsNJMlC();
        }
        this.f42604oBRSAaY = null;
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int i3 = this.f42601puWeUzyhK;
        if (i3 == 0) {
            return -1;
        }
        int iMin = Math.min(i2, i3);
        byte[] bArr2 = this.f42602jtfZsNJMlC;
        String str = zzfl.f39469zyhKqkFVOX;
        System.arraycopy(bArr2, this.f42603qkFVOXoBRSAaY, bArr, i, iMin);
        this.f42603qkFVOXoBRSAaY += iMin;
        this.f42601puWeUzyhK -= iMin;
        m38027oBRSAaY(iMin);
        return iMin;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzhq, zzat {
        m38025ixm(zzhtVar);
        this.f42604oBRSAaY = zzhtVar;
        Uri uriNormalizeScheme = zzhtVar.f42773zyhKqkFVOX.normalizeScheme();
        String scheme = uriNormalizeScheme.getScheme();
        zzgtj.m37390jtfZsNJMlC(wpHIHuNE.pBrcQbMaGay.equals(scheme), "Unsupported scheme: %s", scheme);
        String schemeSpecificPart = uriNormalizeScheme.getSchemeSpecificPart();
        String str = zzfl.f39469zyhKqkFVOX;
        String[] strArrSplit = schemeSpecificPart.split(",", -1);
        if (strArrSplit.length == 2) {
            String str2 = strArrSplit[1];
            if (strArrSplit[0].contains(";base64")) {
                try {
                    this.f42602jtfZsNJMlC = Base64.decode(str2, 0);
                } catch (IllegalArgumentException e) {
                    throw zzat.m30126zyhKqkFVOX(IlwauBJaofeFM.arRpGmt.concat(String.valueOf(str2)), e);
                }
            } else {
                this.f42602jtfZsNJMlC = URLDecoder.decode(str2, StandardCharsets.US_ASCII.name()).getBytes(StandardCharsets.UTF_8);
            }
            long j = zzhtVar.f42776oBRSAaY;
            int length = this.f42602jtfZsNJMlC.length;
            if (j <= length) {
                int i = (int) j;
                this.f42603qkFVOXoBRSAaY = i;
                int i2 = length - i;
                this.f42601puWeUzyhK = i2;
                long j2 = zzhtVar.f42774jtfZsNJMlC;
                if (j2 != -1) {
                    this.f42601puWeUzyhK = (int) Math.min(i2, j2);
                }
                m38024RSAaYb(zzhtVar);
                if (j2 != -1) {
                    return j2;
                }
                return this.f42601puWeUzyhK;
            }
            this.f42602jtfZsNJMlC = null;
            throw new zzhq(2008);
        }
        throw zzat.m30126zyhKqkFVOX("Unexpected URI format: ".concat(String.valueOf(uriNormalizeScheme)), null);
    }
}
