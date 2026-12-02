package p069d7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.github.luben.zstd.BuildConfig;
import eu.InterfaceC4681b;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p124f7.C4945b;
import p124f7.C4969r;
import p303n6.C8615h;
import p614z6.C13738h;
import p614z6.EnumC13736f;
import p614z6.InterfaceC13731a;
import p614z6.Size;
import p638kotlin.Metadata;
import p638kotlin.jvm.internal.C7252d0;
import su.C11119b;

/* JADX INFO: renamed from: d7.b */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m29991d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B/\u0012\b\b\u0003\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0013\b\u0016\u0012\b\b\u0001\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\nJ \u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001a¨\u0006\u001c"}, m29992d2 = {"Ld7/b;", "Ld7/c;", BuildConfig.FLAVOR, "topLeft", "topRight", "bottomLeft", "bottomRight", "<init>", "(FFFF)V", "radius", "(F)V", "Landroid/graphics/Bitmap;", "input", "Lz6/g;", "size", "b", "(Landroid/graphics/Bitmap;Lz6/g;Leu/b;)Ljava/lang/Object;", "Lf7/r;", "c", "(Landroid/graphics/Bitmap;Lz6/g;)J", "a", "F", "d", BuildConfig.FLAVOR, "e", "Ljava/lang/String;", "()Ljava/lang/String;", "cacheKey", "coil-core_release"}, m29993k = 1, m29994mv = {2, 2, 0}, m29996xi = 48)
public final class C3584b extends AbstractC3585c {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final float topLeft;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final float topRight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final float bottomLeft;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final float bottomRight;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String cacheKey;

    public C3584b(float f10, float f11, float f12, float f13) {
        this.topLeft = f10;
        this.topRight = f11;
        this.bottomLeft = f12;
        this.bottomRight = f13;
        if (f10 < 0.0f || f11 < 0.0f || f12 < 0.0f || f13 < 0.0f) {
            throw new IllegalArgumentException("All radii must be >= 0.");
        }
        this.cacheKey = C7252d0.m30323b(C3584b.class).mo30347f() + '-' + f10 + ',' + f11 + ',' + f12 + ',' + f13;
    }

    @Override // p069d7.AbstractC3585c
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public String getCacheKey() {
        return this.cacheKey;
    }

    @Override // p069d7.AbstractC3585c
    @Nullable
    /* JADX INFO: renamed from: b */
    public Object mo19070b(@NotNull Bitmap bitmap, @NotNull Size size, @NotNull InterfaceC4681b<? super Bitmap> interfaceC4681b) {
        long jM19071c = m19071c(bitmap, size);
        int iM23782c = C4969r.m23782c(jM19071c);
        int iM23783d = C4969r.m23783d(jM19071c);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM23782c, iM23783d, C4945b.m23713c(bitmap));
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paintM19072a = C3586d.m19072a(bitmap, iM23782c, iM23783d);
        float f10 = this.topLeft;
        float f11 = this.topRight;
        if (f10 == f11) {
            float f12 = this.bottomLeft;
            if (f11 == f12 && f12 == this.bottomRight) {
                canvas.drawRoundRect(0.0f, 0.0f, iM23782c, iM23783d, f10, f10, paintM19072a);
                return bitmapCreateBitmap;
            }
        }
        float f13 = this.bottomRight;
        float f14 = this.bottomLeft;
        float[] fArr = {f10, f10, f11, f11, f13, f13, f14, f14};
        RectF rectF = new RectF(0.0f, 0.0f, iM23782c, iM23783d);
        Path path = new Path();
        path.addRoundRect(rectF, fArr, Path.Direction.CW);
        canvas.drawPath(path, paintM19072a);
        return bitmapCreateBitmap;
    }

    /* JADX INFO: renamed from: c */
    public final long m19071c(Bitmap input, Size size) {
        if (C13738h.m52266b(size)) {
            return C4969r.m23780a(input.getWidth(), input.getHeight());
        }
        InterfaceC13731a width = size.getWidth();
        InterfaceC13731a height = size.getHeight();
        if ((width instanceof InterfaceC13731a.a) && (height instanceof InterfaceC13731a.a)) {
            return C4969r.m23780a(((InterfaceC13731a.a) width).getPx(), ((InterfaceC13731a.a) height).getPx());
        }
        int width2 = input.getWidth();
        int height2 = input.getHeight();
        InterfaceC13731a interfaceC13731aM52264d = size.m52264d();
        int px = interfaceC13731aM52264d instanceof InterfaceC13731a.a ? ((InterfaceC13731a.a) interfaceC13731aM52264d).getPx() : Integer.MIN_VALUE;
        InterfaceC13731a interfaceC13731aM52263c = size.m52263c();
        double dM35524d = C8615h.m35524d(width2, height2, px, interfaceC13731aM52263c instanceof InterfaceC13731a.a ? ((InterfaceC13731a.a) interfaceC13731aM52263c).getPx() : Integer.MIN_VALUE, EnumC13736f.FILL);
        return C4969r.m23780a(C11119b.m43760c(((double) input.getWidth()) * dM35524d), C11119b.m43760c(dM35524d * ((double) input.getHeight())));
    }

    public C3584b(float f10) {
        this(f10, f10, f10, f10);
    }
}
