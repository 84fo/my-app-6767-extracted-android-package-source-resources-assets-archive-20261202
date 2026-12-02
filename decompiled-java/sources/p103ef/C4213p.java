package p103ef;

import cf.C1602f0;
import cf.EnumC1622p0;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import p131ff.C5193e;
import re.C10680b0;
import re.C10695j;
import re.InterfaceC10678a0;
import ye.C13208e0;
import ye.C13222l0;
import ye.C13229p;
import ye.C13236s0;

/* JADX INFO: renamed from: ef.p */
/* JADX INFO: loaded from: classes2.dex */
public final class C4213p implements InterfaceC10678a0 {

    /* JADX INFO: renamed from: a */
    public final InterfaceC10678a0 f17318a;

    /* JADX INFO: renamed from: b */
    public final byte[] f17319b;

    /* JADX INFO: renamed from: c */
    public final byte[] f17320c;

    /* JADX INFO: renamed from: ef.p$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17321a;

        static {
            int[] iArr = new int[EnumC1622p0.values().length];
            f17321a = iArr;
            try {
                iArr[EnumC1622p0.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17321a[EnumC1622p0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17321a[EnumC1622p0.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17321a[EnumC1622p0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public C4213p(InterfaceC10678a0 interfaceC10678a0, byte[] bArr, byte[] bArr2) {
        this.f17318a = interfaceC10678a0;
        this.f17319b = bArr;
        this.f17320c = bArr2;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10678a0 m20730b(C13229p c13229p) throws GeneralSecurityException {
        C13222l0 c13222l0M50597b = c13229p.m50597b(C10695j.m42114a());
        return new C4213p((InterfaceC10678a0) C10680b0.m42092c(C1602f0.m8507h0().m8515F(c13222l0M50597b.m50574f()).m8516G(c13222l0M50597b.m50575g()).m8514D(c13222l0M50597b.m50572d()).build(), InterfaceC10678a0.class), m20732d(c13222l0M50597b), m20731c(c13222l0M50597b));
    }

    /* JADX INFO: renamed from: c */
    public static byte[] m20731c(C13222l0 c13222l0) {
        return c13222l0.m50573e().equals(EnumC1622p0.LEGACY) ? new byte[]{0} : new byte[0];
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m20732d(C13222l0 c13222l0) throws GeneralSecurityException {
        int i10 = a.f17321a[c13222l0.m50573e().ordinal()];
        if (i10 == 1 || i10 == 2) {
            return C13208e0.m50461a(c13222l0.m50571c().intValue()).m26155d();
        }
        if (i10 == 3) {
            return C13208e0.m50462b(c13222l0.m50571c().intValue()).m26155d();
        }
        if (i10 == 4) {
            return C13208e0.f48385a.m26155d();
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }

    @Override // re.InterfaceC10678a0
    /* JADX INFO: renamed from: a */
    public void mo19452a(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f17319b;
        if (bArr3.length == 0 && this.f17320c.length == 0) {
            this.f17318a.mo19452a(bArr, bArr2);
            return;
        }
        if (!C13236s0.m50630e(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
        }
        byte[] bArr4 = this.f17320c;
        if (bArr4.length != 0) {
            bArr2 = C5193e.m24147a(bArr2, bArr4);
        }
        this.f17318a.mo19452a(Arrays.copyOfRange(bArr, this.f17319b.length, bArr.length), bArr2);
    }
}
