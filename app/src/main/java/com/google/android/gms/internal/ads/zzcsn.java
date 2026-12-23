package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.nonagon.devicetier.DeviceTierManager;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzcsn implements zzcru {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final DeviceTierManager f34721zyhKqkFVOX;

    public zzcsn(DeviceTierManager deviceTierManager) {
        this.f34721zyhKqkFVOX = deviceTierManager;
    }

    @Override // com.google.android.gms.internal.ads.zzcru
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
    public final void mo33164sNJMlCixm(JSONObject jSONObject) {
        DeviceTierManager.AdvertisedMemoryTier advertisedMemoryTierM27605RSAaYb;
        DeviceTierManager.AvailableProcessorTier availableProcessorTierM27608RSAaYb;
        DeviceTierManager.AvailableMemoryTier availableMemoryTierM27607RSAaYb;
        if (jSONObject.has("AvailableMemoryTier") && (availableMemoryTierM27607RSAaYb = DeviceTierManager.AvailableMemoryTier.m27607RSAaYb(jSONObject.optInt("AvailableMemoryTier", -1))) != null) {
            this.f34721zyhKqkFVOX.m27604oBRSAaY(availableMemoryTierM27607RSAaYb);
        }
        if (jSONObject.has("AvailableProcessorTier") && (availableProcessorTierM27608RSAaYb = DeviceTierManager.AvailableProcessorTier.m27608RSAaYb(jSONObject.optInt("AvailableProcessorTier", -1))) != null) {
            this.f34721zyhKqkFVOX.m27603jtfZsNJMlC(availableProcessorTierM27608RSAaYb);
        }
        if (!jSONObject.has("AdvertisedMemoryTier") || (advertisedMemoryTierM27605RSAaYb = DeviceTierManager.AdvertisedMemoryTier.m27605RSAaYb(jSONObject.optInt("AdvertisedMemoryTier", -1))) == null) {
            return;
        }
        this.f34721zyhKqkFVOX.m27600RSAaYb(advertisedMemoryTierM27605RSAaYb);
    }
}
