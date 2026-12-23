package com.google.android.gms.internal.ads;

import android.net.Uri;
import java.io.InterruptedIOException;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzyh implements zzabz, zzwz {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Uri f45129EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public zzahk f45130DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzyd f45131RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f45132fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f45133lCixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public boolean f45134qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzim f45135ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public volatile boolean f45136puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f45137zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public zzht f45138YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final /* synthetic */ zzyq f45139zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final zzds f45140jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final zzagy f45141qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzagb f45142oBRSAaY;

    public zzyh(zzyq zzyqVar, Uri uri, zzhp zzhpVar, zzyd zzydVar, zzagb zzagbVar, zzds zzdsVar) {
        Objects.requireNonNull(zzyqVar);
        this.f45139zyhKq = zzyqVar;
        this.f45129EcrQTnpuWeUzy = uri;
        this.f45135ixm = new zzim(zzhpVar);
        this.f45131RSAaYb = zzydVar;
        this.f45142oBRSAaY = zzagbVar;
        this.f45140jtfZsNJMlC = zzdsVar;
        this.f45141qkFVOXoBRSAaY = new zzagy();
        this.f45133lCixm = true;
        this.f45137zyhKqkFVOX = zzxb.m41231zyhKqkFVOX();
        this.f45138YbLdHgwGPDjtfZsN = m41272puWeUzyhK(0L, null);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0203 */
    /* JADX WARN: Code duplicated, block: B:108:0x022e  */
    /* JADX WARN: Code duplicated, block: B:110:0x0238  */
    @Override // com.google.android.gms.internal.ads.zzabz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void zzc() throws Throwable {
        int i;
        long j;
        int i2;
        zzyd zzydVar;
        int i3;
        int i4;
        boolean z;
        String str;
        String str2;
        String str3;
        boolean zEquals;
        int i5;
        zzj zzjVar;
        int iMo41196zyhKqkFVOX;
        int i6;
        int i7 = 0;
        String str4 = null;
        for (int i8 = 0; i8 == 0 && !this.f45136puWeUzyhK; i8 = iMo41196zyhKqkFVOX) {
            try {
                long j2 = this.f45141qkFVOXoBRSAaY.f26781zyhKqkFVOX;
                zzht zzhtVarM41272puWeUzyhK = m41272puWeUzyhK(j2, str4);
                this.f45138YbLdHgwGPDjtfZsN = zzhtVarM41272puWeUzyhK;
                zzim zzimVar = this.f45135ixm;
                long jMo32548zyhKqkFVOX = zzimVar.mo32548zyhKqkFVOX(zzhtVarM41272puWeUzyhK);
                if (this.f45136puWeUzyhK) {
                    zzyd zzydVar2 = this.f45131RSAaYb;
                    if (zzydVar2.mo41198qkFVOXoBRSAaY() != -1) {
                        this.f45141qkFVOXoBRSAaY.f26781zyhKqkFVOX = zzydVar2.mo41198qkFVOXoBRSAaY();
                    }
                    zzhr.m38486zyhKqkFVOX(this.f45135ixm);
                    return;
                }
                List list = (List) zzimVar.mo32547puWeUzyhK().get("ETag");
                str4 = (list == null || list.isEmpty()) ? null : (String) list.get(i7);
                if (jMo32548zyhKqkFVOX != -1) {
                    jMo32548zyhKqkFVOX += j2;
                    this.f45139zyhKq.m41310hKqkFVOX();
                }
                long j3 = jMo32548zyhKqkFVOX;
                zzyq zzyqVar = this.f45139zyhKq;
                Map mapMo32547puWeUzyhK = zzimVar.mo32547puWeUzyhK();
                List list2 = (List) mapMo32547puWeUzyhK.get("icy-br");
                j = -1;
                if (list2 != null) {
                    try {
                        String str5 = (String) list2.get(i7);
                        try {
                            i3 = Integer.parseInt(str5) * 1000;
                            if (i3 > 0) {
                                i4 = i3;
                                z = true;
                            } else {
                                try {
                                    StringBuilder sb = new StringBuilder(String.valueOf(str5).length() + 17);
                                    sb.append("Invalid bitrate: ");
                                    sb.append(str5);
                                    zzeg.m34738ixm("IcyHeaders", sb.toString());
                                    z = false;
                                    i4 = -1;
                                } catch (NumberFormatException unused) {
                                    zzeg.m34738ixm("IcyHeaders", "Invalid bitrate header: ".concat(String.valueOf(str5)));
                                    i4 = i3;
                                    z = false;
                                }
                            }
                        } catch (NumberFormatException unused2) {
                            i3 = -1;
                        }
                    } catch (Throwable th) {
                        th = th;
                        i = 0;
                        i2 = i;
                        if (i2 != 1) {
                            zzydVar = this.f45131RSAaYb;
                            if (zzydVar.mo41198qkFVOXoBRSAaY() != j) {
                                this.f45141qkFVOXoBRSAaY.f26781zyhKqkFVOX = zzydVar.mo41198qkFVOXoBRSAaY();
                            }
                        }
                        zzhr.m38486zyhKqkFVOX(this.f45135ixm);
                        throw th;
                    }
                } else {
                    z = false;
                    i4 = -1;
                }
                List list3 = (List) mapMo32547puWeUzyhK.get("icy-genre");
                if (list3 != null) {
                    str = (String) list3.get(0);
                    z = true;
                } else {
                    str = null;
                }
                List list4 = (List) mapMo32547puWeUzyhK.get("icy-name");
                if (list4 != null) {
                    str2 = (String) list4.get(0);
                    z = true;
                } else {
                    str2 = null;
                }
                List list5 = (List) mapMo32547puWeUzyhK.get("icy-url");
                if (list5 != null) {
                    str3 = (String) list5.get(0);
                    z = true;
                } else {
                    str3 = null;
                }
                List list6 = (List) mapMo32547puWeUzyhK.get("icy-pub");
                if (list6 != null) {
                    zEquals = ((String) list6.get(0)).equals("1");
                    z = true;
                } else {
                    zEquals = false;
                }
                List list7 = (List) mapMo32547puWeUzyhK.get("icy-metaint");
                if (list7 != null) {
                    String str6 = (String) list7.get(0);
                    try {
                        i6 = Integer.parseInt(str6);
                        if (i6 > 0) {
                            i5 = i6;
                            z = true;
                        } else {
                            try {
                                StringBuilder sb2 = new StringBuilder(String.valueOf(str6).length() + 27);
                                sb2.append("Invalid metadata interval: ");
                                sb2.append(str6);
                                zzeg.m34738ixm("IcyHeaders", sb2.toString());
                                i5 = -1;
                            } catch (NumberFormatException unused3) {
                                zzeg.m34738ixm("IcyHeaders", "Invalid metadata interval: ".concat(String.valueOf(str6)));
                                i5 = i6;
                            }
                        }
                    } catch (NumberFormatException unused4) {
                        i6 = -1;
                    }
                } else {
                    i5 = -1;
                }
                zzyqVar.m41286EcrQTnpuWeU(z ? new zzajd(i4, str, str2, str3, zEquals, i5) : null);
                zzim zzimVar2 = this.f45135ixm;
                zzyq zzyqVar2 = this.f45139zyhKq;
                if (zzyqVar2.m41292ZsNJMlCixm() == null || zzyqVar2.m41292ZsNJMlCixm().f27000jtfZsNJMlC == -1) {
                    zzjVar = zzimVar2;
                } else {
                    zzxa zzxaVar = new zzxa(zzimVar2, zzyqVar2.m41292ZsNJMlCixm().f27000jtfZsNJMlC, this);
                    zzahk zzahkVarM41281vIEcrQTnpuWeU = zzyqVar2.m41281vIEcrQTnpuWeU();
                    this.f45130DjtfZs = zzahkVarM41281vIEcrQTnpuWeU;
                    zzahkVarM41281vIEcrQTnpuWeU.mo29390puWeUzyhK(zzyq.f45156x30d4d93a);
                    zzjVar = zzxaVar;
                }
                zzyd zzydVar3 = this.f45131RSAaYb;
                zzydVar3.mo41195ixm(zzjVar, this.f45129EcrQTnpuWeUzy, zzimVar2.mo32547puWeUzyhK(), j2, j3, this.f45142oBRSAaY);
                if (zzyqVar2.m41292ZsNJMlCixm() != null) {
                    zzydVar3.zzc();
                }
                if (this.f45133lCixm) {
                    zzydVar3.mo41197jtfZsNJMlC(j2, this.f45132fZsNJMl);
                    i = 0;
                    try {
                        this.f45133lCixm = false;
                    } catch (Throwable th2) {
                        th = th2;
                        i2 = i;
                        if (i2 != 1) {
                            zzydVar = this.f45131RSAaYb;
                            if (zzydVar.mo41198qkFVOXoBRSAaY() != j) {
                                this.f45141qkFVOXoBRSAaY.f26781zyhKqkFVOX = zzydVar.mo41198qkFVOXoBRSAaY();
                            }
                        }
                        zzhr.m38486zyhKqkFVOX(this.f45135ixm);
                        throw th;
                    }
                } else {
                    i = 0;
                }
                iMo41196zyhKqkFVOX = i;
                while (iMo41196zyhKqkFVOX == 0) {
                    if (this.f45136puWeUzyhK) {
                        iMo41196zyhKqkFVOX = i;
                        break;
                    }
                    try {
                        zzds zzdsVar = this.f45140jtfZsNJMlC;
                        zzdsVar.m34173ixm();
                        iMo41196zyhKqkFVOX = zzydVar3.mo41196zyhKqkFVOX(this.f45141qkFVOXoBRSAaY);
                        long jMo41198qkFVOXoBRSAaY = zzydVar3.mo41198qkFVOXoBRSAaY();
                        if (jMo41198qkFVOXoBRSAaY > zzyqVar2.m41307jtfZsNJMlC() + j2) {
                            zzdsVar.m34171EcrQTnpuWeUzy();
                            zzyqVar2.m41282lCixm().post(zzyqVar2.m41289zyhKqkFVO());
                            j2 = jMo41198qkFVOXoBRSAaY;
                        }
                    } catch (InterruptedException unused5) {
                        throw new InterruptedIOException();
                    }
                }
                if (iMo41196zyhKqkFVOX == 1) {
                    iMo41196zyhKqkFVOX = i;
                } else if (zzydVar3.mo41198qkFVOXoBRSAaY() != -1) {
                    this.f45141qkFVOXoBRSAaY.f26781zyhKqkFVOX = zzydVar3.mo41198qkFVOXoBRSAaY();
                }
                zzhr.m38486zyhKqkFVOX(zzimVar2);
                i7 = i;
            } catch (Throwable th3) {
                th = th3;
                i = i7;
                j = -1;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzabz
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo29010EcrQTnpuWeUzy() {
        this.f45136puWeUzyhK = true;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ long m41270RSAaYb() {
        return this.f45137zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ void m41271ixm(long j, long j2) {
        this.f45141qkFVOXoBRSAaY.f26781zyhKqkFVOX = j;
        this.f45132fZsNJMl = j2;
        this.f45133lCixm = true;
        this.f45134qkFVOXoB = false;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzht m41272puWeUzyhK(long j, String str) {
        Map mapM37568RSAaYb = zzyq.f45157jtfZsNJMl;
        if (str != null && !str.startsWith("W/")) {
            zzgwo zzgwoVar = new zzgwo();
            zzgwoVar.m37567EcrQTnpuWeUzy(mapM37568RSAaYb.entrySet());
            zzgwoVar.m37570zyhKqkFVOX("If-Range", str);
            mapM37568RSAaYb = zzgwoVar.m37568RSAaYb();
        }
        zzhs zzhsVar = new zzhs();
        zzhsVar.m38600zyhKqkFVOX(this.f45129EcrQTnpuWeUzy);
        zzhsVar.m38599ixm(j);
        zzhsVar.m38598RSAaYb(6);
        zzhsVar.m38597EcrQTnpuWeUzy(mapM37568RSAaYb);
        return zzhsVar.m38601oBRSAaY();
    }

    @Override // com.google.android.gms.internal.ads.zzwz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo41230zyhKqkFVOX(zzet zzetVar) {
        long jMax = !this.f45134qkFVOXoB ? this.f45132fZsNJMl : Math.max(this.f45139zyhKq.m41299EcrQTnpuWeUz(true), this.f45132fZsNJMl);
        int iM35173LdHgwGPDjtfZsNJM = zzetVar.m35173LdHgwGPDjtfZsNJM();
        zzahk zzahkVar = this.f45130DjtfZs;
        zzahkVar.getClass();
        zzahkVar.mo29389ixm(zzetVar, iM35173LdHgwGPDjtfZsNJM);
        zzahkVar.mo29393oBRSAaY(jMax, 1, iM35173LdHgwGPDjtfZsNJM, 0, null);
        this.f45134qkFVOXoB = true;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ long m41273jtfZsNJMlC() {
        return this.f45132fZsNJMl;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final /* synthetic */ zzht m41274qkFVOXoBRSAaY() {
        return this.f45138YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ zzim m41275oBRSAaY() {
        return this.f45135ixm;
    }
}
