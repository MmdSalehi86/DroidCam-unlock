package androidx.media3.datasource;

import android.net.Uri;
import androidx.media3.common.util.Assertions;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;

/* JADX INFO: loaded from: classes.dex */
public final class UdpDataSource extends BaseDataSource {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public boolean f8508DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public MulticastSocket f8509fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public DatagramSocket f8510lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f8511qkFVOXoB;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Uri f8512puWeUzyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public InetAddress f8513YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final byte[] f8514jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final DatagramPacket f8515qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f8516oBRSAaY;

    public static final class UdpDataSourceException extends DataSourceException {
        public UdpDataSourceException(Throwable th, int i) {
            super(th, i);
        }
    }

    public UdpDataSource() {
        this(2000);
    }

    @Override // androidx.media3.datasource.DataSource
    public void close() {
        this.f8512puWeUzyhK = null;
        MulticastSocket multicastSocket = this.f8509fZsNJMl;
        if (multicastSocket != null) {
            try {
                multicastSocket.leaveGroup((InetAddress) Assertions.m8066oBRSAaY(this.f8513YbLdHgwGPDjtfZsN));
            } catch (IOException unused) {
            }
            this.f8509fZsNJMl = null;
        }
        DatagramSocket datagramSocket = this.f8510lCixm;
        if (datagramSocket != null) {
            datagramSocket.close();
            this.f8510lCixm = null;
        }
        this.f8513YbLdHgwGPDjtfZsN = null;
        this.f8511qkFVOXoB = 0;
        if (this.f8508DjtfZs) {
            this.f8508DjtfZs = false;
            m8491EcrQTnpuWeU();
        }
    }

    @Override // androidx.media3.common.DataReader
    public int read(byte[] bArr, int i, int i2) throws UdpDataSourceException {
        if (i2 == 0) {
            return 0;
        }
        if (this.f8511qkFVOXoB == 0) {
            try {
                ((DatagramSocket) Assertions.m8066oBRSAaY(this.f8510lCixm)).receive(this.f8515qkFVOXoBRSAaY);
                int length = this.f8515qkFVOXoBRSAaY.getLength();
                this.f8511qkFVOXoB = length;
                m8492RSAaYbLdHgwGP(length);
            } catch (SocketTimeoutException e) {
                throw new UdpDataSourceException(e, 2002);
            } catch (IOException e2) {
                throw new UdpDataSourceException(e2, 2001);
            }
        }
        int length2 = this.f8515qkFVOXoBRSAaY.getLength();
        int i3 = this.f8511qkFVOXoB;
        int iMin = Math.min(i3, i2);
        System.arraycopy(this.f8514jtfZsNJMlC, length2 - i3, bArr, i, iMin);
        this.f8511qkFVOXoB -= iMin;
        return iMin;
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo8482EcrQTnpuWeUzy(DataSpec dataSpec) throws UdpDataSourceException {
        Uri uri = dataSpec.f8360zyhKqkFVOX;
        this.f8512puWeUzyhK = uri;
        String str = (String) Assertions.m8066oBRSAaY(uri.getHost());
        int port = this.f8512puWeUzyhK.getPort();
        m8494zyhKqkFVOX(dataSpec);
        try {
            this.f8513YbLdHgwGPDjtfZsN = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(this.f8513YbLdHgwGPDjtfZsN, port);
            if (this.f8513YbLdHgwGPDjtfZsN.isMulticastAddress()) {
                MulticastSocket multicastSocket = new MulticastSocket(inetSocketAddress);
                this.f8509fZsNJMl = multicastSocket;
                multicastSocket.joinGroup(this.f8513YbLdHgwGPDjtfZsN);
                this.f8510lCixm = this.f8509fZsNJMl;
            } else {
                this.f8510lCixm = new DatagramSocket(inetSocketAddress);
            }
            this.f8510lCixm.setSoTimeout(this.f8516oBRSAaY);
            this.f8508DjtfZs = true;
            m8493OXoBRSAaYbL(dataSpec);
            return -1L;
        } catch (IOException e) {
            throw new UdpDataSourceException(e, 2001);
        } catch (SecurityException e2) {
            throw new UdpDataSourceException(e2, 2006);
        }
    }

    @Override // androidx.media3.datasource.DataSource
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public Uri mo8485qkFVOXoB() {
        return this.f8512puWeUzyhK;
    }

    public UdpDataSource(int i) {
        this(i, 8000);
    }

    public UdpDataSource(int i, int i2) {
        super(true);
        this.f8516oBRSAaY = i2;
        byte[] bArr = new byte[i];
        this.f8514jtfZsNJMlC = bArr;
        this.f8515qkFVOXoBRSAaY = new DatagramPacket(bArr, 0, i);
    }
}
