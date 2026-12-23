package com.google.android.gms.internal.consent_sdk;

import com.google.android.ump.ConsentInformation;
import com.inmobi.ads.listeners.MDga.pMSxj;
import java.util.HashSet;

/* JADX INFO: loaded from: classes2.dex */
final class zzy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzcn f46002EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzcr f46004ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzz f46005zyhKqkFVOX;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f46003RSAaYb = 0;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public ConsentInformation.PrivacyOptionsRequirementStatus f46006oBRSAaY = ConsentInformation.PrivacyOptionsRequirementStatus.UNKNOWN;

    public zzy(zzz zzzVar, zzcn zzcnVar, zzcr zzcrVar) {
        this.f46005zyhKqkFVOX = zzzVar;
        this.f46002EcrQTnpuWeUzy = zzcnVar;
        this.f46004ixm = zzcrVar;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzab m42148zyhKqkFVOX() throws zzg {
        String str;
        zzcn zzcnVar = this.f46002EcrQTnpuWeUzy;
        int i = zzcnVar.f45596qkFVOXoBRSAaY;
        boolean z = i == 8;
        zzz zzzVar = this.f46005zyhKqkFVOX;
        zzzVar.f46009ixm.m41519puWeUzyhK(z);
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        switch (i2) {
            case 1:
            case 2:
            case 3:
                this.f46003RSAaYb = 3;
                break;
            case 4:
                this.f46003RSAaYb = 2;
                break;
            case 5:
                this.f46003RSAaYb = 1;
                break;
            case 6:
                throw new zzg(1, "Invalid response from server: ".concat(String.valueOf(zzcnVar.f45592ixm)));
            case 7:
                throw new zzg(3, pMSxj.DsdmMvB.concat(String.valueOf(zzcnVar.f45592ixm)));
            default:
                throw new zzg(1, "Invalid response from server.");
        }
        int i3 = zzcnVar.f45593puWeUzyhK;
        int i4 = i3 - 1;
        if (i3 == 0) {
            throw null;
        }
        if (i4 == 1) {
            this.f46006oBRSAaY = ConsentInformation.PrivacyOptionsRequirementStatus.REQUIRED;
        } else {
            if (i4 != 2) {
                throw new zzg(1, "Invalid response from server.");
            }
            this.f46006oBRSAaY = ConsentInformation.PrivacyOptionsRequirementStatus.NOT_REQUIRED;
        }
        String str2 = zzcnVar.f45594zyhKqkFVOX;
        zzbs zzbsVar = str2 == null ? null : new zzbs(zzcnVar.f45590EcrQTnpuWeUzy, str2);
        this.f46004ixm.m41581YbLdHgwGPDjtfZsN(zzcnVar.f45595jtfZsNJMlC);
        zzzVar.f46009ixm.m41516fZsNJMl(new HashSet(zzcnVar.f45591RSAaYb));
        for (zzcm zzcmVar : zzcnVar.f45597oBRSAaY) {
            int i5 = zzcmVar.f45588EcrQTnpuWeUzy;
            int i6 = i5 - 1;
            if (i5 == 0) {
                throw null;
            }
            if (i6 == 0) {
                str = null;
            } else if (i6 == 1) {
                str = "write";
            } else {
                if (i6 != 2) {
                    throw new RuntimeException(null, null);
                }
                str = "clear";
            }
            if (str != null) {
                zzzVar.f46010zyhKqkFVOX.m41632EcrQTnpuWeUzy(str, zzcmVar.f45589zyhKqkFVOX, zzzVar.f46007EcrQTnpuWeUzy);
            }
        }
        return new zzab(this.f46003RSAaYb, this.f46006oBRSAaY, zzbsVar, null);
    }
}
