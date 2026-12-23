package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: loaded from: classes2.dex */
abstract class zzpq extends zzpv {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f45761RSAaYb;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f45762jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f45763qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f45764oBRSAaY;

    public zzpq(int i) {
        super(null);
        if (i < 0) {
            throw new IllegalArgumentException("bufferSize must be >= 0");
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.f45761RSAaYb = bArr;
        this.f45764oBRSAaY = bArr.length;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int mo41817DjtfZs() {
        throw null;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m41818lCixm(int i) {
        int i2 = this.f45762jtfZsNJMlC;
        byte[] bArr = this.f45761RSAaYb;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.f45762jtfZsNJMlC = i2 + 4;
        this.f45763qkFVOXoBRSAaY += 4;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m41819EcrQTnpuWeU(int i) {
        if (!zzpv.f45770ixm) {
            while ((i & (-128)) != 0) {
                byte[] bArr = this.f45761RSAaYb;
                int i2 = this.f45762jtfZsNJMlC;
                this.f45762jtfZsNJMlC = i2 + 1;
                bArr[i2] = (byte) (i | 128);
                this.f45763qkFVOXoBRSAaY++;
                i >>>= 7;
            }
            byte[] bArr2 = this.f45761RSAaYb;
            int i3 = this.f45762jtfZsNJMlC;
            this.f45762jtfZsNJMlC = i3 + 1;
            bArr2[i3] = (byte) i;
            this.f45763qkFVOXoBRSAaY++;
            return;
        }
        long j = this.f45762jtfZsNJMlC;
        while ((i & (-128)) != 0) {
            byte[] bArr3 = this.f45761RSAaYb;
            int i4 = this.f45762jtfZsNJMlC;
            this.f45762jtfZsNJMlC = i4 + 1;
            zzsw.m42111DjtfZsNJMl(bArr3, i4, (byte) (i | 128));
            i >>>= 7;
        }
        byte[] bArr4 = this.f45761RSAaYb;
        int i5 = this.f45762jtfZsNJMlC;
        this.f45762jtfZsNJMlC = i5 + 1;
        zzsw.m42111DjtfZsNJMl(bArr4, i5, (byte) i);
        this.f45763qkFVOXoBRSAaY += (int) (((long) this.f45762jtfZsNJMlC) - j);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m41820zyhKqkFVO(byte b) {
        byte[] bArr = this.f45761RSAaYb;
        int i = this.f45762jtfZsNJMlC;
        bArr[i] = b;
        this.f45762jtfZsNJMlC = i + 1;
        this.f45763qkFVOXoBRSAaY++;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m41821ZsNJMlCixm(long j) {
        int i = this.f45762jtfZsNJMlC;
        byte[] bArr = this.f45761RSAaYb;
        bArr[i] = (byte) j;
        bArr[i + 1] = (byte) (j >> 8);
        bArr[i + 2] = (byte) (j >> 16);
        bArr[i + 3] = (byte) (j >> 24);
        bArr[i + 4] = (byte) (j >> 32);
        bArr[i + 5] = (byte) (j >> 40);
        bArr[i + 6] = (byte) (j >> 48);
        bArr[i + 7] = (byte) (j >> 56);
        this.f45762jtfZsNJMlC = i + 8;
        this.f45763qkFVOXoBRSAaY += 8;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m41822Cixm(long j) {
        if (zzpv.f45770ixm) {
            long j2 = this.f45762jtfZsNJMlC;
            while (true) {
                int i = (int) j;
                if ((j & (-128)) == 0) {
                    byte[] bArr = this.f45761RSAaYb;
                    int i2 = this.f45762jtfZsNJMlC;
                    this.f45762jtfZsNJMlC = i2 + 1;
                    zzsw.m42111DjtfZsNJMl(bArr, i2, (byte) i);
                    this.f45763qkFVOXoBRSAaY += (int) (((long) this.f45762jtfZsNJMlC) - j2);
                    return;
                }
                byte[] bArr2 = this.f45761RSAaYb;
                int i3 = this.f45762jtfZsNJMlC;
                this.f45762jtfZsNJMlC = i3 + 1;
                zzsw.m42111DjtfZsNJMl(bArr2, i3, (byte) (i | 128));
                j >>>= 7;
            }
        } else {
            while (true) {
                int i4 = (int) j;
                if ((j & (-128)) == 0) {
                    byte[] bArr3 = this.f45761RSAaYb;
                    int i5 = this.f45762jtfZsNJMlC;
                    this.f45762jtfZsNJMlC = i5 + 1;
                    bArr3[i5] = (byte) i4;
                    this.f45763qkFVOXoBRSAaY++;
                    return;
                }
                byte[] bArr4 = this.f45761RSAaYb;
                int i6 = this.f45762jtfZsNJMlC;
                this.f45762jtfZsNJMlC = i6 + 1;
                bArr4[i6] = (byte) (i4 | 128);
                this.f45763qkFVOXoBRSAaY++;
                j >>>= 7;
            }
        }
    }
}
