package p321o1;

import android.os.Build;
import androidx.camera.video.internal.compat.quirk.CameraUseInconsistentTimebaseQuirk;
import com.github.luben.zstd.BuildConfig;
import p144g0.C5555r1;
import p283m1.InterfaceC7836o1;
import p297n0.EnumC8444a4;

/* JADX INFO: renamed from: o1.h */
/* JADX INFO: loaded from: classes.dex */
public class C9082h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7836o1 f34570a;

    /* JADX INFO: renamed from: b */
    public final EnumC8444a4 f34571b;

    /* JADX INFO: renamed from: c */
    public final CameraUseInconsistentTimebaseQuirk f34572c;

    /* JADX INFO: renamed from: d */
    public long f34573d = -1;

    /* JADX INFO: renamed from: e */
    public EnumC8444a4 f34574e;

    /* JADX INFO: renamed from: o1.h$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f34575a;

        static {
            int[] iArr = new int[EnumC8444a4.values().length];
            f34575a = iArr;
            try {
                iArr[EnumC8444a4.REALTIME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f34575a[EnumC8444a4.UPTIME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C9082h(InterfaceC7836o1 interfaceC7836o1, EnumC8444a4 enumC8444a4, CameraUseInconsistentTimebaseQuirk cameraUseInconsistentTimebaseQuirk) {
        this.f34570a = interfaceC7836o1;
        this.f34571b = enumC8444a4;
        this.f34572c = cameraUseInconsistentTimebaseQuirk;
    }

    /* JADX INFO: renamed from: a */
    public final long m37125a() {
        long j10 = Long.MAX_VALUE;
        long j11 = 0;
        for (int i10 = 0; i10 < 3; i10++) {
            long jMo32240b = this.f34570a.mo32240b();
            long jMo32239a = this.f34570a.mo32239a();
            long jMo32240b2 = this.f34570a.mo32240b();
            long j12 = jMo32240b2 - jMo32240b;
            if (i10 == 0 || j12 < j10) {
                j11 = jMo32239a - ((jMo32240b + jMo32240b2) >> 1);
                j10 = j12;
            }
        }
        return Math.max(0L, j11);
    }

    /* JADX INFO: renamed from: b */
    public long m37126b(long j10) {
        if (this.f34574e == null) {
            this.f34574e = m37129e(j10);
        }
        int i10 = a.f34575a[this.f34574e.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                return j10;
            }
            throw new AssertionError("Unknown timebase: " + this.f34574e);
        }
        if (this.f34573d == -1) {
            this.f34573d = m37125a();
            C5555r1.m25289a("VideoTimebaseConverter", "mUptimeToRealtimeOffsetUs = " + this.f34573d);
        }
        return j10 - this.f34573d;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m37127c() {
        return this.f34570a.mo32239a() - this.f34570a.mo32240b() > 3000000;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m37128d(long j10) {
        return Math.abs(j10 - this.f34570a.mo32239a()) < Math.abs(j10 - this.f34570a.mo32240b());
    }

    /* JADX INFO: renamed from: e */
    public final EnumC8444a4 m37129e(long j10) {
        boolean z10;
        String str;
        if (this.f34572c != null) {
            C5555r1.m25300l("VideoTimebaseConverter", "CameraUseInconsistentTimebaseQuirk is enabled");
            z10 = false;
        } else {
            if (!m37127c()) {
                return this.f34571b;
            }
            z10 = true;
        }
        EnumC8444a4 enumC8444a4 = m37128d(j10) ? EnumC8444a4.REALTIME : EnumC8444a4.UPTIME;
        if (!z10 || enumC8444a4 == this.f34571b) {
            C5555r1.m25289a("VideoTimebaseConverter", "Detect input timebase = " + enumC8444a4);
            return enumC8444a4;
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 31) {
            str = ", SOC: " + Build.SOC_MODEL;
        } else {
            str = BuildConfig.FLAVOR;
        }
        C5555r1.m25291c("VideoTimebaseConverter", String.format("Detected camera timebase inconsistent. Please file an issue at https://issuetracker.google.com/issues/new?component=618491&template=1257717 with this error message [Manufacturer: %s, Model: %s, Hardware: %s, API Level: %d%s].\nCamera timebase is inconsistent. The timebase reported by the camera is %s, but the actual timebase contained in the frame is detected as %s.", Build.MANUFACTURER, Build.MODEL, Build.HARDWARE, Integer.valueOf(i10), str, this.f34571b, enumC8444a4));
        return enumC8444a4;
    }
}
