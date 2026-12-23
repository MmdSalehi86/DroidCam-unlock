package com.dev47apps.obsdroidcam;

import android.system.ErrnoException;
import java.io.FileDescriptor;
import java.io.InterruptedIOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᴸàⵤZḖè㐖Ù㠶s㧛NᢠJㆌÀ㱡ðᄤMሶé㶄ú, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C1818ZsNJM extends VOXoBRSAaYbLdHgw {
    public C1818ZsNJM(String str) {
        super(str);
    }

    @Override // com.dev47apps.obsdroidcam.VOXoBRSAaYbLdHgw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo23110zyhKqkFVOX(FileDescriptor fileDescriptor, ByteBuffer byteBuffer, long j, int i) throws ErrnoException, InterruptedIOException {
        this.f22471EcrQTnpuWeUzy.clear();
        this.f22471EcrQTnpuWeUzy.putLong(j);
        this.f22471EcrQTnpuWeUzy.putInt(i);
        this.f22471EcrQTnpuWeUzy.flip();
        VOXoBRSAaYbLdHgw.m24702ixm(fileDescriptor, this.f22471EcrQTnpuWeUzy, 12);
        VOXoBRSAaYbLdHgw.m24702ixm(fileDescriptor, byteBuffer, i);
    }

    @Override // com.dev47apps.obsdroidcam.VOXoBRSAaYbLdHgw
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo23109EcrQTnpuWeUzy(FileDescriptor fileDescriptor) {
    }
}
