package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzgsi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f41678EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public IInterface f41680fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ServiceConnection f41681lCixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgsj f41682ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzgub f41684zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean f41685jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Intent f41686qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List f41687oBRSAaY = new ArrayList();

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f41679RSAaYb = "OverlayDisplayService";

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final IBinder.DeathRecipient f41683puWeUzyhK = new IBinder.DeathRecipient() { // from class: com.google.android.gms.internal.ads.zzgsd
        @Override // android.os.IBinder.DeathRecipient
        public final /* synthetic */ void binderDied() {
            this.f41672zyhKqkFVOX.m37327RSAaYb();
        }
    };

    public zzgsi(Context context, zzgsj zzgsjVar, String str, Intent intent, zzgrz zzgrzVar) {
        this.f41678EcrQTnpuWeUzy = context;
        this.f41682ixm = zzgsjVar;
        final String str2 = "OverlayDisplayService";
        this.f41686qkFVOXoBRSAaY = intent;
        this.f41684zyhKqkFVOX = zzguf.m37413zyhKqkFVOX(new zzgub(str2) { // from class: com.google.android.gms.internal.ads.zzgsh
            @Override // com.google.android.gms.internal.ads.zzgub
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final /* synthetic */ Object mo29184zyhKqkFVOX() {
                HandlerThread handlerThread = new HandlerThread("OverlayDisplayService", 10);
                handlerThread.start();
                return new Handler(handlerThread.getLooper());
            }
        });
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m37325EcrQTnpuWeUzy() {
        m37333puWeUzyhK(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgsf
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f41675hKqkFVOX.m37337jtfZsNJMlC();
            }
        });
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ IBinder.DeathRecipient m37326DjtfZs() {
        return this.f41683puWeUzyhK;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m37327RSAaYb() {
        this.f41682ixm.m37344zyhKqkFVOX("%s : Binder has died.", this.f41679RSAaYb);
        List list = this.f41687oBRSAaY;
        synchronized (list) {
            list.clear();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ List m37328fZsNJMl() {
        return this.f41687oBRSAaY;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ zzgsj m37329lCixm() {
        return this.f41682ixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void m37333puWeUzyhK(final Runnable runnable) {
        ((Handler) this.f41684zyhKqkFVOX.mo29184zyhKqkFVOX()).post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgsg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f41677hKqkFVOX.m37338qkFVOXoBRSAaY(runnable);
            }
        });
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final /* synthetic */ IInterface m37331qkFVOXoB() {
        return this.f41680fZsNJMl;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final IInterface m37332ixm() {
        return this.f41680fZsNJMl;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m37334zyhKqkFVOX(final Runnable runnable) {
        m37333puWeUzyhK(new Runnable() { // from class: com.google.android.gms.internal.ads.zzgse
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f41674hKqkFVOX.m37339oBRSAaY(runnable);
            }
        });
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ void m37335YbLdHgwGPDjtfZsN(boolean z) {
        this.f41685jtfZsNJMlC = false;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ void m37336zyhKq(IInterface iInterface) {
        this.f41680fZsNJMl = iInterface;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m37337jtfZsNJMlC() {
        if (this.f41680fZsNJMl != null) {
            this.f41682ixm.m37344zyhKqkFVOX("Unbind from service.", new Object[0]);
            Context context = this.f41678EcrQTnpuWeUzy;
            ServiceConnection serviceConnection = this.f41681lCixm;
            serviceConnection.getClass();
            context.unbindService(serviceConnection);
            this.f41685jtfZsNJMlC = false;
            this.f41680fZsNJMl = null;
            this.f41681lCixm = null;
            List list = this.f41687oBRSAaY;
            synchronized (list) {
                list.clear();
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m37338qkFVOXoBRSAaY(Runnable runnable) {
        try {
            runnable.run();
        } catch (RuntimeException e) {
            this.f41682ixm.m37343ixm("error caused by ", e);
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ void m37339oBRSAaY(Runnable runnable) {
        if (this.f41680fZsNJMl != null || this.f41685jtfZsNJMlC) {
            if (!this.f41685jtfZsNJMlC) {
                runnable.run();
                return;
            }
            this.f41682ixm.m37344zyhKqkFVOX("Waiting to bind to the service.", new Object[0]);
            List list = this.f41687oBRSAaY;
            synchronized (list) {
                list.add(runnable);
            }
            return;
        }
        this.f41682ixm.m37344zyhKqkFVOX("Initiate binding to the service.", new Object[0]);
        List list2 = this.f41687oBRSAaY;
        synchronized (list2) {
            list2.add(runnable);
        }
        zzgsc zzgscVar = new zzgsc(this, null);
        this.f41681lCixm = zzgscVar;
        this.f41685jtfZsNJMlC = true;
        if (this.f41678EcrQTnpuWeUzy.bindService(this.f41686qkFVOXoBRSAaY, zzgscVar, 1)) {
            return;
        }
        this.f41682ixm.m37344zyhKqkFVOX("Failed to bind to the service.", new Object[0]);
        this.f41685jtfZsNJMlC = false;
        List list3 = this.f41687oBRSAaY;
        synchronized (list3) {
            list3.clear();
        }
    }
}
