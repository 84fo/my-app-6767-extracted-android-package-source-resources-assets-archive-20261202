package p458te;

import cf.C1602f0;
import cf.EnumC1622p0;
import gf.C5927a;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p131ff.C5193e;
import re.C10695j;
import re.InterfaceC10677a;
import ye.C13208e0;
import ye.C13222l0;
import ye.C13228o0;
import ye.C13229p;
import ye.C13236s0;

/* JADX INFO: renamed from: te.j0 */
/* JADX INFO: loaded from: classes2.dex */
public class C11337j0 implements InterfaceC10677a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10677a f41729a;

    /* JADX INFO: renamed from: b */
    public final byte[] f41730b;

    /* JADX INFO: renamed from: te.j0$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41731a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f41731a = iArr;
            try {
                iArr[EnumC1622p0.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41731a[EnumC1622p0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f41731a[EnumC1622p0.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41731a[EnumC1622p0.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C11337j0(InterfaceC10677a interfaceC10677a, byte[] bArr) {
        this.f41729a = interfaceC10677a;
        if (bArr.length != 0 && bArr.length != 5) {
            throw new IllegalArgumentException("identifier has an invalid length");
        }
        this.f41730b = bArr;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10677a m44370c(InterfaceC10677a interfaceC10677a, C5927a c5927a) {
        return new C11337j0(interfaceC10677a, c5927a.m26155d());
    }

    /* JADX INFO: renamed from: d */
    public static InterfaceC10677a m44371d(C13229p c13229p) throws GeneralSecurityException {
        byte[] bArrM26155d;
        C13222l0 c13222l0M50597b = c13229p.m50597b(C10695j.m42114a());
        InterfaceC10677a interfaceC10677a = (InterfaceC10677a) C13228o0.m50594d().m50595e(C1602f0.m8507h0().m8515F(c13222l0M50597b.m50574f()).m8516G(c13222l0M50597b.m50575g()).m8514D(c13222l0M50597b.m50572d()).build(), InterfaceC10677a.class);
        EnumC1622p0 enumC1622p0M50573e = c13222l0M50597b.m50573e();
        int i10 = a.f41731a[enumC1622p0M50573e.ordinal()];
        if (i10 == 1) {
            bArrM26155d = C13208e0.f48385a.m26155d();
        } else if (i10 == 2 || i10 == 3) {
            bArrM26155d = C13208e0.m50461a(c13229p.mo19409a().intValue()).m26155d();
        } else {
            if (i10 != 4) {
                throw new GeneralSecurityException("unknown output prefix type " + enumC1622p0M50573e);
            }
            bArrM26155d = C13208e0.m50462b(c13229p.mo19409a().intValue()).m26155d();
        }
        return new C11337j0(interfaceC10677a, bArrM26155d);
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: a */
    public byte[] mo24131a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = this.f41730b;
        return bArr3.length == 0 ? this.f41729a.mo24131a(bArr, bArr2) : C5193e.m24147a(bArr3, this.f41729a.mo24131a(bArr, bArr2));
    }

    @Override // re.InterfaceC10677a
    /* JADX INFO: renamed from: b */
    public byte[] mo24132b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f41730b;
        if (bArr3.length == 0) {
            return this.f41729a.mo24132b(bArr, bArr2);
        }
        if (C13236s0.m50630e(bArr3, bArr)) {
            return this.f41729a.mo24132b(Arrays.copyOfRange(bArr, 5, bArr.length), bArr2);
        }
        throw new GeneralSecurityException("wrong prefix");
    }
}
