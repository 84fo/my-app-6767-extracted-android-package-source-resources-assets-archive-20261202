package p331ob;

import com.google.android.gms.internal.measurement.C1878cf;
import com.google.android.gms.internal.measurement.C1924f4;
import com.google.android.gms.internal.measurement.C2037l4;
import com.google.android.gms.internal.measurement.C2221v7;
import java.util.Objects;

/* JADX INFO: renamed from: ob.d */
/* JADX INFO: loaded from: classes.dex */
public final class C9254d extends AbstractC9237c {

    /* JADX INFO: renamed from: g */
    public final C2037l4 f35102g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C9271e f35103h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9254d(C9271e c9271e, String str, int i10, C2037l4 c2037l4) {
        super(str, i10);
        Objects.requireNonNull(c9271e);
        this.f35103h = c9271e;
        this.f35102g = c2037l4;
    }

    @Override // p331ob.AbstractC9237c
    /* JADX INFO: renamed from: a */
    public final int mo37609a() {
        return this.f35102g.m10873G();
    }

    @Override // p331ob.AbstractC9237c
    /* JADX INFO: renamed from: b */
    public final boolean mo37610b() {
        return true;
    }

    @Override // p331ob.AbstractC9237c
    /* JADX INFO: renamed from: c */
    public final boolean mo37611c() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: k */
    public final boolean m37687k(Long l10, Long l11, C2221v7 c2221v7, boolean z10) {
        C1878cf.m10167a();
        C9397l7 c9397l7 = this.f35103h.f35744a;
        boolean zM38036H = c9397l7.m38018w().m38036H(this.f35058a, C9277e5.f35174E0);
        C2037l4 c2037l4 = this.f35102g;
        boolean zM10876J = c2037l4.m10876J();
        boolean zM10877K = c2037l4.m10877K();
        boolean zM10879M = c2037l4.m10879M();
        Object[] objArr = zM10876J || zM10877K || zM10879M;
        Boolean boolM37634e = null;
        boolM37634e = null;
        boolM37634e = null;
        boolM37634e = null;
        boolM37634e = null;
        if (z10 && objArr != true) {
            c9397l7.mo38001a().m37629w().m38563c("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", Integer.valueOf(this.f35059b), c2037l4.m10872F() ? Integer.valueOf(c2037l4.m10873G()) : null);
            return true;
        }
        C1924f4 c1924f4M10875I = c2037l4.m10875I();
        boolean zM10531K = c1924f4M10875I.m10531K();
        if (c2221v7.m11279K()) {
            if (c1924f4M10875I.m10528H()) {
                boolM37634e = AbstractC9237c.m37634e(AbstractC9237c.m37636g(c2221v7.m11280L(), c1924f4M10875I.m10529I()), zM10531K);
            } else {
                c9397l7.mo38001a().m37624r().m38562b("No number filter for long property. property", c9397l7.m37989D().m38208c(c2221v7.m11276H()));
            }
        } else if (c2221v7.m11283O()) {
            if (c1924f4M10875I.m10528H()) {
                boolM37634e = AbstractC9237c.m37634e(AbstractC9237c.m37637h(c2221v7.m11284P(), c1924f4M10875I.m10529I()), zM10531K);
            } else {
                c9397l7.mo38001a().m37624r().m38562b("No number filter for double property. property", c9397l7.m37989D().m38208c(c2221v7.m11276H()));
            }
        } else if (!c2221v7.m11277I()) {
            c9397l7.mo38001a().m37624r().m38562b("User property has no value, property", c9397l7.m37989D().m38208c(c2221v7.m11276H()));
        } else if (c1924f4M10875I.m10526F()) {
            boolM37634e = AbstractC9237c.m37634e(AbstractC9237c.m37635f(c2221v7.m11278J(), c1924f4M10875I.m10527G(), c9397l7.mo38001a()), zM10531K);
        } else if (!c1924f4M10875I.m10528H()) {
            c9397l7.mo38001a().m37624r().m38562b("No string or number filter defined. property", c9397l7.m37989D().m38208c(c2221v7.m11276H()));
        } else if (C9219af.m37575O(c2221v7.m11278J())) {
            boolM37634e = AbstractC9237c.m37634e(AbstractC9237c.m37638i(c2221v7.m11278J(), c1924f4M10875I.m10529I()), zM10531K);
        } else {
            c9397l7.mo38001a().m37624r().m38563c("Invalid user property value for Numeric number filter. property, value", c9397l7.m37989D().m38208c(c2221v7.m11276H()), c2221v7.m11278J());
        }
        c9397l7.mo38001a().m37629w().m38562b("Property filter result", boolM37634e == null ? "null" : boolM37634e);
        if (boolM37634e == null) {
            return false;
        }
        this.f35060c = Boolean.TRUE;
        if (zM10879M && !boolM37634e.booleanValue()) {
            return true;
        }
        if (!z10 || c2037l4.m10876J()) {
            this.f35061d = boolM37634e;
        }
        if (boolM37634e.booleanValue() && objArr != false && c2221v7.m11274F()) {
            long jM11275G = c2221v7.m11275G();
            if (l10 != null) {
                jM11275G = l10.longValue();
            }
            if (zM38036H && c2037l4.m10876J() && !c2037l4.m10877K() && l11 != null) {
                jM11275G = l11.longValue();
            }
            if (c2037l4.m10877K()) {
                this.f35063f = Long.valueOf(jM11275G);
            } else {
                this.f35062e = Long.valueOf(jM11275G);
            }
        }
        return true;
    }
}
