package com.inmobi.media;

import android.net.Uri;
import android.os.Bundle;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.mediation.ZD.FVRkcAUBdBL;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.uj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3145uj implements AppLovinCommunicatorSubscriber {
    public final /* synthetic */ InterfaceC1999vIEcrQ a;

    public C3145uj(InterfaceC1999vIEcrQ interfaceC1999vIEcrQ) {
        this.a = interfaceC1999vIEcrQ;
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public final String getCommunicatorId() {
        return "AdInfoInterceptor";
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public final void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(appLovinCommunicatorMessage, "message");
        Uri data = appLovinCommunicatorMessage.getData();
        appLovinCommunicatorMessage.getTopic();
        Objects.toString(data);
        InterfaceC1999vIEcrQ interfaceC1999vIEcrQ = this.a;
        Bundle messageData = appLovinCommunicatorMessage.getMessageData();
        String topic = appLovinCommunicatorMessage.getTopic();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(topic, FVRkcAUBdBL.gvJFaKvCyscRmH);
        interfaceC1999vIEcrQ.invoke(messageData, topic);
    }
}
