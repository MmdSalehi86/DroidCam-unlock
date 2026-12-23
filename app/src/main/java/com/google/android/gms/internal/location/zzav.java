package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.content.Context;
import android.location.Location;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzav {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Context f46023EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzbg f46026zyhKqkFVOX;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f46025ixm = false;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Map f46024RSAaYb = new HashMap();

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final Map f46028oBRSAaY = new HashMap();

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Map f46027jtfZsNJMlC = new HashMap();

    public zzav(Context context, zzbg zzbgVar) {
        this.f46023EcrQTnpuWeUzy = context;
        this.f46026zyhKqkFVOX = zzbgVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Location m42184EcrQTnpuWeUzy() {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        return ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42171qkFVOXoB();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m42185DjtfZs(Location location) {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42164LdHgwGPDjtfZ(location);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m42186RSAaYb(LocationRequest locationRequest, ListenerHolder listenerHolder, zzai zzaiVar) {
        zzau zzauVar;
        zzau zzauVar2;
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        ListenerHolder.ListenerKey listenerKeyM28066EcrQTnpuWeUzy = listenerHolder.m28066EcrQTnpuWeUzy();
        if (listenerKeyM28066EcrQTnpuWeUzy == null) {
            zzauVar2 = null;
        } else {
            synchronized (this.f46024RSAaYb) {
                try {
                    zzauVar = (zzau) this.f46024RSAaYb.get(listenerKeyM28066EcrQTnpuWeUzy);
                    if (zzauVar == null) {
                        zzauVar = new zzau(listenerHolder);
                    }
                    this.f46024RSAaYb.put(listenerKeyM28066EcrQTnpuWeUzy, zzauVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            zzauVar2 = zzauVar;
        }
        if (zzauVar2 == null) {
            return;
        }
        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42176bLdHgwGPD(new zzbc(1, zzba.m42222x30d4d93a(null, locationRequest), zzauVar2, null, null, zzaiVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m42187fZsNJMl(PendingIntent pendingIntent, zzai zzaiVar) {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42176bLdHgwGPD(new zzbc(2, null, null, pendingIntent, null, zzaiVar));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m42188lCixm(ListenerHolder.ListenerKey listenerKey, zzai zzaiVar) {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        Preconditions.m28489zyhKq(listenerKey, "Invalid null listener key");
        synchronized (this.f46027jtfZsNJMlC) {
            try {
                zzar zzarVar = (zzar) this.f46027jtfZsNJMlC.remove(listenerKey);
                if (zzarVar != null) {
                    zzarVar.zzc();
                    ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42176bLdHgwGPD(zzbc.m42226oBRSAaYb(zzarVar, zzaiVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m42189RSAaYbLdHgwGP() {
        if (this.f46025ixm) {
            m42194YbLdHgwGPDjtfZsN(false);
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m42190qkFVOXoB(zzai zzaiVar) {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42170OXoBRSAa(zzaiVar);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final LocationAvailability m42191ixm() {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        return ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42173puWeUzyhKqkFVO(this.f46023EcrQTnpuWeUzy.getPackageName());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m42192puWeUzyhK(ListenerHolder.ListenerKey listenerKey, zzai zzaiVar) {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        Preconditions.m28489zyhKq(listenerKey, "Invalid null listener key");
        synchronized (this.f46024RSAaYb) {
            try {
                zzau zzauVar = (zzau) this.f46024RSAaYb.remove(listenerKey);
                if (zzauVar != null) {
                    zzauVar.zzc();
                    ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42176bLdHgwGPD(zzbc.m42224x30d4d93a(zzauVar, zzaiVar));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Location m42193zyhKqkFVOX(String str) {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        return ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42178JMlC(str);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m42194YbLdHgwGPDjtfZsN(boolean z) {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42161GPDjtfZsNJMl(z);
        this.f46025ixm = z;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m42195zyhKq() {
        synchronized (this.f46024RSAaYb) {
            try {
                for (zzau zzauVar : this.f46024RSAaYb.values()) {
                    if (zzauVar != null) {
                        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42176bLdHgwGPD(zzbc.m42224x30d4d93a(zzauVar, null));
                    }
                }
                this.f46024RSAaYb.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        synchronized (this.f46027jtfZsNJMlC) {
            try {
                for (zzar zzarVar : this.f46027jtfZsNJMlC.values()) {
                    if (zzarVar != null) {
                        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42176bLdHgwGPD(zzbc.m42226oBRSAaYb(zzarVar, null));
                    }
                }
                this.f46027jtfZsNJMlC.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        synchronized (this.f46028oBRSAaY) {
            try {
                for (zzas zzasVar : this.f46028oBRSAaY.values()) {
                    if (zzasVar != null) {
                        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42167YbLdHgwGPDjtf(new zzl(2, null, zzasVar, null));
                    }
                }
                this.f46028oBRSAaY.clear();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m42196jtfZsNJMlC(zzba zzbaVar, PendingIntent pendingIntent, zzai zzaiVar) {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42176bLdHgwGPD(zzbc.m42225AaYbLdH(zzbaVar, pendingIntent, zzaiVar));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m42197qkFVOXoBRSAaY(LocationRequest locationRequest, PendingIntent pendingIntent, zzai zzaiVar) {
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42176bLdHgwGPD(zzbc.m42225AaYbLdH(zzba.m42222x30d4d93a(null, locationRequest), pendingIntent, zzaiVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m42198oBRSAaY(zzba zzbaVar, ListenerHolder listenerHolder, zzai zzaiVar) {
        zzar zzarVar;
        ((zzh) this.f46026zyhKqkFVOX).f46076zyhKqkFVOX.m28400sNJMlCixm();
        ListenerHolder.ListenerKey listenerKeyM28066EcrQTnpuWeUzy = listenerHolder.m28066EcrQTnpuWeUzy();
        if (listenerKeyM28066EcrQTnpuWeUzy == null) {
            zzarVar = null;
        } else {
            synchronized (this.f46027jtfZsNJMlC) {
                try {
                    zzar zzarVar2 = (zzar) this.f46027jtfZsNJMlC.get(listenerKeyM28066EcrQTnpuWeUzy);
                    if (zzarVar2 == null) {
                        zzarVar2 = new zzar(listenerHolder);
                    }
                    zzarVar = zzarVar2;
                    this.f46027jtfZsNJMlC.put(listenerKeyM28066EcrQTnpuWeUzy, zzarVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        zzar zzarVar3 = zzarVar;
        if (zzarVar3 == null) {
            return;
        }
        ((zzh) this.f46026zyhKqkFVOX).m42252zyhKqkFVOX().mo42176bLdHgwGPD(new zzbc(1, zzbaVar, null, null, zzarVar3, zzaiVar));
    }
}
