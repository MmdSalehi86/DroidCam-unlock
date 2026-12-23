package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzgzd extends zzgzg {

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final char[] f41965qkFVOXoBRSAaY;

    public zzgzd(zzgzc zzgzcVar) {
        super(zzgzcVar, null);
        this.f41965qkFVOXoBRSAaY = new char[512];
        zzgtj.m37387zyhKqkFVOX(zzgzcVar.m37654jtfZsNJMlC().length == 16);
        for (int i = 0; i < 256; i++) {
            this.f41965qkFVOXoBRSAaY[i] = zzgzcVar.m37653zyhKqkFVOX(i >>> 4);
            this.f41965qkFVOXoBRSAaY[i | 256] = zzgzcVar.m37653zyhKqkFVOX(i & 15);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgzg, com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int mo37656EcrQTnpuWeUzy(byte[] bArr, CharSequence charSequence) throws zzgzf {
        if (charSequence.length() % 2 == 1) {
            int length = charSequence.length();
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 21);
            sb.append("Invalid input length ");
            sb.append(length);
            throw new zzgzf(sb.toString());
        }
        int i = 0;
        int i2 = 0;
        while (i < charSequence.length()) {
            zzgzc zzgzcVar = this.f41966RSAaYb;
            bArr[i2] = (byte) (zzgzcVar.m37652ixm(charSequence.charAt(i + 1)) | (zzgzcVar.m37652ixm(charSequence.charAt(i)) << 4));
            i += 2;
            i2++;
        }
        return i2;
    }

    @Override // com.google.android.gms.internal.ads.zzgzg
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final zzgzh mo37657qkFVOXoB(zzgzc zzgzcVar, Character ch) {
        return new zzgzd(zzgzcVar);
    }

    @Override // com.google.android.gms.internal.ads.zzgzg, com.google.android.gms.internal.ads.zzgzh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo37658zyhKqkFVOX(Appendable appendable, byte[] bArr, int i, int i2) throws IOException {
        zzgtj.m37383RSAaYbLdHgwGP(0, i2, bArr.length);
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = bArr[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            char[] cArr = this.f41965qkFVOXoBRSAaY;
            appendable.append(cArr[i4]);
            appendable.append(cArr[i4 | 256]);
        }
    }

    public zzgzd(String str, String str2) {
        this(new zzgzc("base16()", "0123456789ABCDEF".toCharArray()));
    }
}
