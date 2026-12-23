package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.ByteArrayInputStream;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbcg extends zzbdf {

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final zzbdg f29082YbLdHgwGPDjtfZsN = new zzbdg();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final zzazm f29083fZsNJMl;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Context f29084lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final zzaxf f29085puWeUzyhK;

    public zzbcg(zzbbs zzbbsVar, String str, String str2, zzaxm zzaxmVar, int i, int i2, Context context, zzawy zzawyVar, zzaxf zzaxfVar, zzazm zzazmVar) {
        super(zzbbsVar, "Y4Si1UCd8xFA1yCw6ohazV+GUSwhVa9ffV9ZnN++nWMAkqLsgU7cmmd4wBpbGVgj", "1k+Az7ZOHMkdpE7lGA2cF/gUEsamDqjjLqQDV0dmR3A=", zzaxmVar, i, 27);
        this.f29084lCixm = context;
        this.f29085puWeUzyhK = zzaxfVar;
        this.f29083fZsNJMl = zzazmVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String m30803EcrQTnpuWeUzy() {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            byte[] bArrM30772EcrQTnpuWeUzy = zzbbv.m30772EcrQTnpuWeUzy((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29781ZsNJMlCixm));
            ArrayList arrayList = new ArrayList();
            arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(bArrM30772EcrQTnpuWeUzy)));
            if (!Build.TYPE.equals("user")) {
                arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(zzbbv.m30772EcrQTnpuWeUzy((String) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f29599x1c29ad96)))));
            }
            Context context = this.f29084lCixm;
            return zzbdi.m30821zyhKqkFVOX(context, context.getPackageName(), arrayList, this.f29128zyhKqkFVOX.m30740RSAaYb());
        } catch (PackageManager.NameNotFoundException | InterruptedException | NoClassDefFoundError | CertificateEncodingException | CertificateException | ExecutionException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String m30804RSAaYb() {
        try {
            zzbbs zzbbsVar = this.f29128zyhKqkFVOX;
            if (zzbbsVar.m30747qkFVOXoB() != null) {
                zzbbsVar.m30747qkFVOXoB().get();
            }
            zzaym zzaymVarM30739DjtfZs = zzbbsVar.m30739DjtfZs();
            if (zzaymVarM30739DjtfZs == null || !zzaymVarM30739DjtfZs.m30513fZsNJMlCix()) {
                return null;
            }
            return zzaymVarM30739DjtfZs.m30551DjtfZsNJ();
        } catch (InterruptedException | ExecutionException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzazj m30805ixm() {
        String str;
        zzbih zzbihVar = zzbiq.f30170ixm;
        int iM30348zyhK = (((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).intValue() <= 0 || ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).intValue() >= this.f29085puWeUzyhK.m30348zyhK()) ? this.f29085puWeUzyhK.m30348zyhK() : ((Integer) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbihVar)).intValue();
        zzazj zzazjVar = new zzazj((String) this.f29131oBRSAaY.invoke(null, this.f29084lCixm, Boolean.FALSE, ""));
        zzazm zzazmVar = this.f29083fZsNJMl;
        if (zzazmVar == null || zzazmVar.m30641zyhKqkFVOX() == null) {
            str = "E";
        } else {
            try {
                str = (String) zzazmVar.m30641zyhKqkFVOX().get(iM30348zyhK, TimeUnit.MILLISECONDS);
            } catch (InterruptedException | ExecutionException | TimeoutException unused) {
                str = "E";
            }
        }
        zzazjVar.f28674EcrQTnpuWeUzy = str;
        return zzazjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbdf
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo30802zyhKqkFVOX() {
        int i;
        zzazj zzazjVarM30805ixm;
        zzazj zzazjVar;
        zzbdg zzbdgVar = f29082YbLdHgwGPDjtfZsN;
        Context context = this.f29084lCixm;
        AtomicReference atomicReferenceM30820zyhKqkFVOX = zzbdgVar.m30820zyhKqkFVOX(context.getPackageName());
        synchronized (atomicReferenceM30820zyhKqkFVOX) {
            try {
                zzazj zzazjVar2 = (zzazj) atomicReferenceM30820zyhKqkFVOX.get();
                if (zzazjVar2 == null || zzbbv.m30774ixm(zzazjVar2.f28674EcrQTnpuWeUzy) || zzazjVar2.f28674EcrQTnpuWeUzy.equals("E") || zzazjVar2.f28674EcrQTnpuWeUzy.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                    if (zzbbv.m30774ixm(null)) {
                        zzbbv.m30774ixm(null);
                        i = 3;
                    } else {
                        i = 5;
                    }
                    if (this.f29083fZsNJMl != null) {
                        zzazjVarM30805ixm = m30805ixm();
                    } else {
                        Boolean boolValueOf = Boolean.valueOf(i == 3 && !this.f29085puWeUzyhK.m30347SAaYbLdH());
                        Boolean bool = (Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30320hKqkFV);
                        String strM30803EcrQTnpuWeUzy = ((Boolean) com.google.android.gms.ads.internal.client.zzba.m26568ixm().m31377RSAaYb(zzbiq.f30301gwGPDjtfZsNJMl)).booleanValue() ? m30803EcrQTnpuWeUzy() : null;
                        if (bool.booleanValue() && this.f29128zyhKqkFVOX.m30743lCixm() && zzbbv.m30774ixm(strM30803EcrQTnpuWeUzy)) {
                            strM30803EcrQTnpuWeUzy = m30804RSAaYb();
                        }
                        zzazj zzazjVar3 = new zzazj((String) this.f29131oBRSAaY.invoke(null, context, boolValueOf, strM30803EcrQTnpuWeUzy));
                        String str = zzazjVar3.f28674EcrQTnpuWeUzy;
                        if (zzbbv.m30774ixm(str) || str.equals("E")) {
                            int i2 = i - 1;
                            if (i2 == 3) {
                                String strM30804RSAaYb = m30804RSAaYb();
                                if (!zzbbv.m30774ixm(strM30804RSAaYb)) {
                                    zzazjVar3.f28674EcrQTnpuWeUzy = strM30804RSAaYb;
                                }
                            } else if (i2 == 4) {
                                throw null;
                            }
                        }
                        zzazjVarM30805ixm = zzazjVar3;
                    }
                    atomicReferenceM30820zyhKqkFVOX.set(zzazjVarM30805ixm);
                }
                zzazjVar = (zzazj) atomicReferenceM30820zyhKqkFVOX.get();
            } catch (Throwable th) {
                throw th;
            }
        }
        zzaxm zzaxmVar = this.f29126RSAaYb;
        synchronized (zzaxmVar) {
            if (zzazjVar != null) {
                try {
                    zzaxmVar.m30428x9b5a29ab(zzazjVar.f28674EcrQTnpuWeUzy);
                    zzaxmVar.m30424fZsNJMl(zzazjVar.f28676ixm);
                    zzaxmVar.m30376lCixm(zzazjVar.f28675RSAaYb);
                    zzaxmVar.m30406YbLdHgw(zzazjVar.f28678oBRSAaY);
                    zzaxmVar.m30380OXoBRS(zzazjVar.f28677jtfZsNJMlC);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }
}
