package com.google.android.gms.auth.api.signin.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.Preconditions;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class Storage {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Storage f25115RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final Lock f25116ixm = new ReentrantLock();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SharedPreferences f25117EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Lock f25118zyhKqkFVOX = new ReentrantLock();

    public Storage(Context context) {
        this.f25117EcrQTnpuWeUzy = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Storage m27812zyhKqkFVOX(Context context) {
        Preconditions.m28484qkFVOXoB(context);
        f25116ixm.lock();
        try {
            if (f25115RSAaYb == null) {
                f25115RSAaYb = new Storage(context.getApplicationContext());
            }
            return f25115RSAaYb;
        } finally {
            f25116ixm.unlock();
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static final String m27813jtfZsNJMlC(String str, String str2) {
        return str + ":" + str2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public GoogleSignInAccount m27814EcrQTnpuWeUzy() {
        String strM27816ixm;
        String strM27816ixm2 = m27816ixm("defaultGoogleSignInAccount");
        if (!TextUtils.isEmpty(strM27816ixm2) && (strM27816ixm = m27816ixm(m27813jtfZsNJMlC("googleSignInAccount", strM27816ixm2))) != null) {
            try {
                return GoogleSignInAccount.m27783yhKqkFVOX(strM27816ixm);
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m27815RSAaYb(String str) {
        this.f25118zyhKqkFVOX.lock();
        try {
            this.f25117EcrQTnpuWeUzy.edit().remove(str).apply();
        } finally {
            this.f25118zyhKqkFVOX.unlock();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m27816ixm(String str) {
        this.f25118zyhKqkFVOX.lock();
        try {
            return this.f25117EcrQTnpuWeUzy.getString(str, null);
        } finally {
            this.f25118zyhKqkFVOX.unlock();
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final void m27817oBRSAaY() {
        String strM27816ixm = m27816ixm("defaultGoogleSignInAccount");
        m27815RSAaYb("defaultGoogleSignInAccount");
        if (TextUtils.isEmpty(strM27816ixm)) {
            return;
        }
        m27815RSAaYb(m27813jtfZsNJMlC("googleSignInAccount", strM27816ixm));
        m27815RSAaYb(m27813jtfZsNJMlC("googleSignInOptions", strM27816ixm));
    }
}
