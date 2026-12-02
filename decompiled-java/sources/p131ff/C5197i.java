package p131ff;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import p075df.C3801i;
import p075df.C3803j;
import p530we.C12572b;
import re.C10695j;
import re.InterfaceC10711z;
import ye.C13207e;

/* JADX INFO: renamed from: ff.i */
/* JADX INFO: loaded from: classes2.dex */
public final class C5197i implements InterfaceC10711z {

    /* JADX INFO: renamed from: e */
    public static final C12572b.b f20598e = C12572b.b.f45920a;

    /* JADX INFO: renamed from: a */
    public final byte[] f20599a;

    /* JADX INFO: renamed from: b */
    public final byte[] f20600b;

    /* JADX INFO: renamed from: c */
    public final byte[] f20601c;

    /* JADX INFO: renamed from: d */
    public final byte[] f20602d;

    /* JADX INFO: renamed from: ff.i$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final byte[] f20603a;

        /* JADX INFO: renamed from: b */
        public final byte[] f20604b;

        public a(byte[] bArr, byte[] bArr2) {
            this.f20603a = bArr;
            this.f20604b = bArr2;
        }

        /* JADX INFO: renamed from: c */
        public static a m24162c() {
            return m24163d(C5209u.m24207a(32));
        }

        /* JADX INFO: renamed from: d */
        public static a m24163d(byte[] bArr) {
            if (bArr.length == 32) {
                return new a(C13207e.m50447v(C13207e.m50435j(bArr)), bArr);
            }
            throw new IllegalArgumentException(String.format("Given secret seed length is not %s", 32));
        }

        /* JADX INFO: renamed from: a */
        public byte[] m24164a() {
            byte[] bArr = this.f20604b;
            return Arrays.copyOf(bArr, bArr.length);
        }

        /* JADX INFO: renamed from: b */
        public byte[] m24165b() {
            byte[] bArr = this.f20603a;
            return Arrays.copyOf(bArr, bArr.length);
        }
    }

    public C5197i(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!f20598e.mo48126a()) {
            throw new GeneralSecurityException("Can not use Ed25519 in FIPS-mode.");
        }
        if (bArr.length != 32) {
            throw new IllegalArgumentException(String.format("Given private key's length is not %s", 32));
        }
        byte[] bArrM50435j = C13207e.m50435j(bArr);
        this.f20599a = bArrM50435j;
        this.f20600b = C13207e.m50447v(bArrM50435j);
        this.f20601c = bArr2;
        this.f20602d = bArr3;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10711z m24160b(C3803j c3803j) {
        return new C5197i(c3803j.m19455f().m26161d(C10695j.m42114a()), c3803j.m19410b().m26155d(), c3803j.m19454e().m19449c().equals(C3801i.a.f15953d) ? new byte[]{0} : new byte[0]);
    }

    @Override // re.InterfaceC10711z
    /* JADX INFO: renamed from: a */
    public byte[] mo19446a(byte[] bArr) {
        byte[] bArr2 = this.f20602d;
        byte[] bArrM24161c = bArr2.length == 0 ? m24161c(bArr) : m24161c(C5193e.m24147a(bArr, bArr2));
        byte[] bArr3 = this.f20601c;
        return bArr3.length == 0 ? bArrM24161c : C5193e.m24147a(bArr3, bArrM24161c);
    }

    /* JADX INFO: renamed from: c */
    public final byte[] m24161c(byte[] bArr) {
        return C13207e.m50449x(bArr, this.f20600b, this.f20599a);
    }
}
