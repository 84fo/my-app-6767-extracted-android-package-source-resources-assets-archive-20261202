package p297n0;

import java.util.Collection;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import p144g0.C5555r1;

/* JADX INFO: renamed from: n0.q1 */
/* JADX INFO: loaded from: classes.dex */
public class C8531q1 {

    /* JADX INFO: renamed from: a */
    public static final Set<EnumC8440a0> f32609a = Collections.unmodifiableSet(EnumSet.of(EnumC8440a0.PASSIVE_FOCUSED, EnumC8440a0.PASSIVE_NOT_FOCUSED, EnumC8440a0.LOCKED_FOCUSED, EnumC8440a0.LOCKED_NOT_FOCUSED));

    /* JADX INFO: renamed from: b */
    public static final Set<EnumC8452c0> f32610b = Collections.unmodifiableSet(EnumSet.of(EnumC8452c0.CONVERGED, EnumC8452c0.UNKNOWN));

    /* JADX INFO: renamed from: c */
    public static final Set<EnumC8569y> f32611c;

    /* JADX INFO: renamed from: d */
    public static final Set<EnumC8569y> f32612d;

    static {
        EnumC8569y enumC8569y = EnumC8569y.CONVERGED;
        EnumC8569y enumC8569y2 = EnumC8569y.FLASH_REQUIRED;
        EnumC8569y enumC8569y3 = EnumC8569y.UNKNOWN;
        Set<EnumC8569y> setUnmodifiableSet = Collections.unmodifiableSet(EnumSet.of(enumC8569y, enumC8569y2, enumC8569y3));
        f32611c = setUnmodifiableSet;
        EnumSet enumSetCopyOf = EnumSet.copyOf((Collection) setUnmodifiableSet);
        enumSetCopyOf.remove(enumC8569y2);
        enumSetCopyOf.remove(enumC8569y3);
        f32612d = Collections.unmodifiableSet(enumSetCopyOf);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m35088a(InterfaceC8464e0 interfaceC8464e0, boolean z10) {
        boolean z11 = interfaceC8464e0.mo6192i() == EnumC8574z.OFF || f32609a.contains(interfaceC8464e0.mo6190g());
        boolean z12 = interfaceC8464e0.mo6189f() == EnumC8564x.OFF;
        boolean z13 = !z10 ? !(z12 || f32611c.contains(interfaceC8464e0.mo6193j())) : !(z12 || f32612d.contains(interfaceC8464e0.mo6193j()));
        boolean z14 = interfaceC8464e0.mo6188d() == EnumC8446b0.OFF || f32610b.contains(interfaceC8464e0.mo6191h());
        C5555r1.m25289a("ConvergenceUtils", "checkCaptureResult, AE=" + interfaceC8464e0.mo6193j() + " AF =" + interfaceC8464e0.mo6190g() + " AWB=" + interfaceC8464e0.mo6191h());
        return z11 && z13 && z14;
    }
}
