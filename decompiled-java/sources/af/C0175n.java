package af;

import cf.C1602f0;
import cf.EnumC1622p0;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p131ff.C5193e;
import re.C10695j;
import re.InterfaceC10708w;
import ye.C13208e0;
import ye.C13222l0;
import ye.C13228o0;
import ye.C13229p;

/* JADX INFO: renamed from: af.n */
/* JADX INFO: loaded from: classes2.dex */
public final class C0175n implements InterfaceC10708w {

    /* JADX INFO: renamed from: d */
    public static final byte[] f522d = {0};

    /* JADX INFO: renamed from: a */
    public final InterfaceC10708w f523a;

    /* JADX INFO: renamed from: b */
    public final EnumC1622p0 f524b;

    /* JADX INFO: renamed from: c */
    public final byte[] f525c;

    /* JADX INFO: renamed from: af.n$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f526a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f526a = iArr;
            try {
                iArr[EnumC1622p0.RAW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f526a[EnumC1622p0.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f526a[EnumC1622p0.CRUNCHY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f526a[EnumC1622p0.TINK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C0175n(InterfaceC10708w interfaceC10708w, EnumC1622p0 enumC1622p0, byte[] bArr) {
        this.f523a = interfaceC10708w;
        this.f524b = enumC1622p0;
        this.f525c = bArr;
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC10708w m502c(C13229p c13229p) throws GeneralSecurityException {
        byte[] bArrM26155d;
        C13222l0 c13222l0M50597b = c13229p.m50597b(C10695j.m42114a());
        InterfaceC10708w interfaceC10708w = (InterfaceC10708w) C13228o0.m50594d().m50595e(C1602f0.m8507h0().m8515F(c13222l0M50597b.m50574f()).m8516G(c13222l0M50597b.m50575g()).m8514D(c13222l0M50597b.m50572d()).build(), InterfaceC10708w.class);
        EnumC1622p0 enumC1622p0M50573e = c13222l0M50597b.m50573e();
        int i10 = a.f526a[enumC1622p0M50573e.ordinal()];
        if (i10 == 1) {
            bArrM26155d = C13208e0.f48385a.m26155d();
        } else if (i10 == 2 || i10 == 3) {
            bArrM26155d = C13208e0.m50461a(c13229p.mo19409a().intValue()).m26155d();
        } else {
            if (i10 != 4) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
            bArrM26155d = C13208e0.m50462b(c13229p.mo19409a().intValue()).m26155d();
        }
        return new C0175n(interfaceC10708w, enumC1622p0M50573e, bArrM26155d);
    }

    @Override // re.InterfaceC10708w
    /* JADX INFO: renamed from: a */
    public void mo503a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr.length < 10) {
            throw new GeneralSecurityException("tag too short");
        }
        if (this.f524b.equals(EnumC1622p0.LEGACY)) {
            bArr2 = C5193e.m24147a(bArr2, f522d);
        }
        byte[] bArr3 = new byte[0];
        if (!this.f524b.equals(EnumC1622p0.RAW)) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, 5);
            bArr = Arrays.copyOfRange(bArr, 5, bArr.length);
            bArr3 = bArrCopyOf;
        }
        if (!Arrays.equals(this.f525c, bArr3)) {
            throw new GeneralSecurityException("wrong prefix");
        }
        this.f523a.mo503a(bArr, bArr2);
    }

    @Override // re.InterfaceC10708w
    /* JADX INFO: renamed from: b */
    public byte[] mo504b(byte[] bArr) throws GeneralSecurityException {
        if (this.f524b.equals(EnumC1622p0.LEGACY)) {
            bArr = C5193e.m24147a(bArr, f522d);
        }
        return C5193e.m24147a(this.f525c, this.f523a.mo504b(bArr));
    }
}
