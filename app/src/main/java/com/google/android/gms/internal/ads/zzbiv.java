package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public final class zzbiv {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public String f30374RSAaYb;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public File f30375lCixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public AtomicBoolean f30377puWeUzyhK;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public String f30379jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Context f30381oBRSAaY;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final BlockingQueue f30378zyhKqkFVOX = new ArrayBlockingQueue(100);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final LinkedHashMap f30373EcrQTnpuWeUzy = new LinkedHashMap();

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map f30376ixm = new HashMap();

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final HashSet f30380qkFVOXoBRSAaY = new HashSet(Arrays.asList("noop", "activeViewPingSent", "viewabilityChanged", "visibilityChanged"));

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final boolean m31392EcrQTnpuWeUzy(zzbjf zzbjfVar) {
        return this.f30378zyhKqkFVOX.offer(zzbjfVar);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzbjb m31393RSAaYb(String str) {
        zzbjb zzbjbVar = (zzbjb) this.f30376ixm.get(str);
        return zzbjbVar != null ? zzbjbVar : zzbjb.f30386zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map m31394ixm(Map map, Map map2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap(map);
        for (Map.Entry entry : map2.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            linkedHashMap.put(str, m31393RSAaYb(str).mo31401zyhKqkFVOX((String) linkedHashMap.get(str), str2));
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m31395zyhKqkFVOX(Context context, String str, String str2, Map map) {
        File externalStorageDirectory;
        this.f30381oBRSAaY = context;
        this.f30379jtfZsNJMlC = str;
        this.f30374RSAaYb = str2;
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f30377puWeUzyhK = atomicBoolean;
        atomicBoolean.set(((Boolean) zzbkl.f30507ixm.m31482oBRSAaY()).booleanValue());
        if (this.f30377puWeUzyhK.get() && (externalStorageDirectory = Environment.getExternalStorageDirectory()) != null) {
            this.f30375lCixm = new File(zzfzk.m36617zyhKqkFVOX().mo36618zyhKqkFVOX(externalStorageDirectory, "sdk_csi_data.txt"));
        }
        for (Map.Entry entry : map.entrySet()) {
            this.f30373EcrQTnpuWeUzy.put((String) entry.getKey(), (String) entry.getValue());
        }
        zzcfr.f31541zyhKqkFVOX.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzbiu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() throws Throwable {
                this.f30372hKqkFVOX.m31396jtfZsNJMlC();
            }
        });
        Map map2 = this.f30376ixm;
        zzbjb zzbjbVar = zzbjb.f30384EcrQTnpuWeUzy;
        map2.put("action", zzbjbVar);
        map2.put("ad_format", zzbjbVar);
        map2.put("e", zzbjb.f30385ixm);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final /* synthetic */ void m31396jtfZsNJMlC() throws Throwable {
        while (true) {
            try {
                zzbjf zzbjfVar = (zzbjf) this.f30378zyhKqkFVOX.take();
                zzbje zzbjeVarM31414ixm = zzbjfVar.m31414ixm();
                if (!TextUtils.isEmpty(zzbjeVarM31414ixm.m31410zyhKqkFVOX())) {
                    m31397qkFVOXoBRSAaY(m31394ixm(this.f30373EcrQTnpuWeUzy, zzbjfVar.m31416oBRSAaY()), zzbjeVarM31414ixm);
                }
            } catch (InterruptedException e) {
                int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("CsiReporter:reporter interrupted", e);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m31397qkFVOXoBRSAaY(Map map, zzbje zzbjeVar) throws Throwable {
        Uri.Builder builderBuildUpon = Uri.parse(this.f30374RSAaYb).buildUpon();
        for (Map.Entry entry : map.entrySet()) {
            builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        String string = builderBuildUpon.build().toString();
        if (zzbjeVar != null) {
            StringBuilder sb = new StringBuilder(string);
            if (!TextUtils.isEmpty(zzbjeVar.m31410zyhKqkFVOX())) {
                sb.append("&it=");
                sb.append(zzbjeVar.m31410zyhKqkFVOX());
            }
            if (!TextUtils.isEmpty(zzbjeVar.m31409EcrQTnpuWeUzy())) {
                sb.append("&blat=");
                sb.append(zzbjeVar.m31409EcrQTnpuWeUzy());
            }
            string = sb.toString();
        }
        if (!this.f30377puWeUzyhK.get()) {
            com.google.android.gms.ads.internal.zzt.m27416qkFVOXoBRSAaY();
            com.google.android.gms.ads.internal.util.zzs.m27290RSAaYbLdHgwGP(this.f30381oBRSAaY, this.f30379jtfZsNJMlC, string);
            return;
        }
        File file = this.f30375lCixm;
        if (file == null) {
            int i = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
            com.google.android.gms.ads.internal.util.client.zzo.m27058jtfZsNJMlC("CsiReporter: File doesn't exist. Cannot write CSI data to file.");
            return;
        }
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, true);
                try {
                    fileOutputStream2.write(string.getBytes());
                    fileOutputStream2.write(10);
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e) {
                        int i2 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                        com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("CsiReporter: Cannot close file: sdk_csi_data.txt.", e);
                    }
                } catch (IOException e2) {
                    e = e2;
                    fileOutputStream = fileOutputStream2;
                    int i3 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                    com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("CsiReporter: Cannot write to file: sdk_csi_data.txt.", e);
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e3) {
                            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("CsiReporter: Cannot close file: sdk_csi_data.txt.", e3);
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e4) {
                            int i4 = com.google.android.gms.ads.internal.util.zze.f24516EcrQTnpuWeUzy;
                            com.google.android.gms.ads.internal.util.client.zzo.m27059qkFVOXoBRSAaY("CsiReporter: Cannot close file: sdk_csi_data.txt.", e4);
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m31398oBRSAaY(String str) throws Throwable {
        if (this.f30380qkFVOXoBRSAaY.contains(str)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sdkVersion", this.f30379jtfZsNJMlC);
        linkedHashMap.put("ue", str);
        m31397qkFVOXoBRSAaY(m31394ixm(this.f30373EcrQTnpuWeUzy, linkedHashMap), null);
    }
}
