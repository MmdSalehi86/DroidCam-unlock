package androidx.core.os;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.N;
import java.io.Serializable;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"", "Lcom/dev47apps/obsdroidcam/Ib;", "", "", "pairs", "Landroid/os/Bundle;", "㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò", "([Lcom/dev47apps/obsdroidcam/Ib;)Landroid/os/Bundle;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class BundleKt {
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final Bundle m4538zyhKqkFVOX(C0239Ib... c0239IbArr) {
        Bundle bundle = new Bundle(c0239IbArr.length);
        for (C0239Ib c0239Ib : c0239IbArr) {
            String str = (String) c0239Ib.m17687zyhKqkFVOX();
            Object objM17684EcrQTnpuWeUzy = c0239Ib.m17684EcrQTnpuWeUzy();
            if (objM17684EcrQTnpuWeUzy == null) {
                bundle.putString(str, null);
            } else if (objM17684EcrQTnpuWeUzy instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) objM17684EcrQTnpuWeUzy).booleanValue());
            } else if (objM17684EcrQTnpuWeUzy instanceof Byte) {
                bundle.putByte(str, ((Number) objM17684EcrQTnpuWeUzy).byteValue());
            } else if (objM17684EcrQTnpuWeUzy instanceof Character) {
                bundle.putChar(str, ((Character) objM17684EcrQTnpuWeUzy).charValue());
            } else if (objM17684EcrQTnpuWeUzy instanceof Double) {
                bundle.putDouble(str, ((Number) objM17684EcrQTnpuWeUzy).doubleValue());
            } else if (objM17684EcrQTnpuWeUzy instanceof Float) {
                bundle.putFloat(str, ((Number) objM17684EcrQTnpuWeUzy).floatValue());
            } else if (objM17684EcrQTnpuWeUzy instanceof Integer) {
                bundle.putInt(str, ((Number) objM17684EcrQTnpuWeUzy).intValue());
            } else if (objM17684EcrQTnpuWeUzy instanceof Long) {
                bundle.putLong(str, ((Number) objM17684EcrQTnpuWeUzy).longValue());
            } else if (objM17684EcrQTnpuWeUzy instanceof Short) {
                bundle.putShort(str, ((Number) objM17684EcrQTnpuWeUzy).shortValue());
            } else if (objM17684EcrQTnpuWeUzy instanceof Bundle) {
                bundle.putBundle(str, (Bundle) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof char[]) {
                bundle.putCharArray(str, (char[]) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof float[]) {
                bundle.putFloatArray(str, (float[]) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof int[]) {
                bundle.putIntArray(str, (int[]) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof long[]) {
                bundle.putLongArray(str, (long[]) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof short[]) {
                bundle.putShortArray(str, (short[]) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof Object[]) {
                Class<?> componentType = objM17684EcrQTnpuWeUzy.getClass().getComponentType();
                N.m18273ixm(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    N.m18267RSAaYb(objM17684EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(str, (Parcelable[]) objM17684EcrQTnpuWeUzy);
                } else if (String.class.isAssignableFrom(componentType)) {
                    N.m18267RSAaYb(objM17684EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(str, (String[]) objM17684EcrQTnpuWeUzy);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    N.m18267RSAaYb(objM17684EcrQTnpuWeUzy, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(str, (CharSequence[]) objM17684EcrQTnpuWeUzy);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) objM17684EcrQTnpuWeUzy);
                }
            } else if (objM17684EcrQTnpuWeUzy instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof IBinder) {
                bundle.putBinder(str, (IBinder) objM17684EcrQTnpuWeUzy);
            } else if (objM17684EcrQTnpuWeUzy instanceof Size) {
                BundleApi21ImplKt.m4532zyhKqkFVOX(bundle, str, (Size) objM17684EcrQTnpuWeUzy);
            } else {
                if (!(objM17684EcrQTnpuWeUzy instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + objM17684EcrQTnpuWeUzy.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                BundleApi21ImplKt.m4531EcrQTnpuWeUzy(bundle, str, (SizeF) objM17684EcrQTnpuWeUzy);
            }
        }
        return bundle;
    }
}
