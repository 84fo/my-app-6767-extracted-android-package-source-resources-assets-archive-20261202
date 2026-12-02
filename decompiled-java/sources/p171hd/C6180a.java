package p171hd;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import androidx.core.graphics.C0339c;

/* JADX INFO: renamed from: hd.a */
/* JADX INFO: loaded from: classes2.dex */
public class C6180a {

    /* JADX INFO: renamed from: i */
    public static final int[] f23553i = new int[3];

    /* JADX INFO: renamed from: j */
    public static final float[] f23554j = {0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: k */
    public static final int[] f23555k = new int[4];

    /* JADX INFO: renamed from: l */
    public static final float[] f23556l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* JADX INFO: renamed from: a */
    @NonNull
    public final Paint f23557a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final Paint f23558b;

    /* JADX INFO: renamed from: c */
    @NonNull
    public final Paint f23559c;

    /* JADX INFO: renamed from: d */
    public int f23560d;

    /* JADX INFO: renamed from: e */
    public int f23561e;

    /* JADX INFO: renamed from: f */
    public int f23562f;

    /* JADX INFO: renamed from: g */
    public final Path f23563g;

    /* JADX INFO: renamed from: h */
    public final Paint f23564h;

    public C6180a() {
        this(-16777216);
    }

    /* JADX INFO: renamed from: a */
    public void m26794a(@NonNull Canvas canvas, Matrix matrix, @NonNull RectF rectF, int i10, float f10, float f11) {
        float f12;
        boolean z10 = f11 < 0.0f;
        Path path = this.f23563g;
        if (z10) {
            int[] iArr = f23555k;
            iArr[0] = 0;
            iArr[1] = this.f23562f;
            iArr[2] = this.f23561e;
            iArr[3] = this.f23560d;
            f12 = f10;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f12 = f10;
            path.arcTo(rectF, f12, f11);
            path.close();
            float f13 = -i10;
            rectF.inset(f13, f13);
            int[] iArr2 = f23555k;
            iArr2[0] = 0;
            iArr2[1] = this.f23560d;
            iArr2[2] = this.f23561e;
            iArr2[3] = this.f23562f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f14 = 1.0f - (i10 / fWidth);
        float[] fArr = f23556l;
        fArr[1] = f14;
        fArr[2] = ((1.0f - f14) / 2.0f) + f14;
        this.f23558b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f23555k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z10) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f23564h);
        }
        canvas.drawArc(rectF, f12, f11, true, this.f23558b);
        canvas.restore();
    }

    /* JADX INFO: renamed from: b */
    public void m26795b(@NonNull Canvas canvas, Matrix matrix, @NonNull RectF rectF, int i10) {
        rectF.bottom += i10;
        rectF.offset(0.0f, -i10);
        int[] iArr = f23553i;
        iArr[0] = this.f23562f;
        iArr[1] = this.f23561e;
        iArr[2] = this.f23560d;
        Paint paint = this.f23559c;
        float f10 = rectF.left;
        paint.setShader(new LinearGradient(f10, rectF.top, f10, rectF.bottom, iArr, f23554j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f23559c);
        canvas.restore();
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public Paint m26796c() {
        return this.f23557a;
    }

    /* JADX INFO: renamed from: d */
    public void m26797d(int i10) {
        this.f23560d = C0339c.m1924l(i10, 68);
        this.f23561e = C0339c.m1924l(i10, 20);
        this.f23562f = C0339c.m1924l(i10, 0);
        this.f23557a.setColor(this.f23560d);
    }

    public C6180a(int i10) {
        this.f23563g = new Path();
        Paint paint = new Paint();
        this.f23564h = paint;
        this.f23557a = new Paint();
        m26797d(i10);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f23558b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f23559c = new Paint(paint2);
    }
}
