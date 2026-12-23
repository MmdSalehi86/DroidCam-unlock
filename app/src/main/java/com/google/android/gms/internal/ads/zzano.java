package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.dev47apps.obsdroidcam.BE;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzano implements zzahk {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzanj f27592EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f27594lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public zzv f27596puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzahk f27597zyhKqkFVOX;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public zzanl f27599qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f27593RSAaYb = 0;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f27600oBRSAaY = 0;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public byte[] f27598jtfZsNJMlC = zzfl.f39464EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzet f27595ixm = new zzet();

    public zzano(zzahk zzahkVar, zzanj zzanjVar) {
        this.f27597zyhKqkFVOX = zzahkVar;
        this.f27592EcrQTnpuWeUzy = zzanjVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final /* synthetic */ void m29773EcrQTnpuWeUzy(long j, int i, zzand zzandVar) {
        this.f27596puWeUzyhK.getClass();
        zzgwm zzgwmVar = zzandVar.f27582zyhKqkFVOX;
        long j2 = zzandVar.f27581ixm;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zzgwmVar.size());
        Iterator<E> it = zzgwmVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzcx) it.next()).m33372EcrQTnpuWeUzy());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong("d", j2);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        zzet zzetVar = this.f27595ixm;
        int length = bArrMarshall.length;
        zzetVar.m35149VOXoBRSAa(bArrMarshall, length);
        zzahk zzahkVar = this.f27597zyhKqkFVOX;
        zzahkVar.mo29389ixm(zzetVar, length);
        long j3 = zzandVar.f27580EcrQTnpuWeUzy;
        if (j3 == -9223372036854775807L) {
            zzgtj.m37382lCixm(this.f27596puWeUzyhK.f44846lCixm == Long.MAX_VALUE);
        } else {
            long j4 = this.f27596puWeUzyhK.f44846lCixm;
            j = j4 == Long.MAX_VALUE ? j + j3 : j3 + j4;
        }
        zzahkVar.mo29393oBRSAaY(j, i | 1, length, 0, null);
    }

    @Override // com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo29387RSAaYb(zzet zzetVar, int i, int i2) {
        if (this.f27599qkFVOXoBRSAaY == null) {
            this.f27597zyhKqkFVOX.mo29387RSAaYb(zzetVar, i, i2);
            return;
        }
        m29774fZsNJMl(i);
        zzetVar.m35160OXoBRSAa(this.f27598jtfZsNJMlC, this.f27600oBRSAaY, i);
        this.f27600oBRSAaY += i;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m29774fZsNJMl(int i) {
        int length = this.f27598jtfZsNJMlC.length;
        int i2 = this.f27600oBRSAaY;
        if (length - i2 >= i) {
            return;
        }
        int i3 = i2 - this.f27593RSAaYb;
        int iMax = Math.max(i3 + i3, i + i3);
        byte[] bArr = this.f27598jtfZsNJMlC;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f27593RSAaYb, bArr2, 0, i3);
        this.f27593RSAaYb = 0;
        this.f27600oBRSAaY = i3;
        this.f27598jtfZsNJMlC = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final int mo29388lCixm(zzj zzjVar, int i, boolean z, int i2) throws EOFException {
        if (this.f27599qkFVOXoBRSAaY == null) {
            return this.f27597zyhKqkFVOX.mo29388lCixm(zzjVar, i, z, 0);
        }
        m29774fZsNJMl(i);
        int iMo29380VOXoBRSAaYb = zzjVar.mo29380VOXoBRSAaYb(this.f27598jtfZsNJMlC, this.f27600oBRSAaY, i);
        if (iMo29380VOXoBRSAaYb != -1) {
            this.f27600oBRSAaY += iMo29380VOXoBRSAaYb;
            return iMo29380VOXoBRSAaYb;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public /* synthetic */ void mo29389ixm(zzet zzetVar, int i) {
        BE.m16997ixm(this, zzetVar, i);
    }

    @Override // com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo29390puWeUzyhK(zzv zzvVar) {
        String str = zzvVar.f44838EcrQTnpuWeU;
        str.getClass();
        zzgtj.m37387zyhKqkFVOX(zzas.m30069jtfZsNJMlC(str) == 3);
        if (!zzvVar.equals(this.f27596puWeUzyhK)) {
            this.f27596puWeUzyhK = zzvVar;
            zzanj zzanjVar = this.f27592EcrQTnpuWeUzy;
            this.f27599qkFVOXoBRSAaY = zzanjVar.mo29764EcrQTnpuWeUzy(zzvVar) ? zzanjVar.mo29765ixm(zzvVar) : null;
        }
        if (this.f27599qkFVOXoBRSAaY == null) {
            this.f27597zyhKqkFVOX.mo29390puWeUzyhK(zzvVar);
            return;
        }
        zzahk zzahkVar = this.f27597zyhKqkFVOX;
        zzt zztVarM41078zyhKqkFVOX = zzvVar.m41078zyhKqkFVOX();
        zztVarM41078zyhKqkFVOX.m40864xm("application/x-media3-cues");
        zztVarM41078zyhKqkFVOX.m40898jtfZsNJMl(str);
        zztVarM41078zyhKqkFVOX.m40896oBRSAaYbLdHgwGPD(Long.MAX_VALUE);
        zztVarM41078zyhKqkFVOX.m40860qkFVOXoB(this.f27592EcrQTnpuWeUzy.mo29766zyhKqkFVOX(zzvVar));
        zzahkVar.mo29390puWeUzyhK(zztVarM41078zyhKqkFVOX.m40858RSAaYbLdHgwGP());
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m29775zyhKqkFVOX(boolean z) {
        this.f27594lCixm = true;
    }

    @Override // com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public /* synthetic */ void mo29391jtfZsNJMlC(long j) {
        BE.m16998zyhKqkFVOX(this, j);
    }

    @Override // com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public /* synthetic */ int mo29392qkFVOXoBRSAaY(zzj zzjVar, int i, boolean z) {
        return BE.m16996EcrQTnpuWeUzy(this, zzjVar, i, z);
    }

    @Override // com.google.android.gms.internal.ads.zzahk
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo29393oBRSAaY(final long j, final int i, int i2, int i3, zzahj zzahjVar) {
        if (this.f27599qkFVOXoBRSAaY == null) {
            this.f27597zyhKqkFVOX.mo29393oBRSAaY(j, i, i2, i3, zzahjVar);
            return;
        }
        zzgtj.m37377EcrQTnpuWeUzy(zzahjVar == null, "DRM on subtitles is not supported");
        int i4 = (this.f27600oBRSAaY - i3) - i2;
        try {
            this.f27599qkFVOXoBRSAaY.mo29772zyhKqkFVOX(this.f27598jtfZsNJMlC, i4, i2, zzank.m29771zyhKqkFVOX(), new zzdt() { // from class: com.google.android.gms.internal.ads.zzann
                @Override // com.google.android.gms.internal.ads.zzdt
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo29002RSAaYb(Object obj) {
                    this.f27591zyhKqkFVOX.m29773EcrQTnpuWeUzy(j, i, (zzand) obj);
                }
            });
        } catch (RuntimeException e) {
            if (!this.f27594lCixm) {
                throw e;
            }
            zzeg.m34737RSAaYb("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e);
        }
        int i5 = i4 + i2;
        this.f27593RSAaYb = i5;
        if (i5 == this.f27600oBRSAaY) {
            this.f27593RSAaYb = 0;
            this.f27600oBRSAaY = 0;
        }
    }
}
