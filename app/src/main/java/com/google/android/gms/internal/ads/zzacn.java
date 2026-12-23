package com.google.android.gms.internal.ads;

import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzacn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzgt f26364EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ByteBuffer f26365zyhKqkFVOX = ByteBuffer.allocateDirect(Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m29035EcrQTnpuWeUzy(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i = iPosition + Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE;
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, i));
        ByteBuffer byteBuffer2 = this.f26365zyhKqkFVOX;
        byteBuffer2.clear();
        byteBuffer2.put(byteBuffer);
        byteBuffer2.flip();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iLimit);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m29036RSAaYb(List list) {
        for (int i = 0; i < list.size(); i++) {
            if (((zzgs) list.get(i)).f41667zyhKqkFVOX == 1) {
                this.f26364EcrQTnpuWeUzy = zzgt.m37366zyhKqkFVOX((zzgs) list.get(i));
            }
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m29037ixm() {
        this.f26364EcrQTnpuWeUzy = null;
        m29039oBRSAaY();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int m29038zyhKqkFVOX(ByteBuffer byteBuffer, boolean z) {
        zzgt zzgtVar;
        zzgq zzgqVarM37239EcrQTnpuWeUzy;
        ByteBuffer byteBuffer2 = this.f26365zyhKqkFVOX;
        if (byteBuffer2.hasRemaining()) {
            m29036RSAaYb(zzgu.m37407zyhKqkFVOX(byteBuffer2));
            m29039oBRSAaY();
        }
        List listM37407zyhKqkFVOX = zzgu.m37407zyhKqkFVOX(byteBuffer);
        m29036RSAaYb(listM37407zyhKqkFVOX);
        int size = listM37407zyhKqkFVOX.size() - 1;
        int i = 0;
        while (size >= 0) {
            zzgs zzgsVar = (zzgs) listM37407zyhKqkFVOX.get(size);
            int i2 = zzgsVar.f41667zyhKqkFVOX;
            if (i2 != 2 && i2 != 15) {
                if (i2 == 3) {
                    if (!z) {
                        break;
                    }
                    i2 = 3;
                    if (i2 != 6) {
                        break;
                    }
                    break;
                }
                if ((i2 != 6 && i2 != 3) || (zzgtVar = this.f26364EcrQTnpuWeUzy) == null || (zzgqVarM37239EcrQTnpuWeUzy = zzgq.m37239EcrQTnpuWeUzy(zzgtVar, zzgsVar)) == null || zzgqVarM37239EcrQTnpuWeUzy.m37240zyhKqkFVOX()) {
                    break;
                }
            }
            if (((zzgs) listM37407zyhKqkFVOX.get(size)).f41667zyhKqkFVOX == 6 || ((zzgs) listM37407zyhKqkFVOX.get(size)).f41667zyhKqkFVOX == 3) {
                i++;
            }
            size--;
        }
        if (i > 1 || size + 1 >= 8) {
            return byteBuffer.limit();
        }
        return size >= 0 ? ((zzgs) listM37407zyhKqkFVOX.get(size)).f41666EcrQTnpuWeUzy.limit() : byteBuffer.position();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m29039oBRSAaY() {
        ByteBuffer byteBuffer = this.f26365zyhKqkFVOX;
        byteBuffer.position(byteBuffer.limit());
    }
}
