package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import com.google.android.gms.ads.AdFormat;
import com.google.android.gms.ads.internal.ClientApi;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzfub {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f39965EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final String f39966DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzflu f39967RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Queue f39968fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public AtomicBoolean f39969EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zzce f39970lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Clock f39971DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final zzfoo f39972RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public AtomicBoolean f39973qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final zzftk f39974ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f39975ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public com.google.android.gms.ads.internal.client.zzcb f39976puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ClientApi f39977zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final zzfsw f39978YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final ScheduledExecutorService f39979zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzfsn f39980jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AtomicBoolean f39981qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public zzftd f39982OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public AtomicBoolean f39983zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public AtomicReference f39984oBRSAaY;

    public zzfub(ClientApi clientApi, Context context, int i, zzflu zzfluVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzcb zzcbVar, ScheduledExecutorService scheduledExecutorService, zzfoo zzfooVar, zzfsw zzfswVar, Clock clock) {
        this("none", clientApi, context, i, zzfluVar, zzfpVar, scheduledExecutorService, zzfooVar, zzfswVar, clock, null);
        this.f39976puWeUzyhK = zzcbVar;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final String m36250xm(com.google.android.gms.ads.internal.client.zzdx zzdxVar) {
        if (zzdxVar instanceof zzdck) {
            return ((zzdck) zzdxVar).m33593XoBRSAaYbLdHgw();
        }
        return null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m36252EcrQTnpuWeUzy(com.google.android.gms.ads.internal.client.zzm zzmVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30077LdHgwGPDjtfZsNJM)).booleanValue()) {
            Bundle bundle = zzmVar.f24165YbLdHgwG;
            bundle.putInt("plcs", m36292VOXoBRSAaYb());
            bundle.putInt("plbs", m36257xb13f1487());
            bundle.putString("plid", this.f39966DjtfZs);
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final /* synthetic */ void m36253DjtfZs() {
        com.google.android.gms.ads.internal.client.zzcb zzcbVar = this.f39976puWeUzyhK;
        if (zzcbVar != null) {
            try {
                zzcbVar.mo26652hKqkFVOXoB((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get());
            } catch (RemoteException unused) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to call onAdsExhausted");
            }
        }
        com.google.android.gms.ads.internal.client.zzce zzceVar = this.f39970lCixm;
        if (zzceVar != null) {
            try {
                zzceVar.mo26654ixm(this.f39966DjtfZs);
            } catch (RemoteException unused2) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to call onAdsExhausted");
            }
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m36254lCixm() {
        this.f39981qkFVOXoBRSAaY.set(true);
        this.f39969EcrQTnpuWeU.set(true);
        if (this.f39980jtfZsNJMlC == null) {
            this.f39979zyhKq.submit(new zzftp(this));
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ void m36255RSAaYb(int i, zzftm zzftmVar, zzftm zzftmVar2, long j, int i2, int i3) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29859OXoBRSAa)).booleanValue()) {
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29774eUzyhK)).booleanValue() || i == 1) {
                this.f39978YbLdHgwGPDjtfZsN.m36182zyhKqkFVOX();
            }
        }
        if (zzftmVar != null && zzftmVar2 != null) {
            AdFormat adFormatM26369RSAaYb = AdFormat.m26369RSAaYb(((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24132EcrQTnpuWeUz);
            String strM36250xm = m36250xm(mo36178hKqkFVOX(zzftmVar.m36246zyhKqkFVOX()));
            if (adFormatM26369RSAaYb != null && strM36250xm != null && zzftmVar2.m36244RSAaYb() < zzftmVar.m36244RSAaYb()) {
                this.f39982OXoBRSAaYbL.m36211qkFVOXoBRSAaY(j, i2, i3, strM36250xm, this.f39974ixm, m36275qkFVOXoB());
            }
        }
        zzfsn zzfsnVar = this.f39980jtfZsNJMlC;
        if (zzfsnVar != null) {
            zzfsnVar.m36144ixm(this);
            return;
        }
        long jM36279ixm = m36279ixm();
        if (jM36279ixm > 0) {
            this.f39979zyhKq.schedule(new zzftp(this), jM36279ixm, TimeUnit.MILLISECONDS);
        } else {
            m36271x6428a58a();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ void m36256fZsNJMl(com.google.android.gms.ads.internal.client.zze zzeVar) {
        com.google.android.gms.ads.internal.client.zzce zzceVar = this.f39970lCixm;
        if (zzceVar != null) {
            try {
                zzceVar.mo26653qkFVOXoBRSAa(this.f39966DjtfZs, zzeVar);
            } catch (RemoteException unused) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to call onAdFailedToPreload");
            }
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final int m36257xb13f1487() {
        return ((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24131RSAaY;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final /* synthetic */ zzftk m36258EcrQTnpuWeU() {
        return this.f39974ixm;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final String m36259OXoBRS() {
        return ((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24134hKqkFVOX;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ void m36260lCixm(com.google.android.gms.ads.internal.client.zze zzeVar) {
        if (this.f39969EcrQTnpuWeU.get()) {
            com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new zzfts(this, zzeVar));
        }
        this.f39973qkFVOXoB.set(false);
        int i = zzeVar.f24039hKqkFVOX;
        if (i != 1 && i != 8 && i != 10 && i != 11) {
            m36270DjtfZsNJMl(true);
            return;
        }
        int i2 = ((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24132EcrQTnpuWeUz;
        String str = ((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24134hKqkFVOX;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 26 + String.valueOf(str).length() + 61);
        sb.append("Preloading ");
        sb.append(i2);
        sb.append(", for adUnitId:");
        sb.append(str);
        sb.append(", Ad load failed. Stop preloading due to non-retriable error:");
        String string = sb.toString();
        int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
        com.google.android.gms.ads.internal.util.client.zzo.m27060oBRSAaY(string);
        this.f39981qkFVOXoBRSAaY.set(false);
        zzfsn zzfsnVar = this.f39980jtfZsNJMlC;
        if (zzfsnVar != null) {
            zzfsnVar.m36132EcrQTnpuWeUzy(this);
        }
        zzftj zzftjVar = new zzftj(((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24134hKqkFVOX, m36281YbLdHgw());
        zzftjVar.m36238zyhKqkFVOX(this.f39966DjtfZs);
        this.f39982OXoBRSAaYbL.m36206YbLdHgwGPDjtfZsN(this.f39971DjtfZsNJMl.mo28736zyhKqkFVOX(), new zzftk(zzftjVar, null), zzeVar, m36257xb13f1487(), m36292VOXoBRSAaYb(), m36275qkFVOXoB());
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final void m36261zyhKq() {
        Queue queue = this.f39968fZsNJMl;
        synchronized (queue) {
            queue.clear();
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final String m36262EcrQTnpuWeU() {
        zzftm zzftmVar;
        Queue queue = this.f39968fZsNJMl;
        synchronized (queue) {
            zzftmVar = (zzftm) queue.peek();
        }
        Object objM36246zyhKqkFVOX = zzftmVar == null ? null : zzftmVar.m36246zyhKqkFVOX();
        return m36250xm(objM36246zyhKqkFVOX != null ? mo36178hKqkFVOX(objM36246zyhKqkFVOX) : null);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m36263VOXoBRSAa() {
        if (this.f39973qkFVOXoB.compareAndSet(false, true)) {
            if (!this.f39981qkFVOXoBRSAaY.get() || m36292VOXoBRSAaYb() >= ((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24131RSAaY) {
                this.f39973qkFVOXoB.set(false);
            } else {
                this.f39979zyhKq.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfua
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f39964hKqkFVOX.m36286ixm();
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m36264RSAaY() {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29734XoBRSAaYbLdHgw)).booleanValue()) {
            this.f39978YbLdHgwGPDjtfZsN.m36182zyhKqkFVOX();
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30258jtfZsNJMlC)).booleanValue() && this.f39980jtfZsNJMlC == null) {
            m36271x6428a58a();
        } else {
            m36291oBRSAaY();
        }
        return !m36290OXoBRSAaYbL();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m36265XoBRSAaYbLdHgw(int i) {
        Preconditions.m28487zyhKqkFVOX(i >= 5);
        this.f39978YbLdHgwGPDjtfZsN.m36183jtfZsNJMlC(i);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m36266zyhKqkFVO() {
        this.f39981qkFVOXoBRSAaY.set(false);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final String m36275qkFVOXoB() {
        return true != "none".equals(this.f39966DjtfZs) ? "2" : "1";
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.client.zzfp m36268eUzyhK() {
        return (com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean m36269ZsNJMlCixm(com.google.android.gms.ads.internal.client.zzfp zzfpVar) {
        return ((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).equals(zzfpVar);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public abstract InterfaceFutureC0647g3 mo36176sNJMlCixm(Context context);

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m36270DjtfZsNJMl(boolean z) {
        zzfsn zzfsnVar = this.f39980jtfZsNJMlC;
        if (zzfsnVar != null) {
            if (z) {
                this.f39978YbLdHgwGPDjtfZsN.m36181ixm();
            }
            zzfsnVar.m36132EcrQTnpuWeUzy(this);
        } else {
            zzfsw zzfswVar = this.f39978YbLdHgwGPDjtfZsN;
            if (zzfswVar.m36184oBRSAaY()) {
                return;
            }
            if (z) {
                zzfswVar.m36181ixm();
            }
            this.f39979zyhKq.schedule(new zzftp(this), zzfswVar.m36179EcrQTnpuWeUzy(), TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final void m36271x6428a58a() {
        m36291oBRSAaY();
        if (m36290OXoBRSAaYbL() && this.f39983zyhKqkFVOX.compareAndSet(true, false)) {
            if (this.f39969EcrQTnpuWeU.get()) {
                com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new zzftt(this));
            }
            this.f39979zyhKq.execute(new zzftu(this));
        }
        if (this.f39973qkFVOXoB.compareAndSet(false, true)) {
            if (!this.f39981qkFVOXoBRSAaY.get() || m36292VOXoBRSAaYb() >= ((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24131RSAaY) {
                this.f39973qkFVOXoB.set(false);
            } else {
                m36286ixm();
            }
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final String m36272OXoBRSAa() {
        return this.f39966DjtfZs;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m36273YbLdHgwGPDjtfZsN() {
        return this.f39973qkFVOXoB.get();
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final /* synthetic */ Clock m36274RSAaYbLdHgwGP() {
        return this.f39971DjtfZsNJMl;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean m36276sNJMlCixm() {
        if (!this.f39981qkFVOXoBRSAaY.get() || this.f39973qkFVOXoB.get() || m36292VOXoBRSAaYb() >= m36257xb13f1487()) {
            return false;
        }
        zzfsw zzfswVar = this.f39978YbLdHgwGPDjtfZsN;
        return (zzfswVar.m36180RSAaYb() || zzfswVar.m36184oBRSAaY()) ? false : true;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m36277Cixm(zzftd zzftdVar) {
        this.f39982OXoBRSAaYbL = zzftdVar;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void m36291oBRSAaY() {
        int i;
        int i2;
        Queue queue = this.f39968fZsNJMl;
        synchronized (queue) {
            try {
                Iterator it = queue.iterator();
                i = 0;
                while (it.hasNext()) {
                    if (((zzftm) it.next()).m36243EcrQTnpuWeUzy()) {
                        it.remove();
                        i++;
                    }
                }
                i2 = (i <= 0 || !queue.isEmpty()) ? i : i - 1;
            } catch (Throwable th) {
                throw th;
            }
        }
        zzfsn zzfsnVar = this.f39980jtfZsNJMlC;
        if (zzfsnVar == null || i <= 0) {
            return;
        }
        zzfsnVar.m36156oBRSAaY(this, i2);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m36279ixm() {
        long jMo36177AaYbLdHgwGPDjtfZ = mo36177AaYbLdHgwGPDjtfZ();
        if (jMo36177AaYbLdHgwGPDjtfZ >= 0) {
            return jMo36177AaYbLdHgwGPDjtfZ;
        }
        return ((Long) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30237VOXoBRSAaYb)).longValue();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzfub m36280EcrQTnpuWeUz() {
        this.f39979zyhKq.submit(new zzftp(this));
        return this;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final AdFormat m36281YbLdHgw() {
        return AdFormat.m26369RSAaYb(((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24132EcrQTnpuWeUz);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ void m36282puWeUzyhK(Throwable th) {
        this.f39973qkFVOXoB.set(false);
        if ((th instanceof zzfso) && ((zzfso) th).m36158zyhKqkFVOX() == 0) {
            throw null;
        }
        m36270DjtfZsNJMl(true);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m36283zyhKqkFVOX(final int i) {
        int size;
        zzfsn zzfsnVar;
        boolean z = true;
        int size2 = 0;
        Preconditions.m28487zyhKqkFVOX(i > 0);
        com.google.android.gms.ads.internal.client.zzfp zzfpVar = (com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.getAndUpdate(new UnaryOperator() { // from class: com.google.android.gms.internal.ads.zzftw
            @Override // java.util.function.Function
            public final /* synthetic */ Object apply(Object obj) {
                return ((com.google.android.gms.ads.internal.client.zzfp) obj).m26869x30d4d93a(i);
            }
        });
        AdFormat adFormatM26369RSAaYb = AdFormat.m26369RSAaYb(zzfpVar.f24132EcrQTnpuWeUz);
        int i2 = zzfpVar.f24131RSAaY;
        Queue queue = this.f39968fZsNJMl;
        synchronized (queue) {
            try {
                size = queue.size();
                if (queue.size() <= i) {
                    z = false;
                } else if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30142AaYbLdHgwGPDjtfZ)).booleanValue()) {
                    ArrayList arrayList = new ArrayList();
                    while (size2 < i) {
                        zzftm zzftmVar = (zzftm) queue.poll();
                        if (zzftmVar != null) {
                            arrayList.add(zzftmVar);
                        }
                        size2++;
                    }
                    queue.clear();
                    queue.addAll(arrayList);
                    size2 = arrayList.size();
                } else {
                    z = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z && size > size2 && (zzfsnVar = this.f39980jtfZsNJMlC) != null) {
            int i3 = size - size2;
            if (size2 == 0) {
                i3--;
            }
            zzfsnVar.m36156oBRSAaY(this, i3);
        }
        zzftd zzftdVar = this.f39982OXoBRSAaYbL;
        if (zzftdVar == null || adFormatM26369RSAaYb == null) {
            return;
        }
        zzftdVar.m36203ixm(i2, i, this.f39971DjtfZsNJMl.mo28736zyhKqkFVOX(), new zzftk(new zzftj(((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24134hKqkFVOX, adFormatM26369RSAaYb), null));
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ void m36284YbLdHgwGPDjtfZsN(com.google.android.gms.ads.internal.client.zzdx zzdxVar) {
        com.google.android.gms.ads.internal.client.zzcb zzcbVar = this.f39976puWeUzyhK;
        if (zzcbVar != null) {
            try {
                zzcbVar.mo26651puWeUzyhKq((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get());
            } catch (RemoteException unused) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to call onAdsAvailable");
            }
        }
        com.google.android.gms.ads.internal.client.zzce zzceVar = this.f39970lCixm;
        if (zzceVar != null) {
            try {
                zzceVar.mo26655kFVOXoBRSAa(this.f39966DjtfZs, zzdxVar);
            } catch (RemoteException unused2) {
                int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Failed to call onAdPreloaded");
            }
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Object m36285LdHgwGPDjtfZsNJM() {
        final zzftm zzftmVar;
        final zzftm zzftmVar2;
        Queue queue = this.f39968fZsNJMl;
        final int iM36292VOXoBRSAaYb = m36292VOXoBRSAaYb();
        synchronized (queue) {
            try {
                zzftm zzftmVar3 = (zzftm) queue.poll();
                this.f39983zyhKqkFVOX.set(zzftmVar3 != null);
                if (zzftmVar3 == null) {
                    zzftmVar = null;
                    zzftmVar2 = null;
                } else if (queue.isEmpty()) {
                    zzftmVar = zzftmVar3;
                    zzftmVar2 = null;
                } else {
                    zzftmVar = zzftmVar3;
                    zzftmVar2 = (zzftm) queue.peek();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        final long jMo28736zyhKqkFVOX = this.f39971DjtfZsNJMl.mo28736zyhKqkFVOX();
        final int iM36257xb13f1487 = m36257xb13f1487();
        final int iM36292VOXoBRSAaYb2 = m36292VOXoBRSAaYb();
        this.f39979zyhKq.submit(new Runnable() { // from class: com.google.android.gms.internal.ads.zzftv
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f39958hKqkFVOX.m36255RSAaYb(iM36292VOXoBRSAaYb, zzftmVar, zzftmVar2, jMo28736zyhKqkFVOX, iM36257xb13f1487, iM36292VOXoBRSAaYb2);
            }
        });
        if (zzftmVar == null) {
            return null;
        }
        return zzftmVar.m36246zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m36286ixm() {
        InterfaceFutureC0647g3 interfaceFutureC0647g3Mo36176sNJMlCixm;
        Activity activityM30985RSAaYb = com.google.android.gms.ads.internal.zzt.m27410YbLdHgwGPDjtfZsN().m30985RSAaYb();
        if (activityM30985RSAaYb == null) {
            String strValueOf = String.valueOf(((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24134hKqkFVOX);
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("Empty activity context at preloading: ".concat(strValueOf));
            interfaceFutureC0647g3Mo36176sNJMlCixm = mo36176sNJMlCixm(this.f39965EcrQTnpuWeUzy);
        } else {
            interfaceFutureC0647g3Mo36176sNJMlCixm = mo36176sNJMlCixm(activityM30985RSAaYb);
        }
        zzhbw.m37812OXoBRSAaYbL(interfaceFutureC0647g3Mo36176sNJMlCixm, new zzftn(this), this.f39979zyhKq);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ zzftd m36287zyhKq() {
        return this.f39982OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public long mo36177AaYbLdHgwGPDjtfZ() {
        throw null;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ void m36289qkFVOXoBRSAaY(Object obj) {
        Object obj2;
        if (obj != null) {
            this.f39978YbLdHgwGPDjtfZsN.m36182zyhKqkFVOX();
            this.f39983zyhKqkFVOX.set(true);
            com.google.android.gms.ads.internal.client.zzdx zzdxVarMo36178hKqkFVOX = mo36178hKqkFVOX(obj);
            double dM33594QTnpuWeUzyhK = !(zzdxVarMo36178hKqkFVOX instanceof zzdck) ? 0.0d : ((zzdck) zzdxVarMo36178hKqkFVOX).m33594QTnpuWeUzyhK();
            com.google.android.gms.ads.internal.client.zzdx zzdxVarMo36178hKqkFVOX2 = mo36178hKqkFVOX(obj);
            obj2 = obj;
            zzftm zzftmVar = new zzftm(obj2, this.f39971DjtfZsNJMl, dM33594QTnpuWeUzyhK, zzdxVarMo36178hKqkFVOX2 instanceof zzdck ? ((zzdck) zzdxVarMo36178hKqkFVOX2).m33591EcrQTnpuWeUzy() : 2);
            Queue queue = this.f39968fZsNJMl;
            synchronized (queue) {
                queue.add(zzftmVar);
            }
            com.google.android.gms.ads.internal.client.zzdx zzdxVarMo36178hKqkFVOX3 = mo36178hKqkFVOX(obj2);
            long jMo28736zyhKqkFVOX = this.f39971DjtfZsNJMl.mo28736zyhKqkFVOX();
            if (this.f39969EcrQTnpuWeU.get()) {
                com.google.android.gms.ads.internal.util.zzs.f24569DjtfZs.post(new zzftq(this, zzdxVarMo36178hKqkFVOX3));
            }
            ScheduledExecutorService scheduledExecutorService = this.f39979zyhKq;
            scheduledExecutorService.execute(new zzftr(this, jMo28736zyhKqkFVOX, zzdxVarMo36178hKqkFVOX3));
            if (this.f39980jtfZsNJMlC != null) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29739zyhKqkFVO)).booleanValue()) {
                    this.f39972RSAaYbLdHgwGP.m35878zyhKqkFVOX(new Runnable() { // from class: com.google.android.gms.internal.ads.zzftz
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f39962hKqkFVOX.m36288jtfZsNJMlC();
                        }
                    }, zzftmVar.m36245ixm(), TimeUnit.MILLISECONDS);
                } else {
                    scheduledExecutorService.schedule(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfty
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.f39961hKqkFVOX.m36291oBRSAaY();
                        }
                    }, zzftmVar.m36245ixm(), TimeUnit.MILLISECONDS);
                }
            } else {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29739zyhKqkFVO)).booleanValue()) {
                    this.f39972RSAaYbLdHgwGP.m35878zyhKqkFVOX(new zzftp(this), zzftmVar.m36245ixm(), TimeUnit.MILLISECONDS);
                } else {
                    scheduledExecutorService.schedule(new zzftp(this), zzftmVar.m36245ixm(), TimeUnit.MILLISECONDS);
                }
            }
        } else {
            obj2 = obj;
        }
        this.f39973qkFVOXoB.set(false);
        if (obj2 == null || this.f39980jtfZsNJMlC == null) {
            m36270DjtfZsNJMl(obj2 == null);
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m36290OXoBRSAaYbL() {
        boolean zIsEmpty;
        Queue queue = this.f39968fZsNJMl;
        synchronized (queue) {
            zIsEmpty = queue.isEmpty();
        }
        return zIsEmpty;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final int m36292VOXoBRSAaYb() {
        int size;
        Queue queue = this.f39968fZsNJMl;
        synchronized (queue) {
            size = queue.size();
        }
        return size;
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final int m36293Cixm() {
        int iM36292VOXoBRSAaYb = m36292VOXoBRSAaYb();
        int i = iM36292VOXoBRSAaYb - 1;
        if (!this.f39973qkFVOXoB.get()) {
            iM36292VOXoBRSAaYb = i;
        }
        return Math.max(iM36292VOXoBRSAaYb, 0);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m36294jtfZsNJMlC() {
        this.f39981qkFVOXoBRSAaY.set(false);
        this.f39969EcrQTnpuWeU.set(false);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public abstract com.google.android.gms.ads.internal.client.zzdx mo36178hKqkFVOX(Object obj);

    public zzfub(String str, ClientApi clientApi, Context context, int i, zzflu zzfluVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, com.google.android.gms.ads.internal.client.zzce zzceVar, ScheduledExecutorService scheduledExecutorService, zzfoo zzfooVar, zzfsw zzfswVar, Clock clock, zzfsn zzfsnVar) {
        this(str, clientApi, context, i, zzfluVar, zzfpVar, scheduledExecutorService, zzfooVar, zzfswVar, clock, zzfsnVar);
        this.f39970lCixm = zzceVar;
    }

    public zzfub(String str, ClientApi clientApi, Context context, int i, zzflu zzfluVar, com.google.android.gms.ads.internal.client.zzfp zzfpVar, ScheduledExecutorService scheduledExecutorService, zzfoo zzfooVar, zzfsw zzfswVar, Clock clock, zzfsn zzfsnVar) {
        Queue priorityQueue;
        this.f39966DjtfZs = str;
        this.f39977zyhKqkFVOX = clientApi;
        this.f39965EcrQTnpuWeUzy = context;
        this.f39975ixm = i;
        this.f39967RSAaYb = zzfluVar;
        this.f39984oBRSAaY = new AtomicReference(zzfpVar);
        int iMax = Math.max(1, zzfpVar.f24131RSAaY);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29590)).booleanValue()) {
            priorityQueue = new zzfue();
        } else {
            priorityQueue = new PriorityQueue(iMax, new Comparator() { // from class: com.google.android.gms.internal.ads.zzftx
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Object obj, Object obj2) {
                    zzftm zzftmVar = (zzftm) obj2;
                    zzftm zzftmVar2 = (zzftm) obj;
                    int iCompare = Double.compare(zzftmVar.m36248oBRSAaY(), zzftmVar2.m36248oBRSAaY());
                    return iCompare == 0 ? Long.compare(zzftmVar2.m36244RSAaYb(), zzftmVar.m36244RSAaYb()) : iCompare;
                }
            });
        }
        this.f39968fZsNJMl = priorityQueue;
        this.f39981qkFVOXoBRSAaY = new AtomicBoolean(true);
        this.f39973qkFVOXoB = new AtomicBoolean(false);
        this.f39979zyhKq = scheduledExecutorService;
        this.f39972RSAaYbLdHgwGP = zzfooVar;
        this.f39978YbLdHgwGPDjtfZsN = zzfswVar;
        this.f39969EcrQTnpuWeU = new AtomicBoolean(true);
        this.f39983zyhKqkFVOX = new AtomicBoolean(false);
        this.f39971DjtfZsNJMl = clock;
        zzftj zzftjVar = new zzftj(zzfpVar.f24134hKqkFVOX, AdFormat.m26369RSAaYb(((com.google.android.gms.ads.internal.client.zzfp) this.f39984oBRSAaY.get()).f24132EcrQTnpuWeUz));
        zzftjVar.m36238zyhKqkFVOX(str);
        this.f39974ixm = new zzftk(zzftjVar, null);
        this.f39980jtfZsNJMlC = zzfsnVar;
    }
}
