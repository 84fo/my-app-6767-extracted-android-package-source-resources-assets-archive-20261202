package ma;

import android.content.Intent;

/* JADX INFO: renamed from: ma.c */
/* JADX INFO: loaded from: classes.dex */
public final class C7986c {

    /* JADX INFO: renamed from: a */
    public final boolean f30054a;

    /* JADX INFO: renamed from: b */
    public final Intent f30055b;

    public C7986c(boolean z10, Intent intent) {
        this.f30054a = z10;
        this.f30055b = intent;
    }

    /* JADX INFO: renamed from: a */
    public static C7986c m32631a(Intent intent) {
        return new C7986c(true, intent);
    }

    /* JADX INFO: renamed from: b */
    public static C7986c m32632b(Intent intent) {
        return new C7986c(false, intent);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m32633c() {
        return this.f30054a;
    }

    /* JADX INFO: renamed from: d */
    public final Intent m32634d() {
        return this.f30055b;
    }
}
