package re;

import cf.C1588a0;
import cf.C1610j0;
import com.google.crypto.tink.shaded.protobuf.C2809p;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: re.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C10679b implements InterfaceC10703r {

    /* JADX INFO: renamed from: a */
    public final InputStream f39695a;

    public C10679b(InputStream inputStream) {
        this.f39695a = inputStream;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC10703r m42088b(byte[] bArr) {
        return new C10679b(new ByteArrayInputStream(bArr));
    }

    @Override // re.InterfaceC10703r
    /* JADX INFO: renamed from: a */
    public C1588a0 mo42089a() throws IOException {
        try {
            return C1588a0.m8371g0(this.f39695a, C2809p.m14392b());
        } finally {
            this.f39695a.close();
        }
    }

    @Override // re.InterfaceC10703r
    public C1610j0 read() throws IOException {
        try {
            return C1610j0.m8585j0(this.f39695a, C2809p.m14392b());
        } finally {
            this.f39695a.close();
        }
    }
}
