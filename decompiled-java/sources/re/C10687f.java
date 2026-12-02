package re;

import cf.C1610j0;
import cf.EnumC1622p0;
import java.security.GeneralSecurityException;
import ye.C13208e0;

/* JADX INFO: renamed from: re.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C10687f {

    /* JADX INFO: renamed from: a */
    public static final byte[] f39701a = new byte[0];

    /* JADX INFO: renamed from: re.f$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39702a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f39702a = iArr;
            try {
                iArr[EnumC1622p0.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f39702a[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f39702a[EnumC1622p0.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f39702a[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m42103a(C1610j0.c cVar) throws GeneralSecurityException {
        int i10 = a.f39702a[cVar.m8605g0().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return C13208e0.m50461a(cVar.m8604f0()).m26155d();
        }
        if (i10 == 3) {
            return C13208e0.m50462b(cVar.m8604f0()).m26155d();
        }
        if (i10 == 4) {
            return f39701a;
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }
}
