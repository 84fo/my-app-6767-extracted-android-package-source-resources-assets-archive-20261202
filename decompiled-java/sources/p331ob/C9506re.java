package p331ob;

import com.google.android.gms.internal.measurement.C1908e7;
import com.google.android.gms.internal.measurement.C2166s6;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import p329o9.C9177s;

/* JADX INFO: renamed from: ob.re */
/* JADX INFO: loaded from: classes.dex */
public final class C9506re {

    /* JADX INFO: renamed from: a */
    public C1908e7 f35894a;

    /* JADX INFO: renamed from: b */
    public List f35895b;

    /* JADX INFO: renamed from: c */
    public List f35896c;

    /* JADX INFO: renamed from: d */
    public long f35897d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ C9570ve f35898e;

    public /* synthetic */ C9506re(C9570ve c9570ve, byte[] bArr) {
        Objects.requireNonNull(c9570ve);
        this.f35898e = c9570ve;
    }

    /* JADX INFO: renamed from: b */
    public static final long m38170b(C2166s6 c2166s6) {
        return ((c2166s6.m11173K() / 1000) / 60) / 60;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m38171a(long j10, C2166s6 c2166s6) {
        C9177s.m37507l(c2166s6);
        if (this.f35896c == null) {
            this.f35896c = new ArrayList();
        }
        if (this.f35895b == null) {
            this.f35895b = new ArrayList();
        }
        if (!this.f35896c.isEmpty() && m38170b((C2166s6) this.f35896c.get(0)) != m38170b(c2166s6)) {
            return false;
        }
        long jMo10776a = this.f35897d + ((long) c2166s6.mo10776a());
        C9570ve c9570ve = this.f35898e;
        if (!c9570ve.m38312B0().m38036H(null, C9277e5.f35231e1)) {
            c9570ve.m38312B0();
            if (jMo10776a >= C9406m.m38025o()) {
                return false;
            }
        } else if (!this.f35896c.isEmpty()) {
            c9570ve.m38312B0();
            if (jMo10776a >= C9406m.m38025o()) {
                return false;
            }
        }
        this.f35897d = jMo10776a;
        this.f35896c.add(c2166s6);
        this.f35895b.add(Long.valueOf(j10));
        int size = this.f35896c.size();
        c9570ve.m38312B0();
        return size < Math.max(1, ((Integer) C9277e5.f35247k.m37699b(null)).intValue());
    }
}
