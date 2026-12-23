package com.dev47apps.obsdroidcam.core;

import android.content.Context;
import android.net.nsd.NsdManager;
import android.net.nsd.NsdServiceInfo;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Handler;
import androidx.media3.extractor.mkv.JBT.OinyKsWeRKQE;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.R;
import com.dev47apps.obsdroidcam.UB;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import com.google.firebase.concurrent.kpcL.wOsbJFEvz;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.inmobi.ads.listeners.MDga.pMSxj;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public class Server extends Thread {

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static int[] f18551zyhKq;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static int[] f18552YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static String[] f18553Cixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public qkFVOXoBRSAaY f18555xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public String f18556OXoBRS;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int f18558VOXoBRSAa;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public Context f18560XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public BatteryManager f18562eUzyhK;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public NsdManager f18564OXoBRSAa;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public Handler f18566Cixm;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public String f18568YbLdHgw;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f18572hKqkFVOX = 0;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f18567EcrQTnpuWeUz = 0;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f18559RSAaY = 0;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean f18569LdHgwGPDjtfZsNJM = false;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public boolean f18571jtfZsNJMlC = false;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f18561zyhKqkFVO = false;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f18554lCixm = false;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f18563ZsNJMlCixm = false;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f18557EcrQTnpuWeU = false;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int[] f18570VOXoBRSAaYb = {0, 0, 0};

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final NsdManager.RegistrationListener f18565sNJMlCixm = new zyhKqkFVOX();

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.Server$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static class EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f18573EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f18574RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f18575ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f18576zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public String f18577jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public Socket f18578oBRSAaY;
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.Server$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm extends Thread {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final byte[] f18580EcrQTnpuWeUz = new byte[Buffer.SEGMENTING_THRESHOLD];

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public Socket f18581hKqkFVOX;

        public ixm() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            int iM19840zyhKqkFVOX;
            while (Server.this.f18557EcrQTnpuWeU) {
                try {
                    iM19840zyhKqkFVOX = lCixm.m19840zyhKqkFVOX(this.f18581hKqkFVOX, this.f18580EcrQTnpuWeUz);
                } catch (SocketTimeoutException unused) {
                } catch (Exception e) {
                    UB.m18950qkFVOXoBRSAaY("(http) " + e.toString());
                    iM19840zyhKqkFVOX = -1;
                }
                if (iM19840zyhKqkFVOX <= 0) {
                    break;
                }
                Server server = Server.this;
                Socket socket = this.f18581hKqkFVOX;
                byte[] bArr = this.f18580EcrQTnpuWeUz;
                if (!server.m19779EcrQTnpuWeUzy(socket, new String(bArr, 0, Math.min(iM19840zyhKqkFVOX, bArr.length)), this.f18580EcrQTnpuWeUz)) {
                    break;
                }
            }
            UB.m18949jtfZsNJMlC("close (http) " + this.f18581hKqkFVOX.getRemoteSocketAddress());
            try {
                this.f18581hKqkFVOX.close();
            } catch (Exception unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.core.Server$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements NsdManager.RegistrationListener {
        public zyhKqkFVOX() {
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceRegistered(NsdServiceInfo nsdServiceInfo) {
            UB.m18943fZsNJMl("service registered: " + nsdServiceInfo.getServiceName());
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onServiceUnregistered(NsdServiceInfo nsdServiceInfo) {
            UB.m18949jtfZsNJMlC("service un-registered: " + nsdServiceInfo.getServiceName());
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onRegistrationFailed(NsdServiceInfo nsdServiceInfo, int i) {
            UB.m18950qkFVOXoBRSAaY(MQgzfL.iiICvXx + i);
            Server.this.f18563ZsNJMlCixm = false;
        }

        @Override // android.net.nsd.NsdManager.RegistrationListener
        public void onUnregistrationFailed(NsdServiceInfo nsdServiceInfo, int i) {
            UB.m18950qkFVOXoBRSAaY(pMSxj.fPNFhFkJgSQW + i);
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m19774lCixm(Socket socket, String str) {
        lCixm.m19831EcrQTnpuWeUzy(socket, "302 Found", null, new String[]{str}, null);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static int m19775puWeUzyhK(String str) {
        String strM19835lCixm = lCixm.m19835lCixm(str, "tally");
        byte b = 0;
        UB.m18949jtfZsNJMlC(strM19835lCixm);
        strM19835lCixm.getClass();
        switch (strM19835lCixm.hashCode()) {
            case -318184504:
                if (!strM19835lCixm.equals("preview")) {
                    b = -1;
                }
                break;
            case -309387644:
                b = !strM19835lCixm.equals("program") ? (byte) -1 : (byte) 1;
                break;
            case 3227604:
                b = !strM19835lCixm.equals("idle") ? (byte) -1 : (byte) 2;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                return 2;
            case 1:
                return 3;
            case 2:
                return 1;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static String m19777qkFVOXoBRSAaY(String str) {
        for (int i = 0; i < f18551zyhKq.length; i++) {
            CharSequence charSequence = f18553Cixm[i];
            String str2 = f18551zyhKq[i] + "x" + f18552YbLdHgwGPDjtfZsN[i];
            if (str.contains(str2) || str.contains(charSequence)) {
                return str2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m19778oBRSAaY(final Socket socket) {
        new Thread(new Runnable() { // from class: com.dev47apps.obsdroidcam.Zh
            @Override // java.lang.Runnable
            public final void run() throws IOException {
                socket.close();
            }
        }).start();
    }

    public native void CheckMDNS();

    public native byte[] ServiceMDNS(byte[] bArr, byte[] bArr2, byte[] bArr3, int i);

    public native void StopMDNS();

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        int i;
        byte[] bArr = new byte[Buffer.SEGMENTING_THRESHOLD];
        try {
            InetAddress[] allByName = InetAddress.getAllByName(new String(UB.f17870YbLdHgwGPDjtfZsN));
            if (allByName != null && allByName.length > 0 && allByName[0].isLoopbackAddress()) {
                this.f18571jtfZsNJMlC = true;
            }
        } catch (Exception unused) {
        }
        try {
            if (this.f18572hKqkFVOX > 65000) {
                throw new Exception("Server port must be < 65000");
            }
            ServerSocket serverSocket = new ServerSocket(this.f18572hKqkFVOX);
            serverSocket.setSoTimeout(64);
            if (this.f18554lCixm) {
                this.f18566Cixm.obtainMessage(25, UB.m18948YbLdHgwGPDjtfZsN(ServiceMDNS(this.f18556OXoBRS.getBytes(), ("Android-" + this.f18568YbLdHgw).getBytes(), this.f18568YbLdHgw.getBytes(), this.f18572hKqkFVOX), false)).sendToTarget();
            }
            this.f18557EcrQTnpuWeU = true;
            UB.m18949jtfZsNJMlC("server start");
            int i2 = 0;
            while (this.f18557EcrQTnpuWeU) {
                if (this.f18554lCixm) {
                    CheckMDNS();
                }
                try {
                    Socket socketAccept = serverSocket.accept();
                    UB.m18943fZsNJMl("connection from " + socketAccept.getInetAddress().getHostAddress());
                    try {
                        socketAccept.setKeepAlive(true);
                        socketAccept.setSoTimeout(Sdk.SDKError.Reason.MEDIATION_ERROR_VALUE);
                        try {
                            i = socketAccept.getInputStream().read(bArr);
                        } catch (Exception e) {
                            UB.m18950qkFVOXoBRSAaY(e.toString());
                            if (i2 < 2) {
                                if (!(e instanceof SocketTimeoutException)) {
                                    this.f18566Cixm.obtainMessage(5, "read error: " + e.getMessage()).sendToTarget();
                                }
                                i2++;
                            }
                            i = -1;
                        }
                        if (i > 0) {
                            String str = new String(bArr, 0, Math.min(i, Buffer.SEGMENTING_THRESHOLD));
                            if (!m19783ixm(socketAccept, str, bArr)) {
                                if (m19779EcrQTnpuWeUzy(socketAccept, str, bArr)) {
                                    ixm ixmVar = new ixm();
                                    try {
                                        socketAccept.setSoTimeout(256);
                                        ixmVar.f18581hKqkFVOX = socketAccept;
                                        ixmVar.start();
                                    } catch (Exception unused2) {
                                        socketAccept.close();
                                    }
                                }
                            }
                        }
                        socketAccept.close();
                    } catch (Exception e2) {
                        UB.m18950qkFVOXoBRSAaY(e2.toString());
                        socketAccept.close();
                    }
                } catch (Exception unused3) {
                }
            }
            try {
                serverSocket.close();
            } catch (Exception unused4) {
            }
            if (this.f18554lCixm) {
                StopMDNS();
            }
        } catch (Exception e3) {
            UB.m18950qkFVOXoBRSAaY(e3.toString());
            this.f18567EcrQTnpuWeUz = R.string.e_server_start;
            this.f18566Cixm.obtainMessage(5, R.string.e_server_start, 0).sendToTarget();
            this.f18566Cixm.obtainMessage(4).sendToTarget();
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean m19779EcrQTnpuWeUzy(Socket socket, String str, byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (str.startsWith("GET / HTTP/1.") || str.startsWith("GET /index")) {
            m19774lCixm(socket, "Location: /remote");
        } else if (str.startsWith("GET /remote ")) {
            lCixm.m19833RSAaYb(this.f18560XoBRSAaYbLdHgw, socket, "remote.htm", null, null, lCixm.f18611EcrQTnpuWeUzy, bArr);
        } else if (str.startsWith("GET /v1/phone/battery_info")) {
            lCixm.m19837qkFVOXoB(socket, sb, this.f18562eUzyhK.getIntProperty(4), this.f18562eUzyhK.getIntProperty(2));
        } else {
            if (str.startsWith("GET /v1/phone/battery_level") || str.startsWith("GET /battery ")) {
                int intProperty = this.f18562eUzyhK.getIntProperty(4);
                if (intProperty <= 0) {
                    return false;
                }
                sb.append(intProperty);
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("GET /v1/phone/name")) {
                sb.append(this.f18568YbLdHgw);
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("GET /v1/camera/camera_list")) {
                for (String str2 : this.f18555xb13f1487.f18680RSAaYb.m19929zyhKqkFVO()) {
                    sb.append(str2);
                    sb.append("\n");
                }
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("GET /v1/camera/info")) {
                if (!this.f18561zyhKqkFVO) {
                    lCixm.m19831EcrQTnpuWeUzy(socket, "550 Restricted", null, lCixm.f18611EcrQTnpuWeUzy, sb.toString().getBytes());
                } else if (this.f18569LdHgwGPDjtfZsNJM) {
                    lCixm.m19831EcrQTnpuWeUzy(socket, "555 Service Stopped", null, lCixm.f18611EcrQTnpuWeUzy, sb.toString().getBytes());
                } else {
                    lCixm.m19842zyhKq(socket, sb, this.f18555xb13f1487.m19902zyhKqkFVOX(), this.f18555xb13f1487.f18687qkFVOXoBRSAaY);
                }
            } else if (str.startsWith("PUT /v1/camera/active")) {
                int iM19834fZsNJMl = lCixm.m19834fZsNJMl(str, "active");
                if (iM19834fZsNJMl < 0) {
                    return false;
                }
                this.f18566Cixm.obtainMessage(16, 5, iM19834fZsNJMl, socket).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/camera/mic_toggle")) {
                this.f18566Cixm.obtainMessage(16, 7, 0, socket).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/camera/torch_toggle")) {
                this.f18555xb13f1487.m19883XoBRSAaYbLdHgw();
                this.f18566Cixm.sendEmptyMessage(32);
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/camera/wb_mode")) {
                int iM19834fZsNJMl2 = lCixm.m19834fZsNJMl(str, "wb_mode");
                if (iM19834fZsNJMl2 < 0) {
                    return false;
                }
                this.f18566Cixm.obtainMessage(16, 1, iM19834fZsNJMl2, socket).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/camera/wbl_toggle")) {
                this.f18555xb13f1487.m19896Cixm();
                this.f18566Cixm.sendEmptyMessage(32);
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/camera/ae_toggle")) {
                this.f18555xb13f1487.m19880EcrQTnpuWeU();
                this.f18566Cixm.sendEmptyMessage(32);
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/camera/el_toggle")) {
                this.f18555xb13f1487.m19887ZsNJMlCixm();
                this.f18566Cixm.sendEmptyMessage(32);
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/camera/autofocus_mode")) {
                int iM19834fZsNJMl3 = lCixm.m19834fZsNJMl(str, "autofocus_mode");
                if (iM19834fZsNJMl3 >= 0) {
                    this.f18566Cixm.obtainMessage(16, 2, iM19834fZsNJMl3, socket).sendToTarget();
                }
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/camera/autofocus")) {
                this.f18566Cixm.obtainMessage(16, 9, 0, socket).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v3/camera/zoom/")) {
                this.f18566Cixm.obtainMessage(16, 0, 0, lCixm.m19832DjtfZs(str, "zoom", 0.0f)).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v3/camera/ev/")) {
                this.f18566Cixm.obtainMessage(16, 3, 0, lCixm.m19832DjtfZs(str, "ev", 0.0f)).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v3/camera/ss/")) {
                this.f18566Cixm.obtainMessage(16, 16, 0, lCixm.m19832DjtfZs(str, "ss", 0.0f)).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v3/camera/iso/")) {
                this.f18566Cixm.obtainMessage(16, 24, 0, lCixm.m19832DjtfZs(str, "iso", 0.0f)).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v2/camera/wb_level")) {
                int iM19834fZsNJMl4 = lCixm.m19834fZsNJMl(str, "wb_level");
                if (iM19834fZsNJMl4 >= 0 && iM19834fZsNJMl4 <= 100) {
                    this.f18566Cixm.obtainMessage(16, 4, iM19834fZsNJMl4, socket).sendToTarget();
                }
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v3/camera/mf/")) {
                this.f18566Cixm.obtainMessage(16, 32, 0, lCixm.m19832DjtfZs(str, "mf", 0.0f)).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/tally")) {
                int iM19775puWeUzyhK = m19775puWeUzyhK(str);
                if (iM19775puWeUzyhK > 0) {
                    this.f18559RSAaY = iM19775puWeUzyhK;
                    this.f18566Cixm.obtainMessage(16, 8, iM19775puWeUzyhK, socket).sendToTarget();
                }
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/restart")) {
                this.f18566Cixm.obtainMessage(16, 6, 0, socket).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("PUT /v1/stop")) {
                this.f18566Cixm.obtainMessage(16, 10, 0).sendToTarget();
                lCixm.m19838ixm(socket, sb.toString().getBytes());
            } else if (str.startsWith("GET /assets/strings.js")) {
                lCixm.m19836RSAaYbLdHgwGP(this.f18560XoBRSAaYbLdHgw, socket, sb);
            } else {
                if (str.startsWith("GET /video")) {
                    UB.m18949jtfZsNJMlC("(http) video request - Force Closing connection");
                    return false;
                }
                for (String str3 : lCixm.f18614zyhKqkFVOX) {
                    if (str.startsWith("GET /" + str3)) {
                        lCixm.m19833RSAaYb(this.f18560XoBRSAaYbLdHgw, socket, str3, null, null, null, bArr);
                        return true;
                    }
                }
                UB.m18943fZsNJMl("No matches for request:");
                UB.m18949jtfZsNJMlC(str);
                lCixm.m19838ixm(socket, null);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m19780DjtfZs() {
        NsdManager nsdManager = this.f18564OXoBRSAa;
        if (nsdManager == null || !this.f18563ZsNJMlCixm) {
            return;
        }
        try {
            nsdManager.unregisterService(this.f18565sNJMlCixm);
        } finally {
            this.f18563ZsNJMlCixm = false;
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m19782fZsNJMl() {
        if (this.f18564OXoBRSAa == null || this.f18572hKqkFVOX == 0 || this.f18563ZsNJMlCixm) {
            return;
        }
        NsdServiceInfo nsdServiceInfo = new NsdServiceInfo();
        nsdServiceInfo.setAttribute("name", this.f18568YbLdHgw);
        nsdServiceInfo.setServiceName("DroidCam");
        nsdServiceInfo.setServiceType("_droidcamobs._tcp.");
        nsdServiceInfo.setPort(this.f18572hKqkFVOX);
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            UB.m18943fZsNJMl("nsdManager registerService skip on api", Integer.valueOf(i));
        } else {
            this.f18564OXoBRSAa.registerService(nsdServiceInfo, 1, this.f18565sNJMlCixm);
            this.f18563ZsNJMlCixm = true;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m19784YbLdHgwGPDjtfZsN(Context context, Handler handler, int i, int i2) {
        this.f18558VOXoBRSAa = i & 6138;
        this.f18572hKqkFVOX = i2;
        this.f18566Cixm = handler;
        this.f18560XoBRSAaYbLdHgw = context;
        if (this.f18564OXoBRSAa == null || Build.VERSION.SDK_INT <= 33) {
            m19782fZsNJMl();
        } else {
            this.f18554lCixm = true;
        }
        start();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public void m19785jtfZsNJMlC() {
        this.f18557EcrQTnpuWeU = false;
        m19780DjtfZs();
    }

    static {
        System.loadLibrary("mdns");
        f18551zyhKq = new int[]{640, 960, Segment.SHARE_MINIMUM, 1280, 1920, 1920, 2560, 3840};
        f18552YbLdHgwGPDjtfZsN = new int[]{480, 720, 768, 720, 1080, 1440, 1440, 2160};
        f18553Cixm = new String[]{"480p", "720s", "768s", "720p", "1080p", xBrkh.mzwraQctEihXJ, "1440p", "2160p"};
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean m19781RSAaYb(EcrQTnpuWeUzy ecrQTnpuWeUzy, String str) {
        if (ecrQTnpuWeUzy.f18576zyhKqkFVOX >= 0 && !this.f18569LdHgwGPDjtfZsNJM && str != null && !str.isEmpty()) {
            String[] strArrSplit = str.split("x");
            if (strArrSplit.length != 2) {
                return false;
            }
            try {
                ecrQTnpuWeUzy.f18573EcrQTnpuWeUzy = Integer.parseInt(strArrSplit[0]);
                ecrQTnpuWeUzy.f18575ixm = Integer.parseInt(strArrSplit[1]);
            } catch (Exception unused) {
                ecrQTnpuWeUzy.f18573EcrQTnpuWeUzy = 0;
                ecrQTnpuWeUzy.f18575ixm = 0;
            }
            UB.m18949jtfZsNJMlC(OinyKsWeRKQE.QWii, ecrQTnpuWeUzy.f18573EcrQTnpuWeUzy + "x" + ecrQTnpuWeUzy.f18575ixm, "from", str);
            int i = ecrQTnpuWeUzy.f18573EcrQTnpuWeUzy;
            int[] iArr = f18551zyhKq;
            if (i >= iArr[0] && i <= iArr[iArr.length - 1]) {
                int i2 = ecrQTnpuWeUzy.f18575ixm;
                int[] iArr2 = f18552YbLdHgwGPDjtfZsN;
                if (i2 >= iArr2[0] && i2 <= iArr2[iArr2.length - 1]) {
                    int i3 = ecrQTnpuWeUzy.f18576zyhKqkFVOX;
                    if (i3 != 2 || i2 <= 1080) {
                        if (i3 == 3 && ecrQTnpuWeUzy.f18574RSAaYb == 600) {
                            UB.m18950qkFVOXoBRSAaY("classic client does not support hevc");
                            return false;
                        }
                        try {
                            ecrQTnpuWeUzy.f18578oBRSAaY.setSendBufferSize(262144);
                        } catch (Exception unused2) {
                        }
                        this.f18566Cixm.obtainMessage(11, ecrQTnpuWeUzy).sendToTarget();
                        return true;
                    }
                    String str2 = String.format(this.f18560XoBRSAaYbLdHgw.getString(R.string.e_format_size), "MJPG");
                    UB.m18950qkFVOXoBRSAaY(str2);
                    int[] iArr3 = this.f18570VOXoBRSAaYb;
                    int i4 = iArr3[2];
                    iArr3[2] = i4 + 1;
                    if (i4 % 4 == 0) {
                        this.f18566Cixm.obtainMessage(5, str2).sendToTarget();
                    }
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m19783ixm(Socket socket, String str, byte[] bArr) {
        if (str.startsWith("GET /v1/video") || str.equals("GET /v1/audio") || str.startsWith("GET /v3/video/") || str.startsWith("GET /v2/video")) {
            int[] iArr = this.f18570VOXoBRSAaYb;
            int i = iArr[0];
            iArr[0] = i + 1;
            if (i == 0) {
                this.f18566Cixm.obtainMessage(5, R.string.e_legacy_plugin, 0).sendToTarget();
            }
        } else {
            if (str.startsWith("GET /v5/video/") || str.startsWith("GET /v4/video/")) {
                EcrQTnpuWeUzy ecrQTnpuWeUzy = new EcrQTnpuWeUzy();
                ecrQTnpuWeUzy.f18576zyhKqkFVOX = VideoEncoder.m19788ixm(str);
                ecrQTnpuWeUzy.f18578oBRSAaY = socket;
                ecrQTnpuWeUzy.f18577jtfZsNJMlC = str;
                int iM19841YbLdHgwGPDjtfZsN = lCixm.m19841YbLdHgwGPDjtfZsN(str, "client", ".");
                ecrQTnpuWeUzy.f18574RSAaYb = iM19841YbLdHgwGPDjtfZsN;
                if (iM19841YbLdHgwGPDjtfZsN < 100) {
                    ecrQTnpuWeUzy.f18574RSAaYb = 100;
                }
                return m19781RSAaYb(ecrQTnpuWeUzy, str.startsWith("GET /v4/video/") ? m19777qkFVOXoBRSAaY(str) : lCixm.m19835lCixm(str, VideoEncoder.m19786RSAaYb(ecrQTnpuWeUzy.f18576zyhKqkFVOX)));
            }
            if (str.startsWith("CMD /v3/video/")) {
                EcrQTnpuWeUzy ecrQTnpuWeUzy2 = new EcrQTnpuWeUzy();
                ecrQTnpuWeUzy2.f18576zyhKqkFVOX = VideoEncoder.m19788ixm(str);
                ecrQTnpuWeUzy2.f18578oBRSAaY = socket;
                ecrQTnpuWeUzy2.f18577jtfZsNJMlC = str;
                ecrQTnpuWeUzy2.f18574RSAaYb = Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE;
                return m19781RSAaYb(ecrQTnpuWeUzy2, m19777qkFVOXoBRSAaY(str));
            }
            if (str.startsWith("GET /video")) {
                if (!this.f18569LdHgwGPDjtfZsNJM && !this.f18555xb13f1487.m19895sNJMlCixm()) {
                    EcrQTnpuWeUzy ecrQTnpuWeUzy3 = new EcrQTnpuWeUzy();
                    ecrQTnpuWeUzy3.f18576zyhKqkFVOX = 2;
                    ecrQTnpuWeUzy3.f18578oBRSAaY = socket;
                    ecrQTnpuWeUzy3.f18577jtfZsNJMlC = str;
                    ecrQTnpuWeUzy3.f18574RSAaYb = 1;
                    String strM19777qkFVOXoBRSAaY = m19777qkFVOXoBRSAaY(str);
                    if (strM19777qkFVOXoBRSAaY == null) {
                        strM19777qkFVOXoBRSAaY = lCixm.m19835lCixm(str, "video");
                    }
                    if (strM19777qkFVOXoBRSAaY.isEmpty()) {
                        strM19777qkFVOXoBRSAaY = "1280x720";
                    }
                    return m19781RSAaYb(ecrQTnpuWeUzy3, strM19777qkFVOXoBRSAaY);
                }
                lCixm.m19833RSAaYb(this.f18560XoBRSAaYbLdHgw, socket, "busy.htm", null, null, lCixm.f18611EcrQTnpuWeUzy, bArr);
            } else if (str.startsWith("GET /v6/video") || str.startsWith("GET /v7/video") || str.startsWith(wOsbJFEvz.YrPZmUJosteg) || str.startsWith("GET /v4/audio")) {
                int[] iArr2 = this.f18570VOXoBRSAaYb;
                int i2 = iArr2[1];
                iArr2[1] = i2 + 1;
                if (i2 % 4 == 0) {
                    this.f18566Cixm.obtainMessage(5, R.string.e_legacy_app, 0).sendToTarget();
                }
            } else if (str.startsWith("GET /v2/audio") || str.startsWith("GET /v1/audio.2")) {
                if (!this.f18569LdHgwGPDjtfZsNJM) {
                    this.f18566Cixm.obtainMessage(10, 2, 0, socket).sendToTarget();
                    return true;
                }
            } else if (str.contains("CMD /v2/audio") && !this.f18569LdHgwGPDjtfZsNJM) {
                UB.m18943fZsNJMl("legacy audio is not supported");
            }
        }
        return false;
    }
}
