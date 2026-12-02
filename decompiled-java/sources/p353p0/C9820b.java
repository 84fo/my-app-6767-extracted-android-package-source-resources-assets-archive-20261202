package p353p0;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: p0.b */
/* JADX INFO: loaded from: classes.dex */
public class C9820b extends FilterOutputStream {

    /* JADX INFO: renamed from: a */
    public final OutputStream f36969a;

    /* JADX INFO: renamed from: b */
    public ByteOrder f36970b;

    public C9820b(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f36969a = outputStream;
        this.f36970b = byteOrder;
    }

    /* JADX INFO: renamed from: a */
    public void m39261a(ByteOrder byteOrder) {
        this.f36970b = byteOrder;
    }

    /* JADX INFO: renamed from: b */
    public void m39262b(int i10) throws IOException {
        this.f36969a.write(i10);
    }

    /* JADX INFO: renamed from: c */
    public void m39263c(int i10) throws IOException {
        ByteOrder byteOrder = this.f36970b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f36969a.write(i10 & 255);
            this.f36969a.write((i10 >>> 8) & 255);
            this.f36969a.write((i10 >>> 16) & 255);
            this.f36969a.write((i10 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f36969a.write((i10 >>> 24) & 255);
            this.f36969a.write((i10 >>> 16) & 255);
            this.f36969a.write((i10 >>> 8) & 255);
            this.f36969a.write(i10 & 255);
        }
    }

    /* JADX INFO: renamed from: d */
    public void m39264d(short s8) throws IOException {
        ByteOrder byteOrder = this.f36970b;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.f36969a.write(s8 & 255);
            this.f36969a.write((s8 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.f36969a.write((s8 >>> 8) & 255);
            this.f36969a.write(s8 & 255);
        }
    }

    /* JADX INFO: renamed from: e */
    public void m39265e(long j10) throws IOException {
        m39263c((int) j10);
    }

    /* JADX INFO: renamed from: f */
    public void m39266f(int i10) throws IOException {
        m39264d((short) i10);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f36969a.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i10, int i11) throws IOException {
        this.f36969a.write(bArr, i10, i11);
    }
}
