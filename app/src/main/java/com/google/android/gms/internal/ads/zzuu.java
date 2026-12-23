package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Trace;
import android.view.Surface;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzuu implements zzvj {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzuz f44794EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzvf f44795RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzvk f44796ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final MediaCodec f44797zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f44798jtfZsNJMlC = 0;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f44799oBRSAaY;

    public /* synthetic */ zzuu(MediaCodec mediaCodec, HandlerThread handlerThread, zzvk zzvkVar, zzvf zzvfVar, byte[] bArr) {
        this.f44797zyhKqkFVOX = mediaCodec;
        this.f44794EcrQTnpuWeUzy = new zzuz(handlerThread);
        this.f44796ixm = zzvkVar;
        this.f44795RSAaYb = zzvfVar;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static String m41026DjtfZsNJMl(int i, String str) {
        StringBuilder sb = new StringBuilder(str);
        if (i == 1) {
            sb.append("Audio");
        } else if (i == 2) {
            sb.append("Video");
        } else {
            sb.append("Unknown(");
            sb.append(i);
            sb.append(")");
        }
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void mo41029EcrQTnpuWeUzy(final Runnable runnable) {
        this.f44794EcrQTnpuWeUzy.m41067ixm(new Runnable() { // from class: com.google.android.gms.internal.ads.zzuq
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f44788hKqkFVOX.m41036qkFVOXoB(runnable);
            }
        });
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void mo41030yhKqkFVOX(Bundle bundle) {
        this.f44796ixm.mo41058jtfZsNJMlC(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void mo41031DjtfZs(int i, boolean z) {
        this.f44797zyhKqkFVOX.releaseOutputBuffer(i, false);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo41032RSAaYb(Surface surface) {
        this.f44797zyhKqkFVOX.setOutputSurface(surface);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void mo41033fZsNJMl() {
        this.f44796ixm.mo41055ixm();
        MediaCodec mediaCodec = this.f44797zyhKqkFVOX;
        mediaCodec.flush();
        this.f44794EcrQTnpuWeUzy.m41072qkFVOXoBRSAaY();
        mediaCodec.start();
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo41034EcrQTnpuWeU() {
        this.f44797zyhKqkFVOX.detachOutputSurface();
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void mo41035lCixm() {
        zzvf zzvfVar;
        zzvf zzvfVar2;
        try {
            try {
                if (this.f44798jtfZsNJMlC == 1) {
                    this.f44796ixm.mo41054RSAaYb();
                    this.f44794EcrQTnpuWeUzy.m41061EcrQTnpuWeUzy();
                }
                this.f44798jtfZsNJMlC = 2;
            } finally {
                if (!this.f44799oBRSAaY) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 30 && i < 33) {
                        this.f44797zyhKqkFVOX.stop();
                    }
                    if (i >= 35 && (zzvfVar2 = this.f44795RSAaYb) != null) {
                        zzvfVar2.m41086ixm(this.f44797zyhKqkFVOX);
                    }
                    this.f44797zyhKqkFVOX.release();
                    this.f44799oBRSAaY = true;
                }
            }
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 35 && (zzvfVar = this.f44795RSAaYb) != null) {
                zzvfVar.m41086ixm(this.f44797zyhKqkFVOX);
            }
            this.f44797zyhKqkFVOX.release();
            this.f44799oBRSAaY = true;
            throw th;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final /* synthetic */ void m41036qkFVOXoB(Runnable runnable) {
        this.f44796ixm.mo41060oBRSAaY();
        this.f44794EcrQTnpuWeUzy.m41067ixm(runnable);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int mo41037ixm() {
        this.f44796ixm.mo41060oBRSAaY();
        return this.f44794EcrQTnpuWeUzy.m41063RSAaYb();
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final void mo41038YbLdHgwG(int i) {
        this.f44797zyhKqkFVOX.setVideoScalingMode(i);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final ByteBuffer mo41039YbLdHgw(int i) {
        return this.f44797zyhKqkFVOX.getInputBuffer(i);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void mo41040puWeUzyhK(int i, int i2, zzis zzisVar, long j, int i3) {
        this.f44796ixm.mo41059qkFVOXoBRSAaY(i, 0, zzisVar, j, i3);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo41041zyhKqkFVOX(int i, int i2, int i3, long j, int i4) {
        this.f44796ixm.mo41053EcrQTnpuWeUzy(i, 0, i3, j, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean mo41042YbLdHgwGPDjtfZsN(zzvi zzviVar) {
        this.f44794EcrQTnpuWeUzy.m41068puWeUzyhK(zzviVar);
        return true;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ void m41043zyhKq(MediaFormat mediaFormat, Surface surface, MediaCrypto mediaCrypto, int i) {
        zzvf zzvfVar;
        zzuz zzuzVar = this.f44794EcrQTnpuWeUzy;
        MediaCodec mediaCodec = this.f44797zyhKqkFVOX;
        zzuzVar.m41069zyhKqkFVOX(mediaCodec);
        Trace.beginSection("configureCodec");
        mediaCodec.configure(mediaFormat, surface, (MediaCrypto) null, i);
        Trace.endSection();
        this.f44796ixm.mo41057zyhKqkFVOX();
        Trace.beginSection("startCodec");
        mediaCodec.start();
        Trace.endSection();
        if (Build.VERSION.SDK_INT >= 35 && (zzvfVar = this.f44795RSAaYb) != null) {
            zzvfVar.m41084EcrQTnpuWeUzy(mediaCodec);
        }
        this.f44798jtfZsNJMlC = 1;
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void mo41044jtfZsNJMlC(List list) {
        this.f44797zyhKqkFVOX.subscribeToVendorParameters(list);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int mo41045qkFVOXoBRSAaY(MediaCodec.BufferInfo bufferInfo) {
        this.f44796ixm.mo41060oBRSAaY();
        return this.f44794EcrQTnpuWeUzy.m41073oBRSAaY(bufferInfo);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void mo41046zyhKqkFVOX(int i, long j) {
        this.f44797zyhKqkFVOX.releaseOutputBuffer(i, j);
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final MediaFormat mo41047oBRSAaY() {
        return this.f44794EcrQTnpuWeUzy.m41071jtfZsNJMlC();
    }

    @Override // com.google.android.gms.internal.ads.zzvj
    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final ByteBuffer mo41048jtfZsNJMl(int i) {
        return this.f44797zyhKqkFVOX.getOutputBuffer(i);
    }
}
