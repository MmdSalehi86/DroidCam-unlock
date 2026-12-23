package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzajy implements zzao {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f27052EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f27053zyhKqkFVOX;

    public zzajy(String str, String str2) {
        this.f27053zyhKqkFVOX = zzgss.m37357EcrQTnpuWeUzy(str);
        this.f27052EcrQTnpuWeUzy = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzajy.class == obj.getClass()) {
            zzajy zzajyVar = (zzajy) obj;
            if (this.f27053zyhKqkFVOX.equals(zzajyVar.f27053zyhKqkFVOX) && this.f27052EcrQTnpuWeUzy.equals(zzajyVar.f27052EcrQTnpuWeUzy)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f27053zyhKqkFVOX.hashCode() + 527) * 31) + this.f27052EcrQTnpuWeUzy.hashCode();
    }

    public final String toString() {
        String str = this.f27053zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f27052EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 5 + String.valueOf(str2).length());
        sb.append("VC: ");
        sb.append(str);
        sb.append("=");
        sb.append(str2);
        return sb.toString();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.google.android.gms.internal.ads.zzao
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo29511zyhKqkFVOX(zzam zzamVar) {
        Integer numM37722puWeUzyhK;
        Integer numM37722puWeUzyhK2;
        Integer numM37722puWeUzyhK3;
        Integer numM37722puWeUzyhK4;
        String str = this.f27053zyhKqkFVOX;
        switch (str.hashCode()) {
            case -1935137620:
                if (str.equals("TOTALTRACKS") && (numM37722puWeUzyhK = zzhah.m37722puWeUzyhK(this.f27052EcrQTnpuWeUzy, 10)) != null) {
                    zzamVar.m29681zyhKqkFVO(numM37722puWeUzyhK);
                    break;
                }
                break;
            case -215998278:
                if (str.equals("TOTALDISCS") && (numM37722puWeUzyhK2 = zzhah.m37722puWeUzyhK(this.f27052EcrQTnpuWeUzy, 10)) != null) {
                    zzamVar.m29711VOXoBRSAaYb(numM37722puWeUzyhK2);
                    break;
                }
                break;
            case -113312716:
                if (str.equals("TRACKNUMBER") && (numM37722puWeUzyhK3 = zzhah.m37722puWeUzyhK(this.f27052EcrQTnpuWeUzy, 10)) != null) {
                    zzamVar.m29713jtfZsNJMlC(numM37722puWeUzyhK3);
                    break;
                }
                break;
            case 62359119:
                if (str.equals("ALBUM")) {
                    zzamVar.m29696EcrQTnpuWeUz(this.f27052EcrQTnpuWeUzy);
                }
                break;
            case 67703139:
                if (str.equals("GENRE")) {
                    zzamVar.m29692sNJMlCixm(this.f27052EcrQTnpuWeUzy);
                }
                break;
            case 79833656:
                if (str.equals("TITLE")) {
                    zzamVar.m29704AaYbLdHgwGPDjtfZ(this.f27052EcrQTnpuWeUzy);
                }
                break;
            case 428414940:
                if (str.equals("DESCRIPTION")) {
                    zzamVar.m29679RSAaY(this.f27052EcrQTnpuWeUzy);
                }
                break;
            case 993300766:
                if (str.equals("DISCNUMBER") && (numM37722puWeUzyhK4 = zzhah.m37722puWeUzyhK(this.f27052EcrQTnpuWeUzy, 10)) != null) {
                    zzamVar.m29672xb13f1487(numM37722puWeUzyhK4);
                    break;
                }
                break;
            case 1746739798:
                if (str.equals("ALBUMARTIST")) {
                    zzamVar.m29678VOXoBRSAa(this.f27052EcrQTnpuWeUzy);
                }
                break;
            case 1939198791:
                if (str.equals("ARTIST")) {
                    zzamVar.m29715hKqkFVOX(this.f27052EcrQTnpuWeUzy);
                }
                break;
        }
    }
}
