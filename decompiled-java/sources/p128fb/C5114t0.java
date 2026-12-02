package p128fb;

import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: renamed from: fb.t0 */
/* JADX INFO: loaded from: classes.dex */
public final class C5114t0 implements Serializable, InterfaceC5096q0 {

    /* JADX INFO: renamed from: a */
    public final Object f20409a;

    public C5114t0(Object obj) {
        this.f20409a = obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C5114t0) {
            return C5066l0.m23970a(this.f20409a, ((C5114t0) obj).f20409a);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20409a});
    }

    public final String toString() {
        return "Suppliers.ofInstance(" + this.f20409a.toString() + ")";
    }

    @Override // p128fb.InterfaceC5096q0
    public final Object zza() {
        return this.f20409a;
    }
}
