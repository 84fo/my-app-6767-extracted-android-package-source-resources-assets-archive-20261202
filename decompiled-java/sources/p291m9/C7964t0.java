package p291m9;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.MlKitException;
import p242k9.C7038b;
import p268l9.C7481b;
import p329o9.AbstractC9132d;
import p329o9.C9141g;
import p329o9.C9168p;
import p329o9.C9180t;
import p329o9.C9183u;
import p501v9.C11996b;

/* JADX INFO: renamed from: m9.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7964t0 implements OnCompleteListener {

    /* JADX INFO: renamed from: a */
    public final C7921f f30008a;

    /* JADX INFO: renamed from: b */
    public final int f30009b;

    /* JADX INFO: renamed from: c */
    public final C7909b f30010c;

    /* JADX INFO: renamed from: d */
    public final long f30011d;

    /* JADX INFO: renamed from: e */
    public final long f30012e;

    public C7964t0(C7921f c7921f, int i10, C7909b c7909b, long j10, long j11, String str, String str2) {
        this.f30008a = c7921f;
        this.f30009b = i10;
        this.f30010c = c7909b;
        this.f30011d = j10;
        this.f30012e = j11;
    }

    /* JADX INFO: renamed from: a */
    public static C7964t0 m32584a(C7921f c7921f, int i10, C7909b c7909b) {
        boolean zM37527D3;
        if (!c7921f.m32465e()) {
            return null;
        }
        C9183u c9183uM37520a = C9180t.m37519b().m37520a();
        if (c9183uM37520a == null) {
            zM37527D3 = true;
        } else {
            if (!c9183uM37520a.m37526C3()) {
                return null;
            }
            zM37527D3 = c9183uM37520a.m37527D3();
            C7934j0 c7934j0M32472t = c7921f.m32472t(c7909b);
            if (c7934j0M32472t != null) {
                if (!(c7934j0M32472t.m32538t() instanceof AbstractC9132d)) {
                    return null;
                }
                AbstractC9132d abstractC9132d = (AbstractC9132d) c7934j0M32472t.m32538t();
                if (abstractC9132d.hasConnectionInfo() && !abstractC9132d.isConnecting()) {
                    C9141g c9141gM32585b = m32585b(c7934j0M32472t, abstractC9132d, i10);
                    if (c9141gM32585b == null) {
                        return null;
                    }
                    c7934j0M32472t.m32512E();
                    zM37527D3 = c9141gM32585b.m37438E3();
                }
            }
        }
        return new C7964t0(c7921f, i10, c7909b, zM37527D3 ? System.currentTimeMillis() : 0L, zM37527D3 ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    /* JADX INFO: renamed from: b */
    public static C9141g m32585b(C7934j0 c7934j0, AbstractC9132d abstractC9132d, int i10) {
        int[] iArrM37435B3;
        int[] iArrM37436C3;
        C9141g telemetryConfiguration = abstractC9132d.getTelemetryConfiguration();
        if (telemetryConfiguration == null || !telemetryConfiguration.m37437D3() || ((iArrM37435B3 = telemetryConfiguration.m37435B3()) != null ? !C11996b.m46528a(iArrM37435B3, i10) : !((iArrM37436C3 = telemetryConfiguration.m37436C3()) == null || !C11996b.m46528a(iArrM37436C3, i10))) || c7934j0.m32536q() >= telemetryConfiguration.m37434A3()) {
            return null;
        }
        return telemetryConfiguration;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a A[PHI: r9
      0x009a: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x0098, B:44:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(@NonNull Task task) {
        C7934j0 c7934j0M32472t;
        int iM37528E3;
        int i10;
        int i11;
        int iM29526B3;
        long j10;
        long j11;
        if (this.f30008a.m32465e()) {
            C9183u c9183uM37520a = C9180t.m37519b().m37520a();
            if ((c9183uM37520a == null || c9183uM37520a.m37526C3()) && (c7934j0M32472t = this.f30008a.m32472t(this.f30010c)) != null && (c7934j0M32472t.m32538t() instanceof AbstractC9132d)) {
                AbstractC9132d abstractC9132d = (AbstractC9132d) c7934j0M32472t.m32538t();
                int i12 = 0;
                boolean zM37527D3 = this.f30011d > 0;
                int gCoreServiceId = abstractC9132d.getGCoreServiceId();
                int iM9746C3 = 100;
                if (c9183uM37520a != null) {
                    zM37527D3 &= c9183uM37520a.m37527D3();
                    int iM37524A3 = c9183uM37520a.m37524A3();
                    int iM37525B3 = c9183uM37520a.m37525B3();
                    iM37528E3 = c9183uM37520a.m37528E3();
                    if (abstractC9132d.hasConnectionInfo() && !abstractC9132d.isConnecting()) {
                        C9141g c9141gM32585b = m32585b(c7934j0M32472t, abstractC9132d, this.f30009b);
                        if (c9141gM32585b == null) {
                            return;
                        }
                        boolean z10 = c9141gM32585b.m37438E3() && this.f30011d > 0;
                        iM37525B3 = c9141gM32585b.m37434A3();
                        zM37527D3 = z10;
                    }
                    i11 = iM37524A3;
                    i10 = iM37525B3;
                } else {
                    iM37528E3 = 0;
                    i10 = 100;
                    i11 = 5000;
                }
                C7921f c7921f = this.f30008a;
                int iElapsedRealtime = -1;
                if (task.isSuccessful()) {
                    iM29526B3 = 0;
                } else if (task.mo12268l()) {
                    i12 = iM9746C3;
                    iM29526B3 = -1;
                } else {
                    Exception exception = task.getException();
                    if (exception instanceof C7481b) {
                        Status statusM31187a = ((C7481b) exception).m31187a();
                        iM9746C3 = statusM31187a.m9746C3();
                        C7038b c7038bM9744A3 = statusM31187a.m9744A3();
                        if (c7038bM9744A3 == null) {
                            i12 = iM9746C3;
                            iM29526B3 = -1;
                        } else {
                            iM29526B3 = c7038bM9744A3.m29526B3();
                            i12 = iM9746C3;
                        }
                    } else {
                        i12 = MlKitException.NOT_ENOUGH_SPACE;
                        iM29526B3 = -1;
                    }
                }
                if (zM37527D3) {
                    long j12 = this.f30011d;
                    long j13 = this.f30012e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j13);
                    j11 = jCurrentTimeMillis;
                    j10 = j12;
                } else {
                    j10 = 0;
                    j11 = 0;
                }
                c7921f.m32459G(new C9168p(this.f30009b, i12, iM29526B3, j10, j11, null, null, gCoreServiceId, iElapsedRealtime), iM37528E3, i11, i10);
            }
        }
    }
}
