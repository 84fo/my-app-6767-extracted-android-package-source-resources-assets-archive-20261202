package p291m9;

import android.app.Activity;
import androidx.annotation.NonNull;
import p121f4.ActivityC4929v;
import p329o9.C9177s;

/* JADX INFO: renamed from: m9.h */
/* JADX INFO: loaded from: classes.dex */
public class C7927h {

    /* JADX INFO: renamed from: a */
    public final Object f29938a;

    public C7927h(@NonNull Activity activity) {
        C9177s.m37508m(activity, "Activity must not be null");
        this.f29938a = activity;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m32483a() {
        return this.f29938a instanceof ActivityC4929v;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m32484b() {
        return this.f29938a instanceof Activity;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final Activity m32485c() {
        return (Activity) this.f29938a;
    }

    @NonNull
    /* JADX INFO: renamed from: d */
    public final ActivityC4929v m32486d() {
        return (ActivityC4929v) this.f29938a;
    }
}
