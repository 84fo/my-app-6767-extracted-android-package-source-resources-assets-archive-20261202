package p502vd;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import com.google.android.gms.tasks.Task;
import ge.AbstractBinderC5896k0;
import ge.C5885f;
import ge.C5888g0;
import ge.C5914t0;
import ge.InterfaceC5876a1;
import java.util.ArrayList;
import p457tb.C11292k;

/* JADX INFO: renamed from: vd.n0 */
/* JADX INFO: loaded from: classes2.dex */
public final class C12066n0 {

    /* JADX INFO: renamed from: a */
    public final C5914t0 f44093a;

    /* JADX INFO: renamed from: b */
    public final String f44094b;

    /* JADX INFO: renamed from: c */
    public final C11292k f44095c;

    /* JADX INFO: renamed from: d */
    public final C12083t f44096d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12037d1 f44097e;

    /* JADX INFO: renamed from: f */
    public final C5885f f44098f;

    public C12066n0(Context context, C5914t0 c5914t0, C12083t c12083t, InterfaceC12037d1 interfaceC12037d1) {
        C11292k c11292k = new C11292k();
        this.f44095c = c11292k;
        this.f44094b = context.getPackageName();
        this.f44093a = c5914t0;
        this.f44096d = c12083t;
        this.f44097e = interfaceC12037d1;
        C5885f c5885f = new C5885f(context, c5914t0, "ExpressIntegrityService", C12069o0.f44103a, new InterfaceC5876a1() { // from class: vd.e0
            @Override // ge.InterfaceC5876a1
            /* JADX INFO: renamed from: a */
            public final Object mo26075a(IBinder iBinder) {
                return AbstractBinderC5896k0.m26118s2(iBinder);
            }
        }, null);
        this.f44098f = c5885f;
        c5885f.m26096c().post(new C12042f0(this, c11292k, context));
    }

    /* JADX INFO: renamed from: a */
    public static /* bridge */ /* synthetic */ Bundle m46629a(C12066n0 c12066n0, InterfaceC12032c.d dVar, long j10, long j11, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c12066n0.f44094b);
        bundle.putLong("cloud.prj", j10);
        bundle.putString("nonce", dVar.mo46600b());
        bundle.putLong("warm.up.sid", j11);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        bundle.putIntegerArrayList("request.verdict.opt.out", new ArrayList<>(dVar.mo46601c()));
        ArrayList arrayList = new ArrayList();
        C5888g0.m26107b(5, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(C5888g0.m26106a(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public static /* bridge */ /* synthetic */ Bundle m46630b(C12066n0 c12066n0, long j10, int i10) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c12066n0.f44094b);
        bundle.putLong("cloud.prj", j10);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        bundle.putInt("webview.request.mode", 0);
        ArrayList arrayList = new ArrayList();
        C5888g0.m26107b(4, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(C5888g0.m26106a(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: i */
    public static /* bridge */ /* synthetic */ boolean m46635i(C12066n0 c12066n0, int i10) {
        return c12066n0.f44095c.m44262a().isSuccessful() && ((Integer) c12066n0.f44095c.m44262a().getResult()).intValue() < 83420000;
    }

    /* JADX INFO: renamed from: j */
    public static /* bridge */ /* synthetic */ boolean m46636j(C12066n0 c12066n0) {
        return c12066n0.f44095c.m44262a().isSuccessful() && ((Integer) c12066n0.f44095c.m44262a().getResult()).intValue() == 0;
    }

    /* JADX INFO: renamed from: c */
    public final Task m46637c(InterfaceC12032c.d dVar, long j10, long j11, int i10) {
        this.f44093a.m26146c("requestExpressIntegrityToken(%s)", Long.valueOf(j11));
        C11292k c11292k = new C11292k();
        this.f44098f.m26098t(new C12048h0(this, c11292k, 0, dVar, j10, j11, c11292k), c11292k);
        return c11292k.m44262a();
    }

    /* JADX INFO: renamed from: d */
    public final Task m46638d(long j10, int i10) {
        this.f44093a.m26146c("warmUpIntegrityToken(%s)", Long.valueOf(j10));
        C11292k c11292k = new C11292k();
        this.f44098f.m26098t(new C12045g0(this, c11292k, 0, j10, c11292k), c11292k);
        return c11292k.m44262a();
    }
}
