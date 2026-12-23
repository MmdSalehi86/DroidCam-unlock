package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final class zzo implements ServiceConnection, zzr {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f25869VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public IBinder f25870RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final /* synthetic */ zzq f25871zyhKqkFVO;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f25872EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzn f25873LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public ComponentName f25874jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Map f25875hKqkFVOX;

    public zzo(zzq zzqVar, zzn zznVar) {
        java.util.Objects.requireNonNull(zzqVar);
        this.f25871zyhKqkFVO = zzqVar;
        this.f25873LdHgwGPDjtfZsNJM = zznVar;
        this.f25875hKqkFVOX = new HashMap();
        this.f25872EcrQTnpuWeUz = 2;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        zzq zzqVar = this.f25871zyhKqkFVO;
        synchronized (zzqVar.m28653qkFVOXoBRSAaY()) {
            try {
                zzqVar.m28650lCixm().removeMessages(1, this.f25873LdHgwGPDjtfZsNJM);
                this.f25870RSAaY = iBinder;
                this.f25874jtfZsNJMlC = componentName;
                Iterator it = this.f25875hKqkFVOX.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceConnected(componentName, iBinder);
                }
                this.f25872EcrQTnpuWeUz = 1;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        zzq zzqVar = this.f25871zyhKqkFVO;
        synchronized (zzqVar.m28653qkFVOXoBRSAaY()) {
            try {
                zzqVar.m28650lCixm().removeMessages(1, this.f25873LdHgwGPDjtfZsNJM);
                this.f25870RSAaY = null;
                this.f25874jtfZsNJMlC = componentName;
                Iterator it = this.f25875hKqkFVOX.values().iterator();
                while (it.hasNext()) {
                    ((ServiceConnection) it.next()).onServiceDisconnected(componentName);
                }
                this.f25872EcrQTnpuWeUz = 2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m28639EcrQTnpuWeUzy(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.f25875hKqkFVOX.put(serviceConnection, serviceConnection2);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m28640RSAaYb() {
        return this.f25869VOXoBRSAa;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final /* synthetic */ ConnectionResult m28641fZsNJMl(String str, Executor executor) throws Throwable {
        try {
            Intent intentM28628zyhKqkFVOX = zzah.m28628zyhKqkFVOX(this.f25871zyhKqkFVO.m28651puWeUzyhK(), this.f25873LdHgwGPDjtfZsNJM);
            this.f25872EcrQTnpuWeUz = 3;
            StrictMode.VmPolicy vmPolicyM28785zyhKqkFVOX = com.google.android.gms.common.util.zzd.m28785zyhKqkFVOX();
            try {
                zzq zzqVar = this.f25871zyhKqkFVO;
                ConnectionTracker connectionTrackerM28649fZsNJMl = zzqVar.m28649fZsNJMl();
                Context contextM28651puWeUzyhK = zzqVar.m28651puWeUzyhK();
                zzn zznVar = this.f25873LdHgwGPDjtfZsNJM;
                try {
                    boolean zM28713RSAaYb = connectionTrackerM28649fZsNJMl.m28713RSAaYb(contextM28651puWeUzyhK, str, intentM28628zyhKqkFVOX, this, 4225, executor);
                    this.f25869VOXoBRSAa = zM28713RSAaYb;
                    if (zM28713RSAaYb) {
                        zzqVar.m28650lCixm().sendMessageDelayed(zzqVar.m28650lCixm().obtainMessage(1, zznVar), zzqVar.m28652YbLdHgwGPDjtfZsN());
                        ConnectionResult connectionResult = ConnectionResult.f25123jtfZsNJMlC;
                        StrictMode.setVmPolicy(vmPolicyM28785zyhKqkFVOX);
                        return connectionResult;
                    }
                    this.f25872EcrQTnpuWeUz = 2;
                    try {
                        zzqVar.m28649fZsNJMl().m28714ixm(zzqVar.m28651puWeUzyhK(), this);
                    } catch (IllegalArgumentException unused) {
                    }
                    ConnectionResult connectionResult2 = new ConnectionResult(16);
                    StrictMode.setVmPolicy(vmPolicyM28785zyhKqkFVOX);
                    return connectionResult2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    StrictMode.setVmPolicy(vmPolicyM28785zyhKqkFVOX);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (zzaf e) {
            return e.f25845hKqkFVOX;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final ComponentName m28642lCixm() {
        return this.f25874jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m28643ixm(ServiceConnection serviceConnection, String str) {
        this.f25875hKqkFVOX.remove(serviceConnection);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final IBinder m28644puWeUzyhK() {
        return this.f25870RSAaY;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m28645zyhKqkFVOX(String str) {
        zzn zznVar = this.f25873LdHgwGPDjtfZsNJM;
        zzq zzqVar = this.f25871zyhKqkFVO;
        zzqVar.m28650lCixm().removeMessages(1, zznVar);
        zzqVar.m28649fZsNJMl().m28714ixm(zzqVar.m28651puWeUzyhK(), this);
        this.f25869VOXoBRSAa = false;
        this.f25872EcrQTnpuWeUz = 2;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m28646jtfZsNJMlC(ServiceConnection serviceConnection) {
        return this.f25875hKqkFVOX.containsKey(serviceConnection);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean m28647qkFVOXoBRSAaY() {
        return this.f25875hKqkFVOX.isEmpty();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int m28648oBRSAaY() {
        return this.f25872EcrQTnpuWeUz;
    }
}
