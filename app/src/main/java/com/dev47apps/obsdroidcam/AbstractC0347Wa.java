package com.dev47apps.obsdroidcam;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Wa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC0347Wa {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Logger f18100zyhKqkFVOX = Logger.getLogger("okio.Okio");

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final InterfaceC1524zj m19266EcrQTnpuWeUzy(File file) {
        N.m18278jtfZsNJMlC(file, "<this>");
        return AbstractC0340Va.m19204qkFVOXoBRSAaY(new FileOutputStream(file, true));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final InterfaceC1524zj m19267RSAaYb(File file, boolean z) {
        N.m18278jtfZsNJMlC(file, "<this>");
        return AbstractC0340Va.m19204qkFVOXoBRSAaY(new FileOutputStream(file, z));
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final Rj m19268fZsNJMl(Socket socket) throws IOException {
        N.m18278jtfZsNJMlC(socket, "<this>");
        Kj kj = new Kj(socket);
        InputStream inputStream = socket.getInputStream();
        N.m18281oBRSAaY(inputStream, "getInputStream(...)");
        return kj.m23925VOXoBRSAa(new C0866l(inputStream, kj));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static final Rj m19269lCixm(InputStream inputStream) {
        N.m18278jtfZsNJMlC(inputStream, "<this>");
        return new C0866l(inputStream, new C1482ym());
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final boolean m19270ixm(AssertionError assertionError) {
        N.m18278jtfZsNJMlC(assertionError, "<this>");
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? Pk.m18505zyhKq(message, "getsockname failed", false, 2, null) : false) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static final Rj m19271puWeUzyhK(File file) {
        N.m18278jtfZsNJMlC(file, "<this>");
        return new C0866l(new FileInputStream(file), C1482ym.f20367oBRSAaY);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final InterfaceC1524zj m19273jtfZsNJMlC(Socket socket) throws IOException {
        N.m18278jtfZsNJMlC(socket, "<this>");
        Kj kj = new Kj(socket);
        OutputStream outputStream = socket.getOutputStream();
        N.m18281oBRSAaY(outputStream, "getOutputStream(...)");
        return kj.m23927EcrQTnpuWeUz(new C0183Bb(outputStream, kj));
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static /* synthetic */ InterfaceC1524zj m19274qkFVOXoBRSAaY(File file, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return AbstractC0340Va.m19203jtfZsNJMlC(file, z);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static final InterfaceC1524zj m19275oBRSAaY(OutputStream outputStream) {
        N.m18278jtfZsNJMlC(outputStream, "<this>");
        return new C0183Bb(outputStream, new C1482ym());
    }
}
