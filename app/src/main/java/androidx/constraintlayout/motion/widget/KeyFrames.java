package androidx.constraintlayout.motion.widget;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class KeyFrames {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static HashMap f3594EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public HashMap f3595zyhKqkFVOX = new HashMap();

    static {
        HashMap map = new HashMap();
        f3594EcrQTnpuWeUzy = map;
        try {
            map.put("KeyAttribute", KeyAttributes.class.getConstructor(null));
            f3594EcrQTnpuWeUzy.put("KeyPosition", KeyPosition.class.getConstructor(null));
            f3594EcrQTnpuWeUzy.put("KeyCycle", KeyCycle.class.getConstructor(null));
            f3594EcrQTnpuWeUzy.put("KeyTimeCycle", KeyTimeCycle.class.getConstructor(null));
            f3594EcrQTnpuWeUzy.put("KeyTrigger", KeyTrigger.class.getConstructor(null));
        } catch (NoSuchMethodException e) {
            Log.e("KeyFrames", "unable to load", e);
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m2943EcrQTnpuWeUzy(MotionController motionController) {
        ArrayList arrayList = (ArrayList) this.f3595zyhKqkFVOX.get(Integer.valueOf(motionController.f3702ixm));
        if (arrayList != null) {
            motionController.m2965EcrQTnpuWeUzy(arrayList);
        }
        ArrayList arrayList2 = (ArrayList) this.f3595zyhKqkFVOX.get(-1);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                Key key = (Key) obj;
                if (key.m2939oBRSAaY(((ConstraintLayout.LayoutParams) motionController.f3681EcrQTnpuWeUzy.getLayoutParams()).f4189)) {
                    motionController.m2986zyhKqkFVOX(key);
                }
            }
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ArrayList m2944RSAaYb(int i) {
        return (ArrayList) this.f3595zyhKqkFVOX.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public void m2945ixm(Key key) {
        if (!this.f3595zyhKqkFVOX.containsKey(Integer.valueOf(key.f3550EcrQTnpuWeUzy))) {
            this.f3595zyhKqkFVOX.put(Integer.valueOf(key.f3550EcrQTnpuWeUzy), new ArrayList());
        }
        ArrayList arrayList = (ArrayList) this.f3595zyhKqkFVOX.get(Integer.valueOf(key.f3550EcrQTnpuWeUzy));
        if (arrayList != null) {
            arrayList.add(key);
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m2946zyhKqkFVOX(MotionController motionController) {
        ArrayList arrayList = (ArrayList) this.f3595zyhKqkFVOX.get(-1);
        if (arrayList != null) {
            motionController.m2965EcrQTnpuWeUzy(arrayList);
        }
    }
}
