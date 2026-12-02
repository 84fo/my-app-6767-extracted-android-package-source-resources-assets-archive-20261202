package p102ed;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.NonNull;
import p102ed.AbstractC4181b;

/* JADX INFO: renamed from: ed.h */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4187h<S extends AbstractC4181b> {

    /* JADX INFO: renamed from: a */
    public S f17253a;

    /* JADX INFO: renamed from: ed.h$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public float f17254a;

        /* JADX INFO: renamed from: b */
        public float f17255b;

        /* JADX INFO: renamed from: c */
        public int f17256c;

        /* JADX INFO: renamed from: d */
        public int f17257d;
    }

    public AbstractC4187h(S s8) {
        this.f17253a = s8;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo20583a(@NonNull Canvas canvas, @NonNull Rect rect, float f10, boolean z10, boolean z11);

    /* JADX INFO: renamed from: b */
    public abstract void mo20584b(@NonNull Canvas canvas, @NonNull Paint paint, int i10, int i11);

    /* JADX INFO: renamed from: c */
    public abstract void mo20585c(@NonNull Canvas canvas, @NonNull Paint paint, @NonNull a aVar, int i10);

    /* JADX INFO: renamed from: d */
    public abstract void mo20586d(@NonNull Canvas canvas, @NonNull Paint paint, float f10, float f11, int i10, int i11, int i12);

    /* JADX INFO: renamed from: e */
    public abstract int mo20587e();

    /* JADX INFO: renamed from: f */
    public abstract int mo20588f();

    /* JADX INFO: renamed from: g */
    public void m20650g(@NonNull Canvas canvas, @NonNull Rect rect, float f10, boolean z10, boolean z11) {
        this.f17253a.m20582e();
        mo20583a(canvas, rect, f10, z10, z11);
    }
}
