package androidx.media3.extractor.metadata.emsg;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class EventMessageEncoder {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final DataOutputStream f12078EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ByteArrayOutputStream f12079zyhKqkFVOX;

    public EventMessageEncoder() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f12079zyhKqkFVOX = byteArrayOutputStream;
        this.f12078EcrQTnpuWeUzy = new DataOutputStream(byteArrayOutputStream);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static void m12337EcrQTnpuWeUzy(DataOutputStream dataOutputStream, String str) throws IOException {
        dataOutputStream.writeBytes(str);
        dataOutputStream.writeByte(0);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public byte[] m12338zyhKqkFVOX(EventMessage eventMessage) {
        this.f12079zyhKqkFVOX.reset();
        try {
            m12337EcrQTnpuWeUzy(this.f12078EcrQTnpuWeUzy, eventMessage.f12077hKqkFVOX);
            String str = eventMessage.f12074EcrQTnpuWeUz;
            if (str == null) {
                str = "";
            }
            m12337EcrQTnpuWeUzy(this.f12078EcrQTnpuWeUzy, str);
            this.f12078EcrQTnpuWeUzy.writeLong(eventMessage.f12072VOXoBRSAa);
            this.f12078EcrQTnpuWeUzy.writeLong(eventMessage.f12073RSAaY);
            this.f12078EcrQTnpuWeUzy.write(eventMessage.f12075LdHgwGPDjtfZsNJM);
            this.f12078EcrQTnpuWeUzy.flush();
            return this.f12079zyhKqkFVOX.toByteArray();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
