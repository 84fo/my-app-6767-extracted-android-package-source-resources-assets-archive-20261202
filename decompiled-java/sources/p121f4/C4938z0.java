package p121f4;

import android.util.Log;
import com.google.mlkit.vision.barcode.common.Barcode;
import java.io.Writer;

/* JADX INFO: renamed from: f4.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C4938z0 extends Writer {

    /* JADX INFO: renamed from: a */
    public final String f20101a;

    /* JADX INFO: renamed from: b */
    public StringBuilder f20102b = new StringBuilder(Barcode.FORMAT_ITF);

    public C4938z0(String str) {
        this.f20101a = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m23693a() {
        if (this.f20102b.length() > 0) {
            Log.d(this.f20101a, this.f20102b.toString());
            StringBuilder sb2 = this.f20102b;
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m23693a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
        m23693a();
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                m23693a();
            } else {
                this.f20102b.append(c10);
            }
        }
    }
}
