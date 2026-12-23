package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioDeviceInfo;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import android.os.Looper;
import android.util.Pair;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zztd implements zzrf {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zztc f44613EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzef f44614RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzth f44615fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Context f44616lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final float f44617ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Looper f44618puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f44619zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public zzqh f44620jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public zzqn f44621qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public zzdo f44622oBRSAaY;

    public /* synthetic */ zztd(zztb zztbVar, byte[] bArr) {
        this.f44619zyhKqkFVOX = zztbVar.m40901RSAaYb();
        zzth zzthVarM40905qkFVOXoBRSAaY = zztbVar.m40905qkFVOXoBRSAaY();
        zzthVarM40905qkFVOXoBRSAaY.getClass();
        this.f44615fZsNJMl = zzthVarM40905qkFVOXoBRSAaY;
        this.f44620jtfZsNJMlC = zztbVar.m40906oBRSAaY();
        this.f44613EcrQTnpuWeUzy = zztbVar.m40901RSAaYb() != null ? new zztc(this, null) : null;
        this.f44617ixm = 8.0f;
        this.f44622oBRSAaY = zzdo.f35818zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static String m40907qkFVOXoB(Looper looper) {
        return looper == null ? "null" : looper.getThread().getName();
    }

    @Override // com.google.android.gms.internal.ads.zzrf
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final zzre mo40725EcrQTnpuWeUzy(zzqy zzqyVar) throws zzqw {
        int i;
        int iIntValue;
        int i2;
        int iM35711qkFVOXoBRSAaY;
        int i3;
        m40912YbLdHgwGPDjtfZsN(zzqyVar);
        zzv zzvVar = zzqyVar.f44432zyhKqkFVOX;
        String str = zzvVar.f44838EcrQTnpuWeU;
        if (Objects.equals(str, "audio/raw")) {
            int i4 = zzvVar.f44844XoBRSAaYbLdHgw;
            zzgtj.m37387zyhKqkFVOX(zzfl.m35673RSAaYb(i4));
            i = zzvVar.f44854Cixm;
            int i5 = zzvVar.f44841EcrQTnpuWeU;
            iIntValue = zzfl.m35714oBRSAaY(i5);
            iM35711qkFVOXoBRSAaY = zzfl.m35711qkFVOXoBRSAaY(i4) * i5;
            i3 = i4;
            i2 = 0;
        } else {
            i = zzvVar.f44854Cixm;
            zzqs zzqsVar = zzqs.f44417RSAaYb;
            Pair pairM40640jtfZsNJMlC = this.f44620jtfZsNJMlC.m40640jtfZsNJMlC(zzvVar, zzqyVar.f44429EcrQTnpuWeUzy);
            if (pairM40640jtfZsNJMlC == null) {
                throw new zzqw("Unable to configure passthrough for: ".concat(String.valueOf(zzvVar)));
            }
            int iIntValue2 = ((Integer) pairM40640jtfZsNJMlC.first).intValue();
            iIntValue = ((Integer) pairM40640jtfZsNJMlC.second).intValue();
            i2 = 2;
            iM35711qkFVOXoBRSAaY = -1;
            i3 = iIntValue2;
        }
        int i6 = i;
        int i7 = zzvVar.f44836fZsNJMl;
        if (Objects.equals(str, "audio/vnd.dts.hd;profile=lbr") && i7 == -1) {
            i7 = 768000;
        }
        int i8 = i7;
        int iMax = zzqyVar.f44433jtfZsNJMlC;
        if (iMax == -1) {
            int i9 = iM35711qkFVOXoBRSAaY;
            int minBufferSize = AudioTrack.getMinBufferSize(i6, iIntValue, i3);
            zzgtj.m37382lCixm(minBufferSize != -2);
            int i10 = i9 == -1 ? 1 : i9;
            int i11 = i10;
            iMax = (((Math.max(minBufferSize, zztt.m40982EcrQTnpuWeUzy(minBufferSize, i3, i2, i10, i6, i8)) + i11) - 1) / i11) * i11;
        }
        zzrd zzrdVar = new zzrd();
        zzrdVar.m40710EcrQTnpuWeUzy(i6);
        zzrdVar.m40717ixm(iIntValue);
        zzrdVar.m40719zyhKqkFVOX(i3);
        zzrdVar.m40724oBRSAaY(iMax);
        zzrdVar.m40723qkFVOXoBRSAaY(zzqyVar.f44430RSAaYb);
        zzrdVar.m40722jtfZsNJMlC(zzqyVar.f44429EcrQTnpuWeUzy);
        zzrdVar.m40712RSAaYb(false);
        zzrdVar.m40718puWeUzyhK(zzqyVar.f44434oBRSAaY);
        return new zzre(zzrdVar, null);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m40908DjtfZs() {
        if (this.f44619zyhKqkFVOX == null) {
            return;
        }
        Looper looperMyLooper = Looper.myLooper();
        Looper looper = this.f44618puWeUzyhK;
        boolean z = looper == null || looper == looperMyLooper;
        String strM40907qkFVOXoB = m40907qkFVOXoB(looper);
        String strM40907qkFVOXoB2 = m40907qkFVOXoB(looperMyLooper);
        if (!z) {
            throw new IllegalStateException(zzgua.m37409RSAaYb("AudioTrackAudioOutputProvider accessed on multiple threads: %s and %s", strM40907qkFVOXoB, strM40907qkFVOXoB2));
        }
        this.f44618puWeUzyhK = looperMyLooper;
    }

    @Override // com.google.android.gms.internal.ads.zzrf
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final void mo40726RSAaYb(zzdo zzdoVar) {
        this.f44622oBRSAaY = zzdoVar;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ zzqn m40909fZsNJMl() {
        return this.f44621qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ void m40910lCixm(zzqh zzqhVar) {
        this.f44620jtfZsNJMlC = zzqhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzrf
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo40727ixm() {
        zzef zzefVar = this.f44614RSAaYb;
        if (zzefVar != null) {
            zzefVar.m34706qkFVOXoBRSAaY();
        }
        zzqn zzqnVar = this.f44621qkFVOXoBRSAaY;
        if (zzqnVar != null) {
            zzqnVar.m40659oBRSAaY();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m40911puWeUzyhK(zzqh zzqhVar) {
        m40908DjtfZs();
        zzqh zzqhVar2 = this.f44620jtfZsNJMlC;
        if (zzqhVar2 == null || zzqhVar.equals(zzqhVar2)) {
            return;
        }
        this.f44620jtfZsNJMlC = zzqhVar;
        zzef zzefVar = this.f44614RSAaYb;
        if (zzefVar != null) {
            zzefVar.m34707oBRSAaY(-1, new zzea() { // from class: com.google.android.gms.internal.ads.zzsz
                @Override // com.google.android.gms.internal.ads.zzea
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public final /* synthetic */ void mo34466RSAaYb(Object obj) {
                    ((zzrc) obj).mo40709zyhKqkFVOX();
                }
            });
            zzefVar.m34705jtfZsNJMlC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzrf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo40728zyhKqkFVOX(zzrc zzrcVar) {
        m40908DjtfZs();
        if (this.f44614RSAaYb == null) {
            this.f44614RSAaYb = new zzef(Thread.currentThread());
        }
        this.f44614RSAaYb.m34702ixm(zzrcVar);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m40912YbLdHgwGPDjtfZsN(zzqy zzqyVar) {
        Context context;
        m40908DjtfZs();
        zzqn zzqnVar = this.f44621qkFVOXoBRSAaY;
        if (zzqnVar == null && (context = this.f44619zyhKqkFVOX) != null) {
            zzqn zzqnVar2 = new zzqn(context, new zzqm() { // from class: com.google.android.gms.internal.ads.zzta
                @Override // com.google.android.gms.internal.ads.zzqm
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public final /* synthetic */ void mo40644zyhKqkFVOX(zzqh zzqhVar) {
                    this.f44607zyhKqkFVOX.m40911puWeUzyhK(zzqhVar);
                }
            }, zzqyVar.f44429EcrQTnpuWeUzy, zzqyVar.f44431ixm);
            this.f44621qkFVOXoBRSAaY = zzqnVar2;
            this.f44620jtfZsNJMlC = zzqnVar2.m40647RSAaYb();
        } else if (zzqnVar != null) {
            AudioDeviceInfo audioDeviceInfo = zzqyVar.f44431ixm;
            if (audioDeviceInfo != null) {
                zzqnVar.m40652ixm(audioDeviceInfo);
            }
            this.f44621qkFVOXoBRSAaY.m40645EcrQTnpuWeUzy(zzqyVar.f44429EcrQTnpuWeUzy);
        }
        this.f44620jtfZsNJMlC.getClass();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzsy m40913jtfZsNJMlC(zzre zzreVar) throws zzrb {
        Context context;
        try {
            int i = zzreVar.f44459qkFVOXoBRSAaY;
            int i2 = zzreVar.f44456puWeUzyhK;
            Context context2 = null;
            if (i2 != -1 && (context = this.f44619zyhKqkFVOX) != null && Build.VERSION.SDK_INT >= 34) {
                Context context3 = this.f44616lCixm;
                if (context3 == null || context3.getDeviceId() != i2) {
                    this.f44616lCixm = context.createDeviceContext(i2);
                }
                context2 = this.f44616lCixm;
                i = 0;
            }
            AudioTrack.Builder sessionId = new AudioTrack.Builder().setAudioAttributes(zzreVar.f44458jtfZsNJMlC.m33497zyhKqkFVOX()).setAudioFormat(new AudioFormat.Builder().setSampleRate(zzreVar.f44453EcrQTnpuWeUzy).setChannelMask(zzreVar.f44455ixm).setEncoding(zzreVar.f44457zyhKqkFVOX).build()).setTransferMode(1).setBufferSizeInBytes(zzreVar.f44460oBRSAaY).setSessionId(i);
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 29) {
                sessionId.setOffloadedPlayback(false);
            }
            if (i3 >= 34 && context2 != null) {
                sessionId.setContext(context2);
            }
            AudioTrack audioTrackBuild = sessionId.build();
            if (audioTrackBuild.getState() == 1) {
                return new zzsy(audioTrackBuild, zzreVar, this.f44613EcrQTnpuWeUzy, this.f44617ixm, this.f44622oBRSAaY);
            }
            try {
                audioTrackBuild.release();
            } catch (Exception unused) {
            }
            throw new zzrb();
        } catch (IllegalArgumentException e) {
            e = e;
            throw new zzrb(e);
        } catch (UnsupportedOperationException e2) {
            e = e2;
            throw new zzrb(e);
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzqh m40914qkFVOXoBRSAaY() {
        return this.f44620jtfZsNJMlC;
    }

    @Override // com.google.android.gms.internal.ads.zzrf
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final zzra mo40729oBRSAaY(zzqy zzqyVar) {
        m40912YbLdHgwGPDjtfZsN(zzqyVar);
        zzth zzthVar = this.f44615fZsNJMl;
        zzv zzvVar = zzqyVar.f44432zyhKqkFVOX;
        zzd zzdVar = zzqyVar.f44429EcrQTnpuWeUzy;
        zzqs zzqsVarM40928zyhKqkFVOX = zzthVar.m40928zyhKqkFVOX(zzvVar, zzdVar);
        zzqz zzqzVar = new zzqz();
        int i = 0;
        if (!Objects.equals(zzvVar.f44838EcrQTnpuWeU, "audio/raw") ? this.f44620jtfZsNJMlC.m40640jtfZsNJMlC(zzvVar, zzdVar) != null : zzvVar.f44844XoBRSAaYbLdHgw == 2) {
            i = 2;
        }
        zzqzVar.m40699RSAaYb(i);
        zzqzVar.m40703zyhKqkFVOX(zzqsVarM40928zyhKqkFVOX.f44420zyhKqkFVOX);
        zzqzVar.m40698EcrQTnpuWeUzy(zzqsVarM40928zyhKqkFVOX.f44418EcrQTnpuWeUzy);
        zzqzVar.m40701ixm(zzqsVarM40928zyhKqkFVOX.f44419ixm);
        return zzqzVar.m40706oBRSAaY();
    }
}
