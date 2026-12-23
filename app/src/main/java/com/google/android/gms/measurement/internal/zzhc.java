package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzql;
import java.util.Arrays;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhc {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final Bundle f48133EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final /* synthetic */ zzhg f48134RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Bundle f48135ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f48136zyhKqkFVOX;

    public zzhc(zzhg zzhgVar, String str, Bundle bundle) {
        Objects.requireNonNull(zzhgVar);
        this.f48134RSAaYb = zzhgVar;
        Preconditions.m28491qkFVOXoBRSAaY(str);
        this.f48136zyhKqkFVOX = str;
        this.f48133EcrQTnpuWeUzy = new Bundle();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m45033EcrQTnpuWeUzy(Bundle bundle) {
        Bundle bundle2 = bundle == null ? new Bundle() : new Bundle(bundle);
        zzhg zzhgVar = this.f48134RSAaYb;
        SharedPreferences.Editor editorEdit = zzhgVar.m45044EcrQTnpuWeU().edit();
        if (bundle2.size() == 0) {
            editorEdit.remove(this.f48136zyhKqkFVOX);
        } else {
            String str = this.f48136zyhKqkFVOX;
            JSONArray jSONArray = new JSONArray();
            for (String str2 : bundle2.keySet()) {
                Object obj = bundle2.get(str2);
                if (obj != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("n", str2);
                        zzql.m43856zyhKqkFVOX();
                        zzib zzibVar = zzhgVar.f48345zyhKqkFVOX;
                        if (zzibVar.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47969npuWeUzy)) {
                            if (obj instanceof String) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "l");
                            } else if (obj instanceof int[]) {
                                jSONObject.put("v", Arrays.toString((int[]) obj));
                                jSONObject.put("t", "ia");
                            } else if (obj instanceof long[]) {
                                jSONObject.put("v", Arrays.toString((long[]) obj));
                                jSONObject.put("t", "la");
                            } else if (obj instanceof Double) {
                                jSONObject.put("v", obj.toString());
                                jSONObject.put("t", "d");
                            } else {
                                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                            }
                            jSONArray.put(jSONObject);
                        } else {
                            jSONObject.put("v", obj.toString());
                            if (obj instanceof String) {
                                jSONObject.put("t", "s");
                            } else if (obj instanceof Long) {
                                jSONObject.put("t", "l");
                            } else if (obj instanceof Double) {
                                jSONObject.put("t", "d");
                            } else {
                                zzibVar.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Cannot serialize bundle value to SharedPreferences. Type", obj.getClass());
                            }
                            jSONArray.put(jSONObject);
                        }
                    } catch (JSONException e) {
                        this.f48134RSAaYb.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Cannot serialize bundle value to SharedPreferences", e);
                    }
                }
            }
            editorEdit.putString(str, jSONArray.toString());
        }
        editorEdit.apply();
        this.f48135ixm = bundle2;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fd A[Catch: NumberFormatException | JSONException -> 0x010d, NumberFormatException | JSONException -> 0x010d, TRY_LEAVE, TryCatch #1 {NumberFormatException | JSONException -> 0x010d, blocks: (B:10:0x0027, B:24:0x005c, B:24:0x005c, B:26:0x006d, B:26:0x006d, B:28:0x007f, B:28:0x007f, B:29:0x0088, B:29:0x0088, B:51:0x00fd, B:51:0x00fd, B:33:0x0095, B:33:0x0095, B:35:0x00a6, B:35:0x00a6, B:37:0x00b8, B:37:0x00b8, B:38:0x00c1, B:38:0x00c1, B:42:0x00cd, B:42:0x00cd, B:46:0x00dd, B:46:0x00dd, B:50:0x00f1, B:50:0x00f1), top: B:65:0x0027, outer: #0 }] */
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Bundle m45034zyhKqkFVOX() {
        if (this.f48135ixm == null) {
            zzhg zzhgVar = this.f48134RSAaYb;
            String string = zzhgVar.m45044EcrQTnpuWeU().getString(this.f48136zyhKqkFVOX, null);
            if (string != null) {
                try {
                    Bundle bundle = new Bundle();
                    JSONArray jSONArray = new JSONArray(string);
                    for (int i = 0; i < jSONArray.length(); i++) {
                        try {
                            JSONObject jSONObject = jSONArray.getJSONObject(i);
                            String string2 = jSONObject.getString("n");
                            String string3 = jSONObject.getString("t");
                            int iHashCode = string3.hashCode();
                            String str = WjRk.QtPNwuJKrZYAbZW;
                            if (iHashCode != 100) {
                                if (iHashCode != 108) {
                                    if (iHashCode != 115) {
                                        if (iHashCode != 3352) {
                                            if (iHashCode == 3445 && string3.equals("la")) {
                                                zzql.m43856zyhKqkFVOX();
                                                if (zzhgVar.f48345zyhKqkFVOX.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47969npuWeUzy)) {
                                                    JSONArray jSONArray2 = new JSONArray(jSONObject.getString(str));
                                                    int length = jSONArray2.length();
                                                    long[] jArr = new long[length];
                                                    for (int i2 = 0; i2 < length; i2++) {
                                                        jArr[i2] = jSONArray2.optLong(i2);
                                                    }
                                                    bundle.putLongArray(string2, jArr);
                                                }
                                            } else {
                                                zzhgVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Unrecognized persisted bundle type. Type", string3);
                                            }
                                        } else if (string3.equals("ia")) {
                                            zzql.m43856zyhKqkFVOX();
                                            if (zzhgVar.f48345zyhKqkFVOX.m45141sNJMlCixm().m44673EcrQTnpuWeU(null, zzfx.f47969npuWeUzy)) {
                                                JSONArray jSONArray3 = new JSONArray(jSONObject.getString(str));
                                                int length2 = jSONArray3.length();
                                                int[] iArr = new int[length2];
                                                for (int i3 = 0; i3 < length2; i3++) {
                                                    iArr[i3] = jSONArray3.optInt(i3);
                                                }
                                                bundle.putIntArray(string2, iArr);
                                            }
                                        } else {
                                            zzhgVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Unrecognized persisted bundle type. Type", string3);
                                        }
                                    } else if (string3.equals("s")) {
                                        bundle.putString(string2, jSONObject.getString(str));
                                    } else {
                                        zzhgVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Unrecognized persisted bundle type. Type", string3);
                                    }
                                } else if (string3.equals("l")) {
                                    bundle.putLong(string2, Long.parseLong(jSONObject.getString(str)));
                                } else {
                                    zzhgVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Unrecognized persisted bundle type. Type", string3);
                                }
                            } else if (string3.equals("d")) {
                                bundle.putDouble(string2, Double.parseDouble(jSONObject.getString(str)));
                            } else {
                                zzhgVar.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44908EcrQTnpuWeUzy("Unrecognized persisted bundle type. Type", string3);
                            }
                        } catch (NumberFormatException | JSONException unused) {
                            this.f48134RSAaYb.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Error reading value from SharedPreferences. Value dropped");
                        }
                    }
                    this.f48135ixm = bundle;
                } catch (JSONException unused2) {
                    this.f48134RSAaYb.f48345zyhKqkFVOX.mo45150zyhKqkFVOX().m44924RSAaYbLdHgwGP().m44911zyhKqkFVOX("Error loading bundle from SharedPreferences. Values will be lost");
                }
            }
            if (this.f48135ixm == null) {
                this.f48135ixm = this.f48133EcrQTnpuWeUzy;
            }
        }
        return new Bundle((Bundle) Preconditions.m28484qkFVOXoB(this.f48135ixm));
    }
}
