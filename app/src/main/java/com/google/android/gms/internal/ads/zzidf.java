package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzidf implements zzigc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f43360EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public int f43361RSAaYb = 0;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f43362ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzide f43363zyhKqkFVOX;

    public zzidf(zzide zzideVar) {
        zzideVar.getClass();
        this.f43363zyhKqkFVOX = zzideVar;
        zzideVar.f43357RSAaYb = this;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static final void m39409x6428a58a(int i) throws zziet {
        if ((i & 7) != 0) {
            throw new zziet("Failed to parse the message.");
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static zzidf m39410ixm(zzide zzideVar) {
        Object obj = zzideVar.f43357RSAaYb;
        return obj != null ? (zzidf) obj : new zzidf(zzideVar);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static final void m39411Cixm(int i) throws zziet {
        if ((i & 3) != 0) {
            throw new zziet("Failed to parse the message.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    public final int zzc() {
        return this.f43360EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int mo39412EcrQTnpuWeUzy() {
        int iMo39356DjtfZs = this.f43361RSAaYb;
        if (iMo39356DjtfZs != 0) {
            this.f43360EcrQTnpuWeUzy = iMo39356DjtfZs;
            this.f43361RSAaYb = 0;
        } else {
            iMo39356DjtfZs = this.f43363zyhKqkFVOX.mo39356DjtfZs();
            this.f43360EcrQTnpuWeUzy = iMo39356DjtfZs;
        }
        if (iMo39356DjtfZs == 0 || iMo39356DjtfZs == this.f43362ixm) {
            return Integer.MAX_VALUE;
        }
        return iMo39356DjtfZs >>> 3;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final zzida mo39413DjtfZs() throws zzies {
        m39419OXoBRS(2);
        return this.f43363zyhKqkFVOX.mo39388hKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void mo39414lCixm(List list) throws zzies {
        int iMo39356DjtfZs;
        if ((this.f43360EcrQTnpuWeUzy & 7) != 2) {
            throw new zzies("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(mo39413DjtfZs());
            zzide zzideVar = this.f43363zyhKqkFVOX;
            if (zzideVar.mo39377ixm()) {
                return;
            } else {
                iMo39356DjtfZs = zzideVar.mo39356DjtfZs();
            }
        } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
        this.f43361RSAaYb = iMo39356DjtfZs;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float mo39415RSAaYb() throws zzies {
        m39419OXoBRS(5);
        return this.f43363zyhKqkFVOX.mo39360EcrQTnpuWeU();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int mo39416fZsNJMl() throws zzies {
        m39419OXoBRS(5);
        return this.f43363zyhKqkFVOX.mo39367lCixm();
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m39417xb13f1487(Object obj, zzigh zzighVar, zzido zzidoVar) throws zziet {
        zzide zzideVar = this.f43363zyhKqkFVOX;
        int iMo39378EcrQTnpuWeUz = zzideVar.mo39378EcrQTnpuWeUz();
        zzideVar.m39408qkFVOXoBRSAaY();
        int iMo39380zyhKqkFVOX = zzideVar.mo39380zyhKqkFVOX(iMo39378EcrQTnpuWeUz);
        zzideVar.f43359zyhKqkFVOX++;
        zzighVar.mo39730YbLdHgwGPDjtfZsN(obj, this, zzidoVar);
        zzideVar.mo39374qkFVOXoB(0);
        zzideVar.f43359zyhKqkFVOX--;
        zzideVar.mo39355EcrQTnpuWeUzy(iMo39380zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo39418EcrQTnpuWeU(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzidv) {
            zzidv zzidvVar = (zzidv) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i == 2) {
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz = zzideVar.mo39378EcrQTnpuWeUz();
                m39411Cixm(iMo39378EcrQTnpuWeUz);
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz;
                do {
                    zzidvVar.m39573qkFVOXoBRSAaY(zzideVar.mo39360EcrQTnpuWeU());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                return;
            }
            if (i != 5) {
                throw new zzies("Protocol message tag had invalid wire type.");
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zzidvVar.m39573qkFVOXoBRSAaY(zzideVar2.mo39360EcrQTnpuWeU());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 == 2) {
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz2 = zzideVar3.mo39378EcrQTnpuWeUz();
                m39411Cixm(iMo39378EcrQTnpuWeUz2);
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz2;
                do {
                    list.add(Float.valueOf(zzideVar3.mo39360EcrQTnpuWeU()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                return;
            }
            if (i2 != 5) {
                throw new zzies("Protocol message tag had invalid wire type.");
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Float.valueOf(zzideVar4.mo39360EcrQTnpuWeU()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m39419OXoBRS(int i) throws zzies {
        if ((this.f43360EcrQTnpuWeUzy & 7) != i) {
            throw new zzies("Protocol message tag had invalid wire type.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final boolean mo39420lCixm() throws zzies {
        m39419OXoBRS(0);
        return this.f43363zyhKqkFVOX.mo39384xm();
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final Object m39421zyhKq(zzihg zzihgVar, Class cls, zzido zzidoVar) throws zzies {
        zzihg zzihgVar2 = zzihg.f43597VOXoBRSAa;
        switch (zzihgVar.ordinal()) {
            case 0:
                return Double.valueOf(mo39439ixm());
            case 1:
                return Float.valueOf(mo39415RSAaYb());
            case 2:
                return Long.valueOf(mo39448jtfZsNJMlC());
            case 3:
                return Long.valueOf(mo39453oBRSAaY());
            case 4:
                return Integer.valueOf(mo39444YbLdHgwGPDjtfZsN());
            case 5:
                return Long.valueOf(mo39442puWeUzyhK());
            case 6:
                return Integer.valueOf(mo39416fZsNJMl());
            case 7:
                return Boolean.valueOf(mo39420lCixm());
            case 8:
                return mo39446zyhKq();
            case 9:
            default:
                throw new IllegalArgumentException("unsupported field type.");
            case 10:
                m39419OXoBRS(2);
                return m39454VOXoBRSAaYb(zzifz.m39740zyhKqkFVOX().m39741EcrQTnpuWeUzy(cls), zzidoVar);
            case 11:
                return mo39413DjtfZs();
            case 12:
                return Integer.valueOf(mo39427lCixm());
            case 13:
                return Integer.valueOf(mo39434RSAaYbLdHgwGP());
            case 14:
                return Integer.valueOf(mo39452zyhKqkFVOX());
            case 15:
                return Long.valueOf(mo39431DjtfZsNJMl());
            case 16:
                return Integer.valueOf(mo39423VOXoBRSAa());
            case 17:
                return Long.valueOf(mo39426zyhKqkFVO());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void mo39422EcrQTnpuWeU(List list, zzigh zzighVar, zzido zzidoVar) throws zzies {
        int iMo39356DjtfZs;
        int i = this.f43360EcrQTnpuWeUzy;
        if ((i & 7) != 2) {
            throw new zzies("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(m39454VOXoBRSAaYb(zzighVar, zzidoVar));
            zzide zzideVar = this.f43363zyhKqkFVOX;
            if (zzideVar.mo39377ixm() || this.f43361RSAaYb != 0) {
                return;
            } else {
                iMo39356DjtfZs = zzideVar.mo39356DjtfZs();
            }
        } while (iMo39356DjtfZs == i);
        this.f43361RSAaYb = iMo39356DjtfZs;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final int mo39423VOXoBRSAa() throws zzies {
        m39419OXoBRS(0);
        return this.f43363zyhKqkFVOX.mo39387jtfZsNJMlC();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void mo39424RSAaY(Map map, zzifh zzifhVar, zzido zzidoVar) throws zzies {
        m39419OXoBRS(2);
        zzide zzideVar = this.f43363zyhKqkFVOX;
        int iMo39380zyhKqkFVOX = zzideVar.mo39380zyhKqkFVOX(zzideVar.mo39378EcrQTnpuWeUz());
        Object obj = zzifhVar.f43508RSAaYb;
        Object objM39421zyhKq = zzifhVar.f43507EcrQTnpuWeUzy;
        Object objM39421zyhKq2 = obj;
        while (true) {
            try {
                int iMo39412EcrQTnpuWeUzy = mo39412EcrQTnpuWeUzy();
                if (iMo39412EcrQTnpuWeUzy == Integer.MAX_VALUE || zzideVar.mo39377ixm()) {
                    break;
                }
                if (iMo39412EcrQTnpuWeUzy == 1) {
                    objM39421zyhKq = m39421zyhKq(zzifhVar.f43510zyhKqkFVOX, null, null);
                } else if (iMo39412EcrQTnpuWeUzy != 2) {
                    try {
                        if (!m39456Cixm()) {
                            throw new zziet("Unable to parse map entry.");
                        }
                    } catch (zzies e) {
                        if (!m39456Cixm()) {
                            throw new zziet("Unable to parse map entry.", e);
                        }
                    }
                } else {
                    objM39421zyhKq2 = m39421zyhKq(zzifhVar.f43509ixm, obj.getClass(), zzidoVar);
                }
            } catch (Throwable th) {
                this.f43363zyhKqkFVOX.mo39355EcrQTnpuWeUzy(iMo39380zyhKqkFVOX);
                throw th;
            }
        }
        map.put(objM39421zyhKq, objM39421zyhKq2);
        this.f43363zyhKqkFVOX.mo39355EcrQTnpuWeUzy(iMo39380zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void mo39425XoBRSAaYbLdHgw(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzief) {
            zzief zziefVar = (zzief) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + zzideVar.mo39378EcrQTnpuWeUz();
                do {
                    zziefVar.mo39640LdHgwGPDjtfZ(zzideVar.mo39363VOXoBRSAa());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zziefVar.mo39640LdHgwGPDjtfZ(zzideVar2.mo39363VOXoBRSAa());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + zzideVar3.mo39378EcrQTnpuWeUz();
                do {
                    list.add(Integer.valueOf(zzideVar3.mo39363VOXoBRSAa()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Integer.valueOf(zzideVar4.mo39363VOXoBRSAa()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final long mo39426zyhKqkFVO() throws zzies {
        m39419OXoBRS(0);
        return this.f43363zyhKqkFVOX.mo39366zyhKqkFVO();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int mo39427lCixm() throws zzies {
        m39419OXoBRS(0);
        return this.f43363zyhKqkFVOX.mo39378EcrQTnpuWeUz();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final void mo39428eUzyhK(Object obj, zzigh zzighVar, zzido zzidoVar) throws zzies {
        m39419OXoBRS(3);
        m39436sNJMlCixm(obj, zzighVar, zzidoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void mo39429ZsNJMlCixm(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzief) {
            zzief zziefVar = (zzief) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i == 2) {
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz = zzideVar.mo39378EcrQTnpuWeUz();
                m39411Cixm(iMo39378EcrQTnpuWeUz);
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz;
                do {
                    zziefVar.mo39640LdHgwGPDjtfZ(zzideVar.mo39364RSAaY());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                return;
            }
            if (i != 5) {
                throw new zzies("Protocol message tag had invalid wire type.");
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zziefVar.mo39640LdHgwGPDjtfZ(zzideVar2.mo39364RSAaY());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 == 2) {
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz2 = zzideVar3.mo39378EcrQTnpuWeUz();
                m39411Cixm(iMo39378EcrQTnpuWeUz2);
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz2;
                do {
                    list.add(Integer.valueOf(zzideVar3.mo39364RSAaY()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                return;
            }
            if (i2 != 5) {
                throw new zzies("Protocol message tag had invalid wire type.");
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Integer.valueOf(zzideVar4.mo39364RSAaY()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void mo39430sNJMlCixm(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzief) {
            zzief zziefVar = (zzief) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i == 2) {
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz = zzideVar.mo39378EcrQTnpuWeUz();
                m39411Cixm(iMo39378EcrQTnpuWeUz);
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz;
                do {
                    zziefVar.mo39640LdHgwGPDjtfZ(zzideVar.mo39367lCixm());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                return;
            }
            if (i != 5) {
                throw new zzies("Protocol message tag had invalid wire type.");
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zziefVar.mo39640LdHgwGPDjtfZ(zzideVar2.mo39367lCixm());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 == 2) {
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz2 = zzideVar3.mo39378EcrQTnpuWeUz();
                m39411Cixm(iMo39378EcrQTnpuWeUz2);
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz2;
                do {
                    list.add(Integer.valueOf(zzideVar3.mo39367lCixm()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                return;
            }
            if (i2 != 5) {
                throw new zzies("Protocol message tag had invalid wire type.");
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Integer.valueOf(zzideVar4.mo39367lCixm()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final long mo39431DjtfZsNJMl() throws zzies {
        m39419OXoBRS(1);
        return this.f43363zyhKqkFVOX.mo39381LdHgwGPDjtfZsNJM();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void mo39432OXoBRSAa(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzief) {
            zzief zziefVar = (zzief) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + zzideVar.mo39378EcrQTnpuWeUz();
                do {
                    zziefVar.mo39640LdHgwGPDjtfZ(zzideVar.mo39371DjtfZsNJMl());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zziefVar.mo39640LdHgwGPDjtfZ(zzideVar2.mo39371DjtfZsNJMl());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + zzideVar3.mo39378EcrQTnpuWeUz();
                do {
                    list.add(Integer.valueOf(zzideVar3.mo39371DjtfZsNJMl()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Integer.valueOf(zzideVar4.mo39371DjtfZsNJMl()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m39433YbLdHgwGPDjtfZsN(int i) throws zziet {
        if (this.f43363zyhKqkFVOX.mo39358RSAaYb() != i) {
            throw new zziet("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final int mo39434RSAaYbLdHgwGP() throws zzies {
        m39419OXoBRS(0);
        return this.f43363zyhKqkFVOX.mo39363VOXoBRSAa();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final String mo39435qkFVOXoB() throws zzies {
        m39419OXoBRS(2);
        return this.f43363zyhKqkFVOX.mo39370sNJMlCixm();
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m39436sNJMlCixm(Object obj, zzigh zzighVar, zzido zzidoVar) {
        int i = this.f43362ixm;
        this.f43362ixm = ((this.f43360EcrQTnpuWeUzy >>> 3) << 3) | 4;
        try {
            zzighVar.mo39730YbLdHgwGPDjtfZsN(obj, this, zzidoVar);
            if (this.f43360EcrQTnpuWeUzy != this.f43362ixm) {
                throw new zziet("Failed to parse the message.");
            }
            this.f43362ixm = i;
        } catch (Throwable th) {
            this.f43362ixm = i;
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void mo39437Cixm(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzifd) {
            zzifd zzifdVar = (zzifd) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 1) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz = zzideVar.mo39378EcrQTnpuWeUz();
                m39409x6428a58a(iMo39378EcrQTnpuWeUz);
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz;
                do {
                    zzifdVar.mo39647puWeUzyhK(zzideVar.mo39376ixm());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zzifdVar.mo39647puWeUzyhK(zzideVar2.mo39376ixm());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz2 = zzideVar3.mo39378EcrQTnpuWeUz();
                m39409x6428a58a(iMo39378EcrQTnpuWeUz2);
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz2;
                do {
                    list.add(Long.valueOf(zzideVar3.mo39376ixm()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Long.valueOf(zzideVar4.mo39376ixm()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void mo39438ixm(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzifd) {
            zzifd zzifdVar = (zzifd) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 1) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz = zzideVar.mo39378EcrQTnpuWeUz();
                m39409x6428a58a(iMo39378EcrQTnpuWeUz);
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz;
                do {
                    zzifdVar.mo39647puWeUzyhK(zzideVar.mo39381LdHgwGPDjtfZsNJM());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zzifdVar.mo39647puWeUzyhK(zzideVar2.mo39381LdHgwGPDjtfZsNJM());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz2 = zzideVar3.mo39378EcrQTnpuWeUz();
                m39409x6428a58a(iMo39378EcrQTnpuWeUz2);
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz2;
                do {
                    list.add(Long.valueOf(zzideVar3.mo39381LdHgwGPDjtfZsNJM()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Long.valueOf(zzideVar4.mo39381LdHgwGPDjtfZsNJM()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final double mo39439ixm() throws zzies {
        m39419OXoBRS(1);
        return this.f43363zyhKqkFVOX.mo39373RSAaYbLdHgwGP();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void mo39440EcrQTnpuWeUz(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzifd) {
            zzifd zzifdVar = (zzifd) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + zzideVar.mo39378EcrQTnpuWeUz();
                do {
                    zzifdVar.mo39647puWeUzyhK(zzideVar.mo39386zyhKqkFVOX());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zzifdVar.mo39647puWeUzyhK(zzideVar2.mo39386zyhKqkFVOX());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + zzideVar3.mo39378EcrQTnpuWeUz();
                do {
                    list.add(Long.valueOf(zzideVar3.mo39386zyhKqkFVOX()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Long.valueOf(zzideVar4.mo39386zyhKqkFVOX()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m39441YbLdHgw(List list, boolean z) throws zzies {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if ((this.f43360EcrQTnpuWeUzy & 7) != 2) {
            throw new zzies("Protocol message tag had invalid wire type.");
        }
        if ((list instanceof zzifa) && !z) {
            zzifa zzifaVar = (zzifa) list;
            do {
                mo39413DjtfZs();
                zzifaVar.m39660EcrQTnpuWeUzy();
                zzide zzideVar = this.f43363zyhKqkFVOX;
                if (zzideVar.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            do {
                list.add(z ? mo39446zyhKq() : mo39435qkFVOXoB());
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final long mo39442puWeUzyhK() throws zzies {
        m39419OXoBRS(1);
        return this.f43363zyhKqkFVOX.mo39376ixm();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo39443zyhKqkFVOX(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzief) {
            zzief zziefVar = (zzief) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + zzideVar.mo39378EcrQTnpuWeUz();
                do {
                    zziefVar.mo39640LdHgwGPDjtfZ(zzideVar.mo39387jtfZsNJMlC());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zziefVar.mo39640LdHgwGPDjtfZ(zzideVar2.mo39387jtfZsNJMlC());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + zzideVar3.mo39378EcrQTnpuWeUz();
                do {
                    list.add(Integer.valueOf(zzideVar3.mo39387jtfZsNJMlC()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Integer.valueOf(zzideVar4.mo39387jtfZsNJMlC()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int mo39444YbLdHgwGPDjtfZsN() throws zzies {
        m39419OXoBRS(0);
        return this.f43363zyhKqkFVOX.mo39371DjtfZsNJMl();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void mo39445LdHgwGPDjtfZsNJM(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzief) {
            zzief zziefVar = (zzief) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + zzideVar.mo39378EcrQTnpuWeUz();
                do {
                    zziefVar.mo39640LdHgwGPDjtfZ(zzideVar.mo39378EcrQTnpuWeUz());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zziefVar.mo39640LdHgwGPDjtfZ(zzideVar2.mo39378EcrQTnpuWeUz());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + zzideVar3.mo39378EcrQTnpuWeUz();
                do {
                    list.add(Integer.valueOf(zzideVar3.mo39378EcrQTnpuWeUz()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Integer.valueOf(zzideVar4.mo39378EcrQTnpuWeUz()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final String mo39446zyhKq() throws zzies {
        m39419OXoBRS(2);
        return this.f43363zyhKqkFVOX.mo39383AaYbLdHgwGPDjtfZ();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void mo39447AaYbLdHgwGPDjtfZ(List list, zzigh zzighVar, zzido zzidoVar) throws zzies {
        int iMo39356DjtfZs;
        int i = this.f43360EcrQTnpuWeUzy;
        if ((i & 7) != 3) {
            throw new zzies("Protocol message tag had invalid wire type.");
        }
        do {
            Object objMo39729zyhKqkFVOX = zzighVar.mo39729zyhKqkFVOX();
            m39436sNJMlCixm(objMo39729zyhKqkFVOX, zzighVar, zzidoVar);
            zzighVar.mo39735oBRSAaY(objMo39729zyhKqkFVOX);
            list.add(objMo39729zyhKqkFVOX);
            zzide zzideVar = this.f43363zyhKqkFVOX;
            if (zzideVar.mo39377ixm() || this.f43361RSAaYb != 0) {
                return;
            } else {
                iMo39356DjtfZs = zzideVar.mo39356DjtfZs();
            }
        } while (iMo39356DjtfZs == i);
        this.f43361RSAaYb = iMo39356DjtfZs;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long mo39448jtfZsNJMlC() throws zzies {
        m39419OXoBRS(0);
        return this.f43363zyhKqkFVOX.mo39385OXoBRSAaYbL();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void mo39449xm(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzidl) {
            zzidl zzidlVar = (zzidl) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 1) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz = zzideVar.mo39378EcrQTnpuWeUz();
                m39409x6428a58a(iMo39378EcrQTnpuWeUz);
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz;
                do {
                    zzidlVar.m39541qkFVOXoBRSAaY(zzideVar.mo39373RSAaYbLdHgwGP());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zzidlVar.m39541qkFVOXoBRSAaY(zzideVar2.mo39373RSAaYbLdHgwGP());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39378EcrQTnpuWeUz2 = zzideVar3.mo39378EcrQTnpuWeUz();
                m39409x6428a58a(iMo39378EcrQTnpuWeUz2);
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + iMo39378EcrQTnpuWeUz2;
                do {
                    list.add(Double.valueOf(zzideVar3.mo39373RSAaYbLdHgwGP()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Double.valueOf(zzideVar4.mo39373RSAaYbLdHgwGP()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void mo39450qkFVOXoBRSAaY(Object obj, zzigh zzighVar, zzido zzidoVar) throws zziet {
        m39419OXoBRS(2);
        m39417xb13f1487(obj, zzighVar, zzidoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void mo39451OXoBRSAaYbL(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzicq) {
            zzicq zzicqVar = (zzicq) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + zzideVar.mo39378EcrQTnpuWeUz();
                do {
                    zzicqVar.m39318qkFVOXoBRSAaY(zzideVar.mo39384xm());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zzicqVar.m39318qkFVOXoBRSAaY(zzideVar2.mo39384xm());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + zzideVar3.mo39378EcrQTnpuWeUz();
                do {
                    list.add(Boolean.valueOf(zzideVar3.mo39384xm()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Boolean.valueOf(zzideVar4.mo39384xm()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final int mo39452zyhKqkFVOX() throws zzies {
        m39419OXoBRS(5);
        return this.f43363zyhKqkFVOX.mo39364RSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long mo39453oBRSAaY() throws zzies {
        m39419OXoBRS(0);
        return this.f43363zyhKqkFVOX.mo39386zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final Object m39454VOXoBRSAaYb(zzigh zzighVar, zzido zzidoVar) throws zziet {
        Object objMo39729zyhKqkFVOX = zzighVar.mo39729zyhKqkFVOX();
        m39417xb13f1487(objMo39729zyhKqkFVOX, zzighVar, zzidoVar);
        zzighVar.mo39735oBRSAaY(objMo39729zyhKqkFVOX);
        return objMo39729zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void mo39455jtfZsNJMlC(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzifd) {
            zzifd zzifdVar = (zzifd) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + zzideVar.mo39378EcrQTnpuWeUz();
                do {
                    zzifdVar.mo39647puWeUzyhK(zzideVar.mo39385OXoBRSAaYbL());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zzifdVar.mo39647puWeUzyhK(zzideVar2.mo39385OXoBRSAaYbL());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + zzideVar3.mo39378EcrQTnpuWeUz();
                do {
                    list.add(Long.valueOf(zzideVar3.mo39385OXoBRSAaYbL()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Long.valueOf(zzideVar4.mo39385OXoBRSAaYbL()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final boolean m39456Cixm() {
        int i;
        zzide zzideVar = this.f43363zyhKqkFVOX;
        if (zzideVar.mo39377ixm() || (i = this.f43360EcrQTnpuWeUzy) == this.f43362ixm) {
            return false;
        }
        return zzideVar.mo39382zyhKq(i);
    }

    @Override // com.google.android.gms.internal.ads.zzigc
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void mo39457hKqkFVOX(List list) throws zziet {
        int iMo39356DjtfZs;
        int iMo39356DjtfZs2;
        if (list instanceof zzifd) {
            zzifd zzifdVar = (zzifd) list;
            int i = this.f43360EcrQTnpuWeUzy & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb = zzideVar.mo39358RSAaYb() + zzideVar.mo39378EcrQTnpuWeUz();
                do {
                    zzifdVar.mo39647puWeUzyhK(zzideVar.mo39366zyhKqkFVO());
                } while (zzideVar.mo39358RSAaYb() < iMo39358RSAaYb);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb);
                return;
            }
            do {
                zzide zzideVar2 = this.f43363zyhKqkFVOX;
                zzifdVar.mo39647puWeUzyhK(zzideVar2.mo39366zyhKqkFVO());
                if (zzideVar2.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs2 = zzideVar2.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs2 == this.f43360EcrQTnpuWeUzy);
        } else {
            int i2 = this.f43360EcrQTnpuWeUzy & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzies("Protocol message tag had invalid wire type.");
                }
                zzide zzideVar3 = this.f43363zyhKqkFVOX;
                int iMo39358RSAaYb2 = zzideVar3.mo39358RSAaYb() + zzideVar3.mo39378EcrQTnpuWeUz();
                do {
                    list.add(Long.valueOf(zzideVar3.mo39366zyhKqkFVO()));
                } while (zzideVar3.mo39358RSAaYb() < iMo39358RSAaYb2);
                m39433YbLdHgwGPDjtfZsN(iMo39358RSAaYb2);
                return;
            }
            do {
                zzide zzideVar4 = this.f43363zyhKqkFVOX;
                list.add(Long.valueOf(zzideVar4.mo39366zyhKqkFVO()));
                if (zzideVar4.mo39377ixm()) {
                    return;
                } else {
                    iMo39356DjtfZs = zzideVar4.mo39356DjtfZs();
                }
            } while (iMo39356DjtfZs == this.f43360EcrQTnpuWeUzy);
            iMo39356DjtfZs2 = iMo39356DjtfZs;
        }
        this.f43361RSAaYb = iMo39356DjtfZs2;
    }
}
