package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class zzfxg {

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static volatile int f40189oBRSAaY = 1;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Executor f40190EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean f40191RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Task f40192ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Context f40193zyhKqkFVOX;

    public zzfxg(Context context, Executor executor, Task task, boolean z) {
        this.f40193zyhKqkFVOX = context;
        this.f40190EcrQTnpuWeUzy = executor;
        this.f40192ixm = task;
        this.f40191RSAaYb = z;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static zzfxg m36486zyhKqkFVOX(final Context context, Executor executor, boolean z) {
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        if (z) {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfxc
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    int i = zzfxg.f40189oBRSAaY;
                    taskCompletionSource.setResult(zzfzc.m36598EcrQTnpuWeUzy(context, "GLAS", null));
                }
            });
        } else {
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzfxe
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    int i = zzfxg.f40189oBRSAaY;
                    taskCompletionSource.setResult(zzfzc.m36599ixm());
                }
            });
        }
        return new zzfxg(context, executor, taskCompletionSource.getTask(), z);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static void m36487qkFVOXoBRSAaY(int i) {
        f40189oBRSAaY = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Task mo36488EcrQTnpuWeUzy(int i, long j) {
        return m36491puWeUzyhK(i, j, null, null, null, null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Task m36489RSAaYb(int i, long j, String str, Map map) {
        return m36491puWeUzyhK(i, j, null, str, null, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Task mo36490ixm(int i, long j, Exception exc) {
        return m36491puWeUzyhK(i, j, exc, null, null, null);
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Task m36491puWeUzyhK(final int i, long j, Exception exc, String str, Map map, String str2) {
        if (!this.f40191RSAaYb) {
            return this.f40192ixm.continueWith(this.f40190EcrQTnpuWeUzy, new Continuation() { // from class: com.google.android.gms.internal.ads.zzfxf
                @Override // com.google.android.gms.tasks.Continuation
                public final /* synthetic */ Object then(Task task) {
                    return new Boolean(task.isSuccessful());
                }
            });
        }
        Context context = this.f40193zyhKqkFVOX;
        final zzaws zzawsVarM30332SAaYbLdH = zzaww.m30332SAaYbLdH();
        zzawsVarM30332SAaYbLdH.m30327Cixm(context.getPackageName());
        zzawsVarM30332SAaYbLdH.m30325XoBRSAaYbLdHgw(j);
        zzawsVarM30332SAaYbLdH.m30329VOXoBRSAaYb(f40189oBRSAaY);
        if (exc != null) {
            Object obj = zzgug.f41779zyhKqkFVOX;
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            zzawsVarM30332SAaYbLdH.m30326eUzyhK(stringWriter.toString());
            zzawsVarM30332SAaYbLdH.m30328YbLdHgw(exc.getClass().getName());
        }
        if (str2 != null) {
            zzawsVarM30332SAaYbLdH.m30324OXoBRS(str2);
        }
        if (str != null) {
            zzawsVarM30332SAaYbLdH.m30323xb13f1487(str);
        }
        return this.f40192ixm.continueWith(this.f40190EcrQTnpuWeUzy, new Continuation() { // from class: com.google.android.gms.internal.ads.zzfxd
            @Override // com.google.android.gms.tasks.Continuation
            public final /* synthetic */ Object then(Task task) {
                int i2 = zzfxg.f40189oBRSAaY;
                if (!task.isSuccessful()) {
                    return Boolean.FALSE;
                }
                int i3 = i;
                zzfzb zzfzbVarM36600zyhKqkFVOX = ((zzfzc) task.getResult()).m36600zyhKqkFVOX(((zzaww) zzawsVarM30332SAaYbLdH.m39587LdHgwGPDjtfZsNJM()).m39282fZsNJMl());
                zzfzbVarM36600zyhKqkFVOX.m36596ixm(i3);
                zzfzbVarM36600zyhKqkFVOX.m36597zyhKqkFVOX();
                return Boolean.TRUE;
            }
        });
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Task m36492jtfZsNJMlC(int i, long j, String str) {
        return m36491puWeUzyhK(i, j, null, null, null, str);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public Task mo36493oBRSAaY(int i, String str) {
        return m36491puWeUzyhK(i, 0L, null, null, null, str);
    }
}
