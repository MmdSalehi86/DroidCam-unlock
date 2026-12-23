package com.inmobi.media;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.Settings;
import androidx.media3.extractor.text.cea.UNsV.wpHIHuNE;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0385a9;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.inmobi.media.C3267zb;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.zb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3267zb implements LocationListener {
    public static final C3267zb a = new C3267zb();
    public static final LocationManager b;
    public static final HandlerThread c;
    public static GoogleApiClient d;
    public static final String e;
    public static boolean f;
    public static final com.dev47apps.obsdroidcam.U8 g;

    static {
        HandlerThread handlerThread = new HandlerThread("LThread");
        c = handlerThread;
        e = C3267zb.class.getSimpleName();
        g = AbstractC0385a9.m19649EcrQTnpuWeUzy(false, 1, null);
        P6.a(handlerThread, "LThread");
        Context context = AbstractC2757fj.a;
        if (context != null) {
            Object systemService = context.getSystemService("location");
            b = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        }
    }

    public static Location c() {
        try {
            Context context = AbstractC2757fj.a;
            com.dev47apps.obsdroidcam.N.m18273ixm(context);
            FusedLocationProviderClient fusedLocationProviderClientM44609zyhKqkFVOX = LocationServices.m44609zyhKqkFVOX(context);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(fusedLocationProviderClientM44609zyhKqkFVOX, "getFusedLocationProviderClient(...)");
            Task lastLocation = fusedLocationProviderClientM44609zyhKqkFVOX.getLastLocation();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(lastLocation, "getLastLocation(...)");
            return (Location) lastLocation.getResult();
        } catch (Exception unused) {
            return null;
        } catch (IncompatibleClassChangeError e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            e2.toString();
            return null;
        }
    }

    public static boolean d() {
        try {
            return AbstractC2625ag.a(AbstractC2757fj.a, "android.permission.ACCESS_FINE_LOCATION") || AbstractC2625ag.a(AbstractC2757fj.a, "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Exception unused) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            return false;
        }
    }

    public static boolean e() {
        int i;
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LocationManager locationManager = b;
            return locationManager != null && locationManager.isLocationEnabled();
        }
        try {
            i = Settings.Secure.getInt(context.getContentResolver(), "location_mode");
        } catch (Settings.SettingNotFoundException unused) {
            i = 0;
        }
        return i != 0;
    }

    public static boolean f() {
        try {
            AbstractC0399af.m19654EcrQTnpuWeUzy(GoogleApiClient.class).mo17399RSAaYb();
            AbstractC0399af.m19654EcrQTnpuWeUzy(FusedLocationProviderClient.class).mo17399RSAaYb();
            AbstractC0399af.m19654EcrQTnpuWeUzy(LocationServices.class).mo17399RSAaYb();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3241yb c3241yb;
        com.dev47apps.obsdroidcam.U8 u8;
        if (abstractC1771ixm instanceof C3241yb) {
            c3241yb = (C3241yb) abstractC1771ixm;
            int i = c3241yb.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3241yb.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3241yb = new C3241yb(this, abstractC1771ixm);
            }
        } else {
            c3241yb = new C3241yb(this, abstractC1771ixm);
        }
        Object obj = c3241yb.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3241yb.d;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            com.dev47apps.obsdroidcam.U8 u9 = g;
            c3241yb.a = u9;
            c3241yb.d = 1;
            if (u9.mo18936EcrQTnpuWeUzy(null, c3241yb) == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
            u8 = u9;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            u8 = c3241yb.a;
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        try {
            try {
                C3267zb c3267zb = a;
                if (d() && e()) {
                    c3267zb.b();
                    if (!f()) {
                        a(AbstractC2757fj.a);
                    }
                }
            } catch (Exception e2) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
                e2.getMessage();
            }
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        } finally {
            u8.mo18937zyhKqkFVOX(null);
        }
    }

    public final void b() {
        LocationManager locationManager = b;
        if (locationManager != null) {
            Criteria criteria = new Criteria();
            criteria.setBearingAccuracy(2);
            criteria.setPowerRequirement(2);
            criteria.setCostAllowed(false);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (bestProvider != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
                locationManager.requestSingleUpdate(bestProvider, this, c.getLooper());
            } else {
                String str = e;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            }
        }
        com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        LocationManager locationManager;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(location, "location");
        try {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            location.getTime();
            location.getLatitude();
            location.getLongitude();
            location.getAccuracy();
            if (!d() || (locationManager = b) == null) {
                return;
            }
            locationManager.removeUpdates(this);
        } catch (Exception e2) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e2);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "provider");
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "provider");
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }

    public static void a(Context context) {
        try {
            GoogleApiClient googleApiClient = d;
            if (googleApiClient == null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
                com.dev47apps.obsdroidcam.N.m18273ixm(context);
                GoogleApiClient googleApiClientM27967RSAaYb = new GoogleApiClient.Builder(context).m27966EcrQTnpuWeUzy(new C3215xb()).m27968ixm(new GoogleApiClient.OnConnectionFailedListener() { // from class: com.dev47apps.obsdroidcam.hE
                    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
                    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
                    public final void mo20407Cixm(ConnectionResult connectionResult) {
                        C3267zb.a(connectionResult);
                    }
                }).m27969zyhKqkFVOX(LocationServices.f47513zyhKqkFVOX).m27967RSAaYb();
                d = googleApiClientM27967RSAaYb;
                if (googleApiClientM27967RSAaYb != null) {
                    googleApiClientM27967RSAaYb.mo27958RSAaYb();
                    return;
                }
                return;
            }
            googleApiClient.mo27958RSAaYb();
        } catch (Exception e2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            e2.getMessage();
        }
    }

    public static final void a(ConnectionResult connectionResult) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(connectionResult, wpHIHuNE.PKKWKLZDgkx);
        f = false;
    }

    public static Location a() {
        Location location;
        Location locationC;
        Location locationA;
        String str = xBrkh.igpCbHLkZ;
        try {
            if (e() && d()) {
                locationC = f ? c() : null;
                try {
                    locationA = (b == null || !AbstractC2625ag.a(AbstractC2757fj.a, "android.permission.ACCESS_COARSE_LOCATION")) ? null : a(2, 2);
                } catch (Exception e2) {
                    location = locationC;
                    e = e2;
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, str);
                    e.getMessage();
                    locationC = location;
                }
            } else {
                locationC = null;
                locationA = null;
            }
        } catch (Exception e3) {
            e = e3;
            location = null;
        }
        if (locationC == null && locationA == null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, str);
            return null;
        }
        return a(locationC, locationA);
    }

    public static Location a(Location location, Location location2) {
        if (location == null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            if (location2 != null) {
                location2.getTime();
            }
            Objects.toString(location2);
            return location2;
        }
        if (location2 == null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            location.getTime();
            location.toString();
            return location;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > 120000;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            location.getTime();
            location.toString();
            return location;
        }
        if (z2) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            location2.getTime();
            location2.toString();
            return location2;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        if (!z5 && (!z3 || (z4 && z6))) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
            location2.getTime();
            location2.toString();
            return location2;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
        location.getTime();
        location.toString();
        return location;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0057 A[DONT_INVERT, PHI: r1
  0x0057: PHI (r1v4 android.location.Location) = 
  (r1v3 android.location.Location)
  (r1v3 android.location.Location)
  (r1v3 android.location.Location)
  (r1v5 android.location.Location)
 binds: [B:31:0x0057, B:17:0x0047, B:19:0x004d, B:22:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:0: B:15:0x003d->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:38:0x005d A[EDGE_INSN: B:38:0x005d->B:28:0x005d BREAK  A[LOOP:0: B:15:0x003d->B:26:0x005a], SYNTHETIC] */
    public static Location a(int i, int i2) {
        String bestProvider;
        Location lastKnownLocation;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(i);
        criteria.setPowerRequirement(i2);
        criteria.setCostAllowed(false);
        LocationManager locationManager = b;
        Location lastKnownLocation2 = null;
        if (locationManager != null && (bestProvider = locationManager.getBestProvider(criteria, true)) != null) {
            try {
                lastKnownLocation = locationManager.getLastKnownLocation(bestProvider);
            } catch (Exception unused) {
                lastKnownLocation = null;
            }
            if (lastKnownLocation != null || i == 1) {
                lastKnownLocation2 = lastKnownLocation;
            } else {
                LocationManager locationManager2 = b;
                if (locationManager2 != null) {
                    com.dev47apps.obsdroidcam.N.m18273ixm(locationManager2);
                    List<String> providers = locationManager2.getProviders(true);
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(providers, "getProviders(...)");
                    int size = providers.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i3 = size - 1;
                            String str = providers.get(size);
                            try {
                                LocationManager locationManager3 = b;
                                if (locationManager3 != null && locationManager3.isProviderEnabled(str)) {
                                    try {
                                        lastKnownLocation2 = locationManager3.getLastKnownLocation(str);
                                    } catch (SecurityException unused2) {
                                    }
                                    if (lastKnownLocation2 != null) {
                                        break;
                                    }
                                    if (i3 < 0) {
                                        break;
                                        break;
                                    }
                                    size = i3;
                                } else {
                                    if (i3 < 0) {
                                        break;
                                    }
                                    size = i3;
                                }
                            } catch (Exception unused3) {
                            }
                        }
                    }
                }
            }
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(e, "TAG");
        return lastKnownLocation2;
    }

    public static HashMap a(Location location, boolean z, Location location2) {
        HashMap map = new HashMap();
        Context context = AbstractC2757fj.a;
        if (context != null) {
            if (location != null) {
                if (location.getTime() > 0) {
                    map.put("u-ll-ts", Long.valueOf(location.getTime()));
                }
                map.put("u-latlong-accu", a(location));
                map.put("sdk-collected", Integer.valueOf(z ? 1 : 0));
            }
            Hh hh = AbstractC3223xj.a;
            if (AbstractC2757fj.b() == null || AbstractC3223xj.a().getLocationEnabled()) {
                map.put("loc-allowed", Integer.valueOf(e() ? 1 : 0));
            }
            if (location2 != null) {
                map.put("u-latlong-accu-fine", a(location2));
                map.put("u-ll-ts-fine", Long.valueOf(location2.getTime()));
            }
            if (e() && d()) {
                if (AbstractC2625ag.a(context, "android.permission.ACCESS_COARSE_LOCATION")) {
                    map.put("loc-granularity", "coarse");
                }
            } else {
                map.put("loc-granularity", "none");
                return map;
            }
        }
        return map;
    }

    public static String a(Location location) {
        return location.getLatitude() + "," + location.getLongitude() + "," + ((int) location.getAccuracy());
    }
}
