package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.view.Surface;
import com.dev47apps.obsdroidcam.LH;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzwg implements zzvj {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzvf f44995EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MediaCodec f44996zyhKqkFVOX;

    public /* synthetic */ zzwg(MediaCodec mediaCodec, zzvf zzvfVar, byte[] bArr) {
        this.f44996zyhKqkFVOX = mediaCodec;
        this.f44995EcrQTnpuWeUzy = zzvfVar;
        if (Build.VERSION.SDK_INT < 35 || zzvfVar == null) {
            return;
        }
        zzvfVar.m41084EcrQTnpuWeUzy(mediaCodec);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ void mo41029EcrQTnpuWeUzy(Runnable runnable) {
        LH.m18019zyhKqkFVOX(this, runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ */
    public final void mo41030yhKqkFVOX(Bundle bundle) {
        this.f44996zyhKqkFVOX.setParameters(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo41031DjtfZs(int i, boolean z) {
        this.f44996zyhKqkFVOX.releaseOutputBuffer(i, false);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo41032RSAaYb(Surface surface) {
        this.f44996zyhKqkFVOX.setOutputSurface(surface);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final void mo41033fZsNJMl() {
        this.f44996zyhKqkFVOX.flush();
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
    public final void mo41034EcrQTnpuWeU() {
        this.f44996zyhKqkFVOX.detachOutputSurface();
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo41035lCixm() {
        zzvf zzvfVar;
        try {
            int i = Build.VERSION.SDK_INT;
            if (i >= 30 && i < 33) {
                this.f44996zyhKqkFVOX.stop();
            }
            if (i >= 35 && this.f44995EcrQTnpuWeUzy != null) {
            }
        } finally {
            if (Build.VERSION.SDK_INT >= 35 && (zzvfVar = this.f44995EcrQTnpuWeUzy) != null) {
                zzvfVar.m41086ixm(this.f44996zyhKqkFVOX);
            }
            this.f44996zyhKqkFVOX.release();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final int mo41037ixm() {
        return this.f44996zyhKqkFVOX.dequeueInputBuffer(0L);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG */
    public final void mo41038YbLdHgwG(int i) {
        this.f44996zyhKqkFVOX.setVideoScalingMode(i);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá */
    public final ByteBuffer mo41039YbLdHgw(int i) {
        return this.f44996zyhKqkFVOX.getInputBuffer(i);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo41040puWeUzyhK(int i, int i2, zzis zzisVar, long j, int i3) {
        this.f44996zyhKqkFVOX.queueSecureInputBuffer(i, 0, zzisVar.m40083EcrQTnpuWeUzy(), j, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo41041zyhKqkFVOX(int i, int i2, int i3, long j, int i4) {
        this.f44996zyhKqkFVOX.queueInputBuffer(i, 0, i3, j, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public /* synthetic */ boolean mo41042YbLdHgwGPDjtfZsN(zzvi zzviVar) {
        return LH.m18018EcrQTnpuWeUzy(this, zzviVar);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo41044jtfZsNJMlC(List list) {
        this.f44996zyhKqkFVOX.subscribeToVendorParameters(list);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final int mo41045qkFVOXoBRSAaY(MediaCodec.BufferInfo bufferInfo) {
        int iDequeueOutputBuffer;
        do {
            iDequeueOutputBuffer = this.f44996zyhKqkFVOX.dequeueOutputBuffer(bufferInfo, 0L);
        } while (iDequeueOutputBuffer == -3);
        return iDequeueOutputBuffer;
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public final void mo41046zyhKqkFVOX(int i, long j) {
        this.f44996zyhKqkFVOX.releaseOutputBuffer(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final MediaFormat mo41047oBRSAaY() {
        return this.f44996zyhKqkFVOX.getOutputFormat();
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public final ByteBuffer mo41048jtfZsNJMl(int i) {
        return this.f44996zyhKqkFVOX.getOutputBuffer(i);
    }
}
