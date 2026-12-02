package p128fb;

import com.google.android.apps.common.proguard.SideEffectFree;
import java.util.Set;

/* JADX INFO: renamed from: fb.y */
/* JADX INFO: loaded from: classes.dex */
public final class C5143y {

    /* JADX INFO: renamed from: a */
    public final String f20441a;

    /* JADX INFO: renamed from: b */
    public final Set f20442b;

    /* JADX INFO: renamed from: c */
    public final boolean f20443c;

    public C5143y(String str, Set set, boolean z10, boolean z11, boolean z12, boolean z13, boolean z14) {
        this.f20441a = "com.google.android.gms.fido";
        this.f20442b = set;
        this.f20443c = z13;
    }

    @SideEffectFree
    /* JADX INFO: renamed from: a */
    public final C5095q m24038a(String str, long j10) {
        final Class<Long> cls = Long.class;
        return new C5095q(this.f20441a, str, Long.valueOf(j10), new C5065l(false, false, false, this.f20443c, false, this.f20442b, new InterfaceC5137x() { // from class: fb.v
        }, new InterfaceC5137x(cls) { // from class: fb.w
        }), true);
    }

    @SideEffectFree
    /* JADX INFO: renamed from: b */
    public final C5095q m24039b(String str, String str2) {
        final Class<String> cls = String.class;
        return new C5095q(this.f20441a, str, str2, new C5065l(false, false, false, this.f20443c, false, this.f20442b, new InterfaceC5137x() { // from class: fb.t
        }, new InterfaceC5137x(cls) { // from class: fb.u
        }), true);
    }

    @SideEffectFree
    /* JADX INFO: renamed from: c */
    public final C5095q m24040c(String str, boolean z10) {
        Boolean boolValueOf = Boolean.valueOf(z10);
        final Class<Boolean> cls = Boolean.class;
        return new C5095q(this.f20441a, str, boolValueOf, new C5065l(false, false, false, this.f20443c, false, this.f20442b, new InterfaceC5137x() { // from class: fb.r
        }, new InterfaceC5137x(cls) { // from class: fb.s
        }), true);
    }

    /* JADX INFO: renamed from: d */
    public final C5143y m24041d() {
        return new C5143y(this.f20441a, this.f20442b, false, false, false, true, false);
    }

    /* JADX INFO: renamed from: e */
    public final C5143y m24042e(Set set) {
        return new C5143y(this.f20441a, set, false, false, false, this.f20443c, false);
    }

    public C5143y(String str) {
        this("com.google.android.gms.fido", AbstractC5043h1.m23927l(), false, false, false, false, false);
    }
}
