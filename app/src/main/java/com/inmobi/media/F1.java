package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class F1 {
    public static AppSetIdInfo a;

    static {
        b();
    }

    public static final void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs, Object obj) {
        interfaceC1907DjtfZs.invoke(obj);
    }

    public static void b() {
        Context context = AbstractC2757fj.a;
        if (context != null && a()) {
            AppSetIdClient client = AppSet.getClient(context);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(client, "getClient(...)");
            Task<AppSetIdInfo> appSetIdInfo = client.getAppSetIdInfo();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(appSetIdInfo, "getAppSetIdInfo(...)");
            final InterfaceC1907DjtfZs interfaceC1907DjtfZs = new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.ᕯEⵎc㓦rႭî㴘Q㲏ø㵗TᘇnኌÌᚮpဓuᆎWሴõ㩢eᕏUオÈ
                @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                public final Object invoke(Object obj) {
                    return com.inmobi.media.F1.a((AppSetIdInfo) obj);
                }
            };
            appSetIdInfo.addOnSuccessListener(new OnSuccessListener() { // from class: com.dev47apps.obsdroidcam.ᢵÞⴹöằÒㄘäᢌoᚈB㬀íመü㰏Î㢺Ôᑧý㻪RጛSểAᴰÑⳤa㘺ê㿖ãᮛæᇯYㆯÐ㣚bᑁÓⅲLᩆdᦹHᤍìᴆg㐃wიá㥅G
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public final void onSuccess(Object obj) {
                    com.inmobi.media.F1.a(interfaceC1907DjtfZs, obj);
                }
            });
        }
    }

    public static final com.dev47apps.obsdroidcam.Ho a(AppSetIdInfo appSetIdInfo) {
        a = appSetIdInfo;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static boolean a() {
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(AppSetIdInfo.class).mo17399RSAaYb();
            AbstractC0399af.m19654EcrQTnpuWeUzy(Task.class).mo17399RSAaYb();
            return true;
        } catch (NoClassDefFoundError e) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("F1", "tag");
            e.toString();
            return false;
        }
    }

    public static void a(LinkedHashMap linkedHashMap) {
        AppSetIdInfo appSetIdInfo;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(linkedHashMap, "mutableMap");
        if (a() && (appSetIdInfo = a) != null) {
            linkedHashMap.put("d-app-set-id", appSetIdInfo.getId());
            int scope = appSetIdInfo.getScope();
            StringBuilder sb = new StringBuilder();
            sb.append(scope);
        }
    }
}
