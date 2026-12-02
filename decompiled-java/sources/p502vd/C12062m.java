package p502vd;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.integrity.IntegrityTokenRequest;
import ge.AbstractBinderC5906p0;
import ge.C5885f;
import ge.C5888g0;
import ge.C5893j;
import ge.C5914t0;
import ge.InterfaceC5876a1;
import java.util.ArrayList;
import p457tb.C11292k;
import p457tb.C11296m;

/* JADX INFO: renamed from: vd.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C12062m {

    /* JADX INFO: renamed from: a */
    public final C5914t0 f44085a;

    /* JADX INFO: renamed from: b */
    public final String f44086b;

    /* JADX INFO: renamed from: c */
    public final Context f44087c;

    /* JADX INFO: renamed from: d */
    public final C12083t f44088d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC12037d1 f44089e;

    /* JADX INFO: renamed from: f */
    public final C5885f f44090f;

    public C12062m(Context context, C5914t0 c5914t0, C12083t c12083t, InterfaceC12037d1 interfaceC12037d1) {
        this.f44086b = context.getPackageName();
        this.f44085a = c5914t0;
        this.f44088d = c12083t;
        this.f44089e = interfaceC12037d1;
        this.f44087c = context;
        if (C5893j.m26114b(context)) {
            this.f44090f = new C5885f(context, c5914t0, "IntegrityService", C12065n.f44092a, new InterfaceC5876a1() { // from class: vd.i
                @Override // ge.InterfaceC5876a1
                /* JADX INFO: renamed from: a */
                public final Object mo26075a(IBinder iBinder) {
                    return AbstractBinderC5906p0.m26135s2(iBinder);
                }
            }, null);
        } else {
            c5914t0.m26144a("Phonesky is not installed.", new Object[0]);
            this.f44090f = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* bridge */ /* synthetic */ Bundle m46624a(C12062m c12062m, byte[] bArr, Long l10, Parcelable parcelable) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", c12062m.f44086b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 4);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l10 != null) {
            bundle.putLong("cloud.prj", l10.longValue());
        }
        if (parcelable != null) {
            bundle.putParcelable("network", parcelable);
        }
        ArrayList arrayList = new ArrayList();
        C5888g0.m26107b(3, arrayList);
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(C5888g0.m26106a(arrayList)));
        return bundle;
    }

    /* JADX INFO: renamed from: b */
    public final Task m46628b(IntegrityTokenRequest integrityTokenRequest) {
        if (this.f44090f == null) {
            return C11296m.m44271e(new C12026a(-2, null));
        }
        if (C5893j.m26113a(this.f44087c) < 82380000) {
            return C11296m.m44271e(new C12026a(-14, null));
        }
        try {
            byte[] bArrDecode = Base64.decode(integrityTokenRequest.mo13709b(), 10);
            Long lMo13708a = integrityTokenRequest.mo13708a();
            if (integrityTokenRequest instanceof C12074q) {
            }
            this.f44085a.m26146c("requestIntegrityToken(%s)", integrityTokenRequest);
            C11292k c11292k = new C11292k();
            this.f44090f.m26098t(new C12053j(this, c11292k, bArrDecode, lMo13708a, null, c11292k, integrityTokenRequest), c11292k);
            return c11292k.m44262a();
        } catch (IllegalArgumentException e10) {
            return C11296m.m44271e(new C12026a(-13, e10));
        }
    }
}
