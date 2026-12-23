package com.dev47apps.obsdroidcam;

import androidx.concurrent.futures.AbstractResolvableFuture;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㝆éᕒú㗻lᒏþ㷨ù㺶òᬗÿ㣉Cᛦµ㿾ñ㼤åᶵi㯞xᘎmᗛËἢë, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public class ScheduledFutureC2208lCixm extends AbstractResolvableFuture implements ScheduledFuture {

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final ScheduledFuture f22922lCixm;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㝆éᕒú㗻lᒏþ㷨ù㺶òᬗÿ㣉Cᛦµ㿾ñ㼤åᶵi㯞xᘎmᗛËἢë$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public interface EcrQTnpuWeUzy {
        void set(Object obj);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void mo25304zyhKqkFVOX(Throwable th);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㝆éᕒú㗻lᒏþ㷨ù㺶òᬗÿ㣉Cᛦµ㿾ñ㼤åᶵi㯞xᘎmᗛËἢë$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public interface ixm {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        ScheduledFuture mo22157zyhKqkFVOX(EcrQTnpuWeUzy ecrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㝆éᕒú㗻lᒏþ㷨ù㺶òᬗÿ㣉Cᛦµ㿾ñ㼤åᶵi㯞xᘎmᗛËἢë$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements EcrQTnpuWeUzy {
        public zyhKqkFVOX() {
        }

        @Override // com.dev47apps.obsdroidcam.ScheduledFutureC2208lCixm.EcrQTnpuWeUzy
        public void set(Object obj) {
            ScheduledFutureC2208lCixm.this.mo2254AaYbLdHgwGPDjtfZ(obj);
        }

        @Override // com.dev47apps.obsdroidcam.ScheduledFutureC2208lCixm.EcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo25304zyhKqkFVOX(Throwable th) {
            ScheduledFutureC2208lCixm.this.mo2256hKqkFVOX(th);
        }
    }

    public ScheduledFutureC2208lCixm(ixm ixmVar) {
        this.f22922lCixm = ixmVar.mo22157zyhKqkFVOX(new zyhKqkFVOX());
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        return this.f22922lCixm.getDelay(timeUnit);
    }

    @Override // androidx.concurrent.futures.AbstractResolvableFuture
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public void mo2255oBRSAaY() {
        this.f22922lCixm.cancel(m2248VOXoBRSAa());
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        return this.f22922lCixm.compareTo(delayed);
    }
}
