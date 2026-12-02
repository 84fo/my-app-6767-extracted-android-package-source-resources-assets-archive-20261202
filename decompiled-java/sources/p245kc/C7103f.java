package p245kc;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: kc.f */
/* JADX INFO: loaded from: classes2.dex */
public class C7103f extends Property<ImageView, Matrix> {

    /* JADX INFO: renamed from: a */
    public final Matrix f27846a;

    public C7103f() {
        super(Matrix.class, "imageMatrixProperty");
        this.f27846a = new Matrix();
    }

    @Override // android.util.Property
    @NonNull
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix get(@NonNull ImageView imageView) {
        this.f27846a.set(imageView.getImageMatrix());
        return this.f27846a;
    }

    @Override // android.util.Property
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(@NonNull ImageView imageView, @NonNull Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
