package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import com.applovin.shadow.okio.internal.Buffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzapq implements zzarg {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final List f27927zyhKqkFVOX;

    public zzapq(int i, List list) {
        this.f27927zyhKqkFVOX = list;
    }

    @Override // com.google.android.gms.internal.ads.zzarg
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzari mo29945EcrQTnpuWeUzy(int i, zzarf zzarfVar) {
        if (i != 2) {
            if (i == 3 || i == 4) {
                return new zzaqm(new zzaqf(zzarfVar.f28224EcrQTnpuWeUzy, zzarfVar.m30033zyhKqkFVOX(), "video/mp2t"));
            }
            if (i == 21) {
                return new zzaqm(new zzaqd("video/mp2t"));
            }
            if (i == 27) {
                return new zzaqm(new zzaqa(m29947ixm(zzarfVar), false, false, "video/mp2t"));
            }
            if (i == 36) {
                return new zzaqm(new zzaqc(m29947ixm(zzarfVar), "video/mp2t"));
            }
            if (i == 45) {
                return new zzaqm(new zzaqg("video/mp2t"));
            }
            if (i == 89) {
                return new zzaqm(new zzaps(zzarfVar.f28225RSAaYb, "video/mp2t"));
            }
            if (i == 172) {
                return new zzaqm(new zzapm(zzarfVar.f28224EcrQTnpuWeUzy, zzarfVar.m30033zyhKqkFVOX(), "video/mp2t"));
            }
            if (i == 257) {
                return new zzaqu(new zzaql("application/vnd.dvb.ait", "video/mp2t"));
            }
            if (i != 128) {
                if (i != 129) {
                    if (i != 138) {
                        if (i == 139) {
                            return new zzaqm(new zzapr(zzarfVar.f28224EcrQTnpuWeUzy, zzarfVar.m30033zyhKqkFVOX(), 5408, "video/mp2t"));
                        }
                        switch (i) {
                            case 15:
                                return new zzaqm(new zzapp(false, zzarfVar.f28224EcrQTnpuWeUzy, zzarfVar.m30033zyhKqkFVOX(), "video/mp2t"));
                            case 16:
                                return new zzaqm(new zzapy(m29946RSAaYb(zzarfVar), "video/mp2t"));
                            case 17:
                                return new zzaqm(new zzaqe(zzarfVar.f28224EcrQTnpuWeUzy, zzarfVar.m30033zyhKqkFVOX(), "video/mp2t"));
                            default:
                                switch (i) {
                                    case STORE_REGION_CODE_ERROR_VALUE:
                                        return new zzaqu(new zzaql("application/x-scte35", "video/mp2t"));
                                    case INVALID_CONFIG_RESPONSE_VALUE:
                                        break;
                                    case PRIVACY_URL_ERROR_VALUE:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                    }
                    return new zzaqm(new zzapr(zzarfVar.f28224EcrQTnpuWeUzy, zzarfVar.m30033zyhKqkFVOX(), Buffer.SEGMENTING_THRESHOLD, "video/mp2t"));
                }
                return new zzaqm(new zzapj(zzarfVar.f28224EcrQTnpuWeUzy, zzarfVar.m30033zyhKqkFVOX(), "video/mp2t"));
            }
        }
        return new zzaqm(new zzapv(m29946RSAaYb(zzarfVar), "video/mp2t"));
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzarl m29946RSAaYb(zzarf zzarfVar) {
        return new zzarl(m29949oBRSAaY(zzarfVar), "video/mp2t");
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzaqw m29947ixm(zzarf zzarfVar) {
        return new zzaqw(m29949oBRSAaY(zzarfVar), "video/mp2t");
    }

    @Override // com.google.android.gms.internal.ads.zzarg
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SparseArray mo29948zyhKqkFVOX() {
        return new SparseArray();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final List m29949oBRSAaY(zzarf zzarfVar) {
        String str;
        int i;
        List listSingletonList;
        zzet zzetVar = new zzet(zzarfVar.f28228oBRSAaY);
        List arrayList = this.f27927zyhKqkFVOX;
        while (zzetVar.m35173LdHgwGPDjtfZsNJM() > 0) {
            int iM35147zyhKq = zzetVar.m35147zyhKq();
            int iM35140lCixm = zzetVar.m35140lCixm() + zzetVar.m35147zyhKq();
            if (iM35147zyhKq == 134) {
                arrayList = new ArrayList();
                int iM35147zyhKq2 = zzetVar.m35147zyhKq() & 31;
                for (int i2 = 0; i2 < iM35147zyhKq2; i2++) {
                    String strM35172YbLdHgwGPDjtfZsN = zzetVar.m35172YbLdHgwGPDjtfZsN(3, StandardCharsets.UTF_8);
                    int iM35147zyhKq3 = zzetVar.m35147zyhKq();
                    boolean z = (iM35147zyhKq3 & 128) != 0;
                    if (z) {
                        i = iM35147zyhKq3 & 63;
                        str = "application/cea-708";
                    } else {
                        str = "application/cea-608";
                        i = 1;
                    }
                    byte bM35147zyhKq = (byte) zzetVar.m35147zyhKq();
                    zzetVar.m35152XoBRSAaYbLdHgw(1);
                    if (z) {
                        int i3 = bM35147zyhKq & 64;
                        byte[] bArr = zzdq.f36027zyhKqkFVOX;
                        listSingletonList = Collections.singletonList(i3 != 0 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    zzt zztVar = new zzt();
                    zztVar.m40864xm(str);
                    zztVar.m40837Cixm(strM35172YbLdHgwGPDjtfZsN);
                    zztVar.m40825DjtfZs(i);
                    zztVar.m40875sNJMlC(listSingletonList);
                    arrayList.add(zztVar.m40858RSAaYbLdHgwGP());
                }
            }
            zzetVar.m35156ZsNJMlCixm(iM35140lCixm);
        }
        return arrayList;
    }

    public zzapq() {
        this(0);
    }

    public zzapq(int i) {
        this.f27927zyhKqkFVOX = zzgwm.m37552EcrQTnpuWeU();
    }
}
