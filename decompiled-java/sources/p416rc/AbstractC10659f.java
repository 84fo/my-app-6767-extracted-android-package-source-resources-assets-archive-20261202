package p416rc;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.material.carousel.C2641a;
import com.google.android.material.carousel.C2642b;

/* JADX INFO: renamed from: rc.f */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC10659f {

    /* JADX INFO: renamed from: a */
    public float f39669a;

    /* JADX INFO: renamed from: b */
    public float f39670b;

    /* JADX INFO: renamed from: a */
    public static int[] m42053a(int[] iArr) {
        int length = iArr.length;
        int[] iArr2 = new int[length];
        for (int i10 = 0; i10 < length; i10++) {
            iArr2[i10] = iArr[i10] * 2;
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    public static float m42054b(float f10, float f11, float f12) {
        return 1.0f - ((f10 - f12) / (f11 - f12));
    }

    /* JADX INFO: renamed from: c */
    public float m42055c() {
        return this.f39670b;
    }

    /* JADX INFO: renamed from: d */
    public float m42056d() {
        return this.f39669a;
    }

    /* JADX INFO: renamed from: e */
    public void m42057e(Context context) {
        float fM12688h = this.f39669a;
        if (fM12688h <= 0.0f) {
            fM12688h = C2641a.m12688h(context);
        }
        this.f39669a = fM12688h;
        float fM12687g = this.f39670b;
        if (fM12687g <= 0.0f) {
            fM12687g = C2641a.m12687g(context);
        }
        this.f39670b = fM12687g;
    }

    /* JADX INFO: renamed from: f */
    public boolean m42058f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public abstract C2642b mo42059g(@NonNull InterfaceC10655b interfaceC10655b, @NonNull View view);

    /* JADX INFO: renamed from: h */
    public abstract boolean mo42060h(InterfaceC10655b interfaceC10655b, int i10);
}
