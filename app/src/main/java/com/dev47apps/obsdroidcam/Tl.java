package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Tl {

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Tl$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public interface EcrQTnpuWeUzy {
        int size();

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        byte mo18918zyhKqkFVOX(int i);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Tl$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements EcrQTnpuWeUzy {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ EcrQTnpuWeUzyhK f17823zyhKqkFVOX;

        public zyhKqkFVOX(EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) {
            this.f17823zyhKqkFVOX = ecrQTnpuWeUzyhK;
        }

        @Override // com.dev47apps.obsdroidcam.Tl.EcrQTnpuWeUzy
        public int size() {
            return this.f17823zyhKqkFVOX.size();
        }

        @Override // com.dev47apps.obsdroidcam.Tl.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public byte mo18918zyhKqkFVOX(int i) {
            return this.f17823zyhKqkFVOX.mo21570jtfZsNJMlC(i);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static String m18915EcrQTnpuWeUzy(EcrQTnpuWeUzy ecrQTnpuWeUzy) {
        StringBuilder sb = new StringBuilder(ecrQTnpuWeUzy.size());
        for (int i = 0; i < ecrQTnpuWeUzy.size(); i++) {
            byte bMo18918zyhKqkFVOX = ecrQTnpuWeUzy.mo18918zyhKqkFVOX(i);
            if (bMo18918zyhKqkFVOX == 34) {
                sb.append("\\\"");
            } else if (bMo18918zyhKqkFVOX == 39) {
                sb.append("\\'");
            } else if (bMo18918zyhKqkFVOX != 92) {
                switch (bMo18918zyhKqkFVOX) {
                    case 7:
                        sb.append("\\a");
                        break;
                    case 8:
                        sb.append("\\b");
                        break;
                    case 9:
                        sb.append("\\t");
                        break;
                    case 10:
                        sb.append("\\n");
                        break;
                    case 11:
                        sb.append("\\v");
                        break;
                    case 12:
                        sb.append("\\f");
                        break;
                    case 13:
                        sb.append("\\r");
                        break;
                    default:
                        if (bMo18918zyhKqkFVOX < 32 || bMo18918zyhKqkFVOX > 126) {
                            sb.append('\\');
                            sb.append((char) (((bMo18918zyhKqkFVOX >>> 6) & 3) + 48));
                            sb.append((char) (((bMo18918zyhKqkFVOX >>> 3) & 7) + 48));
                            sb.append((char) ((bMo18918zyhKqkFVOX & 7) + 48));
                        } else {
                            sb.append((char) bMo18918zyhKqkFVOX);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static String m18916ixm(String str) {
        return m18917zyhKqkFVOX(EcrQTnpuWeUzyhK.m23741RSAaYbLdHgwGP(str));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m18917zyhKqkFVOX(EcrQTnpuWeUzyhK ecrQTnpuWeUzyhK) {
        return m18915EcrQTnpuWeUzy(new zyhKqkFVOX(ecrQTnpuWeUzyhK));
    }
}
