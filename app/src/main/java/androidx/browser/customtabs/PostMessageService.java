package androidx.browser.customtabs;

import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.dev47apps.obsdroidcam.IEcrQTnpuWeUzy;
import com.dev47apps.obsdroidcam.InterfaceC1661sNJMlCixm;

/* JADX INFO: loaded from: classes.dex */
public class PostMessageService extends Service {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public IEcrQTnpuWeUzy.zyhKqkFVOX f1967hKqkFVOX = new IEcrQTnpuWeUzy.zyhKqkFVOX() { // from class: androidx.browser.customtabs.PostMessageService.1
        @Override // com.dev47apps.obsdroidcam.IEcrQTnpuWeUzy
        /* JADX INFO: renamed from: ᘄà㢦Z㺷èኍÙồsㇻN㗺JᵸÀᦇðⲷMᵫéᏮú㸧l㭎þㆩùΉò㛑ÿყCᢄµᵡñ㦕åᑑi㓨xᑂmᯏË㮐ëᓋⵌぽᯜⱢᆽ, reason: contains not printable characters */
        public void mo1778ZsNJMlCixm(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, String str, Bundle bundle) {
            interfaceC1661sNJMlCixm.mo1690KqkFVOXoB(str, bundle);
        }

        @Override // com.dev47apps.obsdroidcam.IEcrQTnpuWeUzy
        /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
        public void mo1779oBRSAaYbLdHgw(InterfaceC1661sNJMlCixm interfaceC1661sNJMlCixm, Bundle bundle) {
            interfaceC1661sNJMlCixm.mo1696fZsNJMlC(bundle);
        }
    };

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f1967hKqkFVOX;
    }
}
