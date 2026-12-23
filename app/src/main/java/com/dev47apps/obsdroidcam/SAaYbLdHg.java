package com.dev47apps.obsdroidcam;

import android.system.ErrnoException;
import java.io.FileDescriptor;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᝊS㳱A㨶Ñᕧa㠟êᎩã㬕æ㤬YᜐÐⅣb㜹Ó㿕L㝣dᒠH㺚ìჴg, reason: invalid class name */
/* JADX INFO: loaded from: classes.dex */
public class SAaYbLdHg extends VOXoBRSAaYbLdHgw {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f21233RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f21234ixm;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f21235oBRSAaY;

    public SAaYbLdHg(int i, int i2, int i3) {
        super(i == 2 ? "JPEG-LEGACY" : "AVC-LEGACY");
        this.f21234ixm = 3;
        if (i == 3) {
            this.f21234ixm = 20;
        }
        this.f21234ixm += 30;
        this.f21233RSAaYb = i2;
        this.f21235oBRSAaY = i3;
    }

    @Override // com.dev47apps.obsdroidcam.VOXoBRSAaYbLdHgw
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void mo23109EcrQTnpuWeUzy(FileDescriptor fileDescriptor) throws ErrnoException, InterruptedIOException {
        this.f22471EcrQTnpuWeUzy.clear();
        this.f22471EcrQTnpuWeUzy.put((byte) ((this.f21233RSAaYb >> 8) & 255));
        this.f22471EcrQTnpuWeUzy.put((byte) (this.f21233RSAaYb & 255));
        this.f22471EcrQTnpuWeUzy.put((byte) ((this.f21235oBRSAaY >> 8) & 255));
        this.f22471EcrQTnpuWeUzy.put((byte) (this.f21235oBRSAaY & 255));
        this.f22471EcrQTnpuWeUzy.put((byte) (this.f21234ixm & 255));
        this.f22471EcrQTnpuWeUzy.put((byte) -11);
        this.f22471EcrQTnpuWeUzy.put((byte) -24);
        this.f22471EcrQTnpuWeUzy.put((byte) -75);
        this.f22471EcrQTnpuWeUzy.put((byte) -48);
        this.f22471EcrQTnpuWeUzy.flip();
        VOXoBRSAaYbLdHgw.m24702ixm(fileDescriptor, this.f22471EcrQTnpuWeUzy, 9);
    }

    @Override // com.dev47apps.obsdroidcam.VOXoBRSAaYbLdHgw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void mo23110zyhKqkFVOX(FileDescriptor fileDescriptor, ByteBuffer byteBuffer, long j, int i) throws ErrnoException, InterruptedIOException {
        this.f22471EcrQTnpuWeUzy.clear();
        this.f22471EcrQTnpuWeUzy.put((byte) (i & 255));
        this.f22471EcrQTnpuWeUzy.put((byte) ((i >> 8) & 255));
        this.f22471EcrQTnpuWeUzy.put((byte) ((i >> 16) & 255));
        this.f22471EcrQTnpuWeUzy.put((byte) ((i >> 24) & 255));
        this.f22471EcrQTnpuWeUzy.flip();
        VOXoBRSAaYbLdHgw.m24702ixm(fileDescriptor, this.f22471EcrQTnpuWeUzy, 4);
        VOXoBRSAaYbLdHgw.m24702ixm(fileDescriptor, byteBuffer, i);
    }
}
