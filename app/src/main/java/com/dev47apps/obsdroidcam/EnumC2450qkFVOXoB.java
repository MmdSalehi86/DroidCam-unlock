package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㴓ÏᑓÂὡqⵒÍᖠkᮔFᤋV㦾çⴅO㢯Õ㳬ØₗXᎳÞ㓼ö㷤Òᙑä㿄o㸘B, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC2450qkFVOXoB {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;


    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final /* synthetic */ RSAaYbLdHgwGPDjtf f23366jtfZsNJMlC = AbstractC2589ZsNJMlC.m26084zyhKqkFVOX(m25782RSAaYb());

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㴓ÏᑓÂὡqⵒÍᖠkᮔFᤋV㦾çⴅO㢯Õ㳬ØₗXᎳÞ㓼ö㷤Òᙑä㿄o㸘B$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public /* synthetic */ class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f23368zyhKqkFVOX;

        static {
            int[] iArr = new int[EnumC2450qkFVOXoB.values().length];
            try {
                iArr[EnumC2450qkFVOXoB.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2450qkFVOXoB.ATOMIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2450qkFVOXoB.UNDISPATCHED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2450qkFVOXoB.LAZY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f23368zyhKqkFVOX = iArr;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final boolean m25783puWeUzyhK() {
        return this == LAZY;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m25784oBRSAaY(InterfaceC1999vIEcrQ interfaceC1999vIEcrQ, Object obj, vIEcrQTn viecrqtn) {
        int i = zyhKqkFVOX.f23368zyhKqkFVOX[ordinal()];
        if (i == 1) {
            AbstractC1699GPDjtfZsNJMlC.m23046ixm(interfaceC1999vIEcrQ, obj, viecrqtn);
            return;
        }
        if (i == 2) {
            hKqkFVOXoB.m22122zyhKqkFVOX(interfaceC1999vIEcrQ, obj, viecrqtn);
        } else if (i == 3) {
            Bo.m17145zyhKqkFVOX(interfaceC1999vIEcrQ, obj, viecrqtn);
        } else if (i != 4) {
            throw new C0572ea();
        }
    }
}
