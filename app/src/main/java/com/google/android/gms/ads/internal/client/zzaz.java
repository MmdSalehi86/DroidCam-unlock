package com.google.android.gms.ads.internal.client;

import com.google.android.gms.ads.AdListener;
import com.google.android.gms.ads.LoadAdError;

/* JADX INFO: loaded from: classes2.dex */
public class zzaz extends AdListener {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public AdListener f24021EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object f24022hKqkFVOX = new Object();

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void m26564EcrQTnpuWeU(AdListener adListener) {
        synchronized (this.f24022hKqkFVOX) {
            this.f24021EcrQTnpuWeUz = adListener;
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final void mo26346lCixm() {
        synchronized (this.f24022hKqkFVOX) {
            try {
                AdListener adListener = this.f24021EcrQTnpuWeUz;
                if (adListener != null) {
                    adListener.mo26346lCixm();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.AdListener, com.google.android.gms.ads.internal.client.zza
    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ */
    public final void mo26339zyhKq() {
        synchronized (this.f24022hKqkFVOX) {
            try {
                AdListener adListener = this.f24021EcrQTnpuWeUz;
                if (adListener != null) {
                    adListener.mo26339zyhKq();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public final void mo26340qkFVOXoB() {
        synchronized (this.f24022hKqkFVOX) {
            try {
                AdListener adListener = this.f24021EcrQTnpuWeUz;
                if (adListener != null) {
                    adListener.mo26340qkFVOXoB();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public void mo26341YbLdHgwGPDjtfZsN() {
        synchronized (this.f24022hKqkFVOX) {
            try {
                AdListener adListener = this.f24021EcrQTnpuWeUz;
                if (adListener != null) {
                    adListener.mo26341YbLdHgwGPDjtfZsN();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo26342qkFVOXoBRSAaY(LoadAdError loadAdError) {
        synchronized (this.f24022hKqkFVOX) {
            try {
                AdListener adListener = this.f24021EcrQTnpuWeUz;
                if (adListener != null) {
                    adListener.mo26342qkFVOXoBRSAaY(loadAdError);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.ads.AdListener
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo26343oBRSAaY() {
        synchronized (this.f24022hKqkFVOX) {
            try {
                AdListener adListener = this.f24021EcrQTnpuWeUz;
                if (adListener != null) {
                    adListener.mo26343oBRSAaY();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
