package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzip extends zzhh {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f43721DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public InetAddress f43722fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public MulticastSocket f43723lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public DatagramSocket f43724puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f43725YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final DatagramPacket f43726jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public Uri f43727qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final byte[] f43728oBRSAaY;

    public zzip() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    public final Uri zzc() {
        return this.f43727qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo32548zyhKqkFVOX(zzht zzhtVar) throws zzio {
        Uri uri = zzhtVar.f42773zyhKqkFVOX;
        this.f43727qkFVOXoBRSAaY = uri;
        String host = uri.getHost();
        host.getClass();
        int port = this.f43727qkFVOXoBRSAaY.getPort();
        m38025ixm(zzhtVar);
        try {
            this.f43722fZsNJMl = InetAddress.getByName(host);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f43722fZsNJMl, port);
            if (this.f43722fZsNJMl.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f43723lCixm = multicastSocket;
                multicastSocket.joinGroup(this.f43722fZsNJMl);
                this.f43724puWeUzyhK = this.f43723lCixm;
            } else {
                this.f43724puWeUzyhK = new DatagramSocket(inetSocketAddress);
            }
            this.f43724puWeUzyhK.setSoTimeout(8000);
            this.f43725YbLdHgwGPDjtfZsN = true;
            m38024RSAaYb(zzhtVar);
            return -1L;
        } catch (IOException e) {
            throw new zzio(e, 2001);
        } catch (SecurityException e2) {
            throw new zzio(e2, 2006);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhp
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final void mo32549qkFVOXoBRSAaY() {
        this.f43727qkFVOXoBRSAaY = null;
        MulticastSocket multicastSocket = this.f43723lCixm;
        if (multicastSocket != null) {
            try {
                InetAddress inetAddress = this.f43722fZsNJMl;
                if (inetAddress == null) {
                    throw null;
                }
                multicastSocket.leaveGroup(inetAddress);
                this.f43723lCixm = null;
            } catch (IOException unused) {
            }
        }
        DatagramSocket datagramSocket = this.f43724puWeUzyhK;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f43724puWeUzyhK = null;
        }
        this.f43722fZsNJMl = null;
        this.f43721DjtfZs = 0;
        if (this.f43725YbLdHgwGPDjtfZsN) {
            this.f43725YbLdHgwGPDjtfZsN = false;
            m38026jtfZsNJMlC();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzj
    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó */
    public final int mo29380VOXoBRSAaYb(byte[] bArr, int i, int i2) throws zzio {
        if (i2 == 0) {
            return 0;
        }
        if (this.f43721DjtfZs == 0) {
            try {
                DatagramSocket datagramSocket = this.f43724puWeUzyhK;
                if (datagramSocket == null) {
                    throw null;
                }
                DatagramPacket datagramPacket = this.f43726jtfZsNJMlC;
                datagramSocket.receive(datagramPacket);
                int length = datagramPacket.getLength();
                this.f43721DjtfZs = length;
                m38027oBRSAaY(length);
            } catch (SocketTimeoutException e) {
                throw new zzio(e, 2002);
            } catch (IOException e2) {
                throw new zzio(e2, 2001);
            }
        }
        int length2 = this.f43726jtfZsNJMlC.getLength();
        int i3 = this.f43721DjtfZs;
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.f43728oBRSAaY, length2 - i3, bArr, i, iMin);
        this.f43721DjtfZs -= iMin;
        return iMin;
    }

    public zzip(int i) {
        super(true);
        byte[] bArr = new byte[2000];
        this.f43728oBRSAaY = bArr;
        this.f43726jtfZsNJMlC = new DatagramPacket(bArr, 0, 2000);
    }
}
