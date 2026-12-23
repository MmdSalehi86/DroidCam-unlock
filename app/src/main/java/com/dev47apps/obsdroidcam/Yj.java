package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes3.dex */
public final class Yj extends C1595ZsNJMl {

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static final zyhKqkFVOX f18223fZsNJMl = new zyhKqkFVOX(null);

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Class f18224lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Class f18225puWeUzyhK;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Yj$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {
        public /* synthetic */ zyhKqkFVOX(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static /* synthetic */ Jj m19414EcrQTnpuWeUzy(zyhKqkFVOX zyhkqkfvox, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = "com.android.org.conscrypt";
            }
            return zyhkqkfvox.m19415zyhKqkFVOX(str);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Jj m19415zyhKqkFVOX(String str) {
            N.m18278jtfZsNJMlC(str, "packageName");
            try {
                Class<?> cls = Class.forName(N.m18266DjtfZs(str, ".OpenSSLSocketImpl"));
                Class<?> cls2 = Class.forName(N.m18266DjtfZs(str, ".OpenSSLSocketFactoryImpl"));
                Class<?> cls3 = Class.forName(N.m18266DjtfZs(str, ".SSLParametersImpl"));
                N.m18281oBRSAaY(cls3, "paramsClass");
                return new Yj(cls, cls2, cls3);
            } catch (Exception e) {
                C0932mc.f19537zyhKqkFVOX.m20782qkFVOXoBRSAaY().m20770YbLdHgwGPDjtfZsN("unable to load android socket classes", 5, e);
                return null;
            }
        }

        public zyhKqkFVOX() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Yj(Class cls, Class cls2, Class cls3) {
        super(cls);
        N.m18278jtfZsNJMlC(cls, "sslSocketClass");
        N.m18278jtfZsNJMlC(cls2, "sslSocketFactoryClass");
        N.m18278jtfZsNJMlC(cls3, "paramClass");
        this.f18225puWeUzyhK = cls2;
        this.f18224lCixm = cls3;
    }
}
