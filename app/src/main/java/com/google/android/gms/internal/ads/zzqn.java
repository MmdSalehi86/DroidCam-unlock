package com.google.android.gms.internal.ads;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioDeviceInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzqn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzqm f44401EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzqj f44402RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public zzd f44403fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public AudioDeviceInfo f44404lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Handler f44405ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public zzqh f44406puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f44407zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f44408YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzqk f44409jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public zzacm f44410qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final BroadcastReceiver f44411oBRSAaY;

    /* JADX WARN: Multi-variable type inference failed */
    public zzqn(Context context, zzqm zzqmVar, zzd zzdVar, AudioDeviceInfo audioDeviceInfo) {
        Context applicationContext = context.getApplicationContext();
        this.f44407zyhKqkFVOX = applicationContext;
        this.f44401EcrQTnpuWeUzy = zzqmVar;
        this.f44403fZsNJMl = zzdVar;
        this.f44404lCixm = audioDeviceInfo;
        Handler handler = new Handler(zzfl.m35685zyhKqkFVO(), null);
        this.f44405ixm = handler;
        this.f44402RSAaYb = new zzqj(this, 0 == true ? 1 : 0);
        this.f44411oBRSAaY = new zzql(this, 0 == true ? 1 : 0);
        Uri uriM40635ixm = zzqh.m40635ixm();
        this.f44409jtfZsNJMlC = uriM40635ixm != null ? new zzqk(this, handler, applicationContext.getContentResolver(), uriM40635ixm) : null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m40645EcrQTnpuWeUzy(zzd zzdVar) {
        if (Objects.equals(zzdVar, this.f44403fZsNJMl)) {
            return;
        }
        this.f44403fZsNJMl = zzdVar;
        m40653puWeUzyhK(zzqh.m40637zyhKqkFVOX(this.f44407zyhKqkFVOX, zzdVar, this.f44404lCixm, m40658qkFVOXoBRSAaY()));
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ zzd m40646DjtfZs() {
        return this.f44403fZsNJMl;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzqh m40647RSAaYb() {
        if (this.f44408YbLdHgwGPDjtfZsN) {
            zzqh zzqhVar = this.f44406puWeUzyhK;
            zzqhVar.getClass();
            return zzqhVar;
        }
        this.f44408YbLdHgwGPDjtfZsN = true;
        zzqk zzqkVar = this.f44409jtfZsNJMlC;
        if (zzqkVar != null) {
            zzqkVar.m40643zyhKqkFVOX();
        }
        Context context = this.f44407zyhKqkFVOX;
        zzqj zzqjVar = this.f44402RSAaYb;
        Handler handler = this.f44405ixm;
        zzcj.m32565zyhKqkFVOX(context).registerAudioDeviceCallback(zzqjVar, handler);
        if (Build.VERSION.SDK_INT >= 32 && this.f44410qkFVOXoBRSAaY == null) {
            this.f44410qkFVOXoBRSAaY = new zzacm(context, new Runnable() { // from class: com.google.android.gms.internal.ads.zzqi
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f44395hKqkFVOX.m40657jtfZsNJMlC();
                }
            }, Boolean.valueOf(zzfl.m35676EcrQTnpuWeU(context)));
        }
        zzqh zzqhVarM40634EcrQTnpuWeUzy = zzqh.m40634EcrQTnpuWeUzy(context, context.registerReceiver(this.f44411oBRSAaY, new IntentFilter("android.media.action.HDMI_AUDIO_PLUG"), null, handler), this.f44403fZsNJMl, this.f44404lCixm, m40658qkFVOXoBRSAaY());
        this.f44406puWeUzyhK = zzqhVarM40634EcrQTnpuWeUzy;
        return zzqhVarM40634EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ AudioDeviceInfo m40648fZsNJMl() {
        return this.f44404lCixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m40657jtfZsNJMlC() {
        m40653puWeUzyhK(zzqh.m40637zyhKqkFVOX(this.f44407zyhKqkFVOX, this.f44403fZsNJMl, this.f44404lCixm, m40658qkFVOXoBRSAaY()));
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final List m40658qkFVOXoBRSAaY() {
        zzacm zzacmVar;
        return (Build.VERSION.SDK_INT < 32 || (zzacmVar = this.f44410qkFVOXoBRSAaY) == null) ? zzgwm.m37552EcrQTnpuWeU() : zzacmVar.m29032jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m40652ixm(AudioDeviceInfo audioDeviceInfo) {
        if (Objects.equals(audioDeviceInfo, this.f44404lCixm)) {
            return;
        }
        this.f44404lCixm = audioDeviceInfo;
        m40653puWeUzyhK(zzqh.m40637zyhKqkFVOX(this.f44407zyhKqkFVOX, this.f44403fZsNJMl, audioDeviceInfo, m40658qkFVOXoBRSAaY()));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m40654zyhKqkFVOX(zzqh zzqhVar) {
        m40653puWeUzyhK(zzqhVar);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ void m40655YbLdHgwGPDjtfZsN(AudioDeviceInfo audioDeviceInfo) {
        this.f44404lCixm = null;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m40653puWeUzyhK(zzqh zzqhVar) {
        if (!this.f44408YbLdHgwGPDjtfZsN || zzqhVar.equals(this.f44406puWeUzyhK)) {
            return;
        }
        this.f44406puWeUzyhK = zzqhVar;
        this.f44401EcrQTnpuWeUzy.mo40644zyhKqkFVOX(zzqhVar);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m40659oBRSAaY() {
        zzacm zzacmVar;
        if (this.f44408YbLdHgwGPDjtfZsN) {
            this.f44406puWeUzyhK = null;
            Context context = this.f44407zyhKqkFVOX;
            zzcj.m32565zyhKqkFVOX(context).unregisterAudioDeviceCallback(this.f44402RSAaYb);
            if (Build.VERSION.SDK_INT >= 32 && (zzacmVar = this.f44410qkFVOXoBRSAaY) != null) {
                zzacmVar.m29033qkFVOXoBRSAaY();
                this.f44410qkFVOXoBRSAaY = null;
            }
            context.unregisterReceiver(this.f44411oBRSAaY);
            zzqk zzqkVar = this.f44409jtfZsNJMlC;
            if (zzqkVar != null) {
                zzqkVar.m40642EcrQTnpuWeUzy();
            }
            this.f44408YbLdHgwGPDjtfZsN = false;
        }
    }
}
