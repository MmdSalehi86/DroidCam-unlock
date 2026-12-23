package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzq extends GmsClientSupervisor {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final long f25877DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzp f25878fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public volatile Handler f25879lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final long f25880qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Context f25881puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final ConnectionTracker f25882YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public volatile Executor f25883zyhKq;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final HashMap f25884qkFVOXoBRSAaY = new HashMap();

    public zzq(Context context, Looper looper, Executor executor) {
        zzp zzpVar = new zzp(this, null);
        this.f25878fZsNJMl = zzpVar;
        this.f25881puWeUzyhK = context.getApplicationContext();
        this.f25879lCixm = new com.google.android.gms.internal.common.zzg(looper, zzpVar);
        this.f25882YbLdHgwGPDjtfZsN = ConnectionTracker.m28709EcrQTnpuWeUzy();
        this.f25877DjtfZs = 5000L;
        this.f25880qkFVOXoB = 300000L;
        this.f25883zyhKq = executor;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final ConnectionResult mo28462RSAaYb(zzn zznVar, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResultM28641fZsNJMl;
        Preconditions.m28489zyhKq(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f25884qkFVOXoBRSAaY;
        synchronized (map) {
            try {
                zzo zzoVar = (zzo) map.get(zznVar);
                if (executor == null) {
                    executor = this.f25883zyhKq;
                }
                if (zzoVar == null) {
                    zzoVar = new zzo(this, zznVar);
                    zzoVar.m28639EcrQTnpuWeUzy(serviceConnection, serviceConnection, str);
                    connectionResultM28641fZsNJMl = zzoVar.m28641fZsNJMl(str, executor);
                    map.put(zznVar, zzoVar);
                } else {
                    this.f25879lCixm.removeMessages(0, zznVar);
                    if (zzoVar.m28646jtfZsNJMlC(serviceConnection)) {
                        String string = zznVar.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 81);
                        sb.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb.append(string);
                        throw new IllegalStateException(sb.toString());
                    }
                    zzoVar.m28639EcrQTnpuWeUzy(serviceConnection, serviceConnection, str);
                    int iM28648oBRSAaY = zzoVar.m28648oBRSAaY();
                    if (iM28648oBRSAaY == 1) {
                        serviceConnection.onServiceConnected(zzoVar.m28642lCixm(), zzoVar.m28644puWeUzyhK());
                    } else if (iM28648oBRSAaY == 2) {
                        connectionResultM28641fZsNJMl = zzoVar.m28641fZsNJMl(str, executor);
                    }
                    connectionResultM28641fZsNJMl = null;
                }
                if (zzoVar.m28640RSAaYb()) {
                    return ConnectionResult.f25123jtfZsNJMlC;
                }
                if (connectionResultM28641fZsNJMl == null) {
                    connectionResultM28641fZsNJMl = new ConnectionResult(-1);
                }
                return connectionResultM28641fZsNJMl;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ ConnectionTracker m28649fZsNJMl() {
        return this.f25882YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final /* synthetic */ Handler m28650lCixm() {
        return this.f25879lCixm;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* synthetic */ Context m28651puWeUzyhK() {
        return this.f25881puWeUzyhK;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final /* synthetic */ long m28652YbLdHgwGPDjtfZsN() {
        return this.f25880qkFVOXoB;
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo28463jtfZsNJMlC(zzn zznVar, ServiceConnection serviceConnection, String str) {
        Preconditions.m28489zyhKq(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.f25884qkFVOXoBRSAaY;
        synchronized (map) {
            try {
                zzo zzoVar = (zzo) map.get(zznVar);
                if (zzoVar == null) {
                    String string = zznVar.toString();
                    StringBuilder sb = new StringBuilder(string.length() + 50);
                    sb.append("Nonexistent connection status for service config: ");
                    sb.append(string);
                    throw new IllegalStateException(sb.toString());
                }
                if (!zzoVar.m28646jtfZsNJMlC(serviceConnection)) {
                    String string2 = zznVar.toString();
                    StringBuilder sb2 = new StringBuilder(string2.length() + 76);
                    sb2.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb2.append(string2);
                    throw new IllegalStateException(sb2.toString());
                }
                zzoVar.m28643ixm(serviceConnection, str);
                if (zzoVar.m28647qkFVOXoBRSAaY()) {
                    this.f25879lCixm.sendMessageDelayed(this.f25879lCixm.obtainMessage(0, zznVar), this.f25877DjtfZs);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ HashMap m28653qkFVOXoBRSAaY() {
        return this.f25884qkFVOXoBRSAaY;
    }
}
