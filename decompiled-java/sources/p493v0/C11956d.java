package p493v0;

import androidx.camera.core.InterfaceC0298d;
import androidx.camera.core.internal.compat.quirk.IncorrectJpegMetadataQuirk;
import java.nio.ByteBuffer;
import p297n0.C8503k3;

/* JADX INFO: renamed from: v0.d */
/* JADX INFO: loaded from: classes.dex */
public class C11956d {

    /* JADX INFO: renamed from: a */
    public final IncorrectJpegMetadataQuirk f43878a;

    public C11956d(C8503k3 c8503k3) {
        this.f43878a = (IncorrectJpegMetadataQuirk) c8503k3.m34948b(IncorrectJpegMetadataQuirk.class);
    }

    /* JADX INFO: renamed from: a */
    public byte[] m46360a(InterfaceC0298d interfaceC0298d) {
        IncorrectJpegMetadataQuirk incorrectJpegMetadataQuirk = this.f43878a;
        if (incorrectJpegMetadataQuirk != null) {
            return incorrectJpegMetadataQuirk.m1494j(interfaceC0298d);
        }
        ByteBuffer byteBufferMo1434l = interfaceC0298d.mo1432H1()[0].mo1434l();
        byte[] bArr = new byte[byteBufferMo1434l.capacity()];
        byteBufferMo1434l.rewind();
        byteBufferMo1434l.get(bArr);
        return bArr;
    }
}
