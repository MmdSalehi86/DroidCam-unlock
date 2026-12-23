package com.google.android.gms.internal.ads;

import android.media.AudioTrack;

/* JADX INFO: loaded from: classes2.dex */
final class zzsg {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f44513EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f44514RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public long f44515lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzte f44516ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f44517puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzsf f44518zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f44519jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public long f44520qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public long f44521oBRSAaY;

    public zzsg(AudioTrack audioTrack, zzte zzteVar) {
        this.f44518zyhKqkFVOX = new zzsf(audioTrack);
        this.f44513EcrQTnpuWeUzy = audioTrack.getSampleRate();
        this.f44516ixm = zzteVar;
        m40802jtfZsNJMlC(0);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m40797EcrQTnpuWeUzy() {
        return this.f44514RSAaYb == 2;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m40798RSAaYb() {
        m40802jtfZsNJMlC(0);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean m40799ixm() {
        int i = this.f44514RSAaYb;
        return i == 0 || i == 1;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final long m40800puWeUzyhK(long j, long j2, long j3, float f) {
        return zzfl.m35693YbLdHgwGPDjtfZsN(j, this.f44513EcrQTnpuWeUzy) + zzfl.m35718Cixm(j3 - j2, f);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m40801zyhKqkFVOX(long j, float f, long j2, boolean z) {
        boolean z2;
        int i;
        if (z || j - this.f44520qkFVOXoBRSAaY >= this.f44519jtfZsNJMlC) {
            this.f44520qkFVOXoBRSAaY = j;
            zzsf zzsfVar = this.f44518zyhKqkFVOX;
            boolean zM40796zyhKqkFVOX = zzsfVar.m40796zyhKqkFVOX();
            if (zM40796zyhKqkFVOX) {
                long jM40794EcrQTnpuWeUzy = zzsfVar.m40794EcrQTnpuWeUzy();
                long jM40803qkFVOXoBRSAaY = m40803qkFVOXoBRSAaY(j, f);
                i = 2;
                if (Math.abs(jM40794EcrQTnpuWeUzy - j) > 5000000) {
                    zzte zzteVar = this.f44516ixm;
                    long jM40795ixm = zzsfVar.m40795ixm();
                    long jM40819OXoBRSAaYbL = ((zzsr) zzteVar).f44539zyhKqkFVOX.m40819OXoBRSAaYbL();
                    int length = String.valueOf(jM40795ixm).length();
                    int length2 = String.valueOf(jM40794EcrQTnpuWeUzy).length();
                    int length3 = String.valueOf(j).length();
                    StringBuilder sb = new StringBuilder(length + 52 + length2 + 2 + length3 + 2 + String.valueOf(j2).length() + 2 + String.valueOf(jM40819OXoBRSAaYbL).length());
                    sb.append("Spurious audio timestamp (system clock mismatch): ");
                    sb.append(jM40795ixm);
                    sb.append(", ");
                    sb.append(jM40794EcrQTnpuWeUzy);
                    sb.append(", ");
                    sb.append(j);
                    sb.append(", ");
                    sb.append(j2);
                    sb.append(", ");
                    sb.append(jM40819OXoBRSAaYbL);
                    zzeg.m34738ixm("AudioTrackAudioOutput", sb.toString());
                    m40802jtfZsNJMlC(4);
                    z2 = zM40796zyhKqkFVOX;
                } else if (Math.abs(jM40803qkFVOXoBRSAaY - j2) > 5000000) {
                    zzte zzteVar2 = this.f44516ixm;
                    long jM40795ixm2 = zzsfVar.m40795ixm();
                    long jM40819OXoBRSAaYbL2 = ((zzsr) zzteVar2).f44539zyhKqkFVOX.m40819OXoBRSAaYbL();
                    int length4 = String.valueOf(jM40795ixm2).length();
                    int length5 = String.valueOf(jM40794EcrQTnpuWeUzy).length();
                    int length6 = String.valueOf(j).length();
                    int length7 = length4 + 54 + length5 + 2 + length6 + 2 + String.valueOf(j2).length() + 2;
                    z2 = zM40796zyhKqkFVOX;
                    StringBuilder sb2 = new StringBuilder(length7 + String.valueOf(jM40819OXoBRSAaYbL2).length());
                    sb2.append("Spurious audio timestamp (frame position mismatch): ");
                    sb2.append(jM40795ixm2);
                    sb2.append(", ");
                    sb2.append(jM40794EcrQTnpuWeUzy);
                    sb2.append(", ");
                    sb2.append(j);
                    sb2.append(", ");
                    sb2.append(j2);
                    sb2.append(", ");
                    sb2.append(jM40819OXoBRSAaYbL2);
                    zzeg.m34738ixm("AudioTrackAudioOutput", sb2.toString());
                    m40802jtfZsNJMlC(4);
                } else {
                    z2 = zM40796zyhKqkFVOX;
                    if (this.f44514RSAaYb == 4) {
                        m40802jtfZsNJMlC(0);
                    }
                }
            } else {
                z2 = zM40796zyhKqkFVOX;
                i = 2;
            }
            int i2 = this.f44514RSAaYb;
            if (i2 == 0) {
                if (!z2) {
                    if (j - this.f44521oBRSAaY > 500000) {
                        m40802jtfZsNJMlC(3);
                        return;
                    }
                    return;
                } else {
                    if (zzsfVar.m40794EcrQTnpuWeUzy() >= this.f44521oBRSAaY) {
                        this.f44517puWeUzyhK = zzsfVar.m40795ixm();
                        this.f44515lCixm = zzsfVar.m40794EcrQTnpuWeUzy();
                        m40802jtfZsNJMlC(1);
                        return;
                    }
                    return;
                }
            }
            if (i2 != 1) {
                if (i2 == i) {
                    if (z2) {
                        return;
                    }
                    m40802jtfZsNJMlC(0);
                    return;
                } else {
                    if (i2 == 3 && z2) {
                        m40802jtfZsNJMlC(0);
                        return;
                    }
                    return;
                }
            }
            if (!z2) {
                m40802jtfZsNJMlC(0);
                return;
            }
            long jM40795ixm3 = zzsfVar.m40795ixm();
            long j3 = this.f44517puWeUzyhK;
            if (jM40795ixm3 > j3) {
                if (Math.abs(m40803qkFVOXoBRSAaY(j, f) - m40800puWeUzyhK(j3, this.f44515lCixm, j, f)) < 1000) {
                    m40802jtfZsNJMlC(2);
                    return;
                }
            }
            if (j - this.f44521oBRSAaY > 2000000) {
                m40802jtfZsNJMlC(3);
            } else {
                this.f44517puWeUzyhK = zzsfVar.m40795ixm();
                this.f44515lCixm = zzsfVar.m40794EcrQTnpuWeUzy();
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m40802jtfZsNJMlC(int i) {
        this.f44514RSAaYb = i;
        long j = 10000;
        if (i == 0) {
            this.f44520qkFVOXoBRSAaY = 0L;
            this.f44517puWeUzyhK = -1L;
            this.f44515lCixm = -9223372036854775807L;
            this.f44521oBRSAaY = System.nanoTime() / 1000;
        } else {
            if (i == 1) {
                this.f44519jtfZsNJMlC = 10000L;
                return;
            }
            j = (i == 2 || i == 3) ? 10000000L : 500000L;
        }
        this.f44519jtfZsNJMlC = j;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long m40803qkFVOXoBRSAaY(long j, float f) {
        zzsf zzsfVar = this.f44518zyhKqkFVOX;
        return m40800puWeUzyhK(zzsfVar.m40795ixm(), zzsfVar.m40794EcrQTnpuWeUzy(), j, f);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long m40804oBRSAaY(long j, float f) {
        return m40803qkFVOXoBRSAaY(j, f);
    }
}
