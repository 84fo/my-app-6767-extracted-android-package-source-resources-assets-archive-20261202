package androidx.core.view;

import android.os.Build;
import android.view.ScrollFeedbackProvider;
import android.view.View;

/* JADX INFO: renamed from: androidx.core.view.f0 */
/* JADX INFO: loaded from: classes.dex */
public class C0375f0 {

    /* JADX INFO: renamed from: a */
    public final d f2102a;

    /* JADX INFO: renamed from: androidx.core.view.f0$b */
    public static class b implements d {

        /* JADX INFO: renamed from: a */
        public final ScrollFeedbackProvider f2103a;

        public b(View view) {
            this.f2103a = ScrollFeedbackProvider.createProvider(view);
        }

        @Override // androidx.core.view.C0375f0.d
        public void onScrollLimit(int i10, int i11, int i12, boolean z10) {
            this.f2103a.onScrollLimit(i10, i11, i12, z10);
        }

        @Override // androidx.core.view.C0375f0.d
        public void onScrollProgress(int i10, int i11, int i12, int i13) {
            this.f2103a.onScrollProgress(i10, i11, i12, i13);
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$c */
    public static class c implements d {
        public c() {
        }

        @Override // androidx.core.view.C0375f0.d
        public void onScrollLimit(int i10, int i11, int i12, boolean z10) {
        }

        @Override // androidx.core.view.C0375f0.d
        public void onScrollProgress(int i10, int i11, int i12, int i13) {
        }
    }

    /* JADX INFO: renamed from: androidx.core.view.f0$d */
    public interface d {
        void onScrollLimit(int i10, int i11, int i12, boolean z10);

        void onScrollProgress(int i10, int i11, int i12, int i13);
    }

    public C0375f0(View view) {
        if (Build.VERSION.SDK_INT >= 35) {
            this.f2102a = new b(view);
        } else {
            this.f2102a = new c();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C0375f0 m2135a(View view) {
        return new C0375f0(view);
    }

    /* JADX INFO: renamed from: b */
    public void m2136b(int i10, int i11, int i12, boolean z10) {
        this.f2102a.onScrollLimit(i10, i11, i12, z10);
    }

    /* JADX INFO: renamed from: c */
    public void m2137c(int i10, int i11, int i12, int i13) {
        this.f2102a.onScrollProgress(i10, i11, i12, i13);
    }
}
