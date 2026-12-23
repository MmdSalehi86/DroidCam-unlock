package androidx.core.app;

import android.app.Notification;
import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import com.dev47apps.obsdroidcam.InterfaceC2322jtfZsNJM;

/* JADX INFO: loaded from: classes.dex */
public abstract class NotificationCompatSideChannelService extends Service {

    public class NotificationSideChannelStub extends InterfaceC2322jtfZsNJM.zyhKqkFVOX {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ NotificationCompatSideChannelService f4722hKqkFVOX;

        @Override // com.dev47apps.obsdroidcam.InterfaceC2322jtfZsNJM
        /* JADX INFO: renamed from: 㦌pᖘuᬖWᧂõᰂe㿔UᔊÈᘓÉᒎÚ㒥zἜûⴢyⅅÅれÃᑙÄ㲥ïᓢÝ㧜hⴓô㲓KᮘÏⱤÂᅢqᭆÍⴵkᝨFጹV㡬ç, reason: contains not printable characters */
        public void mo3909puWeUzyhKqkFV(String str, int i, String str2) {
            this.f4722hKqkFVOX.m3907ixm(Binder.getCallingUid(), str);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.f4722hKqkFVOX.m3908zyhKqkFVOX(str, i, str2);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2322jtfZsNJM
        /* JADX INFO: renamed from: 㭪âᒅÛⲫfጁÁᰟà㼟Z㼽è〱Ùᝪs㖍NⶃJᴦÀᧁð㦲Mᇴé㴼ú㰍lቚþᴨù㞘ò, reason: contains not printable characters */
        public void mo3910fZsNJMl(String str, int i, String str2, Notification notification) {
            this.f4722hKqkFVOX.m3907ixm(Binder.getCallingUid(), str);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.f4722hKqkFVOX.m3906RSAaYb(str, i, str2, notification);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }

        @Override // com.dev47apps.obsdroidcam.InterfaceC2322jtfZsNJM
        /* JADX INFO: renamed from: 㵬YㅤÐㄳb㭭Ó㝬Lᰐd㿲H㦱ì㳝g㨉w㓾áⵞGㅾPẰDモj㿓ÇⲜt㶅âᅴÛᶻfℊÁᣔà㔝Z㔏èⲰÙノs㣊N, reason: contains not printable characters */
        public void mo3911YbLdHgwGPDjtfZsN(String str) {
            this.f4722hKqkFVOX.m3907ixm(Binder.getCallingUid(), str);
            long jClearCallingIdentity = Binder.clearCallingIdentity();
            try {
                this.f4722hKqkFVOX.m3905EcrQTnpuWeUzy(str);
            } finally {
                Binder.restoreCallingIdentity(jClearCallingIdentity);
            }
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        intent.getAction().equals("android.support.BIND_NOTIFICATION_SIDE_CHANNEL");
        return null;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public abstract void m3905EcrQTnpuWeUzy(String str);

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public abstract void m3906RSAaYb(String str, int i, String str2, Notification notification);

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m3907ixm(int i, String str) {
        for (String str2 : getPackageManager().getPackagesForUid(i)) {
            if (str2.equals(str)) {
                return;
            }
        }
        throw new SecurityException("NotificationSideChannelService: Uid " + i + " is not authorized for package " + str);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public abstract void m3908zyhKqkFVOX(String str, int i, String str2);
}
