package com.inmobi.media;

import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public abstract class T2 {
    public static HashMap a() {
        String networkOperatorName;
        HashMap map = new HashMap();
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return map;
        }
        int cellOperatorFlag = AbstractC3223xj.a().getCellOperatorFlag();
        boolean z = (cellOperatorFlag & 2) == 2;
        boolean z2 = (cellOperatorFlag & 1) == 1;
        R2 r2 = new R2();
        Object systemService = context.getSystemService("phone");
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        TelephonyManager telephonyManager = (TelephonyManager) systemService;
        if (!z) {
            int[] iArrA = a(telephonyManager.getNetworkOperator());
            r2.a = iArrA[0];
            r2.b = iArrA[1];
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (networkCountryIso != null) {
                Locale locale = Locale.ENGLISH;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(locale, "ENGLISH");
                String lowerCase = networkCountryIso.toLowerCase(locale);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lowerCase, "toLowerCase(...)");
                r2.e = lowerCase;
            }
        }
        if (!z2) {
            int[] iArrA2 = a(telephonyManager.getSimOperator());
            r2.c = iArrA2[0];
            r2.d = iArrA2[1];
        }
        String strB = r2.b();
        if (strB != null) {
            map.put("s-ho", strB);
        }
        String strA = r2.a();
        if (strA != null) {
            map.put("s-co", strA);
        }
        String str = r2.e;
        if (str != null) {
            map.put("s-iso", str);
        }
        F5.a.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        Object systemService2 = context.getSystemService("phone");
        TelephonyManager telephonyManager2 = systemService2 instanceof TelephonyManager ? (TelephonyManager) systemService2 : null;
        if (telephonyManager2 == null || (networkOperatorName = telephonyManager2.getNetworkOperatorName()) == null) {
            networkOperatorName = "";
        }
        map.put("s-cn", networkOperatorName);
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x007f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0097  */
    /* JADX WARN: Code duplicated, block: B:37:0x009d  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ca  */
    public static HashMap b() {
        Context context;
        CellLocation cellLocation;
        int networkType;
        int networkType2;
        Hh hh = AbstractC3223xj.a;
        S2 s2 = null;
        if ((AbstractC2757fj.b() == null || AbstractC3223xj.a().isConnectedCellTowerEnabled()) && d() && e() && (context = AbstractC2757fj.a) != null) {
            Object systemService = context.getSystemService("phone");
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
            TelephonyManager telephonyManager = (TelephonyManager) systemService;
            int[] iArrA = a(telephonyManager.getNetworkOperator());
            String strValueOf = String.valueOf(iArrA[0]);
            String strValueOf2 = String.valueOf(iArrA[1]);
            List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
            if (allCellInfo != null) {
                int size = allCellInfo.size();
                CellInfo cellInfo = null;
                for (int i = 0; i < size; i++) {
                    cellInfo = allCellInfo.get(i);
                    if (cellInfo.isRegistered()) {
                        break;
                    }
                }
                if (cellInfo != null) {
                    s2 = new S2(cellInfo, strValueOf, strValueOf2, Build.VERSION.SDK_INT >= 30 ? telephonyManager.getDataNetworkType() : telephonyManager.getNetworkType());
                } else {
                    cellLocation = telephonyManager.getCellLocation();
                    if (cellLocation != null && iArrA[0] != -1) {
                        s2 = new S2();
                        if (cellLocation instanceof CdmaCellLocation) {
                            s2.b = Integer.MAX_VALUE;
                            if (Build.VERSION.SDK_INT >= 30) {
                                networkType2 = telephonyManager.getDataNetworkType();
                            } else {
                                networkType2 = telephonyManager.getNetworkType();
                            }
                            s2.c = networkType2;
                            CdmaCellLocation cdmaCellLocation = (CdmaCellLocation) cellLocation;
                            s2.a = S2.a(strValueOf, cdmaCellLocation.getSystemId(), cdmaCellLocation.getNetworkId(), cdmaCellLocation.getBaseStationId());
                        } else {
                            GsmCellLocation gsmCellLocation = (GsmCellLocation) cellLocation;
                            s2.b = Integer.MAX_VALUE;
                            if (Build.VERSION.SDK_INT >= 30) {
                                networkType = telephonyManager.getDataNetworkType();
                            } else {
                                networkType = telephonyManager.getNetworkType();
                            }
                            s2.c = networkType;
                            s2.a = S2.a(strValueOf, strValueOf2, gsmCellLocation.getLac(), gsmCellLocation.getCid(), gsmCellLocation.getPsc(), Integer.MAX_VALUE);
                        }
                    }
                }
            } else {
                cellLocation = telephonyManager.getCellLocation();
                if (cellLocation != null) {
                    s2 = new S2();
                    if (cellLocation instanceof CdmaCellLocation) {
                        s2.b = Integer.MAX_VALUE;
                        if (Build.VERSION.SDK_INT >= 30) {
                            networkType2 = telephonyManager.getDataNetworkType();
                        } else {
                            networkType2 = telephonyManager.getNetworkType();
                        }
                        s2.c = networkType2;
                        CdmaCellLocation cdmaCellLocation2 = (CdmaCellLocation) cellLocation;
                        s2.a = S2.a(strValueOf, cdmaCellLocation2.getSystemId(), cdmaCellLocation2.getNetworkId(), cdmaCellLocation2.getBaseStationId());
                    } else {
                        GsmCellLocation gsmCellLocation2 = (GsmCellLocation) cellLocation;
                        s2.b = Integer.MAX_VALUE;
                        if (Build.VERSION.SDK_INT >= 30) {
                            networkType = telephonyManager.getDataNetworkType();
                        } else {
                            networkType = telephonyManager.getNetworkType();
                        }
                        s2.c = networkType;
                        s2.a = S2.a(strValueOf, strValueOf2, gsmCellLocation2.getLac(), gsmCellLocation2.getCid(), gsmCellLocation2.getPsc(), Integer.MAX_VALUE);
                    }
                }
            }
        }
        HashMap map = new HashMap();
        if (s2 != null) {
            map.put("c-sc", s2.a().toString());
        }
        return map;
    }

    public static HashMap c() {
        ArrayList arrayList;
        Context context;
        if (AbstractC2757fj.d() && d() && e()) {
            Hh hh = AbstractC3223xj.a;
            if ((AbstractC2757fj.b() == null || AbstractC3223xj.a().isVisibleCellTowerEnabled()) && (context = AbstractC2757fj.a) != null) {
                Object systemService = context.getSystemService("phone");
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                TelephonyManager telephonyManager = (TelephonyManager) systemService;
                ArrayList arrayList2 = new ArrayList();
                int[] iArrA = a(telephonyManager.getNetworkOperator());
                String strValueOf = String.valueOf(iArrA[0]);
                String strValueOf2 = String.valueOf(iArrA[1]);
                List<CellInfo> allCellInfo = telephonyManager.getAllCellInfo();
                if (allCellInfo != null) {
                    for (CellInfo cellInfo : allCellInfo) {
                        if (!cellInfo.isRegistered()) {
                            arrayList2.add(new S2(cellInfo, strValueOf, strValueOf2, Build.VERSION.SDK_INT >= 30 ? telephonyManager.getDataNetworkType() : telephonyManager.getNetworkType()));
                        }
                    }
                }
                arrayList = arrayList2;
            } else {
                arrayList = new ArrayList();
            }
        } else {
            arrayList = new ArrayList();
        }
        HashMap map = new HashMap();
        if (!arrayList.isEmpty()) {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(((S2) arrayList.get(arrayList.size() - 1)).a());
            map.put("v-sc", jSONArray.toString());
        }
        return map;
    }

    public static boolean d() {
        if (!AbstractC2757fj.d()) {
            return false;
        }
        boolean zA = AbstractC2625ag.a(AbstractC2757fj.a, "android.permission.READ_PHONE_STATE");
        boolean zA2 = AbstractC2625ag.a(AbstractC2757fj.a, "android.permission.ACCESS_FINE_LOCATION");
        int i = Build.VERSION.SDK_INT;
        if (i == 29) {
            if (!zA2) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("T2", "TAG");
            }
            return zA2;
        }
        if (i >= 30) {
            if (!zA2 || !zA) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("T2", "TAG");
            }
            return zA2 && zA;
        }
        boolean zA3 = AbstractC2625ag.a(AbstractC2757fj.a, "android.permission.ACCESS_COARSE_LOCATION");
        if (!zA3 && !zA2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("T2", "TAG");
        }
        return zA3 || zA2;
    }

    public static boolean e() {
        if (Build.VERSION.SDK_INT < 28) {
            return true;
        }
        Context context = AbstractC2757fj.a;
        Object systemService = context != null ? context.getSystemService("location") : null;
        LocationManager locationManager = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        return locationManager != null && locationManager.isLocationEnabled();
    }

    public static int[] a(String str) {
        int[] iArr = {-1, -1};
        if (str != null && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("", str)) {
            try {
                String strSubstring = str.substring(0, 3);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strSubstring, "substring(...)");
                int i = Integer.parseInt(strSubstring);
                String strSubstring2 = str.substring(3);
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strSubstring2, "substring(...)");
                int i2 = Integer.parseInt(strSubstring2);
                iArr[0] = i;
                iArr[1] = i2;
            } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            }
        }
        return iArr;
    }
}
