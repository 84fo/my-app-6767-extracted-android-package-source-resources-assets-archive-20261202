package p074dd;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.Log;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.mlkit.common.MlKitException;
import p089e.BackEventCompat;
import p217jc.C6833b;
import p610z2.C13649a;

/* JADX INFO: renamed from: dd.a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3700a<V extends View> {

    /* JADX INFO: renamed from: a */
    @NonNull
    public final TimeInterpolator f15792a;

    /* JADX INFO: renamed from: b */
    @NonNull
    public final V f15793b;

    /* JADX INFO: renamed from: c */
    public final int f15794c;

    /* JADX INFO: renamed from: d */
    public final int f15795d;

    /* JADX INFO: renamed from: e */
    public final int f15796e;

    /* JADX INFO: renamed from: f */
    public BackEventCompat f15797f;

    public AbstractC3700a(@NonNull V v8) {
        this.f15793b = v8;
        Context context = v8.getContext();
        this.f15792a = C3707h.m19258g(context, C6833b.f26292R, C13649a.m52012a(0.0f, 0.0f, 0.0f, 1.0f));
        this.f15794c = C3707h.m19257f(context, C6833b.f26282H, MlKitException.LOW_LIGHT_AUTO_EXPOSURE_COMPUTATION_FAILURE);
        this.f15795d = C3707h.m19257f(context, C6833b.f26286L, 150);
        this.f15796e = C3707h.m19257f(context, C6833b.f26285K, 100);
    }

    /* JADX INFO: renamed from: a */
    public float m19225a(float f10) {
        return this.f15792a.getInterpolation(f10);
    }

    /* JADX INFO: renamed from: b */
    public BackEventCompat m19226b() {
        if (this.f15797f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() and updateBackProgress() before cancelBackProgress()");
        }
        BackEventCompat backEventCompat = this.f15797f;
        this.f15797f = null;
        return backEventCompat;
    }

    /* JADX INFO: renamed from: c */
    public BackEventCompat m19227c() {
        BackEventCompat backEventCompat = this.f15797f;
        this.f15797f = null;
        return backEventCompat;
    }

    /* JADX INFO: renamed from: d */
    public void m19228d(@NonNull BackEventCompat backEventCompat) {
        this.f15797f = backEventCompat;
    }

    /* JADX INFO: renamed from: e */
    public BackEventCompat m19229e(@NonNull BackEventCompat backEventCompat) {
        if (this.f15797f == null) {
            Log.w("MaterialBackHelper", "Must call startBackProgress() before updateBackProgress()");
        }
        BackEventCompat backEventCompat2 = this.f15797f;
        this.f15797f = backEventCompat;
        return backEventCompat2;
    }
}
