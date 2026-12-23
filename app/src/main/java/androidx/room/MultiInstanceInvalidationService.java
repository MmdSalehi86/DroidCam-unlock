package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteCallbackList;
import android.os.RemoteException;
import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f14595hKqkFVOX = 0;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final HashMap f14594EcrQTnpuWeUz = new HashMap();

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final RemoteCallbackList f14592VOXoBRSAa = new RemoteCallbackList<IMultiInstanceInvalidationCallback>() { // from class: androidx.room.MultiInstanceInvalidationService.1
        @Override // android.os.RemoteCallbackList
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public void onCallbackDied(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, Object obj) {
            HashMap map = MultiInstanceInvalidationService.this.f14594EcrQTnpuWeUz;
            Integer num = (Integer) obj;
            num.intValue();
            map.remove(num);
        }
    };

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final IMultiInstanceInvalidationService.Stub f14593RSAaY = new IMultiInstanceInvalidationService.Stub() { // from class: androidx.room.MultiInstanceInvalidationService.2
        @Override // androidx.room.IMultiInstanceInvalidationService
        /* JADX INFO: renamed from: ọóⅩÊᘢÜẐÆ㞹ª㸊º㳎Eፁc㶸rḒîሏQ㩮øᣖT㥖nⱺÌ */
        public void mo14771EcrQTn(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, int i) {
            synchronized (MultiInstanceInvalidationService.this.f14592VOXoBRSAa) {
                MultiInstanceInvalidationService.this.f14592VOXoBRSAa.unregister(iMultiInstanceInvalidationCallback);
                MultiInstanceInvalidationService.this.f14594EcrQTnpuWeUz.remove(Integer.valueOf(i));
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        /* JADX INFO: renamed from: 㒌òዳÿᐬCᆦµ㶌ñ㞚åᢼiᏧx㴋m㤔Ë㺤ë㤍㩲ᐱⶅ㜏㰊㳃ᕼ㭤ᯖሗ */
        public void mo14772Cixm(int i, String[] strArr) {
            synchronized (MultiInstanceInvalidationService.this.f14592VOXoBRSAa) {
                try {
                    String str = (String) MultiInstanceInvalidationService.this.f14594EcrQTnpuWeUz.get(Integer.valueOf(i));
                    if (str == null) {
                        Log.w("ROOM", "Remote invalidation client ID not registered");
                        return;
                    }
                    int iBeginBroadcast = MultiInstanceInvalidationService.this.f14592VOXoBRSAa.beginBroadcast();
                    for (int i2 = 0; i2 < iBeginBroadcast; i2++) {
                        try {
                            Integer num = (Integer) MultiInstanceInvalidationService.this.f14592VOXoBRSAa.getBroadcastCookie(i2);
                            int iIntValue = num.intValue();
                            String str2 = (String) MultiInstanceInvalidationService.this.f14594EcrQTnpuWeUz.get(num);
                            if (i != iIntValue && str.equals(str2)) {
                                try {
                                    ((IMultiInstanceInvalidationCallback) MultiInstanceInvalidationService.this.f14592VOXoBRSAa.getBroadcastItem(i2)).mo14769x28790d1(strArr);
                                } catch (RemoteException e) {
                                    Log.w("ROOM", "Error invoking a remote callback", e);
                                }
                            }
                        } catch (Throwable th) {
                            MultiInstanceInvalidationService.this.f14592VOXoBRSAa.finishBroadcast();
                            throw th;
                        }
                    }
                    MultiInstanceInvalidationService.this.f14592VOXoBRSAa.finishBroadcast();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // androidx.room.IMultiInstanceInvalidationService
        /* JADX INFO: renamed from: 㡞wᛕá㔣G㸢PṒD㚀jჲÇ㸁t㸥â㳉Ûᢂf㝮ÁᏠà */
        public int mo14773wGPDjtf(IMultiInstanceInvalidationCallback iMultiInstanceInvalidationCallback, String str) {
            if (str == null) {
                return 0;
            }
            synchronized (MultiInstanceInvalidationService.this.f14592VOXoBRSAa) {
                try {
                    MultiInstanceInvalidationService multiInstanceInvalidationService = MultiInstanceInvalidationService.this;
                    int i = multiInstanceInvalidationService.f14595hKqkFVOX + 1;
                    multiInstanceInvalidationService.f14595hKqkFVOX = i;
                    if (multiInstanceInvalidationService.f14592VOXoBRSAa.register(iMultiInstanceInvalidationCallback, Integer.valueOf(i))) {
                        MultiInstanceInvalidationService.this.f14594EcrQTnpuWeUz.put(Integer.valueOf(i), str);
                        return i;
                    }
                    MultiInstanceInvalidationService.this.f14595hKqkFVOX--;
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f14593RSAaY;
    }
}
