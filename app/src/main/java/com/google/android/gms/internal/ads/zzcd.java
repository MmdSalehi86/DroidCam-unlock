package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcd {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Handler f31340EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzd f31341RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzcc f31342ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public zzch f31343puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgub f31344zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f31345jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public float f31346qkFVOXoBRSAaY = 1.0f;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f31347oBRSAaY = 0;

    public zzcd(final Context context, Looper looper, zzcc zzccVar) {
        this.f31344zyhKqkFVOX = zzguf.m37413zyhKqkFVOX(new zzgub() { // from class: com.google.android.gms.internal.ads.zzcb
            @Override // com.google.android.gms.internal.ads.zzgub
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                return zzcj.m32565zyhKqkFVOX(context);
            }
        });
        this.f31342ixm = zzccVar;
        this.f31340EcrQTnpuWeUzy = new Handler(looper);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m32148EcrQTnpuWeUzy(zzd zzdVar) {
        if (Objects.equals(this.f31341RSAaYb, zzdVar)) {
            return;
        }
        this.f31341RSAaYb = zzdVar;
        this.f31345jtfZsNJMlC = zzdVar == null ? 0 : 1;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m32149RSAaYb() {
        this.f31342ixm = null;
        m32153jtfZsNJMlC();
        m32154qkFVOXoBRSAaY(0);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int m32150ixm(boolean z, int i) {
        int iRequestAudioFocus;
        if (i == 1 || this.f31345jtfZsNJMlC != 1) {
            m32153jtfZsNJMlC();
            m32154qkFVOXoBRSAaY(0);
            return 1;
        }
        int i2 = 3;
        if (!z) {
            int i3 = this.f31347oBRSAaY;
            if (i3 != 1) {
                return i3 != 3 ? 1 : 0;
            }
            return -1;
        }
        if (this.f31347oBRSAaY == 2) {
            return 1;
        }
        if (this.f31343puWeUzyhK == null) {
            zzce zzceVar = new zzce(1);
            zzd zzdVar = this.f31341RSAaYb;
            zzdVar.getClass();
            zzceVar.m32214EcrQTnpuWeUzy(zzdVar);
            zzceVar.m32216ixm(true);
            zzceVar.m32217zyhKqkFVOX(new AudioManager.OnAudioFocusChangeListener() { // from class: com.google.android.gms.internal.ads.zzca
                @Override // android.media.AudioManager.OnAudioFocusChangeListener
                public final /* synthetic */ void onAudioFocusChange(int i4) {
                    this.f31167zyhKqkFVOX.m32155oBRSAaY(i4);
                }
            }, this.f31340EcrQTnpuWeUzy);
            this.f31343puWeUzyhK = zzceVar.m32215RSAaYb();
        }
        AudioManager audioManager = (AudioManager) this.f31344zyhKqkFVOX.mo29184zyhKqkFVOX();
        zzch zzchVar = this.f31343puWeUzyhK;
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 26) {
            iRequestAudioFocus = audioManager.requestAudioFocus(zzchVar.m32386ixm());
        } else {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListenerM32385EcrQTnpuWeUzy = zzchVar.m32385EcrQTnpuWeUzy();
            zzd zzdVarM32387zyhKqkFVOX = zzchVar.m32387zyhKqkFVOX();
            if (i4 >= 26) {
                try {
                    int volumeControlStream = zzdVarM32387zyhKqkFVOX.m33497zyhKqkFVOX().getVolumeControlStream();
                    if (volumeControlStream != Integer.MIN_VALUE) {
                        i2 = volumeControlStream;
                    }
                } catch (RuntimeException unused) {
                }
            }
            iRequestAudioFocus = audioManager.requestAudioFocus(onAudioFocusChangeListenerM32385EcrQTnpuWeUzy, i2, 1);
        }
        if (iRequestAudioFocus == 1 || iRequestAudioFocus == 2) {
            m32154qkFVOXoBRSAaY(2);
            return 1;
        }
        m32154qkFVOXoBRSAaY(1);
        return -1;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m32151puWeUzyhK(int i) {
        zzcc zzccVar = this.f31342ixm;
        if (zzccVar != null) {
            zzccVar.mo32125EcrQTnpuWeUzy(i);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final float m32152zyhKqkFVOX() {
        return this.f31346qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m32153jtfZsNJMlC() {
        int i = this.f31347oBRSAaY;
        if (i == 1 || i == 0 || this.f31343puWeUzyhK == null) {
            return;
        }
        AudioManager audioManager = (AudioManager) this.f31344zyhKqkFVOX.mo29184zyhKqkFVOX();
        zzch zzchVar = this.f31343puWeUzyhK;
        if (Build.VERSION.SDK_INT >= 26) {
            audioManager.abandonAudioFocusRequest(zzchVar.m32386ixm());
        } else {
            audioManager.abandonAudioFocus(zzchVar.m32385EcrQTnpuWeUzy());
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m32154qkFVOXoBRSAaY(int i) {
        if (this.f31347oBRSAaY == i) {
            return;
        }
        this.f31347oBRSAaY = i;
        float f = i == 4 ? 0.2f : 1.0f;
        if (this.f31346qkFVOXoBRSAaY != f) {
            this.f31346qkFVOXoBRSAaY = f;
            zzcc zzccVar = this.f31342ixm;
            if (zzccVar != null) {
                zzccVar.mo32126jtfZsNJMlC(f);
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m32155oBRSAaY(int i) {
        if (i == -3 || i == -2) {
            if (i != -2) {
                m32154qkFVOXoBRSAaY(4);
                return;
            } else {
                m32151puWeUzyhK(0);
                m32154qkFVOXoBRSAaY(3);
                return;
            }
        }
        if (i == -1) {
            m32151puWeUzyhK(-1);
            m32153jtfZsNJMlC();
            m32154qkFVOXoBRSAaY(1);
        } else if (i == 1) {
            m32154qkFVOXoBRSAaY(2);
            m32151puWeUzyhK(1);
        } else {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 27);
            sb.append("Unknown focus change type: ");
            sb.append(i);
            zzeg.m34738ixm("AudioFocusManager", sb.toString());
        }
    }
}
