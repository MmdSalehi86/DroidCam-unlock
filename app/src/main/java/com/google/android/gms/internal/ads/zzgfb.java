package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.InterfaceFutureC0647g3;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgfb extends zzget {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ExecutorService f40671EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzgta f40672RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzgfa f40673ixm;

    public zzgfb(File file, ExecutorService executorService, zzgfa zzgfaVar, zzgta zzgtaVar) {
        super(file);
        this.f40671EcrQTnpuWeUzy = executorService;
        this.f40673ixm = zzgfaVar;
        this.f40672RSAaYb = zzgtaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzget
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final InterfaceFutureC0647g3 mo36922EcrQTnpuWeUzy() {
        return zzhbw.m37797RSAaYb(new Callable() { // from class: com.google.android.gms.internal.ads.zzgey
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.f40667zyhKqkFVOX.m36928RSAaYb();
            }
        }, this.f40671EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ Object m36928RSAaYb() {
        Object objApply;
        Object objMo36926EcrQTnpuWeUzy;
        synchronized (this) {
            try {
                try {
                    FileInputStream fileInputStream = new FileInputStream(this.f40662zyhKqkFVOX);
                    try {
                        objMo36926EcrQTnpuWeUzy = this.f40673ixm.mo36926EcrQTnpuWeUzy(fileInputStream);
                        fileInputStream.close();
                    } catch (Throwable th) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (FileNotFoundException unused) {
                    objApply = this.f40673ixm.zzc();
                    return objApply;
                }
            } catch (zzgew e) {
                objApply = this.f40672RSAaYb.apply(e);
                return objApply;
            } catch (IOException e2) {
                objApply = this.f40672RSAaYb.apply(new zzgew(e2));
                return objApply;
            }
        }
        return objMo36926EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzget
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final InterfaceFutureC0647g3 mo36923ixm(final Object obj) {
        return zzhbw.m37797RSAaYb(new Callable() { // from class: com.google.android.gms.internal.ads.zzgex
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                this.f40666zyhKqkFVOX.m36929oBRSAaY(obj);
                return null;
            }
        }, this.f40671EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final /* synthetic */ Void m36929oBRSAaY(Object obj) {
        synchronized (this) {
            File file = this.f40662zyhKqkFVOX;
            zzgzt.m37678EcrQTnpuWeUzy(file);
            String parent = file.getParent();
            String name = file.getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 5);
            sb.append(name);
            sb.append(".temp");
            File file2 = new File(parent, sb.toString());
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                try {
                    this.f40673ixm.mo36927zyhKqkFVOX(obj, fileOutputStream);
                    fileOutputStream.close();
                    if (!file2.renameTo(this.f40662zyhKqkFVOX)) {
                        throw new IOException("Failed to rename file.");
                    }
                } catch (Throwable th) {
                    try {
                        fileOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                file2.delete();
                throw e;
            }
        }
        return null;
    }
}
