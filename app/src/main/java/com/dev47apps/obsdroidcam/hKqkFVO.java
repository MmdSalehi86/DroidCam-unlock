package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᡎÃ㐰Äᒊï㷌ÝᲺhᶺôἄK㹗Ï㚟ÂㆻqᘅÍᘍkᶄF㳷Vᶚç㻖O㡖Õ, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public abstract class hKqkFVO {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final String m23258EcrQTnpuWeUzy(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String m23259ixm(vIEcrQTn viecrqtn) {
        Object objM17575EcrQTnpuWeUzy;
        if (viecrqtn instanceof C1975gwGPDjtfZsNJM) {
            return ((C1975gwGPDjtfZsNJM) viecrqtn).toString();
        }
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(viecrqtn + '@' + m23258EcrQTnpuWeUzy(viecrqtn));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        if (C0227Gf.m17583oBRSAaY(objM17575EcrQTnpuWeUzy) != null) {
            objM17575EcrQTnpuWeUzy = viecrqtn.getClass().getName() + '@' + m23258EcrQTnpuWeUzy(viecrqtn);
        }
        return (String) objM17575EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final String m23260zyhKqkFVOX(Object obj) {
        return obj.getClass().getSimpleName();
    }
}
