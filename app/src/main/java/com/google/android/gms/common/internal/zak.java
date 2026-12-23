package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class zak implements Handler.Callback {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Handler f25808lCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zaj f25816hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ArrayList f25813EcrQTnpuWeUz = new ArrayList();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final ArrayList f25809VOXoBRSAa = new ArrayList();

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final ArrayList f25810RSAaY = new ArrayList();

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public volatile boolean f25814LdHgwGPDjtfZsNJM = false;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final AtomicInteger f25815jtfZsNJMlC = new AtomicInteger(0);

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f25811zyhKqkFVO = false;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Object f25812ZsNJMlCixm = new Object();

    public zak(Looper looper, zaj zajVar) {
        this.f25816hKqkFVOX = zajVar;
        this.f25808lCixm = new com.google.android.gms.internal.base.zau(looper, this);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            Log.wtf("GmsClientEvents", "Don't know how to handle message: " + i, new Exception());
            return false;
        }
        GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) message.obj;
        synchronized (this.f25812ZsNJMlCixm) {
            try {
                if (this.f25814LdHgwGPDjtfZsNJM && this.f25816hKqkFVOX.mo28190zyhKqkFVOX() && this.f25813EcrQTnpuWeUz.contains(connectionCallbacks)) {
                    connectionCallbacks.onConnected(null);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m28601EcrQTnpuWeUzy() {
        this.f25814LdHgwGPDjtfZsNJM = true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m28602RSAaYb(Bundle bundle) {
        Preconditions.m28494oBRSAaY(this.f25808lCixm, "onConnectionSuccess must only be called on the Handler thread");
        synchronized (this.f25812ZsNJMlCixm) {
            try {
                Preconditions.m28493zyhKqkFVOX(!this.f25811zyhKqkFVO);
                this.f25808lCixm.removeMessages(1);
                this.f25811zyhKqkFVO = true;
                Preconditions.m28493zyhKqkFVOX(this.f25809VOXoBRSAa.isEmpty());
                ArrayList arrayList = new ArrayList(this.f25813EcrQTnpuWeUz);
                int i = this.f25815jtfZsNJMlC.get();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) obj;
                    if (!this.f25814LdHgwGPDjtfZsNJM || !this.f25816hKqkFVOX.mo28190zyhKqkFVOX() || this.f25815jtfZsNJMlC.get() != i) {
                        break;
                        break;
                        break;
                    } else if (!this.f25809VOXoBRSAa.contains(connectionCallbacks)) {
                        connectionCallbacks.onConnected(bundle);
                    }
                }
                this.f25809VOXoBRSAa.clear();
                this.f25811zyhKqkFVO = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m28603ixm(ConnectionResult connectionResult) {
        Preconditions.m28494oBRSAaY(this.f25808lCixm, "onConnectionFailure must only be called on the Handler thread");
        this.f25808lCixm.removeMessages(1);
        synchronized (this.f25812ZsNJMlCixm) {
            try {
                ArrayList arrayList = new ArrayList(this.f25810RSAaY);
                int i = this.f25815jtfZsNJMlC.get();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener = (GoogleApiClient.OnConnectionFailedListener) obj;
                    if (this.f25814LdHgwGPDjtfZsNJM && this.f25815jtfZsNJMlC.get() == i) {
                        if (this.f25810RSAaY.contains(onConnectionFailedListener)) {
                            onConnectionFailedListener.mo20407Cixm(connectionResult);
                        }
                    }
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m28604puWeUzyhK(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Preconditions.m28484qkFVOXoB(onConnectionFailedListener);
        synchronized (this.f25812ZsNJMlCixm) {
            try {
                if (!this.f25810RSAaY.remove(onConnectionFailedListener)) {
                    Log.w("GmsClientEvents", "unregisterConnectionFailedListener(): listener " + String.valueOf(onConnectionFailedListener) + " not found");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m28605zyhKqkFVOX() {
        this.f25814LdHgwGPDjtfZsNJM = false;
        this.f25815jtfZsNJMlC.incrementAndGet();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m28606jtfZsNJMlC(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        Preconditions.m28484qkFVOXoB(connectionCallbacks);
        synchronized (this.f25812ZsNJMlCixm) {
            try {
                if (this.f25813EcrQTnpuWeUz.contains(connectionCallbacks)) {
                    Log.w("GmsClientEvents", "registerConnectionCallbacks(): listener " + String.valueOf(connectionCallbacks) + " is already registered");
                } else {
                    this.f25813EcrQTnpuWeUz.add(connectionCallbacks);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.f25816hKqkFVOX.mo28190zyhKqkFVOX()) {
            Handler handler = this.f25808lCixm;
            handler.sendMessage(handler.obtainMessage(1, connectionCallbacks));
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m28607qkFVOXoBRSAaY(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Preconditions.m28484qkFVOXoB(onConnectionFailedListener);
        synchronized (this.f25812ZsNJMlCixm) {
            try {
                if (this.f25810RSAaY.contains(onConnectionFailedListener)) {
                    Log.w("GmsClientEvents", "registerConnectionFailedListener(): listener " + String.valueOf(onConnectionFailedListener) + " is already registered");
                } else {
                    this.f25810RSAaY.add(onConnectionFailedListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m28608oBRSAaY(int i) {
        Preconditions.m28494oBRSAaY(this.f25808lCixm, "onUnintentionalDisconnection must only be called on the Handler thread");
        this.f25808lCixm.removeMessages(1);
        synchronized (this.f25812ZsNJMlCixm) {
            try {
                this.f25811zyhKqkFVO = true;
                ArrayList arrayList = new ArrayList(this.f25813EcrQTnpuWeUz);
                int i2 = this.f25815jtfZsNJMlC.get();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    GoogleApiClient.ConnectionCallbacks connectionCallbacks = (GoogleApiClient.ConnectionCallbacks) obj;
                    if (!this.f25814LdHgwGPDjtfZsNJM || this.f25815jtfZsNJMlC.get() != i2) {
                        break;
                        break;
                    } else if (this.f25813EcrQTnpuWeUz.contains(connectionCallbacks)) {
                        connectionCallbacks.onConnectionSuspended(i);
                    }
                }
                this.f25809VOXoBRSAa.clear();
                this.f25811zyhKqkFVO = false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
