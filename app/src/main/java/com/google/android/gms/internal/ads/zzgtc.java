package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
final class zzgtc extends zzgsz implements Serializable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Pattern f41717hKqkFVOX;

    public zzgtc(Pattern pattern) {
        pattern.getClass();
        this.f41717hKqkFVOX = pattern;
    }

    public final String toString() {
        return this.f41717hKqkFVOX.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgsz
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final zzgsy mo37365zyhKqkFVOX(CharSequence charSequence) {
        return new zzgtb(this.f41717hKqkFVOX.matcher(charSequence));
    }
}
