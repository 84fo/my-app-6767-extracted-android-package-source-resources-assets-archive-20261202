package ye;

import cf.EnumC1622p0;
import java.util.Objects;
import re.AbstractC10709x;

/* JADX INFO: renamed from: ye.q */
/* JADX INFO: loaded from: classes2.dex */
public final class C13231q extends AbstractC10709x {

    /* JADX INFO: renamed from: a */
    public final C13224m0 f48478a;

    /* JADX INFO: renamed from: ye.q$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48479a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f48479a = iArr;
            try {
                iArr[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48479a[EnumC1622p0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f48479a[EnumC1622p0.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f48479a[EnumC1622p0.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C13231q(C13224m0 c13224m0) {
        this.f48478a = c13224m0;
    }

    /* JADX INFO: renamed from: c */
    public static String m50598c(EnumC1622p0 enumC1622p0) {
        int i10 = a.f48479a[enumC1622p0.ordinal()];
        if (i10 == 1) {
            return "TINK";
        }
        if (i10 == 2) {
            return "LEGACY";
        }
        if (i10 != 3) {
            return i10 != 4 ? "UNKNOWN" : "CRUNCHY";
        }
        return "RAW";
    }

    @Override // re.AbstractC10709x
    /* JADX INFO: renamed from: a */
    public boolean mo19389a() {
        return this.f48478a.m50582d().m8549e0() != EnumC1622p0.RAW;
    }

    /* JADX INFO: renamed from: b */
    public C13224m0 m50599b() {
        return this.f48478a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C13231q)) {
            return false;
        }
        C13224m0 c13224m0 = ((C13231q) obj).f48478a;
        return this.f48478a.m50582d().m8549e0().equals(c13224m0.m50582d().m8549e0()) && this.f48478a.m50582d().m8550f0().equals(c13224m0.m50582d().m8550f0()) && this.f48478a.m50582d().m8551g0().equals(c13224m0.m50582d().m8551g0());
    }

    public int hashCode() {
        return Objects.hash(this.f48478a.m50582d(), this.f48478a.mo50570a());
    }

    public String toString() {
        return String.format("(typeUrl=%s, outputPrefixType=%s)", this.f48478a.m50582d().m8550f0(), m50598c(this.f48478a.m50582d().m8549e0()));
    }
}
