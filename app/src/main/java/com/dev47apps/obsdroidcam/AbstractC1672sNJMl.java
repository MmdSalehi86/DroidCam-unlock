package com.dev47apps.obsdroidcam;

import androidx.media3.extractor.mp4.HYC.SpZuYIVeht;
import java.io.File;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᘍèᶄÙ㳷sᶚN㻖J㡖ÀᳫðᇢM㪊éㆤú㕒l㧖þ㫨ùቤò, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1672sNJMl extends AbstractC2354ixm {
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static final File m22810YbLdHgwGPDjtfZsN(File file, File file2) {
        N.m18278jtfZsNJMlC(file, "<this>");
        N.m18278jtfZsNJMlC(file2, "relative");
        if (AbstractC2248oBRSAa.m25386EcrQTnpuWeUzy(file2)) {
            return file2;
        }
        String string = file.toString();
        N.m18281oBRSAaY(string, "toString(...)");
        if (string.length() != 0) {
            char c = File.separatorChar;
            if (!Pk.m18517x6428a58a(string, c, false, 2, null)) {
                return new File(string + c + file2);
            }
        }
        return new File(string + file2);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static File m22809DjtfZs(File file, String str) {
        N.m18278jtfZsNJMlC(file, SpZuYIVeht.eHyR);
        N.m18278jtfZsNJMlC(str, "relative");
        return m22810YbLdHgwGPDjtfZsN(file, new File(str));
    }
}
