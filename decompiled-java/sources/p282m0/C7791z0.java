package p282m0;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.media.Image;
import androidx.camera.core.InterfaceC0298d;
import java.nio.ByteBuffer;
import java.util.Objects;
import p144g0.InterfaceC5519i1;
import p297n0.C8578z3;
import p353p0.C9827i;
import p518w0.C12391b;
import p547x0.AbstractC12719b0;
import p549x2.C12778g;

/* JADX INFO: renamed from: m0.z0 */
/* JADX INFO: loaded from: classes.dex */
public final class C7791z0 implements InterfaceC0298d {

    /* JADX INFO: renamed from: a */
    public final Object f29539a;

    /* JADX INFO: renamed from: b */
    public final int f29540b;

    /* JADX INFO: renamed from: c */
    public final int f29541c;

    /* JADX INFO: renamed from: d */
    public final Rect f29542d;

    /* JADX INFO: renamed from: e */
    public InterfaceC0298d.a[] f29543e;

    /* JADX INFO: renamed from: f */
    public final InterfaceC5519i1 f29544f;

    /* JADX INFO: renamed from: m0.z0$a */
    public class a implements InterfaceC0298d.a {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ int f29545a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f29546b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ByteBuffer f29547c;

        public a(int i10, int i11, ByteBuffer byteBuffer) {
            this.f29545a = i10;
            this.f29546b = i11;
            this.f29547c = byteBuffer;
        }

        @Override // androidx.camera.core.InterfaceC0298d.a
        /* JADX INFO: renamed from: l */
        public ByteBuffer mo1434l() {
            return this.f29547c;
        }

        @Override // androidx.camera.core.InterfaceC0298d.a
        /* JADX INFO: renamed from: m */
        public int mo1435m() {
            return this.f29545a;
        }

        @Override // androidx.camera.core.InterfaceC0298d.a
        /* JADX INFO: renamed from: n */
        public int mo1436n() {
            return this.f29546b;
        }
    }

    /* JADX INFO: renamed from: m0.z0$b */
    public class b implements InterfaceC5519i1 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f29548a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ int f29549b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ Matrix f29550c;

        public b(long j10, int i10, Matrix matrix) {
            this.f29548a = j10;
            this.f29549b = i10;
            this.f29550c = matrix;
        }

        @Override // p144g0.InterfaceC5519i1
        /* JADX INFO: renamed from: a */
        public void mo25226a(C9827i.b bVar) {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain Exif data.");
        }

        @Override // p144g0.InterfaceC5519i1
        /* JADX INFO: renamed from: c */
        public C8578z3 mo25169c() {
            throw new UnsupportedOperationException("Custom ImageProxy does not contain TagBundle");
        }

        @Override // p144g0.InterfaceC5519i1
        /* JADX INFO: renamed from: d */
        public int mo25170d() {
            return this.f29549b;
        }

        @Override // p144g0.InterfaceC5519i1
        /* JADX INFO: renamed from: e */
        public Matrix mo25171e() {
            return new Matrix(this.f29550c);
        }

        @Override // p144g0.InterfaceC5519i1
        public long getTimestamp() {
            return this.f29548a;
        }
    }

    public C7791z0(AbstractC12719b0<Bitmap> abstractC12719b0) {
        this(abstractC12719b0.mo48441c(), abstractC12719b0.mo48440b(), abstractC12719b0.mo48444f(), abstractC12719b0.mo48445g(), abstractC12719b0.mo48439a().getTimestamp());
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC5519i1 m32121b(long j10, int i10, Matrix matrix) {
        return new b(j10, i10, matrix);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC0298d.a m32122c(ByteBuffer byteBuffer, int i10, int i11) {
        return new a(i10, i11, byteBuffer);
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: H1 */
    public InterfaceC0298d.a[] mo1432H1() {
        InterfaceC0298d.a[] aVarArr;
        synchronized (this.f29539a) {
            m32123a();
            InterfaceC0298d.a[] aVarArr2 = this.f29543e;
            Objects.requireNonNull(aVarArr2);
            aVarArr = aVarArr2;
        }
        return aVarArr;
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: L2 */
    public InterfaceC5519i1 mo1438L2() {
        InterfaceC5519i1 interfaceC5519i1;
        synchronized (this.f29539a) {
            m32123a();
            interfaceC5519i1 = this.f29544f;
        }
        return interfaceC5519i1;
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: N0 */
    public void mo1439N0(Rect rect) {
        synchronized (this.f29539a) {
            try {
                m32123a();
                if (rect != null) {
                    this.f29542d.set(rect);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m32123a() {
        synchronized (this.f29539a) {
            C12778g.m48590j(this.f29543e != null, "The image is closed.");
        }
    }

    @Override // androidx.camera.core.InterfaceC0298d, java.lang.AutoCloseable
    public void close() {
        synchronized (this.f29539a) {
            m32123a();
            this.f29543e = null;
        }
    }

    @Override // androidx.camera.core.InterfaceC0298d
    public int getFormat() {
        synchronized (this.f29539a) {
            m32123a();
        }
        return 1;
    }

    @Override // androidx.camera.core.InterfaceC0298d
    public int getHeight() {
        int i10;
        synchronized (this.f29539a) {
            m32123a();
            i10 = this.f29541c;
        }
        return i10;
    }

    @Override // androidx.camera.core.InterfaceC0298d
    public int getWidth() {
        int i10;
        synchronized (this.f29539a) {
            m32123a();
            i10 = this.f29540b;
        }
        return i10;
    }

    @Override // androidx.camera.core.InterfaceC0298d
    /* JADX INFO: renamed from: q */
    public Image mo1440q() {
        synchronized (this.f29539a) {
            m32123a();
        }
        return null;
    }

    public C7791z0(Bitmap bitmap, Rect rect, int i10, Matrix matrix, long j10) {
        this(C12391b.m47837f(bitmap), 4, bitmap.getWidth(), bitmap.getHeight(), rect, i10, matrix, j10);
    }

    public C7791z0(ByteBuffer byteBuffer, int i10, int i11, int i12, Rect rect, int i13, Matrix matrix, long j10) {
        this.f29539a = new Object();
        this.f29540b = i11;
        this.f29541c = i12;
        this.f29542d = rect;
        this.f29544f = m32121b(j10, i13, matrix);
        byteBuffer.rewind();
        this.f29543e = new InterfaceC0298d.a[]{m32122c(byteBuffer, i11 * i10, i10)};
    }
}
