package ye;

import cf.C1602f0;
import cf.EnumC1622p0;
import java.security.GeneralSecurityException;
import re.AbstractC10697l;
import re.C10684d0;

/* JADX INFO: renamed from: ye.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C13229p extends AbstractC10697l {

    /* JADX INFO: renamed from: a */
    public final C13222l0 f48475a;

    /* JADX INFO: renamed from: ye.p$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f48476a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f48477b;

        static {
            int[] iArr = new int[C1602f0.c.values().length];
            f48477b = iArr;
            try {
                iArr[C1602f0.c.SYMMETRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f48477b[C1602f0.c.ASYMMETRIC_PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[EnumC1622p0.values().length];
            f48476a = iArr2;
            try {
                iArr2[EnumC1622p0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f48476a[EnumC1622p0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f48476a[EnumC1622p0.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f48476a[EnumC1622p0.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public C13229p(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        m50596c(c13222l0, c10684d0);
        this.f48475a = c13222l0;
    }

    /* JADX INFO: renamed from: c */
    public static void m50596c(C13222l0 c13222l0, C10684d0 c10684d0) throws GeneralSecurityException {
        int i10 = a.f48477b[c13222l0.m50572d().ordinal()];
        if (i10 == 1 || i10 == 2) {
            C10684d0.m42102b(c10684d0);
        }
    }

    @Override // re.AbstractC10697l
    /* JADX INFO: renamed from: a */
    public Integer mo19409a() {
        return this.f48475a.m50571c();
    }

    /* JADX INFO: renamed from: b */
    public C13222l0 m50597b(C10684d0 c10684d0) throws GeneralSecurityException {
        m50596c(this.f48475a, c10684d0);
        return this.f48475a;
    }
}
