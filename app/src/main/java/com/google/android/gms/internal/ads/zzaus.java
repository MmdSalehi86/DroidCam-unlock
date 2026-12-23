package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.nio.ByteBuffer;
import java.util.Date;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaus extends zzimd {

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public long f28422xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public zzimn f28423OXoBRS;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public Date f28424EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public long f28425XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public long f28426eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public double f28427OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public Date f28428Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public float f28429YbLdHgw;

    public zzaus() {
        super("mvhd");
        this.f28427OXoBRSAa = 1.0d;
        this.f28429YbLdHgw = 1.0f;
        this.f28423OXoBRS = zzimn.f43692fZsNJMl;
    }

    public final String toString() {
        return "MovieHeaderBox[creationTime=" + this.f28424EcrQTnpuWeU + ";modificationTime=" + this.f28428Cixm + ";timescale=" + this.f28425XoBRSAaYbLdHgw + ";duration=" + this.f28426eUzyhK + ";rate=" + this.f28427OXoBRSAa + ";volume=" + this.f28429YbLdHgw + ";matrix=" + this.f28423OXoBRS + ";nextTrackId=" + this.f28422xb13f1487 + "]";
    }

    @Override // com.google.android.gms.internal.ads.zzimb
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo30209RSAaYb(ByteBuffer byteBuffer) {
        m40035qkFVOXoBRSAaY(byteBuffer);
        if (m40034jtfZsNJMlC() == 1) {
            this.f28424EcrQTnpuWeU = zzimi.m40040zyhKqkFVOX(zzauo.m30202RSAaYb(byteBuffer));
            this.f28428Cixm = zzimi.m40040zyhKqkFVOX(zzauo.m30202RSAaYb(byteBuffer));
            this.f28425XoBRSAaYbLdHgw = zzauo.m30204zyhKqkFVOX(byteBuffer);
            this.f28426eUzyhK = zzauo.m30202RSAaYb(byteBuffer);
        } else {
            this.f28424EcrQTnpuWeU = zzimi.m40040zyhKqkFVOX(zzauo.m30204zyhKqkFVOX(byteBuffer));
            this.f28428Cixm = zzimi.m40040zyhKqkFVOX(zzauo.m30204zyhKqkFVOX(byteBuffer));
            this.f28425XoBRSAaYbLdHgw = zzauo.m30204zyhKqkFVOX(byteBuffer);
            this.f28426eUzyhK = zzauo.m30204zyhKqkFVOX(byteBuffer);
        }
        this.f28427OXoBRSAa = zzauo.m30206oBRSAaY(byteBuffer);
        byte[] bArr = new byte[2];
        byteBuffer.get(bArr);
        this.f28429YbLdHgw = ((short) ((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((short) (65280 & (bArr[0] << 8))))) / 256.0f;
        zzauo.m30201EcrQTnpuWeUzy(byteBuffer);
        zzauo.m30204zyhKqkFVOX(byteBuffer);
        zzauo.m30204zyhKqkFVOX(byteBuffer);
        this.f28423OXoBRS = new zzimn(zzauo.m30206oBRSAaY(byteBuffer), zzauo.m30206oBRSAaY(byteBuffer), zzauo.m30206oBRSAaY(byteBuffer), zzauo.m30206oBRSAaY(byteBuffer), zzauo.m30205jtfZsNJMlC(byteBuffer), zzauo.m30205jtfZsNJMlC(byteBuffer), zzauo.m30205jtfZsNJMlC(byteBuffer), zzauo.m30206oBRSAaY(byteBuffer), zzauo.m30206oBRSAaY(byteBuffer));
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        byteBuffer.getInt();
        this.f28422xb13f1487 = zzauo.m30204zyhKqkFVOX(byteBuffer);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long m30210lCixm() {
        return this.f28426eUzyhK;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final long m30211puWeUzyhK() {
        return this.f28425XoBRSAaYbLdHgw;
    }
}
