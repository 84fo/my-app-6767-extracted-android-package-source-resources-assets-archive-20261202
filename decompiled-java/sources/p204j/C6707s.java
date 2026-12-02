package p204j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Calendar;
import p261l2.C7423g;

/* JADX INFO: renamed from: j.s */
/* JADX INFO: loaded from: classes.dex */
public class C6707s {

    /* JADX INFO: renamed from: d */
    public static C6707s f25826d;

    /* JADX INFO: renamed from: a */
    public final Context f25827a;

    /* JADX INFO: renamed from: b */
    public final LocationManager f25828b;

    /* JADX INFO: renamed from: c */
    public final a f25829c = new a();

    /* JADX INFO: renamed from: j.s$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public boolean f25830a;

        /* JADX INFO: renamed from: b */
        public long f25831b;
    }

    public C6707s(@NonNull Context context, @NonNull LocationManager locationManager) {
        this.f25827a = context;
        this.f25828b = locationManager;
    }

    /* JADX INFO: renamed from: a */
    public static C6707s m28487a(@NonNull Context context) {
        if (f25826d == null) {
            Context applicationContext = context.getApplicationContext();
            f25826d = new C6707s(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
        }
        return f25826d;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: b */
    public final Location m28488b() {
        Location locationM28489c = C7423g.m31017b(this.f25827a, "android.permission.ACCESS_COARSE_LOCATION") == 0 ? m28489c("network") : null;
        Location locationM28489c2 = C7423g.m31017b(this.f25827a, "android.permission.ACCESS_FINE_LOCATION") == 0 ? m28489c("gps") : null;
        if (locationM28489c2 == null || locationM28489c == null) {
            return locationM28489c2 != null ? locationM28489c2 : locationM28489c;
        }
        return locationM28489c2.getTime() > locationM28489c.getTime() ? locationM28489c2 : locationM28489c;
    }

    /* JADX INFO: renamed from: c */
    public final Location m28489c(String str) {
        try {
            if (this.f25828b.isProviderEnabled(str)) {
                return this.f25828b.getLastKnownLocation(str);
            }
            return null;
        } catch (Exception e10) {
            Log.d("TwilightManager", "Failed to get last known location", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m28490d() {
        a aVar = this.f25829c;
        if (m28491e()) {
            return aVar.f25830a;
        }
        Location locationM28488b = m28488b();
        if (locationM28488b != null) {
            m28492f(locationM28488b);
            return aVar.f25830a;
        }
        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
        int i10 = Calendar.getInstance().get(11);
        return i10 < 6 || i10 >= 22;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m28491e() {
        return this.f25829c.f25831b > System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: f */
    public final void m28492f(@NonNull Location location) {
        long j10;
        a aVar = this.f25829c;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C6706r c6706rM28485b = C6706r.m28485b();
        c6706rM28485b.m28486a(jCurrentTimeMillis - 86400000, location.getLatitude(), location.getLongitude());
        c6706rM28485b.m28486a(jCurrentTimeMillis, location.getLatitude(), location.getLongitude());
        boolean z10 = c6706rM28485b.f25825c == 1;
        long j11 = c6706rM28485b.f25824b;
        long j12 = c6706rM28485b.f25823a;
        c6706rM28485b.m28486a(jCurrentTimeMillis + 86400000, location.getLatitude(), location.getLongitude());
        long j13 = c6706rM28485b.f25824b;
        if (j11 == -1 || j12 == -1) {
            j10 = jCurrentTimeMillis + 43200000;
        } else {
            if (jCurrentTimeMillis > j12) {
                j11 = j13;
            } else if (jCurrentTimeMillis > j11) {
                j11 = j12;
            }
            j10 = j11 + 60000;
        }
        aVar.f25830a = z10;
        aVar.f25831b = j10;
    }
}
