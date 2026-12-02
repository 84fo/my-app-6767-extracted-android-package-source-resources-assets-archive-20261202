package p235k2;

import android.annotation.SuppressLint;
import android.app.ActivityOptions;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: renamed from: k2.c */
/* JADX INFO: loaded from: classes.dex */
public class C6948c {

    /* JADX INFO: renamed from: k2.c$a */
    public static class a extends C6948c {

        /* JADX INFO: renamed from: a */
        public final ActivityOptions f27393a;

        public a(ActivityOptions activityOptions) {
            this.f27393a = activityOptions;
        }

        @Override // p235k2.C6948c
        @SuppressLint({"WrongConstant"})
        /* JADX INFO: renamed from: b */
        public C6948c mo29122b(int i10) {
            int i11 = Build.VERSION.SDK_INT;
            if (i11 >= 34) {
                this.f27393a.setPendingIntentBackgroundActivityStartMode(i10);
                return this;
            }
            if (i11 >= 33) {
                this.f27393a.setPendingIntentBackgroundActivityLaunchAllowed(i10 != 2);
            }
            return this;
        }

        @Override // p235k2.C6948c
        /* JADX INFO: renamed from: c */
        public Bundle mo29123c() {
            return this.f27393a.toBundle();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6948c m29121a() {
        return new a(ActivityOptions.makeBasic());
    }

    /* JADX INFO: renamed from: b */
    public C6948c mo29122b(int i10) {
        throw null;
    }

    /* JADX INFO: renamed from: c */
    public Bundle mo29123c() {
        throw null;
    }
}
